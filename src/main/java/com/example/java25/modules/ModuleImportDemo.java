package com.example.java25.modules;

// Traditional imports (still valid)
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

// Java 25: Module imports would look like this:
// import module java.base;   // Imports ALL packages from java.base
// import module java.sql;    // Imports ALL packages from java.sql

/**
 * JEP 511: Module Import Declarations
 * 
 * This feature allows importing all packages from a module with a single statement.
 * Instead of multiple package imports, you can use:
 * 
 *   import module java.base;
 * 
 * Benefits:
 * - Reduces import clutter
 * - Easier for beginners (no need to know package structure)
 * - Simplifies using modular libraries
 * - Works even if your code isn't in a module
 */
public class ModuleImportDemo {

    public static void run() {
        System.out.println("  === Module Import Declarations Demo ===");
        System.out.println();
        
        demonstrateTraditionalImports();
        demonstrateModuleImports();
        demonstrateConflictResolution();
        demonstrateCommonModules();
    }

    /**
     * Shows traditional import style.
     */
    private static void demonstrateTraditionalImports() {
        System.out.println("  1. Traditional Imports (Before Java 25):");
        System.out.println("  ─────────────────────────────────────────");
        System.out.println("    import java.util.List;");
        System.out.println("    import java.util.ArrayList;");
        System.out.println("    import java.util.Map;");
        System.out.println("    import java.util.HashMap;");
        System.out.println("    import java.util.Set;");
        System.out.println("    import java.util.HashSet;");
        System.out.println("    import java.util.stream.Collectors;");
        System.out.println("    import java.util.function.Function;");
        System.out.println("    import java.util.function.Predicate;");
        System.out.println("    import java.io.IOException;");
        System.out.println("    import java.nio.file.Files;");
        System.out.println("    import java.nio.file.Path;");
        System.out.println("    // ... and many more!");
        System.out.println();
    }

    /**
     * Shows new module import style.
     */
    private static void demonstrateModuleImports() {
        System.out.println("  2. Module Imports (Java 25):");
        System.out.println("  ─────────────────────────────────────────");
        System.out.println("    import module java.base;");
        System.out.println();
        System.out.println("    // That's it! Now you have access to:");
        System.out.println("    //   - java.util.*");
        System.out.println("    //   - java.io.*");
        System.out.println("    //   - java.nio.*");
        System.out.println("    //   - java.time.*");
        System.out.println("    //   - java.math.*");
        System.out.println("    //   - java.lang.*");
        System.out.println("    //   - java.net.*");
        System.out.println("    //   - java.text.*");
        System.out.println("    //   - java.util.stream.*");
        System.out.println("    //   - java.util.function.*");
        System.out.println("    //   - ... and everything else in java.base!");
        System.out.println();
        
        // Demonstrate usage
        List<String> items = new ArrayList<>();
        items.add("Java");
        items.add("25");
        items.add("Features");
        
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "One");
        map.put(2, "Two");
        
        String result = items.stream()
            .map(String::toUpperCase)
            .collect(Collectors.joining(" "));
        
        System.out.println("    Example: " + result);
        System.out.println("    ✓ All classes available with single module import");
        System.out.println();
    }

    /**
     * Shows how to handle naming conflicts.
     */
    private static void demonstrateConflictResolution() {
        System.out.println("  3. Conflict Resolution:");
        System.out.println("  ─────────────────────────────────────────");
        System.out.println("    // When two modules have same class name:");
        System.out.println("    import module java.base;");
        System.out.println("    import module java.sql;");
        System.out.println();
        System.out.println("    // Both have 'Date' class - must resolve:");
        System.out.println("    import java.util.Date;  // Explicit import wins");
        System.out.println();
        System.out.println("    // Now in code:");
        System.out.println("    Date utilDate = new Date();           // java.util.Date");
        System.out.println("    java.sql.Date sqlDate = ...;          // Fully qualified");
        System.out.println();
        
        // Demonstrate with actual code
        java.util.Date utilDate = new java.util.Date();
        java.sql.Date sqlDate = new java.sql.Date(System.currentTimeMillis());
        
        System.out.println("    ✓ util.Date: " + utilDate.getClass().getName());
        System.out.println("    ✓ sql.Date:  " + sqlDate.getClass().getName());
        System.out.println();
    }

    /**
     * Shows commonly used modules.
     */
    private static void demonstrateCommonModules() {
        System.out.println("  4. Common Modules to Import:");
        System.out.println("  ─────────────────────────────────────────");
        System.out.println("    ┌────────────────────┬──────────────────────────────────┐");
        System.out.println("    │ Module             │ Contains                         │");
        System.out.println("    ├────────────────────┼──────────────────────────────────┤");
        System.out.println("    │ java.base          │ Core classes (util, io, nio...)  │");
        System.out.println("    │ java.sql           │ JDBC, database connectivity      │");
        System.out.println("    │ java.desktop       │ AWT, Swing, accessibility        │");
        System.out.println("    │ java.logging       │ Logging API                      │");
        System.out.println("    │ java.net.http      │ HTTP Client API                  │");
        System.out.println("    │ java.xml           │ XML processing                   │");
        System.out.println("    │ java.compiler      │ Compiler API                     │");
        System.out.println("    │ java.se            │ ALL standard modules combined    │");
        System.out.println("    └────────────────────┴──────────────────────────────────┘");
        System.out.println();
        System.out.println("    // Pro tip: Import java.se to get everything!");
        System.out.println("    import module java.se;");
        System.out.println();
    }
}
