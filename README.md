# Grid Generation

Interactive Java console app that generates an **N×N grid** of random even numbers, displays it with row/column indices, and highlights a user-chosen value.

## Project structure

```
Grid-Generation/
├── pom.xml                          # Maven build & run configuration
├── run.bat                          # Windows script — compile & run (easiest)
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
| `run.bat` | One-click compile & run on Windows | **High** — fastest way to start |
| `pom.xml` | Build, package, and run with one command | **High** — dev workflow |

## How it works

1. User enters grid size **N** (≥ 1).
2. App fills an **N×N** array with random **even** integers from **2–20**.
3. Grid is printed with `00`, `01`, … column headers and row labels.
4. User picks an even number to **highlight** (shown as `[12]`).
5. App reports how many times that number appears.

## Requirements

- Java **JDK 17+** (required)
- Maven **3.6+** (optional)

---

## How to run the code

### Step 1 — Install Java (one-time setup)

1. Download **JDK 17** or newer from [Adoptium](https://adoptium.net/)
2. Run the installer and check **“Add to PATH”** (or **“Set JAVA_HOME”**)
3. Close and reopen your terminal (or Cursor)

Verify Java is installed:

```powershell
java -version
javac -version
```

Both commands should print a version number (e.g. `openjdk version "17"`).

---

### Step 2 — Run the full application

The app is made of **6 Java files** that compile together. The entry point is `GridAnalyzerApp`.

#### Option A — `run.bat` (recommended on Windows)

Open a terminal in the project folder:

```powershell
cd c:\Users\HP\Music\Grid-Generation
.\run.bat
```

This script compiles all source files into `out/` and starts the program automatically.

#### Option B — Manual compile and run (no Maven)

**Windows (PowerShell):**

```powershell
cd c:\Users\HP\Music\Grid-Generation
mkdir out -ErrorAction SilentlyContinue

javac -d out `
  src\main\java\com\gridgeneration\GridConstants.java `
  src\main\java\com\gridgeneration\GridAnalyzerApp.java `
  src\main\java\com\gridgeneration\service\GridGenerator.java `
  src\main\java\com\gridgeneration\service\GridStatistics.java `
  src\main\java\com\gridgeneration\ui\ConsolePrompt.java `
  src\main\java\com\gridgeneration\ui\GridPrinter.java

java -cp out com.gridgeneration.GridAnalyzerApp
```

**Linux / macOS:**

```bash
cd Grid-Generation
mkdir -p out

javac -d out \
  src/main/java/com/gridgeneration/GridConstants.java \
  src/main/java/com/gridgeneration/GridAnalyzerApp.java \
  src/main/java/com/gridgeneration/service/GridGenerator.java \
  src/main/java/com/gridgeneration/service/GridStatistics.java \
  src/main/java/com/gridgeneration/ui/ConsolePrompt.java \
  src/main/java/com/gridgeneration/ui/GridPrinter.java

java -cp out com.gridgeneration.GridAnalyzerApp
```

#### Option C — Maven

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.gridgeneration.GridAnalyzerApp"
```

Or build a runnable JAR:

```bash
mvn package
java -jar target/grid-generation-1.0.0.jar
```

---

### Step 3 — Use the interactive prompts

When the program starts, type your answers in the terminal:

| Step | Prompt | Valid input | Example |
|------|--------|-------------|---------|
| 1 | Array size (N×N) | Integer ≥ 1 | `3` |
| 2 | Number to highlight | Even number, 2–20 | `12` |

The app will:

1. Generate a random grid of even numbers
2. Print the grid with row and column labels
3. Re-print the grid with your chosen number highlighted as `[12]`
4. Report how many times that number appeared

---

### Troubleshooting

| Problem | Fix |
|---------|-----|
| `'java' is not recognized` | Install JDK 17+ and add it to PATH, then restart the terminal |
| `'javac' is not recognized` | Install the **JDK** (not just JRE) from Adoptium |
| `Compile failed` | Run commands from the project root (`Grid-Generation/`) |
| Maven not found | Use **Option A** or **Option B** instead — Maven is optional |

---

## Example session

```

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
