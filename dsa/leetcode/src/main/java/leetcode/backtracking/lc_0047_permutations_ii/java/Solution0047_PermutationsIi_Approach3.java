package leetcode.backtracking.lc_0047_permutations_ii.java;

// Problem: Permutations II
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/permutations-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #47 - Permutations II (Medium)
 *
 * Given a collection of numbers, nums, that might contain duplicates, return all possible unique
 * permutations in any order.
 *
 * Example 1:
 *
 * Input: nums = [1,1,2]
 * Output:
 * [[1,1,2],
 *  [1,2,1],
 *  [2,1,1]]
 *
 * Example 2:
 *
 * Input: nums = [1,2,3]
 * Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 8
 *
 * - -10 <= nums[i] <= 10
 */
public class Solution0047_PermutationsIi_Approach3 {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        backtrack(res, nums, new ArrayList<>(), new boolean[nums.length]);
        return res;
    }

    public void backtrack(List<List<Integer>> res,
                          int[] nums,
                          List<Integer> path,
                          boolean[] visited) {
        if (path.size() == nums.length) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (visited[i] ||
                    (i > 0 && nums[i - 1] == nums[i] && visited[i - 1]))
                continue;

            visited[i] = true;
            path.add(nums[i]);

            backtrack(res, nums, path, visited);

            visited[i] = false;
            path.remove(path.size() - 1);
        }
    }
}
