package leetcode.dp.lc_0773_sliding_puzzle.java;

// Problem: Sliding Puzzle
// Approach 3/3: BFS over Compressed States | Precomputation | O(1) Look-up | Beats 100%
// Source: https://leetcode.com/problems/sliding-puzzle/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #773 - Sliding Puzzle (Hard)
 *
 * On an 2 x 3 board, there are five tiles labeled from 1 to 5, and an empty square represented by 0. A move
 * consists of choosing 0 and a 4-directionally adjacent number and swapping it.
 *
 * The state of the board is solved if and only if the board is [[1,2,3],[4,5,0]].
 *
 * Given the puzzle board board, return the least number of moves required so that the state of the board is
 * solved. If it is impossible for the state of the board to be solved, return -1.
 *
 * Example 1:
 *
 * Input: board = [[1,2,3],[4,0,5]]
 * Output: 1
 * Explanation: Swap the 0 and the 5 in one move.
 *
 * Example 2:
 *
 * Input: board = [[1,2,3],[5,4,0]]
 * Output: -1
 * Explanation: No number of moves will make the board solved.
 *
 * Example 3:
 *
 * Input: board = [[4,1,2],[5,0,3]]
 * Output: 5
 * Explanation: 5 is the smallest number of moves that solves the board.
 * An example path:
 * After move 0: [[4,1,2],[5,0,3]]
 * After move 1: [[4,1,2],[0,5,3]]
 * After move 2: [[0,1,2],[4,5,3]]
 * After move 3: [[1,0,2],[4,5,3]]
 * After move 4: [[1,2,0],[4,5,3]]
 * After move 5: [[1,2,3],[4,5,0]]
 *
 * Constraints:
 *
 * - board.length == 2
 *
 * - board[i].length == 3
 *
 * - 0 <= board[i][j] <= 5
 *
 * - Each value board[i][j] is unique.
 */
public class Solution0773_SlidingPuzzle_Approach3 {
    static final Map<String, Integer> moves = new HashMap<>();
    static final int[][] adj = {
        {1, 3}, {0, 2, 4}, {1, 5}, {0, 4}, {1, 3, 5}, {2, 4}
    };

    static {
        moves.put("123450", 0);
        
        List<String> state = new ArrayList<>();        
        state.add("123450");

        for (int i = 0; i < state.size(); i++) {
            String s = state.get(i);            
            int z = s.indexOf('0');

            for (int a : adj[z]) {
                char[] S = s.toCharArray(); 
                char t = S[z]; S[z] = S[a]; S[a] = t; //swap

                String n = new String(S);                
                if (moves.containsKey(n)) continue;

                moves.put(n, moves.get(s) + 1);                
                state.add(n);
            }
        }
    }

    public int slidingPuzzle(int[][] b) {        
        return moves
            .getOrDefault(""+b[0][0]+b[0][1]+b[0][2]
                            +b[1][0]+b[1][1]+b[1][2], -1);
    }
}
