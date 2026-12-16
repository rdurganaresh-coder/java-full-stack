package leetcode.arrays.lc_1007_minimum_domino_rotations_for_equal_row.java;

// Problem: Minimum Domino Rotations For Equal Row
// Approach 1/3: Greedy / Hashmap |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java
// Source: https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1007 - Minimum Domino Rotations For Equal Row (Medium)
 *
 * In a row of dominoes, tops[i] and bottoms[i] represent the top and bottom halves of the i^th domino. (A
 * domino is a tile with two numbers from 1 to 6 - one on each half of the tile.)
 *
 * We may rotate the i^th domino, so that tops[i] and bottoms[i] swap values.
 *
 * Return the minimum number of rotations so that all the values in tops are the same, or all the values in
 * bottoms are the same.
 *
 * If it cannot be done, return -1.
 *
 * Example 1:
 *
 * Input: tops = [2,1,2,4,2,2], bottoms = [5,2,6,2,3,2]
 * Output: 2
 * Explanation:
 * The first figure represents the dominoes as given by tops and bottoms: before we do any rotations.
 * If we rotate the second and fourth dominoes, we can make every value in the top row equal to 2, as
 * indicated by the second figure.
 *
 * Example 2:
 *
 * Input: tops = [3,5,1,2,3], bottoms = [3,6,3,3,4]
 * Output: -1
 * Explanation:
 * In this case, it is not possible to rotate the dominoes to make one row of values equal.
 *
 * Constraints:
 *
 * - 2 <= tops.length <= 2 * 10^4
 *
 * - bottoms.length == tops.length
 *
 * - 1 <= tops[i], bottoms[i] <= 6
 */
public class Solution1007_MinimumDominoRotationsForEqualRow_Approach1 {
    public int minDominoRotations(int[] tops, int[] bottoms) {
        int res = getRotation(tops, bottoms, tops[0]);
        if (bottoms[0] != tops[0]) {
            res = Math.min(res, getRotation(tops, bottoms, bottoms[0]));
        }
        return res == Integer.MAX_VALUE ? -1 : res;
    }

    private int getRotation(int[] tops, int[] bottoms, int target) {
        int rotateTop = 0, rotateBottom = 0;
        for (int i = 0; i < tops.length; i++) {
            if (tops[i] != target && bottoms[i] != target) {
                return Integer.MAX_VALUE;
            }
            if (tops[i] != target) rotateTop++;
            if (bottoms[i] != target) rotateBottom++;
        }
        return Math.min(rotateTop, rotateBottom);
    }
}
