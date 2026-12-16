[← Back to Dynamic Programming](../../README.md)

# 🧩 #1278 — Palindrome Partitioning III (Python)

## 📖 Problem Statement

You are given a string `s` containing lowercase letters and an integer `k`. You need to :

  * First, change some characters of `s` to other lowercase English letters.
  * Then divide `s` into `k` non-empty disjoint substrings such that each substring is a palindrome.



Return _the minimal number of characters that you need to change to divide the string_.

**Example 1:**
    
    
    **Input:** s = "abc", k = 2
    **Output:** 1
    **Explanation:** You can split the string into "ab" and "c", and change 1 character in "ab" to make it palindrome.
    

**Example 2:**
    
    
    **Input:** s = "aabbc", k = 3
    **Output:** 0
    **Explanation:** You can split the string into "aa", "bb" and "c", all of them are palindrome.

**Example 3:**
    
    
    **Input:** s = "leetcode", k = 8
    **Output:** 0
    

**Constraints:**

  * `1 <= k <= s.length <= 100`.
  * `s` only contains lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1278_PalindromePartitioningIii_Approach1_test.py`](../../../../../../test/python/dp/lc_1278_palindrome_partitioning_iii/Solution1278_PalindromePartitioningIii_Approach1_test.py) · [`Solution1278_PalindromePartitioningIii_Approach2_test.py`](../../../../../../test/python/dp/lc_1278_palindrome_partitioning_iii/Solution1278_PalindromePartitioningIii_Approach2_test.py)

### 🐍 Python 1: python3 — [`Solution1278_PalindromePartitioningIii_Approach1.py`](./Solution1278_PalindromePartitioningIii_Approach1.py)

```python
class Solution1278_PalindromePartitioningIii_Approach1:
    @lru_cache(None)
    def palindromePartition(self, s: str, k: int) -> int:

        n, ans = len(s), inf

        if n == k: return 0                         # <-- 1)

        if k == 1:                                  # <-- 2)
            return sum(s[i] != s[~i] for i in range(n//2))

        for i in range(n - k + 1):                      # <-- 3)
            sm = (self.palindromePartition(s[:i+1],     1) +
                  self.palindromePartition(s[i+1:], k - 1))

            if sm < ans: ans = sm                   # <-- 4)

        return ans
```

### 🐍 Python 2: Simple Python Solution - Beats 100% — [`Solution1278_PalindromePartitioningIii_Approach2.py`](./Solution1278_PalindromePartitioningIii_Approach2.py)

```python
class Solution1278_PalindromePartitioningIii_Approach2:
    def palindromePartition(self, s: str, k: int) -> int:
        n = len(s)
        c = [[0]*n for _ in range(n)]
        for l in range(2, n+1):
            for i in range(n-l+1):
                j = i + l - 1
                c[i][j] = (c[i+1][j-1] if l > 2 else 0) + (s[i ]!= s[j])
        dp = [[float("inf")]*(n+1) for _ in range(k+1)]
        dp[0][0] = 0
        for i in range(1, n+1):
            dp[1][i] = c[0][i-1]
        for p in range(2, k+1):
            for i in range(p, n+1):
                mn = float("inf")
                for t in range(p-1, i):
                    mn = min(mn, dp[p-1][t] + c[t][i-1])
                dp[p][i] = mn
        return dp[k][n]
```
