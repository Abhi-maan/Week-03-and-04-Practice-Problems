import java.util.*;

public class Solution {

    // 🔹 Linear Search (unsorted)
    static int linearSearch(int[] arr, int target) {
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                System.out.println("Linear Found at index: " + i);
                System.out.println("Comparisons: " + comparisons);
                return i;
            }
        }

        System.out.println("Not Found (Linear), Comparisons: " + comparisons);
        return -1;
    }

    // 🔹 Binary Search: lower_bound (insertion point)
    static int lowerBound(int[] arr, int target) {
        int low = 0, high = arr.length;

        while (low < high) {
            int mid = (low + high) / 2;

            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low; // insertion index
    }

    // 🔹 Binary Search: upper_bound
    static int upperBound(int[] arr, int target) {
        int low = 0, high = arr.length;

        while (low < high) {
            int mid = (low + high) / 2;

            if (arr[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    // 🔹 Floor (largest ≤ target)
    static Integer floor(int[] arr, int target) {
        int idx = lowerBound(arr, target);

        if (idx == arr.length) return arr[arr.length - 1];
        if (arr[idx] == target) return arr[idx];
        if (idx == 0) return null;

        return arr[idx - 1];
    }

    // 🔹 Ceiling (smallest ≥ target)
    static Integer ceiling(int[] arr, int target) {
        int idx = lowerBound(arr, target);

        if (idx == arr.length) return null;
        return arr[idx];
    }

    public static void main(String[] args) {

        int[] risks = {10, 25, 50, 100};
        int target = 30;

        // 🔹 Linear Search
        linearSearch(risks, target);

        // 🔹 Binary Search (insertion point)
        int insertPos = lowerBound(risks, target);
        System.out.println("Insertion Index (lower_bound): " + insertPos);

        // 🔹 Floor & Ceiling
        System.out.println("Floor: " + floor(risks, target));
        System.out.println("Ceiling: " + ceiling(risks, target));
    }
}