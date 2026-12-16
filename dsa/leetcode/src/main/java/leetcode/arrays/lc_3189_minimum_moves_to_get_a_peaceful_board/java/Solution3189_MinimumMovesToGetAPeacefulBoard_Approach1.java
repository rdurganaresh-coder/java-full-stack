package leetcode.arrays.lc_3189_minimum_moves_to_get_a_peaceful_board.java;

// Problem: Minimum Moves to Get a Peaceful Board
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/minimum-moves-to-get-a-peaceful-board/

import java.util.*;

public class Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1 {

    public int minMoves(int[][] rooks) {
        int minMoves = 0;

        Arrays.sort(rooks, (a, b) -> a[0] - b[0]);
        // Moves required to place rooks in each row
        for (int i = 0; i < rooks.length; i++) {
            minMoves += Math.abs(i - rooks[i][0]);
        }

        Arrays.sort(rooks, (a, b) -> a[1] - b[1]);
        // Moves required to place rooks in each column
        for (int i = 0; i < rooks.length; i++) {
            minMoves += Math.abs(i - rooks[i][1]);
        }

        return minMoves;
    }
}
