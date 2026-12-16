package leetcode.math_bits.lc_2864_maximum_odd_binary_number.java;

// Problem: Maximum Odd Binary Number
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/maximum-odd-binary-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2864 - Maximum Odd Binary Number (Easy)
 *
 * You are given a binary string s that contains at least one '1'.
 *
 * You have to rearrange the bits in such a way that the resulting binary number is the maximum odd binary
 * number that can be created from this combination.
 *
 * Return a string representing the maximum odd binary number that can be created from the given combination.
 *
 * Note that the resulting string can have leading zeros.
 *
 * Example 1:
 *
 * Input: s = "010"
 * Output: "001"
 * Explanation: Because there is just one '1', it must be in the last position. So the answer is "001".
 *
 * Example 2:
 *
 * Input: s = "0101"
 * Output: "1001"
 * Explanation: One of the '1's must be in the last position. The maximum number that can be made with the
 * remaining digits is "100". So the answer is "1001".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 100
 *
 * - s consists only of '0' and '1'.
 *
 * - s contains at least one '1'.
 */
public class Solution2864_MaximumOddBinaryNumber_Approach1 {
    public String maximumOddBinaryNumber(String s) {
        char[] arr = s.toCharArray();
        int N = arr.length;
        
        Arrays.sort(arr);

        // Reverse order for the first N - 1 elements of the array
        // Because we want to keep a 1 at the last index
        // The last element of the array is index N - 1, and the second to last element is at N - 2
        int secondLast = N - 2;
        for (int i = 0; i < N / 2; i++) {
            char temp = arr[i];
            arr[i] = arr[secondLast - i];
            arr[secondLast - i] = temp;
        }

        // Return result
        return new String(arr);
    }
}
