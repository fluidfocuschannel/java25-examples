package com.example.java25.stablevalues;

import java.lang.StableValue;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * JEP 502: Stable Values (Preview in Java 25)
 * 
 * Stable Values provide deferred immutability - lazy initialization with
 * the performance benefits of final fields.
 * 
 * Key benefits:
 * - Lazy initialization (computed on first access)
 * - Thread-safe (at-most-once assignment guaranteed)
 * - JVM optimizations (constant folding after assignment)
 * - Better startup performance (defer expensive initialization)
 * 
 * Note: This is a preview feature - compile and run with --enable-preview
 */
public class StableValuesDemo {

    public static void run() {
        System.out.println("  === Stable Values Demo ===");
        System.out.println();
        
        demonstrateBasicUsage();
        demonstrateLazyInitialization();
        demonstrateThreadSafety();
        demonstrateApplicationStartup();
        demonstrateComparison();
    }

    /**
     * Basic stable value usage.
     */
    private static void demonstrateBasicUsage() {
        System.out.println("  1. Basic Usage:");
        System.out.println("  ─────────────────────────────────────────");
        
        // Create a stable value
        StableValue<String> stableValue = StableValue.of();
        
        System.out.println("    Before assignment:");
        System.out.println("      Is set? " + (stableValue.orElse(null) != null));
        
        // Set the value lazily
        String value = stableValue.orElseSet(() -> {
            System.out.println("      Computing value...");
            return "Hello, Stable Values!";
        });
        
        System.out.println("    After first access: " + value);
        
        // Second access - supplier NOT called again
        String value2 = stableValue.orElseSet(() -> {
            System.out.println("      This will NOT print!");
            return "Different value";
        });
        
        System.out.println("    Second access: " + value2);
        System.out.println("    ✓ Same value returned, supplier not called again");
        System.out.println();
    }

    /**
     * Demonstrates lazy initialization pattern.
     */
    private static void demonstrateLazyInitialization() {
        System.out.println("  2. Lazy Initialization Pattern:");
        System.out.println("  ─────────────────────────────────────────");
        
        ExpensiveService service = new ExpensiveService();
        
        System.out.println("    Service created (nothing initialized yet)");
        System.out.println("    Calling getLogger() first time...");
        
        Logger logger1 = service.getLogger();
        System.out.println("    Got logger: " + logger1.getName());
        
        System.out.println("    Calling getLogger() second time...");
        Logger logger2 = service.getLogger();
        System.out.println("    Got logger: " + logger2.getName());
        
        System.out.println("    Same instance? " + (logger1 == logger2));
        System.out.println();
    }

    /**
     * Demonstrates thread safety of stable values.
     */
    private static void demonstrateThreadSafety() {
        System.out.println("  3. Thread Safety:");
        System.out.println("  ─────────────────────────────────────────");
        
        StableValue<Integer> stableInt = StableValue.of();
        AtomicInteger callCount = new AtomicInteger(0);
        CountDownLatch latch = new CountDownLatch(1);
        List<Integer> results = new ArrayList<>();
        
        // Create multiple threads that try to set the value
        int threadCount = 5;
        Thread[] threads = new Thread[threadCount];
        
        for (int i = 0; i < threadCount; i++) {
            final int threadNum = i;
            threads[i] = new Thread(() -> {
                try {
                    latch.await();  // Wait for signal
                    Integer value = stableInt.orElseSet(() -> {
                        callCount.incrementAndGet();
                        return threadNum * 100;
                    });
                    synchronized (results) {
                        results.add(value);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            threads[i].start();
        }
        
        // Release all threads at once
        latch.countDown();
        
        // Wait for all threads
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        System.out.println("    " + threadCount + " threads competed to set value");
        System.out.println("    Supplier called: " + callCount.get() + " time(s)");
        System.out.println("    All threads got: " + results.get(0));
        System.out.println("    ✓ At-most-once assignment guaranteed");
        System.out.println();
    }

    /**
     * Application startup optimization pattern.
     */
    private static void demonstrateApplicationStartup() {
        System.out.println("  4. Application Startup Optimization:");
        System.out.println("  ─────────────────────────────────────────");
        
        System.out.println("    Traditional (eager):");
        System.out.println("    ┌─────────────────────────────────────────────────────┐");
        System.out.println("    │ class App {                                         │");
        System.out.println("    │     // All initialized at class load time!         │");
        System.out.println("    │     final Database db = new Database();            │");
        System.out.println("    │     final Cache cache = new Cache();               │");
        System.out.println("    │     final Logger logger = new Logger();            │");
        System.out.println("    │ }                                                   │");
        System.out.println("    └─────────────────────────────────────────────────────┘");
        System.out.println();
        
        System.out.println("    Stable Values (deferred):");
        System.out.println("    ┌─────────────────────────────────────────────────────┐");
        System.out.println("    │ class App {                                         │");
        System.out.println("    │     StableValue<Database> db = StableValue.of();   │");
        System.out.println("    │     StableValue<Cache> cache = StableValue.of();   │");
        System.out.println("    │                                                     │");
        System.out.println("    │     Database getDb() {                              │");
        System.out.println("    │         return db.orElseSet(Database::new);        │");
        System.out.println("    │     }  // Initialized only when needed!            │");
        System.out.println("    │ }                                                   │");
        System.out.println("    └─────────────────────────────────────────────────────┘");
        System.out.println();
        
        // Demonstrate with actual code
        Application app = new Application();
        System.out.println("    App created (services not initialized)");
        
        long start = System.nanoTime();
        // Access only the services we need
        app.getOrderService();
        long elapsed = (System.nanoTime() - start) / 1_000_000;
        
        System.out.println("    Accessed OrderService: " + elapsed + "ms");
        System.out.println("    ✓ UserService NOT initialized (not needed)");
        System.out.println();
    }

    /**
     * Comparison with other approaches.
     */
    private static void demonstrateComparison() {
        System.out.println("  5. Comparison with Other Approaches:");
        System.out.println("  ─────────────────────────────────────────");
        System.out.println("    ┌─────────────────┬───────────────────────────────────┐");
        System.out.println("    │ Approach        │ Characteristics                   │");
        System.out.println("    ├─────────────────┼───────────────────────────────────┤");
        System.out.println("    │ final field     │ ✓ Optimized  ✗ Eager init         │");
        System.out.println("    │ Mutable + null  │ ✗ Not thread-safe  ✗ Not optimized│");
        System.out.println("    │ volatile + DCL  │ ✓ Thread-safe  ✗ Complex code     │");
        System.out.println("    │ StableValue     │ ✓ Optimized  ✓ Thread-safe  ✓ Lazy│");
        System.out.println("    └─────────────────┴───────────────────────────────────┘");
        System.out.println();
    }

    // ═══════════════════════════════════════════════════════════════════
    // Supporting Classes
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Example service with lazy-initialized logger.
     */
    static class ExpensiveService {
        private final StableValue<Logger> logger = StableValue.of();

        public Logger getLogger() {
            return logger.orElseSet(() -> {
                System.out.println("      [Creating logger...]");
                return new Logger("ExpensiveService");
            });
        }
    }

    static class Logger {
        private final String name;
        
        Logger(String name) {
            this.name = name;
        }
        
        String getName() {
            return name;
        }
    }

    /**
     * Application with multiple deferred services.
     */
    static class Application {
        private final StableValue<OrderService> orderService = StableValue.of();
        private final StableValue<UserService> userService = StableValue.of();

        OrderService getOrderService() {
            return orderService.orElseSet(() -> {
                simulateExpensiveInit("OrderService");
                return new OrderService();
            });
        }

        UserService getUserService() {
            return userService.orElseSet(() -> {
                simulateExpensiveInit("UserService");
                return new UserService();
            });
        }

        private void simulateExpensiveInit(String name) {
            try {
                Thread.sleep(50);  // Simulate expensive initialization
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    static class OrderService {}
    static class UserService {}
}
