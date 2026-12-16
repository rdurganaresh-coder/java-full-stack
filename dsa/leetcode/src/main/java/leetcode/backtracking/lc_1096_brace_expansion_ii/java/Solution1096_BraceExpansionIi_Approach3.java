package leetcode.backtracking.lc_1096_brace_expansion_ii.java;

// Problem: Brace Expansion II
// Approach 3/3: ᯓ★ Trust me it's not Hard! • Master DFS with Diagram ⚡︎ • Easy Explanation!✈︎
// Source: https://leetcode.com/problems/brace-expansion-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1096 - Brace Expansion II (Hard)
 *
 * Under the grammar given below, strings can represent a set of lowercase words. Let R(expr) denote the set
 * of words the expression represents.
 *
 * The grammar can best be understood through simple examples:
 *
 * - Single letters represent a singleton set containing that word.
 *
 * - R("a") = {"a"}
 *
 * - R("w") = {"w"}
 *
 * - When we take a comma-delimited list of two or more expressions, we take the union of possibilities.
 *
 * - R("{a,b,c}") = {"a","b","c"}
 *
 * - R("{{a,b},{b,c}}") = {"a","b","c"} (notice the final set only contains each word at most once)
 *
 * - When we concatenate two expressions, we take the set of possible concatenations between two words where
 * the first word comes from the first expression and the second word comes from the second expression.
 *
 * - R("{a,b}{c,d}") = {"ac","ad","bc","bd"}
 *
 * - R("a{b,c}{d,e}f{g,h}") = {"abdfg", "abdfh", "abefg", "abefh", "acdfg", "acdfh", "acefg", "acefh"}
 *
 * Formally, the three rules for our grammar:
 *
 * - For every lowercase letter x, we have R(x) = {x}.
 *
 * - For expressions e_1, e_2, ... , e_k with k >= 2, we have R({e_1, e_2, ...}) = R(e_1)  R(e_2)  ...
 *
 * - For expressions e_1 and e_2, we have R(e_1 + e_2) = {a + b for (a, b) in R(e_1) x R(e_2)}, where +
 * denotes concatenation, and x denotes the cartesian product.
 *
 * Given an expression representing a set of words under the given grammar, return the sorted list of words
 * that the expression represents.
 *
 * Example 1:
 *
 * Input: expression = "{a,b}{c,{d,e}}"
 * Output: ["ac","ad","ae","bc","bd","be"]
 *
 * Example 2:
 *
 * Input: expression = "{{a,z},a{b,c},{ab,z}}"
 * Output: ["a","ab","ac","z"]
 * Explanation: Each distinct word is written only once in the final answer.
 *
 * Constraints:
 *
 * - 1 <= expression.length <= 60
 *
 * - expression[i] consists of '{', '}', ','or lowercase English letters.
 *
 * - The given expression represents a set of words based on the grammar given in the description.
 */
public class Solution1096_BraceExpansionIi_Approach3 {
    TreeSet<String> ans = new TreeSet<>();

    void dfs(String s) {
        int r = s.indexOf('}');

        // No braces left
        if (r == -1) {
            ans.add(s);
            return;
        }

        // Find matching '{'
        int l = s.lastIndexOf('{', r);

        String left = s.substring(0, l);
        String right = s.substring(r + 1);

        // Content inside { }
        String inside = s.substring(l + 1, r);

        for (String part : inside.split(",")) {
            dfs(left + part + right);
        }
    }

    public List<String> braceExpansionII(String expression) {
        dfs(expression);
        return new ArrayList<>(ans);
    }
}
