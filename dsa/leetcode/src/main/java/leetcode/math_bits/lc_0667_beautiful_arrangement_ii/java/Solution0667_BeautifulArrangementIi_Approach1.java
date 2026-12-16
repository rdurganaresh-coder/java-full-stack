package leetcode.math_bits.lc_0667_beautiful_arrangement_ii.java;

// Problem: Beautiful Arrangement II
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/beautiful-arrangement-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #667 - Beautiful Arrangement II (Medium)
 *
 * Given two integers n and k, construct a list answer that contains n different positive integers ranging
 * from 1 to n and obeys the following requirement:
 *
 * - Suppose this list is answer = [a_1, a_2, a_3, ... , a_n], then the list [|a_1 - a_2|, |a_2 - a_3|, |a_3
 * - a_4|, ... , |a_n-1 - a_n|] has exactly k distinct integers.
 *
 * Return the list answer. If there multiple valid answers, return any of them.
 *
 * Example 1:
 *
 * Input: n = 3, k = 1
 * Output: [1,2,3]
 * Explanation: The [1,2,3] has three different positive integers ranging from 1 to 3, and the [1,1] has
 * exactly 1 distinct integer: 1
 *
 * Example 2:
 *
 * Input: n = 3, k = 2
 * Output: [1,3,2]
 * Explanation: The [1,3,2] has three different positive integers ranging from 1 to 3, and the [2,1] has
 * exactly 2 distinct integers: 1 and 2.
 *
 * Constraints:
 *
 * - 1 <= k < n <= 10^4
 */
public class Solution0667_BeautifulArrangementIi_Approach1 {

    private ArrayList<ArrayList<Integer>> permutations(int[] nums) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<ArrayList<Integer>>();
        permute(ans, nums, 0);
        return ans;
    }

    private void permute(
        ArrayList<ArrayList<Integer>> ans,
        int[] nums,
        int start
    ) {
        if (start >= nums.length) {
            ArrayList<Integer> cur = new ArrayList<Integer>();
            for (int x : nums) cur.add(x);
            ans.add(cur);
        } else {
            for (int i = start; i < nums.length; i++) {
                swap(nums, start, i);
                permute(ans, nums, start + 1);
                swap(nums, start, i);
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private int numUniqueDiffs(ArrayList<Integer> arr) {
        boolean[] seen = new boolean[arr.size()];
        int ans = 0;

        for (int i = 0; i < arr.size() - 1; i++) {
            int delta = Math.abs(arr.get(i) - arr.get(i + 1));
            if (!seen[delta]) {
                ans++;
                seen[delta] = true;
            }
        }
        return ans;
    }

    public int[] constructArray(int n, int k) {
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = i + 1;
        }
        for (ArrayList<Integer> cand : permutations(nums)) {
            if (numUniqueDiffs(cand) == k) {
                int[] ans = new int[n];
                int i = 0;
                for (int x : cand) ans[i++] = x;
                return ans;
            }
        }
        return null;
    }
}
