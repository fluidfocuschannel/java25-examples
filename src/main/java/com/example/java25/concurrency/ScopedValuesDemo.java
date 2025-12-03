package com.example.java25.concurrency;

import java.lang.ScopedValue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * JEP 506: Scoped Values (Final in Java 25)
 * 
 * Scoped Values provide a modern, thread-safe alternative to ThreadLocal.
 * They are especially useful with virtual threads and structured concurrency.
 * 
 * Key differences from ThreadLocal:
 * - Immutable within scope
 * - Automatically cleaned up when scope exits
 * - Inherited by child threads within the scope
 * - More efficient for virtual threads
 * 
 * Note in Java 25: ScopedValue.orElse() no longer accepts null!
 */
public class ScopedValuesDemo {

    // Declare scoped values (similar to ThreadLocal declaration)
    private static final ScopedValue<String> CURRENT_USER = ScopedValue.newInstance();
    private static final ScopedValue<RequestContext> REQUEST_CONTEXT = ScopedValue.newInstance();

    public static void run() {
        System.out.println("  === Scoped Values Demo ===");
        System.out.println();
        
        demonstrateBasicUsage();
        demonstrateNestedScopes();
        demonstrateWebFrameworkPattern();
        demonstrateOrElseBehavior();
        demonstrateComparison();
    }

    /**
     * Basic usage of scoped values.
     */
    private static void demonstrateBasicUsage() {
        System.out.println("  1. Basic Scoped Value Usage:");
        System.out.println("  ─────────────────────────────────────────");
        
        // Bind a value and run code within that scope
        ScopedValue.where(CURRENT_USER, "alice")
            .run(() -> {
                System.out.println("    Inside scope:");
                System.out.println("      Current user: " + CURRENT_USER.get());
                processRequest();
            });
        
        // Outside the scope, the value is not accessible
        System.out.println("    Outside scope:");
        System.out.println("      Is bound? " + CURRENT_USER.isBound());
        System.out.println();
    }

    private static void processRequest() {
        // Value is accessible anywhere in the call stack within the scope
        System.out.println("      In processRequest(): " + CURRENT_USER.get());
    }

    /**
     * Demonstrates nested scopes.
     */
    private static void demonstrateNestedScopes() {
        System.out.println("  2. Nested Scopes:");
        System.out.println("  ─────────────────────────────────────────");
        
        ScopedValue.where(CURRENT_USER, "outer-user")
            .run(() -> {
                System.out.println("    Outer scope: " + CURRENT_USER.get());
                
                // Nested scope with different value
                ScopedValue.where(CURRENT_USER, "inner-user")
                    .run(() -> {
                        System.out.println("    Inner scope: " + CURRENT_USER.get());
                    });
                
                // Back to outer scope value
                System.out.println("    After inner: " + CURRENT_USER.get());
            });
        System.out.println();
    }

    /**
     * Real-world example: Web framework request context.
     */
    private static void demonstrateWebFrameworkPattern() {
        System.out.println("  3. Web Framework Pattern:");
        System.out.println("  ─────────────────────────────────────────");
        
        // Simulate incoming request
        RequestContext context = new RequestContext(
            "req-12345",
            "bob",
            "/api/orders"
        );
        
        // Framework binds context at request entry point
        ScopedValue.where(REQUEST_CONTEXT, context)
            .run(() -> {
                System.out.println("    Request handling started");
                
                // Service layer can access context without parameters
                OrderService.processOrder();
                
                // Database layer can also access it
                DatabaseService.executeQuery();
                
                System.out.println("    Request handling completed");
            });
        System.out.println();
    }

    /**
     * Demonstrates orElse behavior (Java 25: null not allowed!)
     */
    private static void demonstrateOrElseBehavior() {
        System.out.println("  4. orElse() Behavior (Java 25 Change):");
        System.out.println("  ─────────────────────────────────────────");
        
        // When not bound, use orElse with a default value
        String user = CURRENT_USER.orElse("guest");
        System.out.println("    Unbound value with orElse: " + user);
        
        // Java 25 change: null is NOT allowed as argument to orElse()!
        System.out.println();
        System.out.println("    ⚠ Java 25 Change:");
        System.out.println("      CURRENT_USER.orElse(null) → throws NullPointerException!");
        System.out.println("      Always provide non-null default value.");
        System.out.println();
        
        // Correct usage
        ScopedValue.where(CURRENT_USER, "john")
            .run(() -> {
                String boundUser = CURRENT_USER.orElse("default");
                System.out.println("    Bound value: " + boundUser);
            });
        System.out.println();
    }

    /**
     * Comparison with ThreadLocal.
     */
    private static void demonstrateComparison() {
        System.out.println("  5. ScopedValue vs ThreadLocal:");
        System.out.println("  ─────────────────────────────────────────");
        System.out.println("    ┌──────────────────────┬──────────────────────────────────┐");
        System.out.println("    │ Feature              │ ThreadLocal     │ ScopedValue    │");
        System.out.println("    ├──────────────────────┼─────────────────┼────────────────┤");
        System.out.println("    │ Mutability           │ Mutable         │ Immutable      │");
        System.out.println("    │ Lifecycle            │ Manual remove() │ Automatic      │");
        System.out.println("    │ Inheritance          │ InheritableTL   │ Built-in       │");
        System.out.println("    │ Virtual threads      │ Poor perf       │ Optimized      │");
        System.out.println("    │ Memory leaks         │ Common risk     │ Not possible   │");
        System.out.println("    │ Scope visibility     │ Unbounded       │ Clearly bounded│");
        System.out.println("    └──────────────────────┴─────────────────┴────────────────┘");
        System.out.println();
        
        System.out.println("    ThreadLocal (problematic with virtual threads):");
        System.out.println("    ┌─────────────────────────────────────────────────────┐");
        System.out.println("    │ ThreadLocal<User> ctx = new ThreadLocal<>();        │");
        System.out.println("    │ ctx.set(user);                                      │");
        System.out.println("    │ try {                                               │");
        System.out.println("    │     process();                                      │");
        System.out.println("    │ } finally {                                         │");
        System.out.println("    │     ctx.remove();  // Easy to forget!               │");
        System.out.println("    │ }                                                   │");
        System.out.println("    └─────────────────────────────────────────────────────┘");
        System.out.println();
        
        System.out.println("    ScopedValue (clean and safe):");
        System.out.println("    ┌─────────────────────────────────────────────────────┐");
        System.out.println("    │ ScopedValue<User> ctx = ScopedValue.newInstance();  │");
        System.out.println("    │ ScopedValue.where(ctx, user).run(() -> {            │");
        System.out.println("    │     process();                                      │");
        System.out.println("    │ });  // Automatic cleanup!                          │");
        System.out.println("    └─────────────────────────────────────────────────────┘");
        System.out.println();
    }

    // ═══════════════════════════════════════════════════════════════════
    // Supporting Classes
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Request context for web framework example.
     */
    record RequestContext(String requestId, String userId, String path) {}

    /**
     * Simulated order service.
     */
    static class OrderService {
        static void processOrder() {
            // Access request context without passing as parameter
            RequestContext ctx = REQUEST_CONTEXT.get();
            System.out.println("      OrderService: Processing for user " + ctx.userId());
            System.out.println("        Request ID: " + ctx.requestId());
        }
    }

    /**
     * Simulated database service.
     */
    static class DatabaseService {
        static void executeQuery() {
            // Context is available deep in the call stack
            RequestContext ctx = REQUEST_CONTEXT.get();
            System.out.println("      DatabaseService: Query for request " + ctx.requestId());
        }
    }
}
