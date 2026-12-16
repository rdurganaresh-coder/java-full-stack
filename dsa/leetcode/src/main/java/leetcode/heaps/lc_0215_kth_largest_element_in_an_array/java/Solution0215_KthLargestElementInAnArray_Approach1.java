package leetcode.heaps.lc_0215_kth_largest_element_in_an_array.java;

// Problem: Kth Largest Element in an Array
// Approach 1/2: 【Video】4 solutions with sorting, heap, counting sort and quick select
// Source: https://leetcode.com/problems/kth-largest-element-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #215 - Kth Largest Element in an Array (Medium)
 *
 * Given an integer array nums and an integer k, return the k^th largest element in the array.
 *
 * Note that it is the k^th largest element in the sorted order, not the k^th distinct element.
 *
 * Can you solve it without sorting?
 *
 * Example 1:
 *
 * Input: nums = [3,2,1,5,6,4], k = 2
 * Output: 5
 *
 * Example 2:
 *
 * Input: nums = [3,2,3,1,2,4,5,5,6], k = 4
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= k <= nums.length <= 10^5
 *
 * - -10^4 <= nums[i] <= 10^4
 */
public class Solution0215_KthLargestElementInAnArray_Approach1 {
    public int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums);
        return nums[nums.length - k];        
    }
}
