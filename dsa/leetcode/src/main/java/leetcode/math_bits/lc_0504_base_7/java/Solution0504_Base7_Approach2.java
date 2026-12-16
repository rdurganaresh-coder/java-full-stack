package leetcode.math_bits.lc_0504_base_7.java;

// Problem: Base 7
// Approach 2/2: Beats 16%  JAVA Code || Basic Understanding of NumberSystem|| Solution for Beginners😎😎🔥
// Source: https://leetcode.com/problems/base-7/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #504 - Base 7 (Easy)
 *
 * Given an integer num, return a string of its base 7 representation.
 *
 * Example 1:
 *
 * Input: num = 100
 * Output: "202"
 *
 * Example 2:
 *
 * Input: num = -7
 * Output: "-10"
 *
 * Constraints:
 *
 * - -10^7 <= num <= 10^7
 */
public class Solution0504_Base7_Approach2 {
    public String convertToBase7(int num) {
        String s = "";
        String revs = "";
        int original = num;
        num = Math.abs(num);
        if(num == 0){
            return "0";
        }
        while(num > 0){
            s += num%7;
            num /= 7;
        }
        if(original < num){
            s += "-";
        }
        
        for(int i = s.length()-1; i>=0; i--){
            revs += s.charAt(i);
        }


        return revs;
    }
}
