/**
 * COLLECTIONS IN JAVA - List, Set, Map, Queue
 * @author Java Learning Collection
 */
import java.util.*;

public class Collections {

    public static void main(String[] args) {
        
        // ==================== ARRAYLIST ====================
        System.out.println("=== ARRAYLIST ===");
        
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Apple");  // Duplicates allowed
        
        System.out.println("List: " + fruits);
        System.out.println("Size: " + fruits.size());
        System.out.println("Get(1): " + fruits.get(1));
        System.out.println("Contains 'Apple': " + fruits.contains("Apple"));
        System.out.println("Index of 'Cherry': " + fruits.indexOf("Cherry"));
        
        fruits.set(1, "Blueberry");  // Replace
        fruits.remove("Apple");       // Remove first occurrence
        System.out.println("After modifications: " + fruits);
        
        // ==================== LINKEDLIST ====================
        System.out.println("\n=== LINKEDLIST ===");
        
        LinkedList<Integer> numbers = new LinkedList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.addFirst(5);   // O(1)
        numbers.addLast(30);   // O(1)
        
        System.out.println("LinkedList: " + numbers);
        System.out.println("First: " + numbers.getFirst());
        System.out.println("Last: " + numbers.getLast());
        
        numbers.removeFirst();
        numbers.removeLast();
        System.out.println("After remove: " + numbers);
        
        // ==================== HASHSET ====================
        System.out.println("\n=== HASHSET ===");
        
        Set<String> uniqueNames = new HashSet<>();
        uniqueNames.add("Alice");
        uniqueNames.add("Bob");
        uniqueNames.add("Alice");  // Duplicate ignored
        uniqueNames.add("Charlie");
        
        System.out.println("Set: " + uniqueNames);  // No duplicates, no order
        System.out.println("Size: " + uniqueNames.size());
        System.out.println("Contains 'Alice': " + uniqueNames.contains("Alice"));
        
        // ==================== LINKEDHASHSET ====================
        System.out.println("\n=== LINKEDHASHSET ===");
        
        Set<String> orderedSet = new LinkedHashSet<>();
        orderedSet.add("First");
        orderedSet.add("Second");
        orderedSet.add("Third");
        System.out.println("LinkedHashSet (maintains order): " + orderedSet);
        
        // ==================== TREESET ====================
        System.out.println("\n=== TREESET ===");
        
        Set<Integer> sortedSet = new TreeSet<>();
        sortedSet.add(30);
        sortedSet.add(10);
        sortedSet.add(20);
        System.out.println("TreeSet (sorted): " + sortedSet);
        
        // ==================== HASHMAP ====================
        System.out.println("\n=== HASHMAP ===");
        
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Alice", 25);
        ages.put("Bob", 30);
        ages.put("Charlie", 28);
        
        System.out.println("Map: " + ages);
        System.out.println("Alice's age: " + ages.get("Alice"));
        System.out.println("Contains key 'Bob': " + ages.containsKey("Bob"));
        System.out.println("Contains value 30: " + ages.containsValue(30));
        
        ages.put("Alice", 26);  // Update value
        ages.putIfAbsent("Dave", 35);
        ages.remove("Charlie");
        System.out.println("After modifications: " + ages);
        
        // Iterate map
        System.out.println("\nIterating Map:");
        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
        
        // ==================== TREEMAP ====================
        System.out.println("\n=== TREEMAP ===");
        
        Map<String, Integer> sortedMap = new TreeMap<>();
        sortedMap.put("Zebra", 3);
        sortedMap.put("Apple", 1);
        sortedMap.put("Mango", 2);
        System.out.println("TreeMap (sorted by key): " + sortedMap);
        
        // ==================== QUEUE ====================
        System.out.println("\n=== QUEUE ===");
        
        Queue<String> queue = new LinkedList<>();
        queue.offer("First");
        queue.offer("Second");
        queue.offer("Third");
        
        System.out.println("Queue: " + queue);
        System.out.println("Peek: " + queue.peek());     // View front
        System.out.println("Poll: " + queue.poll());     // Remove front
        System.out.println("After poll: " + queue);
        
        // ==================== PRIORITYQUEUE ====================
        System.out.println("\n=== PRIORITYQUEUE ===");
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(30);
        pq.offer(10);
        pq.offer(20);
        
        System.out.print("PriorityQueue (min-heap): ");
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
        System.out.println();
        
        // Max-heap
        PriorityQueue<Integer> maxPQ = new PriorityQueue<>(java.util.Collections.reverseOrder());
        maxPQ.offer(30);
        maxPQ.offer(10);
        maxPQ.offer(20);
        System.out.print("Max-heap: ");
        while (!maxPQ.isEmpty()) {
            System.out.print(maxPQ.poll() + " ");
        }
        System.out.println();
        
        // ==================== DEQUE ====================
        System.out.println("\n=== DEQUE (Double-Ended Queue) ===");
        
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("Front");
        deque.addLast("Back");
        deque.addFirst("New Front");
        
        System.out.println("Deque: " + deque);
        System.out.println("First: " + deque.peekFirst());
        System.out.println("Last: " + deque.peekLast());
        
        // ==================== COLLECTIONS UTILITY ====================
        System.out.println("\n=== COLLECTIONS UTILITY ===");
        
        List<Integer> nums = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6));
        
        java.util.Collections.sort(nums);
        System.out.println("Sorted: " + nums);
        
        java.util.Collections.reverse(nums);
        System.out.println("Reversed: " + nums);
        
        java.util.Collections.shuffle(nums);
        System.out.println("Shuffled: " + nums);
        
        System.out.println("Max: " + java.util.Collections.max(nums));
        System.out.println("Min: " + java.util.Collections.min(nums));
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Count word frequency in a string using Map");
        System.out.println("2. Implement LRU cache using LinkedHashMap");
        System.out.println("3. Find intersection of two sets");
    }
}
