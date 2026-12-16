package leetcode.arrays.lc_1122_relative_sort_array.java;

// Problem: Relative Sort Array
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/relative-sort-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1122 - Relative Sort Array (Easy)
 *
 * Given two arrays arr1 and arr2, the elements of arr2 are distinct, and all elements in arr2 are also in arr1.
 *
 * Sort the elements of arr1 such that the relative ordering of items in arr1 are the same as in arr2.
 * Elements that do not appear in arr2 should be placed at the end of arr1 in ascending order.
 *
 * Example 1:
 *
 * Input: arr1 = [2,3,1,3,2,4,6,7,9,2,19], arr2 = [2,1,4,3,9,6]
 * Output: [2,2,2,1,4,3,3,9,6,7,19]
 *
 * Example 2:
 *
 * Input: arr1 = [28,6,22,8,44,17], arr2 = [22,28,8,6]
 * Output: [22,28,8,6,17,44]
 *
 * Constraints:
 *
 * - 1 <= arr1.length, arr2.length <= 1000
 *
 * - 0 <= arr1[i], arr2[i] <= 1000
 *
 * - All the elements of arr2 are distinct.
 *
 * - Each arr2[i] is in arr1.
 */
public class Solution1122_RelativeSortArray_Approach3 {

    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int maxElement = Arrays.stream(arr1).max().orElse(0);
        int[] count = new int[maxElement + 1];

        // Count occurrences of each element
        for (int element : arr1) {
            count[element]++;
        }

        List<Integer> result = new ArrayList<>();
        // Add elements as per relative order
        for (int value : arr2) {
            while (count[value] > 0) {
                result.add(value);
                count[value]--;
            }
        }

        // Add remaining elements in ascending order
        for (int num = 0; num <= maxElement; num++) {
            while (count[num] > 0) {
                result.add(num);
                count[num]--;
            }
        }

        // Convert ArrayList to array
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
