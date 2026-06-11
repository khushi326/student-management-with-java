#!/bin/bash
echo "Compiling Student Management System..."
javac -cp "lib/*" *.java
if [ $? -eq 0 ]; then
    echo "Compilation successful!"
else
    echo "Compilation failed."
fi
