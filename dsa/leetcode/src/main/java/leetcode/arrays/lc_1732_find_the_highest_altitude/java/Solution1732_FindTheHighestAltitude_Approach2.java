package leetcode.arrays.lc_1732_find_the_highest_altitude.java;

// Problem: Find the Highest Altitude
// Approach 2/3: 3 Approaches (Simple, Medium, Optimal) + Time & Space Optimized Solutions
// Source: https://leetcode.com/problems/find-the-highest-altitude/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1732 - Find the Highest Altitude (Easy)
 *
 * There is a biker going on a road trip. The road trip consists of n + 1 points at various altitudes. The
 * biker starts his trip on point 0 with altitude equal 0.
 *
 * You are given an integer array gain of length n where gain[i] is the net gain in altitude between points
 * i and i + 1 for all (0 <= i < n). Return the highest altitude of a point.
 *
 * Example 1:
 *
 * Input: gain = [-5,1,5,0,-7]
 * Output: 1
 * Explanation: The altitudes are [0,-5,-4,1,1,-6]. The highest is 1.
 *
 * Example 2:
 *
 * Input: gain = [-4,-3,-2,-1,4,3,2]
 * Output: 0
 * Explanation: The altitudes are [0,-4,-7,-9,-10,-6,-3,-1]. The highest is 0.
 *
 * Constraints:
 *
 * - n == gain.length
 *
 * - 1 <= n <= 100
 *
 * - -100 <= gain[i] <= 100
 */
public class Solution1732_FindTheHighestAltitude_Approach2 {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        int mx = 0;

        for (int i = 0; i <= n; i++) {
            int alt = 0;
            for (int j = 0; j < i; j++) {
                alt += gain[j];
            }
            mx = Math.max(mx, alt);
        }

        return mx;
    }
}
