[← Back to Strings](../../README.md)

# 🧩 #1221 — Split a String in Balanced Strings (Python)

## 📖 Problem Statement

**Balanced** strings are those that have an equal quantity of `'L'` and `'R'` characters.

Given a **balanced** string `s`, split it into some number of substrings such that:

  * Each substring is balanced.



Return _the**maximum** number of balanced strings you can obtain._

**Example 1:**
    
    
    **Input:** s = "RLRRLLRLRL"
    **Output:** 4
    **Explanation:** s can be split into "RL", "RRLL", "RL", "RL", each substring contains same number of 'L' and 'R'.
    

**Example 2:**
    
    
    **Input:** s = "RLRRRLLRLL"
    **Output:** 2
    **Explanation:** s can be split into "RL", "RRRLLRLL", each substring contains same number of 'L' and 'R'.
    Note that s cannot be split into "RL", "RR", "RL", "LR", "LL", because the 2^nd and 5^th substrings are not balanced.

**Example 3:**
    
    
    **Input:** s = "LLLLRRRR"
    **Output:** 1
    **Explanation:** s can be split into "LLLLRRRR".
    

**Constraints:**

  * `2 <= s.length <= 1000`
  * `s[i]` is either `'L'` or `'R'`.
  * `s` is a **balanced** string.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1221_SplitAStringInBalancedStrings_test.py`](../../../../../../test/python/strings/lc_1221_split_a_string_in_balanced_strings/Solution1221_SplitAStringInBalancedStrings_test.py)

### 🐍 Python 1: Beats 100 % 🏆. C++ || python3. With explanation🔥 — [`Solution1221_SplitAStringInBalancedStrings.py`](./Solution1221_SplitAStringInBalancedStrings.py)

#### 📝 Explanation

**Approach**

1. Iterate through the string.
2. Count the no. of 'R' and no. of 'L'.
3. Increment result when no. of 'R' and no. of 'L' are equal.
**Complexity**

Time : **O(n)**, n is the string size.
Space: **O(1)**

_Explanation source: [original post](https://leetcode.com/problems/split-a-string-in-balanced-strings/solutions/4498008/)_

```python
class Solution1221_SplitAStringInBalancedStrings:
    def balancedStringSplit(self, s: str) -> int:
        l, r = 0, 0
        res = 0
        for c in s:
            if c == 'R': r += 1
            if c == 'L': l += 1
            if l == r: res += 1
        return res
```
