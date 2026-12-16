package leetcode.math_bits.lc_2165_smallest_value_of_the_rearranged_number.java;

// Problem: Smallest Value of the Rearranged Number
// Approach 1/2: Java | Sorting + Greedy | Beat 84.15%
// Source: https://leetcode.com/problems/smallest-value-of-the-rearranged-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2165 - Smallest Value of the Rearranged Number (Medium)
 *
 * You are given an integer num. Rearrange the digits of num such that its value is minimized and it does
 * not contain any leading zeros.
 *
 * Return the rearranged number with minimal value.
 *
 * Note that the sign of the number does not change after rearranging the digits.
 *
 * Example 1:
 *
 * Input: num = 310
 * Output: 103
 * Explanation: The possible arrangements for the digits of 310 are 013, 031, 103, 130, 301, 310.
 * The arrangement with the smallest value that does not contain any leading zeros is 103.
 *
 * Example 2:
 *
 * Input: num = -7605
 * Output: -7650
 * Explanation: Some possible arrangements for the digits of -7605 are -7650, -6705, -5076, -0567.
 * The arrangement with the smallest value that does not contain any leading zeros is -7650.
 *
 * Constraints:
 *
 * - -10^15 <= num <= 10^15
 */
public class Solution2165_SmallestValueOfTheRearrangedNumber_Approach1 {
    public long smallestNumber(long num) {
         if (num > 0) {
            char[] nums = String.valueOf(num).toCharArray();
            Arrays.sort(nums);
            StringBuilder sb = new StringBuilder();
            boolean leadingZero = true;
            int zeroCount = 0;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == '0' && leadingZero) {
                    zeroCount++;
                } else {
                    sb.append(nums[i]);
                    if (zeroCount > 0) {
                        for (int j = 0; j < zeroCount; j++) {
                            sb.append('0');
                        }
                        zeroCount = 0;
                        leadingZero = false;
                    }
                }
            }
            long ans = Long.parseLong(sb.toString());
            return ans;
        } else {
            num = Math.abs(num);
            char[] nums = String.valueOf(num).toCharArray();
            Arrays.sort(nums);
            int left = 0;
            int right = nums.length - 1;
            while (left < right) {
                char temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
                right--;
            }
            StringBuilder sb = new StringBuilder();
            for (char c : nums) {
                sb.append(c);
            }
            long ans = -Long.parseLong(sb.toString());
            return ans;
        }
    }
}
