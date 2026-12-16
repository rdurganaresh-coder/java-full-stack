package leetcode.math_bits.lc_1323_maximum_69_number.java;

// Problem: Maximum 69 Number
// Approach 3/3: Beats 100%, Very Noob code
// Source: https://leetcode.com/problems/maximum-69-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1323 - Maximum 69 Number (Easy)
 *
 * You are given a positive integer num consisting only of digits 6 and 9.
 *
 * Return the maximum number you can get by changing at most one digit (6 becomes 9, and 9 becomes 6).
 *
 * Example 1:
 *
 * Input: num = 9669
 * Output: 9969
 * Explanation:
 * Changing the first digit results in 6669.
 * Changing the second digit results in 9969.
 * Changing the third digit results in 9699.
 * Changing the fourth digit results in 9666.
 * The maximum number is 9969.
 *
 * Example 2:
 *
 * Input: num = 9996
 * Output: 9999
 * Explanation: Changing the last digit 6 to 9 results in the maximum number.
 *
 * Example 3:
 *
 * Input: num = 9999
 * Output: 9999
 * Explanation: It is better not to apply any change.
 *
 * Constraints:
 *
 * - 1 <= num <= 10^4
 *
 * - num consists of only 6 and 9 digits.
 */
public class Solution1323_Maximum69Number_Approach3 {
    public int maximum69Number (int num) {
        if(num == 9999 || num == 9996 || num == 9969 || num == 9699 || num == 6999)return 9999;
        if(num == 999 || num == 996 || num == 969 || num == 699)return 999;
        if(num == 99 || num == 96 || num == 69)return 99;   
        if(num == 9966 || num == 9696 || num == 6996)return 9996;
        if(num == 9669 || num == 6969)return 9969;
        if(num == 6699)return 9699;
        if(num == 966 || num == 696)return 996;
        if(num == 669)return 969;
        if(num == 66)return 96;

        if(num == 9666 || num == 6966)return 9966;
        if(num == 6696)return 9696;
        if(num == 6669)return 9669;
        if(num == 666)return 966;
        if(num == 6666)return 9666;

        return 9;
    }
}
