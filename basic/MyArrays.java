/**
 * ARRAYS IN JAVA - 1D, 2D, Operations, and Utilities
 * @author Java Learning Collection
 */
import java.util.Arrays;

public class MyArrays {

    public static void main(String[] args) {
        
        // ==================== 1D ARRAY BASICS ====================
        System.out.println("=== 1D ARRAY BASICS ===");
        
        // Declaration and initialization
        int[] numbers = new int[5];           // Default values (0)
        int[] values = {10, 20, 30, 40, 50};  // With values
        int[] moreValues = new int[]{1, 2, 3}; // Explicit new
        
        // Accessing elements (0-indexed)
        System.out.println("First element: " + values[0]);  // 10
        System.out.println("Last element: " + values[values.length - 1]); // 50
        
        // Modifying elements
        values[2] = 35;
        System.out.println("Modified index 2: " + values[2]);
        
        // Array length
        System.out.println("Array length: " + values.length);
        
        // ==================== TRAVERSING ARRAYS ====================
        System.out.println("\n=== TRAVERSING ARRAYS ===");
        
        // Using for loop
        System.out.print("For loop: ");
        for (int i = 0; i < values.length; i++) {
            System.out.print(values[i] + " ");
        }
        System.out.println();
        
        // Using enhanced for loop
        System.out.print("For-each: ");
        for (int val : values) {
            System.out.print(val + " ");
        }
        System.out.println();
        
        // Using Arrays.toString()
        System.out.println("Arrays.toString: " + Arrays.toString(values));
        
        // ==================== COMMON OPERATIONS ====================
        System.out.println("\n=== COMMON OPERATIONS ===");
        
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        
        // Find sum and average
        int sum = 0;
        for (int val : arr) sum += val;
        double average = (double) sum / arr.length;
        System.out.println("Sum: " + sum + ", Average: " + average);
        
        // Find min and max
        int min = arr[0], max = arr[0];
        for (int val : arr) {
            if (val < min) min = val;
            if (val > max) max = val;
        }
        System.out.println("Min: " + min + ", Max: " + max);
        
        // Search for element
        int searchFor = 25;
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == searchFor) {
                index = i;
                break;
            }
        }
        System.out.println("Index of " + searchFor + ": " + index);
        
        // ==================== ARRAYS UTILITY CLASS ====================
        System.out.println("\n=== ARRAYS UTILITY CLASS ===");
        
        int[] original = {5, 2, 8, 1, 9};
        
        // Sort
        int[] sorted = Arrays.copyOf(original, original.length);
        Arrays.sort(sorted);
        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("Sorted:   " + Arrays.toString(sorted));
        
        // Binary search (array must be sorted)
        int found = Arrays.binarySearch(sorted, 8);
        System.out.println("Binary search for 8: index " + found);
        
        // Fill
        int[] filled = new int[5];
        Arrays.fill(filled, 7);
        System.out.println("Filled with 7: " + Arrays.toString(filled));
        
        // Compare
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        System.out.println("Arrays equal: " + Arrays.equals(arr1, arr2));
        
        // Copy
        int[] copied = Arrays.copyOf(original, 10);  // Padded with 0s
        System.out.println("Copied (size 10): " + Arrays.toString(copied));
        
        // ==================== 2D ARRAYS ====================
        System.out.println("\n=== 2D ARRAYS ===");
        
        // Declaration
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        // Accessing elements
        System.out.println("matrix[1][2] = " + matrix[1][2]); // 6
        
        // Dimensions
        System.out.println("Rows: " + matrix.length);
        System.out.println("Cols: " + matrix[0].length);
        
        // Traversing 2D array
        System.out.println("\nMatrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }
        
        // Jagged array (rows of different lengths)
        int[][] jagged = {
            {1, 2},
            {3, 4, 5, 6},
            {7}
        };
        System.out.println("\nJagged array:");
        for (int[] row : jagged) {
            System.out.println(Arrays.toString(row));
        }
        
        // ==================== ARRAY ALGORITHMS ====================
        System.out.println("\n=== ARRAY ALGORITHMS ===");
        
        // Reverse array
        int[] toReverse = {1, 2, 3, 4, 5};
        for (int i = 0; i < toReverse.length / 2; i++) {
            int temp = toReverse[i];
            toReverse[i] = toReverse[toReverse.length - 1 - i];
            toReverse[toReverse.length - 1 - i] = temp;
        }
        System.out.println("Reversed: " + Arrays.toString(toReverse));
        
        // Remove duplicates (from sorted array)
        int[] withDups = {1, 1, 2, 2, 2, 3, 4, 4, 5};
        int[] unique = Arrays.stream(withDups).distinct().toArray();
        System.out.println("Original: " + Arrays.toString(withDups));
        System.out.println("Unique:   " + Arrays.toString(unique));
        
        // Rotate array
        int[] toRotate = {1, 2, 3, 4, 5};
        int rotateBy = 2;
        int[] rotated = new int[toRotate.length];
        for (int i = 0; i < toRotate.length; i++) {
            rotated[(i + rotateBy) % toRotate.length] = toRotate[i];
        }
        System.out.println("Rotated by " + rotateBy + ": " + Arrays.toString(rotated));
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Merge two sorted arrays");
        System.out.println("2. Find second largest element");
        System.out.println("3. Transpose a matrix");
    }
}
