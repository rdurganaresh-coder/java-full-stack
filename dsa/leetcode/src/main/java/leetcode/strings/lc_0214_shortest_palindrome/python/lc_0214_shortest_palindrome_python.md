[← Back to Strings](../../README.md)

# 🧩 #214 — Shortest Palindrome (Python)

## 📖 Problem Statement

You are given a string `s`. You can convert `s` to a palindrome by adding characters in front of it.

Return _the shortest palindrome you can find by performing this transformation_.

**Example 1:**
    
    
    **Input:** s = "aacecaaa"
    **Output:** "aaacecaaa"
    

**Example 2:**
    
    
    **Input:** s = "abcd"
    **Output:** "dcbabcd"
    

**Constraints:**

  * `0 <= s.length <= 5 * 10^4`
  * `s` consists of lowercase English letters only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0214_ShortestPalindrome_Approach1_test.py`](../../../../../../test/python/strings/lc_0214_shortest_palindrome/Solution0214_ShortestPalindrome_Approach1_test.py) · [`Solution0214_ShortestPalindrome_Approach2_test.py`](../../../../../../test/python/strings/lc_0214_shortest_palindrome/Solution0214_ShortestPalindrome_Approach2_test.py) · [`Solution0214_ShortestPalindrome_Approach3_test.py`](../../../../../../test/python/strings/lc_0214_shortest_palindrome/Solution0214_ShortestPalindrome_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0214_ShortestPalindrome_Approach1.py`](./Solution0214_ShortestPalindrome_Approach1.py)

```python
class Solution0214_ShortestPalindrome_Approach1:
    def shortestPalindrome(self, s: str) -> str:
        length = len(s)
        reversed_string = s[::-1]  # Reverse the string

        # Iterate through the string to find the longest palindromic prefix
        for i in range(length):
            if s[: length - i] == reversed_string[i:]:
                return reversed_string[:i] + s
        return ""
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0214_ShortestPalindrome_Approach2.py`](./Solution0214_ShortestPalindrome_Approach2.py)

```python
class Solution0214_ShortestPalindrome_Approach2:
    def shortestPalindrome(self, s: str) -> str:
        length = len(s)
        if length == 0:
            return s

        # Find the longest palindromic prefix
        left = 0
        for right in range(length - 1, -1, -1):
            if s[right] == s[left]:
                left += 1

        # If the whole string is a palindrome, return the original string
        if left == length:
            return s

        # Extract the suffix that is not part of the palindromic prefix
        non_palindrome_suffix = s[left:]
        reverse_suffix = non_palindrome_suffix[::-1]

        # Form the shortest palindrome by prepending the reversed suffix
        return (
            reverse_suffix
            + self.shortestPalindrome(s[:left])
            + non_palindrome_suffix
        )
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0214_ShortestPalindrome_Approach3.py`](./Solution0214_ShortestPalindrome_Approach3.py)

```python
class Solution0214_ShortestPalindrome_Approach3:
    def shortestPalindrome(self, s: str) -> str:
        # Reverse the original string
        reversed_string = s[::-1]

        # Combine the original and reversed strings with a separator
        combined_string = s + "#" + reversed_string

        # Build the prefix table for the combined string
        prefix_table = self._build_prefix_table(combined_string)

        # Get the length of the longest palindromic prefix
        palindrome_length = prefix_table[-1]

        # Construct the shortest palindrome by appending the reverse of the suffix
        suffix = reversed_string[: len(s) - palindrome_length]
        return suffix + s

    # Helper function to build the KMP prefix table
    def _build_prefix_table(self, s: str) -> list:
        prefix_table = [0] * len(s)
        length = 0

        # Build the table by comparing characters
        for i in range(1, len(s)):
            while length > 0 and s[i] != s[length]:
                length = prefix_table[length - 1]
            if s[i] == s[length]:
                length += 1
            prefix_table[i] = length
        return prefix_table
```
