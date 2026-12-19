# LabTrack

a starting point for developing GUI for LabTrack

```sh
# for linux and mac
export _JAVA_AWT_WM_NONREPARENTING=1
mkdir -p build
javac -d build Task.java TaskManager.java LabTrack.java
java -cp build LabTrack
```

```sh
# for windows
set _JAVA_AWT_WM_NONREPARENTING=1
if not exist build mkdir build
javac -d build Task.java TaskManager.java LabTrack.java
if errorlevel 1 exit /b 1
java -cp build LabTrack
```
