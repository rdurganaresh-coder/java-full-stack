package leetcode.arrays.lc_1007_minimum_domino_rotations_for_equal_row.java;

// Problem: Minimum Domino Rotations For Equal Row
// Approach 2/3: [Java/Python 3] one pass counting, O(A + B) w/ brief explanation and analysis.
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
public class Solution1007_MinimumDominoRotationsForEqualRow_Approach2 {
    public int minDominoRotations(int[] A, int[] B) {
        int[] countA = new int[7]; // countA[i] records the occurrence of i in A.
        int[] countB = new int[7]; // countB[i] records the occurrence of i in B.
        int[] same = new int[7]; // same[k] records the occurrence of k, where k == A[i] == B[i].
        for (int i = 0; i < A.length; ++i) {
            ++countA[A[i]];
            ++countB[B[i]];
            if (A[i] == B[i]) { 
                ++same[A[i]]; 
            }
        }
        for (int i = 1; i < 7; ++i) {
            if (countA[i] + countB[i] - same[i] == A.length) {
                return Math.min(countA[i], countB[i]) - same[i];
            }
        }
        return -1;
    }
}
