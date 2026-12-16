package leetcode.math_bits.lc_2160_minimum_sum_of_four_digit_number_after_splitting_digits.java;

// Problem: Minimum Sum of Four Digit Number After Splitting Digits
// Approach 2/2: 🚀 0ms | Beats 100% | Super Simple O(1) Math Trick
// Source: https://leetcode.com/problems/minimum-sum-of-four-digit-number-after-splitting-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2160 - Minimum Sum of Four Digit Number After Splitting Digits (Easy)
 *
 * You are given a positive integer num consisting of exactly four digits. Split num into two new integers
 * new1 and new2 by using the digits found in num. Leading zeros are allowed in new1 and new2, and all the
 * digits found in num must be used.
 *
 * - For example, given num = 2932, you have the following digits: two 2's, one 9 and one 3. Some of the
 * possible pairs [new1, new2] are [22, 93], [23, 92], [223, 9] and [2, 329].
 *
 * Return the minimum possible sum of new1 and new2.
 *
 * Example 1:
 *
 * Input: num = 2932
 * Output: 52
 * Explanation: Some possible pairs [new1, new2] are [29, 23], [223, 9], etc.
 * The minimum sum can be obtained by the pair [29, 23]: 29 + 23 = 52.
 *
 * Example 2:
 *
 * Input: num = 4009
 * Output: 13
 * Explanation: Some possible pairs [new1, new2] are [0, 49], [490, 0], etc.
 * The minimum sum can be obtained by the pair [4, 9]: 4 + 9 = 13.
 *
 * Constraints:
 *
 * - 1000 <= num <= 9999
 */
public class Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach2 {
    public int minimumSum(int num) {
      int min1 =10;
      int min2=10;
      int sum=0;
      while(num!=0){
        int x =num%10;
        sum+=x;
        if(x<min1){
            min2=min1;
            min1=x;
        }
        else if(x<min2){
            min2=x;
        }
        num/=10;
      }
      int y=min1+min2;
      int z=sum-y;
      return 10*y+z; 
    }
}
