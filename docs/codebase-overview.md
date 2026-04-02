# Codebase Overview

## Package Structure

The project is organized into seven packages under `Projekt1`.

### `Projekt1` (root)

Contains the entry point.

- **`Main`** — Instantiates `UserInterface`, generates a default simulation (25 trains, 100 stations, 4 connections per station), starts all train journeys, and opens the interactive CLI.

### `Projekt1.Carriages`

Contains the carriage type hierarchy (14 classes) and the `Locomotive` class.

- **`Carriage`** (abstract) — Base class for all carriage types. Implements `LocomotiveElectricalGrid`. Defines common properties: name, sender (default "PKP"), net weight, max gross weight, cargo, identification number, and security status. Provides `loadCarriage()` which randomizes cargo weight within capacity.

- **`Locomotive`** — Defines locomotive capabilities: max carriages, max towing capacity, and max electrical grid carriages. Not a subclass of `Carriage`; used separately in train compositions.

**Direct `Carriage` subclasses:**

| Class | Type | Electrical |
|---|---|---|
| `PassengerCarriage` | Passenger transport | Yes |
| `DiningCarriage` | Restaurant/dining car | Yes |
| `PostalCarriage` | Mail sorting | Yes |
| `LuggagePostalCarriage` | Luggage and parcels | No |
| `BasicFreightCarriage` | General freight | No |
| `HeavyFreightCarriage` | Heavy freight with safety equipment | No |

**`BasicFreightCarriage` subclasses:**

| Class | Type | Electrical |
|---|---|---|
| `RefrigeratedCarriage` | Temperature-controlled freight | Yes |
| `LiquidMaterialsCarriage` | Liquid transport with waterproofing | No |
| `GaseousMaterialsCarriage` | Gas transport with pressure regulation | No |

**`HeavyFreightCarriage` subclasses:**

| Class | Type | Electrical |
|---|---|---|
| `ToxicMaterialsCarriage` | Toxic material transport | No |
| `ExplosiveMaterialsCarriage` | Explosive material transport | No |

**`LiquidMaterialsCarriage` subclasses:**

| Class | Type | Electrical |
|---|---|---|
| `ToxicLiquidMaterialsCarriage` | Toxic liquid transport (also implements `HeavyFreightCarriageFeatures`) | No |

### `Projekt1.Composition`

- **`TrainComposition`** — Implements `Runnable`. Represents a complete train: one or more locomotives, a list of carriages, a start station, an end station, and a computed route. The `run()` method drives the simulation loop: speed adjustment, connection acquisition/release, distance tracking, route reversal at destination. Enforces locomotive capacity constraints when adding carriages.

### `Projekt1.Station`

Models the railroad network.

- **`Station`** — A named node. Equality is based on the station name.
- **`Connection`** — A directed edge between two stations with a distance, an occupancy flag, and a waiting queue of trains.
- **`Route`** — An ordered list of stations with a cumulative distance. Supports station lookup, addition, and removal (used during DFS backtracking).
- **`ConnectionGraph`** — Adjacency-list graph backed by `ConcurrentHashMap<Station, List<Connection>>`. Provides station/connection management, bidirectional connection creation, and recursive DFS route finding.

### `Projekt1.Service`

- **`UserInterface`** — CLI controller managing the main menu and train composition submenu. Maintains collections of unattached locomotives and carriages, active trains, the connection graph, and a `ConcurrentHashMap` of journey threads. Provides methods for generating, adding, removing, starting, and inspecting all simulation entities.
- **`FileWriter`** — Implements `Runnable`. Background thread that periodically sorts trains and carriages, then appends the full simulation state to `AppState.txt`.

### `Projekt1.Interface`

- **`LocomotiveElectricalGrid`** — Interface with a single method `isConnected()`. Implemented by `Carriage` and all subclasses. Determines whether a carriage draws from the locomotive's electrical grid.
- **`HeavyFreightCarriageFeatures`** — Interface defining `brakeSound()` and `secureCargo()` methods, along with static fields for safety equipment (handles, wedges, straps, chains). Implemented by `ToxicLiquidMaterialsCarriage`.

### `Projekt1.Exceptions`

Eight custom checked exceptions covering domain-specific error conditions:

| Exception | Thrown When |
|---|---|
| `RailroadHazard` | Train speed exceeds 200 km/h |
| `RouteNotFoundException` | DFS cannot find a route between two stations |
| `ExcessiveCarriageCountException` | Adding a carriage would exceed locomotive capacity |
| `ExcessiveCarriageWeightException` | Adding a carriage would exceed towing weight limit |
| `CarriageRemovalException` | Attempting to remove a carriage not in the composition |
| `LocomotiveAdditionException` | Adding a locomotive when the max (3) is already reached |
| `LocomotiveRemovalException` | Removing a locomotive would leave insufficient capacity |
| `FileWriteException` | Failure during file output |
