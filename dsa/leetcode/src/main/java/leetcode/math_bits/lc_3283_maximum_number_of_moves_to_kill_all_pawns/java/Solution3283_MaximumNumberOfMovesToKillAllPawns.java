package leetcode.math_bits.lc_3283_maximum_number_of_moves_to_kill_all_pawns.java;

// Problem: Maximum Number of Moves to Kill All Pawns
// Approach 1/1: 3283. maximum number of moves to kill all pawns 100% Result
// Source: https://leetcode.com/problems/maximum-number-of-moves-to-kill-all-pawns/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3283 - Maximum Number of Moves to Kill All Pawns (Hard)
 *
 * There is a 50 x 50 chessboard with one knight and some pawns on it. You are given two integers kx and ky
 * where (kx, ky) denotes the position of the knight, and a 2D array positions where positions[i] = [x_i,
 * y_i] denotes the position of the pawns on the chessboard.
 *
 * Alice and Bob play a turn-based game, where Alice goes first. In each player's turn:
 *
 * - The player selects a pawn that still exists on the board and captures it with the knight in the fewest
 * possible moves. Note that the player can select any pawn, it might not be one that can be captured in the
 * least number of moves.
 *
 * - In the process of capturing the selected pawn, the knight may pass other pawns without capturing them.
 * Only the selected pawn can be captured in this turn.
 *
 * Alice is trying to maximize the sum of the number of moves made by both players until there are no more
 * pawns on the board, whereas Bob tries to minimize them.
 *
 * Return the maximum total number of moves made during the game that Alice can achieve, assuming both
 * players play optimally.
 *
 * Note that in one move, a chess knight has eight possible positions it can move to, as illustrated below.
 * Each move is two cells in a cardinal direction, then one cell in an orthogonal direction.
 *
 * Example 1:
 *
 * Input: kx = 1, ky = 1, positions = [[0,0]]
 *
 * Output: 4
 *
 * Explanation:
 *
 * The knight takes 4 moves to reach the pawn at (0, 0).
 *
 * Example 2:
 *
 * Input: kx = 0, ky = 2, positions = [[1,1],[2,2],[3,3]]
 *
 * Output: 8
 *
 * Explanation:
 *
 * - Alice picks the pawn at (2, 2) and captures it in two moves: (0, 2) -> (1, 4) -> (2, 2).
 *
 * - Bob picks the pawn at (3, 3) and captures it in two moves: (2, 2) -> (4, 1) -> (3, 3).
 *
 * - Alice picks the pawn at (1, 1) and captures it in four moves: (3, 3) -> (4, 1) -> (2, 2) -> (0, 3) ->
 * (1, 1).
 *
 * Example 3:
 *
 * Input: kx = 0, ky = 0, positions = [[1,2],[2,4]]
 *
 * Output: 3
 *
 * Explanation:
 *
 * - Alice picks the pawn at (2, 4) and captures it in two moves: (0, 0) -> (1, 2) -> (2, 4). Note that the
 * pawn at (1, 2) is not captured.
 *
 * - Bob picks the pawn at (1, 2) and captures it in one move: (2, 4) -> (1, 2).
 *
 * Constraints:
 *
 * - 0 <= kx, ky <= 49
 *
 * - 1 <= positions.length <= 15
 *
 * - positions[i].length == 2
 *
 * - 0 <= positions[i][0], positions[i][1] <= 49
 *
 * - All positions[i] are unique.
 *
 * - The input is generated such that positions[i] != [kx, ky] for all 0 <= i < positions.length.
 */
public class Solution3283_MaximumNumberOfMovesToKillAllPawns {
    private Integer[][][] f;
    private Integer[][][] dist;
    private int[][] positions;
    private final int[] dx = {1, 1, 2, 2, -1, -1, -2, -2};
    private final int[] dy = {2, -2, 1, -1, 2, -2, 1, -1};
    public int maxMoves(int kx, int ky, int[][] positions) {
        int n = positions.length;
        final int m = 50;
        dist = new Integer[n + 1][m][m];
        this.positions = positions;
        for (int i = 0; i <= n; ++i) {
            int x = i < n ? positions[i][0] : kx;
            int y = i < n ? positions[i][1] : ky;
            Deque<int[]> q = new ArrayDeque<>();
            q.offer(new int[] {x, y});
            for (int step = 1; !q.isEmpty(); ++step) {
                for (int k = q.size(); k > 0; --k) {
                    var p = q.poll();
                    int x1 = p[0], y1 = p[1];
                    for (int j = 0; j < 8; ++j) {
                        int x2 = x1 + dx[j], y2 = y1 + dy[j];
                        if (x2 >= 0 && x2 < m && y2 >= 0 && y2 < m && dist[i][x2][y2] == null) {
                            dist[i][x2][y2] = step;
                            q.offer(new int[] {x2, y2});
                        }
                    }
                }
            }
        }
        f = new Integer[n + 1][1 << n][2];
        return dfs(n, (1 << n) - 1, 1);
    }
    private int dfs(int last, int state, int k) {
        if (state == 0) {
            return 0;
        }
        if (f[last][state][k] != null) {
            return f[last][state][k];
        }
        int res = k == 1 ? 0 : Integer.MAX_VALUE;
        for (int i = 0; i < positions.length; ++i) {
            int x = positions[i][0], y = positions[i][1];
            if ((state >> i & 1) == 1) {
                int t = dfs(i, state ^ (1 << i), k ^ 1) + dist[last][x][y];
                res = k == 1 ? Math.max(res, t) : Math.min(res, t);
            }
        }
        return f[last][state][k] = res;
    }
}
