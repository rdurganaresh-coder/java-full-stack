package leetcode.dp.lc_1326_minimum_number_of_taps_to_open_to_water_a_garden.java;

// Problem: Minimum Number of Taps to Open to Water a Garden
// Approach 1/1: 【Video】Beat 95% solution with Python, JavaScript, Java and C++
// Source: https://leetcode.com/problems/minimum-number-of-taps-to-open-to-water-a-garden/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1326 - Minimum Number of Taps to Open to Water a Garden (Hard)
 *
 * There is a one-dimensional garden on the x-axis. The garden starts at the point 0 and ends at the point
 * n. (i.e., the length of the garden is n).
 *
 * There are n + 1 taps located at points [0, 1, ..., n] in the garden.
 *
 * Given an integer n and an integer array ranges of length n + 1 where ranges[i] (0-indexed) means the i-th
 * tap can water the area [i - ranges[i], i + ranges[i]] if it was open.
 *
 * Return the minimum number of taps that should be open to water the whole garden, If the garden cannot be
 * watered return -1.
 *
 * Example 1:
 *
 * Input: n = 5, ranges = [3,4,1,1,0,0]
 * Output: 1
 * Explanation: The tap at point 0 can cover the interval [-3,3]
 * The tap at point 1 can cover the interval [-3,5]
 * The tap at point 2 can cover the interval [1,3]
 * The tap at point 3 can cover the interval [2,4]
 * The tap at point 4 can cover the interval [4,4]
 * The tap at point 5 can cover the interval [5,5]
 * Opening Only the second tap will water the whole garden [0,5]
 *
 * Example 2:
 *
 * Input: n = 3, ranges = [0,0,0,0]
 * Output: -1
 * Explanation: Even if you activate all the four taps you cannot water the whole garden.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^4
 *
 * - ranges.length == n + 1
 *
 * - 0 <= ranges[i] <= 100
 */
public class Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden {
    public int minTaps(int n, int[] ranges) {
        int[] maxRange = new int[n + 1];
        
        for (int i = 0; i < ranges.length; i++) {
            int left = Math.max(0, i - ranges[i]);
            int right = Math.min(n, i + ranges[i]);
            maxRange[left] = Math.max(maxRange[left], right);
        }
        
        int end = 0;
        int farthest = 0;
        int taps = 0;
        int i = 0;
        
        while (end < n) {
            while (i <= end) {
                farthest = Math.max(farthest, maxRange[i]);
                i++;
            }
            
            if (farthest <= end) {
                return -1;  // Unable to cover the entire garden
            }
            
            end = farthest;
            taps++;
        }
        
        return taps;        
    }
}
