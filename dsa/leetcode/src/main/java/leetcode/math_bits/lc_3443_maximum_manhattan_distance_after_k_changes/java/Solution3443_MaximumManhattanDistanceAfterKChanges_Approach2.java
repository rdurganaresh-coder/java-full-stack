package leetcode.math_bits.lc_3443_maximum_manhattan_distance_after_k_changes.java;

// Problem: Maximum Manhattan Distance After K Changes
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/maximum-manhattan-distance-after-k-changes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3443 - Maximum Manhattan Distance After K Changes (Medium)
 *
 * You are given a string s consisting of the characters 'N', 'S', 'E', and 'W', where s[i] indicates
 * movements in an infinite grid:
 *
 * - 'N' : Move north by 1 unit.
 *
 * - 'S' : Move south by 1 unit.
 *
 * - 'E' : Move east by 1 unit.
 *
 * - 'W' : Move west by 1 unit.
 *
 * Initially, you are at the origin (0, 0). You can change at most k characters to any of the four directions.
 *
 * Find the maximum Manhattan distance from the origin that can be achieved at any time while performing the
 * movements in order.
 *
 * The Manhattan Distance between two cells (x_i, y_i) and (x_j, y_j) is |x_i - x_j| + |y_i - y_j|.
 *
 * Example 1:
 *
 * Input: s = "NWSE", k = 1
 *
 * Output: 3
 *
 * Explanation:
 *
 * Change s[2] from 'S' to 'N'. The string s becomes "NWNE".
 *
 * Movement |
 * Position (x, y) |
 * Manhattan Distance |
 * Maximum |
 *
 * s[0] == 'N' |
 * (0, 1) |
 * 0 + 1 = 1 |
 * 1 |
 *
 * s[1] == 'W' |
 * (-1, 1) |
 * 1 + 1 = 2 |
 * 2 |
 *
 * s[2] == 'N' |
 * (-1, 2) |
 * 1 + 2 = 3 |
 * 3 |
 *
 * s[3] == 'E' |
 * (0, 2) |
 * 0 + 2 = 2 |
 * 3 |
 *
 * The maximum Manhattan distance from the origin that can be achieved is 3. Hence, 3 is the output.
 *
 * Example 2:
 *
 * Input: s = "NSWWEW", k = 3
 *
 * Output: 6
 *
 * Explanation:
 *
 * Change s[1] from 'S' to 'N', and s[4] from 'E' to 'W'. The string s becomes "NNWWWW".
 *
 * The maximum Manhattan distance from the origin that can be achieved is 6. Hence, 6 is the output.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - 0 <= k <= s.length
 *
 * - s consists of only 'N', 'S', 'E', and 'W'.
 */
public class Solution3443_MaximumManhattanDistanceAfterKChanges_Approach2 {

    public int maxDistance(String s, int k) {
        int latitude = 0, longitude = 0, ans = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            switch (c) {
                case 'N':
                    latitude++;
                    break;
                case 'S':
                    latitude--;
                    break;
                case 'E':
                    longitude++;
                    break;
                case 'W':
                    longitude--;
                    break;
            }
            ans = Math.max(
                ans,
                Math.min(
                    Math.abs(latitude) + Math.abs(longitude) + k * 2,
                    i + 1
                )
            );
        }
        return ans;
    }
}
