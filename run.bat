@echo off
setlocal

cd /d "%~dp0"

where javac >nul 2>&1
if errorlevel 1 (
    echo Java JDK not found. Install Java 17+ and add it to PATH, then run this script again.
    echo Download: https://adoptium.net/
    exit /b 1
)

if not exist "out" mkdir out

echo Compiling...
javac -d out ^
  src\main\java\com\gridgeneration\GridConstants.java ^
  src\main\java\com\gridgeneration\GridAnalyzerApp.java ^
  src\main\java\com\gridgeneration\service\GridGenerator.java ^
  src\main\java\com\gridgeneration\service\GridStatistics.java ^
  src\main\java\com\gridgeneration\ui\ConsolePrompt.java ^
  src\main\java\com\gridgeneration\ui\GridPrinter.java

if errorlevel 1 (
    echo Compile failed.
    exit /b 1
)

echo.
echo Running Grid Generation...
echo.
java -cp out com.gridgeneration.GridAnalyzerApp
