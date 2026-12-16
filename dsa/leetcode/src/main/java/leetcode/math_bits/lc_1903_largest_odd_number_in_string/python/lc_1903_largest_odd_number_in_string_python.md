[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1903 — Largest Odd Number in String (Python)

## 📖 Problem Statement

You are given a string `num`, representing a large integer. Return _the**largest-valued odd** integer (as a string) that is a **non-empty substring** of _`num` _, or an empty string_`""`_if no odd integer exists_.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** num = "52"
    **Output:** "5"
    **Explanation:** The only non-empty substrings are "5", "2", and "52". "5" is the only odd number.
    

**Example 2:**
    
    
    **Input:** num = "4206"
    **Output:** ""
    **Explanation:** There are no odd numbers in "4206".
    

**Example 3:**
    
    
    **Input:** num = "35427"
    **Output:** "35427"
    **Explanation:** "35427" is already an odd number.
    

**Constraints:**

  * `1 <= num.length <= 10^5`
  * `num` only consists of digits and does not contain any leading zeros.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1903_LargestOddNumberInString_test.py`](../../../../../../test/python/math_bits/lc_1903_largest_odd_number_in_string/Solution1903_LargestOddNumberInString_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1903_LargestOddNumberInString.py`](./Solution1903_LargestOddNumberInString.py)

```python
class Solution1903_LargestOddNumberInString:
    def largestOddNumber(self, num: str) -> str:
        for i in range(len(num) - 1, -1, -1):
            if int(num[i]) % 2 != 0:
                return num[:i + 1]

        return ""
```
