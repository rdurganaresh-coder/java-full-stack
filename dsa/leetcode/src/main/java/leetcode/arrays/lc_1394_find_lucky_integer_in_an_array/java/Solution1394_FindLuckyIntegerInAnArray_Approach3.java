package leetcode.arrays.lc_1394_find_lucky_integer_in_an_array.java;

// Problem: Find Lucky Integer in an Array
// Approach 3/3: Optimal Using Only Arrays || Begineer Friendly || JAVA by Mkarthick
// Source: https://leetcode.com/problems/find-lucky-integer-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1394 - Find Lucky Integer in an Array (Easy)
 *
 * Given an array of integers arr, a lucky integer is an integer that has a frequency in the array equal to
 * its value.
 *
 * Return the largest lucky integer in the array. If there is no lucky integer return -1.
 *
 * Example 1:
 *
 * Input: arr = [2,2,3,4]
 * Output: 2
 * Explanation: The only lucky number in the array is 2 because frequency[2] == 2.
 *
 * Example 2:
 *
 * Input: arr = [1,2,2,3,3,3]
 * Output: 3
 * Explanation: 1, 2 and 3 are all lucky numbers, return the largest of them.
 *
 * Example 3:
 *
 * Input: arr = [2,2,2,3,3]
 * Output: -1
 * Explanation: There are no lucky numbers in the array.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 500
 *
 * - 1 <= arr[i] <= 500
 */
public class Solution1394_FindLuckyIntegerInAnArray_Approach3 {
    public int findLucky(int[] arr) {
        int[] output = new int[501];
        for( int value : arr ){
            output[value] += 1;
        }
        for( int i = 500; i > 0; i-- ){
            if( output[i] == i ){
                return i;
            }
        }
        return -1;
    }
}
