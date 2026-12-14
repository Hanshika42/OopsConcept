#!/bin/bash

echo "================================"
echo " CHENNAI RIDE HAILING SYSTEM"
echo " BUILDING PROJECT"
echo "================================"

mkdir -p out

find src -name "*.java" > sources.txt

echo "Compiling Java files..."

javac -d out @sources.txt

if [ $? -ne 0 ]; then
    echo "BUILD FAILED!"
    rm -f sources.txt
    exit 1
fi

rm -f sources.txt

echo "BUILD SUCCESSFUL!"

java -cp out com.ridehailing.app.Main