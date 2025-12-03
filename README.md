# Java 25 Features Example Repository

A comprehensive Maven project demonstrating all major features introduced in Java 25 (LTS Release - September 2025).

## 📋 Table of Contents

- [Requirements](#requirements)
- [Quick Start](#quick-start)
- [Project Structure](#project-structure)
- [Features Covered](#features-covered)
- [Running Examples](#running-examples)
- [Feature Details](#feature-details)

## 🔧 Requirements

- **JDK 25** or later
- **Maven 3.9+**
- IDE with Java 25 support (IntelliJ IDEA 2025.3+, Eclipse 2025-09+, VS Code with latest Java extension)

## 🚀 Quick Start

```bash
# Clone the repository
git clone <repository-url>
cd java25-examples

# Build the project
mvn clean compile

# Run all examples - Choose one of:

# Option 1: Using the provided run script (RECOMMENDED)
./run.sh

# Option 2: Using Maven exec plugin (requires --enable-preview)
mvn compile exec:exec

# Option 3: Using Java directly
java --enable-preview -cp target/classes com.example.java25.Main
```

## 📁 Project Structure

```
java25-examples/
├── pom.xml                          # Maven configuration with Java 25
├── README.md                        # This file
├── examples/                        # Standalone runnable examples
│   ├── CompactHelloWorld.java       # Compact source file demo
│   └── InteractiveGreeting.java     # IO class demo
└── src/main/java/com/example/java25/
    ├── Main.java                    # Main entry point
    ├── basics/
    │   └── CompactSourceDemo.java   # JEP 512: Compact Source Files
    ├── constructors/
    │   └── FlexibleConstructorDemo.java  # JEP 513: Flexible Constructors
    ├── modules/
    │   └── ModuleImportDemo.java    # JEP 511: Module Imports
    ├── concurrency/
    │   ├── ScopedValuesDemo.java    # JEP 506: Scoped Values
    │   └── StructuredConcurrencyDemo.java  # JEP 505: Structured Concurrency
    ├── patterns/
    │   └── PrimitivePatternDemo.java  # JEP 507: Primitive Patterns
    ├── stablevalues/
    │   └── StableValuesDemo.java    # JEP 502: Stable Values
    ├── security/
    │   └── KeyDerivationDemo.java   # JEP 510: KDF API
    └── performance/
        └── PerformanceDemo.java     # JEP 519, 521: Performance Features
```

## ✨ Features Covered

### Final Features (Production Ready)

| JEP | Feature | Package |
|-----|---------|---------|
| 506 | Scoped Values | `concurrency` |
| 510 | Key Derivation Function API | `security` |
| 511 | Module Import Declarations | `modules` |
| 512 | Compact Source Files & Instance Main | `basics` |
| 513 | Flexible Constructor Bodies | `constructors` |
| 514 | AOT Command-Line Ergonomics | `performance` |
| 515 | AOT Method Profiling | `performance` |
| 518 | JFR Cooperative Sampling | `performance` |
| 519 | Compact Object Headers | `performance` |
| 520 | JFR Method Timing & Tracing | `performance` |
| 521 | Generational Shenandoah | `performance` |

### Preview Features (--enable-preview required)

| JEP | Feature | Package |
|-----|---------|---------|
| 470 | PEM Encodings | `security` |
| 502 | Stable Values | `stablevalues` |
| 505 | Structured Concurrency (5th Preview) | `concurrency` |
| 507 | Primitive Types in Patterns (3rd Preview) | `patterns` |

### Incubator/Experimental

| JEP | Feature | Notes |
|-----|---------|-------|
| 508 | Vector API (10th Incubator) | SIMD operations |
| 509 | JFR CPU-Time Profiling | Linux only |

## 🏃 Running Examples

### Run All Examples

```bash
# Using the run script (RECOMMENDED - simplest)
./run.sh

# Using Maven with exec:exec goal
mvn compile exec:exec

# Using Java directly
java --enable-preview -cp target/classes com.example.java25.Main
```

**Note**: `mvn exec:java` doesn't support passing JVM flags like `--enable-preview`, so use `mvn exec:exec` or the `./run.sh` script instead.

### Run Compact Source Files (No Build Required!)

```bash
# Run directly from source (Java 25 feature!)
java --enable-preview --source 25 examples/CompactHelloWorld.java

# Interactive example
java --enable-preview --source 25 examples/InteractiveGreeting.java
```

### Run with Shenandoah GC

```bash
mvn compile exec:java -Pshenandoah
# Or:
java --enable-preview -XX:+UseShenandoahGC -cp target/classes com.example.java25.Main
```

### Create AOT Cache

```bash
# Single command in Java 25!
java --enable-preview -XX:AOTCacheOutput=app.aot \
     -cp target/classes com.example.java25.Main

# Run with cache
java --enable-preview -XX:AOTCache=app.aot \
     -cp target/classes com.example.java25.Main
```

### Run Tests

```bash
mvn test
```

## 📖 Feature Details

### 1. Compact Source Files (JEP 512)

Write simpler Java programs:

```java
// Before Java 25
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello!");
    }
}

// Java 25
void main() {
    IO.println("Hello!");
}
```

### 2. Flexible Constructor Bodies (JEP 513)

Code before `super()` is now allowed:

```java
public class Rectangle extends Shape {
    public Rectangle(int width, int height) {
        // Validate BEFORE super() - now allowed!
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Invalid dimensions");
        }
        int area = width * height;
        super(area);
    }
}
```

### 3. Module Import Declarations (JEP 511)

Import entire modules:

```java
import module java.base;  // All java.base packages!

// Now use anything: List, Map, Files, Path, etc.
```

### 4. Scoped Values (JEP 506)

Thread-safe alternative to ThreadLocal:

```java
private static final ScopedValue<User> CURRENT_USER = ScopedValue.newInstance();

ScopedValue.where(CURRENT_USER, user).run(() -> {
    // Access CURRENT_USER.get() anywhere in this scope
    processRequest();
});
// Automatic cleanup!
```

### 5. Structured Concurrency (JEP 505)

Concurrent tasks as a unit:

```java
try (var scope = StructuredTaskScope.open()) {
    var user = scope.fork(() -> fetchUser());
    var orders = scope.fork(() -> fetchOrders());
    scope.join();
    return new Response(user.get(), orders.get());
}  // Automatic cleanup and cancellation!
```

### 6. Primitive Types in Patterns (JEP 507)

Pattern matching with primitives:

```java
switch (obj) {
    case int i when i > 0 -> "Positive: " + i;
    case int i when i < 0 -> "Negative: " + i;
    case double d -> "Double: " + d;
    default -> "Other";
}
```

### 7. Stable Values (JEP 502)

Deferred immutability:

```java
private final StableValue<Logger> logger = StableValue.of();

Logger getLogger() {
    return logger.orElseSet(() -> Logger.create(MyClass.class));
}
// Thread-safe, lazy, optimized like final!
```

## 🔧 Maven Configuration

Key settings in `pom.xml`:

```xml
<properties>
    <maven.compiler.source>25</maven.compiler.source>
    <maven.compiler.target>25</maven.compiler.target>
</properties>

<plugin>
    <artifactId>maven-compiler-plugin</artifactId>
    <configuration>
        <release>25</release>
        <compilerArgs>
            <arg>--enable-preview</arg>
        </compilerArgs>
    </configuration>
</plugin>
```

## 📚 Resources

- [JDK 25 Release Notes](https://www.oracle.com/java/technologies/javase/25-relnote-issues.html)
- [OpenJDK Project JDK 25](https://openjdk.org/projects/jdk/25/)
- [Java SE 25 API Documentation](https://docs.oracle.com/en/java/javase/25/)
- [JEP Index](https://openjdk.org/jeps/)

## 📄 License

This project is provided for educational purposes. Feel free to use and modify as needed.

---

*Created for Java 25 LTS Release - September 2025*
