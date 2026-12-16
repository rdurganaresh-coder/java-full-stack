package leetcode.linked_list.lc_3510_minimum_pair_removal_to_sort_array_ii.java;

// Problem: Minimum Pair Removal to Sort Array II
// Approach 3/3: 💤 You don't understand? You'll understand NOW! 💤
// Source: https://leetcode.com/problems/minimum-pair-removal-to-sort-array-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3510 - Minimum Pair Removal to Sort Array II (Hard)
 *
 * Given an array nums, you can perform the following operation any number of times:
 *
 * - Select the adjacent pair with the minimum sum in nums. If multiple such pairs exist, choose the
 * leftmost one.
 *
 * - Replace the pair with their sum.
 *
 * Return the minimum number of operations needed to make the array non-decreasing.
 *
 * An array is said to be non-decreasing if each element is greater than or equal to its previous element
 * (if it exists).
 *
 * Example 1:
 *
 * Input: nums = [5,2,3,1]
 *
 * Output: 2
 *
 * Explanation:
 *
 * - The pair (3,1) has the minimum sum of 4. After replacement, nums = [5,2,4].
 *
 * - The pair (2,4) has the minimum sum of 6. After replacement, nums = [5,6].
 *
 * The array nums became non-decreasing in two operations.
 *
 * Example 2:
 *
 * Input: nums = [1,2,2]
 *
 * Output: 0
 *
 * Explanation:
 *
 * The array nums is already sorted.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^9 <= nums[i] <= 10^9
 */
public class Solution3510_MinimumPairRemovalToSortArrayIi_Approach3 {
    public int minimumPairRemoval(int[] nums) {
        int n = nums.length;
        if (n <= 1) return 0;
        
        // → First, check if the array is already sorted
        boolean already_sorted = true;
        for (int i = 1; i < n; i++) {
            if (nums[i] < nums[i - 1]) {
                already_sorted = false;
                break;
            }
        }
        if (already_sorted) return 0;
}
