package com.example.java25.concurrency;

import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.ExecutionException;
import java.util.List;
import java.util.ArrayList;
import java.time.Duration;
import java.time.Instant;

/**
 * JEP 505: Structured Concurrency (Fifth Preview in Java 25)
 * 
 * Structured Concurrency treats related concurrent tasks as a single unit of work.
 * It ensures that:
 * - All subtasks complete before the scope exits
 * - If one fails, others are cancelled automatically
 * - Resources are properly cleaned up
 * - Error handling is coordinated
 * 
 * Note: This is a preview feature - compile and run with --enable-preview
 */
public class StructuredConcurrencyDemo {

    public static void run() {
        System.out.println("  === Structured Concurrency Demo ===");
        System.out.println();
        
        demonstrateBasicUsage();
        demonstrateParallelFetching();
        demonstrateErrorHandling();
        demonstrateComparisonWithTraditional();
    }

    /**
     * Basic structured concurrency usage.
     */
    private static void demonstrateBasicUsage() {
        System.out.println("  1. Basic Usage:");
        System.out.println("  ─────────────────────────────────────────");
        
        try (var scope = StructuredTaskScope.open()) {
            // Fork two concurrent tasks
            var task1 = scope.fork(() -> {
                Thread.sleep(100);
                return "Result from task 1";
            });
            
            var task2 = scope.fork(() -> {
                Thread.sleep(150);
                return "Result from task 2";
            });
            
            // Wait for both to complete
            scope.join();
            
            // Get results
            System.out.println("    Task 1: " + task1.get());
            System.out.println("    Task 2: " + task2.get());
            System.out.println("    ✓ Both tasks completed within scope");
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("    ✗ Interrupted: " + e.getMessage());
        }
        System.out.println();
    }

    /**
     * Parallel data fetching example.
     */
    private static void demonstrateParallelFetching() {
        System.out.println("  2. Parallel Data Fetching:");
        System.out.println("  ─────────────────────────────────────────");
        
        Instant start = Instant.now();
        
        try {
            DashboardData data = loadDashboard("user-123");
            
            Duration elapsed = Duration.between(start, Instant.now());
            
            System.out.println("    Dashboard loaded:");
            System.out.println("      User:     " + data.user());
            System.out.println("      Orders:   " + data.orders().size() + " items");
            System.out.println("      Settings: " + data.settings());
            System.out.println("    ✓ Total time: " + elapsed.toMillis() + "ms (parallel!)");
            System.out.println("      Sequential would take: ~450ms");
            
        } catch (Exception e) {
            System.out.println("    ✗ Error: " + e.getMessage());
        }
        System.out.println();
    }

    /**
     * Load dashboard data using structured concurrency.
     */
    private static DashboardData loadDashboard(String userId) throws InterruptedException {
        try (var scope = StructuredTaskScope.open()) {
            // Fork all three fetches concurrently
            var userTask = scope.fork(() -> fetchUser(userId));
            var ordersTask = scope.fork(() -> fetchOrders(userId));
            var settingsTask = scope.fork(() -> fetchSettings(userId));
            
            // Wait for all to complete
            scope.join();
            
            // Combine results
            return new DashboardData(
                userTask.get(),
                ordersTask.get(),
                settingsTask.get()
            );
        }
    }

    // Simulated service calls
    private static User fetchUser(String id) throws InterruptedException {
        Thread.sleep(150);  // Simulate network delay
        return new User(id, "John Doe", "john@example.com");
    }

    private static List<Order> fetchOrders(String userId) throws InterruptedException {
        Thread.sleep(200);  // Simulate network delay
        return List.of(
            new Order("ORD-001", "Laptop", 999.99),
            new Order("ORD-002", "Mouse", 49.99)
        );
    }

    private static Settings fetchSettings(String userId) throws InterruptedException {
        Thread.sleep(100);  // Simulate network delay
        return new Settings("dark", "en-US", true);
    }

    /**
     * Demonstrates error handling with structured concurrency.
     */
    private static void demonstrateErrorHandling() {
        System.out.println("  3. Error Handling (Fail-Fast):");
        System.out.println("  ─────────────────────────────────────────");
        
        try (var scope = StructuredTaskScope.open()) {
            var successTask = scope.fork(() -> {
                Thread.sleep(500);  // Takes longer
                return "Success";
            });
            
            var failingTask = scope.fork(() -> {
                Thread.sleep(100);  // Fails quickly
                throw new RuntimeException("Service unavailable");
            });
            
            scope.join();
            
            // This won't be reached if any task fails
            System.out.println("    Result: " + successTask.get());
            
        } catch (Exception e) {
            System.out.println("    ✓ Exception propagated: " + e.getMessage());
            System.out.println("    ✓ Other tasks were cancelled automatically");
        }
        System.out.println();
    }

    /**
     * Comparison with traditional approach.
     */
    private static void demonstrateComparisonWithTraditional() {
        System.out.println("  4. Comparison with Traditional Concurrency:");
        System.out.println("  ─────────────────────────────────────────");
        
        System.out.println("    Traditional (ExecutorService):");
        System.out.println("    ┌─────────────────────────────────────────────────────┐");
        System.out.println("    │ ExecutorService executor = ...;                     │");
        System.out.println("    │ Future<A> f1 = executor.submit(() -> fetchA());     │");
        System.out.println("    │ Future<B> f2 = executor.submit(() -> fetchB());     │");
        System.out.println("    │ try {                                               │");
        System.out.println("    │     A a = f1.get();                                 │");
        System.out.println("    │     B b = f2.get();  // What if f1 threw?           │");
        System.out.println("    │ } catch (Exception e) {                             │");
        System.out.println("    │     f1.cancel(true); // Manual cleanup!             │");
        System.out.println("    │     f2.cancel(true); // Easy to forget              │");
        System.out.println("    │ }                                                   │");
        System.out.println("    └─────────────────────────────────────────────────────┘");
        System.out.println();
        
        System.out.println("    Structured Concurrency (Java 25):");
        System.out.println("    ┌─────────────────────────────────────────────────────┐");
        System.out.println("    │ try (var scope = StructuredTaskScope.open()) {      │");
        System.out.println("    │     var t1 = scope.fork(() -> fetchA());            │");
        System.out.println("    │     var t2 = scope.fork(() -> fetchB());            │");
        System.out.println("    │     scope.join();                                   │");
        System.out.println("    │     return new Result(t1.get(), t2.get());          │");
        System.out.println("    │ }  // Automatic cleanup! Automatic cancellation!    │");
        System.out.println("    └─────────────────────────────────────────────────────┘");
        System.out.println();
        
        System.out.println("    Benefits:");
        System.out.println("      ✓ Clear scope boundaries");
        System.out.println("      ✓ Automatic resource cleanup");
        System.out.println("      ✓ Automatic cancellation on failure");
        System.out.println("      ✓ No orphaned threads");
        System.out.println("      ✓ Better debugging (task hierarchy visible)");
        System.out.println();
    }

    // ═══════════════════════════════════════════════════════════════════
    // Data Classes
    // ═══════════════════════════════════════════════════════════════════

    record User(String id, String name, String email) {}
    record Order(String orderId, String product, double price) {}
    record Settings(String theme, String locale, boolean notifications) {}
    record DashboardData(User user, List<Order> orders, Settings settings) {}
}
