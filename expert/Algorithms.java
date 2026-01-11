/**
 * ALGORITHMS - Sorting, Searching, Graph Algorithms
 * @author Java Learning Collection
 */
import java.util.*;

public class Algorithms {

    public static void main(String[] args) {
        
        // ==================== SORTING ALGORITHMS ====================
        System.out.println("=== SORTING ALGORITHMS ===");
        
        int[] original = {64, 34, 25, 12, 22, 11, 90};
        int[] arr;
        
        // Bubble Sort - O(n²)
        arr = original.clone();
        bubbleSort(arr);
        System.out.println("Bubble Sort: " + Arrays.toString(arr));
        
        // Selection Sort - O(n²)
        arr = original.clone();
        selectionSort(arr);
        System.out.println("Selection Sort: " + Arrays.toString(arr));
        
        // Insertion Sort - O(n²)
        arr = original.clone();
        insertionSort(arr);
        System.out.println("Insertion Sort: " + Arrays.toString(arr));
        
        // Merge Sort - O(n log n)
        arr = original.clone();
        mergeSort(arr, 0, arr.length - 1);
        System.out.println("Merge Sort: " + Arrays.toString(arr));
        
        // Quick Sort - O(n log n) average
        arr = original.clone();
        quickSort(arr, 0, arr.length - 1);
        System.out.println("Quick Sort: " + Arrays.toString(arr));
        
        // Heap Sort - O(n log n)
        arr = original.clone();
        heapSort(arr);
        System.out.println("Heap Sort: " + Arrays.toString(arr));
        
        // ==================== SEARCHING ALGORITHMS ====================
        System.out.println("\n=== SEARCHING ALGORITHMS ===");
        
        int[] sorted = {11, 12, 22, 25, 34, 64, 90};
        
        // Linear Search - O(n)
        int linearResult = linearSearch(sorted, 25);
        System.out.println("Linear Search for 25: index " + linearResult);
        
        // Binary Search - O(log n)
        int binaryResult = binarySearch(sorted, 25);
        System.out.println("Binary Search for 25: index " + binaryResult);
        
        // Binary Search Recursive
        int binaryRecResult = binarySearchRecursive(sorted, 25, 0, sorted.length - 1);
        System.out.println("Binary Search (recursive) for 25: index " + binaryRecResult);
        
        // ==================== GRAPH ALGORITHMS ====================
        System.out.println("\n=== GRAPH ALGORITHMS ===");
        
        // Dijkstra's Shortest Path
        int[][] graph = {
            {0, 4, 0, 0, 0, 0, 0, 8, 0},
            {4, 0, 8, 0, 0, 0, 0, 11, 0},
            {0, 8, 0, 7, 0, 4, 0, 0, 2},
            {0, 0, 7, 0, 9, 14, 0, 0, 0},
            {0, 0, 0, 9, 0, 10, 0, 0, 0},
            {0, 0, 4, 14, 10, 0, 2, 0, 0},
            {0, 0, 0, 0, 0, 2, 0, 1, 6},
            {8, 11, 0, 0, 0, 0, 1, 0, 7},
            {0, 0, 2, 0, 0, 0, 6, 7, 0}
        };
        
        System.out.println("Dijkstra from vertex 0:");
        dijkstra(graph, 0);
        
        // ==================== DYNAMIC PROGRAMMING ====================
        System.out.println("\n=== DYNAMIC PROGRAMMING ===");
        
        // Fibonacci
        System.out.println("Fibonacci(10) = " + fibonacciDP(10));
        
        // Longest Common Subsequence
        String s1 = "AGGTAB", s2 = "GXTXAYB";
        System.out.println("LCS('" + s1 + "', '" + s2 + "') = " + lcs(s1, s2));
        
        // Knapsack
        int[] weights = {10, 20, 30};
        int[] values = {60, 100, 120};
        int capacity = 50;
        System.out.println("Knapsack (capacity=" + capacity + "): " + 
            knapsack(weights, values, capacity));
        
        // ==================== STRING ALGORITHMS ====================
        System.out.println("\n=== STRING ALGORITHMS ===");
        
        String text = "AABAACAADAABAAABAA";
        String pattern = "AABA";
        
        List<Integer> kmpResult = kmpSearch(text, pattern);
        System.out.println("KMP Search '" + pattern + "' in '" + text + "': " + kmpResult);
        
        // ==================== BACKTRACKING ====================
        System.out.println("\n=== BACKTRACKING ===");
        
        // N-Queens
        int n = 4;
        List<List<String>> nQueensResult = solveNQueens(n);
        System.out.println("N-Queens (n=" + n + ") solutions: " + nQueensResult.size());
        if (!nQueensResult.isEmpty()) {
            System.out.println("First solution:");
            nQueensResult.get(0).forEach(row -> System.out.println("  " + row));
        }
        
        System.out.println("\n=== COMPLEXITY SUMMARY ===");
        System.out.println("Bubble/Selection/Insertion: O(n²)");
        System.out.println("Merge/Heap Sort: O(n log n)");
        System.out.println("Quick Sort: O(n log n) average, O(n²) worst");
        System.out.println("Binary Search: O(log n)");
        System.out.println("Dijkstra: O(V² or E log V with heap)");
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Implement counting sort for integers");
        System.out.println("2. Implement A* path finding");
        System.out.println("3. Solve subset sum with DP");
    }
    
    // ==================== SORTING ====================
    
    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    
    static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }
    
    static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
    
    static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }
    
    static void merge(int[] arr, int left, int mid, int right) {
        int[] leftArr = Arrays.copyOfRange(arr, left, mid + 1);
        int[] rightArr = Arrays.copyOfRange(arr, mid + 1, right + 1);
        
        int i = 0, j = 0, k = left;
        while (i < leftArr.length && j < rightArr.length) {
            arr[k++] = leftArr[i] <= rightArr[j] ? leftArr[i++] : rightArr[j++];
        }
        while (i < leftArr.length) arr[k++] = leftArr[i++];
        while (j < rightArr.length) arr[k++] = rightArr[j++];
    }
    
    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }
    
    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        int temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }
    
    static void heapSort(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0]; arr[0] = arr[i]; arr[i] = temp;
            heapify(arr, i, 0);
        }
    }
    
    static void heapify(int[] arr, int n, int i) {
        int largest = i, left = 2 * i + 1, right = 2 * i + 2;
        if (left < n && arr[left] > arr[largest]) largest = left;
        if (right < n && arr[right] > arr[largest]) largest = right;
        if (largest != i) {
            int swap = arr[i]; arr[i] = arr[largest]; arr[largest] = swap;
            heapify(arr, n, largest);
        }
    }
    
    // ==================== SEARCHING ====================
    
    static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }
    
    static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
    
    static int binarySearchRecursive(int[] arr, int target, int left, int right) {
        if (left > right) return -1;
        int mid = left + (right - left) / 2;
        if (arr[mid] == target) return mid;
        return arr[mid] < target 
            ? binarySearchRecursive(arr, target, mid + 1, right)
            : binarySearchRecursive(arr, target, left, mid - 1);
    }
    
    // ==================== DIJKSTRA ====================
    
    static void dijkstra(int[][] graph, int src) {
        int V = graph.length;
        int[] dist = new int[V];
        boolean[] visited = new boolean[V];
        
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        
        for (int i = 0; i < V - 1; i++) {
            int u = -1, minDist = Integer.MAX_VALUE;
            for (int j = 0; j < V; j++) {
                if (!visited[j] && dist[j] < minDist) {
                    minDist = dist[j];
                    u = j;
                }
            }
            visited[u] = true;
            
            for (int v = 0; v < V; v++) {
                if (!visited[v] && graph[u][v] != 0 && 
                    dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }
        
        for (int i = 0; i < V; i++) {
            System.out.println("  Vertex " + i + ": distance = " + dist[i]);
        }
    }
    
    // ==================== DYNAMIC PROGRAMMING ====================
    
    static int fibonacciDP(int n) {
        if (n <= 1) return n;
        int[] dp = new int[n + 1];
        dp[0] = 0; dp[1] = 1;
        for (int i = 2; i <= n; i++) dp[i] = dp[i - 1] + dp[i - 2];
        return dp[n];
    }
    
    static int lcs(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }
    
    static int knapsack(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= capacity; w++) {
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(values[i - 1] + dp[i - 1][w - weights[i - 1]], 
                                       dp[i - 1][w]);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        return dp[n][capacity];
    }
    
    // ==================== KMP ====================
    
    static List<Integer> kmpSearch(String text, String pattern) {
        List<Integer> result = new ArrayList<>();
        int[] lps = buildLPS(pattern);
        int i = 0, j = 0;
        
        while (i < text.length()) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++; j++;
            }
            if (j == pattern.length()) {
                result.add(i - j);
                j = lps[j - 1];
            } else if (i < text.length() && text.charAt(i) != pattern.charAt(j)) {
                if (j != 0) j = lps[j - 1];
                else i++;
            }
        }
        return result;
    }
    
    static int[] buildLPS(String pattern) {
        int[] lps = new int[pattern.length()];
        int len = 0, i = 1;
        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                lps[i++] = ++len;
            } else if (len != 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        return lps;
    }
    
    // ==================== N-QUEENS ====================
    
    static List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');
        solveNQueens(board, 0, result);
        return result;
    }
    
    static void solveNQueens(char[][] board, int row, List<List<String>> result) {
        if (row == board.length) {
            List<String> solution = new ArrayList<>();
            for (char[] r : board) solution.add(new String(r));
            result.add(solution);
            return;
        }
        for (int col = 0; col < board.length; col++) {
            if (isSafe(board, row, col)) {
                board[row][col] = 'Q';
                solveNQueens(board, row + 1, result);
                board[row][col] = '.';
            }
        }
    }
    
    static boolean isSafe(char[][] board, int row, int col) {
        for (int i = 0; i < row; i++) if (board[i][col] == 'Q') return false;
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--)
            if (board[i][j] == 'Q') return false;
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++)
            if (board[i][j] == 'Q') return false;
        return true;
    }
}
