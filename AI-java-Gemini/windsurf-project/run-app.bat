@echo off
echo Starting Spring AI Application with Google Gemini...
echo.

REM Set JAVA_HOME if not set
if "%JAVA_HOME%"=="" (
    echo Warning: JAVA_HOME not set, using java from PATH
    set JAVA_CMD=java
) else (
    set JAVA_CMD="%JAVA_HOME%\bin\java"
)

REM Create classpath
set CLASSPATH=target\classes
for %%i in (target\dependency\*.jar) do call :addcp %%i
goto :run

:addcp
set CLASSPATH=%CLASSPATH%;%1
goto :eof

:run
echo Compiling Java files...
javac -cp "target\dependency\*" -d target\classes src\main\java\com\example\*.java src\main\java\com\example\controller\*.java src\main\java\com\example\service\*.java

if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Starting application...
%JAVA_CMD% -cp "%CLASSPATH%" com.example.SpringbootAppApplication

pause
