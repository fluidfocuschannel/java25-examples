#!/bin/bash
# Simple script to run Java 25 examples with preview features enabled

# Set Java 25 if it's installed via apt
if [ -d "/usr/lib/jvm/java-25-openjdk-amd64" ]; then
    export JAVA_HOME=/usr/lib/jvm/java-25-openjdk-amd64
    export PATH=$JAVA_HOME/bin:$PATH
fi

# Verify Java 25 is available
java_version=$(java -version 2>&1 | grep "version" | head -1)
echo "Using Java: $java_version"

# Compile if needed
if [ ! -d "target/classes" ] || [ "$(find src/main/java -type f -name '*.java' -newer target/classes 2>/dev/null)" ]; then
    echo "Compiling..."
    mvn clean compile
    if [ $? -ne 0 ]; then
        echo "Compilation failed!"
        exit 1
    fi
fi

# Run with preview features
echo "Running Java 25 examples..."
java --enable-preview -cp target/classes com.example.java25.Main
