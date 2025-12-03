package com.example.java25.patterns;

/**
 * JEP 507: Primitive Types in Patterns, instanceof, and switch (Third Preview)
 * 
 * This feature extends pattern matching to work with primitive types.
 * Previously, pattern matching only worked with reference types.
 * 
 * Benefits:
 * - Direct matching on primitives without boxing
 * - Cleaner switch expressions with primitives
 * - Unified pattern matching across all types
 * - Preparation for Project Valhalla's value types
 * 
 * Note: This is a preview feature - compile and run with --enable-preview
 */
public class PrimitivePatternDemo {

    public static void run() {
        System.out.println("  === Primitive Types in Patterns Demo ===");
        System.out.println();
        
        demonstrateInstanceofWithPrimitives();
        demonstrateSwitchWithPrimitives();
        demonstrateGuardedPatterns();
        demonstrateRecordPatterns();
        demonstrateTypeConversions();
    }

    /**
     * Using instanceof with primitive types.
     */
    private static void demonstrateInstanceofWithPrimitives() {
        System.out.println("  1. instanceof with Primitives:");
        System.out.println("  ─────────────────────────────────────────");
        
        Object[] values = {42, 3.14, 100L, "hello", true};
        
        for (Object obj : values) {
            String description = describeWithInstanceof(obj);
            System.out.println("    " + obj + " → " + description);
        }
        System.out.println();
    }

    private static String describeWithInstanceof(Object obj) {
        // Java 25: instanceof works with primitives!
        if (obj instanceof int i) {
            return "int value: " + i + " (doubled: " + (i * 2) + ")";
        } else if (obj instanceof double d) {
            return "double value: " + d + " (rounded: " + Math.round(d) + ")";
        } else if (obj instanceof long l) {
            return "long value: " + l;
        } else if (obj instanceof boolean b) {
            return "boolean value: " + b;
        } else if (obj instanceof String s) {
            return "String value: \"" + s + "\"";
        } else {
            return "unknown type";
        }
    }

    /**
     * Switch expressions with primitive patterns.
     */
    private static void demonstrateSwitchWithPrimitives() {
        System.out.println("  2. Switch with Primitive Patterns:");
        System.out.println("  ─────────────────────────────────────────");
        
        Object[] values = {42, 3.14159, "text", true};
        
        for (Object obj : values) {
            String result = switch (obj) {
                case int i    -> "Integer: " + i;
                case double d -> String.format("Double: %.2f", d);
                case String s -> "String: \"" + s + "\" (len=" + s.length() + ")";
                case boolean b -> "Boolean: " + b;
                default       -> "Other: " + obj.getClass().getSimpleName();
            };
            System.out.println("    " + result);
        }
        System.out.println();
    }

    /**
     * Guarded patterns with when clause.
     */
    private static void demonstrateGuardedPatterns() {
        System.out.println("  3. Guarded Patterns (when clause):");
        System.out.println("  ─────────────────────────────────────────");
        
        Integer[] codes = {-5, 0, 42, 100, 404, 500};
        
        for (Integer code : codes) {
            String category = switch (code) {
                case int n when n < 0     -> "Negative: " + n;
                case int n when n == 0    -> "Zero";
                case int n when n < 100   -> "Small positive: " + n;
                case int n when n < 200   -> "Medium: " + n;
                case int n when n >= 400  -> "Error code: " + n;
                default                   -> "Other: " + code;
            };
            System.out.println("    " + code + " → " + category);
        }
        System.out.println();
    }

    /**
     * Combining record patterns with primitive matching.
     */
    private static void demonstrateRecordPatterns() {
        System.out.println("  4. Record Patterns with Primitives:");
        System.out.println("  ─────────────────────────────────────────");
        
        Object[] shapes = {
            new Point(5, 10),
            new Point(7, 7),
            new Circle(0, 0, 5),
            new Rectangle(0, 0, 10, 20),
            "not a shape"
        };
        
        for (Object shape : shapes) {
            String desc = switch (shape) {
                case Point(int x, int y) when x == y 
                    -> "Point on diagonal at (" + x + ", " + y + ")";
                case Point(int x, int y) 
                    -> "Point at (" + x + ", " + y + ")";
                case Circle(int x, int y, int r) when r > 10 
                    -> "Large circle at (" + x + ", " + y + ") r=" + r;
                case Circle(int x, int y, int r) 
                    -> "Circle at (" + x + ", " + y + ") r=" + r;
                case Rectangle(int x, int y, int w, int h) 
                    -> "Rectangle " + w + "x" + h + " at (" + x + ", " + y + ")";
                default 
                    -> "Not a shape: " + shape;
            };
            System.out.println("    " + desc);
        }
        System.out.println();
    }

    /**
     * Type conversions in patterns.
     */
    private static void demonstrateTypeConversions() {
        System.out.println("  5. Type Conversions in Patterns:");
        System.out.println("  ─────────────────────────────────────────");
        
        // Matching boxed types to primitives
        Number[] numbers = {42, 3.14, 100L, 2.5f};
        
        for (Number num : numbers) {
            String result = switch (num) {
                case Integer i -> "Integer → int: " + i;
                case Double d  -> "Double → double: " + d;
                case Long l    -> "Long → long: " + l;
                case Float f   -> "Float → float: " + f;
                default        -> "Other Number: " + num;
            };
            System.out.println("    " + result);
        }
        
        System.out.println();
        System.out.println("    Key Points:");
        System.out.println("    ✓ Primitives work in instanceof and switch");
        System.out.println("    ✓ No explicit unboxing needed");
        System.out.println("    ✓ Guards (when) work with primitive patterns");
        System.out.println("    ✓ Can combine with record patterns");
        System.out.println();
    }

    // ═══════════════════════════════════════════════════════════════════
    // Supporting Records
    // ═══════════════════════════════════════════════════════════════════

    record Point(int x, int y) {}
    record Circle(int x, int y, int radius) {}
    record Rectangle(int x, int y, int width, int height) {}
}
