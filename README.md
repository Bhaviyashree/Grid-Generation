# Grid Generation

Interactive Java console app that generates an **N×N grid** of random even numbers, displays it with row/column indices, and highlights a user-chosen value.

## Project structure

```
Grid-Generation/
├── pom.xml                          # Maven build & run configuration
├── .gitignore                       # Ignores compiled files, IDE, OS junk
├── README.md                        # This file
└── src/
    └── main/
        └── java/
            └── com/
                └── gridgeneration/
                    ├── GridAnalyzerApp.java   # Main entry — orchestrates the flow
                    ├── GridConstants.java     # Shared limits (size, value range)
                    ├── service/
                    │   ├── GridGenerator.java # Creates random even-number grids
                    │   └── GridStatistics.java# Counts target value occurrences
                    └── ui/
                        ├── ConsolePrompt.java # Validates user input from stdin
                        └── GridPrinter.java   # Formats and prints the grid
```

## Folder roles

| Folder / file | Purpose | Impact |
|---------------|---------|--------|
| `GridAnalyzerApp.java` | Wires input → generate → print → highlight → count | **High** — start here |
| `service/` | Core logic (no I/O) | **High** — reusable, testable |
| `ui/` | Console input/output only | **Medium** — presentation layer |
| `GridConstants.java` | Single source of truth for bounds | **Medium** — easy to tune |
| `pom.xml` | Build, package, and run with one command | **High** — dev workflow |

## How it works

1. User enters grid size **N** (≥ 1).
2. App fills an **N×N** array with random **even** integers from **2–20**.
3. Grid is printed with `00`, `01`, … column headers and row labels.
4. User picks an even number to **highlight** (shown as `[12]`).
5. App reports how many times that number appears.

## Requirements

- Java **17+**
- Maven **3.6+** (optional but recommended)

## Build & run

**With Maven:**

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.gridgeneration.GridAnalyzerApp"
```

Or package and run the JAR:

```bash
mvn package
java -jar target/grid-generation-1.0.0.jar
```

**Without Maven:**

```bash
javac -d out src/main/java/com/gridgeneration/*.java src/main/java/com/gridgeneration/service/*.java src/main/java/com/gridgeneration/ui/*.java
java -cp out com.gridgeneration.GridAnalyzerApp
```

## Example session

```
[Enter array size (for NxN array): 3

Generated 2D array:
   00 01 02
   +---+---+---+
00 |  8 | 14 |  6 |
   +---+---+---+
01 | 12 |  4 | 18 |
   +---+---+---+
02 | 10 | 16 |  2 |
   +---+---+---+
Enter a number to highlight (even number 2-20): 12

Array with 12 highlighted:
   ...
Number 12 appeared 1 time(s)
```

## Design notes

- **Separation of concerns**: generation, statistics, printing, and prompts live in separate classes.
- **Package layout**: `service` = domain logic, `ui` = console I/O, root package = app bootstrap + constants.
- **No external dependencies**: plain Java standard library only.
