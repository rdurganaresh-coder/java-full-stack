<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #736 — Parse Lisp Expression

### *Stacks & Queues · Hash Table, String, Stack, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#736** | 🔴 Hard | Hash Table, String, Stack, Recursion | [`Solution0736_ParseLispExpression_Approach1.java`](./Solution0736_ParseLispExpression_Approach1.java) · [`Solution0736_ParseLispExpression_Approach2.java`](./Solution0736_ParseLispExpression_Approach2.java) | [Open Problem](https://leetcode.com/problems/parse-lisp-expression/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string expression representing a Lisp-like expression to return the integer value of.

The syntax for these expressions is given as follows.

  * An expression is either an integer, let expression, add expression, mult expression, or an assigned variable. Expressions always evaluate to a single integer.
  * (An integer could be positive or negative.)
  * A let expression takes the form `"(let v_1 e_1 v_2 e_2 ... v_n e_n expr)"`, where let is always the string `"let"`, then there are one or more pairs of alternating variables and expressions, meaning that the first variable `v_1` is assigned the value of the expression `e_1`, the second variable `v_2` is assigned the value of the expression `e_2`, and so on sequentially; and then the value of this let expression is the value of the expression `expr`.
  * An add expression takes the form `"(add e_1 e_2)"` where add is always the string `"add"`, there are always two expressions `e_1`, `e_2` and the result is the addition of the evaluation of `e_1` and the evaluation of `e_2`.
  * A mult expression takes the form `"(mult e_1 e_2)"` where mult is always the string `"mult"`, there are always two expressions `e_1`, `e_2` and the result is the multiplication of the evaluation of e1 and the evaluation of e2.
  * For this question, we will use a smaller subset of variable names. A variable starts with a lowercase letter, then zero or more lowercase letters or digits. Additionally, for your convenience, the names `"add"`, `"let"`, and `"mult"` are protected and will never be used as variable names.
  * Finally, there is the concept of scope. When an expression of a variable name is evaluated, within the context of that evaluation, the innermost scope (in terms of parentheses) is checked first for the value of that variable, and then outer scopes are checked sequentially. It is guaranteed that every expression is legal. Please see the examples for more details on the scope.



**Example 1:**
    
    
    **Input:** expression = "(let x 2 (mult x (let x 3 y 4 (add x y))))"
    **Output:** 14
    **Explanation:** In the expression (add x y), when checking for the value of the variable x,
    we check from the innermost scope to the outermost in the context of the variable we are trying to evaluate.
    Since x = 3 is found first, the value of x is 3.
    

**Example 2:**
    
    
    **Input:** expression = "(let x 3 x 2 x)"
    **Output:** 2
    **Explanation:** Assignment in let statements is processed sequentially.
    

**Example 3:**
    
    
    **Input:** expression = "(let x 1 y 2 x (add x y) (add x y))"
    **Output:** 5
    **Explanation:** The first (add x y) evaluates as 3, and is assigned to x.
    The second (add x y) evaluates as 3+2 = 5.
    

**Constraints:**

  * `1 <= expression.length <= 2000`
  * There are no leading or trailing spaces in `expression`.
  * All tokens are separated by a single space in `expression`.
  * The answer and all intermediate calculations of that answer are guaranteed to fit in a **32-bit** integer.
  * The expression is guaranteed to be legal and evaluate to an integer.

---

## ☕ Java Solutions

### 💡 Approach 1: java || simple solution 100% Beats — [`Solution0736_ParseLispExpression_Approach1.java`](./Solution0736_ParseLispExpression_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/parse-lisp-expression/solutions/8231847/)_

```java
import java.util.*;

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
```

### 💡 Approach 2: 💡 Elegant Recursive Parser with Scoped Variable Management | 5ms | Beats 70%+  — [`Solution0736_ParseLispExpression_Approach2.java`](./Solution0736_ParseLispExpression_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

To evaluate a LISP-like expression with nested operations, variables, and scopes, we need a parser that can both tokenize the input and evaluate it recursively. Each `let` expression can introduce new variables with scoped lifetimes, so we also need a way to handle variable scoping—much like maintaining a stack of symbol tables.

The recursive nature of the language makes recursion a natural fit. We tokenize the input into manageable pieces and then recursively evaluate each token based on its type (`let`, `add`, `mult`, number, or variable).

**Approach**

<!-- Describe your approach to solving the problem. -->

1. **Tokenization**: We iterate through the input string character by character, building up tokens and pushing them into a queue. Tokens include operators, variables, parentheses, and literals.

2. **Evaluation**: We recursively evaluate the tokens using a helper function `evaluateExpression`.

   - For each `let` expression, we create a new scope (a new map), store variables in that scope, and push it onto a stack of maps.
   - For `add` and `mult`, we recursively compute the values of the operands.
   - For variables, we resolve their values by looking them up from the most recent scope backward.

3. **Scope Management**: We use a stack (`Deque<Map<String, Integer>>`) to manage variable scopes. Each `let` pushes a new scope, and once it ends, we pop it.

4. **Variable Lookup**: When evaluating a variable, we search from the most recent scope down the stack until we find its value.

This strategy ensures that each variable is correctly resolved according to its most relevant scope and that nested expressions are properly handled.

**Complexity**

- Time complexity:
  $$O(N \cdot D)$$
  where **N** is the length of the expression and **D** is the maximum nesting depth (number of scopes).

- Space complexity:
  $$O(N + D)$$
  due to token storage and the stack of scopes.

_Explanation source: [original post](https://leetcode.com/problems/parse-lisp-expression/solutions/7035211/)_

```java
import java.util.*;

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
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0736_ParseLispExpression_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0736_parse_lisp_expression/java/Solution0736_ParseLispExpression_Approach1Test.java)
- [`Solution0736_ParseLispExpression_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0736_parse_lisp_expression/java/Solution0736_ParseLispExpression_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
