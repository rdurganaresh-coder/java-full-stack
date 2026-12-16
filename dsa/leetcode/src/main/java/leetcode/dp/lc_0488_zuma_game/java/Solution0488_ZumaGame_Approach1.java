package leetcode.dp.lc_0488_zuma_game.java;

// Problem: Zuma Game
// Approach 1/2: DFS + Memoization (Easy Solution)
// Source: https://leetcode.com/problems/zuma-game/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #488 - Zuma Game (Hard)
 *
 * You are playing a variation of the game Zuma.
 *
 * In this variation of Zuma, there is a single row of colored balls on a board, where each ball can be
 * colored red 'R', yellow 'Y', blue 'B', green 'G', or white 'W'. You also have several colored balls in
 * your hand.
 *
 * Your goal is to clear all of the balls from the board. On each turn:
 *
 * - Pick any ball from your hand and insert it in between two balls in the row or on either end of the row.
 *
 * - If there is a group of three or more consecutive balls of the same color, remove the group of balls
 * from the board.
 *
 * - If this removal causes more groups of three or more of the same color to form, then continue removing
 * each group until there are none left.
 *
 * - If there are no more balls on the board, then you win the game.
 *
 * - Repeat this process until you either win or do not have any more balls in your hand.
 *
 * Given a string board, representing the row of balls on the board, and a string hand, representing the
 * balls in your hand, return the minimum number of balls you have to insert to clear all the balls from the
 * board. If you cannot clear all the balls from the board using the balls in your hand, return -1.
 *
 * Example 1:
 *
 * Input: board = "WRRBBW", hand = "RB"
 * Output: -1
 * Explanation: It is impossible to clear all the balls. The best you can do is:
 * - Insert 'R' so the board becomes WRRRBBW. WRRRBBW -> WBBW.
 * - Insert 'B' so the board becomes WBBBW. WBBBW -> WW.
 * There are still balls remaining on the board, and you are out of balls to insert.
 *
 * Example 2:
 *
 * Input: board = "WWRRBBWW", hand = "WRBRW"
 * Output: 2
 * Explanation: To make the board empty:
 * - Insert 'R' so the board becomes WWRRRBBWW. WWRRRBBWW -> WWBBWW.
 * - Insert 'B' so the board becomes WWBBBWW. WWBBBWW -> WWWW -> empty.
 * 2 balls from your hand were needed to clear the board.
 *
 * Example 3:
 *
 * Input: board = "G", hand = "GGGGG"
 * Output: 2
 * Explanation: To make the board empty:
 * - Insert 'G' so the board becomes GG.
 * - Insert 'G' so the board becomes GGG. GGG -> empty.
 * 2 balls from your hand were needed to clear the board.
 *
 * Constraints:
 *
 * - 1 <= board.length <= 16
 *
 * - 1 <= hand.length <= 5
 *
 * - board and hand consist of the characters 'R', 'Y', 'B', 'G', and 'W'.
 *
 * - The initial row of balls on the board will not have any groups of three or more consecutive balls of
 * the same color.
 */
public class Solution0488_ZumaGame_Approach1 {

    public int findMinStep(String board, String hand) {
        char[] handArr = hand.toCharArray();
        Arrays.sort(handArr);

        return dfs(board, new String(handArr), new HashMap<>());
    }

    private int dfs(String board, String remainingHand, HashMap<String, Integer> memo) {
        if (board.isEmpty()) return 0;
        if (remainingHand.isEmpty()) return -1;

        String key = board + '#' + remainingHand;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        int best = Integer.MAX_VALUE;

        for (int i = 0; i < remainingHand.length(); i++) {
            if (i > 0 && remainingHand.charAt(i) == remainingHand.charAt(i-1)) {
                continue;
            }

            char ball = remainingHand.charAt(i);
            String newHand = remainingHand.substring(0, i) + remainingHand.substring(i + 1);

            for (int pos = 0; pos <= board.length(); pos++) {
                if (!isGoodPlace(board, pos, ball)) {
                    continue;
                }

                String newBoard = board.substring(0, pos) + ball + board.substring(pos);
                String collapsedBoard = collapse(newBoard);
                
                int sub = dfs(collapsedBoard, newHand, memo);
                if (sub != -1) {
                    best = Math.min(best, sub + 1);
                }
            }
        }

        int result = (best == Integer.MAX_VALUE)? -1: best;
        memo.put(key, result);
        return result;
    }

    private boolean isGoodPlace(String board, int pos, char ball) {
        if (pos > 0 && board.charAt(pos - 1) == ball) {
            return true;
        }

        if (pos > 0 && pos < board.length()
                    && board.charAt(pos - 1) == board.charAt(pos)) {
            return true;
        }

        return false;
    }

    private String collapse(String board) {
        int i = 0;
        while (i < board.length()) {
            int j = i;
            while (j < board.length() && board.charAt(j) == board.charAt(i)) {
                j++;
            }

            if (j - i >= 3) {
                String newBoard = board.substring(0, i) + board.substring(j);
                return collapse(newBoard);
            } else {
                i = j;
            }
        }

        return board;
    }
}
