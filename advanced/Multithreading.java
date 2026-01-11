
/**
 * MULTITHREADING IN JAVA - Threads, Synchronization, Concurrency
 * @author Java Learning Collection
 */
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

public class Multithreading {

    public static void main(String[] args) throws InterruptedException {

        // ==================== CREATING THREADS ====================
        System.out.println("=== CREATING THREADS ===");

        // Method 1: Extend Thread class
        MyThread thread1 = new MyThread("Thread-1");
        thread1.start();

        // Method 2: Implement Runnable
        Thread thread2 = new Thread(new MyRunnable(), "Thread-2");
        thread2.start();

        // Method 3: Lambda
        Thread thread3 = new Thread(() -> {
            System.out.println(Thread.currentThread().getName() + " running");
        }, "Lambda-Thread");
        thread3.start();

        // Wait for threads to complete
        thread1.join();
        thread2.join();
        thread3.join();

        // ==================== THREAD STATES ====================
        System.out.println("\n=== THREAD STATES ===");
        System.out.println("NEW -> RUNNABLE -> RUNNING -> WAITING/BLOCKED -> TERMINATED");

        Thread stateThread = new Thread(() -> {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            }
        });
        System.out.println("State before start: " + stateThread.getState());
        stateThread.start();
        System.out.println("State after start: " + stateThread.getState());
        stateThread.join();
        System.out.println("State after join: " + stateThread.getState());

        // ==================== SYNCHRONIZATION ====================
        System.out.println("\n=== SYNCHRONIZATION ===");

        Counter counter = new Counter();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++)
                counter.increment();
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++)
                counter.increment();
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Synchronized counter: " + counter.getCount());

        // ==================== LOCKS ====================
        System.out.println("\n=== REENTRANT LOCK ===");

        LockCounter lockCounter = new LockCounter();
        Thread lt1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++)
                lockCounter.increment();
        });
        Thread lt2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++)
                lockCounter.increment();
        });

        lt1.start();
        lt2.start();
        lt1.join();
        lt2.join();
        System.out.println("Lock counter: " + lockCounter.getCount());

        // ==================== ATOMIC VARIABLES ====================
        System.out.println("\n=== ATOMIC VARIABLES ===");

        AtomicInteger atomicInt = new AtomicInteger(0);
        Thread at1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++)
                atomicInt.incrementAndGet();
        });
        Thread at2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++)
                atomicInt.incrementAndGet();
        });

        at1.start();
        at2.start();
        at1.join();
        at2.join();
        System.out.println("Atomic counter: " + atomicInt.get());

        // ==================== WAIT AND NOTIFY ====================
        System.out.println("\n=== WAIT AND NOTIFY ===");

        SharedResource resource = new SharedResource();

        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                resource.produce(i);
            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                resource.consume();
            }
        }, "Consumer");

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();

        // ==================== THREAD POOL ====================
        System.out.println("\n=== THREAD POOL (ExecutorService) ===");

        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Task " + taskId + " on " +
                        Thread.currentThread().getName());
            });
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        // ==================== CALLABLE AND FUTURE ====================
        System.out.println("\n=== CALLABLE AND FUTURE ===");

        ExecutorService exec = Executors.newSingleThreadExecutor();

        Future<Integer> future = exec.submit(() -> {
            Thread.sleep(100);
            return 42;
        });

        System.out.println("Doing other work...");
        try {
            System.out.println("Future result: " + future.get());
        } catch (ExecutionException e) {
            System.out.println("Task failed: " + e.getCause());
        }

        exec.shutdown();

        // ==================== VOLATILE ====================
        System.out.println("\n=== VOLATILE KEYWORD ===");
        System.out.println("volatile ensures visibility across threads");
        System.out.println("Does NOT provide atomicity (use synchronized/atomic)");

        VolatileExample ve = new VolatileExample();
        Thread veThread = new Thread(() -> {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            }
            ve.stop();
        });
        veThread.start();
        ve.run();

        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Implement producer-consumer with BlockingQueue");
        System.out.println("2. Create a thread-safe singleton");
        System.out.println("3. Implement a simple thread pool");
    }
}

// ==================== THREAD CREATION ====================

class MyThread extends Thread {
    public MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println(getName() + " running (extends Thread)");
    }
}

class MyRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() +
                " running (implements Runnable)");
    }
}

// ==================== SYNCHRONIZED COUNTER ====================

class Counter {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public synchronized int getCount() {
        return count;
    }
}

// ==================== REENTRANT LOCK ====================

class LockCounter {
    private int count = 0;
    private final java.util.concurrent.locks.Lock lock = new java.util.concurrent.locks.ReentrantLock();

    public void increment() {
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();
        }
    }

    public int getCount() {
        lock.lock();
        try {
            return count;
        } finally {
            lock.unlock();
        }
    }
}

// ==================== WAIT/NOTIFY ====================

class SharedResource {
    private int value;
    private boolean hasValue = false;

    public synchronized void produce(int val) {
        while (hasValue) {
            try {
                wait();
            } catch (InterruptedException e) {
            }
        }
        value = val;
        hasValue = true;
        System.out.println("Produced: " + val);
        notify();
    }

    public synchronized void consume() {
        while (!hasValue) {
            try {
                wait();
            } catch (InterruptedException e) {
            }
        }
        System.out.println("Consumed: " + value);
        hasValue = false;
        notify();
    }
}

// ==================== VOLATILE ====================

class VolatileExample {
    private volatile boolean running = true;

    public void run() {
        int count = 0;
        while (running) {
            count++;
            if (count % 10000000 == 0)
                break;
        }
        System.out.println("Stopped after " + count + " iterations");
    }

    public void stop() {
        running = false;
        System.out.println("Stop signal sent");
    }
}
