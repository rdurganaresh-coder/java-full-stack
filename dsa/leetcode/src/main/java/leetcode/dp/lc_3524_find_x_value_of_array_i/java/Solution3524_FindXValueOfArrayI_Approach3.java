package leetcode.dp.lc_3524_find_x_value_of_array_i.java;

// Problem: Find X Value of Array I
// Approach 3/3: ᯓ★ Trust me it's not Hard! • (Take/Skip) DP Rec+Memo | FlowChart ⚡︎ • Easy Explanation!✈︎
// Source: https://leetcode.com/problems/find-x-value-of-array-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3524 - Find X Value of Array I (Medium)
 *
 * You are given an array of positive integers nums, and a positive integer k.
 *
 * You are allowed to perform an operation once on nums, where in each operation you can remove any non-
 * overlapping prefix and suffix from nums such that nums remains non-empty.
 *
 * You need to find the x-value of nums, which is the number of ways to perform this operation so that the
 * product of the remaining elements leaves a remainder of x when divided by k.
 *
 * Return an array result of size k where result[x] is the x-value of nums for 0 <= x <= k - 1.
 *
 * A prefix of an array is a subarray that starts from the beginning of the array and extends to any point
 * within it.
 *
 * A suffix of an array is a subarray that starts at any point within the array and extends to the end of
 * the array.
 *
 * Note that the prefix and suffix to be chosen for the operation can be empty.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,5], k = 3
 *
 * Output: [9,2,4]
 *
 * Explanation:
 *
 * - For x = 0, the possible operations include all possible ways to remove non-overlapping prefix/suffix
 * that do not remove nums[2] == 3.
 *
 * - For x = 1, the possible operations are:
 *
 * - Remove the empty prefix and the suffix [2, 3, 4, 5]. nums becomes [1].
 *
 * - Remove the prefix [1, 2, 3] and the suffix [5]. nums becomes [4].
 *
 * - For x = 2, the possible operations are:
 *
 * - Remove the empty prefix and the suffix [3, 4, 5]. nums becomes [1, 2].
 *
 * - Remove the prefix [1] and the suffix [3, 4, 5]. nums becomes [2].
 *
 * - Remove the prefix [1, 2, 3] and the empty suffix. nums becomes [4, 5].
 *
 * - Remove the prefix [1, 2, 3, 4] and the empty suffix. nums becomes [5].
 *
 * Example 2:
 *
 * Input: nums = [1,2,4,8,16,32], k = 4
 *
 * Output: [18,1,2,0]
 *
 * Explanation:
 *
 * - For x = 0, the only operations that do not result in x = 0 are:
 *
 * - Remove the empty prefix and the suffix [4, 8, 16, 32]. nums becomes [1, 2].
 *
 * - Remove the empty prefix and the suffix [2, 4, 8, 16, 32]. nums becomes [1].
 *
 * - Remove the prefix [1] and the suffix [4, 8, 16, 32]. nums becomes [2].
 *
 * - For x = 1, the only possible operation is:
 *
 * - Remove the empty prefix and the suffix [2, 4, 8, 16, 32]. nums becomes [1].
 *
 * - For x = 2, the possible operations are:
 *
 * - Remove the empty prefix and the suffix [4, 8, 16, 32]. nums becomes [1, 2].
 *
 * - Remove the prefix [1] and the suffix [4, 8, 16, 32]. nums becomes [2].
 *
 * - For x = 3, there is no possible way to perform the operation.
 *
 * Example 3:
 *
 * Input: nums = [1,1,2,1,1], k = 2
 *
 * Output: [9,6]
 *
 * Constraints:
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= k <= 5
 */
public class Solution3524_FindXValueOfArrayI_Approach3 {
    int n;

    public long[] resultArray(int[] nums, int k) {
        n = nums.length;
        long[] res = new long[k];

        for (int i = 0; i < n; i++)
            nums[i] %= k;

        for (int r = 0; r < k; r++) {
            long[][] dp = new long[n][k + 1];
            for (long[] row : dp) Arrays.fill(row, -1);
            res[r] = solve(0, k, r, k, nums, dp);
        }

        return res;
    }

    long solve(int i, int prevProd, int req, int k,
               int[] nums, long[][] dp) {

        if (i >= nums.length)
            return 0;

        if (dp[i][prevProd] != -1)
            return dp[i][prevProd];

        long skip = 0, take = 0;

        // Skip current element (only if no subarray started yet)
        if (prevProd == k) {
            skip = solve(i + 1, k, req, k, nums, dp);
        }

        // Take current element
        long curProd;
        if (prevProd == k)
            curProd = nums[i];
        else
            curProd = ((long) prevProd * nums[i]) % k;

        take += (curProd == req) ? 1 : 0;
        take += solve(i + 1, (int) curProd, req, k, nums, dp);

        return dp[i][prevProd] = take + skip;
    }
}
