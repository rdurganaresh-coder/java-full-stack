package leetcode.dp.lc_1655_distribute_repeating_integers.java;

// Problem: Distribute Repeating Integers
// Approach 3/3: Java Solution
// Source: https://leetcode.com/problems/distribute-repeating-integers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1655 - Distribute Repeating Integers (Hard)
 *
 * You are given an array of n integers, nums, where there are at most 50 unique values in the array. You
 * are also given an array of m customer order quantities, quantity, where quantity[i] is the amount of
 * integers the i^th customer ordered. Determine if it is possible to distribute nums such that:
 *
 * - The i^th customer gets exactly quantity[i] integers,
 *
 * - The integers the i^th customer gets are all equal, and
 *
 * - Every customer is satisfied.
 *
 * Return true if it is possible to distribute nums according to the above conditions.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4], quantity = [2]
 * Output: false
 * Explanation: The 0^th customer cannot be given two different integers.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,3], quantity = [2]
 * Output: true
 * Explanation: The 0^th customer is given [3,3]. The integers [1,2] are not used.
 *
 * Example 3:
 *
 * Input: nums = [1,1,2,2], quantity = [2,2]
 * Output: true
 * Explanation: The 0^th customer is given [1,1], and the 1st customer is given [2,2].
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= n <= 10^5
 *
 * - 1 <= nums[i] <= 1000
 *
 * - m == quantity.length
 *
 * - 1 <= m <= 10
 *
 * - 1 <= quantity[i] <= 10^5
 *
 * - There are at most 50 unique values in nums.
 */
public class Solution1655_DistributeRepeatingIntegers_Approach3 {
    public boolean canDistribute(int[] nums, int[] quantity) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        Integer[] keys = map.keySet().toArray(new Integer[0]);

        int[] ans = new int[keys.length];
        for (int i = 0; i < keys.length; i++) {
            ans[i] = map.get(keys[i]);
        }
        Arrays.sort(ans);
        Arrays.sort(quantity);
        reverse(quantity);
        return dfs(ans, quantity, 0);

    }

    boolean dfs(int[] nums, int[] quantity, int start) {
        if (start == quantity.length) {
            return true;
        }
        Set<Integer> set = new HashSet<>();
        int needed = quantity[start];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] >= needed && set.add(nums[i])) {
                nums[i] = nums[i] - needed;
                boolean possible = dfs(nums, quantity, start + 1);
                if (possible) {
                    return true;
                }
                nums[i] = nums[i] + needed;

            }
        }

        return false;

    }

    private void reverse(int[] a) {
        int l = 0, r = a.length - 1;
        while (l < r) {
            int t = a[l];
            a[l++] = a[r];
            a[r--] = t;
        }
    }
}
