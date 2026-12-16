package leetcode.arrays.lc_0442_find_all_duplicates_in_an_array.java;

// Problem: Find All Duplicates in an Array
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/find-all-duplicates-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #442 - Find All Duplicates in an Array (Medium)
 *
 * Given an integer array nums of length n where all the integers of nums are in the range [1, n] and each
 * integer appears at most twice, return an array of all the integers that appears twice.
 *
 * You must write an algorithm that runs in O(n) time and uses only constant auxiliary space, excluding the
 * space needed to store the output
 *
 * Example 1:
 *
 * Input: nums = [4,3,2,7,8,2,3,1]
 * Output: [2,3]
 *
 * Example 2:
 *
 * Input: nums = [1,1,2]
 * Output: [1]
 *
 * Example 3:
 *
 * Input: nums = [1]
 * Output: []
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= n <= 10^5
 *
 * - 1 <= nums[i] <= n
 *
 * - Each element in nums appears once or twice.
 */
public class Solution0442_FindAllDuplicatesInAnArray {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> res = new ArrayList<>();

        for (int n : nums) {
            n = Math.abs(n);
            if (nums[n - 1] < 0)
                res.add(n);
            nums[n - 1] = -nums[n - 1];
        }

        return res;
    }
}
