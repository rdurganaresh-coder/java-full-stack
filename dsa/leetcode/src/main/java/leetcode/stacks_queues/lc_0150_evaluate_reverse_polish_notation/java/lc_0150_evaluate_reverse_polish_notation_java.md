<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #150 — Evaluate Reverse Polish Notation

### *Stacks & Queues · Array, Math, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#150** | 🟡 Medium | Array, Math, Stack | [`Solution0150_EvaluateReversePolishNotation.java`](./Solution0150_EvaluateReversePolishNotation.java) | [Open Problem](https://leetcode.com/problems/evaluate-reverse-polish-notation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `tokens` that represents an arithmetic expression in a [Reverse Polish Notation](http://en.wikipedia.org/wiki/Reverse_Polish_notation).

Evaluate the expression. Return _an integer that represents the value of the expression_.

**Note** that:

  * The valid operators are `'+'`, `'-'`, `'*'`, and `'/'`.
  * Each operand may be an integer or another expression.
  * The division between two integers always **truncates toward zero**.
  * There will not be any division by zero.
  * The input represents a valid arithmetic expression in a reverse polish notation.
  * The answer and all the intermediate calculations can be represented in a **32-bit** integer.



**Example 1:**
    
    
    **Input:** tokens = ["2","1","+","3","*"]
    **Output:** 9
    **Explanation:** ((2 + 1) * 3) = 9
    

**Example 2:**
    
    
    **Input:** tokens = ["4","13","5","/","+"]
    **Output:** 6
    **Explanation:** (4 + (13 / 5)) = 6
    

**Example 3:**
    
    
    **Input:** tokens = ["10","6","9","3","+","-11","*","/","*","17","+","5","+"]
    **Output:** 22
    **Explanation:** ((10 * (6 / ((9 + 3) * -11))) + 17) + 5
    = ((10 * (6 / (12 * -11))) + 17) + 5
    = ((10 * (6 / -132)) + 17) + 5
    = ((10 * 0) + 17) + 5
    = (0 + 17) + 5
    = 17 + 5
    = 22
    

**Constraints:**

  * `1 <= tokens.length <= 10^4`
  * `tokens[i]` is either an operator: `"+"`, `"-"`, `"*"`, or `"/"`, or an integer in the range `[-200, 200]`.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0150_EvaluateReversePolishNotation.java`](./Solution0150_EvaluateReversePolishNotation.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Hi everyone.
The Reverse Polish Notation is a stack of operations, thus, I decided to use java.util.Stack to solve this problem. As you can see, I add every token as an integer in the stack, unless it's an operation. In that case, I pop two elements from the stack and then save the result back to it. After all operations are done through, the remaining element in the stack will be the result.
Any comments or improvements are welcome.

Cheers.

    import java.util.Stack;

    public class Solution {
        public int evalRPN(String[] tokens) {
            int a,b;
    \t\tStack<Integer> S = new Stack<Integer>();
    \t\tfor (String s : tokens) {
    \t\t\tif(s.equals("+")) {
    \t\t\t\tS.add(S.pop()+S.pop());
    \t\t\t}
    \t\t\telse if(s.equals("/")) {
    \t\t\t\tb = S.pop();
    \t\t\t\ta = S.pop();
    \t\t\t\tS.add(a / b);
    \t\t\t}
    \t\t\telse if(s.equals("*")) {
    \t\t\t\tS.add(S.pop() * S.pop());
    \t\t\t}
    \t\t\telse if(s.equals("-")) {
    \t\t\t\tb = S.pop();
    \t\t\t\ta = S.pop();
    \t\t\t\tS.add(a - b);
    \t\t\t}
    \t\t\telse {
    \t\t\t\tS.add(Integer.parseInt(s));
    \t\t\t}
    \t\t}\t
    \t\treturn S.pop();
    \t}
    }

_Explanation source: [original post](https://leetcode.com/problems/evaluate-reverse-polish-notation/solutions/47430/)_

```java
import java.util.*;

public class Solution0150_EvaluateReversePolishNotation {

    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for (String token : tokens) {
            if (token.equals("+")) {
                stack.add(stack.pop() + stack.pop());
            } else if (token.equals("-")) {
                int a = stack.pop();
                int b = stack.pop();
                stack.add(b - a);
            } else if (token.equals("*")) {
                stack.add(stack.pop() * stack.pop());
            } else if (token.equals("/")) {
                int a = stack.pop();
                int b = stack.pop();
                stack.add(b / a);
            } else {
                stack.add(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0150_EvaluateReversePolishNotationTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0150_evaluate_reverse_polish_notation/java/Solution0150_EvaluateReversePolishNotationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
