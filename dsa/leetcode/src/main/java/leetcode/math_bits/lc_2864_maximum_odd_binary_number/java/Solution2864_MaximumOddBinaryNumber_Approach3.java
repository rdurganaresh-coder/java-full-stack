package leetcode.math_bits.lc_2864_maximum_odd_binary_number.java;

// Problem: Maximum Odd Binary Number
// Approach 3/3: Official Editorial #3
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
public class Solution2864_MaximumOddBinaryNumber_Approach3 {
    public String maximumOddBinaryNumber(String s) {
        // Create char array
        char[] arr = s.toCharArray();
        int N = arr.length;
        
        // Initialize two pointers
        int left = 0;
        int right = N - 1;

        while (left <= right) {
            
            // Increment left if equals 1
            if (arr[left] == '1') {
                left++;
            }
            // Decrement right if equals 0
            if (arr[right] == '0') {
                right--;
            }
            // Swap if neither pointer can be iterated
            if (left <= right && arr[left] == '0' && arr[right] == '1') {
                arr[left] = '1';
                arr[right] = '0';
            }
        }

        // Swap rightmost 1 bit to the end
        arr[left - 1] = '0';
        arr[N - 1] = '1';

        return new String(arr);
    }
}
