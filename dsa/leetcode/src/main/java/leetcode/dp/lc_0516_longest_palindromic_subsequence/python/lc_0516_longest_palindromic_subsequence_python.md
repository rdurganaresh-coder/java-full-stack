[← Back to Dynamic Programming](../../README.md)

# 🧩 #516 — Longest Palindromic Subsequence (Python)

## 📖 Problem Statement

Given a string `s`, find _the longest palindromic**subsequence** 's length in_ `s`.

A **subsequence** is a sequence that can be derived from another sequence by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** s = "bbbab"
    **Output:** 4
    **Explanation:** One possible longest palindromic subsequence is "bbbb".
    

**Example 2:**
    
    
    **Input:** s = "cbbd"
    **Output:** 2
    **Explanation:** One possible longest palindromic subsequence is "bb".
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0516_LongestPalindromicSubsequence_Approach1_test.py`](../../../../../../test/python/dp/lc_0516_longest_palindromic_subsequence/Solution0516_LongestPalindromicSubsequence_Approach1_test.py) · [`Solution0516_LongestPalindromicSubsequence_Approach2_test.py`](../../../../../../test/python/dp/lc_0516_longest_palindromic_subsequence/Solution0516_LongestPalindromicSubsequence_Approach2_test.py)

### 🐍 Python 1: [Using DP🔥] | Easiest Explanation so far🚀 | Java, C++, Python, JavaScript — [`Solution0516_LongestPalindromicSubsequence_Approach1.py`](./Solution0516_LongestPalindromicSubsequence_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

The problem asks for the length of the longest subsequence in a string `s` that reads the same forwards and backwards.

The brilliant insight here is that the **Longest Palindromic Subsequence (LPS)** of a string `s` is exactly the same as the **Longest Common Subsequence (LCS)** of string `s` and its **reverse**. Since a palindrome is identical when reversed, any palindromic subsequence found in `s` will also appear in its reverse, making it a "common" subsequence between the two.

---

**🚀 Approach**

1. **Reverse the String:** Create a second string `rev` which is the reverse of the input string `s`.
2. **LCS Calculation:** Use the standard 2D Dynamic Programming approach to find the LCS between `s` and `rev`.
3. **DP Table Setup:** Initialize `dp[n+1][n+1]` where `n` is the length of the string.
4. **Transitions:**
* If `s[i-1] == rev[j-1]`, we found a matching character: `dp[i][j] = 1 + dp[i-1][j-1]`.
* If they don't match, we take the maximum from the previous states: `dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1])`.

5. **Result:** The value in `dp[n][n]` is our answer.

---

**📈 Complexity**

* **Time complexity:**  — Where  is the length of the string. We fill an  matrix.
* **Space complexity:**  — To store the 2D DP table.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/longest-palindromic-subsequence/solutions/7565234/)_

```python
class Solution0516_LongestPalindromicSubsequence_Approach1:
    def longestPalindromeSubseq(self, s: str) -> int:
        rev = s[::-1]
        n = len(s)
        dp = [[0] * (n + 1) for _ in range(n + 1)]

        for i in range(1, n + 1):
            for j in range(1, n + 1):
                if s[i-1] == rev[j-1]:
                    dp[i][j] = 1 + dp[i-1][j-1]
                else:
                    dp[i][j] = max(dp[i-1][j], dp[i][j-1])

        return dp[n][n]
```

### 🐍 Python 2: NeetCode Python — [`Solution0516_LongestPalindromicSubsequence_Approach2.py`](./Solution0516_LongestPalindromicSubsequence_Approach2.py)

```python
# Time: O(n^2) Space: O(n^2) - For all three solutions
class Solution0516_LongestPalindromicSubsequence_Approach2:
    def longestPalindromeSubseq(self, s: str) -> int:   
        # Dynamic Programming
        dp = [ [0] * (len(s) + 1) for i in range(len(s) + 1)]
        res = 0
        
        for i in range(len(s)):
            for j in range(len(s) - 1, i - 1, -1):
                if s[i] == s[j]:
                    dp[i][j] = 1 if i == j else 2
                    if i - 1 >= 0:
                        dp[i][j] += dp[i - 1][j + 1]
                else:
                    dp[i][j] = dp[i][j + 1]
                    if i - 1 >= 0:
                        dp[i][j] = max(dp[i][j], dp[i - 1][j])
                res = max(res, dp[i][j])
        return res


        # Memoization
        cache = {}

        def dfs(i, j):
            if i < 0 or j == len(s):
                return 0
            if (i, j) in cache:
                return cache[(i, j)]

            if s[i] == s[j]:
                length = 1 if i == j else 2
                cache[(i, j)] = length + dfs(i - 1, j + 1)
            else:
                cache[(i, j)] = max(dfs(i - 1, j), dfs(i, j + 1))
            return cache[(i, j)]
        
        for i in range(len(s)):
            dfs(i, i) # odd length
            dfs(i, i + 1) # even length

        return max(cache.values())
        
# LCS Solution
class Solution0516_LongestPalindromicSubsequence_Approach2:
    def longestPalindromeSubseq(self, s: str) -> int:
        return self.longestCommonSubsequence(s, s[::-1])
        
    
    def longestCommonSubsequence(self, s1: str, s2: str) -> int:
        N, M = len(s1), len(s2)
        dp = [[0] * (M+1) for _ in range(N+1)]

        for i in range(N):
            for j in range(M):
                if s1[i] == s2[j]:
                    dp[i+1][j+1] = 1 + dp[i][j]
                else:
                    dp[i+1][j+1] = max(dp[i][j+1], dp[i+1][j])
        return dp[N][M]
```
