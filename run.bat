@echo off
REM Run the algorithm comparison after building
echo Running Algorithm Comparison...

if not exist bin (
    echo [ERROR] No compiled files found. Running build first...
    call build.bat
    if %errorlevel% neq 0 (
        echo Build failed. Cannot run comparison.
        pause
        exit /b 1
    )
)

echo.
echo [RUN] Executing Three-Way Algorithm Comparison...
echo.

java -cp bin testing.ThreeWayAlgorithmComparison

if %errorlevel% equ 0 (
    echo.
    echo [SUCCESS] Comparison completed successfully!
    echo.
    echo [INFO] Check generated files:
    echo   - results\three_way_algorithm_comparison.csv
    echo   - visualizations\*.png (run Python scripts to generate)
    echo.
) else (
    echo [ERROR] Execution failed!
)

pause