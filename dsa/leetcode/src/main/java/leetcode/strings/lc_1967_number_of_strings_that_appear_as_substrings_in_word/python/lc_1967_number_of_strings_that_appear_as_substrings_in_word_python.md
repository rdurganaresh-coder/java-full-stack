[← Back to Strings](../../README.md)

# 🧩 #1967 — Number of Strings That Appear as Substrings in Word (Python)

## 📖 Problem Statement

Given an array of strings `patterns` and a string `word`, return _the**number** of strings in _`patterns` _that exist as a**substring** in _`word`.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** patterns = ["a","abc","bc","d"], word = "abc"
    **Output:** 3
    **Explanation:**
    - "a" appears as a substring in "_a_ bc".
    - "abc" appears as a substring in "_abc_ ".
    - "bc" appears as a substring in "a _bc_ ".
    - "d" does not appear as a substring in "abc".
    3 of the strings in patterns appear as a substring in word.
    

**Example 2:**
    
    
    **Input:** patterns = ["a","b","c"], word = "aaaaabbbbb"
    **Output:** 2
    **Explanation:**
    - "a" appears as a substring in "a _a_ aaabbbbb".
    - "b" appears as a substring in "aaaaabbbb _b_ ".
    - "c" does not appear as a substring in "aaaaabbbbb".
    2 of the strings in patterns appear as a substring in word.
    

**Example 3:**
    
    
    **Input:** patterns = ["a","a","a"], word = "ab"
    **Output:** 3
    **Explanation:** Each of the patterns appears as a substring in word "_a_ b".
    

**Constraints:**

  * `1 <= patterns.length <= 100`
  * `1 <= patterns[i].length <= 100`
  * `1 <= word.length <= 100`
  * `patterns[i]` and `word` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1_test.py`](../../../../../../test/python/strings/lc_1967_number_of_strings_that_appear_as_substrings_in_word/Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1_test.py) · [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach2_test.py`](../../../../../../test/python/strings/lc_1967_number_of_strings_that_appear_as_substrings_in_word/Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach2_test.py) · [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3_test.py`](../../../../../../test/python/strings/lc_1967_number_of_strings_that_appear_as_substrings_in_word/Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1.py`](./Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1.py)

```python
class Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1:
    def numOfStrings(self, patterns: List[str], word: str) -> int:
        def check(pattern: str, word: str) -> bool:
            m = len(pattern)
            n = len(word)
            for i in range(n - m + 1):
                flag = True
                for j in range(m):
                    if word[i + j] != pattern[j]:
                        flag = False
                        break
                if flag:
                    return True
            return False

        res = 0
        for pattern in patterns:
            res += check(pattern, word)
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach2.py`](./Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach2.py)

```python
class Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach2:
    def numOfStrings(self, patterns: List[str], word: str) -> int:
        def check(pattern: str, word: str) -> bool:
            m = len(pattern)
            n = len(word)
            # generate the prefix array of the pattern
            pi = [0] * m
            j = 0
            for i in range(1, m):
                while j and pattern[i] != pattern[j]:
                    j = pi[j - 1]
                if pattern[i] == pattern[j]:
                    j += 1
                pi[i] = j
            # using prefix arrays for matching
            j = 0
            for i in range(n):
                while j and word[i] != pattern[j]:
                    j = pi[j - 1]
                if word[i] == pattern[j]:
                    j += 1
                if j == m:
                    return True
            return False

        res = 0
        for pattern in patterns:
            res += check(pattern, word)
        return res
```

### 🐍 Python 3: Using npos, find, contains, indexOf | Beats 100% — [`Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3.py`](./Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
For each pattern string, we need to check if it appears anywhere inside word. A substring check is all we need — we just count how many patterns pass. The built-in string search methods in all three languages use optimised internal algorithms (typically Boyer-Moore or similar), so a simple linear scan over patterns calling the built-in is already very efficient for the given constraints.

**Code (using npos, find, indexOf)**

---

**Code (using contains/find/in)**

**Complexity**

- Time: $O(n × m × L)$
- Space: $O(1)$
---

_Explanation source: [original post](https://leetcode.com/problems/number-of-strings-that-appear-as-substrings-in-word/solutions/8364438/)_

```python
class Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3:
    def numOfStrings(self, patterns: list[str], word: str) -> int:
        count = 0
        for s in patterns:
            if word.find(s) != -1: # return -1 when not found
                count += 1
        return count
```
