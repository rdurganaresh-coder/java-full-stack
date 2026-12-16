package leetcode.math_bits.lc_1542_find_longest_awesome_substring.java;

// Problem: Find Longest Awesome Substring
// Approach 1/3: Easy Java Solution || Beats 100% of Java Users . 
// Source: https://leetcode.com/problems/find-longest-awesome-substring/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1542 - Find Longest Awesome Substring (Hard)
 *
 * You are given a string s. An awesome substring is a non-empty substring of s such that we can make any
 * number of swaps in order to make it a palindrome.
 *
 * Return the length of the maximum length awesome substring of s.
 *
 * Example 1:
 *
 * Input: s = "3242415"
 * Output: 5
 * Explanation: "24241" is the longest awesome substring, we can form the palindrome "24142" with some swaps.
 *
 * Example 2:
 *
 * Input: s = "12345678"
 * Output: 1
 *
 * Example 3:
 *
 * Input: s = "213123"
 * Output: 6
 * Explanation: "213123" is the longest awesome substring, we can form the palindrome "231132" with some swaps.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists only of digits.
 */
public class Solution1542_FindLongestAwesomeSubstring_Approach1 {
    public int longestAwesome(String s) {
        int n = s.length() ; 
        int rs = 0 ; 
        int len = (1<<10) ; 
        char[] chars = s.toCharArray() ; 
        int[] mask = new int[len] ;
        for( int i=0 ; i<len ; ++i ){
            mask[i] = n ; 
        }
        int curr = 0 ; 
        for( int i=0 ; i<n ; ++i ){
            int num = chars[i] - '0' ; 
            curr ^= ( 1 << num ) ; 
            if( curr == 0 || (curr&(curr-1)) == 0 ){
                rs = i+1 ; 
            }else {
                if( mask[curr] != -1 ){
                    rs = Math.max( rs , i - mask[curr] ) ; 
                }
                for( int j=0 ; j<=9 ; ++j ){
                    rs = Math.max( rs , i - mask[curr^(1<<j)] ) ; 
                }
            }
            if( mask[curr] == n ){
                mask[curr] = i ; 
            }
        }
        return rs ; 
    }
}
