package leetcode.stacks_queues.lc_0682_baseball_game.java;

// Problem: Baseball Game
// Approach 2/3: Stack | Score Management | Dry Run | Beginner Friendly | Made Easy
// Source: https://leetcode.com/problems/baseball-game/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #682 - Baseball Game (Easy)
 *
 * You are keeping the scores for a baseball game with strange rules. At the beginning of the game, you
 * start with an empty record.
 *
 * You are given a list of strings operations, where operations[i] is the i^th operation you must apply to
 * the record and is one of the following:
 *
 * - An integer x.
 *
 * - Record a new score of x.
 *
 * - '+'.
 *
 * - Record a new score that is the sum of the previous two scores.
 *
 * - 'D'.
 *
 * - Record a new score that is the double of the previous score.
 *
 * - 'C'.
 *
 * - Invalidate the previous score, removing it from the record.
 *
 * Return the sum of all the scores on the record after applying all the operations.
 *
 * The test cases are generated such that the answer and all intermediate calculations fit in a 32-bit
 * integer and that all operations are valid.
 *
 * Example 1:
 *
 * Input: ops = ["5","2","C","D","+"]
 * Output: 30
 * Explanation:
 * "5" - Add 5 to the record, record is now [5].
 * "2" - Add 2 to the record, record is now [5, 2].
 * "C" - Invalidate and remove the previous score, record is now [5].
 * "D" - Add 2 * 5 = 10 to the record, record is now [5, 10].
 * "+" - Add 5 + 10 = 15 to the record, record is now [5, 10, 15].
 * The total sum is 5 + 10 + 15 = 30.
 *
 * Example 2:
 *
 * Input: ops = ["5","-2","4","C","D","9","+","+"]
 * Output: 27
 * Explanation:
 * "5" - Add 5 to the record, record is now [5].
 * "-2" - Add -2 to the record, record is now [5, -2].
 * "4" - Add 4 to the record, record is now [5, -2, 4].
 * "C" - Invalidate and remove the previous score, record is now [5, -2].
 * "D" - Add 2 * -2 = -4 to the record, record is now [5, -2, -4].
 * "9" - Add 9 to the record, record is now [5, -2, -4, 9].
 * "+" - Add -4 + 9 = 5 to the record, record is now [5, -2, -4, 9, 5].
 * "+" - Add 9 + 5 = 14 to the record, record is now [5, -2, -4, 9, 5, 14].
 * The total sum is 5 + -2 + -4 + 9 + 5 + 14 = 27.
 *
 * Example 3:
 *
 * Input: ops = ["1","C"]
 * Output: 0
 * Explanation:
 * "1" - Add 1 to the record, record is now [1].
 * "C" - Invalidate and remove the previous score, record is now [].
 * Since the record is empty, the total sum is 0.
 *
 * Constraints:
 *
 * - 1 <= operations.length <= 1000
 *
 * - operations[i] is "C", "D", "+", or a string representing an integer in the range [-3 * 10^4, 3 * 10^4].
 *
 * - For operation "+", there will always be at least two previous scores on the record.
 *
 * - For operations "C" and "D", there will always be at least one previous score on the record.
 */
public class Solution0682_BaseballGame_Approach2 {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        int totalResult = 0;
        for (int i = 0; i < operations.length; i++) {
            if (!operations[i].equals("C") && !operations[i].equals("D") && !operations[i].equals("+")) {
                stack.push(Integer.parseInt(operations[i]));
            } else if (operations[i].equals("C")) {
                if (stack.size() > 0) stack.pop();
            } else if (operations[i].equals("D")) {
                if (stack.size() > 0) stack.push(stack.peek() * 2);
            } else {
                if (stack.size() > 0) {
                    int prevFirstScore = stack.peek();
                    stack.pop();
                    if (stack.size() > 0) {
                        int prevSecondScore = stack.peek();
                        stack.push(prevFirstScore);
                        stack.push(prevFirstScore + prevSecondScore);
                    } else stack.push(prevFirstScore);
                }
            }
        }
        while (stack.size() > 0) {
            totalResult += stack.peek();
            stack.pop();
        }
        return totalResult;
    }
}
