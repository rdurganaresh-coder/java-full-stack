package leetcode.stacks_queues.lc_1106_parsing_a_boolean_expression.java;

// Problem: Parsing A Boolean Expression
// Approach 3/3: Official Editorial #3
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
public class Solution1106_ParsingABooleanExpression_Approach3 {

    public boolean parseBoolExpr(String expression) {
        Stack<Character> st = new Stack<>();

        // Traverse the entire expression
        for (char currChar : expression.toCharArray()) {
            if (currChar == ')') {
                ArrayList<Character> values = new ArrayList<>();

                // Gather all values inside the parentheses
                while (st.peek() != '(') {
                    values.add(st.pop());
                }
                st.pop(); // Remove '('
                char op = st.pop(); // Remove the operator

                // Evaluate the subexpression and push the result back
                char result = evaluateSubExpr(op, values);
                st.push(result);
            } else if (currChar != ',') {
                st.push(currChar); // Push non-comma characters into the stack
            }
        }

        // Final result is on the top of the stack
        return st.peek() == 't';
    }

    // Evaluates a subexpression based on the operator and list of values
    private char evaluateSubExpr(char op, ArrayList<Character> values) {
        if (op == '!') return values.get(0) == 't' ? 'f' : 't';

        // AND: return 'f' if any value is 'f', otherwise return 't'
        if (op == '&') {
            for (char value : values) {
                if (value == 'f') return 'f';
            }
            return 't';
        }

        // OR: return 't' if any value is 't', otherwise return 'f'
        if (op == '|') {
            for (char value : values) {
                if (value == 't') return 't';
            }
            return 'f';
        }

        return 'f'; // This point should never be reached
    }
}
