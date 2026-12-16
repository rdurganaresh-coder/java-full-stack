package leetcode.two_pointers.lc_1016_binary_string_with_substrings_representing_1_to_n.java;

// Problem: Binary String With Substrings Representing 1 To N
// Approach 2/2: Simple JAVA Solution Beats 100%
// Source: https://leetcode.com/problems/binary-string-with-substrings-representing-1-to-n/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1016 - Binary String With Substrings Representing 1 To N (Medium)
 *
 * Given a binary string s and a positive integer n, return true if the binary representation of all the
 * integers in the range [1, n] are substrings of s, or false otherwise.
 *
 * A substring is a contiguous sequence of characters within a string.
 *
 * Example 1:
 *
 * Input: s = "0110", n = 3
 * Output: true
 *
 * Example 2:
 *
 * Input: s = "0110", n = 4
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - s[i] is either '0' or '1'.
 *
 * - 1 <= n <= 10^9
 */
public class Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach2 {
    public boolean queryString(String s, int n) {
        for(int i=1;i<=n;i++){
            String bin = Integer.toBinaryString(i);
            if(!s.contains(bin)){
                return false;
            }
        }
        return true;
    }
    // public boolean isSubs(String temp,String s){
    //     //boolean res = true;
    //     if(temp.length()>s.length()) return false;
    //     int i = 0;
    //     int j = temp.length();
    //     while(j<s.length()){
    //         if(!temp.equals(s.substring(i,j))){
    //             return false;
    //         }
    //         i++;
    //         j++;
    //     }
    //     return true;


    // }
}
