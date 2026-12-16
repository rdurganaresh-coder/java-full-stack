<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1106 — Parsing A Boolean Expression

### *Stacks & Queues · String, Stack, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1106** | 🔴 Hard | String, Stack, Recursion | [`Solution1106_ParsingABooleanExpression_Approach1.java`](./Solution1106_ParsingABooleanExpression_Approach1.java) · [`Solution1106_ParsingABooleanExpression_Approach2.java`](./Solution1106_ParsingABooleanExpression_Approach2.java) · [`Solution1106_ParsingABooleanExpression_Approach3.java`](./Solution1106_ParsingABooleanExpression_Approach3.java) | [Open Problem](https://leetcode.com/problems/parsing-a-boolean-expression/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **boolean expression** is an expression that evaluates to either `true` or `false`. It can be in one of the following shapes:

  * `'t'` that evaluates to `true`.
  * `'f'` that evaluates to `false`.
  * `'!(subExpr)'` that evaluates to **the logical NOT** of the inner expression `subExpr`.
  * `'&(subExpr_1, subExpr_2, ..., subExpr_n)'` that evaluates to **the logical AND** of the inner expressions `subExpr_1, subExpr_2, ..., subExpr_n` where `n >= 1`.
  * `'|(subExpr_1, subExpr_2, ..., subExpr_n)'` that evaluates to **the logical OR** of the inner expressions `subExpr_1, subExpr_2, ..., subExpr_n` where `n >= 1`.



Given a string `expression` that represents a **boolean expression** , return _the evaluation of that expression_.

It is **guaranteed** that the given expression is valid and follows the given rules.

**Example 1:**
    
    
    **Input:** expression = "&(|(f))"
    **Output:** false
    **Explanation:** 
    First, evaluate |(f) --> f. The expression is now "&(f)".
    Then, evaluate &(f) --> f. The expression is now "f".
    Finally, return false.
    

**Example 2:**
    
    
    **Input:** expression = "|(f,f,f,t)"
    **Output:** true
    **Explanation:** The evaluation of (false OR false OR false OR true) is true.
    

**Example 3:**
    
    
    **Input:** expression = "!(&(f,t))"
    **Output:** true
    **Explanation:** 
    First, evaluate &(f,t) --> (false AND true) --> false --> f. The expression is now "!(f)".
    Then, evaluate !(f) --> NOT false --> true. We return true.
    

**Constraints:**

  * `1 <= expression.length <= 2 * 10^4`
  * expression[i] is one following characters: `'('`, `')'`, `'&'`, `'|'`, `'!'`, `'t'`, `'f'`, and `','`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1106_ParsingABooleanExpression_Approach1.java`](./Solution1106_ParsingABooleanExpression_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Fundamentally, we want to use `stack`, but instead of adding every char to `stack`, we focus on the elements that matter (`operators`, `boolean values`, and `parantheses`) while ignoring commas (since they don\'t affect the outcome).

We still push `operators` and `boolean values` onto the stack as we process the expression, but when we encounter a `closing parenthesis`, we immediately evaluate the subexpression by popping values from the stack.

The key improvement is that we can stop early if the result becomes clear. For example, with the `&` operator, if we find an `f` while popping values, we know the subexpression result is `f` and can stop without checking further. Similarly, for the `|` operator, finding a `t` allows us to stop early.

**Example**

`&(t,|(f,t))`
We push `&` and `t`, then `|`, followed by `f` and `t`.
When popping values for the `|` subexpression, we know the result is `t` as soon as we find one `t`.
We push `t` back onto the stack and continue with the `&` operator, which evaluates to `t` since both values are true.

**Approach**

- Initialize stack for operators & boolean values
- Traverse through `expression`:
    - If char is comma, or an open parenthesis, skip
    - If char is bool, or an operator, push to stack
    - If char is a closing parenthesis:
        - Initialize two boolean flags to track presence of true & false within the parentheses
        - Process values in parentheses:
            - While the top of stack is not an operator:
                - Pop from stack and check:
                    - If `t`: hasTrue
                    - If `f`: hasFalse
        - Pop operator from stack
        - Evaluate subexpression based on the operator:
            - If `!`, push `f` if `hasTrue`. Otherwise, push `t`.
            - If `&`, push `f` if `hasFalse`. Otherwise, push `t`.
            - If `|`, push `t` if `hasTrue` is true. Otherwise, push `f`.
- The final result will be at the top of the stack
**Complexity**

- Time complexity: $$O(N)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(N)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/parsing-a-boolean-expression/solutions/5939345/)_

```java
import java.util.*;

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
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1106_ParsingABooleanExpression_Approach2.java`](./Solution1106_ParsingABooleanExpression_Approach2.java)

```java
import java.util.*;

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
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1106_ParsingABooleanExpression_Approach3.java`](./Solution1106_ParsingABooleanExpression_Approach3.java)

```java
import java.util.*;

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
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1106_ParsingABooleanExpression_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1106_parsing_a_boolean_expression/java/Solution1106_ParsingABooleanExpression_Approach1Test.java)
- [`Solution1106_ParsingABooleanExpression_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1106_parsing_a_boolean_expression/java/Solution1106_ParsingABooleanExpression_Approach2Test.java)
- [`Solution1106_ParsingABooleanExpression_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1106_parsing_a_boolean_expression/java/Solution1106_ParsingABooleanExpression_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
