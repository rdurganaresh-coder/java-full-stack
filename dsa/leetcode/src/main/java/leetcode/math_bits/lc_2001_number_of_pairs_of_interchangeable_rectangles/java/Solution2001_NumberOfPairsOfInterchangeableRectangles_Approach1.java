package leetcode.math_bits.lc_2001_number_of_pairs_of_interchangeable_rectangles.java;

// Problem: Number of Pairs of Interchangeable Rectangles
// Approach 1/2: 😀Very Good Problem |💡 Hashing |✅ Precision Concept | Java
// Source: https://leetcode.com/problems/number-of-pairs-of-interchangeable-rectangles/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2001 - Number of Pairs of Interchangeable Rectangles (Medium)
 *
 * You are given n rectangles represented by a 0-indexed 2D integer array rectangles, where rectangles[i] =
 * [width_i, height_i] denotes the width and height of the i^th rectangle.
 *
 * Two rectangles i and j (i < j) are considered interchangeable if they have the same width-to-height
 * ratio. More formally, two rectangles are interchangeable if width_i/height_i == width_j/height_j (using
 * decimal division, not integer division).
 *
 * Return the number of pairs of interchangeable rectangles in rectangles.
 *
 * Example 1:
 *
 * Input: rectangles = [[4,8],[3,6],[10,20],[15,30]]
 * Output: 6
 * Explanation: The following are the interchangeable pairs of rectangles by index (0-indexed):
 * - Rectangle 0 with rectangle 1: 4/8 == 3/6.
 * - Rectangle 0 with rectangle 2: 4/8 == 10/20.
 * - Rectangle 0 with rectangle 3: 4/8 == 15/30.
 * - Rectangle 1 with rectangle 2: 3/6 == 10/20.
 * - Rectangle 1 with rectangle 3: 3/6 == 15/30.
 * - Rectangle 2 with rectangle 3: 10/20 == 15/30.
 *
 * Example 2:
 *
 * Input: rectangles = [[4,5],[7,8]]
 * Output: 0
 * Explanation: There are no interchangeable pairs of rectangles.
 *
 * Constraints:
 *
 * - n == rectangles.length
 *
 * - 1 <= n <= 10^5
 *
 * - rectangles[i].length == 2
 *
 * - 1 <= width_i, height_i <= 10^5
 */
public class Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1 {
    public long interchangeableRectangles(int[][] rectangles) {
        long totalCount = 0;
        int n = rectangles.length;
        double arr[] = new double[n];

        for (int i = 0; i < n; i++) {
            arr[i] = ((rectangles[i][0] * 1.0) / rectangles[i][1]);
        }

        Arrays.sort(arr);

        int c = 1;
        for (int i = 0; i < arr.length - 1; i++) {
            if (isEqual(arr[i], arr[i + 1])) {
                c++;
            } else if (c > 1) {
                long totalPair = (long)c * (c - 1) / 2;
                totalCount += totalPair;
                c = 1;
            }
        }
        if (c > 1) {
            long totalPair = (long)c * (c - 1) / 2;
            totalCount += totalPair;
        }
        return totalCount;
    }

    private boolean isEqual(double a, double b) {
        final double EPSILON = 1e-9;
        return Math.abs(a - b) < EPSILON;
    }
}

// Solution : 
// Why is it needed?
// In Java (and most programming languages), floating-point numbers
// like double are not precise due to how they're stored in memory.

// Problem:
// System.out.println(0.1 + 0.2 == 0.3); // false!
// This prints false because:
// 0.1 + 0.2 results in 0.30000000000000004


// It's not exactly equal to 0.3 due to binary representation issues.
// Instead of checking:
// if (a == b)

// We check:
// if (Math.abs(a - b) < EPSILON)his means:
// “If the numbers are close enough, we’ll consider them equal.”
// “If the absolute difference between a and b is less than 0.000000001,
// treat them as equal.”
