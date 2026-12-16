package leetcode.dp.lc_3533_concatenated_divisibility.java;

// Problem: Concatenated Divisibility
// Approach 2/3: [Explained] Easy & Concise (28ms without reconstruction)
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
public class Solution3533_ConcatenatedDivisibility_Approach2 {
    int n, k;
    int[] nums;
    int[] digitCounts;
    List<Integer>[][] dp;
    private static final List<Integer> NOT_FOUND = new ArrayList<>();

    public int[] concatenatedDivisibility(int[] nums, int k) {
        this.k = k;
        this.n = nums.length;
        this.nums = nums;
        Arrays.sort(nums);
        digitCounts = new int[n];
        for (int i = 0; i <  nums.length; i++) {
            int num = nums[i];
            int digitCount = 0;
            while (num > 0) {
                digitCount++;
                num /= 10;
            }
            digitCounts[i] = digitCount;
        }
        this.dp = new List[1 << n][k];
        List<Integer> result = solve(0, 0);
        int[] ans = new int[result.size()];
        for (int i = 0; i < result.size(); i++) ans[i] = result.get(i);
        return ans;
    }

    // returns the smallest permutation of the remaining elements
    // when the current remainder for the already processed items is curRem
    // processed items are represented by 1s in mask as bits.
    List<Integer> solve(int mask, int curRem) {
        if (mask == (1 << n) - 1) {
            if (curRem == 0) {
                dp[mask][curRem] = new ArrayList<>();
                return dp[mask][curRem];
            }
            else {
                dp[mask][curRem] = NOT_FOUND;
                return NOT_FOUND;
            }
        }

        if (dp[mask][curRem] != null) return dp[mask][curRem];

        List<Integer> ans = NOT_FOUND;

        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) == 0) {
                // visit i
                int newCurRem = ((int)(curRem * Math.pow(10, digitCounts[i])) + nums[i]) % k;
                if (newCurRem < 0) newCurRem += k;

                List<Integer> solution = solve(mask | (1 << i), newCurRem);
                if (solution != NOT_FOUND) {
                    List<Integer> copy = new ArrayList<>(solution);
                    copy.addFirst(nums[i]);
                    ans = copy;
                    break;
                }
            }
        }

        dp[mask][curRem] = ans;
        return dp[mask][curRem];
    }
}
