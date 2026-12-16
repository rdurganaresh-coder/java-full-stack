package leetcode.arrays.lc_1287_element_appearing_more_than_25_in_sorted_array.java;

// Problem: Element Appearing More Than 25% In Sorted Array
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/element-appearing-more-than-25-in-sorted-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1287 - Element Appearing More Than 25% In Sorted Array (Easy)
 *
 * Given an integer array sorted in non-decreasing order, there is exactly one integer in the array that
 * occurs more than 25% of the time, return that integer.
 *
 * Example 1:
 *
 * Input: arr = [1,2,2,6,6,6,6,7,10]
 * Output: 6
 *
 * Example 2:
 *
 * Input: arr = [1,1]
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 10^4
 *
 * - 0 <= arr[i] <= 10^5
 */
public class Solution1287_ElementAppearingMoreThan25InSortedArray_Approach1 {
    public int findSpecialInteger(int[] arr) {
        Map<Integer, Integer> counts = new HashMap();
        for (int num : arr) {
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }
        
        int target = arr.length / 4;
        for (int key : counts.keySet()) {
            if (counts.get(key) > target) {
                return key;
            }
        }
        
        return -1;
    }
}
