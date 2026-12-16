<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #227 — Basic Calculator II

### *Stacks & Queues · Math, String, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#227** | 🟡 Medium | Math, String, Stack | [`Solution0227_BasicCalculatorIi_Approach1.java`](./Solution0227_BasicCalculatorIi_Approach1.java) · [`Solution0227_BasicCalculatorIi_Approach2.java`](./Solution0227_BasicCalculatorIi_Approach2.java) · [`Solution0227_BasicCalculatorIi_Approach3.java`](./Solution0227_BasicCalculatorIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/basic-calculator-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` which represents an expression, _evaluate this expression and return its value_. 

The integer division should truncate toward zero.

You may assume that the given expression is always valid. All intermediate results will be in the range of `[-2^31, 2^31 - 1]`.

**Note:** You are not allowed to use any built-in function which evaluates strings as mathematical expressions, such as `eval()`.

**Example 1:**
    
    
    **Input:** s = "3+2*2"
    **Output:** 7
    

**Example 2:**
    
    
    **Input:** s = " 3/2 "
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** s = " 3+5 / 2 "
    **Output:** 5
    

**Constraints:**

  * `1 <= s.length <= 3 * 10^5`
  * `s` consists of integers and operators `('+', '-', '*', '/')` separated by some number of spaces.
  * `s` represents a valid expression.
  * All the integers in the expression are non-negative integers in the range `[0, 2^31 - 1]`.
  * The answer is **guaranteed** to fit in a **32-bit integer**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0227_BasicCalculatorIi_Approach1.java`](./Solution0227_BasicCalculatorIi_Approach1.java)

```java
import java.util.*;

public class Solution0227_BasicCalculatorIi_Approach1 {
    public int calculate(String s) {

        if (s == null || s.isEmpty()) return 0;
        int len = s.length();
        Stack<Integer> stack = new Stack<Integer>();
        int currentNumber = 0;
        char operation = '+';
        for (int i = 0; i < len; i++) {
            char currentChar = s.charAt(i);
            if (Character.isDigit(currentChar)) {
                currentNumber = (currentNumber * 10) + (currentChar - '0');
            }
            if (!Character.isDigit(currentChar) && !Character.isWhitespace(currentChar) || i == len - 1) {
                if (operation == '-') {
                    stack.push(-currentNumber);
                }
                else if (operation == '+') {
                    stack.push(currentNumber);
                }
                else if (operation == '*') {
                    stack.push(stack.pop() * currentNumber);
                }
                else if (operation == '/') {
                    stack.push(stack.pop() / currentNumber);
                }
                operation = currentChar;
                currentNumber = 0;
            }
        }
        int result = 0;
        while (!stack.isEmpty()) {
            result += stack.pop();
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0227_BasicCalculatorIi_Approach2.java`](./Solution0227_BasicCalculatorIi_Approach2.java)

```java
import java.util.*;

public class Solution0227_BasicCalculatorIi_Approach2 {
    public int calculate(String s) {
        if (s == null || s.isEmpty()) return 0;
        int length = s.length();
        int currentNumber = 0, lastNumber = 0, result = 0;
        char operation = '+';
        for (int i = 0; i < length; i++) {
            char currentChar = s.charAt(i);
            if (Character.isDigit(currentChar)) {
                currentNumber = (currentNumber * 10) + (currentChar - '0');
            }
            if (!Character.isDigit(currentChar) && !Character.isWhitespace(currentChar) || i == length - 1) {
                if (operation == '+' || operation == '-') {
                    result += lastNumber;
                    lastNumber = (operation == '+') ? currentNumber : -currentNumber;
                } else if (operation == '*') {
                    lastNumber = lastNumber * currentNumber;
                } else if (operation == '/') {
                    lastNumber = lastNumber / currentNumber;
                }
                operation = currentChar;
                currentNumber = 0;
            }
        }
        result += lastNumber;
        return result;
    }
}
```

### 💡 Approach 3: A Simple Solution | Single Pass  — [`Solution0227_BasicCalculatorIi_Approach3.java`](./Solution0227_BasicCalculatorIi_Approach3.java)

#### 📝 Explanation

**Stack-Based Expression Evaluation (Single Pass)**

---
**Scroll to bottom for code**

___
**Intuition**

The main idea is to evaluate the expression in a **single pass** using a stack.

- Addition and subtraction can be delayed by pushing numbers into the stack.
- Multiplication and division must be calculated immediately because they have **higher precedence**.

Subtraction is handled by pushing **negative numbers** into the stack.
At the end, summing all values in the stack gives the final result.

---

**Approach**

1. Traverse the string and maintain:
   - `n` → current number being built
   - `op` → last seen operator (initialized as `'+'`)

2. If a digit is found, build the number:

3. When an operator (or the end of the string) is reached:
- `+` → push `n`
- `-` → push `-n`
- `*` → pop the top value, multiply with `n`, push the result
- `/` → pop the top value, divide by `n`, push the result

4. Update:
- `op = current operator`
- `n = 0`

5. Finally, sum all numbers remaining in the stack.

---

**Why `s += '+'` is added**

Appending `'+'` ensures the **last number gets processed**.

Example:

Expression:

Without the dummy operator, `2` would never be pushed into the stack.

After adding `'+'`:

Stack becomes:

Final result:

---

**Complexity**

**Time Complexity:** O(n)
We traverse the string once.

**Space Complexity:** O(n)
In the worst case, all numbers may be stored in the stack.

---

---

_Explanation source: [original post](https://leetcode.com/problems/basic-calculator-ii/solutions/7632696/)_

```java
import java.util.*;

//If this solution helped you consider giving it an upvote
public class Solution0227_BasicCalculatorIi_Approach3 {
    public int calculate(String s) {
        int res = 0, n = 0;
        Stack<Integer> st = new Stack<>();
        s += '+';
        char op = '+';
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);

            if(c == ' ') continue;

            if(Character.isDigit(c)){
                n = n * 10 + (c - '0');
                continue;
            }

            if(op == '+') st.push(n);
            else if(op == '-') st.push(-n);
            else if(op == '*') st.push(st.pop() * n);
            else if(op == '/') st.push(st.pop() / n);

            op = c;
            n = 0;
        }

        for(int i : st){
            res += i;
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0227_BasicCalculatorIi_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0227_basic_calculator_ii/java/Solution0227_BasicCalculatorIi_Approach1Test.java)
- [`Solution0227_BasicCalculatorIi_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0227_basic_calculator_ii/java/Solution0227_BasicCalculatorIi_Approach2Test.java)
- [`Solution0227_BasicCalculatorIi_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0227_basic_calculator_ii/java/Solution0227_BasicCalculatorIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
