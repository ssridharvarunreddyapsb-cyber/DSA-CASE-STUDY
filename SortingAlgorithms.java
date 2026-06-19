// FinPulse – CO5: Advanced Sorting & Data Ranking
// Merge Sort, Quick Sort, Heap Sort, Counting Sort
// Student: YARRAMSETTY RATNA PRIYA | Roll: 2520030156 | Branch: CSE

import java.util.Arrays;

public class SortingAlgorithms {

    // ─────────────────────────────────────────────────────────────────────
    // 1. MERGE SORT — Stable sort for transaction histories O(n log n)
    // ─────────────────────────────────────────────────────────────────────
    static void merge(int[] arr, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        int[] L = new int[n1], R = new int[n2];

        System.arraycopy(arr, l,     L, 0, n1);
        System.arraycopy(arr, m + 1, R, 0, n2);

        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2)
            arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    static void mergeSort(int[] arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    // ─────────────────────────────────────────────────────────────────────
    // 2. QUICK SORT — Rank customers by credit score / transaction value
    // ─────────────────────────────────────────────────────────────────────
    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
            }
        }
        int tmp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = tmp;
        return i + 1;
    }

    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // ─────────────────────────────────────────────────────────────────────
    // 3. HEAP SORT — Prioritize high-value financial alerts O(n log n)
    // ─────────────────────────────────────────────────────────────────────
    static void heapify(int[] arr, int n, int i) {
        int largest = i, l = 2*i+1, r = 2*i+2;
        if (l < n && arr[l] > arr[largest]) largest = l;
        if (r < n && arr[r] > arr[largest]) largest = r;
        if (largest != i) {
            int tmp = arr[i]; arr[i] = arr[largest]; arr[largest] = tmp;
            heapify(arr, n, largest);
        }
    }

    static void heapSort(int[] arr) {
        int n = arr.length;
        // Build max-heap
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(arr, n, i);
        // Extract elements from heap one by one
        for (int i = n - 1; i > 0; i--) {
            int tmp = arr[0]; arr[0] = arr[i]; arr[i] = tmp;
            heapify(arr, i, 0);
        }
    }

    // Get top-K largest elements using max-heap (before sorting destroys order)
    static int[] topK(int[] original, int k) {
        int[] arr = Arrays.copyOf(original, original.length);
        int n = arr.length;
        // Build max-heap
        for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = arr[0];                          // root = max
            int tmp = arr[0]; arr[0] = arr[n-1-i]; arr[n-1-i] = tmp;
            heapify(arr, n - 1 - i, 0);
        }
        return result;
    }

    // ─────────────────────────────────────────────────────────────────────
    // 4. COUNTING SORT — Sort large numeric Transaction IDs O(n + k)
    // ─────────────────────────────────────────────────────────────────────
    static int[] countingSort(int[] arr, int maxVal) {
        int[] count  = new int[maxVal + 1];
        int[] output = new int[arr.length];

        for (int x : arr) count[x]++;                   // frequency
        for (int i = 1; i <= maxVal; i++) count[i] += count[i-1]; // prefix sum
        for (int i = arr.length - 1; i >= 0; i--) {     // build output (stable)
            output[count[arr[i]] - 1] = arr[i];
            count[arr[i]]--;
        }
        return output;
    }

    // ─────────────────────────────────────────────────────────────────────
    // MAIN
    // ─────────────────────────────────────────────────────────────────────
    public static void main(String[] args) {

        int[] data = {38200, 12500, 7800, 54000, 23100, 9400, 61000, 4500, 31700, 18900};

        System.out.println("=== FinPulse – Advanced Sorting & Data Ranking ===");
        System.out.println("Dataset: 10 customer transaction records (amounts in Rs.)");
        System.out.println("Input:  " + Arrays.toString(data));
        System.out.println();

        // ── 1. Merge Sort ─────────────────────────────────────────────────
        System.out.println("━".repeat(65));
        System.out.println(" 1. MERGE SORT  (Stable sort for transaction history)");
        System.out.println("━".repeat(65));
        int[] ms = Arrays.copyOf(data, data.length);
        mergeSort(ms, 0, ms.length - 1);
        System.out.println("  Sorted:  " + Arrays.toString(ms));
        System.out.println("  [INFO] Stable sort – equal elements maintain original order.");
        System.out.println("  Time: O(n log n) | Space: O(n)");

        // ── 2. Quick Sort ─────────────────────────────────────────────────
        System.out.println("\n" + "━".repeat(65));
        System.out.println(" 2. QUICK SORT  (Rank customers by credit score)");
        System.out.println("━".repeat(65));
        int[] qs = Arrays.copyOf(data, data.length);
        quickSort(qs, 0, qs.length - 1);
        System.out.println("  Sorted:  " + Arrays.toString(qs));
        System.out.println("  [INFO] In-place sort – no extra space needed.");
        System.out.println("  Time: O(n log n) avg | Space: O(log n)");

        // ── 3. Heap Sort ──────────────────────────────────────────────────
        System.out.println("\n" + "━".repeat(65));
        System.out.println(" 3. HEAP SORT   (Prioritize high-value financial alerts)");
        System.out.println("━".repeat(65));
        int[] topAlerts = topK(data, 3);
        System.out.println("  Top-3 High-Value Alerts: Rs." + topAlerts[0]
                + ", Rs." + topAlerts[1] + ", Rs." + topAlerts[2]);
        int[] hs = Arrays.copyOf(data, data.length);
        heapSort(hs);
        System.out.println("  Sorted:  " + Arrays.toString(hs));
        System.out.println("  Time: O(n log n) | Space: O(1)");

        // ── 4. Counting Sort ──────────────────────────────────────────────
        System.out.println("\n" + "━".repeat(65));
        System.out.println(" 4. COUNTING SORT  (Sort large numeric Transaction IDs)");
        System.out.println("━".repeat(65));
        int[] txnIds = {5, 3, 8, 1, 9, 2, 7, 4, 6, 0};
        System.out.println("  TXN IDs (0-9 range): " + Arrays.toString(txnIds));
        int[] sorted = countingSort(txnIds, 9);
        System.out.println("  Sorted TXN IDs:      " + Arrays.toString(sorted));
        System.out.println("  Time: O(n + k) | Space: O(k)  [k = range of values]");

        // ── Comparison Summary ────────────────────────────────────────────
        System.out.println("\n" + "━".repeat(65));
        System.out.println(" ALGORITHM COMPARISON SUMMARY");
        System.out.println("━".repeat(65));
        System.out.printf("  %-16s | %-14s | %-8s | %-7s | %s%n",
                "Algorithm", "Time", "Space", "Stable", "FinPulse Use");
        System.out.println("  " + "-".repeat(72));
        System.out.printf("  %-16s | %-14s | %-8s | %-7s | %s%n",
                "Merge Sort",    "O(n log n)", "O(n)",     "Yes", "Audit trail reports");
        System.out.printf("  %-16s | %-14s | %-8s | %-7s | %s%n",
                "Quick Sort",    "O(n log n)", "O(log n)", "No",  "Customer credit ranking");
        System.out.printf("  %-16s | %-14s | %-8s | %-7s | %s%n",
                "Heap Sort",     "O(n log n)", "O(1)",     "No",  "Top-K alert extraction");
        System.out.printf("  %-16s | %-14s | %-8s | %-7s | %s%n",
                "Counting Sort", "O(n + k)",   "O(k)",     "Yes", "Transaction ID sorting");

        System.out.println("\nBUILD SUCCESSFUL");
    }
}
