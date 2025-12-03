package com.example.java25.basics;

/**
 * JEP 512: Compact Source Files and Instance Main Methods
 * 
 * This feature simplifies Java programs by:
 * - Allowing instance main() methods (no static required)
 * - Removing the need for explicit class declarations
 * - Providing IO class in java.lang for simple I/O
 * 
 * Note: The most compact form (no class wrapper) only works in single-file 
 * source-code programs. This demo shows the concepts in a traditional class.
 */
public class CompactSourceDemo {

    public static void run() {
        System.out.println("  === Compact Source Files Demo ===");
        System.out.println();
        
        demonstrateTraditionalVsCompact();
        demonstrateInstanceMain();
        demonstrateIOClass();
    }

    /**
     * Shows the difference between traditional and compact Java programs.
     */
    private static void demonstrateTraditionalVsCompact() {
        System.out.println("  Traditional Hello World (before Java 25):");
        System.out.println("  ─────────────────────────────────────────");
        System.out.println("    public class HelloWorld {");
        System.out.println("        public static void main(String[] args) {");
        System.out.println("            System.out.println(\"Hello, World!\");");
        System.out.println("        }");
        System.out.println("    }");
        System.out.println();
        
        System.out.println("  Compact Hello World (Java 25):");
        System.out.println("  ─────────────────────────────────────────");
        System.out.println("    void main() {");
        System.out.println("        IO.println(\"Hello, World!\");");
        System.out.println("    }");
        System.out.println();
        
        System.out.println("  ✓ No class declaration needed");
        System.out.println("  ✓ No 'public static' required");
        System.out.println("  ✓ No 'String[] args' parameter required");
        System.out.println("  ✓ Use IO.println() instead of System.out.println()");
        System.out.println();
    }

    /**
     * Demonstrates instance main method (non-static).
     */
    private static void demonstrateInstanceMain() {
        System.out.println("  Instance Main Methods:");
        System.out.println("  ─────────────────────────────────────────");
        
        // Instance main is possible in Java 25
        InstanceMainExample example = new InstanceMainExample();
        example.main();
        
        System.out.println();
    }

    /**
     * Demonstrates the new IO class from java.lang.
     */
    private static void demonstrateIOClass() {
        System.out.println("  The IO Class (java.lang.IO):");
        System.out.println("  ─────────────────────────────────────────");
        System.out.println("    // Available methods in IO class:");
        System.out.println("    IO.println(\"message\");    // Print with newline");
        System.out.println("    IO.print(\"message\");      // Print without newline");
        System.out.println("    String s = IO.readln();   // Read a line");
        System.out.println();
        System.out.println("    // IO is in java.lang - no import needed!");
        System.out.println();
        
        // Simulating IO usage
        System.out.println("  Example usage:");
        System.out.println("    void main() {");
        System.out.println("        IO.println(\"What is your name?\");");
        System.out.println("        String name = IO.readln();");
        System.out.println("        IO.println(\"Hello, \" + name + \"!\");");
        System.out.println("    }");
        System.out.println();
    }

    /**
     * Inner class demonstrating instance main method.
     */
    static class InstanceMainExample {
        private String greeting = "Hello from instance main!";

        // Instance main method - no static!
        void main() {
            System.out.println("    " + greeting);
            System.out.println("    ✓ This main() method is NOT static");
            System.out.println("    ✓ It can access instance fields directly");
        }
    }
}
