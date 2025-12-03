package com.example.java25;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.lang.ScopedValue;
import java.lang.StableValue;
import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * JUnit 5 tests demonstrating Java 25 features.
 * Run with: mvn test
 * 
 * Note: These tests require --enable-preview for preview features.
 */
class Java25FeaturesTest {

    // ═══════════════════════════════════════════════════════════════════
    // JEP 513: Flexible Constructor Bodies Tests
    // ═══════════════════════════════════════════════════════════════════

    @Test
    @DisplayName("Flexible constructors allow validation before super()")
    void testFlexibleConstructorValidation() {
        // Valid case
        assertDoesNotThrow(() -> new PositiveNumber(42));
        
        // Invalid case - validation happens before super()
        assertThrows(IllegalArgumentException.class, 
            () -> new PositiveNumber(-5));
    }

    @Test
    @DisplayName("Flexible constructors allow computation before super()")
    void testFlexibleConstructorComputation() {
        Rectangle rect = new Rectangle(5, 10);
        assertEquals(50, rect.getArea());
    }

    // ═══════════════════════════════════════════════════════════════════
    // JEP 506: Scoped Values Tests
    // ═══════════════════════════════════════════════════════════════════

    private static final ScopedValue<String> TEST_USER = ScopedValue.newInstance();

    @Test
    @DisplayName("Scoped values are accessible within scope")
    void testScopedValueWithinScope() {
        ScopedValue.where(TEST_USER, "testuser").run(() -> {
            assertEquals("testuser", TEST_USER.get());
            assertTrue(TEST_USER.isBound());
        });
    }

    @Test
    @DisplayName("Scoped values are not accessible outside scope")
    void testScopedValueOutsideScope() {
        assertFalse(TEST_USER.isBound());
        assertEquals("default", TEST_USER.orElse("default"));
    }

    @Test
    @DisplayName("Nested scoped values work correctly")
    void testNestedScopedValues() {
        ScopedValue.where(TEST_USER, "outer").run(() -> {
            assertEquals("outer", TEST_USER.get());
            
            ScopedValue.where(TEST_USER, "inner").run(() -> {
                assertEquals("inner", TEST_USER.get());
            });
            
            // Back to outer
            assertEquals("outer", TEST_USER.get());
        });
    }

    @Test
    @DisplayName("ScopedValue.orElse does not accept null in Java 25")
    void testScopedValueOrElseNullBehavior() {
        // In Java 25, orElse(null) throws NullPointerException
        assertThrows(NullPointerException.class, () -> {
            TEST_USER.orElse(null);
        });
    }

    // ═══════════════════════════════════════════════════════════════════
    // JEP 505: Structured Concurrency Tests (Preview)
    // ═══════════════════════════════════════════════════════════════════

    @Test
    @DisplayName("Structured concurrency runs tasks in parallel")
    void testStructuredConcurrencyBasic() throws InterruptedException {
        try (var scope = StructuredTaskScope.open()) {
            var task1 = scope.fork(() -> {
                Thread.sleep(50);
                return "result1";
            });
            
            var task2 = scope.fork(() -> {
                Thread.sleep(50);
                return "result2";
            });
            
            scope.join();
            
            assertEquals("result1", task1.get());
            assertEquals("result2", task2.get());
        }
    }

    @Test
    @DisplayName("Structured concurrency cleans up on scope exit")
    void testStructuredConcurrencyCleanup() throws InterruptedException {
        AtomicInteger completedCount = new AtomicInteger(0);
        
        try (var scope = StructuredTaskScope.open()) {
            scope.fork(() -> {
                completedCount.incrementAndGet();
                return "done";
            });
            scope.join();
        }
        
        assertEquals(1, completedCount.get());
    }

    // ═══════════════════════════════════════════════════════════════════
    // JEP 502: Stable Values Tests (Preview)
    // ═══════════════════════════════════════════════════════════════════

    @Test
    @DisplayName("Stable values are set lazily")
    void testStableValueLazyInit() {
        AtomicInteger callCount = new AtomicInteger(0);
        StableValue<String> stable = StableValue.of();
        
        // Not set yet
        assertNull(stable.orElse(null));
        
        // Set on first access
        String value1 = stable.orElseSet(() -> {
            callCount.incrementAndGet();
            return "computed";
        });
        
        // Second access - supplier not called
        String value2 = stable.orElseSet(() -> {
            callCount.incrementAndGet();
            return "different";
        });
        
        assertEquals("computed", value1);
        assertEquals("computed", value2);
        assertEquals(1, callCount.get());
    }

    @Test
    @DisplayName("Stable values are thread-safe")
    void testStableValueThreadSafety() throws InterruptedException {
        StableValue<Integer> stable = StableValue.of();
        AtomicInteger callCount = new AtomicInteger(0);
        
        // Multiple threads competing
        Thread[] threads = new Thread[10];
        Integer[] results = new Integer[10];
        
        for (int i = 0; i < 10; i++) {
            final int idx = i;
            threads[i] = new Thread(() -> {
                results[idx] = stable.orElseSet(() -> {
                    callCount.incrementAndGet();
                    return 42;
                });
            });
        }
        
        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();
        
        // All threads got same value
        for (Integer result : results) {
            assertEquals(42, result);
        }
        
        // Supplier called exactly once
        assertEquals(1, callCount.get());
    }

    // ═══════════════════════════════════════════════════════════════════
    // JEP 507: Primitive Types in Patterns Tests (Preview)
    // ═══════════════════════════════════════════════════════════════════

    @Test
    @DisplayName("Pattern matching works with primitive int")
    void testPrimitivePatternInt() {
        Object obj = 42;
        
        String result = switch (obj) {
            case int i -> "int: " + i;
            case double d -> "double: " + d;
            default -> "other";
        };
        
        assertEquals("int: 42", result);
    }

    @Test
    @DisplayName("Pattern matching works with primitive double")
    void testPrimitivePatternDouble() {
        Object obj = 3.14;
        
        String result = switch (obj) {
            case int i -> "int: " + i;
            case double d -> "double: " + d;
            default -> "other";
        };
        
        assertEquals("double: 3.14", result);
    }

    @Test
    @DisplayName("Guarded patterns work with primitives")
    void testGuardedPrimitivePattern() {
        Integer code = -5;
        
        String result = switch (code) {
            case int n when n > 0 -> "positive";
            case int n when n < 0 -> "negative";
            default -> "zero";
        };
        
        assertEquals("negative", result);
    }

    @Test
    @DisplayName("instanceof works with primitives")
    void testInstanceofWithPrimitive() {
        Object obj = 100;
        
        if (obj instanceof int i) {
            assertEquals(100, i);
            assertEquals(200, i * 2);
        } else {
            fail("Should match int pattern");
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    // Helper Classes for Tests
    // ═══════════════════════════════════════════════════════════════════

    static class BaseNumber {
        private final long value;
        
        BaseNumber(long value) {
            this.value = value;
        }
        
        long getValue() {
            return value;
        }
    }

    static class PositiveNumber extends BaseNumber {
        PositiveNumber(long value) {
            // Flexible constructor: validate before super()!
            if (value <= 0) {
                throw new IllegalArgumentException("Value must be positive: " + value);
            }
            super(value);
        }
    }

    static class Shape {
        private final int area;
        
        Shape(int area) {
            this.area = area;
        }
        
        int getArea() {
            return area;
        }
    }

    static class Rectangle extends Shape {
        Rectangle(int width, int height) {
            // Flexible constructor: compute before super()!
            int computedArea = width * height;
            super(computedArea);
        }
    }
}
