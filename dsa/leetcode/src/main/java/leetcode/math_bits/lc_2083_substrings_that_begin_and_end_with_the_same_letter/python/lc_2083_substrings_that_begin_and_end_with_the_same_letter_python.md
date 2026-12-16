[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2083 — Substrings That Begin and End With the Same Letter (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/substrings-that-begin-and-end-with-the-same-letter/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2083_substrings_that_begin_and_end_with_the_same_letter/Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1_test.py) · [`Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2083_substrings_that_begin_and_end_with_the_same_letter/Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1.py`](./Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1.py)

```python
class Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1:
    def numberOfSubstrings(self, s: str) -> int:
        n = len(s)
        answer = 0
        prefix_count = [0] * 26

        for i in range(len(s)):
            # Increment the number of times we encountered the current letter so far.
            prefix_count[ord(s[i]) - ord("a")] += 1

            # Current letter can be paired with all the occurrences of it that
            # comes before, including itself, to form a valid substring.
            answer += prefix_count[ord(s[i]) - ord("a")]

        return answer
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach2.py`](./Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach2.py)

```python
class Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach2:
    def numberOfSubstrings(self, s: str) -> int:
        answer = 0
        frequency_count = [0] * 26

        # Count the frequency of each character in the string.
        for ch in s:
            frequency_count[ord(ch) - ord("a")] += 1

        # Calculate the total number of valid substrings.
        for current_count in frequency_count:
            # Using (current_count + 1) choose 2 to calculate valid substrings
            # for the current letter.
            answer += ((current_count + 1) * current_count) // 2

        return answer
```
