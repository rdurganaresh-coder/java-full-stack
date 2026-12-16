package leetcode.stacks_queues.lc_0736_parse_lisp_expression.java;

// Problem: Parse Lisp Expression
// Approach 2/2: 💡 Elegant Recursive Parser with Scoped Variable Management | 5ms | Beats 70%+ 
// Source: https://leetcode.com/problems/parse-lisp-expression/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #736 - Parse Lisp Expression (Hard)
 *
 * You are given a string expression representing a Lisp-like expression to return the integer value of.
 *
 * The syntax for these expressions is given as follows.
 *
 * - An expression is either an integer, let expression, add expression, mult expression, or an assigned
 * variable. Expressions always evaluate to a single integer.
 *
 * - (An integer could be positive or negative.)
 *
 * - A let expression takes the form "(let v_1 e_1 v_2 e_2 ... v_n e_n expr)", where let is always the
 * string "let", then there are one or more pairs of alternating variables and expressions, meaning that the
 * first variable v_1 is assigned the value of the expression e_1, the second variable v_2 is assigned the
 * value of the expression e_2, and so on sequentially; and then the value of this let expression is the
 * value of the expression expr.
 *
 * - An add expression takes the form "(add e_1 e_2)" where add is always the string "add", there are always
 * two expressions e_1, e_2 and the result is the addition of the evaluation of e_1 and the evaluation of
 * e_2.
 *
 * - A mult expression takes the form "(mult e_1 e_2)" where mult is always the string "mult", there are
 * always two expressions e_1, e_2 and the result is the multiplication of the evaluation of e1 and the
 * evaluation of e2.
 *
 * - For this question, we will use a smaller subset of variable names. A variable starts with a lowercase
 * letter, then zero or more lowercase letters or digits. Additionally, for your convenience, the names
 * "add", "let", and "mult" are protected and will never be used as variable names.
 *
 * - Finally, there is the concept of scope. When an expression of a variable name is evaluated, within the
 * context of that evaluation, the innermost scope (in terms of parentheses) is checked first for the value
 * of that variable, and then outer scopes are checked sequentially. It is guaranteed that every expression
 * is legal. Please see the examples for more details on the scope.
 *
 * Example 1:
 *
 * Input: expression = "(let x 2 (mult x (let x 3 y 4 (add x y))))"
 * Output: 14
 * Explanation: In the expression (add x y), when checking for the value of the variable x,
 * we check from the innermost scope to the outermost in the context of the variable we are trying to evaluate.
 * Since x = 3 is found first, the value of x is 3.
 *
 * Example 2:
 *
 * Input: expression = "(let x 3 x 2 x)"
 * Output: 2
 * Explanation: Assignment in let statements is processed sequentially.
 *
 * Example 3:
 *
 * Input: expression = "(let x 1 y 2 x (add x y) (add x y))"
 * Output: 5
 * Explanation: The first (add x y) evaluates as 3, and is assigned to x.
 * The second (add x y) evaluates as 3+2 = 5.
 *
 * Constraints:
 *
 * - 1 <= expression.length <= 2000
 *
 * - There are no leading or trailing spaces in expression.
 *
 * - All tokens are separated by a single space in expression.
 *
 * - The answer and all intermediate calculations of that answer are guaranteed to fit in a 32-bit integer.
 *
 * - The expression is guaranteed to be legal and evaluate to an integer.
 */
public class Solution0736_ParseLispExpression_Approach2 {
    Deque<Map<String, Integer>> scopes = new ArrayDeque<>();
    Deque<String> tokens = new ArrayDeque<>();

    public int evaluate(String expression) {
        StringBuilder currentToken = new StringBuilder();

        // Tokenize the expression
        for (char ch : expression.toCharArray()) {
            if ((ch == ' ' || ch == ')') && currentToken.length() > 0) {
                tokens.offerLast(currentToken.toString());
                currentToken.setLength(0);
            }
            if (Character.isLetterOrDigit(ch) || ch == '-') {
                currentToken.append(ch);
            } else if (ch != ' ') {
                tokens.offerLast(String.valueOf(ch));
            }
        }

        return evaluateExpression(tokens.pollFirst());
    }

    private int evaluateExpression(String token) {
        if (token.charAt(0) == '(') {
            int result = evaluateExpression(tokens.pollFirst());
            tokens.pollFirst(); // Remove closing ')'
            return result;
        } else if (token.equals("let")) {
            Map<String, Integer> newScope = new HashMap<>();
            scopes.offerLast(newScope);
            int result = 0;

            String nextToken = tokens.peekFirst();
            while (nextToken.charAt(0) != ')') {
                nextToken = tokens.pollFirst();

                String lookahead = tokens.peekFirst();

                // If this is a variable assignment
                if (Character.isLetter(nextToken.charAt(0)) && lookahead.charAt(0) != ')') {
                    String valueToken = tokens.pollFirst();
                    int value = evaluateExpression(valueToken);
                    scopes.peekLast().put(nextToken, value);
                    result = value;
                }
                // If it's a variable to evaluate
                else if (Character.isLetter(nextToken.charAt(0)) && lookahead.charAt(0) == ')') {
                    result = resolveVariable(nextToken);
                }
                // If it's a value or nested expression
                else {
                    result = evaluateExpression(nextToken);
                }

                nextToken = tokens.peekFirst();
            }

            scopes.pollLast(); // Pop current scope
            return result;
        } else if (token.equals("add")) {
            return evaluateExpression(tokens.pollFirst()) + evaluateExpression(tokens.pollFirst());
        } else if (token.equals("mult")) {
            return evaluateExpression(tokens.pollFirst()) * evaluateExpression(tokens.pollFirst());
        } else if (Character.isDigit(token.charAt(0)) || token.charAt(0) == '-') {
            return Integer.parseInt(token); // Literal number
        } else {
            return resolveVariable(token); // Variable
        }
    }

    private int resolveVariable(String variable) {
        // Look for the variable from the innermost scope to the outermost
        Deque<Map<String, Integer>> temp = new ArrayDeque<>();
        int value = 0;

        while (!scopes.isEmpty()) {
            Map<String, Integer> currentScope = scopes.peekLast();
            if (currentScope.containsKey(variable)) {
                value = currentScope.get(variable);
                break;
            } else {
                temp.offerLast(scopes.pollLast());
            }
        }

        // Restore the scopes
        while (!temp.isEmpty()) {
            scopes.offerLast(temp.pollLast());
        }

        return value;
    }
}
