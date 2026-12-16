package leetcode.math_bits.lc_2520_count_the_digits_that_divide_a_number.java;

// Problem: Count the Digits That Divide a Number
// Approach 2/2:  🚀 Count the Dividing Digits — 0ms and 100% beating Easy Java Solution for Beginners!🚀
// Source: https://leetcode.com/problems/count-the-digits-that-divide-a-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2520 - Count the Digits That Divide a Number (Easy)
 *
 * Given an integer num, return the number of digits in num that divide num.
 *
 * An integer val divides nums if nums % val == 0.
 *
 * Example 1:
 *
 * Input: num = 7
 * Output: 1
 * Explanation: 7 divides itself, hence the answer is 1.
 *
 * Example 2:
 *
 * Input: num = 121
 * Output: 2
 * Explanation: 121 is divisible by 1, but not 2. Since 1 occurs twice as a digit, we return 2.
 *
 * Example 3:
 *
 * Input: num = 1248
 * Output: 4
 * Explanation: 1248 is divisible by all of its digits, hence the answer is 4.
 *
 * Constraints:
 *
 * - 1 <= num <= 10^9
 *
 * - num does not contain 0 as one of its digits.
 */
public class Solution2520_CountTheDigitsThatDivideANumber_Approach2 {
    public int countDigits(int n) {
        int c=0;
        int num=n;
        while(n>0){
            int val=n%10;
            if(num%val==0){
                c++;
            }
            n/=10;
        }
        return c;
    }
}
