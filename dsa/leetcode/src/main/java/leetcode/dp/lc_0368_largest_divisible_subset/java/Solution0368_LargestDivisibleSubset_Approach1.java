package leetcode.dp.lc_0368_largest_divisible_subset.java;

// Problem: Largest Divisible Subset
// Approach 1/2: DP + Sorting |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java
// Source: https://leetcode.com/problems/largest-divisible-subset/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #368 - Largest Divisible Subset (Medium)
 *
 * Given a set of distinct positive integers nums, return the largest subset answer such that every pair
 * (answer[i], answer[j]) of elements in this subset satisfies:
 *
 * - answer[i] % answer[j] == 0, or
 *
 * - answer[j] % answer[i] == 0
 *
 * If there are multiple solutions, return any of them.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3]
 * Output: [1,2]
 * Explanation: [1,3] is also accepted.
 *
 * Example 2:
 *
 * Input: nums = [1,2,4,8]
 * Output: [1,2,4,8]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 1 <= nums[i] <= 2 * 10^9
 *
 * - All the integers in nums are unique.
 */
public class Solution0368_LargestDivisibleSubset_Approach1 {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);
        int[] dp = new int[nums.length];
        int[] prev = new int[nums.length];
        Arrays.fill(dp, 1);
        Arrays.fill(prev, -1);
        int maxi = 0;
        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] % nums[j] == 0 && dp[i] < dp[j] + 1) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
            if (dp[i] > dp[maxi]) maxi = i;
        }
        List<Integer> res = new ArrayList<>();
        for (int i = maxi; i >= 0; i = prev[i]) {
            res.add(nums[i]);
        }
        return res;
    }
}
