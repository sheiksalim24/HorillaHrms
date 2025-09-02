@echo off
echo Starting Horilla HRMS Test Execution (Java Direct)...
echo.

REM Set classpath (you may need to adjust paths based on your Maven dependencies)
set CLASSPATH=target/classes;target/test-classes

REM Add Maven dependencies to classpath (this is a simplified version)
for %%i in (target\dependency\*.jar) do call set CLASSPATH=%%CLASSPATH%%;%%i

echo Running tests with Java directly...
java -cp "%CLASSPATH%" com.horilla.automation.TestRunner

echo.
echo Test execution completed!
pause