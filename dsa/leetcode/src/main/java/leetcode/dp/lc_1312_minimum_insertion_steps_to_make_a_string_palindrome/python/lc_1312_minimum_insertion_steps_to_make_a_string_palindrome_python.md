[← Back to Dynamic Programming](../../README.md)

# 🧩 #1312 — Minimum Insertion Steps to Make a String Palindrome (Python)

## 📖 Problem Statement

Given a string `s`. In one step you can insert any character at any index of the string.

Return _the minimum number of steps_ to make `s` palindrome.

A **Palindrome String** is one that reads the same backward as well as forward.

**Example 1:**
    
    
    **Input:** s = "zzazz"
    **Output:** 0
    **Explanation:** The string "zzazz" is already palindrome we do not need any insertions.
    

**Example 2:**
    
    
    **Input:** s = "mbadm"
    **Output:** 2
    **Explanation:** String can be "mbdadbm" or "mdbabdm".
    

**Example 3:**
    
    
    **Input:** s = "leetcode"
    **Output:** 5
    **Explanation:** Inserting 5 characters the string becomes "leetcodocteel".
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1_test.py`](../../../../../../test/python/dp/lc_1312_minimum_insertion_steps_to_make_a_string_palindrome/Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1_test.py) · [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach2_test.py`](../../../../../../test/python/dp/lc_1312_minimum_insertion_steps_to_make_a_string_palindrome/Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach2_test.py) · [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach3_test.py`](../../../../../../test/python/dp/lc_1312_minimum_insertion_steps_to_make_a_string_palindrome/Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1.py`](./Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1.py)

```python
class Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1:
    def lcs(self, s1: str, s2: str, m: int, n: int, memo: [[int]]) -> int:
        if memo[m][n] != -1:
            return memo[m][n]
        if s1[m - 1] == s2[n - 1]:
            memo[m][n] = 1 + self.lcs(s1, s2, m - 1, n - 1, memo)
            return memo[m][n]
        memo[m][n] = max(
            self.lcs(s1, s2, m - 1, n, memo), self.lcs(s1, s2, m, n - 1, memo)
        )
        return memo[m][n]

    def minInsertions(self, s: str) -> int:
        n = len(s)
        sReverse = s[::-1]
        memo = [[-1] * (n + 1) for _ in range(n + 1)]
        for i in range(n + 1):
            memo[i][0] = 0
            memo[0][i] = 0
        return n - self.lcs(s, sReverse, n, n, memo)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach2.py`](./Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach2.py)

```python
class Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach2:
    def lcs(self, s1: str, s2: str, n: int) -> int:
        dp = [[0 for _ in range(n + 1)] for _ in range(n + 1)]

        for i in range(n + 1):
            for j in range(n + 1):
                if i == 0 or j == 0:
                    dp[i][j] = 0
                elif s1[i - 1] == s2[j - 1]:
                    dp[i][j] = 1 + dp[i - 1][j - 1]
                else:
                    dp[i][j] = max(dp[i - 1][j], dp[i][j - 1])

        return dp[n][n]

    def minInsertions(self, s: str) -> int:
        n = len(s)
        sReverse = s[::-1]

        return n - self.lcs(s, sReverse, n)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach3.py`](./Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach3.py)

```python
class Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach3:
    def lcs(self, s1, s2, m, n):
        dp = [0] * (n + 1)
        dpPrev = [0] * (n + 1)

        for i in range(m + 1):
            for j in range(n + 1):
                if i == 0 or j == 0:
                    # One of the two strings is empty.
                    dp[j] = 0
                elif s1[i - 1] == s2[j - 1]:
                    dp[j] = 1 + dpPrev[j - 1]
                else:
                    dp[j] = max(dpPrev[j], dp[j - 1])
            dpPrev = list(dp)

        return dp[n]

    def minInsertions(self, s):
        n = len(s)
        sReverse = s[::-1]

        return n - self.lcs(s, sReverse, n, n)
```
