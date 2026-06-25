@echo off
echo ========================================
echo   LibraryNet - Compile ^& Run
echo ========================================
echo.

echo [1/2] Compiling...
javac -cp "src;lib/postgresql-42.7.3.jar" -d out src/models/*.java src/dsa/*.java src/filehandling/*.java src/services/*.java src/ui/*.java src/main/*.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Compilation failed!
    pause
    exit /b 1
)

echo [2/2] Running LibraryNet...
echo.
java -cp "out;lib/postgresql-42.7.3.jar" main.Main

pause
