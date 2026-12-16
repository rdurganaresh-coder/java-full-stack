[← Back to Strings](../../README.md)

# 🧩 #2027 — Minimum Moves to Convert String (Python)

## 📖 Problem Statement

You are given a string `s` consisting of `n` characters which are either `'X'` or `'O'`.

A **move** is defined as selecting **three** **consecutive characters** of `s` and converting them to `'O'`. Note that if a move is applied to the character `'O'`, it will stay the **same**.

Return _the**minimum** number of moves required so that all the characters of _`s` _are converted to_`'O'`.

**Example 1:**
    
    
    **Input:** s = "XXX"
    **Output:** 1
    **Explanation:** _XXX_ -> OOO
    We select all the 3 characters and convert them in one move.
    

**Example 2:**
    
    
    **Input:** s = "XXOX"
    **Output:** 2
    **Explanation:** _XXO_ X -> O _OOX_ -> OOOO
    We select the first 3 characters in the first move, and convert them to 'O'.
    Then we select the last 3 characters and convert them so that the final string contains all 'O's.

**Example 3:**
    
    
    **Input:** s = "OOOO"
    **Output:** 0
    **Explanation:** There are no 'X's in s to convert.
    

**Constraints:**

  * `3 <= s.length <= 1000`
  * `s[i]` is either `'X'` or `'O'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2027_MinimumMovesToConvertString_Approach1_test.py`](../../../../../../test/python/strings/lc_2027_minimum_moves_to_convert_string/Solution2027_MinimumMovesToConvertString_Approach1_test.py) · [`Solution2027_MinimumMovesToConvertString_Approach2_test.py`](../../../../../../test/python/strings/lc_2027_minimum_moves_to_convert_string/Solution2027_MinimumMovesToConvertString_Approach2_test.py)

### 🐍 Python 1: 100% 0ms Python O(n) - count and skip 2 each time you see an X — [`Solution2027_MinimumMovesToConvertString_Approach1.py`](./Solution2027_MinimumMovesToConvertString_Approach1.py)

```python
class Solution2027_MinimumMovesToConvertString_Approach1:
    def minimumMoves(self, s: str) -> int:
        count = i = 0
        while i < len(s):
            if s[i] == 'X':
                count += 1
                i += 3
            else:
                i += 1
        return count
```

### 🐍 Python 2: Simple Python Code  — [`Solution2027_MinimumMovesToConvertString_Approach2.py`](./Solution2027_MinimumMovesToConvertString_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-convert-string/solutions/8621202/)_

```python
class Solution2027_MinimumMovesToConvertString_Approach2:
    def minimumMoves(self, s: str) -> int:
        c=0
        i=0
        while i<len(s):
            if s[i]=="X":
                v=s[i:i+3]
                if "X" in v:
                    c+=1
                i+=3
            else:
                i+=1
        return c
```
