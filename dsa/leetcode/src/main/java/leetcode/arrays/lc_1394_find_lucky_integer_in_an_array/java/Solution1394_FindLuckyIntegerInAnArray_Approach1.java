package leetcode.arrays.lc_1394_find_lucky_integer_in_an_array.java;

// Problem: Find Lucky Integer in an Array
// Approach 1/3: 99,94% Beats | ♦️ 4 LINES ♦️ | With Iterations in Tables and Step-by-Step Explanations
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
public class Solution1394_FindLuckyIntegerInAnArray_Approach1 {
    public static int findLucky(int[] numbers) {  // 🎣 Let's start our lucky number hunt!
        int[] freq = new int[501];             // 📦 This is our frequency counter! Think of it like a shelf for each number from 0 to 500.

        for (int num : numbers) freq[num]++;   // 🚶‍♀️ We're strolling through our number line-up...
                                               //    ...and for each number, we bump up its counter on our frequency shelf.

        for (int i = 500; i > 0; i--)         // 🔎 Okay, time to check from biggest to smallest if anyone's lucky!
            if (i == freq[i]) return i;      // 🍀 Found a lucky one! This number (i) appears exactly i times!

        return -1;                              // 💔 Aww, no lucky numbers this time. Returning -1.
    }
}
