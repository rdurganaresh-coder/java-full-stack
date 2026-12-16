package leetcode.math_bits.lc_1073_adding_two_negabinary_numbers.java;

// Problem: Adding Two Negabinary Numbers
// Approach 1/1: easy code
// Source: https://leetcode.com/problems/adding-two-negabinary-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1073 - Adding Two Negabinary Numbers (Medium)
 *
 * Given two numbers arr1 and arr2 in base -2, return the result of adding them together.
 *
 * Each number is given in array format:  as an array of 0s and 1s, from most significant bit to least
 * significant bit.  For example, arr = [1,1,0,1] represents the number (-2)^3 + (-2)^2 + (-2)^0 = -3.  A
 * number arr in array, format is also guaranteed to have no leading zeros: either arr == [0] or arr[0] ==
 * 1.
 *
 * Return the result of adding arr1 and arr2 in the same format: as an array of 0s and 1s with no leading zeros.
 *
 * Example 1:
 *
 * Input: arr1 = [1,1,1,1,1], arr2 = [1,0,1]
 * Output: [1,0,0,0,0]
 * Explanation: arr1 represents 11, arr2 represents 5, the output represents 16.
 *
 * Example 2:
 *
 * Input: arr1 = [0], arr2 = [0]
 * Output: [0]
 *
 * Example 3:
 *
 * Input: arr1 = [0], arr2 = [1]
 * Output: [1]
 *
 * Constraints:
 *
 * - 1 <= arr1.length, arr2.length <= 1000
 *
 * - arr1[i] and arr2[i] are 0 or 1
 *
 * - arr1 and arr2 have no leading zeros
 */
public class Solution1073_AddingTwoNegabinaryNumbers {
    public int[] addNegabinary(int[] arr1, int[] arr2) {
        LinkedList<Integer> res = new LinkedList<>();
        int i = 1, carry = 0;
        while( i <= arr1.length || i <= arr2.length || carry != 0){
            int a = arr1.length - i > -1 ? arr1[arr1.length - i] : 0;
            int b = arr2.length - i > -1 ? arr2[arr2.length - i] : 0;
            if( a + b - carry >= 0){
                res.addFirst((a  + b - carry) % 2);
                carry = ( a  + b - carry)  / 2;
            }else{
                res.addFirst(1);
                carry = -1;
            }
            i++;
        }
        int[] arr =  res.stream().dropWhile(x->x == 0).mapToInt(x->x).toArray();
        return arr.length > 0 ? arr : new int[]{0};
    }
}
