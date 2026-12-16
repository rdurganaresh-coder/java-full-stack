[← Back to Dynamic Programming](../../README.md)

# 🧩 #1062 — Longest Repeating Substring (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/longest-repeating-substring/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1062_LongestRepeatingSubstring_Approach1_test.py`](../../../../../../test/python/dp/lc_1062_longest_repeating_substring/Solution1062_LongestRepeatingSubstring_Approach1_test.py) · [`Solution1062_LongestRepeatingSubstring_Approach2_test.py`](../../../../../../test/python/dp/lc_1062_longest_repeating_substring/Solution1062_LongestRepeatingSubstring_Approach2_test.py) · [`Solution1062_LongestRepeatingSubstring_Approach3_test.py`](../../../../../../test/python/dp/lc_1062_longest_repeating_substring/Solution1062_LongestRepeatingSubstring_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1062_LongestRepeatingSubstring_Approach1.py`](./Solution1062_LongestRepeatingSubstring_Approach1.py)

```python
class Solution1062_LongestRepeatingSubstring_Approach1:
    def longestRepeatingSubstring(self, s: str) -> int:
        seen_substrings = set()
        max_length = len(s) - 1

        while max_length > 0:
            seen_substrings.clear()
            for start in range(len(s) - max_length + 1):
                end = start
                # Extract substring of length max_length
                current_substring = s[end : end + max_length]
                # If the substring is already in the set,
                # it means we've found a repeating substring
                if current_substring in seen_substrings:
                    return max_length
                seen_substrings.add(current_substring)
            # If no repeating substring found,
            # decrease max_length and try again
            max_length -= 1
        return 0
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1062_LongestRepeatingSubstring_Approach2.py`](./Solution1062_LongestRepeatingSubstring_Approach2.py)

```python
class Solution1062_LongestRepeatingSubstring_Approach2:
    def longestRepeatingSubstring(self, s: str) -> int:
        length = len(s)
        max_length = 0
        seen_substrings = set()

        start = 0
        while start < length:
            end = start
            # Stop if it's not possible to find a
            # longer repeating substring
            if end + max_length >= length:
                return max_length
            # Generate substrings of length max_length + 1
            current_substring = s[end : end + max_length + 1]
            # If a repeating substring is found,
            #  increase max_length and restart
            if current_substring in seen_substrings:
                start = -1  # Restart search for new length
                seen_substrings.clear()
                max_length += 1
            else:
                seen_substrings.add(current_substring)
            start += 1

        return max_length
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1062_LongestRepeatingSubstring_Approach3.py`](./Solution1062_LongestRepeatingSubstring_Approach3.py)

```python
class Solution1062_LongestRepeatingSubstring_Approach3:
    def longestRepeatingSubstring(self, s: str) -> int:
        length = len(s)
        suffixes = []

        # Create suffix array by storing all suffixes of the string
        for i in range(length):
            suffixes.append(s[i:])
        # Sort the suffix array
        suffixes.sort()

        max_length = 0
        # Compare adjacent suffixes to find the longest common prefix
        for i in range(1, length):
            j = 0
            # Compare characters one by one until
            # they differ or end of one suffix is reached
            while (
                j < min(len(suffixes[i]), len(suffixes[i - 1]))
                and suffixes[i][j] == suffixes[i - 1][j]
            ):
                j += 1
            # Update max_length with the length of the common prefix
            max_length = max(max_length, j)
        return max_length
```
