package leetcode.math_bits.lc_3443_maximum_manhattan_distance_after_k_changes.java;

// Problem: Maximum Manhattan Distance After K Changes
// Approach 3/3: Interview Approaches O(4*n) to (not like editorial) O(n) || Easy Explained with illustration/dry run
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
public class Solution3443_MaximumManhattanDistanceAfterKChanges_Approach3 {
    // a, b are main direction else direction enemy
    private int solve(char a, char b, String s, int k) {
        int dist = 0, mx = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == a || ch == b) {
                dist++;
            } else {
                if (k > 0) {
                    k--;
                    dist++;
                } else {
                    mx = Math.max(mx, dist);
                    dist--;
                }
            }
        }

        mx = Math.max(mx, dist);
        return mx;
    }

    public int maxDistance(String s, int k) {
        if (k == s.length()) return k;

        // good direction
        int nw = solve('N', 'W', s, k);
        int ne = solve('N', 'E', s, k);
        int sw = solve('S', 'W', s, k);
        int se = solve('S', 'E', s, k);

        return Math.max(Math.max(nw, ne), Math.max(sw, se));
    }
}
