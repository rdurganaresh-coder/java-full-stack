package leetcode.binary_search.lc_2089_find_target_indices_after_sorting_array.java;

// Problem: Find Target Indices After Sorting Array
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/find-target-indices-after-sorting-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2089 - Find Target Indices After Sorting Array (Easy)
 *
 * You are given a 0-indexed integer array nums and a target element target.
 *
 * A target index is an index i such that nums[i] == target.
 *
 * Return a list of the target indices of nums after sorting nums in non-decreasing order. If there are no
 * target indices, return an empty list. The returned list must be sorted in increasing order.
 *
 * Example 1:
 *
 * Input: nums = [1,2,5,2,3], target = 2
 * Output: [1,2]
 * Explanation: After sorting, nums is [1,2,2,3,5].
 * The indices where nums[i] == 2 are 1 and 2.
 *
 * Example 2:
 *
 * Input: nums = [1,2,5,2,3], target = 3
 * Output: [3]
 * Explanation: After sorting, nums is [1,2,2,3,5].
 * The index where nums[i] == 3 is 3.
 *
 * Example 3:
 *
 * Input: nums = [1,2,5,2,3], target = 5
 * Output: [4]
 * Explanation: After sorting, nums is [1,2,2,3,5].
 * The index where nums[i] == 5 is 4.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 1 <= nums[i], target <= 100
 */
public class Solution2089_FindTargetIndicesAfterSortingArray_Approach2 {

    public List<Integer> targetIndices(int[] nums, int target) {
        int cnt1 = 0; // Number of elements less than target
        int cnt2 = 0; // Number of elements equal to target

        for (int num : nums) {
            if (num < target) {
                cnt1++;
            } else if (num == target) {
                cnt2++;
            }
        }

        List<Integer> res = new ArrayList<>();
        for (int i = cnt1; i < cnt1 + cnt2; i++) {
            res.add(i);
        }
        return res;
    }
}
