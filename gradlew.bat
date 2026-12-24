@echo off
setlocal
set "JAVA_HOME=C:\Program Files\Microsoft\jdk-17.0.21.103-hotspot"
set "JAVA_EXE=%JAVA_HOME%\bin\java.exe"
if not exist "%JAVA_EXE%" (
    set "JAVA_HOME=C:\Program Files\Android\Android Studio\jbr"
    set "JAVA_EXE=%JAVA_HOME%\bin\java.exe"
)
"%JAVA_EXE%" -Xmx64m -Xms64m -cp "C:\Gradle\gradle-8.9\lib\*" org.gradle.launcher.GradleMain -p "%~dp0." %*
