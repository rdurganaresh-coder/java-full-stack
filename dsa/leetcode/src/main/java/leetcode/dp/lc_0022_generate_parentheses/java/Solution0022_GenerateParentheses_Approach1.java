package leetcode.dp.lc_0022_generate_parentheses.java;

// Problem: Generate Parentheses
// Approach 1/2: N - 1 Backtracking || Bitmasking + ASCII Tricks || No Precomputation ||  Beats 100%
// Source: https://leetcode.com/problems/generate-parentheses/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #22 - Generate Parentheses (Medium)
 *
 * Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.
 *
 * Example 1:
 *
 * Input: n = 3
 * Output: ["((()))","(()())","(())()","()(())","()()()"]
 *
 * Example 2:
 *
 * Input: n = 1
 * Output: ["()"]
 *
 * Constraints:
 *
 * - 1 <= n <= 8
 */
public class Solution0022_GenerateParentheses_Approach1 {
    List<String> res = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        if (n-- == 1) return List.of("()");
        dfs(n, n, "(");

        return res;
    }

    private void dfs(int O, int C, String s) {
        if (O == 0 && C == 0) {
            res.add(s + ")");
            return;
        }

        if (O > 0)
            dfs(O - 1, C, s + "(");

        if (C >= O)
            dfs(O, C - 1, s + ")");
    }
}
