package leetcode.stacks_queues.lc_1106_parsing_a_boolean_expression.java;

// Problem: Parsing A Boolean Expression
// Approach 1/3: Official Editorial #1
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
public class Solution1106_ParsingABooleanExpression_Approach1 {

    public boolean parseBoolExpr(String expression) {
        // Repeatedly simplify the expression by evaluating subexpressions
        while (expression.length() > 1) {
            int start = Math.max(
                expression.lastIndexOf('!'),
                Math.max(
                    expression.lastIndexOf('&'),
                    expression.lastIndexOf('|')
                )
            );
            int end = expression.indexOf(')', start);
            String subExpr = expression.substring(start, end + 1);
            char result = evaluateSubExpr(subExpr);
            expression = expression.substring(0, start) +
            result +
            expression.substring(end + 1);
        }
        return expression.charAt(0) == 't';
    }

    private char evaluateSubExpr(String subExpr) {
        // Extract the operator and the enclosed values
        char op = subExpr.charAt(0);
        String values = subExpr.substring(2, subExpr.length() - 1);
        // Apply logical operations based on the operator
        if (op == '!') return values.charAt(0) == 't' ? 'f' : 't';
        if (op == '&') return values.contains("f") ? 'f' : 't';
        if (op == '|') return values.contains("t") ? 't' : 'f';
        return 'f'; // This point should never be reached
    }
}
