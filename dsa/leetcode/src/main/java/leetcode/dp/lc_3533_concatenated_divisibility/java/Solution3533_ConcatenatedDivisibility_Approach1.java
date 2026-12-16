package leetcode.dp.lc_3533_concatenated_divisibility.java;

// Problem: Concatenated Divisibility
// Approach 1/3: Dp with BitMasking ||Recursion + Memoization || O(n×100 ×2^n) || Made Simple 
// Source: https://leetcode.com/problems/concatenated-divisibility/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3533 - Concatenated Divisibility (Hard)
 *
 * You are given an array of positive integers nums and a positive integer k.
 *
 * A permutation of nums is said to form a divisible concatenation if, when you concatenate the decimal
 * representations of the numbers in the order specified by the permutation, the resulting number is
 * divisible by k.
 *
 * Return the lexicographically smallest permutation (when considered as a list of integers) that forms a
 * divisible concatenation. If no such permutation exists, return an empty list.
 *
 * Example 1:
 *
 * Input: nums = [3,12,45], k = 5
 *
 * Output: [3,12,45]
 *
 * Explanation:
 *
 * Permutation |
 * Concatenated Value |
 * Divisible by 5 |
 *
 * [3, 12, 45] |
 * 31245 |
 * Yes |
 *
 * [3, 45, 12] |
 * 34512 |
 * No |
 *
 * [12, 3, 45] |
 * 12345 |
 * Yes |
 *
 * [12, 45, 3] |
 * 12453 |
 * No |
 *
 * [45, 3, 12] |
 * 45312 |
 * No |
 *
 * [45, 12, 3] |
 * 45123 |
 * No |
 *
 * The lexicographically smallest permutation that forms a divisible concatenation is [3,12,45].
 *
 * Example 2:
 *
 * Input: nums = [10,5], k = 10
 *
 * Output: [5,10]
 *
 * Explanation:
 *
 * Permutation |
 * Concatenated Value |
 * Divisible by 10 |
 *
 * [5, 10] |
 * 510 |
 * Yes |
 *
 * [10, 5] |
 * 105 |
 * No |
 *
 * The lexicographically smallest permutation that forms a divisible concatenation is [5,10].
 *
 * Example 3:
 *
 * Input: nums = [1,2,3], k = 5
 *
 * Output: []
 *
 * Explanation:
 *
 * Since no permutation of nums forms a valid divisible concatenation, return an empty list.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 13
 *
 * - 1 <= nums[i] <= 10^5
 *
 * - 1 <= k <= 100
 */
public class Solution3533_ConcatenatedDivisibility_Approach1 {
   public static int[] concatenatedDivisibility(int[] nums, int k) {
        int n = nums.length;
        int total = (1 << n) - 1;

        int[] multiplicationWithLen = new int[n];
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            int digits = (x == 0 ? 1 : (int) Math.log10(x) + 1);
            long m = 1;
            for (int d = 0; d < digits; d++) m = (m * 10) % k;
            multiplicationWithLen[i] = (int) m;
        }

        Map<Long, List<Integer>> dp = new HashMap<>();
        List<Integer> list = solve(0, 0, n, k, total, nums, multiplicationWithLen, dp);
        if (list == null) return new int[0];

        int[] ans = new int[n];
        for (int i = 0; i < n; i++) ans[i] = list.get(i);
        return ans;
    }

    private static List<Integer> solve(int mask, int rem, int n, int k, int total, int[] nums, int[] multiplicationWithLen,
            Map<Long, List<Integer>> dp) {
        if (mask == total) return rem == 0 ? new ArrayList<>() : null;
        long key = mask * 100L + rem;
        if (dp.containsKey(key)) return dp.get(key);

        List<Integer> best = null;
        for (int i = 0; i < n; i++) {
            int bit = 1 << i;
            if ((mask & bit) != 0) continue;

            int newRem;
            if (mask == 0) newRem = nums[i] % k;
            else newRem = (int) ((rem * multiplicationWithLen[i] + nums[i]) % k);
    
            List<Integer> tail = solve(mask | bit, newRem, n, k, total, nums, multiplicationWithLen, dp);
            if (tail != null) {
                List<Integer> cand = new ArrayList<>();
                cand.add(nums[i]);
                cand.addAll(tail);
                if (best == null || compare(cand, best)) best = cand;
            }
        }

        dp.put(key, best);
        return best;
    }

    private static boolean compare(List<Integer> a, List<Integer> b) {
       int n = a.size();
      for (int i = 0; i < n; i++) {
            if(a.get(i) < b.get(i)) return true;
            else if(a.get(i) > b.get(i)) return false;
       }
       return true;
    }
}
