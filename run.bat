@echo off
setlocal
cd /d "%~dp0"

rem Use JAVA_HOME, then PATH, then the JDK bundled with Android Studio.
set "BIN="
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" set "BIN=%JAVA_HOME%\bin\"
if not defined BIN (
    where javac >nul 2>nul && goto build
    if exist "%ProgramFiles%\Android\Android Studio\jbr\bin\javac.exe" set "BIN=%ProgramFiles%\Android\Android Studio\jbr\bin\"
)
if not defined BIN (
    echo No JDK found. Install one or set JAVA_HOME.
    exit /b 1
)

:build
"%BIN%javac" -d out -sourcepath ".;stubs" Dungeon.java Level1.java Player.java Story.java || exit /b 1
"%BIN%java" -cp out Dungeon
