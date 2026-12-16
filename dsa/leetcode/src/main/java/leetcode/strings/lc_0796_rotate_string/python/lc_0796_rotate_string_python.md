[← Back to Strings](../../README.md)

# 🧩 #796 — Rotate String (Python)

## 📖 Problem Statement

Given two strings `s` and `goal`, return `true` _if and only if_ `s` _can become_ `goal` _after some number of**shifts** on_ `s`.

A **shift** on `s` consists of moving the leftmost character of `s` to the rightmost position.

  * For example, if `s = "abcde"`, then it will be `"bcdea"` after one shift.



**Example 1:**

**Input:** s = "abcde", goal = "cdeab"

**Output:** true

**Explanation:**

Rotating `s` to the left by 2 positions moves `"ab"` to the end, resulting in `"cdeab"`, which is equal to `goal`.

**Example 2:**

**Input:** s = "abcde", goal = "abced"

**Output:** false

**Explanation:**

No sequence of rotations of `s` can produce `"abced"`. The characters appear in a different relative order, so `goal` is not a rotation of `s`.

**Constraints:**

  * `1 <= s.length, goal.length <= 100`
  * `s` and `goal` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0796_RotateString_Approach1_test.py`](../../../../../../test/python/strings/lc_0796_rotate_string/Solution0796_RotateString_Approach1_test.py) · [`Solution0796_RotateString_Approach2_test.py`](../../../../../../test/python/strings/lc_0796_rotate_string/Solution0796_RotateString_Approach2_test.py) · [`Solution0796_RotateString_Approach3_test.py`](../../../../../../test/python/strings/lc_0796_rotate_string/Solution0796_RotateString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0796_RotateString_Approach1.py`](./Solution0796_RotateString_Approach1.py)

```python
class Solution0796_RotateString_Approach1:
    def rotateString(self, s: str, goal: str) -> bool:
        if len(s) != len(goal):
            return False
        length = len(s)

        # Try all possible rotations of the string
        for _ in range(length):
            # Perform one rotation
            s = s[1:] + s[0]
            if s == goal:
                return True
        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0796_RotateString_Approach2.py`](./Solution0796_RotateString_Approach2.py)

```python
class Solution0796_RotateString_Approach2:
    def rotateString(self, s: str, goal: str) -> bool:
        # Check if the lengths are different
        if len(s) != len(goal):
            return False

        # Create a new string by concatenating 's' with itself
        doubled_string = s + s

        # Use find to search for 'goal' in 'doubledString'
        # If find returns an index that is not -1
        # then 'goal' is a substring
        return doubled_string.find(goal) != -1
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0796_RotateString_Approach3.py`](./Solution0796_RotateString_Approach3.py)

```python
class Solution0796_RotateString_Approach3:
    def rotateString(self, s: str, goal: str) -> bool:
        # Check if the lengths of both strings are different; if so, they can't be rotations
        if len(s) != len(goal):
            return False

        # Concatenate 's' with itself to create a new string containing all possible rotations
        doubled_string = s + s

        # Perform KMP substring search to check if 'goal' is a substring of 'doubled_string'
        return self.kmp_search(doubled_string, goal)

    def kmp_search(self, text: str, pattern: str) -> bool:
        # Precompute the LPS (Longest Prefix Suffix) array for the pattern
        lps = self.compute_lps(pattern)
        text_index = pattern_index = 0
        text_length = len(text)
        pattern_length = len(pattern)

        # Loop through the text to find the pattern
        while text_index < text_length:
            # If characters match, move both indices forward
            if text[text_index] == pattern[pattern_index]:
                text_index += 1
                pattern_index += 1
                # If we've matched the entire pattern, return true
                if pattern_index == pattern_length:
                    return True
            # If there's a mismatch after some matches, use the LPS array to skip unnecessary comparisons
            elif pattern_index > 0:
                pattern_index = lps[pattern_index - 1]
            # If no matches, move to the next character in text
            else:
                text_index += 1
        # Pattern not found in text
        return False

    def compute_lps(self, pattern: str) -> list:
        pattern_length = len(pattern)
        lps = [0] * pattern_length
        length = 0
        index = 1

        # Build the LPS array
        while index < pattern_length:
            # If characters match, increment length and set lps value
            if pattern[index] == pattern[length]:
                length += 1
                lps[index] = length
                index += 1
            # If there's a mismatch, update length using the previous LPS value
            elif length > 0:
                length = lps[length - 1]
            # No match and length is zero
            else:
                lps[index] = 0
                index += 1

        return lps
```
