/**
 * MEMORY MANAGEMENT - JVM Memory, Garbage Collection, Best Practices
 * @author Java Learning Collection
 */
import java.lang.ref.*;
import java.util.*;

public class MemoryManagement {

    public static void main(String[] args) {
        
        // ==================== JVM MEMORY AREAS ====================
        System.out.println("=== JVM MEMORY AREAS ===");
        System.out.println("1. Heap - Object storage (divided into Young/Old Gen)");
        System.out.println("   - Young Gen: Eden + Survivor spaces (S0, S1)");
        System.out.println("   - Old Gen: Long-lived objects");
        System.out.println("2. Stack - Method calls, local variables (per thread)");
        System.out.println("3. Metaspace - Class metadata (replaced PermGen in Java 8)");
        System.out.println("4. Native Memory - JNI, direct buffers");
        
        // ==================== RUNTIME MEMORY INFO ====================
        System.out.println("\n=== RUNTIME MEMORY INFO ===");
        
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() / (1024 * 1024);
        long totalMemory = runtime.totalMemory() / (1024 * 1024);
        long freeMemory = runtime.freeMemory() / (1024 * 1024);
        long usedMemory = totalMemory - freeMemory;
        
        System.out.println("Max Memory: " + maxMemory + " MB");
        System.out.println("Total Memory: " + totalMemory + " MB");
        System.out.println("Free Memory: " + freeMemory + " MB");
        System.out.println("Used Memory: " + usedMemory + " MB");
        System.out.println("Available Processors: " + runtime.availableProcessors());
        
        // ==================== GARBAGE COLLECTION ====================
        System.out.println("\n=== GARBAGE COLLECTION ===");
        System.out.println("GC Types:");
        System.out.println("- Serial GC: Single-threaded, for small apps");
        System.out.println("- Parallel GC: Multi-threaded, throughput focused");
        System.out.println("- G1 GC: Balanced latency/throughput (default since Java 9)");
        System.out.println("- ZGC: Ultra-low latency (< 10ms pauses)");
        System.out.println("- Shenandoah: Low latency alternative to ZGC");
        
        // Force GC (generally not recommended in production)
        System.out.println("\nBefore GC: Used = " + getUsedMemoryMB() + " MB");
        
        // Create garbage
        for (int i = 0; i < 100000; i++) {
            String s = new String("Garbage " + i);
        }
        System.out.println("After creating garbage: Used = " + getUsedMemoryMB() + " MB");
        
        // Request GC (hint only, JVM may ignore)
        System.gc();
        try { Thread.sleep(100); } catch (InterruptedException e) {}
        System.out.println("After System.gc(): Used = " + getUsedMemoryMB() + " MB");
        
        // ==================== REFERENCE TYPES ====================
        System.out.println("\n=== REFERENCE TYPES ===");
        
        // Strong Reference - Normal reference, never collected while reachable
        Object strongRef = new Object();
        System.out.println("Strong Ref: Always reachable until set to null");
        
        // Weak Reference - Collected when no strong refs exist
        WeakReference<Object> weakRef = new WeakReference<>(new Object());
        System.out.println("Weak Ref before GC: " + (weakRef.get() != null));
        System.gc();
        System.out.println("Weak Ref after GC: " + (weakRef.get() != null));
        
        // Soft Reference - Collected only when memory is low
        SoftReference<byte[]> softRef = new SoftReference<>(new byte[1024 * 1024]);
        System.out.println("Soft Ref (1MB): " + (softRef.get() != null));
        
        // Phantom Reference - For cleanup actions, get() always returns null
        ReferenceQueue<Object> queue = new ReferenceQueue<>();
        Object phantomObj = new Object();
        PhantomReference<Object> phantomRef = new PhantomReference<>(phantomObj, queue);
        System.out.println("Phantom Ref: get() always null: " + (phantomRef.get() == null));
        
        // ==================== MEMORY LEAK PATTERNS ====================
        System.out.println("\n=== MEMORY LEAK PATTERNS ===");
        System.out.println("Common causes:");
        System.out.println("1. Unclosed resources (streams, connections)");
        System.out.println("2. Growing static collections");
        System.out.println("3. Long-lived object referencing short-lived");
        System.out.println("4. Event listener not unregistered");
        System.out.println("5. Inner class holding outer class reference");
        
        // Example: Static collection leak
        System.out.println("\nDemonstrating leak with static collection:");
        for (int i = 0; i < 5; i++) {
            LeakyClass.addData("Data " + i);
        }
        System.out.println("Leaky collection size: " + LeakyClass.getSize());
        LeakyClass.clear();  // Fix: clear when done
        
        // ==================== OBJECT POOLING ====================
        System.out.println("\n=== OBJECT POOLING ===");
        
        ObjectPool<ExpensiveObject> pool = new ObjectPool<>(
            ExpensiveObject::new, 3
        );
        
        ExpensiveObject obj1 = pool.borrow();
        ExpensiveObject obj2 = pool.borrow();
        obj1.doWork();
        pool.returnToPool(obj1);
        
        ExpensiveObject obj3 = pool.borrow();  // Reuses obj1
        System.out.println("obj1 == obj3: " + (obj1 == obj3));  // true (same pooled instance)
        
        // ==================== BEST PRACTICES ====================
        System.out.println("\n=== MEMORY BEST PRACTICES ===");
        System.out.println("1. Use primitives over wrapper classes when possible");
        System.out.println("2. Avoid String concatenation in loops (use StringBuilder)");
        System.out.println("3. Close resources with try-with-resources");
        System.out.println("4. Use Collections.emptyList() for empty collections");
        System.out.println("5. Set object refs to null when no longer needed");
        System.out.println("6. Use weak/soft references for caches");
        System.out.println("7. Prefer arrays over ArrayList for primitives");
        System.out.println("8. Use flyweight pattern for immutable objects");
        
        // ==================== STRING POOL ====================
        System.out.println("\n=== STRING POOL ===");
        
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");
        String s4 = s3.intern();  // Adds to pool and returns pool reference
        
        System.out.println("s1 == s2 (both literals): " + (s1 == s2));
        System.out.println("s1 == s3 (literal vs new): " + (s1 == s3));
        System.out.println("s1 == s4 (after intern): " + (s1 == s4));
        
        // ==================== FINALIZATION (DEPRECATED) ====================
        System.out.println("\n=== FINALIZATION (DEPRECATED) ===");
        System.out.println("finalize() is deprecated since Java 9");
        System.out.println("Use try-with-resources or Cleaner API instead");
        
        // Cleaner API example
        java.lang.ref.Cleaner cleaner = java.lang.ref.Cleaner.create();
        try (CleanableResource resource = new CleanableResource(cleaner)) {
            resource.doWork();
        }
        
        System.out.println("\n=== JVM OPTIONS ===");
        System.out.println("-Xms<size>    Initial heap size");
        System.out.println("-Xmx<size>    Maximum heap size");
        System.out.println("-Xss<size>    Thread stack size");
        System.out.println("-XX:+UseG1GC  Use G1 garbage collector");
        System.out.println("-XX:+PrintGCDetails  Print GC details");
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Implement a cache with SoftReference");
        System.out.println("2. Create a memory profiler utility");
        System.out.println("3. Identify and fix memory leak in sample code");
    }
    
    static long getUsedMemoryMB() {
        Runtime rt = Runtime.getRuntime();
        return (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
    }
}

// ==================== LEAK DEMONSTRATION ====================

class LeakyClass {
    private static List<String> data = new ArrayList<>();
    
    public static void addData(String item) {
        data.add(item);
    }
    
    public static int getSize() {
        return data.size();
    }
    
    public static void clear() {
        data.clear();
    }
}

// ==================== OBJECT POOL ====================

class ObjectPool<T> {
    private List<T> available = new ArrayList<>();
    private java.util.function.Supplier<T> creator;
    private int maxSize;
    
    public ObjectPool(java.util.function.Supplier<T> creator, int maxSize) {
        this.creator = creator;
        this.maxSize = maxSize;
    }
    
    public synchronized T borrow() {
        if (available.isEmpty()) {
            return creator.get();
        }
        return available.remove(available.size() - 1);
    }
    
    public synchronized void returnToPool(T obj) {
        if (available.size() < maxSize) {
            available.add(obj);
        }
    }
}

class ExpensiveObject {
    public ExpensiveObject() {
        System.out.println("Creating expensive object...");
    }
    
    public void doWork() {
        System.out.println("Expensive object doing work");
    }
}

// ==================== CLEANER API ====================

class CleanableResource implements AutoCloseable {
    private final java.lang.ref.Cleaner.Cleanable cleanable;
    
    public CleanableResource(java.lang.ref.Cleaner cleaner) {
        this.cleanable = cleaner.register(this, () -> {
            System.out.println("Cleaning up resource via Cleaner");
        });
    }
    
    public void doWork() {
        System.out.println("Resource doing work");
    }
    
    @Override
    public void close() {
        cleanable.clean();
    }
}
