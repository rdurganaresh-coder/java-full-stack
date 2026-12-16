[← Back to Stacks & Queues](../../README.md)

# 🧩 #402 — Remove K Digits (Python)

## 📖 Problem Statement

Given string num representing a non-negative integer `num`, and an integer `k`, return _the smallest possible integer after removing_ `k` _digits from_ `num`.

**Example 1:**
    
    
    **Input:** num = "1432219", k = 3
    **Output:** "1219"
    **Explanation:** Remove the three digits 4, 3, and 2 to form the new number 1219 which is the smallest.
    

**Example 2:**
    
    
    **Input:** num = "10200", k = 1
    **Output:** "200"
    **Explanation:** Remove the leading 1 and the number is 200. Note that the output must not contain leading zeroes.
    

**Example 3:**
    
    
    **Input:** num = "10", k = 2
    **Output:** "0"
    **Explanation:** Remove all the digits from the number and it is left with nothing which is 0.
    

**Constraints:**

  * `1 <= k <= num.length <= 10^5`
  * `num` consists of only digits.
  * `num` does not have any leading zeros except for the zero itself.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0402_RemoveKDigits_test.py`](../../../../../../test/python/stacks_queues/lc_0402_remove_k_digits/Solution0402_RemoveKDigits_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0402_RemoveKDigits.py`](./Solution0402_RemoveKDigits.py)

```python
class Solution0402_RemoveKDigits:
    def removeKdigits(self, num: str, k: int) -> str:
        stack = []
        for i in num:
            while stack and stack[-1] > i and k > 0:
                k -= 1
                stack.pop()
            if stack or i is not "0":
                stack.append(i)
        if k:
            stack = stack[:-k]
        return ''.join(stack) or '0'
```
