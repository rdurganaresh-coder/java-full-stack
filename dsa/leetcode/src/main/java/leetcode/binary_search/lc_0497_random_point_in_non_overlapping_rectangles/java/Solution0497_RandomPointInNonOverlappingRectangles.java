package leetcode.binary_search.lc_0497_random_point_in_non_overlapping_rectangles.java;

// Problem: Random Point in Non-overlapping Rectangles
// Approach 1/1: simple java code
// Source: https://leetcode.com/problems/random-point-in-non-overlapping-rectangles/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #497 - Random Point in Non-overlapping Rectangles (Medium)
 *
 * You are given an array of non-overlapping axis-aligned rectangles rects where rects[i] = [a_i, b_i, x_i,
 * y_i] indicates that (a_i, b_i) is the bottom-left corner point of the i^th rectangle and (x_i, y_i) is
 * the top-right corner point of the i^th rectangle. Design an algorithm to pick a random integer point
 * inside the space covered by one of the given rectangles. A point on the perimeter of a rectangle is
 * included in the space covered by the rectangle.
 *
 * Any integer point inside the space covered by one of the given rectangles should be equally likely to be
 * returned.
 *
 * Note that an integer point is a point that has integer coordinates.
 *
 * Implement the Solution class:
 *
 * - Solution(int[][] rects) Initializes the object with the given rectangles rects.
 *
 * - int[] pick() Returns a random integer point [u, v] inside the space covered by one of the given rectangles.
 *
 * Example 1:
 *
 * Input
 * ["Solution", "pick", "pick", "pick", "pick", "pick"]
 * [[[[-2, -2, 1, 1], [2, 2, 4, 6]]], [], [], [], [], []]
 * Output
 * [null, [1, -2], [1, -1], [-1, -2], [-2, -2], [0, 0]]
 *
 * Explanation
 * Solution solution = new Solution([[-2, -2, 1, 1], [2, 2, 4, 6]]);
 * solution.pick(); // return [1, -2]
 * solution.pick(); // return [1, -1]
 * solution.pick(); // return [-1, -2]
 * solution.pick(); // return [-2, -2]
 * solution.pick(); // return [0, 0]
 *
 * Constraints:
 *
 * - 1 <= rects.length <= 100
 *
 * - rects[i].length == 4
 *
 * - -10^9 <= a_i < x_i <= 10^9
 *
 * - -10^9 <= b_i < y_i <= 10^9
 *
 * - x_i - a_i <= 2000
 *
 * - y_i - b_i <= 2000
 *
 * - All the rectangles do not overlap.
 *
 * - At most 10^4 calls will be made to pick.
 */
public class Solution0497_RandomPointInNonOverlappingRectangles {
    private int[][] rects;
    private int[] prefix;
    private Random rand = new Random();

    public Solution0497_RandomPointInNonOverlappingRectangles(int[][] rects) {
        this.rects = rects;
        this.prefix = new int[rects.length];
        int sum = 0;
        
        for (int i = 0; i < rects.length; i++) {
            sum += (rects[i][2] - rects[i][0] + 1) * (rects[i][3] - rects[i][1] + 1);
            prefix[i] = sum;
        }
    }
    
    public int[] pick() {
        int target = rand.nextInt(prefix[prefix.length - 1]) + 1;
        
        // Binary search for prefix sum >= target
        int idx = Arrays.binarySearch(prefix, target);
        if (idx < 0) idx = -idx - 1;
        
        int[] r = rects[idx];
        int x = r[0] + rand.nextInt(r[2] - r[0] + 1);
        int y = r[1] + rand.nextInt(r[3] - r[1] + 1);
        
        return new int[]{x, y};
    }
}
