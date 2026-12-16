package leetcode.heaps.lc_1263_minimum_moves_to_move_a_box_to_their_target_location.java;

// Problem: Minimum Moves to Move a Box to Their Target Location
// Approach 2/2: java || simple queue using Array 
// Source: https://leetcode.com/problems/minimum-moves-to-move-a-box-to-their-target-location/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1263 - Minimum Moves to Move a Box to Their Target Location (Hard)
 *
 * A storekeeper is a game in which the player pushes boxes around in a warehouse trying to get them to
 * target locations.
 *
 * The game is represented by an m x n grid of characters grid where each element is a wall, floor, or box.
 *
 * Your task is to move the box 'B' to the target position 'T' under the following rules:
 *
 * - The character 'S' represents the player. The player can move up, down, left, right in grid if it is a
 * floor (empty cell).
 *
 * - The character '.' represents the floor which means a free cell to walk.
 *
 * - The character '#' represents the wall which means an obstacle (impossible to walk there).
 *
 * - There is only one box 'B' and one target cell 'T' in the grid.
 *
 * - The box can be moved to an adjacent free cell by standing next to the box and then moving in the
 * direction of the box. This is a push.
 *
 * - The player cannot walk through the box.
 *
 * Return the minimum number of pushes to move the box to the target. If there is no way to reach the
 * target, return -1.
 *
 * Example 1:
 *
 * Input: grid = [["#","#","#","#","#","#"],
 *                ["#","T","#","#","#","#"],
 *                ["#",".",".","B",".","#"],
 *                ["#",".","#","#",".","#"],
 *                ["#",".",".",".","S","#"],
 *                ["#","#","#","#","#","#"]]
 * Output: 3
 * Explanation: We return only the number of times the box is pushed.
 *
 * Example 2:
 *
 * Input: grid = [["#","#","#","#","#","#"],
 *                ["#","T","#","#","#","#"],
 *                ["#",".",".","B",".","#"],
 *                ["#","#","#","#",".","#"],
 *                ["#",".",".",".","S","#"],
 *                ["#","#","#","#","#","#"]]
 * Output: -1
 *
 * Example 3:
 *
 * Input: grid = [["#","#","#","#","#","#"],
 *                ["#","T",".",".","#","#"],
 *                ["#",".","#","B",".","#"],
 *                ["#",".",".",".",".","#"],
 *                ["#",".",".",".","S","#"],
 *                ["#","#","#","#","#","#"]]
 * Output: 5
 * Explanation: push the box down, left, left, up and up.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 20
 *
 * - grid contains only characters '.', '#', 'S', 'T', or 'B'.
 *
 * - There is only one character 'S', 'B', and 'T' in the grid.
 */
public class Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach2 {

    static int[] row = { -1, 0, 1, 0 };
    int m, n;
    char[][] grid;

    public int minPushBox(char[][] grid) {

      this.grid = grid;

      m = grid.length;
      n = grid[0].length;

      int px = 0;
      int py = 0;
      int bx = 0;
      int by = 0;
      int tx = 0;
      int ty = 0;

      for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
          if (grid[i][j] == 'S') {
            px = i;
            py = j;
          }
          if (grid[i][j] == 'B') {
            bx = i;
            by = j;
          }
          if (grid[i][j] == 'T') {
            tx = i;
            ty = j;
          }
        }
      }

      int MN = m * n;
      int totalStates = MN * MN;

      var queue = new int[MN];
      var vis = new boolean[totalStates];

      int left = 0;
      int right = -1;

      int start = encode(px, py, bx, by);

      queue[++right] = start;
      vis[start] = true;

      int sz = 1;
      int pushes = 0;

      while (sz > 0) {

        int size = sz;

        while (size-- > 0) {

          int state = queue[left];
          left = (left + 1) % MN;
          sz--;
          int p = state / MN;
          int b = state % MN;

          px = p / n;
          py = p % n;

          bx = b / n;
          by = b % n;

          if (bx == tx && by == ty)
            return pushes;

          for (int k = 0; k <= 3; k++) {

            int nbx = bx + row[k];
            int nby = by + row[3 - k];

            int reqx = bx - row[k];
            int reqy = by - row[3 - k];

            if (!valid(nbx, nby) || !valid(reqx, reqy))
              continue;

            if (!canReach(px, py, reqx, reqy, bx, by))
              continue;

            int next = encode(bx, by, nbx, nby);

            if (vis[next])
              continue;

            vis[next] = true;

            right = (right + 1) % MN;
            queue[right] = next;
            sz++;
          }
        }
        pushes++;
      }

      return -1;
    }

    int encode(int px, int py, int bx, int by) {
      int MN = m * n;
      return ((px * n + py) * MN) + (bx * n + by);
    }

    boolean valid(int x, int y) {
      return x >= 0 && y >= 0 && x < m && y < n && grid[x][y] != '#';
    }

    boolean canReach(int sx, int sy, int tx, int ty, int bx, int by) {

      int MN = m * n;

      var queue = new int[MN];
      var vis = new boolean[MN];

      int l = 0;
      int r = -1;

      int start = sx * n + sy;

      queue[++r] = start;
      vis[start] = true;

      while (r - l >= 0) {

        int cur = queue[l++];

        int x = cur / n;
        int y = cur % n;

        if (x == tx && y == ty)
          return true;

        for (int k = 0; k <= 3; k++) {

          int nx = x + row[k];
          int ny = y + row[3 - k];

          int id = nx * n + ny;

          if (!valid(nx, ny) || vis[id])
            continue;

          if (nx == bx && ny == by)
            continue;

          vis[id] = true;

          queue[++r] = id;
        }
      }

      return false;
    }
  }
