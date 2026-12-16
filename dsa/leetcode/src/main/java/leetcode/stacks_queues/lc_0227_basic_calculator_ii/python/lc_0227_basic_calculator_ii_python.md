[← Back to Stacks & Queues](../../README.md)

# 🧩 #227 — Basic Calculator II (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0227_BasicCalculatorIi_test.py`](../../../../../../test/python/stacks_queues/lc_0227_basic_calculator_ii/Solution0227_BasicCalculatorIi_test.py)

### 🐍 Python 1: A Simple Solution | Single Pass  — [`Solution0227_BasicCalculatorIi.py`](./Solution0227_BasicCalculatorIi.py)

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

```python
#If this solution helped you consider giving it an upvote
class Solution0227_BasicCalculatorIi:
    def calculate(self, s: str) -> int:
        stack = []
        n = 0
        op = '+'
        s += '+'

        for c in s:
            if c == ' ':
                continue

            if c.isdigit():
                n = n * 10 + int(c)
                continue

            if op == '+':
                stack.append(n)
            elif op == '-':
                stack.append(-n)
            elif op == '*':
                stack.append(stack.pop() * n)
            elif op == '/':
                stack.append(int(stack.pop() / n))

            op = c
            n = 0

        return sum(stack)
```
