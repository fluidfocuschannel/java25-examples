package com.example.java25.constructors;

import java.math.BigInteger;

/**
 * JEP 513: Flexible Constructor Bodies
 * 
 * This feature allows statements to execute BEFORE calling super() or this().
 * Previously, the first statement in a constructor HAD to be super() or this().
 * 
 * Benefits:
 * - Validate arguments before superclass construction
 * - Compute values to pass to superclass constructor
 * - Cleaner, more readable constructors
 * - Fail-fast before expensive allocations
 */
public class FlexibleConstructorDemo {

    public static void run() {
        System.out.println("  === Flexible Constructor Bodies Demo ===");
        System.out.println();
        
        demonstrateValidationBeforeSuper();
        demonstrateComputationBeforeSuper();
        demonstrateConditionalSuperCalls();
        demonstrateRecordConstructors();
    }

    /**
     * Example 1: Validation before super() call
     */
    private static void demonstrateValidationBeforeSuper() {
        System.out.println("  1. Validation Before super():");
        System.out.println("  ─────────────────────────────────────────");
        
        try {
            PositiveBigInteger valid = new PositiveBigInteger(42);
            System.out.println("    ✓ Created PositiveBigInteger: " + valid);
        } catch (IllegalArgumentException e) {
            System.out.println("    ✗ " + e.getMessage());
        }
        
        try {
            PositiveBigInteger invalid = new PositiveBigInteger(-5);
            System.out.println("    Created: " + invalid);
        } catch (IllegalArgumentException e) {
            System.out.println("    ✓ Validation caught: " + e.getMessage());
        }
        System.out.println();
    }

    /**
     * Example 2: Computation before super() call
     */
    private static void demonstrateComputationBeforeSuper() {
        System.out.println("  2. Computation Before super():");
        System.out.println("  ─────────────────────────────────────────");
        
        Rectangle rect = new Rectangle(5, 10);
        System.out.println("    Created Rectangle(5, 10)");
        System.out.println("    ✓ Area computed before super(): " + rect.getArea());
        System.out.println();
        
        System.out.println("    Code structure:");
        System.out.println("    ┌─────────────────────────────────────────┐");
        System.out.println("    │ public Rectangle(int w, int h) {        │");
        System.out.println("    │     int area = w * h;  // Compute FIRST │");
        System.out.println("    │     super(area);       // Then call     │");
        System.out.println("    │ }                                       │");
        System.out.println("    └─────────────────────────────────────────┘");
        System.out.println();
    }

    /**
     * Example 3: Conditional logic before super()
     */
    private static void demonstrateConditionalSuperCalls() {
        System.out.println("  3. Conditional Logic Before super():");
        System.out.println("  ─────────────────────────────────────────");
        
        CustomLogger debugLogger = new CustomLogger("debug");
        CustomLogger infoLogger = new CustomLogger("info");
        
        System.out.println("    CustomLogger(\"debug\") → level: " + debugLogger.getLevel());
        System.out.println("    CustomLogger(\"info\")  → level: " + infoLogger.getLevel());
        System.out.println();
        
        System.out.println("    ✓ Config parsing happens before super()");
        System.out.println();
    }

    /**
     * Example 4: Record constructors with validation
     */
    private static void demonstrateRecordConstructors() {
        System.out.println("  4. Record Constructors with Validation:");
        System.out.println("  ─────────────────────────────────────────");
        
        try {
            ValidatedPoint valid = new ValidatedPoint(10, 20);
            System.out.println("    ✓ Created ValidatedPoint: " + valid);
        } catch (IllegalArgumentException e) {
            System.out.println("    ✗ " + e.getMessage());
        }
        
        try {
            ValidatedPoint invalid = new ValidatedPoint(-5, 10);
            System.out.println("    Created: " + invalid);
        } catch (IllegalArgumentException e) {
            System.out.println("    ✓ Validation caught: " + e.getMessage());
        }
        System.out.println();
    }

    // ═══════════════════════════════════════════════════════════════════
    // Example Classes
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Demonstrates validation before calling super().
     * In Java 25, we can validate BEFORE passing to BigInteger.
     */
    static class PositiveBigInteger extends BigInteger {
        public PositiveBigInteger(long value) {
            // Java 25: Statements BEFORE super() are allowed!
            if (value <= 0) {
                throw new IllegalArgumentException("Value must be positive: " + value);
            }
            // Now call super with validated value
            super(Long.toString(value));
        }
    }

    /**
     * Base class for shapes.
     */
    static class Shape {
        private final int area;

        public Shape(int area) {
            this.area = area;
        }

        public int getArea() {
            return area;
        }
    }

    /**
     * Demonstrates computing a value before super().
     */
    static class Rectangle extends Shape {
        private final int width;
        private final int height;

        public Rectangle(int width, int height) {
            // Java 25: Compute area BEFORE calling super()
            // Previously, this required a static helper method
            int computedArea = width * height;
            
            // Validation can also happen here
            if (computedArea <= 0) {
                throw new IllegalArgumentException("Invalid dimensions");
            }
            
            super(computedArea);  // Now we can call super with computed value
            
            this.width = width;
            this.height = height;
        }
    }

    /**
     * Base logger class.
     */
    static class Logger {
        private final String level;

        public Logger(String level) {
            this.level = level;
        }

        public String getLevel() {
            return level;
        }
    }

    /**
     * Demonstrates conditional logic before super().
     */
    static class CustomLogger extends Logger {
        public CustomLogger(String config) {
            // Java 25: Process config BEFORE calling super()
            String level;
            if ("debug".equals(config)) {
                level = "DEBUG";
            } else if ("verbose".equals(config)) {
                level = "TRACE";
            } else {
                level = "INFO";
            }
            
            // Can even call helper methods
            level = normalizeLevel(level);
            
            super(level);
        }

        private static String normalizeLevel(String level) {
            return level.toUpperCase();
        }
    }

    /**
     * Record with validated constructor.
     */
    record ValidatedPoint(int x, int y) {
        // Compact constructor with validation
        public ValidatedPoint {
            // In Java 25, validation can be more flexible
            if (x < 0 || y < 0) {
                throw new IllegalArgumentException(
                    "Coordinates must be non-negative: (" + x + ", " + y + ")"
                );
            }
        }
        
        // Alternative constructor demonstrating flexible bodies
        public ValidatedPoint(int value) {
            // Compute before this()
            int adjusted = Math.abs(value);
            this(adjusted, adjusted);
        }
    }
}
