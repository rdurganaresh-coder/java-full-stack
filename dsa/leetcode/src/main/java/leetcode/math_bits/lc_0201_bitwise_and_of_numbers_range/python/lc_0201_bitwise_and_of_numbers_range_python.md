[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #201 — Bitwise AND of Numbers Range (Python)

## 📖 Problem Statement

Given two integers `left` and `right` that represent the range `[left, right]`, return _the bitwise AND of all numbers in this range, inclusive_.

**Example 1:**
    
    
    **Input:** left = 5, right = 7
    **Output:** 4
    

**Example 2:**
    
    
    **Input:** left = 0, right = 0
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** left = 1, right = 2147483647
    **Output:** 0
    

**Constraints:**

  * `0 <= left <= right <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0201_BitwiseAndOfNumbersRange_test.py`](../../../../../../test/python/math_bits/lc_0201_bitwise_and_of_numbers_range/Solution0201_BitwiseAndOfNumbersRange_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0201_BitwiseAndOfNumbersRange.py`](./Solution0201_BitwiseAndOfNumbersRange.py)

```python
# check difference at each bit (cannot be more than left - right)
class Solution0201_BitwiseAndOfNumbersRange:
    def rangeBitwiseAnd(self, left: int, right: int) -> int:
        res = 0

        for i in range(32):
            bit = (left >> i) & 1
            if not bit:
                continue
            
            remain = left % (1 << (i + 1))
            diff = (1 << (i + 1)) - remain
            if right - left < diff:
                res = res | (1 << i)
        return res

# find the longest matching prefix of set bits between left and right
class Solution0201_BitwiseAndOfNumbersRange:
    def rangeBitwiseAnd(self, left: int, right: int) -> int:
        i = 0
        while left != right:
            left = left >> 1
            right = right >> 1
            i += 1
        return left << i
```
