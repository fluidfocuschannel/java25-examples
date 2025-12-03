package com.example.java25;

import com.example.java25.basics.*;
import com.example.java25.constructors.*;
import com.example.java25.modules.*;
import com.example.java25.concurrency.*;
import com.example.java25.patterns.*;
import com.example.java25.stablevalues.*;
import com.example.java25.security.*;
import com.example.java25.performance.*;

/**
 * Main entry point demonstrating all Java 25 features.
 * 
 * Java 25 is an LTS (Long-Term Support) release with 18 JEPs.
 * 
 * Run with: mvn compile exec:java
 * Or: java --enable-preview -cp target/classes com.example.java25.Main
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║           Java 25 Features Examples Repository               ║");
        System.out.println("║                  LTS Release - September 2025                ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        System.out.println();

        // 1. Compact Source Files and Instance Main Methods (JEP 512)
        runExample("1. Compact Source Files (JEP 512)", CompactSourceDemo::run);

        // 2. Flexible Constructor Bodies (JEP 513)
        runExample("2. Flexible Constructor Bodies (JEP 513)", FlexibleConstructorDemo::run);

        // 3. Module Import Declarations (JEP 511)
        runExample("3. Module Import Declarations (JEP 511)", ModuleImportDemo::run);

        // 4. Scoped Values (JEP 506)
        runExample("4. Scoped Values (JEP 506)", ScopedValuesDemo::run);

        // 5. Structured Concurrency (JEP 505 - Preview)
        runExample("5. Structured Concurrency (JEP 505)", StructuredConcurrencyDemo::run);

        // 6. Primitive Types in Patterns (JEP 507 - Preview)
        runExample("6. Primitive Types in Patterns (JEP 507)", PrimitivePatternDemo::run);

        // 7. Stable Values (JEP 502 - Preview)
        runExample("7. Stable Values (JEP 502)", StableValuesDemo::run);

        // 8. Key Derivation Function API (JEP 510)
        runExample("8. Key Derivation Function API (JEP 510)", KeyDerivationDemo::run);

        // 9. Performance Features
        runExample("9. Performance Features (JEP 519, 521)", PerformanceDemo::run);

        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    All Examples Completed!                   ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
    }

    private static void runExample(String title, Runnable example) {
        System.out.println("┌──────────────────────────────────────────────────────────────┐");
        System.out.println("│ " + padRight(title, 60) + " │");
        System.out.println("└──────────────────────────────────────────────────────────────┘");
        
        try {
            example.run();
        } catch (Exception e) {
            System.out.println("  ⚠ Example requires preview features or specific runtime:");
            System.out.println("    " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        
        System.out.println();
    }

    private static String padRight(String s, int n) {
        return String.format("%-" + n + "s", s);
    }
}
