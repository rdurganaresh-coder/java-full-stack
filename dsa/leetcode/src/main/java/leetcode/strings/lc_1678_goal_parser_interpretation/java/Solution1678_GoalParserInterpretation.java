package leetcode.strings.lc_1678_goal_parser_interpretation.java;

// Problem: Goal Parser Interpretation
// Approach 1/1: Starter Template
// Source: https://leetcode.com/problems/goal-parser-interpretation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1678 - Goal Parser Interpretation (Easy)
 *
 * You own a Goal Parser that can interpret a string command. The command consists of an alphabet of "G",
 * "()" and/or "(al)" in some order. The Goal Parser will interpret "G" as the string "G", "()" as the
 * string "o", and "(al)" as the string "al". The interpreted strings are then concatenated in the original
 * order.
 *
 * Given the string command, return the Goal Parser's interpretation of command.
 *
 * Example 1:
 *
 * Input: command = "G()(al)"
 * Output: "Goal"
 * Explanation: The Goal Parser interprets the command as follows:
 * G -> G
 * () -> o
 * (al) -> al
 * The final concatenated result is "Goal".
 *
 * Example 2:
 *
 * Input: command = "G()()()()(al)"
 * Output: "Gooooal"
 *
 * Example 3:
 *
 * Input: command = "(al)G(al)()()G"
 * Output: "alGalooG"
 *
 * Constraints:
 *
 * - 1 <= command.length <= 100
 *
 * - command consists of "G", "()", and/or "(al)" in some order.
 */
public class Solution1678_GoalParserInterpretation {
    public String interpret(String command) {
        
    }
}
