package leetcode.two_pointers.lc_0541_reverse_string_ii.java;

// Problem: Reverse String II
// Approach 3/3: Reverse String Ⅱ | O(n) Time(💯%) | O(1) Space | Most Efficient C++/Java Solution
// Source: https://leetcode.com/problems/reverse-string-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #541 - Reverse String II (Easy)
 *
 * Given a string s and an integer k, reverse the first k characters for every 2k characters counting from
 * the start of the string.
 *
 * If there are fewer than k characters left, reverse all of them. If there are less than 2k but greater
 * than or equal to k characters, then reverse the first k characters and leave the other as original.
 *
 * Example 1:
 *
 * Input: s = "abcdefg", k = 2
 * Output: "bacdfeg"
 *
 * Example 2:
 *
 * Input: s = "abcd", k = 2
 * Output: "bacd"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^4
 *
 * - s consists of only lowercase English letters.
 *
 * - 1 <= k <= 10^4
 */
public class Solution0541_ReverseStringIi_Approach3 {
    public void reverse(char[] arr , int i , int j) {
        while(i <= j) {
            char t = arr[i];
            arr[i] = arr[j];
            arr[j] = t;

            i++;
            j--;
        }
    }

    public String reverseStr(String s, int k) {
        char[] arr = s.toCharArray();
        int n = s.length();

        int i = 0;
        while(i < n) {
            int j = Math.min(i + k - 1 , n - 1);
            reverse(arr , i , j);

            i += 2 * k;
        }
        
        return new String(arr);
    }
}
