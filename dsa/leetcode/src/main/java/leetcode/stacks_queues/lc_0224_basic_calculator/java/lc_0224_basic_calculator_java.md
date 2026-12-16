<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #224 — Basic Calculator

### *Stacks & Queues · Math, String, Stack, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#224** | 🔴 Hard | Math, String, Stack, Recursion | [`Solution0224_BasicCalculator.java`](./Solution0224_BasicCalculator.java) | [Open Problem](https://leetcode.com/problems/basic-calculator/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` representing a valid expression, implement a basic calculator to evaluate it, and return _the result of the evaluation_.

**Note:** You are **not** allowed to use any built-in function which evaluates strings as mathematical expressions, such as `eval()`.

**Example 1:**
    
    
    **Input:** s = "1 + 1"
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** s = " 2-1 + 2 "
    **Output:** 3
    

**Example 3:**
    
    
    **Input:** s = "(1+(4+5+2)-3)+(6+8)"
    **Output:** 23
    

**Constraints:**

  * `1 <= s.length <= 3 * 10^5`
  * `s` consists of digits, `'+'`, `'-'`, `'('`, `')'`, and `' '`.
  * `s` represents a valid expression.
  * `'+'` is **not** used as a unary operation (i.e., `"+1"` and `"+(2 + 3)"` is invalid).
  * `'-'` could be used as a unary operation (i.e., `"-1"` and `"-(2 + 3)"` is valid).
  * There will be no two consecutive operators in the input.
  * Every number and running calculation will fit in a signed 32-bit integer.

---

## ☕ Java Solutions

### 💡 Approach 1: Most Optimal | Beats 100% | ALL Languages | Stack | FAANG Interview | You won't regret Babygirl! — [`Solution0224_BasicCalculator.java`](./Solution0224_BasicCalculator.java)

#### 📝 Explanation

---

**Problem Statement**

You are given a string `s` containing:

* Non-negative integers
* `+` and `-` operators
* Parentheses `(` and `)`
* Spaces

You must evaluate the expression and return the result.

**Constraints**

* No `*` or `/`
* No built-in eval
* Nested parentheses are allowed

---

**Example**

**Example 1**

**Example 2**

**Example 3**

---

**Core Idea**

There are only two operators: `+` and `-`.

That simplifies everything.

The only real complication is **parentheses**.

So the problem becomes:

> How do we pause evaluation when we see `(` and resume correctly at `)`?

Answer:
Use a **stack** to save previous state.

---

**Key Variables in the Solution**

Let’s understand each clearly.

---

**`curr`**

Used to build multi-digit numbers.

Example:

We compute:

Using:

---

**`sign`**

Stores whether the current number is positive or negative.

* `+` → sign = 1
* `-` → sign = -1

---

**`res`**

Stores the running total for the current expression level.

---

**`stack`**

Used to remember:

* Previous result before `(`
* Previous sign before `(`

This allows nested evaluation.

---

**Step-by-Step Logic**

We process the string character by character.

---

**Case 1: Digit**

We build the number.

---

**Case 2: Plus operator**

What happens:

1. Add current number to result
2. Reset sign
3. Reset curr

---

**Case 3: Minus operator**

Same logic as plus, but sign becomes negative.

---

**Case 4: Opening Parenthesis `(`**

This is the most important part.

What this does:

Before entering parentheses:

* Save current result
* Save current sign

Then reset everything for inner expression.

We are effectively starting a new calculation.

---

**Case 5: Closing Parenthesis `)`**

Let’s break this carefully.

1. Finish inner calculation
2. Multiply by the sign before `(`
3. Add previous result

This reconstructs the full expression.

---

**Final Step**

After the loop finishes:

This handles the last number.

---

**Full Code**

---

**Dry Run (Critical for Understanding)**

**Input**

We evaluate inside parentheses first.

Stack stores:

* Outer result
* Outer sign

Each time `)` appears:

* Inner result gets multiplied by saved sign
* Then added to previous result

Final result:

---

**Time Complexity**

We scan the string once.

---

**Space Complexity**

Stack stores at most:

* One result and one sign per parenthesis level

Worst case:

---

**Why This Solution Is Optimal**

* Single pass
* No recursion
* Handles nested parentheses
* Handles multi-digit numbers
* Handles leading negative

This is the canonical approach expected in interviews.

---

**Interview One-Liner**

> “I use a stack to store the previous result and sign whenever I encounter a parenthesis, and evaluate the expression in one pass.”

---

_Explanation source: [original post](https://leetcode.com/problems/basic-calculator/solutions/7576826/)_

```java
import java.util.*;

public class Solution0224_BasicCalculator {
    public int calculate(String s) {

        Stack<Integer> stack = new Stack<>();

        int res = 0;
        int curr = 0;
        int sign = 1;

        for (char c : s.toCharArray()) {

            if (Character.isDigit(c)) {
                curr = curr * 10 + (c - '0');
            } 
            else if (c == '+') {
                res += curr * sign;
                sign = 1;
                curr = 0;
            } 
            else if (c == '-') {
                res += curr * sign;
                sign = -1;
                curr = 0;
            } 
            else if (c == '(') {
                stack.push(res);
                stack.push(sign);
                res = 0;
                sign = 1;
                curr = 0;
            } 
            else if (c == ')') {
                res += curr * sign;
                curr = 0;
                res *= stack.pop();
                res += stack.pop();
            }
        }

        res += sign * curr;
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0224_BasicCalculatorTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0224_basic_calculator/java/Solution0224_BasicCalculatorTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
