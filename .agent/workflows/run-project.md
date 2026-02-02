---
description: How to compile and run the RevConnect project
---

To run the RevConnect project, follow these steps:

1. Open a PowerShell terminal.
2. Run the following command to compile and start the application:

// turbo
```powershell
cd "c:\Users\HEMA\Documents\Downloads\RevConnect-dev\RevConnect-dev\src"; & "C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot\bin\javac.exe" -sourcepath . -d ../out Main.java; & "C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot\bin\java.exe" -cp ../out Main
```
