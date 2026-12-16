[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2486 — Append Characters to String to Make Subsequence (Python)

## 📖 Problem Statement

You are given two strings `s` and `t` consisting of only lowercase English letters.

Return _the minimum number of characters that need to be appended to the end of_`s` _so that_`t` _becomes a**subsequence** of _`s`.

A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.

**Example 1:**
    
    
    **Input:** s = "coaching", t = "coding"
    **Output:** 4
    **Explanation:** Append the characters "ding" to the end of s so that s = "coachingding".
    Now, t is a subsequence of s ("_**co**_ aching _**ding**_ ").
    It can be shown that appending any 3 characters to the end of s will never make t a subsequence.
    

**Example 2:**
    
    
    **Input:** s = "abcde", t = "a"
    **Output:** 0
    **Explanation:** t is already a subsequence of s ("_**a**_ bcde").
    

**Example 3:**
    
    
    **Input:** s = "z", t = "abcde"
    **Output:** 5
    **Explanation:** Append the characters "abcde" to the end of s so that s = "zabcde".
    Now, t is a subsequence of s ("z _**abcde**_ ").
    It can be shown that appending any 4 characters to the end of s will never make t a subsequence.
    

**Constraints:**

  * `1 <= s.length, t.length <= 10^5`
  * `s` and `t` consist only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2486_AppendCharactersToStringToMakeSubsequence_test.py`](../../../../../../test/python/two_pointers/lc_2486_append_characters_to_string_to_make_subsequence/Solution2486_AppendCharactersToStringToMakeSubsequence_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2486_AppendCharactersToStringToMakeSubsequence.py`](./Solution2486_AppendCharactersToStringToMakeSubsequence.py)

```python
class Solution2486_AppendCharactersToStringToMakeSubsequence:
    def appendCharacters(self, s: str, t: str) -> int:
        first = 0
        longest_prefix = 0

        while first < len(s) and longest_prefix < len(t):
            if s[first] == t[longest_prefix]:
                # Since at the current position both the characters are equal,
                # increment longest_prefix by 1
                longest_prefix += 1
            first += 1

        # The number of characters appended is given by the difference in length of t
        # and longest_prefix
        return len(t) - longest_prefix
```
