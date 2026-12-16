package leetcode.stacks_queues.lc_0736_parse_lisp_expression.java;

// Problem: Parse Lisp Expression
// Approach 1/2: java || simple solution 100% Beats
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
public class Solution0736_ParseLispExpression_Approach1 {
    class D {
      int[] queue = new int[4];
      int left = 0;
      int right = -1;
      int sz = 0;
      int mn = 4;

      public int peekFirst() {
        return queue[left];
      }

      public void addFirst(int varValue) {
        left = (left - 1 + mn) % mn;
        queue[left] = varValue;
        if (sz == 0)
          right = left;
        sz++;
      }

      public void removeFirst() {
        left = (left + 1) % mn;
        sz--;
      }
    }

    private String expr;
    private int ix;
    private HashMap<String, D> env;

    public String takeAtom() {
      int endIx = ix;
      for (; expr.charAt(endIx) > ')'; endIx++)
        ;

      String var = expr.substring(ix, endIx);
      ix = endIx;
      return var;
    }

    public int evalNextExpr() {
      char firstChar = expr.charAt(ix);
      while (firstChar == ' ') {
        firstChar = expr.charAt(++ix);
      }
      if (firstChar >= 'a')
        return env.get(takeAtom()).peekFirst();
      else if (firstChar >= '-')
        return Integer.valueOf(takeAtom());

      int returnValue = 0;
      // Here, we know that the leading char must be '('
      char opChar = expr.charAt(ix + 1);
      // move this to the first entry after the head (Or the space, in the case of
      // mult, but we handle leading space so it's okay)
      ix += 5;
      if (opChar == 'l') {
        List<String> setVars = new ArrayList<>();

        boolean valueKnown = false;
        while ('a' <= expr.charAt(ix)) {
          String varName = takeAtom();
          // Handle the tricky case where we have something like (let x 3 x)
          if (expr.charAt(ix) == ')') {
            returnValue = env.get(varName).peekFirst();
            valueKnown = true;
            break;
          }

          // otherwise, we have our varname and need to find the value assigned to it
          int varValue = evalNextExpr();

          D varStore = env.get(varName);
          if (varStore == null) {
            varStore = new D();
            env.put(varName, varStore);
          }
          varStore.addFirst(varValue);

          setVars.add(varName);
          ix++;
        }

        if (!valueKnown) {
          returnValue = evalNextExpr();
        }

        for (String var : setVars) {
          env.get(var).removeFirst();
        }

      } else {
        int left = evalNextExpr();
        int right = evalNextExpr();
        returnValue = switch (opChar) {
          case 'a' -> left + right;
          case 'm' -> left * right;
          default -> returnValue;
        };
      }

      ix++;
      return returnValue;
    }

    public int evaluate(String expression) {
      this.expr = expression;
      this.ix = 0;
      this.env = new HashMap<>();

      return evalNextExpr();
    }
  }
