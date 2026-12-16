package leetcode.stacks_queues.lc_1106_parsing_a_boolean_expression.java;

// Problem: Parsing A Boolean Expression
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/parsing-a-boolean-expression/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1106 - Parsing A Boolean Expression (Hard)
 *
 * A boolean expression is an expression that evaluates to either true or false. It can be in one of the
 * following shapes:
 *
 * - 't' that evaluates to true.
 *
 * - 'f' that evaluates to false.
 *
 * - '!(subExpr)' that evaluates to the logical NOT of the inner expression subExpr.
 *
 * - '&(subExpr_1, subExpr_2, ..., subExpr_n)' that evaluates to the logical AND of the inner expressions
 * subExpr_1, subExpr_2, ..., subExpr_n where n >= 1.
 *
 * - '|(subExpr_1, subExpr_2, ..., subExpr_n)' that evaluates to the logical OR of the inner expressions
 * subExpr_1, subExpr_2, ..., subExpr_n where n >= 1.
 *
 * Given a string expression that represents a boolean expression, return the evaluation of that expression.
 *
 * It is guaranteed that the given expression is valid and follows the given rules.
 *
 * Example 1:
 *
 * Input: expression = "&(|(f))"
 * Output: false
 * Explanation:
 * First, evaluate |(f) --> f. The expression is now "&(f)".
 * Then, evaluate &(f) --> f. The expression is now "f".
 * Finally, return false.
 *
 * Example 2:
 *
 * Input: expression = "|(f,f,f,t)"
 * Output: true
 * Explanation: The evaluation of (false OR false OR false OR true) is true.
 *
 * Example 3:
 *
 * Input: expression = "!(&(f,t))"
 * Output: true
 * Explanation:
 * First, evaluate &(f,t) --> (false AND true) --> false --> f. The expression is now "!(f)".
 * Then, evaluate !(f) --> NOT false --> true. We return true.
 *
 * Constraints:
 *
 * - 1 <= expression.length <= 2 * 10^4
 *
 * - expression[i] is one following characters: '(', ')', '&', '|', '!', 't', 'f', and ','.
 */
public class Solution1106_ParsingABooleanExpression_Approach2 {

    int index = 0;

    public boolean parseBoolExpr(String expression) {
        return evaluate(expression);
    }

    // Recursively parse and evaluate the boolean expression
    private boolean evaluate(String expr) {
        char currChar = expr.charAt(index++);

        // Base cases: true ('t') or false ('f')
        if (currChar == 't') return true;
        if (currChar == 'f') return false;

        // Handle NOT operation '!(...)'
        if (currChar == '!') {
            index++; // Skip '('
            boolean result = !evaluate(expr);
            index++; // Skip ')'
            return result;
        }

        // Handle AND '&(...)' and OR '|(...)'
        List<Boolean> values = new ArrayList<>();
        index++; // Skip '('
        while (expr.charAt(index) != ')') {
            if (expr.charAt(index) != ',') {
                values.add(evaluate(expr)); // Collect results of subexpressions
            } else {
                index++; // Skip commas
            }
        }
        index++; // Skip ')'

        // Manual AND operation: returns false if any value is false
        if (currChar == '&') {
            for (Boolean v : values) {
                if (!v) return false;
            }
            return true;
        }

        // Manual OR operation: returns true if any value is true
        if (currChar == '|') {
            for (Boolean v : values) {
                if (v) return true;
            }
            return false;
        }

        return false; // This point should never be reached
    }
}
