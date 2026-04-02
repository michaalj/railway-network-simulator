# Setup and Run

## Prerequisites

- JDK 11 or later

No external dependencies, build tools, or frameworks are required. The project uses only the Java standard library.

## Project Layout

```
src/main/java/Projekt1/
├── Main.java
├── Carriages/       (14 files)
├── Composition/     (1 file)
├── Station/         (4 files)
├── Service/         (2 files)
├── Interface/       (2 files)
└── Exceptions/      (8 files)
```

## Compilation

From the project root directory:

```bash
# Create output directory
mkdir -p out

# Compile all source files
javac -d out $(find src/main/java -name "*.java")
```

Alternatively, if using a flat glob:

```bash
javac -d out src/main/java/Projekt1/**/*.java src/main/java/Projekt1/Main.java
```

## Running

```bash
java -cp out Projekt1.Main
```

### Default Startup Behavior

`Main.main()` performs three actions in sequence:

1. Generates 25 train compositions across 100 stations with 4 bidirectional connections per station.
2. Starts all 25 trains concurrently (each on its own thread).
3. Opens the interactive CLI menu.

The background file writer thread also starts automatically, persisting simulation state to `AppState.txt` in the working directory every 5 seconds.

## Output Files

- `AppState.txt` — created in the working directory at startup. Contains periodic snapshots of all train states (sorted by remaining distance). The file is deleted and recreated on each run, then appended to continuously.

## Stopping

Enter `0` at the main menu prompt to stop all trains and exit the program. The file writer thread will also terminate.
