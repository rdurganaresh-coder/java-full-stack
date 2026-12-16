package leetcode.arrays.lc_1550_three_consecutive_odds.java;

// Problem: Three Consecutive Odds
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/three-consecutive-odds/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1550 - Three Consecutive Odds (Easy)
 *
 * Given an integer array arr, return true if there are three consecutive odd numbers in the array.
 * Otherwise, return false.
 *
 * Example 1:
 *
 * Input: arr = [2,6,4,1]
 * Output: false
 * Explanation: There are no three consecutive odds.
 *
 * Example 2:
 *
 * Input: arr = [1,2,34,3,4,5,7,23,12]
 * Output: true
 * Explanation: [5,7,23] are three consecutive odds.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 1000
 *
 * - 1 <= arr[i] <= 1000
 */
public class Solution1550_ThreeConsecutiveOdds_Approach1 {

    public boolean threeConsecutiveOdds(int[] arr) {
        // Loop through the array up to the third-to-last element
        for (int i = 0; i < arr.length - 2; i++) {
            // Check if the current element and the next two elements are all odd
            if (arr[i] % 2 == 1 && arr[i + 1] % 2 == 1 && arr[i + 2] % 2 == 1) {
                return true;
            }
        }

        return false;
    }
}
