package ie.atu.sw;

import java.util.Arrays;
import java.util.Random;

/**
 * Project: Sorting Algorithms Benchmarking
 * Student ID: G00472875
 * * References & Acknowledgments:
 * - Basic sort logic adapted from GeeksforGeeks and Wikipedia.
 * - Algorithmic theory based on Harel, D. (2004) "Algorithmics: The Spirit of Computing", 
 * specifically Chapter 6 regarding "The Efficiency of Algorithms".
 * - https://en.wikipedia.org/wiki/Bubble_sort
 * - https://en.wikipedia.org/wiki/Insertion_sort
 * - Implementation patterns informed by Cormen et al. (CLRS) "Introduction to Algorithms"
 * and Sedgewick & Wayne "Algorithms"[cite: 78].
 * - Structural guidance from Heineman, Pollice & Selkow (2016) "Algorithms in a Nutshell".
 * - https://en.wikipedia.org/wiki/Selection_sort
 */
public class SortingBenchmark {

    // ==========================================
    // 1. ELEMENTARY SORTING ALGORITHMS
    // ==========================================

    /**
     * Bubble Sort: A simple comparison sort that repeatedly steps through the list, 
     * compares adjacent elements, and swaps them if they are in the wrong order.
     * Logic Source: GeeksforGeeks / Wikipedia[cite: 13].
     */
    public static void bubbleSort(int[] arr) {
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

    /**
     * Selection Sort: Selection Sort is similar to Insertion Sort. Basically we find the smallest
     value in the unsorted section of the array, and it put it at the lowest index
     of the unsorted section of the array (initially none of the array is sorted so
     this would be index 0). This algorithm divides the input list into two parts: a sorted 
     * sublist and an unsorted sublist. It repeatedly finds the minimum element 
     * from the unsorted part and puts it at the beginning.
     * Logic Source: Algorithms in a Nutshell (Heineman et al.)[cite: 78].
     */
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    /**
     * Insertion Sort: This algorithm maintains a 'sorted' portion at the front 
     * of the array. It takes each new element and 'inserts' it into the 
     * correct position by shifting larger elements to the right.
     * Logic Source: Wikipedia (Visual Example) & CLRS "Introduction to Algorithms".
     */
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        // Start from the second element (index 1) as the first is 'sorted' by default
        for (int i = 1; i < n; ++i) {
            int key = arr[i]; // The element we are currently positioning
            int j = i - 1;

            /* Move elements of arr[0..i-1] that are greater than the key
               to one position ahead of their current position */
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            // Place the key in its correct sorted location
            arr[j + 1] = key;
        }
    }

    // ==========================================
    // 2. EFFICIENT COMPARISON SORT: QUICK SORT
    // ==========================================

    /**
     * Quick Sort: A divide-and-conquer algorithm that picks an element as a 'pivot' 
     * and partitions the given array around the picked pivot.
     * Logic Source: Sedgewick & Wayne / Lecture Notes.
     */
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // Last element as pivot
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    // ==========================================
    // 3. NON-COMPARISON SORT: COUNTING SORT
    // ==========================================

    /**
     * Counting Sort: An integer sorting algorithm that operates by counting 
     * the number of objects that possess each distinct key value.
     * Logic Source: Introduction to Algorithms (CLRS)[cite: 78].
     */
    public static void countingSort(int[] arr) {
        if (arr.length == 0) return;
        int max = Arrays.stream(arr).max().getAsInt();
        int min = Arrays.stream(arr).min().getAsInt();
        int range = max - min + 1;
        int[] count = new int[range];
        int[] output = new int[arr.length];

        for (int value : arr) {
            count[value - min]++;
        }
        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }
        for (int i = arr.length - 1; i >= 0; i--) {
            output[count[arr[i] - min] - 1] = arr[i];
            count[arr[i] - min]--;
        }
        System.arraycopy(output, 0, arr, 0, arr.length);
    }

    // ==========================================
    // 4. MAIN BENCHMARKING METHOD
    // ==========================================

    public static void main(String[] args) {
        // Suggested input sizes from Figure 1 [cite: 17, 18, 33]
        int[] sizes = {100, 250, 500, 750, 1000, 1250, 2500, 3750, 5000, 6250, 7500, 8750, 10000};
        Random rand = new Random();

        // Print header for the table [cite: 24, 67]
        System.out.printf("%-10s %-12s %-12s %-12s %-12s %-12s\n", 
                          "Size (n)", "Bubble", "Selection", "Insertion", "Counting", "Quick");
        System.out.println("-------------------------------------------------------------------------");

        for (int n : sizes) {
            System.out.printf("%-10d", n);

            for (int algo = 0; algo < 5; algo++) {
                double totalTimeMillis = 0.0;

                // Requirement: Measure each size 10 times and take the average 
                for (int run = 0; run < 10; run++) {
                    int[] arr = new int[n];
                    for (int i = 0; i < n; i++) {
                        arr[i] = rand.nextInt(10001); // Random integers for benchmarking [cite: 15]
                    }

                    long startTime = System.nanoTime();

                    switch (algo) {
                        case 0: bubbleSort(arr); break;
                        case 1: selectionSort(arr); break;
                        case 2: insertionSort(arr); break;
                        case 3: countingSort(arr); break;
                        case 4: quickSort(arr, 0, arr.length - 1); break;
                    }

                    long endTime = System.nanoTime();
                    // Convert nanoseconds to milliseconds [cite: 23, 50]
                    totalTimeMillis += (endTime - startTime) / 1_000_000.0;
                }
                
                // Output average formatted to 3 decimal places [cite: 24]
                System.out.printf("%-12.3f", totalTimeMillis / 10.0);
            }
            System.out.println();
        }
    }
}