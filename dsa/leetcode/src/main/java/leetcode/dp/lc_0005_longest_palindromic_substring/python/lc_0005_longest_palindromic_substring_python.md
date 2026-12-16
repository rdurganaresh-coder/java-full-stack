[← Back to Dynamic Programming](../../README.md)

# 🧩 #5 — Longest Palindromic Substring (Python)

## 📖 Problem Statement

Given a string `s`, return _the longest_ _palindromic_ _substring_ in `s`.

**Example 1:**
    
    
    **Input:** s = "babad"
    **Output:** "bab"
    **Explanation:** "aba" is also a valid answer.
    

**Example 2:**
    
    
    **Input:** s = "cbbd"
    **Output:** "bb"
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consist of only digits and English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0005_LongestPalindromicSubstring_Approach1_test.py`](../../../../../../test/python/dp/lc_0005_longest_palindromic_substring/Solution0005_LongestPalindromicSubstring_Approach1_test.py) · [`Solution0005_LongestPalindromicSubstring_Approach2_test.py`](../../../../../../test/python/dp/lc_0005_longest_palindromic_substring/Solution0005_LongestPalindromicSubstring_Approach2_test.py) · [`Solution0005_LongestPalindromicSubstring_Approach3_test.py`](../../../../../../test/python/dp/lc_0005_longest_palindromic_substring/Solution0005_LongestPalindromicSubstring_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0005_LongestPalindromicSubstring_Approach1.py`](./Solution0005_LongestPalindromicSubstring_Approach1.py)

```python
class Solution0005_LongestPalindromicSubstring_Approach1:
    def longestPalindrome(self, s: str) -> str:
        def check(i, j):
            left = i
            right = j - 1

            while left < right:
                if s[left] != s[right]:
                    return False

                left += 1
                right -= 1

            return True

        for length in range(len(s), 0, -1):
            for start in range(len(s) - length + 1):
                if check(start, start + length):
                    return s[start : start + length]

        return ""
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0005_LongestPalindromicSubstring_Approach2.py`](./Solution0005_LongestPalindromicSubstring_Approach2.py)

```python
class Solution0005_LongestPalindromicSubstring_Approach2:
    def longestPalindrome(self, s: str) -> str:
        n = len(s)
        dp = [[False] * n for _ in range(n)]
        ans = [0, 0]

        for i in range(n):
            dp[i][i] = True

        for i in range(n - 1):
            if s[i] == s[i + 1]:
                dp[i][i + 1] = True
                ans = [i, i + 1]

        for diff in range(2, n):
            for i in range(n - diff):
                j = i + diff
                if s[i] == s[j] and dp[i + 1][j - 1]:
                    dp[i][j] = True
                    ans = [i, j]

        i, j = ans
        return s[i : j + 1]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0005_LongestPalindromicSubstring_Approach3.py`](./Solution0005_LongestPalindromicSubstring_Approach3.py)

```python
class Solution0005_LongestPalindromicSubstring_Approach3:
    def longestPalindrome(self, s: str) -> str:
        def expand(i, j):
            left = i
            right = j

            while left >= 0 and right < len(s) and s[left] == s[right]:
                left -= 1
                right += 1

            return right - left - 1

        ans = [0, 0]

        for i in range(len(s)):
            odd_length = expand(i, i)
            if odd_length > ans[1] - ans[0] + 1:
                dist = odd_length // 2
                ans = [i - dist, i + dist]

            even_length = expand(i, i + 1)
            if even_length > ans[1] - ans[0] + 1:
                dist = (even_length // 2) - 1
                ans = [i - dist, i + 1 + dist]

        i, j = ans
        return s[i : j + 1]
```
