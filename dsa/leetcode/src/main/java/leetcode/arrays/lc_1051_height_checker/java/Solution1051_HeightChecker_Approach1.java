package leetcode.arrays.lc_1051_height_checker.java;

// Problem: Height Checker
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/height-checker/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1051 - Height Checker (Easy)
 *
 * A school is trying to take an annual photo of all the students. The students are asked to stand in a
 * single file line in non-decreasing order by height. Let this ordering be represented by the integer array
 * expected where expected[i] is the expected height of the i^th student in line.
 *
 * You are given an integer array heights representing the current order that the students are standing in.
 * Each heights[i] is the height of the i^th student in line (0-indexed).
 *
 * Return the number of indices where heights[i] != expected[i].
 *
 * Example 1:
 *
 * Input: heights = [1,1,4,2,1,3]
 * Output: 3
 * Explanation:
 * heights:  [1,1,4,2,1,3]
 * expected: [1,1,1,2,3,4]
 * Indices 2, 4, and 5 do not match.
 *
 * Example 2:
 *
 * Input: heights = [5,1,2,3,4]
 * Output: 5
 * Explanation:
 * heights:  [5,1,2,3,4]
 * expected: [1,2,3,4,5]
 * All indices do not match.
 *
 * Example 3:
 *
 * Input: heights = [1,2,3,4,5]
 * Output: 0
 * Explanation:
 * heights:  [1,2,3,4,5]
 * expected: [1,2,3,4,5]
 * All indices match.
 *
 * Constraints:
 *
 * - 1 <= heights.length <= 100
 *
 * - 1 <= heights[i] <= 100
 */
public class Solution1051_HeightChecker_Approach1 {

    // Function to perform bubble sort on the input array.
    private void bubbleSort(int[] arr) {
        int n = arr.length;
        // Loop through the array for bubble sort passes.
        for (int i = 0; i < n - 1; ++i) {
            // Inner loop to compare and swap elements.
            for (int j = 0; j < n - i - 1; ++j) {
                // Compare and swap if elements are in the wrong order.
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public int heightChecker(int[] heights) {
        // Sort the array using bubble sort.
        int[] sortedHeights = heights.clone();
        bubbleSort(sortedHeights);

        int count = 0;
        // Loop through the original and sorted arrays.
        for (int i = 0; i < sortedHeights.length; ++i) {
            // Increment count if elements at the same index differ.
            if (heights[i] != sortedHeights[i]) {
                count += 1;
            }
        }
        // Return the total count of differing elements.
        return count;
    }
}
