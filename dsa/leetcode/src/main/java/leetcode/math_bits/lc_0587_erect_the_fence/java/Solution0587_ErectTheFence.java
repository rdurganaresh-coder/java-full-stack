package leetcode.math_bits.lc_0587_erect_the_fence.java;

// Problem: Erect the Fence
// Approach 1/1: A Detailed Explanation Solution | 100% Run Time | Jarvis March | Graham Scan | Monotone Chain 
// Source: https://leetcode.com/problems/erect-the-fence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #587 - Erect the Fence (Hard)
 *
 * You are given an array trees where trees[i] = [x_i, y_i] represents the location of a tree in the garden.
 *
 * Fence the entire garden using the minimum length of rope, as it is expensive. The garden is well-fenced
 * only if all the trees are enclosed.
 *
 * Return the coordinates of trees that are exactly located on the fence perimeter. You may return the
 * answer in any order.
 *
 * Example 1:
 *
 * Input: trees = [[1,1],[2,2],[2,0],[2,4],[3,3],[4,2]]
 * Output: [[1,1],[2,0],[4,2],[3,3],[2,4]]
 * Explanation: All the trees will be on the perimeter of the fence except the tree at [2, 2], which will be
 * inside the fence.
 *
 * Example 2:
 *
 * Input: trees = [[1,2],[2,2],[4,2]]
 * Output: [[4,2],[2,2],[1,2]]
 * Explanation: The fence forms a line that passes through all the trees.
 *
 * Constraints:
 *
 * - 1 <= trees.length <= 3000
 *
 * - trees[i].length == 2
 *
 * - 0 <= x_i, y_i <= 100
 *
 * - All the given positions are unique.
 */
public class Solution0587_ErectTheFence {
    public int[][] outerTrees(int[][] trees) {
        int left = 0, n = trees.length;

        // find leftmost point
        for (int i = 1; i < n; i++) {
            if (trees[i][0] < trees[left][0] ||
               (trees[i][0] == trees[left][0] && trees[i][1] < trees[left][1])) {
                left = i;
            }
        }

        Set<Integer> hull = new HashSet<>();
        int curr = left;

        while (true) {

            //add current point
            hull.add(curr);

            int next = (curr + 1) % n;
            // points on the same line (collinear points)
            List<Integer> collinearPoints = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                if (i == curr) continue;

                int dir = cross(trees[curr], trees[next], trees[i]);

                // counter clock wise point
                if (dir < 0) {
                    next = i;
                    // new line creation (no collinear point yet)
                    collinearPoints.clear();
                }
                // collinear case
                else if (dir == 0) {
                    int dist = distance(trees[curr], trees[next], trees[i]);
                    // next point lies in between of (a and i)
                    if (dist < 0) {
                        collinearPoints.add(next);
                        next = i;
                    } 
                    // i point lies in between of (a and next)
                    else {
                        collinearPoints.add(i);
                    }
                }
            }

            // add all collinear points
            for (int idx : collinearPoints) {
                hull.add(idx);
            }

            //after traversing all the borders (wrapping the gift box) we come back to the starting position
            if (next == left) break;

            curr = next;
        }

        int[][] ans = new int[hull.size()][2];
        int i = 0;
        for (int idx : hull) {
            ans[i++] = trees[idx];
        }

        return ans;
    }

    // cross product
    // <0 means counter clockwise (c is on the left of line ab)
    int cross(int[] a, int[] b, int[] c) {
        // (vector AB) × (vector AC)
        // A → B → C
        // Left turn ↺ → CCW (counter clock wise)
        // (x1​,y1​)×(x2​,y2​) = x1​y2​ − y1​x2​
        return (b[0] - a[0]) * (c[1] - a[1]) -
               (b[1] - a[1]) * (c[0] - a[0]);
    }

    // distance comparison
    int distance(int[] a, int[] b, int[] c) {
        // distance² = x² + y²
        int d1 = (b[0] - a[0]) * (b[0] - a[0]) +
                 (b[1] - a[1]) * (b[1] - a[1]);

        int d2 = (c[0] - a[0]) * (c[0] - a[0]) +
                 (c[1] - a[1]) * (c[1] - a[1]);

        // <0 means B is closer
        // >0 means C is closer
        return d1 - d2;
    }
}
