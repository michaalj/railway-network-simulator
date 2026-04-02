# Usage

## Startup

Running `Projekt1.Main` immediately performs the following:

1. Generates 25 locomotives, 250 carriages, 100 stations, and 4 bidirectional connections per station.
2. Assembles 25 train compositions (each with 1 locomotive and 5–10 random carriages).
3. Starts all 25 trains concurrently.
4. Starts the background file writer (writes to `AppState.txt` every 5 seconds).
5. Displays the main menu and waits for input.

Train output (arrivals, speed warnings, breakdowns) prints to the console alongside menu prompts.

## Main Menu

Type a number and press Enter:

| Command | Action |
|---|---|
| `0` | Stop all trains and exit |
| `1` | Create a single locomotive |
| `2` | Create a single carriage (random type) |
| `3` | Remove an unattached locomotive by ID |
| `4` | Remove an unattached carriage by ID |
| `5` | Add a station by name |
| `6` | Add a bidirectional connection between two existing stations |
| `7` | Generate N locomotives |
| `8` | Generate N carriages (random types) |
| `9` | Generate N stations |
| `10` | Generate N bidirectional connections per station |
| `11` | Generate N complete train compositions (also generates stations, connections, locomotives, and carriages) |
| `12` | Display all unattached locomotives |
| `13` | Display all unattached carriages |
| `14` | Open the train composition submenu |
| `?` | Redisplay the menu |

## Train Composition Submenu

Accessed via main menu option `14`. Operations target a specific train selected by ID.

| Command | Action |
|---|---|
| `1` | Attach an unattached locomotive to a train |
| `2` | Attach an unattached carriage to a train |
| `3` | Trigger a breakdown on an operational train (stops its thread) |
| `4` | Start a single train's journey |
| `5` | Create a new train composition (select locomotive, start station, end station) |
| `6` | Start all trains |
| `7` | Display detailed information about a train |
| `8` | Stop all trains |
| `9` | Reload carriages (randomize cargo weights) |
| `10` | Remove a locomotive from a train |
| `11` | Remove a carriage from a train |
| `12` | Remove a train entirely (waits for it to stop, then returns carriages and locomotives to the unattached pools) |
| `13` | Resolve a breakdown (restarts the train's thread) |
| `0s` | Return to the main menu |
| `?s` | Redisplay the submenu |

## Entity Identification

Every entity has a unique string ID assigned at creation:

- Locomotives: `L1`, `L2`, `L3`, ...
- Carriages: prefix varies by type (`PAS`, `RES`, `POCZ`, `BagPocz`, `CH`, `TP`, `TC`, `MatC`, `MatCT`, `MatG`, `MatT`, `MW`) followed by a global counter.
- Trains: `Train1`, `Train2`, `Train3`, ...

When a menu operation asks for an ID, enter the full string (e.g., `Train5`, `L12`, `PAS34`).

## Train Display Format

Option `7` in the composition submenu prints:

```
TrainComposition [
  ID: Train1,
  speed: 62.4,
  maxTowingCapacity: 72000,
  maxCarriageCount: 18,
  maxElectricalCarriageCount: 12,
  remainingDistance: 430,
  % routeCompleted: 35,
  % segmentCompleted: 60,
  startStation: Station5,
  endStation: Station12,
  breakdown: false,
  Carriages: [...]
]
```

## State File

`AppState.txt` is written to the working directory. Each snapshot contains all trains sorted by remaining distance (descending), with carriages within each train sorted by weight (ascending). The file is appended every 5 seconds and is deleted and recreated on each program startup.
