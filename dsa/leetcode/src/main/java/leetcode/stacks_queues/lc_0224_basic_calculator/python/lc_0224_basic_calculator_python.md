[← Back to Stacks & Queues](../../README.md)

# 🧩 #224 — Basic Calculator (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0224_BasicCalculator_test.py`](../../../../../../test/python/stacks_queues/lc_0224_basic_calculator/Solution0224_BasicCalculator_test.py)

### 🐍 Python 1: ✅✅Beats 100%🔥C++🔥Python|| 🚀🚀Super Simple and Efficient Solution🚀🚀||🔥Python🔥C++✅✅ — [`Solution0224_BasicCalculator.py`](./Solution0224_BasicCalculator.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/basic-calculator/solutions/6366727/)_

```python
class Solution0224_BasicCalculator:
  def calculate(self, s: str) -> int:
    ans = 0
    num = 0
    sign = 1
    stack = [sign] 
    for c in s:
      if c.isdigit():
        num = num * 10 + int(c)
      elif c == '(':
        stack.append(sign)
      elif c == ')':
        stack.pop()
      elif c == '+' or c == '-':
        ans += sign * num
        sign = (1 if c == '+' else -1) * stack[-1]
        num = 0
    return ans + sign * num
```
