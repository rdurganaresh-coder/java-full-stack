package leetcode.math_bits.lc_0593_valid_square.java;

// Problem: Valid Square
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/valid-square/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #593 - Valid Square (Medium)
 *
 * Given the coordinates of four points in 2D space p1, p2, p3 and p4, return true if the four points
 * construct a square.
 *
 * The coordinate of a point p_i is represented as [x_i, y_i]. The input is not given in any order.
 *
 * A valid square has four equal sides with positive length and four equal angles (90-degree angles).
 *
 * Example 1:
 *
 * Input: p1 = [0,0], p2 = [1,1], p3 = [1,0], p4 = [0,1]
 * Output: true
 *
 * Example 2:
 *
 * Input: p1 = [0,0], p2 = [1,1], p3 = [1,0], p4 = [0,12]
 * Output: false
 *
 * Example 3:
 *
 * Input: p1 = [1,0], p2 = [-1,0], p3 = [0,1], p4 = [0,-1]
 * Output: true
 *
 * Constraints:
 *
 * - p1.length == p2.length == p3.length == p4.length == 2
 *
 * - -10^4 <= x_i, y_i <= 10^4
 */
public class Solution0593_ValidSquare_Approach1 {

    public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
        int[][] p = { p1, p2, p3, p4 };
        return checkAllPermutations(p, 0);
    }

    private double dist(int[] p1, int[] p2) {
        return (
            (p2[1] - p1[1]) * (p2[1] - p1[1]) +
            (p2[0] - p1[0]) * (p2[0] - p1[0])
        );
    }

    private boolean check(int[] p1, int[] p2, int[] p3, int[] p4) {
        double d1 = dist(p1, p2);
        double d2 = dist(p2, p3);
        double d3 = dist(p3, p4);
        double d4 = dist(p1, p4);
        double d5 = dist(p1, p3);
        double d6 = dist(p2, p4);

        return d1 > 0 && d1 == d2 && d2 == d3 && d3 == d4 && d5 == d6;
    }

    private void swap(int[][] p, int x, int y) {
        int[] temp = p[x];
        p[x] = p[y];
        p[y] = temp;
    }

    private boolean checkAllPermutations(int[][] p, int l) {
        if (l == 4) {
            if (
                Arrays.equals(p[0], p[1]) ||
                Arrays.equals(p[1], p[2]) ||
                Arrays.equals(p[2], p[3]) ||
                Arrays.equals(p[3], p[0]) ||
                Arrays.equals(p[0], p[2]) ||
                Arrays.equals(p[1], p[3])
            ) {
                return false;
            }
            return check(p[0], p[1], p[2], p[3]);
        } else {
            boolean res = false;
            for (int i = l; i < 4; i++) {
                swap(p, l, i);
                res |= checkAllPermutations(p, l + 1);
                swap(p, l, i);
                if (res) return true;
            }
            return res;
        }
    }
}
