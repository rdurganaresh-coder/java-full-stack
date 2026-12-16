package leetcode.binary_search.lc_0483_smallest_good_base.java;

// Problem: Smallest Good Base
// Approach 1/1: Java [Searching - 7] - Interview Prep[Bootcamp] || Explained in Detail 
// Source: https://leetcode.com/problems/smallest-good-base/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #483 - Smallest Good Base (Hard)
 *
 * Given an integer n represented as a string, return the smallest good base of n.
 *
 * We call k >= 2 a good base of n, if all digits of n base k are 1's.
 *
 * Example 1:
 *
 * Input: n = "13"
 * Output: "3"
 * Explanation: 13 base 3 is 111.
 *
 * Example 2:
 *
 * Input: n = "4681"
 * Output: "8"
 * Explanation: 4681 base 8 is 11111.
 *
 * Example 3:
 *
 * Input: n = "1000000000000000000"
 * Output: "999999999999999999"
 * Explanation: 1000000000000000000 base 999999999999999999 is 11.
 *
 * Constraints:
 *
 * - n is an integer in the range [3, 10^18].
 *
 * - n does not contain any leading zeros.
 */
public class Solution0483_SmallestGoodBase {

    public String smallestGoodBase(String n) {
        long num = Long.parseLong(n);

        int maxLen = 64 - Long.numberOfLeadingZeros(num);

        for (int m = maxLen; m >= 2; m--) {

            long left = 2;
            long right = (long) Math.pow(num, 1.0 / (m - 1));

            while (left <= right) {
                long mid = left + (right - left) / 2;

                long sum = geometricSum(mid, m, num);

                if (sum == num) {
                    return String.valueOf(mid);
                } else if (sum < num) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return String.valueOf(num - 1);
    }

    private long geometricSum(long base, int len, long limit) {
        long sum = 1;
        long curr = 1;

        for (int i = 1; i < len; i++) {

            if (curr > limit / base) {
                return limit + 1;
            }

            curr *= base;

            if (sum > limit - curr) {
                return limit + 1;
            }

            sum += curr;
        }

        return sum;
    }
}
