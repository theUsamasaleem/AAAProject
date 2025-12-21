@echo off
REM Build script for Algorithm Comparison Project
echo Building Algorithm Comparison Project...

REM Clean previous build
if exist bin (
    rmdir /s /q bin
)

REM Create build directory structure
mkdir bin\algorithms
mkdir bin\datastructures  
mkdir bin\datasets
mkdir bin\testing

echo Compiling Java source files...

REM Compile with proper classpath and output directory
javac -d bin -cp bin src\datastructures\*.java src\algorithms\*.java src\datasets\*.java src\testing\*.java

if %errorlevel% equ 0 (
    echo [SUCCESS] Compilation successful!
    echo.
    echo [INFO] Compiled files organized in:
    echo   - bin\algorithms\     : Algorithm implementations (.class files)
    echo   - bin\datastructures\ : Graph structure classes  
    echo   - bin\datasets\       : Dataset generator classes
    echo   - bin\testing\        : Testing framework classes
    echo.
    echo [RUN] To run the comparison:
    echo   java -cp bin testing.ThreeWayAlgorithmComparison
    echo.
) else (
    echo [ERROR] Compilation failed!
    echo Check your Java installation and source files.
)

pause