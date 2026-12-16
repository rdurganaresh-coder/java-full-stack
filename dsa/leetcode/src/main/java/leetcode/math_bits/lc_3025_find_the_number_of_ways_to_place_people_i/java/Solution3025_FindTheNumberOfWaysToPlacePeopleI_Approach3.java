package leetcode.math_bits.lc_3025_find_the_number_of_ways_to_place_people_i.java;

// Problem: Find the Number of Ways to Place People I
// Approach 3/3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART
// Source: https://leetcode.com/problems/find-the-number-of-ways-to-place-people-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3025 - Find the Number of Ways to Place People I (Medium)
 *
 * You are given a 2D array points of size n x 2 representing integer coordinates of some points on a 2D
 * plane, where points[i] = [x_i, y_i].
 *
 * Count the number of pairs of points (A, B), where
 *
 * - A is on the upper left side of B, and
 *
 * - there are no other points in the rectangle (or line) they make (including the border), except for the
 * points A and B.
 *
 * Return the count.
 *
 * Example 1:
 *
 * Input: points = [[1,1],[2,2],[3,3]]
 *
 * Output: 0
 *
 * Explanation:
 *
 * There is no way to choose A and B such that A is on the upper left side of B.
 *
 * Example 2:
 *
 * Input: points = [[6,2],[4,4],[2,6]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * - The left one is the pair (points[1], points[0]), where points[1] is on the upper left side of points[0]
 * and the rectangle is empty.
 *
 * - The middle one is the pair (points[2], points[1]), same as the left one it is a valid pair.
 *
 * - The right one is the pair (points[2], points[0]), where points[2] is on the upper left side of
 * points[0], but points[1] is inside the rectangle so it's not a valid pair.
 *
 * Example 3:
 *
 * Input: points = [[3,1],[1,3],[1,1]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * - The left one is the pair (points[2], points[0]), where points[2] is on the upper left side of points[0]
 * and there are no other points on the line they form. Note that it is a valid state when the two points
 * form a line.
 *
 * - The middle one is the pair (points[1], points[2]), it is a valid pair same as the left one.
 *
 * - The right one is the pair (points[1], points[0]), it is not a valid pair as points[2] is on the border
 * of the rectangle.
 *
 * Constraints:
 *
 * - 2 <= n <= 50
 *
 * - points[i].length == 2
 *
 * - 0 <= points[i][0], points[i][1] <= 50
 *
 * - All points[i] are distinct.
 */
public class Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3 {
  int numberOfPairs(List<List<int>> points) {
    // Step 1: Sort points by x ascending, then by y descending
    points.sort((a, b) {
      if (a[0] == b[0]) return b[1].compareTo(a[1]);
      return a[0].compareTo(b[0]);
    });

    int pairCount = 0;
    int n = points.length;

    // Step 2: Iterate through all points as potential "upper-left" points
    for (int i = 0; i < n; i++) {
      int upperY = points[i][1];  // y-coordinate of upper-left point
      int lowerYLimit = -1 << 31; // Dart's equivalent of int.MinValue

      // Step 3: Check subsequent points as potential "bottom-right" points
      for (int j = i + 1; j < n; j++) {
        int currentY = points[j][1];

        // Valid pair if currentY is below upperY and above previous lowerYLimit
        if (currentY <= upperY && currentY > lowerYLimit) {
          pairCount++;
          lowerYLimit = currentY;

          // Once we reach the same y as upperY, no more valid points possible
          if (currentY == upperY) break;
        }
      }
    }

    return pairCount;
  }
}
