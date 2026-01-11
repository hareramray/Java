/**
 * DATA STRUCTURES - Custom Implementations: LinkedList, Stack, Queue, Tree
 * @author Java Learning Collection
 */
import java.util.*;

public class DataStructures {

    public static void main(String[] args) {
        
        // ==================== LINKED LIST ====================
        System.out.println("=== CUSTOM LINKED LIST ===");
        
        CustomLinkedList<Integer> list = new CustomLinkedList<>();
        list.addFirst(1);
        list.addLast(2);
        list.addLast(3);
        list.addFirst(0);
        
        System.out.println("List: " + list);
        System.out.println("Size: " + list.size());
        System.out.println("Get(2): " + list.get(2));
        
        list.removeFirst();
        list.removeLast();
        System.out.println("After removes: " + list);
        
        list.reverse();
        System.out.println("Reversed: " + list);
        
        // ==================== STACK ====================
        System.out.println("\n=== CUSTOM STACK ===");
        
        CustomStack<String> stack = new CustomStack<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        
        System.out.println("Stack: " + stack);
        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("After pop: " + stack);
        
        // ==================== QUEUE ====================
        System.out.println("\n=== CUSTOM QUEUE ===");
        
        CustomQueue<Integer> queue = new CustomQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        
        System.out.println("Queue: " + queue);
        System.out.println("Front: " + queue.peek());
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("After dequeue: " + queue);
        
        // ==================== BINARY SEARCH TREE ====================
        System.out.println("\n=== BINARY SEARCH TREE ===");
        
        BinarySearchTree bst = new BinarySearchTree();
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) bst.insert(v);
        
        System.out.print("Inorder: ");
        bst.inorder();
        System.out.print("Preorder: ");
        bst.preorder();
        System.out.print("Postorder: ");
        bst.postorder();
        System.out.print("Level order: ");
        bst.levelOrder();
        
        System.out.println("Contains 40: " + bst.contains(40));
        System.out.println("Contains 45: " + bst.contains(45));
        System.out.println("Min: " + bst.findMin());
        System.out.println("Max: " + bst.findMax());
        System.out.println("Height: " + bst.height());
        
        // ==================== HEAP (PRIORITY QUEUE) ====================
        System.out.println("\n=== CUSTOM MIN HEAP ===");
        
        MinHeap heap = new MinHeap();
        heap.insert(30);
        heap.insert(10);
        heap.insert(20);
        heap.insert(5);
        heap.insert(15);
        
        System.out.println("Heap: " + heap);
        System.out.println("Extract min: " + heap.extractMin());
        System.out.println("After extract: " + heap);
        System.out.println("Peek min: " + heap.peek());
        
        // ==================== HASH TABLE ====================
        System.out.println("\n=== CUSTOM HASH TABLE ===");
        
        CustomHashMap<String, Integer> map = new CustomHashMap<>();
        map.put("Alice", 25);
        map.put("Bob", 30);
        map.put("Charlie", 28);
        
        System.out.println("Get 'Alice': " + map.get("Alice"));
        System.out.println("Get 'Bob': " + map.get("Bob"));
        System.out.println("Contains 'Dave': " + map.containsKey("Dave"));
        
        map.put("Alice", 26);  // Update
        System.out.println("Updated 'Alice': " + map.get("Alice"));
        
        map.remove("Bob");
        System.out.println("Contains 'Bob' after remove: " + map.containsKey("Bob"));
        
        // ==================== GRAPH ====================
        System.out.println("\n=== GRAPH ===");
        
        Graph graph = new Graph(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        
        System.out.print("BFS from 0: ");
        graph.bfs(0);
        System.out.print("DFS from 0: ");
        graph.dfs(0);
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Implement a doubly linked list");
        System.out.println("2. Implement an AVL tree with balancing");
        System.out.println("3. Implement a trie for word search");
    }
}

// ==================== LINKED LIST ====================

class CustomLinkedList<T> {
    private Node<T> head;
    private int size = 0;
    
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }
    
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;
        size++;
    }
    
    public void addLast(T data) {
        if (head == null) { addFirst(data); return; }
        Node<T> curr = head;
        while (curr.next != null) curr = curr.next;
        curr.next = new Node<>(data);
        size++;
    }
    
    public T removeFirst() {
        if (head == null) throw new NoSuchElementException();
        T data = head.data;
        head = head.next;
        size--;
        return data;
    }
    
    public T removeLast() {
        if (head == null) throw new NoSuchElementException();
        if (head.next == null) return removeFirst();
        Node<T> curr = head;
        while (curr.next.next != null) curr = curr.next;
        T data = curr.next.data;
        curr.next = null;
        size--;
        return data;
    }
    
    public T get(int index) {
        Node<T> curr = head;
        for (int i = 0; i < index; i++) curr = curr.next;
        return curr.data;
    }
    
    public void reverse() {
        Node<T> prev = null, curr = head;
        while (curr != null) {
            Node<T> next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }
    
    public int size() { return size; }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (Node<T> curr = head; curr != null; curr = curr.next) {
            sb.append(curr.data).append(curr.next != null ? " -> " : "");
        }
        return sb.append("]").toString();
    }
}

// ==================== STACK ====================

class CustomStack<T> {
    private List<T> items = new ArrayList<>();
    
    public void push(T item) { items.add(item); }
    public T pop() { return items.remove(items.size() - 1); }
    public T peek() { return items.get(items.size() - 1); }
    public boolean isEmpty() { return items.isEmpty(); }
    public int size() { return items.size(); }
    
    @Override
    public String toString() { return items.toString(); }
}

// ==================== QUEUE ====================

class CustomQueue<T> {
    private List<T> items = new LinkedList<>();
    
    public void enqueue(T item) { items.add(item); }
    public T dequeue() { return items.remove(0); }
    public T peek() { return items.get(0); }
    public boolean isEmpty() { return items.isEmpty(); }
    public int size() { return items.size(); }
    
    @Override
    public String toString() { return items.toString(); }
}

// ==================== BINARY SEARCH TREE ====================

class BinarySearchTree {
    private TreeNode root;
    
    private static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }
    
    public void insert(int val) { root = insert(root, val); }
    
    private TreeNode insert(TreeNode node, int val) {
        if (node == null) return new TreeNode(val);
        if (val < node.val) node.left = insert(node.left, val);
        else if (val > node.val) node.right = insert(node.right, val);
        return node;
    }
    
    public boolean contains(int val) { return contains(root, val); }
    
    private boolean contains(TreeNode node, int val) {
        if (node == null) return false;
        if (val == node.val) return true;
        return val < node.val ? contains(node.left, val) : contains(node.right, val);
    }
    
    public int findMin() {
        TreeNode curr = root;
        while (curr.left != null) curr = curr.left;
        return curr.val;
    }
    
    public int findMax() {
        TreeNode curr = root;
        while (curr.right != null) curr = curr.right;
        return curr.val;
    }
    
    public int height() { return height(root); }
    
    private int height(TreeNode node) {
        if (node == null) return -1;
        return 1 + Math.max(height(node.left), height(node.right));
    }
    
    public void inorder() { inorder(root); System.out.println(); }
    private void inorder(TreeNode node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.val + " ");
        inorder(node.right);
    }
    
    public void preorder() { preorder(root); System.out.println(); }
    private void preorder(TreeNode node) {
        if (node == null) return;
        System.out.print(node.val + " ");
        preorder(node.left);
        preorder(node.right);
    }
    
    public void postorder() { postorder(root); System.out.println(); }
    private void postorder(TreeNode node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.val + " ");
    }
    
    public void levelOrder() {
        Queue<TreeNode> queue = new LinkedList<>();
        if (root != null) queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            System.out.print(node.val + " ");
            if (node.left != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);
        }
        System.out.println();
    }
}

// ==================== MIN HEAP ====================

class MinHeap {
    private List<Integer> heap = new ArrayList<>();
    
    public void insert(int val) {
        heap.add(val);
        heapifyUp(heap.size() - 1);
    }
    
    public int extractMin() {
        int min = heap.get(0);
        heap.set(0, heap.remove(heap.size() - 1));
        heapifyDown(0);
        return min;
    }
    
    public int peek() { return heap.get(0); }
    
    private void heapifyUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap.get(i) < heap.get(parent)) {
                swap(i, parent);
                i = parent;
            } else break;
        }
    }
    
    private void heapifyDown(int i) {
        while (2 * i + 1 < heap.size()) {
            int smallest = 2 * i + 1;
            if (smallest + 1 < heap.size() && heap.get(smallest + 1) < heap.get(smallest))
                smallest++;
            if (heap.get(i) > heap.get(smallest)) {
                swap(i, smallest);
                i = smallest;
            } else break;
        }
    }
    
    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
    
    @Override
    public String toString() { return heap.toString(); }
}

// ==================== HASH MAP ====================

class CustomHashMap<K, V> {
    private static final int INITIAL_CAPACITY = 16;
    private List<List<Entry<K, V>>> buckets;
    
    private static class Entry<K, V> {
        K key; V value;
        Entry(K k, V v) { key = k; value = v; }
    }
    
    public CustomHashMap() {
        buckets = new ArrayList<>();
        for (int i = 0; i < INITIAL_CAPACITY; i++)
            buckets.add(new LinkedList<>());
    }
    
    private int getBucket(K key) {
        return Math.abs(key.hashCode()) % INITIAL_CAPACITY;
    }
    
    public void put(K key, V value) {
        int bucket = getBucket(key);
        for (Entry<K, V> entry : buckets.get(bucket)) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }
        buckets.get(bucket).add(new Entry<>(key, value));
    }
    
    public V get(K key) {
        for (Entry<K, V> entry : buckets.get(getBucket(key))) {
            if (entry.key.equals(key)) return entry.value;
        }
        return null;
    }
    
    public boolean containsKey(K key) {
        for (Entry<K, V> entry : buckets.get(getBucket(key))) {
            if (entry.key.equals(key)) return true;
        }
        return false;
    }
    
    public void remove(K key) {
        List<Entry<K, V>> bucket = buckets.get(getBucket(key));
        bucket.removeIf(e -> e.key.equals(key));
    }
}

// ==================== GRAPH ====================

class Graph {
    private int vertices;
    private List<List<Integer>> adj;
    
    public Graph(int v) {
        vertices = v;
        adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
    }
    
    public void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }
    
    public void bfs(int start) {
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.offer(start);
        
        while (!queue.isEmpty()) {
            int v = queue.poll();
            System.out.print(v + " ");
            for (int neighbor : adj.get(v)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        System.out.println();
    }
    
    public void dfs(int start) {
        boolean[] visited = new boolean[vertices];
        dfsHelper(start, visited);
        System.out.println();
    }
    
    private void dfsHelper(int v, boolean[] visited) {
        visited[v] = true;
        System.out.print(v + " ");
        for (int neighbor : adj.get(v)) {
            if (!visited[neighbor]) dfsHelper(neighbor, visited);
        }
    }
}
