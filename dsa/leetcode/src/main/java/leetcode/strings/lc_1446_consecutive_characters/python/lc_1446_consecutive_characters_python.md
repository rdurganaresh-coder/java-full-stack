[← Back to Strings](../../README.md)

# 🧩 #1446 — Consecutive Characters (Python)

## 📖 Problem Statement

The **power** of the string is the maximum length of a non-empty substring that contains only one unique character.

Given a string `s`, return _the**power** of_ `s`.

**Example 1:**
    
    
    **Input:** s = "leetcode"
    **Output:** 2
    **Explanation:** The substring "ee" is of length 2 with the character 'e' only.
    

**Example 2:**
    
    
    **Input:** s = "abbcccddddeeeeedcba"
    **Output:** 5
    **Explanation:** The substring "eeeee" is of length 5 with the character 'e' only.
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `s` consists of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1446_ConsecutiveCharacters_Approach1_test.py`](../../../../../../test/python/strings/lc_1446_consecutive_characters/Solution1446_ConsecutiveCharacters_Approach1_test.py) · [`Solution1446_ConsecutiveCharacters_Approach2_test.py`](../../../../../../test/python/strings/lc_1446_consecutive_characters/Solution1446_ConsecutiveCharacters_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1446_ConsecutiveCharacters_Approach1.py`](./Solution1446_ConsecutiveCharacters_Approach1.py)

```python
class Solution1446_ConsecutiveCharacters_Approach1:
    def maxPower(self, s: str) -> int:
        count = 0
        max_count = 0
        previous = None
        for c in s:
            if c == previous:
                # if same as previous one, increase the count
                count += 1
            else:
                # else, reset the count
                previous = c
                count = 1
            max_count = max(max_count, count)
        return max_count
```

### 🐍 Python 2: ✅ One Line Solution — [`Solution1446_ConsecutiveCharacters_Approach2.py`](./Solution1446_ConsecutiveCharacters_Approach2.py)

#### 📝 Explanation

**Code #1**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

**Code #2**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

_Explanation source: [original post](https://leetcode.com/problems/consecutive-characters/solutions/8504074/)_

```python
class Solution1446_ConsecutiveCharacters_Approach2:
    def maxPower(self, s: str) -> int:
        return max(len([*g]) for _,g in groupby(s))
```
