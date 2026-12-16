package leetcode.matrix.lc_1222_queens_that_can_attack_the_king.java;

// Problem: Queens That Can Attack the King
// Approach 1/1: 0 ms 🚀 | Beats 100% 🔥| JAVA | O(n) Time | O(1) Space | Directional Scan + Board Simulation
// Source: https://leetcode.com/problems/queens-that-can-attack-the-king/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1222 - Queens That Can Attack the King (Medium)
 *
 * On a 0-indexed 8 x 8 chessboard, there can be multiple black queens and one white king.
 *
 * You are given a 2D integer array queens where queens[i] = [xQueen_i, yQueen_i] represents the position of
 * the i^th black queen on the chessboard. You are also given an integer array king of length 2 where king =
 * [xKing, yKing] represents the position of the white king.
 *
 * Return the coordinates of the black queens that can directly attack the king. You may return the answer
 * in any order.
 *
 * Example 1:
 *
 * Input: queens = [[0,1],[1,0],[4,0],[0,4],[3,3],[2,4]], king = [0,0]
 * Output: [[0,1],[1,0],[3,3]]
 * Explanation: The diagram above shows the three queens that can directly attack the king and the three
 * queens that cannot attack the king (i.e., marked with red dashes).
 *
 * Example 2:
 *
 * Input: queens = [[0,0],[1,1],[2,2],[3,4],[3,5],[4,4],[4,5]], king = [3,3]
 * Output: [[2,2],[3,4],[4,4]]
 * Explanation: The diagram above shows the three queens that can directly attack the king and the three
 * queens that cannot attack the king (i.e., marked with red dashes).
 *
 * Constraints:
 *
 * - 1 <= queens.length < 64
 *
 * - queens[i].length == king.length == 2
 *
 * - 0 <= xQueen_i, yQueen_i, xKing, yKing < 8
 *
 * - All the given positions are unique.
 */
public class Solution1222_QueensThatCanAttackTheKing {
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        List<List<Integer>> ans = new ArrayList<>();
        int[][] board = new int[8][8];
        for(int[] rows: queens){
            board[rows[0]][rows[1]] = 1;
        }
        
        int x = king[0], y = king[1];
        for(int dx = -1;dx<=1;dx++){
            for(int dy=-1;dy<=1;dy++){
                if(dx == 0 && dy == 0) continue;
                x = king[0];
                y = king[1];
                while(x+dx >= 0 && y+dy >= 0 && x+dx <= 7 && y+dy <= 7){
                    x += dx;
                    y += dy;
                    if(board[x][y] == 1){
                        List<Integer> a = new ArrayList<>();
                        a.add(x);
                        a.add(y);
                        ans.add(a);
                        break;
                    }
                }
            }
        }
        return ans;
    }
}
