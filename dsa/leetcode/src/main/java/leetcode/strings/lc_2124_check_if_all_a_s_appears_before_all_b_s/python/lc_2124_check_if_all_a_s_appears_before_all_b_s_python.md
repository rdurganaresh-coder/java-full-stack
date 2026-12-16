[← Back to Strings](../../README.md)

# 🧩 #2124 — Check if All A's Appears Before All B's (Python)

## 📖 Problem Statement

Given a string `s` consisting of **only** the characters `'a'` and `'b'`, return `true` _if**every** _`'a'` _appears before**every** _`'b'`_in the string_. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** s = "aaabbb"
    **Output:** true
    **Explanation:**
    The 'a's are at indices 0, 1, and 2, while the 'b's are at indices 3, 4, and 5.
    Hence, every 'a' appears before every 'b' and we return true.
    

**Example 2:**
    
    
    **Input:** s = "abab"
    **Output:** false
    **Explanation:**
    There is an 'a' at index 2 and a 'b' at index 1.
    Hence, not every 'a' appears before every 'b' and we return false.
    

**Example 3:**
    
    
    **Input:** s = "bbb"
    **Output:** true
    **Explanation:**
    There are no 'a's, hence, every 'a' appears before every 'b' and we return true.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s[i]` is either `'a'` or `'b'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1_test.py`](../../../../../../test/python/strings/lc_2124_check_if_all_a_s_appears_before_all_b_s/Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1_test.py) · [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach2_test.py`](../../../../../../test/python/strings/lc_2124_check_if_all_a_s_appears_before_all_b_s/Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach2_test.py) · [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3_test.py`](../../../../../../test/python/strings/lc_2124_check_if_all_a_s_appears_before_all_b_s/Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1.py`](./Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1.py)

```python
class Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1:
    def checkString(self, s: str) -> bool:
        n = len(s)
        lasta = -1  # Index of the last occurrence of 'a'
        firstb = n  # Index of the first occurrence of 'b'
        for i in range(n):
            if s[i] == "a":
                lasta = max(lasta, i)
            else:
                firstb = min(firstb, i)
        return lasta < firstb
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach2.py`](./Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach2.py)

```python
class Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach2:
    def checkString(self, s: str) -> bool:
        return s.find("ba") == -1
```

### 🐍 Python 3: ✅ No "ba", No Problem | Proof | One Line | Beats 100% — [`Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3.py`](./Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3.py)

#### 📝 Explanation

**See It**

Ask two questions about each string:

The two answers always match.

**Prove It**

**Theorem**
In a string of s and s, some  comes after some  ⟺ the string contains .

**Proof**
⇐ In  the  comes right after the .
⇒ Take an  with a  before it, and step back to the last  before that . Nothing between them is a , so the letter right after this  is an . ∎

So every  comes before every  exactly when there's no .

**Complexity**

**Time** $$O(n)$$, **Space** $$O(1)$$.

**Approach 2: Is s sorted?**

All a's before all b's means that  is sorted, and  breaks it, so it is another way to solve the problem.

_Explanation source: [original post](https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/solutions/8620422/)_

```python
class Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3:
    def checkString(self, s: str) -> bool:
        return 'ba' not in s
```
