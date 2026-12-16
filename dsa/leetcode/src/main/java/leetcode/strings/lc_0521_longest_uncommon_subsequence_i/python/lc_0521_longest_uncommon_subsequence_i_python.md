[← Back to Strings](../../README.md)

# 🧩 #521 — Longest Uncommon Subsequence I (Python)

## 📖 Problem Statement

Given two strings `a` and `b`, return _the length of the**longest uncommon subsequence** between _`a` _and_ `b`. _If no such uncommon subsequence exists, return_ `-1` _._

An **uncommon subsequence** between two strings is a string that is a **subsequence of exactly one of them**.

**Example 1:**
    
    
    **Input:** a = "aba", b = "cdc"
    **Output:** 3
    **Explanation:** One longest uncommon subsequence is "aba" because "aba" is a subsequence of "aba" but not "cdc".
    Note that "cdc" is also a longest uncommon subsequence.
    

**Example 2:**
    
    
    **Input:** a = "aaa", b = "bbb"
    **Output:** 3
    **Explanation:** The longest uncommon subsequences are "aaa" and "bbb".
    

**Example 3:**
    
    
    **Input:** a = "aaa", b = "aaa"
    **Output:** -1
    **Explanation:** Every subsequence of string a is also a subsequence of string b. Similarly, every subsequence of string b is also a subsequence of string a. So the answer would be -1.
    

**Constraints:**

  * `1 <= a.length, b.length <= 100`
  * `a` and `b` consist of lower-case English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0521_LongestUncommonSubsequenceI_test.py`](../../../../../../test/python/strings/lc_0521_longest_uncommon_subsequence_i/Solution0521_LongestUncommonSubsequenceI_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0521_LongestUncommonSubsequenceI.py`](./Solution0521_LongestUncommonSubsequenceI.py)

```python
class Solution0521_LongestUncommonSubsequenceI:
    def findLUSlength(self, a: str, b: str) -> int:
        if a == b:
            return -1
        else:
            return max(len(a), len(b))
```
