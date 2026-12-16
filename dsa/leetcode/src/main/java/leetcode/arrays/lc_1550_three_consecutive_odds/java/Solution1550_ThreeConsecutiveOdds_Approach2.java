package leetcode.arrays.lc_1550_three_consecutive_odds.java;

// Problem: Three Consecutive Odds
// Approach 2/3: Official Editorial #2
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
public class Solution1550_ThreeConsecutiveOdds_Approach2 {

    public boolean threeConsecutiveOdds(int[] arr) {
        int consecutiveOdds = 0;

        // Loop through each element in the array
        for (int i = 0; i < arr.length; i++) {
            // Increment the counter if the number is odd,
            // else reset the counter
            if (arr[i] % 2 == 1) {
                consecutiveOdds++;
            } else {
                consecutiveOdds = 0;
            }

            // Check if there are three consecutive odd numbers
            if (consecutiveOdds == 3) {
                return true;
            }
        }

        return false;
    }
}
