package leetcode.math_bits.lc_0067_add_binary.java;

// Problem: Add Binary
// Approach 1/2: 【Video】Iterate from the end
// Source: https://leetcode.com/problems/add-binary/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #67 - Add Binary (Easy)
 *
 * Given two binary strings a and b, return their sum as a binary string.
 *
 * Example 1:
 *
 * Input: a = "11", b = "1"
 * Output: "100"
 *
 * Example 2:
 *
 * Input: a = "1010", b = "1011"
 * Output: "10101"
 *
 * Constraints:
 *
 * - 1 <= a.length, b.length <= 10^4
 *
 * - a and b consist only of '0' or '1' characters.
 *
 * - Each string does not contain leading zeros except for the zero itself.
 */
public class Solution0067_AddBinary_Approach1 {
    public String addBinary(String a, String b) {
        char[] charArrA = a.toCharArray();
        char[] charArrB = b.toCharArray();
        StringBuilder sb = new StringBuilder();

        int i = charArrA.length - 1, j = charArrB.length - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int aNum = i >= 0 ? charArrA[i] - '0' : 0;
            int bNum = j >= 0 ? charArrB[j] - '0' : 0;

            int sum = aNum + bNum + carry;
            int digit = sum % 2;
            carry = sum / 2;
            i--;
            j--;

            sb.append((char)(digit + '0'));
        }

        return sb.reverse().toString();
    }
}
