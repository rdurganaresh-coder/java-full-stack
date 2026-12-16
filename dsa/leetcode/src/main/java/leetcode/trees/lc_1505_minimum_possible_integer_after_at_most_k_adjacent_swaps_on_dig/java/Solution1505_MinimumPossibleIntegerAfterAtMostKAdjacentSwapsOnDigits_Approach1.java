package leetcode.trees.lc_1505_minimum_possible_integer_after_at_most_k_adjacent_swaps_on_dig.java;

// Problem: Minimum Possible Integer After at Most K Adjacent Swaps On Digits
// Approach 1/2: For every position i , replace it with smallest element found within k window size. ACCEPTED!!
// Source: https://leetcode.com/problems/minimum-possible-integer-after-at-most-k-adjacent-swaps-on-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1505 - Minimum Possible Integer After at Most K Adjacent Swaps On Digits (Hard)
 *
 * You are given a string num representing the digits of a very large integer and an integer k. You are
 * allowed to swap any two adjacent digits of the integer at most k times.
 *
 * Return the minimum integer you can obtain also as a string.
 *
 * Example 1:
 *
 * Input: num = "4321", k = 4
 * Output: "1342"
 * Explanation: The steps to obtain the minimum integer from 4321 with 4 adjacent swaps are shown.
 *
 * Example 2:
 *
 * Input: num = "100", k = 1
 * Output: "010"
 * Explanation: It's ok for the output to have leading zeros, but the input is guaranteed not to have any
 * leading zeros.
 *
 * Example 3:
 *
 * Input: num = "36789", k = 1000
 * Output: "36789"
 * Explanation: We can keep the number without any swaps.
 *
 * Constraints:
 *
 * - 1 <= num.length <= 3 * 10^4
 *
 * - num consists of only digits and does not contain leading zeros.
 *
 * - 1 <= k <= 10^9
 */
public class Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1 {
    public String minInteger(String num, int k) {
        char[] array = num.toCharArray();
        return findNum(array , k);
    }

    public String findNum(char[] array , int k){

        for(int i = 0; i < array.length-1; i++){
            int minIndex = i;
            char min = array[i];
            int j = i+1;
            while(j <= i+k && j < array.length){
                if(array[j] < min){
                    min = array[j];
                    minIndex = j;
                }
                j++;
            }
            
            //bubble swap
            for(j = minIndex; j >= i+1; j--)
                    array[j] = array[j-1];
            
            array[i] = min;
            k = k- ( minIndex -i);
            if(k <= 0)  break;
            
        }

        return new String(array);

    }
}
