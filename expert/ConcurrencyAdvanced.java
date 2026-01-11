/**
 * ADVANCED CONCURRENCY - ExecutorService, CompletableFuture, Parallel Streams
 * @author Java Learning Collection
 */
import java.util.*;
import java.util.concurrent.*;

public class ConcurrencyAdvanced {

    public static void main(String[] args) throws Exception {
        
        // ==================== EXECUTOR SERVICE TYPES ====================
        System.out.println("=== EXECUTOR SERVICE TYPES ===");
        
        // Fixed thread pool
        ExecutorService fixed = Executors.newFixedThreadPool(3);
        for (int i = 1; i <= 5; i++) {
            int task = i;
            fixed.execute(() -> System.out.println("Fixed pool task " + task + 
                " on " + Thread.currentThread().getName()));
        }
        fixed.shutdown();
        fixed.awaitTermination(5, TimeUnit.SECONDS);
        
        // Cached thread pool (creates threads as needed)
        ExecutorService cached = Executors.newCachedThreadPool();
        cached.execute(() -> System.out.println("Cached pool task"));
        cached.shutdown();
        
        // Single thread executor
        ExecutorService single = Executors.newSingleThreadExecutor();
        single.execute(() -> System.out.println("Single thread task"));
        single.shutdown();
        
        // Scheduled thread pool
        ScheduledExecutorService scheduled = Executors.newScheduledThreadPool(2);
        scheduled.schedule(() -> System.out.println("Delayed task (1s)"), 
            1, TimeUnit.SECONDS);
        scheduled.shutdown();
        
        // ==================== CALLABLE AND FUTURE ====================
        System.out.println("\n=== CALLABLE AND FUTURE ===");
        
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        List<Callable<Integer>> tasks = Arrays.asList(
            () -> { Thread.sleep(100); return 1; },
            () -> { Thread.sleep(200); return 2; },
            () -> { Thread.sleep(150); return 3; }
        );
        
        // invokeAll - wait for all
        List<Future<Integer>> futures = executor.invokeAll(tasks);
        System.out.print("All results: ");
        for (Future<Integer> f : futures) {
            System.out.print(f.get() + " ");
        }
        System.out.println();
        
        // invokeAny - return first completed
        Integer first = executor.invokeAny(tasks);
        System.out.println("First completed: " + first);
        
        executor.shutdown();
        
        // ==================== COMPLETABLE FUTURE ====================
        System.out.println("\n=== COMPLETABLE FUTURE ===");
        
        // Creating CompletableFuture
        CompletableFuture<String> cf1 = CompletableFuture.supplyAsync(() -> {
            sleep(100);
            return "Hello";
        });
        
        CompletableFuture<String> cf2 = CompletableFuture.supplyAsync(() -> {
            sleep(150);
            return "World";
        });
        
        // Chaining with thenApply
        CompletableFuture<String> result = cf1
            .thenApply(s -> s + " CompletableFuture")
            .thenApply(String::toUpperCase);
        System.out.println("thenApply: " + result.get());
        
        // thenCombine - combine two futures
        CompletableFuture<String> combined = cf1.thenCombine(cf2, 
            (s1, s2) -> s1 + " " + s2);
        System.out.println("thenCombine: " + combined.get());
        
        // allOf - wait for all
        CompletableFuture<Void> all = CompletableFuture.allOf(cf1, cf2);
        all.get();
        System.out.println("allOf completed");
        
        // anyOf - first to complete
        CompletableFuture<Object> any = CompletableFuture.anyOf(cf1, cf2);
        System.out.println("anyOf: " + any.get());
        
        // thenAccept - consume result
        CompletableFuture.supplyAsync(() -> "Async result")
            .thenAccept(s -> System.out.println("thenAccept: " + s))
            .get();
        
        // Exception handling
        CompletableFuture<Integer> withError = CompletableFuture
            .supplyAsync(() -> {
                if (true) throw new RuntimeException("Error!");
                return 42;
            })
            .exceptionally(e -> {
                System.out.println("Caught: " + e.getMessage());
                return -1;
            });
        System.out.println("exceptionally: " + withError.get());
        
        // ==================== FORK/JOIN FRAMEWORK ====================
        System.out.println("\n=== FORK/JOIN FRAMEWORK ===");
        
        ForkJoinPool pool = new ForkJoinPool();
        
        int[] numbers = new int[100];
        Arrays.fill(numbers, 1);
        
        SumTask task = new SumTask(numbers, 0, numbers.length);
        int sum = pool.invoke(task);
        System.out.println("ForkJoin sum of 100 ones: " + sum);
        
        // ==================== CONCURRENT COLLECTIONS ====================
        System.out.println("\n=== CONCURRENT COLLECTIONS ===");
        
        // ConcurrentHashMap
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        map.put("a", 1);
        map.putIfAbsent("b", 2);
        map.compute("a", (k, v) -> v + 10);
        System.out.println("ConcurrentHashMap: " + map);
        
        // CopyOnWriteArrayList
        CopyOnWriteArrayList<String> cowList = new CopyOnWriteArrayList<>();
        cowList.add("Item1");
        cowList.add("Item2");
        System.out.println("CopyOnWriteArrayList: " + cowList);
        
        // BlockingQueue
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(10);
        queue.put("Message1");
        System.out.println("BlockingQueue take: " + queue.take());
        
        // ==================== COUNTDOWN LATCH ====================
        System.out.println("\n=== COUNTDOWN LATCH ===");
        
        CountDownLatch latch = new CountDownLatch(3);
        
        for (int i = 1; i <= 3; i++) {
            int worker = i;
            new Thread(() -> {
                sleep(50 * worker);
                System.out.println("Worker " + worker + " done");
                latch.countDown();
            }).start();
        }
        
        latch.await();
        System.out.println("All workers completed!");
        
        // ==================== SEMAPHORE ====================
        System.out.println("\n=== SEMAPHORE ===");
        
        Semaphore semaphore = new Semaphore(2); // 2 permits
        
        for (int i = 1; i <= 4; i++) {
            int id = i;
            new Thread(() -> {
                try {
                    semaphore.acquire();
                    System.out.println("Thread " + id + " acquired permit");
                    sleep(100);
                } catch (InterruptedException e) {
                } finally {
                    System.out.println("Thread " + id + " releasing permit");
                    semaphore.release();
                }
            }).start();
        }
        
        Thread.sleep(500);
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Implement async HTTP client with CompletableFuture");
        System.out.println("2. Create producer-consumer with BlockingQueue");
        System.out.println("3. Implement parallel merge sort with Fork/Join");
    }
    
    static void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) {}
    }
}

// Fork/Join RecursiveTask
class SumTask extends RecursiveTask<Integer> {
    private static final int THRESHOLD = 10;
    private int[] arr;
    private int start, end;
    
    public SumTask(int[] arr, int start, int end) {
        this.arr = arr; this.start = start; this.end = end;
    }
    
    @Override
    protected Integer compute() {
        if (end - start <= THRESHOLD) {
            int sum = 0;
            for (int i = start; i < end; i++) sum += arr[i];
            return sum;
        }
        int mid = start + (end - start) / 2;
        SumTask left = new SumTask(arr, start, mid);
        SumTask right = new SumTask(arr, mid, end);
        left.fork();
        return right.compute() + left.join();
    }
}
