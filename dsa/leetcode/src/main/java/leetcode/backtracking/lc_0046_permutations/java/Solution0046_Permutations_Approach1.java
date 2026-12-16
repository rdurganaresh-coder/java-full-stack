package leetcode.backtracking.lc_0046_permutations.java;

// Problem: Permutations
// Approach 1/2: 🔥MOST OPTIMAL APPROACH : swapping || BEATS 100% ✅|| Beginner friendly Code👑
// Source: https://leetcode.com/problems/permutations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #46 - Permutations (Medium)
 *
 * Given an array nums of distinct integers, return all the possible permutations. You can return the answer
 * in any order.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3]
 * Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
 *
 * Example 2:
 *
 * Input: nums = [0,1]
 * Output: [[0,1],[1,0]]
 *
 * Example 3:
 *
 * Input: nums = [1]
 * Output: [[1]]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 6
 *
 * - -10 <= nums[i] <= 10
 *
 * - All the integers of nums are unique.
 */
public class Solution0046_Permutations_Approach1 {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        permuteHelper(nums, 0, res);
        return res;
    }

    private void permuteHelper(int[] nums, int i, List<List<Integer>> res) {
        if (i == nums.length) {
            List<Integer> permutation = new ArrayList<>();
            for (int num : nums) permutation.add(num);
            res.add(permutation);
            return;
        }

        for (int j = i; j < nums.length; j++) {
            swap(nums, i, j);
            permuteHelper(nums, i + 1, res);
            swap(nums, i, j); // backtrack
        }
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
