@echo off
REM Clean all compiled files and generated outputs
echo Cleaning project...

if exist bin (
    rmdir /s /q bin
    echo [SUCCESS] Removed compiled .class files from bin\
)

if exist results\*.csv (
    del /q results\*.csv
    echo [SUCCESS] Removed CSV result files
)

echo.
echo [CLEAN] Project cleaned! 
echo   - All .class files removed
echo   - Generated CSV files removed
echo   - Source files and visualizations preserved
echo.
echo To rebuild: run build.bat
echo To run: run run.bat

pause