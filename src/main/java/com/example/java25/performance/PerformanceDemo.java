package com.example.java25.performance;

import java.util.ArrayList;
import java.util.List;

/**
 * Java 25 Performance Features Demo
 * 
 * Covers:
 * - JEP 519: Compact Object Headers (Final)
 * - JEP 521: Generational Shenandoah (Final)
 * - JEP 514: AOT Command-Line Ergonomics (Final)
 * - JEP 515: AOT Method Profiling (Final)
 * 
 * Most of these are JVM-level features that work automatically
 * without code changes.
 */
public class PerformanceDemo {

    public static void run() {
        System.out.println("  === Performance Features Demo ===");
        System.out.println();
        
        demonstrateCompactObjectHeaders();
        demonstrateShenandoahGC();
        demonstrateAOTFeatures();
        demonstrateJFREnhancements();
    }

    /**
     * JEP 519: Compact Object Headers
     */
    private static void demonstrateCompactObjectHeaders() {
        System.out.println("  1. Compact Object Headers (JEP 519):");
        System.out.println("  ─────────────────────────────────────────");
        System.out.println("    What it does:");
        System.out.println("      • Reduces object header from 96-128 bits to 64 bits");
        System.out.println("      • Automatic - no code changes needed!");
        System.out.println("      • Less memory overhead per object");
        System.out.println("      • Fewer garbage collections");
        System.out.println();
        
        System.out.println("    Memory impact example:");
        System.out.println("    ┌─────────────────────────────────────────────────────┐");
        System.out.println("    │ // Creating 1 million small objects                 │");
        System.out.println("    │ List<Point> points = new ArrayList<>();             │");
        System.out.println("    │ for (int i = 0; i < 1_000_000; i++) {               │");
        System.out.println("    │     points.add(new Point(i, i));                    │");
        System.out.println("    │ }                                                   │");
        System.out.println("    │                                                     │");
        System.out.println("    │ Before: ~24 bytes header overhead per object        │");
        System.out.println("    │ After:  ~8 bytes header overhead per object         │");
        System.out.println("    │ Savings: ~16 MB for 1M objects!                     │");
        System.out.println("    └─────────────────────────────────────────────────────┘");
        System.out.println();
        
        // Demonstrate with actual allocation
        long beforeMem = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        
        List<SmallObject> objects = new ArrayList<>();
        for (int i = 0; i < 100_000; i++) {
            objects.add(new SmallObject(i));
        }
        
        long afterMem = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long used = (afterMem - beforeMem) / 1024;
        
        System.out.println("    Live demo:");
        System.out.println("      Created 100,000 SmallObject instances");
        System.out.println("      Memory used: ~" + used + " KB");
        System.out.println("      ✓ Compact headers enabled by default in Java 25");
        System.out.println();
        
        objects.clear();  // Allow GC
    }

    /**
     * JEP 521: Generational Shenandoah GC
     */
    private static void demonstrateShenandoahGC() {
        System.out.println("  2. Generational Shenandoah GC (JEP 521):");
        System.out.println("  ─────────────────────────────────────────");
        System.out.println("    What it is:");
        System.out.println("      • Low-pause garbage collector");
        System.out.println("      • Now with generational support");
        System.out.println("      • Pause times typically under 10ms");
        System.out.println();
        
        System.out.println("    When to use:");
        System.out.println("      • Latency-sensitive applications");
        System.out.println("      • Large heap sizes");
        System.out.println("      • Real-time systems");
        System.out.println("      • Gaming servers");
        System.out.println();
        
        System.out.println("    How to enable:");
        System.out.println("    ┌─────────────────────────────────────────────────────┐");
        System.out.println("    │ java -XX:+UseShenandoahGC MyApp                      │");
        System.out.println("    │                                                     │");
        System.out.println("    │ // With tuning options:                             │");
        System.out.println("    │ java -XX:+UseShenandoahGC                           │");
        System.out.println("    │      -XX:ShenandoahGCHeuristics=adaptive            │");
        System.out.println("    │      -Xms4g -Xmx4g                                  │");
        System.out.println("    │      MyApp                                          │");
        System.out.println("    └─────────────────────────────────────────────────────┘");
        System.out.println();
        
        System.out.println("    GC Comparison:");
        System.out.println("    ┌─────────────────┬────────────────┬────────────────┐");
        System.out.println("    │ Collector       │ Best For       │ Pause Times    │");
        System.out.println("    ├─────────────────┼────────────────┼────────────────┤");
        System.out.println("    │ G1 (default)    │ Throughput     │ ~50-200ms      │");
        System.out.println("    │ Shenandoah      │ Low latency    │ <10ms          │");
        System.out.println("    │ ZGC             │ Very large heap│ <1ms           │");
        System.out.println("    │ Serial          │ Small apps     │ Varies         │");
        System.out.println("    └─────────────────┴────────────────┴────────────────┘");
        System.out.println();
    }

    /**
     * AOT Features (JEP 514, 515)
     */
    private static void demonstrateAOTFeatures() {
        System.out.println("  3. AOT Enhancements (JEP 514, 515):");
        System.out.println("  ─────────────────────────────────────────");
        System.out.println("    JEP 514: AOT Command-Line Ergonomics");
        System.out.println("    ─────────────────────────────────────");
        System.out.println("      Simplifies creating AOT cache to a single command:");
        System.out.println();
        System.out.println("      Before (2 steps):");
        System.out.println("      ┌─────────────────────────────────────────────────────┐");
        System.out.println("      │ java -XX:AOTMode=record \\                           │");
        System.out.println("      │      -XX:AOTConfiguration=app.aotconf \\             │");
        System.out.println("      │      -cp app.jar MainClass                          │");
        System.out.println("      │                                                     │");
        System.out.println("      │ java -XX:AOTMode=create \\                           │");
        System.out.println("      │      -XX:AOTConfiguration=app.aotconf \\             │");
        System.out.println("      │      -XX:AOTCache=app.aot                           │");
        System.out.println("      └─────────────────────────────────────────────────────┘");
        System.out.println();
        System.out.println("      Java 25 (1 step):");
        System.out.println("      ┌─────────────────────────────────────────────────────┐");
        System.out.println("      │ java -XX:AOTCacheOutput=app.aot \\                   │");
        System.out.println("      │      -cp app.jar MainClass                          │");
        System.out.println("      └─────────────────────────────────────────────────────┘");
        System.out.println();
        
        System.out.println("    JEP 515: AOT Method Profiling");
        System.out.println("    ─────────────────────────────────────");
        System.out.println("      Collects execution profiles during training runs");
        System.out.println("      to improve future startup performance:");
        System.out.println();
        System.out.println("      ┌─────────────────────────────────────────────────────┐");
        System.out.println("      │ // Training run - collect profile data              │");
        System.out.println("      │ java -XX:AOTCacheOutput=app.aot \\                   │");
        System.out.println("      │      -XX:+AOTMethodProfiling \\                      │");
        System.out.println("      │      -cp app.jar MainClass                          │");
        System.out.println("      │                                                     │");
        System.out.println("      │ // Production run - use cached profiles             │");
        System.out.println("      │ java -XX:AOTCache=app.aot \\                         │");
        System.out.println("      │      -cp app.jar MainClass                          │");
        System.out.println("      └─────────────────────────────────────────────────────┘");
        System.out.println();
        
        System.out.println("    Benefits:");
        System.out.println("      ✓ Faster application startup");
        System.out.println("      ✓ Reduced warm-up time");
        System.out.println("      ✓ Lower memory footprint initially");
        System.out.println("      ✓ Better for containerized deployments");
        System.out.println();
    }

    /**
     * JFR Enhancements (JEP 509, 518, 520)
     */
    private static void demonstrateJFREnhancements() {
        System.out.println("  4. JFR Profiling Improvements:");
        System.out.println("  ─────────────────────────────────────────");
        
        System.out.println("    JEP 509: JFR CPU-Time Profiling (Experimental, Linux)");
        System.out.println("      • More accurate CPU profiling using kernel timer");
        System.out.println("      • Better visibility into where CPU time is spent");
        System.out.println();
        
        System.out.println("    JEP 518: JFR Cooperative Sampling");
        System.out.println("      • Improved stability when sampling thread stacks");
        System.out.println("      • Walks call stacks only at safepoints");
        System.out.println("      • Minimizes safepoint bias");
        System.out.println();
        
        System.out.println("    JEP 520: JFR Method Timing & Tracing");
        System.out.println("      • Record execution times for specific methods");
        System.out.println("      • No source code changes needed");
        System.out.println("      • Select methods via command-line, config, or JMX");
        System.out.println();
        
        System.out.println("    Usage Examples:");
        System.out.println("    ┌─────────────────────────────────────────────────────┐");
        System.out.println("    │ // Start recording with CPU time profiling          │");
        System.out.println("    │ java -XX:+FlightRecorder \\                          │");
        System.out.println("    │      -XX:StartFlightRecording=cpu-time=true \\       │");
        System.out.println("    │      MyApp                                          │");
        System.out.println("    │                                                     │");
        System.out.println("    │ // Method timing for specific package               │");
        System.out.println("    │ java -XX:+FlightRecorder \\                          │");
        System.out.println("    │      -XX:StartFlightRecording=method-timing=\\       │");
        System.out.println("    │          com.myapp.critical.* \\                     │");
        System.out.println("    │      MyApp                                          │");
        System.out.println("    │                                                     │");
        System.out.println("    │ // Save recording to file                           │");
        System.out.println("    │ java -XX:StartFlightRecording=\\                     │");
        System.out.println("    │      duration=60s,filename=recording.jfr \\          │");
        System.out.println("    │      MyApp                                          │");
        System.out.println("    └─────────────────────────────────────────────────────┘");
        System.out.println();
        
        System.out.println("    Analyze with JDK Mission Control:");
        System.out.println("      jmc  # Opens Mission Control GUI");
        System.out.println("      # Or analyze programmatically with jdk.jfr API");
        System.out.println();
    }

    // ═══════════════════════════════════════════════════════════════════
    // Supporting Classes
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Small object to demonstrate compact headers impact.
     */
    static class SmallObject {
        private final int value;

        SmallObject(int value) {
            this.value = value;
        }

        int getValue() {
            return value;
        }
    }
}
