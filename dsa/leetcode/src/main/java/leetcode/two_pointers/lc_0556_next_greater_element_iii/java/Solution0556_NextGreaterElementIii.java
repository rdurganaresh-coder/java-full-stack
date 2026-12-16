package leetcode.two_pointers.lc_0556_next_greater_element_iii.java;

// Problem: Next Greater Element III
// Approach 1/1: ⚡ Beat 100%: The Next Greater Element | This Solution Left 100% Behind!
// Source: https://leetcode.com/problems/next-greater-element-iii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #556 - Next Greater Element III (Medium)
 *
 * Given a positive integer n, find the smallest integer which has exactly the same digits existing in the
 * integer n and is greater in value than n. If no such positive integer exists, return -1.
 *
 * Note that the returned integer should fit in 32-bit integer, if there is a valid answer but it does not
 * fit in 32-bit integer, return -1.
 *
 * Example 1:
 *
 * Input: n = 12
 * Output: 21
 *
 * Example 2:
 *
 * Input: n = 21
 * Output: -1
 *
 * Constraints:
 *
 * - 1 <= n <= 2^31 - 1
 */
public class Solution0556_NextGreaterElementIii {
    public int nextGreaterElement(int n) {
        String numStr = String.valueOf(n);
        int[] digits = new int[numStr.length()];

        int len = numStr.length();
        for (int i = 0; i < len; i++) {
            digits[i] = numStr.charAt(i) - '0';
        }
        int found = -1;
        for (int i = len - 2; i >= 0; i--) {
            if (digits[i] < digits[i + 1]) {
                found = i;
                break;
            }
        }
        if (found == -1) {
            return -1;
        } else {
            for (int i = len - 1; i >= 0; i--) {
                if (digits[i] > digits[found]) {
                    int temp = digits[i];
                    digits[i] = digits[found];
                    digits[found] = temp;
                    break;
                }
            }
            int start = found + 1;
            int end = len - 1;
            while (start < end) {
                int temp = digits[start];
                digits[start] = digits[end];
                digits[end] = temp;
                start++;
                end--;
            }
            int newNum = 0;
            for (int digit : digits) {
                if (newNum > (Integer.MAX_VALUE - digit) / 10) {
                    return -1; // overflow will occur
                }
                newNum = newNum * 10 + digit;
            }

            return newNum;
        }
    }
}
