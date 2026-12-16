package leetcode.heaps.lc_1263_minimum_moves_to_move_a_box_to_their_target_location.java;

// Problem: Minimum Moves to Move a Box to Their Target Location
// Approach 1/2: Lessons learned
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
public class Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_Approach1 {
    int[][] deltas = new int[][]{{0,-1}, {0,1}, {-1,0}, {1,0}};
    public int minPushBox(char[][] grid) {
        int rowLength = grid.length;
        int colLength = grid[0]. length;

        int[][] boxPlayeplayerRowTarget = findBoxPlayeplayerRowTarget(grid);
        int[] box = boxPlayeplayerRowTarget[0];
        int[] player = boxPlayeplayerRowTarget[1];
        int[] target = boxPlayeplayerRowTarget[2];

        Queue<int[]> queue = new LinkedList<>();
        boolean[][][][] visited = new boolean[rowLength][colLength][rowLength][colLength];
        queue.add(new int[]{box[0], box[1], player[0], player[1]});
        visited[box[0]][box[1]][player[0]][player[1]] = true;
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            while (size-- > 0) {
                int[] item = queue.remove();
                int boxRow = item[0]; 
                int boxCol = item[1]; 
                int playerRow = item[2];  
                int playerCol = item[3]; 
                if (boxRow == target[0] && boxCol == target[1]) {
                    return level;
                }

                for (int i = 0; i < deltas.length; ++i) {
                    int[] delta = deltas[i];
                    int nextBoxRow = boxRow + delta[0];
                    int nextBoxCol = boxCol + delta[1];

                    int[] pDelta = i % 2 == 0 ? deltas[i + 1] : deltas[i - 1];
                    int nextPlayerRow = boxRow + pDelta[0];
                    int nextPlayerCol = boxCol + pDelta[1];

                    
                    // System.out.println("[" + boxRow + "," + boxCol + "] -> [" + nextBoxRow + "," + nextBoxCol + "]");
                    // System.out.println("[" + playerRow + "," + playerCol + "] -> [" + nextPlayerRow + "," + nextPlayerCol + "]");

                    if (!isValid(grid, visited, boxRow, boxCol, nextBoxRow, nextBoxCol, playerRow, playerCol, nextPlayerRow, nextPlayerCol, rowLength, colLength)) {
                        continue;
                    }
                    queue.add(new int[]{nextBoxRow, nextBoxCol, nextPlayerRow, nextPlayerCol});
                    visited[nextBoxRow][nextBoxCol][nextPlayerRow][nextPlayerCol] = true;
                }
            }
            ++level;
        }

        return -1;
    }

    private boolean isValid(char[][] grid, boolean[][][][] visited, int boxRow, int boxCol, int nextBoxRow, int nextBoxCol, int playerRow, int playerCol, int nextPlayerRow, int nextPlayerCol, int rowLength, int colLength) {
        if (nextBoxRow < 0 || nextBoxRow >= rowLength || nextBoxCol < 0 || nextBoxCol >= colLength) return false;
        if (nextPlayerRow < 0 || nextPlayerRow >= rowLength || nextPlayerCol < 0 || nextPlayerCol >= colLength) return false;
        if (visited[nextBoxRow][nextBoxCol][nextPlayerRow][nextPlayerCol]) return false;
        if (grid[nextBoxRow][nextBoxCol] == '#') return false;
        if (!canMovePlayer(grid, playerRow, playerCol, nextPlayerRow, nextPlayerCol, rowLength, colLength, boxRow, boxCol)) return false;
        return true;
    }

    private boolean canMovePlayer(char[][] grid, int playerRowSource, int playerColSource, int playerRowTarget, int playerColTarget, int rowLength, int colLength, int boxRow, int boxCol) {
        if (playerRowSource < 0 || playerRowSource >= rowLength || playerColSource < 0 || playerColSource >= colLength) {
            return false;
        }
        if (playerRowTarget < 0 || playerRowTarget >= rowLength || playerColTarget < 0 || playerColTarget >= colLength) {
            return false;
        }
        boolean[][] visited = new boolean[rowLength][colLength];
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{playerRowSource, playerColSource});
        visited[playerRowSource][playerColSource] = true;
        while (!queue.isEmpty()) {
            int[] item = queue.remove();
            int playerRow = item[0];
            int playerCol = item[1];
            if (playerRow == playerRowTarget && playerCol == playerColTarget) {
                return true;
            }
            for (int[] delta : deltas) {
                int nextPlayerRow = playerRow + delta[0];
                int nextPlayerCol = playerCol + delta[1];
                if (nextPlayerRow < 0 || nextPlayerRow >= rowLength || nextPlayerCol < 0 || nextPlayerCol >= colLength) continue;
                if (grid[nextPlayerRow][nextPlayerCol] == '#' || (nextPlayerRow == boxRow && nextPlayerCol == boxCol) || visited[nextPlayerRow][nextPlayerCol]) continue;
                queue.add(new int[]{nextPlayerRow, nextPlayerCol});
                visited[nextPlayerRow][nextPlayerCol] = true;
            }

        }
        return false;
    }

    private int[][] findBoxPlayeplayerRowTarget(char[][] grid) {
        int[] box = new int[2];
        int[] player = new int[2];
        int[] target = new int[2];
        for (int i = 0; i < grid.length; ++i) {
            for (int j = 0; j < grid[0].length; ++j) {
                if (grid[i][j] == 'B') box = new int[]{i,j};
                if (grid[i][j] == 'S') player = new int[]{i,j};
                if (grid[i][j] == 'T') target = new int[]{i,j};
            }
        }
        return new int[][]{box, player, target};
    }
}

/**

Input:
- Static data: floor, wall, target
- Dynamic data: player, box

Output:
- Count of box moves to target, else -1 // Box push

Validations:
- Box move is 4 directional
- Box can only be moved to a floor/target
- Box move requires player to be moved to adjacent cell in opposite direction.
- Player can only be moved to a floor/target
- IMPORTANT: When moving box (or player), the new location will have previous remains of 'B' or 'S'. This can be handled by not using them during validations, instead use others like walls.

Handling Cycles and Junctions:
- Mark Pr-Pc-Br-Bc visited (Player after relocation to nearby box) on a visit
- Do not revisit a state.

Approach:
- BFS 
- Return the bfs last level

Example normal:
p -> b -> t

Example cycle:

 <-
v  ^
 ->  // p b 

Example junction:
 ->
    \
     common 
    /
 ->


 */
