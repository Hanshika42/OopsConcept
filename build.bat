
@echo off
setlocal

echo ================================
echo   CHENNAI RIDE HAILING SYSTEM
echo   BUILDING PROJECT
echo ================================

if not exist src (
    echo ERROR: src folder not found.
    exit /b 1
)

if not exist out mkdir out

if exist sources.txt del sources.txt

for /r src %%f in (*.java) do (
    echo "%%f" >> sources.txt
)

echo.
echo Compiling Java files...

javac -d out @sources.txt

if errorlevel 1 (
    echo.
    echo BUILD FAILED!
    del sources.txt
    exit /b 1
)

del sources.txt

echo.
echo BUILD SUCCESSFUL!
echo.

java -cp out com.ridehailing.app.Main

endlocal
