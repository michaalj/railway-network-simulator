# Railroad Simulation

A multithreaded railroad simulation written in Java. The application models a network of stations connected by rail segments, where trains composed of locomotives and various carriage types travel along computed routes concurrently. Trains compete for shared track segments, queue when connections are occupied, and adjust speed dynamically during transit.

## What It Does

The program generates a configurable railroad network (stations, bidirectional connections) and populates it with trains, each consisting of a locomotive and a set of carriages. Every train runs on its own thread and traverses a route computed via depth-first search. Key simulation behaviors include:

- Concurrent train movement with per-connection mutual exclusion (only one train occupies a segment at a time; others queue)
- Dynamic speed fluctuation (±3% per tick) with a `RailroadHazard` exception when speed exceeds 200 km/h
- Automatic route reversal upon reaching the destination (trains swap start and end stations and re-route)
- Train breakdown and recovery system
- Periodic state persistence to `AppState.txt` on a background thread

An interactive CLI allows the user to create, inspect, and manage all simulation entities at runtime.

## Tech Stack

- **Language:** Java (standard library only, no external dependencies)
- **Concurrency:** `java.lang.Thread`, `synchronized` blocks, `ConcurrentHashMap`, `Vector`
- **Data structures:** Adjacency-list graph (`Map<Station, List<Connection>>`), `ArrayList`, `List`, `Map`
- **I/O:** `Scanner` (CLI input), `PrintWriter` / `FileOutputStream` (state file output)

## Project Structure

```
src/main/java/Projekt1/
├── Main.java                         # Entry point
├── Carriages/                        # Carriage hierarchy and Locomotive
│   ├── Carriage.java                 # Abstract base class (implements LocomotiveElectricalGrid)
│   ├── Locomotive.java               # Locomotive with towing/electrical capacity
│   ├── PassengerCarriage.java        # Passenger carriage (electrical grid connected)
│   ├── DiningCarriage.java           # Dining/restaurant carriage
│   ├── PostalCarriage.java           # Postal carriage
│   ├── LuggagePostalCarriage.java    # Luggage-postal carriage
│   ├── BasicFreightCarriage.java     # Basic freight carriage
│   ├── HeavyFreightCarriage.java     # Heavy freight carriage
│   ├── RefrigeratedCarriage.java     # Refrigerated carriage (electrical)
│   ├── LiquidMaterialsCarriage.java  # Liquid materials carriage
│   ├── GaseousMaterialsCarriage.java # Gaseous materials carriage
│   ├── ToxicMaterialsCarriage.java   # Toxic materials carriage
│   ├── ExplosiveMaterialsCarriage.java # Explosive materials carriage
│   └── ToxicLiquidMaterialsCarriage.java # Toxic liquid materials carriage
├── Composition/
│   └── TrainComposition.java         # Train entity (Runnable); manages locomotion, routing, threading
├── Station/
│   ├── Station.java                  # Station node
│   ├── Connection.java               # Directed edge with distance, occupancy, and waiting queue
│   ├── ConnectionGraph.java          # Adjacency-list graph with DFS route finding
│   └── Route.java                    # Ordered station list with total distance
├── Service/
│   ├── UserInterface.java            # CLI controller; main and composition menus
│   └── FileWriter.java               # Background thread: periodic state dump to AppState.txt
├── Interface/
│   ├── LocomotiveElectricalGrid.java # Electrical grid connection contract
│   └── HeavyFreightCarriageFeatures.java # Heavy freight safety equipment contract
└── Exceptions/
    ├── RailroadHazard.java
    ├── RouteNotFoundException.java
    ├── ExcessiveCarriageCountException.java
    ├── ExcessiveCarriageWeightException.java
    ├── CarriageRemovalException.java
    ├── LocomotiveAdditionException.java
    ├── LocomotiveRemovalException.java
    └── FileWriteException.java
```

## Setup and Run

**Prerequisites:** JDK 11 or later.

```bash
# Compile
javac -d out src/main/java/Projekt1/**/*.java src/main/java/Projekt1/Main.java

# Run
java -cp out Projekt1.Main
```

On startup the application generates 25 trains across 100 stations with 4 connections per station, starts all train journeys, and opens the interactive CLI menu.

## Usage

The CLI exposes two menu levels. The main menu manages top-level entities:

```
0  - exit program
1  - create locomotive           7  - generate locomotives
2  - create carriage             8  - generate carriages
3  - remove locomotive           9  - generate stations
4  - remove carriage             10 - generate connections
5  - add station                 11 - generate train compositions
6  - add connection              12 - display locomotives
?  - display menu                13 - display carriages
                                 14 - train composition menu
```

The train composition submenu (option 14) manages individual trains:

```
1  - add available locomotive    8  - stop all trains
2  - add available carriage      9  - reload carriages
3  - trigger/resolve breakdown   10 - remove locomotive from train
4  - start train journey         11 - remove carriage from train
5  - create new composition      12 - remove train
6  - start all journeys          13 - resolve breakdown
7  - display composition info    0s - exit submenu
```

## Testing

No automated test suite is included in the repository. Testing has been performed manually through the CLI.

## Limitations

- Route finding uses recursive DFS, which finds a valid route but not necessarily the shortest one.
- The `==` operator is used for `String` comparison in menu loops instead of `.equals()`, which works only due to string interning of literals; this is a known fragile pattern.
- `AppState.txt` grows unboundedly during execution (append mode without rotation).
- The shared `Carriage.counter` static field is incremented across all carriage subclasses, producing non-sequential IDs within a single type.
- No build tool configuration (Maven/Gradle) is included.

## Documentation

Additional documentation is available in the `docs/` directory:

- [Architecture](docs/architecture.md) — system design, threading model, graph structure
- [Setup and Run](docs/setup-and-run.md) — compilation and execution instructions
- [Codebase Overview](docs/codebase-overview.md) — package-by-package breakdown
- [Usage](docs/usage.md) — detailed CLI guide
