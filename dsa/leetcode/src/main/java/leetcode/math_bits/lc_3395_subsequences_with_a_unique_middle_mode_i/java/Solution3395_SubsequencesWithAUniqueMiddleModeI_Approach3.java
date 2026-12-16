package leetcode.math_bits.lc_3395_subsequences_with_a_unique_middle_mode_i.java;

// Problem: Subsequences with a Unique Middle Mode I
// Approach 3/3: Great choice, just go and look into here, and you know all the tnings
// Source: https://leetcode.com/problems/subsequences-with-a-unique-middle-mode-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3395 - Subsequences with a Unique Middle Mode I (Hard)
 *
 * Given an integer array nums, find the number of subsequences of size 5 of nums with a unique middle mode.
 *
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * A mode of a sequence of numbers is defined as the element that appears the maximum number of times in the
 * sequence.
 *
 * A sequence of numbers contains a unique mode if it has only one mode.
 *
 * A sequence of numbers seq of size 5 contains a unique middle mode if the middle element (seq[2]) is a
 * unique mode.
 *
 * Example 1:
 *
 * Input: nums = [1,1,1,1,1,1]
 *
 * Output: 6
 *
 * Explanation:
 *
 * [1, 1, 1, 1, 1] is the only subsequence of size 5 that can be formed, and it has a unique middle mode of
 * 1. This subsequence can be formed in 6 different ways, so the output is 6.
 *
 * Example 2:
 *
 * Input: nums = [1,2,2,3,3,4]
 *
 * Output: 4
 *
 * Explanation:
 *
 * [1, 2, 2, 3, 4] and [1, 2, 3, 3, 4] each have a unique middle mode because the number at index 2 has the
 * greatest frequency in the subsequence. [1, 2, 2, 3, 3] does not have a unique middle mode because 2 and 3
 * appear twice.
 *
 * Example 3:
 *
 * Input: nums = [0,1,2,3,4,5,6,7,8]
 *
 * Output: 0
 *
 * Explanation:
 *
 * There is no subsequence of length 5 with a unique middle mode.
 *
 * Constraints:
 *
 * - 5 <= nums.length <= 1000
 *
 * - -10^9 <= nums[i] <= 10^9
 */
public class Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach3 {
    static final int MOD = 1000000007;
    public int subsequencesWithMiddleMode(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            final int size = map.size();
            final Integer idx = map.putIfAbsent(nums[i], size);
            nums[i] = idx == null ? size : idx;
        }
        return new Solver(nums, map.size()).solve();
    }
    static final class Solver {
        final int[] nums;
        final int[] countsRight;
        final int[] countsLeft;
        long sameRight = 0;
        long sameLeft = 0;
        long sameLR = 0;
        long sameLRR = 0;
        long sameLLR = 0;
        long left = 0;
        long right;
        Solver(int[] nums, int size) {
            this.nums = nums;
            this.countsRight = new int[size];
            this.countsLeft = new int[size];
            this.right = nums.length;
            for (int n : nums) {
                final int prev = countsRight[n]++;
                sameRight = (sameRight + prev) % MOD;
            }
        }
        int solve() {
            long result = 0;
            for (int i = 0; i < nums.length; i++) {
                int n = nums[i];
                right--;
                final long nLeft = countsLeft[n]++;
                final long nRight = --countsRight[n];
                final long doubleLeft = nLeft * (nLeft - 1) / 2;
                final long singleLeft = nLeft * (left - nLeft);
                final long doubleRight = nRight * (nRight - 1) / 2;
                final long singleRight = nRight* (right - nRight);
                final long leftOther= left - nLeft;
                final long rightOther = right - nRight;
                final long anyLeft = left * (left - 1) / 2;
                final long anyRight = right * (right - 1) / 2;
                final long sdLeft = singleLeft + doubleLeft;
                final long sdRight = singleRight + doubleRight;
                sameRight = (sameRight - nRight) % MOD;
                sameLR = (sameLR - nLeft) % MOD;
                sameLRR = (sameLRR - nLeft * nRight) % MOD;
                sameLLR = (sameLLR - doubleLeft) % MOD;
                result = result + sdLeft * anyRight;
                result = result + sdRight * anyLeft;
                result = result - sdLeft * sdRight;
                long sLR = this.sameLR - nLeft * nRight;
                final long lrr = sameLRR - nLeft * doubleRight;
                final long llr = sameLLR - doubleLeft * nRight;
                final long rr = sameRight - doubleRight; 
                final long ll = sameLeft - doubleLeft;
                result = result - (nLeft * (sLR * (rightOther - 1) - 2 * lrr));
                result = result - (nRight * (sLR * (leftOther - 1) - 2 * llr));
                result = result - singleLeft * rr;
                result = result - singleRight * ll;
                left++;
                sameLeft = (sameLeft + nLeft) % MOD;
                sameLR = (sameLR + nRight) % MOD;
                sameLRR = (sameLRR + doubleRight) % MOD;
                sameLLR = (sameLLR + nLeft * nRight) % MOD;
            }
            return (int) ((result % MOD + MOD) % MOD);
        }
    }
}
