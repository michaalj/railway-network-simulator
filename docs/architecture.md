# Architecture

## Overview

The application is a concurrent railroad simulation structured around four core subsystems: a station graph, train compositions, a carriage type hierarchy, and a CLI-driven service layer. Each train runs on its own `Thread` and navigates a shared graph of station connections.

## Threading Model

The simulation uses three categories of threads:

1. **Main thread** — runs the CLI event loop (`UserInterface.menu()`).
2. **Train threads** — one per active `TrainComposition`. Each thread executes the `run()` method, which loops continuously: adjusting speed, acquiring connections, advancing distance, and releasing connections.
3. **File writer thread** — a single `FileWriter` thread periodically sorts all trains and writes the current simulation state to `AppState.txt`.

Thread safety is achieved through:

- `synchronized (this)` blocks inside `TrainComposition.run()` to guard connection acquisition and release. This ensures that only one train can occupy or vacate a connection at a time within that train's execution context.
- `ConcurrentHashMap` for the journey thread map (`UserInterface.journeyThreadMap`) and the station graph's schedule (`ConnectionGraph.schedule`).
- `Vector` for shared train and carriage collections (inherently synchronized).

### Connection Mutual Exclusion

Each `Connection` has an `occupied` flag and a waiting queue (`List<TrainComposition>`). When a train needs to traverse a connection:

1. If the connection is free and the queue is empty, the train occupies it immediately.
2. If the connection is free but the queue is non-empty, the train checks its queue position. Position 0 proceeds; others wait.
3. If the connection is occupied, the train adds itself to the queue (if not already present) and sleeps for 1 second before retrying.

Upon arriving at the destination station of a connection, the train releases it and removes itself from the queue.

## Graph Structure

The railroad network is stored as an adjacency list: `Map<Station, List<Connection>>` inside `ConnectionGraph`. Connections are bidirectional — calling `addConnection(A, B, distance)` creates two `Connection` objects (A→B and B→A).

### Route Finding

`ConnectionGraph.findRoute()` uses recursive depth-first search with backtracking:

1. Maintains a `Map<Station, Boolean>` of visited stations to prevent cycles.
2. For each unvisited neighbor, tentatively adds it to the route and recurses.
3. If recursion reaches the destination, returns the accumulated route.
4. If recursion fails, removes the station and backtracks.

This finds *a* valid route, not necessarily the shortest.

## Simulation Timing

The simulation maps real time to simulated time using a constant `TIME_UNIT = 5`. Each loop iteration (approximately 1 second of real time) corresponds to 5 simulated minutes. Train speed (in km/h) is converted to distance per tick as:

```
segmentTravelled = (speed * TIME_UNIT) / 60
```

Speed fluctuates by ±3% each tick. If speed exceeds 200 km/h, a `RailroadHazard` exception is caught and logged.

## Train Lifecycle

1. **Creation:** A `TrainComposition` is initialized with a `ConnectionGraph`, one `Locomotive`, a start station, and an end station.
2. **Carriage attachment:** Carriages are added subject to locomotive capacity constraints (max count, max weight, max electrical connections).
3. **Route calculation:** `calculateRoute()` invokes DFS on the graph. If no route exists, a `RouteNotFoundException` is thrown and the train enters breakdown state.
4. **Travel:** The train thread loop acquires connections sequentially along the route, advances distance each tick, and releases connections upon arrival at each intermediate station.
5. **Arrival:** Upon reaching the final station, the train waits 30 seconds, swaps start/end stations, recalculates the route, and begins the return journey.
6. **Breakdown:** Setting `canOperate = false` causes the thread loop to exit. Resolving the breakdown creates a new thread (since Java threads cannot be restarted).

## State Persistence

The `FileWriter` thread runs a loop that, every 5 seconds:

1. Sorts carriages within each train by weight (ascending).
2. Sorts trains by remaining distance (descending).
3. Appends the full state to `AppState.txt`.

The file is deleted on startup and grows via append throughout execution.
