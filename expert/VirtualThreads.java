/**
 * ============================================================================
 * VIRTUAL THREADS AND STRUCTURED CONCURRENCY - Java 21 Features
 * ============================================================================
 * Virtual threads for lightweight concurrency and structured concurrency APIs.
 * 
 * @author Hareram Ray
 * @version 1.0
 * @since 2026-01-11
 */
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class VirtualThreads {

    public static void main(String[] args) throws Exception {
        
        // =====================================================================
        // SECTION 1: VIRTUAL THREADS BASICS
        // =====================================================================
        System.out.println("=".repeat(60));
        System.out.println("SECTION 1: VIRTUAL THREADS BASICS");
        System.out.println("=".repeat(60));
        
        // Creating virtual threads (3 ways)
        
        // Method 1: Thread.startVirtualThread()
        Thread vt1 = Thread.startVirtualThread(() -> {
            System.out.println("Virtual thread 1: " + Thread.currentThread());
        });
        vt1.join();
        
        // Method 2: Thread.ofVirtual()
        Thread vt2 = Thread.ofVirtual()
            .name("my-virtual-thread")
            .start(() -> {
                System.out.println("Virtual thread 2: " + Thread.currentThread());
            });
        vt2.join();
        
        // Method 3: Thread.ofVirtual().factory()
        ThreadFactory vtFactory = Thread.ofVirtual().factory();
        Thread vt3 = vtFactory.newThread(() -> {
            System.out.println("Virtual thread 3: " + Thread.currentThread());
        });
        vt3.start();
        vt3.join();
        
        // Checking if thread is virtual
        Thread platformThread = new Thread(() -> {});
        Thread virtualThread = Thread.ofVirtual().unstarted(() -> {});
        System.out.println("\nPlatform thread isVirtual: " + platformThread.isVirtual());
        System.out.println("Virtual thread isVirtual: " + virtualThread.isVirtual());
        
        // =====================================================================
        // SECTION 2: VIRTUAL THREAD EXECUTOR
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 2: VIRTUAL THREAD EXECUTOR");
        System.out.println("=".repeat(60));
        
        // ExecutorService with virtual threads
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            
            // Submit multiple tasks
            List<Future<String>> futures = new ArrayList<>();
            for (int i = 0; i < 5; i++) {
                final int taskId = i;
                futures.add(executor.submit(() -> {
                    Thread.sleep(100);  // Simulating I/O
                    return "Task " + taskId + " completed on " + 
                           Thread.currentThread().getName();
                }));
            }
            
            // Collect results
            for (Future<String> future : futures) {
                System.out.println(future.get());
            }
        }
        
        // =====================================================================
        // SECTION 3: MASSIVE CONCURRENCY
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 3: MASSIVE CONCURRENCY");
        System.out.println("=".repeat(60));
        
        // Create 10,000 virtual threads (would be expensive with platform threads)
        int numTasks = 10_000;
        
        Instant start = Instant.now();
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            
            List<Future<Integer>> futures = IntStream.range(0, numTasks)
                .mapToObj(i -> executor.submit(() -> {
                    Thread.sleep(100);  // Simulating I/O
                    return i;
                }))
                .toList();
            
            long sum = 0;
            for (Future<Integer> future : futures) {
                sum += future.get();
            }
            
            Duration elapsed = Duration.between(start, Instant.now());
            System.out.println("Completed " + numTasks + " tasks in " + 
                             elapsed.toMillis() + "ms");
            System.out.println("Sum: " + sum);
        }
        
        // =====================================================================
        // SECTION 4: VIRTUAL THREADS VS PLATFORM THREADS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 4: VIRTUAL VS PLATFORM THREADS");
        System.out.println("=".repeat(60));
        
        // Properties comparison
        System.out.println("Virtual Threads:");
        System.out.println("  - Lightweight (~KB vs ~MB for platform threads)");
        System.out.println("  - Managed by JVM, not OS");
        System.out.println("  - Can create millions of them");
        System.out.println("  - Perfect for I/O-bound tasks");
        System.out.println("  - Use thread-per-task style");
        
        System.out.println("\nPlatform Threads:");
        System.out.println("  - Heavyweight (~1MB stack)");
        System.out.println("  - OS-managed");
        System.out.println("  - Limited by OS resources");
        System.out.println("  - Better for CPU-bound tasks");
        System.out.println("  - Often require pooling");
        
        // Demonstration
        int platformTasks = 100;
        int virtualTasks = 10_000;
        
        // Platform threads (limited)
        Instant platformStart = Instant.now();
        try (ExecutorService platformExecutor = Executors.newFixedThreadPool(100)) {
            List<Future<Void>> platformFutures = new ArrayList<>();
            for (int i = 0; i < platformTasks; i++) {
                platformFutures.add(platformExecutor.submit(() -> {
                    Thread.sleep(10);
                    return null;
                }));
            }
            for (Future<Void> f : platformFutures) f.get();
        }
        Duration platformDuration = Duration.between(platformStart, Instant.now());
        
        // Virtual threads (can handle many more)
        Instant virtualStart = Instant.now();
        try (ExecutorService virtualExecutor = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<Void>> virtualFutures = new ArrayList<>();
            for (int i = 0; i < virtualTasks; i++) {
                virtualFutures.add(virtualExecutor.submit(() -> {
                    Thread.sleep(10);
                    return null;
                }));
            }
            for (Future<Void> f : virtualFutures) f.get();
        }
        Duration virtualDuration = Duration.between(virtualStart, Instant.now());
        
        System.out.println("\nPlatform threads (" + platformTasks + " tasks): " + 
                          platformDuration.toMillis() + "ms");
        System.out.println("Virtual threads (" + virtualTasks + " tasks): " + 
                          virtualDuration.toMillis() + "ms");
        
        // =====================================================================
        // SECTION 5: SCOPED VALUES (PREVIEW)
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 5: SCOPED VALUES (Replacement for ThreadLocal)");
        System.out.println("=".repeat(60));
        
        // ScopedValue is the modern replacement for ThreadLocal with virtual threads
        System.out.println("ScopedValue benefits:");
        System.out.println("  - Immutable during scope");
        System.out.println("  - Automatically inherited by child threads");
        System.out.println("  - Better memory efficiency");
        System.out.println("  - No risk of memory leaks");
        
        // Example with ThreadLocal (works but not ideal for virtual threads)
        ThreadLocal<String> userContext = new ThreadLocal<>();
        userContext.set("user123");
        Thread.startVirtualThread(() -> {
            // InheritableThreadLocal would work here
            System.out.println("ThreadLocal in virtual thread: " + userContext.get());
        }).join();
        userContext.remove();  // Important: clean up!
        
        // =====================================================================
        // SECTION 6: BEST PRACTICES
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 6: BEST PRACTICES");
        System.out.println("=".repeat(60));
        
        System.out.println("DO:");
        System.out.println("  ✓ Use for I/O-bound operations");
        System.out.println("  ✓ Use thread-per-task style");
        System.out.println("  ✓ Use newVirtualThreadPerTaskExecutor()");
        System.out.println("  ✓ Let virtual threads block freely");
        System.out.println("  ✓ Use try-with-resources for executors");
        
        System.out.println("\nDON'T:");
        System.out.println("  ✗ Pool virtual threads (defeats the purpose)");
        System.out.println("  ✗ Use for CPU-intensive tasks");
        System.out.println("  ✗ Hold locks for long periods");
        System.out.println("  ✗ Use synchronized for I/O operations");
        System.out.println("  ✗ Overuse ThreadLocal");
        
        // =====================================================================
        // SECTION 7: PRACTICAL EXAMPLE - CONCURRENT HTTP CALLS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 7: PRACTICAL EXAMPLE");
        System.out.println("=".repeat(60));
        
        // Simulating concurrent API calls
        List<String> apis = List.of(
            "https://api.example.com/users",
            "https://api.example.com/products",
            "https://api.example.com/orders",
            "https://api.example.com/inventory",
            "https://api.example.com/analytics"
        );
        
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            
            List<Future<String>> results = apis.stream()
                .map(api -> executor.submit(() -> simulateApiCall(api)))
                .toList();
            
            System.out.println("API call results:");
            for (Future<String> result : results) {
                System.out.println("  " + result.get());
            }
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PROGRAM COMPLETE");
        System.out.println("=".repeat(60));
    }
    
    static String simulateApiCall(String api) throws InterruptedException {
        Thread.sleep((long) (Math.random() * 200));  // Simulate network latency
        return "Response from " + api;
    }
}
