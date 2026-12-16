package leetcode.backtracking.lc_0046_permutations.java;

// Problem: Permutations
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/permutations/

import java.util.*;

import java.util.ArrayList;
import java.util.Arrays;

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
public class Solution0046_Permutations_Approach2 {

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        function(ans, nums, 0);
        return ans;
    }

    public void function(List<List<Integer>> ans, int[] arr, int start) {
        if (start == arr.length) {
            List<Integer> list = new ArrayList();
            for (int i = 0; i < arr.length; i++) list.add(arr[i]);
            ans.add(list);
            return;
        }

        for (int i = start; i < arr.length; i++) {
            swap(arr, start, i);
            function(ans, arr, start + 1);
            swap(arr, start, i);
        }
    }

    public void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}
