@echo off
setlocal

cd /d "%~dp0"

javac -cp "..\..\..\..\..\bin;..\..\..\..\..\src" -d "..\..\..\..\..\bin" AuthHistoryVerificationRunner.java
if errorlevel 1 exit /b 1

java -cp "..\..\..\..\..\bin;..\..\..\..\..\lib\sqlite-jdbc-3.51.2.0.jar" com.thayhoang.quanly.test.AuthHistoryVerificationRunner
