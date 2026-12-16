package leetcode.backtracking.lc_1096_brace_expansion_ii.java;

// Problem: Brace Expansion II
// Approach 1/3: Official Editorial #1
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
public class Solution1096_BraceExpansionIi_Approach1 {

    String expression;
    int idx;

    public List<String> braceExpansionII(String expression) {
        this.expression = expression;
        this.idx = 0;
        Set<String> ret = expr();
        return new ArrayList<String>(ret);
    }

    // item -> letter | { expr }
    private Set<String> item() {
        Set<String> ret = new TreeSet<String>();
        if (expression.charAt(idx) == '{') {
            idx++;
            ret = expr();
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(expression.charAt(idx));
            ret.add(sb.toString());
        }
        idx++;
        return ret;
    }

    // term -> item | item term
    private Set<String> term() {
        // Initialize an empty set and take its Cartesian product with subsequent results
        Set<String> ret = new TreeSet<String>() {
            {
                add("");
            }
        };
        // An item starts with { or a lowercase letter; continue matching only when this condition is met
        while (
            idx < expression.length() &&
            (expression.charAt(idx) == '{' ||
                Character.isLetter(expression.charAt(idx)))
        ) {
            Set<String> sub = item();
            Set<String> tmp = new TreeSet<String>();
            for (String left : ret) {
                for (String right : sub) {
                    tmp.add(left + right);
                }
            }
            ret = tmp;
        }
        return ret;
    }

    // expr -> term | term, expr
    private Set<String> expr() {
        Set<String> ret = new TreeSet<String>();
        while (true) {
            // Take the union with the result of term()
            ret.addAll(term());
            // Continue if a comma is matched; otherwise, stop matching
            if (idx < expression.length() && expression.charAt(idx) == ',') {
                idx++;
                continue;
            } else {
                break;
            }
        }
        return ret;
    }
}
