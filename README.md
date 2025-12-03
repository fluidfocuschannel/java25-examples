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

## 🔍 Features Explained

This section gives a concise, practical description of each Java 25 feature showcased in the repository, why it matters, and a short example or usage note where helpful.

- **JEP 506 — Scoped Values**
    - What: A safer alternative to `ThreadLocal` for passing per-task context. Scoped values are immutable bindings that exist only for the lifetime of a scope and are propagated to child tasks.
    - Why it matters: Cleaner context passing for concurrent code and virtual threads; reduces leaks and accidental sharing.
    - Quick example: `ScopedValue.where(CURRENT_USER, user).run(() -> processRequest());`

- **JEP 502 — Stable Values (preview)**
    - What: Deferred, safely-published values that behave like `final` once initialized, but can be computed lazily.
    - Why it matters: Low-overhead, thread-safe lazy initialization without synchronization boilerplate.
    - Quick example: `logger.orElseSet(() -> Logger.create(MyClass.class));`

- **JEP 505 — Structured Concurrency (preview)**
    - What: Treats groups of related concurrent tasks as a single unit (a scope). It simplifies life-cycle management, cancellation, and error handling for related tasks.
    - Why it matters: Makes concurrent code more readable and safer by ensuring child tasks are joined and cleaned up automatically.
    - Quick example: `try (var scope = StructuredTaskScope.open()) { var f = scope.fork(() -> load()); scope.join(); f.resultNow(); }`

- **JEP 507 — Primitive Types in Patterns (preview)**
    - What: Extends pattern matching to work directly with primitive values (e.g., `int`, `double`) in switches and patterns.
    - Why it matters: More concise pattern code without boxing overhead.
    - Quick example: `case int i when i > 0 -> "positive";`

- **JEP 511 — Module Import Declarations**
    - What: Allows importing modules directly in source files (e.g., `import module java.base;`).
    - Why it matters: Reduces repetitive imports when many classes from the same module are used and makes module-level dependencies explicit.

- **JEP 512 — Compact Source Files & Instance Main Methods**
    - What: Compact source files simplify small programs by removing class boilerplate and permitting instance `main()` in compact sources.
    - Why it matters: Excellent for examples, learning, scripts and small utilities.
    - Quick example: `void main() { IO.println("Hello!"); }`

- **JEP 513 — Flexible Constructor Bodies**
    - What: Allows executing statements before calling `super()`/`this()` in constructors, enabling early validation or computation.
    - Why it matters: Safer constructors and more natural validation patterns.

- **JEP 514 — AOT Command-Line Ergonomics**
    - What: Simplifies AOT cache creation and usage with clearer, shorter JVM flags (e.g., `-XX:AOTCacheOutput=app.aot`).
    - Why it matters: Makes AOT workflows easier for faster startup and improved production performance.

- **JEP 515 — AOT Method Profiling**
    - What: Collects fine-grained method profiles during training runs to improve the quality of generated or AOT code.
    - Why it matters: Better warm-up and startup performance when using AOT.

- **JEP 518 — JFR Cooperative Sampling**
    - What: Improves Java Flight Recorder sampling by using cooperative sampling to reduce safepoint overhead.
    - Why it matters: More accurate profiling with lower runtime overhead.

- **JEP 519 — Compact Object Headers**
    - What: Reduces object header size for many-objects workloads, lowering memory usage and improving locality.
    - Why it matters: Better memory efficiency for object-heavy applications.

- **JEP 520 — JFR Method Timing & Tracing**
    - What: Adds method-level timing and tracing controls to JFR for more precise performance instrumentation.
    - Why it matters: Easier hotspot analysis without heavy instrumentation.

- **JEP 521 — Generational Shenandoah**
    - What: Brings generational strategies to the Shenandoah GC for improved throughput and pause behavior.
    - Why it matters: Better GC performance in large-heap, low-latency environments.

- **JEP 510 — Key Derivation Function (KDF) API**
    - What: Standard KDF API in the JDK to derive keys securely from passwords and other material.
    - Why it matters: Secure, standard key derivation without third-party libraries or ad-hoc code.

- **JEP 470 — PEM Encodings (preview/incubator area)**
    - What: Support for PEM-encoded material in the JDK cryptography APIs.
    - Why it matters: Simplifies loading keys/certificates commonly found in TLS and PKI setups.

> Notes:
- Items marked **(preview)** require running with `--enable-preview` (this project compiles preview code with the compiler configured accordingly).
- To run examples that exercise preview APIs, use the `./run.sh` script, `mvn compile exec:exec`, or run Java directly with `--enable-preview`.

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

## 📚 References

Authoritative references used to verify feature names, status (final/preview/incubator), and details:

- JEP Index: https://openjdk.org/jeps/
- JDK 25 project page (OpenJDK): https://openjdk.org/projects/jdk/25/
- Java SE 25 API (Oracle): https://docs.oracle.com/en/java/javase/25/
- JDK 25 Release Notes (Oracle): https://www.oracle.com/java/technologies/javase/25-relnote-issues.html

Direct JEP pages (reference links for the JEPs covered in this repo):

- JEP 470 — PEM Encodings: https://openjdk.org/jeps/470
- JEP 502 — Stable Values: https://openjdk.org/jeps/502
- JEP 505 — Structured Concurrency: https://openjdk.org/jeps/505
- JEP 506 — Scoped Values: https://openjdk.org/jeps/506
- JEP 507 — Primitive Types in Patterns: https://openjdk.org/jeps/507
- JEP 510 — Key Derivation Function (KDF) API: https://openjdk.org/jeps/510
- JEP 511 — Module Import Declarations: https://openjdk.org/jeps/511
- JEP 512 — Compact Source Files & Instance Main Methods: https://openjdk.org/jeps/512
- JEP 513 — Flexible Constructor Bodies: https://openjdk.org/jeps/513
- JEP 514 — AOT Command-Line Ergonomics: https://openjdk.org/jeps/514
- JEP 515 — AOT Method Profiling: https://openjdk.org/jeps/515
- JEP 518 — JFR Cooperative Sampling: https://openjdk.org/jeps/518
- JEP 519 — Compact Object Headers: https://openjdk.org/jeps/519
- JEP 520 — JFR Method Timing & Tracing: https://openjdk.org/jeps/520
- JEP 521 — Generational Shenandoah: https://openjdk.org/jeps/521
- JEP 508 — Vector API (Incubator): https://openjdk.org/jeps/508
- JEP 509 — JFR CPU-Time Profiling (Incubator/Experimental): https://openjdk.org/jeps/509

Use these links as the authoritative source for implementation details, preview flags, and examples. When a feature is marked **(preview)** in this README, that status is confirmed from the corresponding JEP page.

## 📄 License

This project is provided for educational purposes. Feel free to use and modify as needed.

---

*Created for Java 25 LTS Release - September 2025*
