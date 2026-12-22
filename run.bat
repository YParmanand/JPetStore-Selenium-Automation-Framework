
@echo off

echo =====================================
echo Starting JPetStore Automation Project
echo =====================================

cd /d "%WORKSPACE%"

echo Current Project Directory:
cd

echo Running Maven Tests...

call mvn clean test

echo =====================================
echo Test Execution Completed
echo =====================================

exit /b %ERRORLEVEL%
