package leetcode.heaps.lc_0675_cut_off_trees_for_golf_event.java;

// Problem: Cut Off Trees for Golf Event
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/cut-off-trees-for-golf-event/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #675 - Cut Off Trees for Golf Event (Hard)
 *
 * You are asked to cut off all the trees in a forest for a golf event. The forest is represented as an m x
 * n matrix. In this matrix:
 *
 * - 0 means the cell cannot be walked through.
 *
 * - 1 represents an empty cell that can be walked through.
 *
 * - A number greater than 1 represents a tree in a cell that can be walked through, and this number is the
 * tree's height.
 *
 * In one step, you can walk in any of the four directions: north, east, south, and west. If you are
 * standing in a cell with a tree, you can choose whether to cut it off.
 *
 * You must cut off the trees in order from shortest to tallest. When you cut off a tree, the value at its
 * cell becomes 1 (an empty cell).
 *
 * Starting from the point (0, 0), return the minimum steps you need to walk to cut off all the trees. If
 * you cannot cut off all the trees, return -1.
 *
 * Note: The input is generated such that no two trees have the same height, and there is at least one tree
 * needs to be cut off.
 *
 * Example 1:
 *
 * Input: forest = [[1,2,3],[0,0,4],[7,6,5]]
 * Output: 6
 * Explanation: Following the path above allows you to cut off the trees from shortest to tallest in 6 steps.
 *
 * Example 2:
 *
 * Input: forest = [[1,2,3],[0,0,0],[7,6,5]]
 * Output: -1
 * Explanation: The trees in the bottom row cannot be accessed as the middle row is blocked.
 *
 * Example 3:
 *
 * Input: forest = [[2,3,4],[0,0,5],[8,7,6]]
 * Output: 6
 * Explanation: You can follow the same path as Example 1 to cut off all the trees.
 * Note that you can cut off the first tree at (0, 0) before making any steps.
 *
 * Constraints:
 *
 * - m == forest.length
 *
 * - n == forest[i].length
 *
 * - 1 <= m, n <= 50
 *
 * - 0 <= forest[i][j] <= 10^9
 *
 * - Heights of all trees are distinct.
 */
public class Solution0675_CutOffTreesForGolfEvent_Approach2 {
    public int bfs(List<List<Integer>> forest, int sr, int sc, int tr, int tc) {
        int R = forest.size(), C = forest.get(0).size();
        Queue<int[]> queue = new LinkedList();
        queue.add(new int[]{sr, sc, 0});
        boolean[][] seen = new boolean[R][C];
        seen[sr][sc] = true;
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            if (cur[0] == tr && cur[1] == tc) return cur[2];
            for (int di = 0; di < 4; ++di) {
                int r = cur[0] + dr[di];
                int c = cur[1] + dc[di];
                if (0 <= r && r < R && 0 <= c && c < C &&
                        !seen[r][c] && forest.get(r).get(c) > 0) {
                    seen[r][c] = true;
                    queue.add(new int[]{r, c, cur[2]+1});
                }
            }
        }
        return -1;
    }
}
