[← Back to Dynamic Programming](../../README.md)

# 🧩 #2370 — Longest Ideal Subsequence (Python)

## 📖 Problem Statement

You are given a string `s` consisting of lowercase letters and an integer `k`. We call a string `t` **ideal** if the following conditions are satisfied:

  * `t` is a **subsequence** of the string `s`.
  * The absolute difference in the alphabet order of every two **adjacent** letters in `t` is less than or equal to `k`.



Return _the length of the**longest** ideal string_.

A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.

**Note** that the alphabet order is not cyclic. For example, the absolute difference in the alphabet order of `'a'` and `'z'` is `25`, not `1`.

**Example 1:**
    
    
    **Input:** s = "acfgbd", k = 2
    **Output:** 4
    **Explanation:** The longest ideal string is "acbd". The length of this string is 4, so 4 is returned.
    Note that "acfgbd" is not ideal because 'c' and 'f' have a difference of 3 in alphabet order.

**Example 2:**
    
    
    **Input:** s = "abcd", k = 3
    **Output:** 4
    **Explanation:** The longest ideal string is "abcd". The length of this string is 4, so 4 is returned.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `0 <= k <= 25`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2370_LongestIdealSubsequence_Approach1_test.py`](../../../../../../test/python/dp/lc_2370_longest_ideal_subsequence/Solution2370_LongestIdealSubsequence_Approach1_test.py) · [`Solution2370_LongestIdealSubsequence_Approach2_test.py`](../../../../../../test/python/dp/lc_2370_longest_ideal_subsequence/Solution2370_LongestIdealSubsequence_Approach2_test.py) · [`Solution2370_LongestIdealSubsequence_Approach3_test.py`](../../../../../../test/python/dp/lc_2370_longest_ideal_subsequence/Solution2370_LongestIdealSubsequence_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2370_LongestIdealSubsequence_Approach1.py`](./Solution2370_LongestIdealSubsequence_Approach1.py)

```python
class Solution2370_LongestIdealSubsequence_Approach1:
    def longestIdealString(self, s: str, k: int) -> int:
        N = len(s)

        # Initialize all dp values to -1 to indicate non-visited states
        dp = [[-1] * 26 for _ in range(N)]

        def dfs(i: int, c: int, dp: list, s: str, k: int) -> int:
            # Memoized value
            if dp[i][c] != -1:
                return dp[i][c]

            # State is not visited yet
            dp[i][c] = 0
            match = c == (ord(s[i]) - ord('a'))
            if match:
                dp[i][c] = 1

            # Non base case handling
            if i > 0:
                dp[i][c] = dfs(i - 1, c, dp, s, k)
                if match:
                    for p in range(26):
                        if abs(c - p) <= k:
                            dp[i][c] = max(dp[i][c], dfs(i - 1, p, dp, s, k) + 1)
            return dp[i][c]

        # Find the maximum dp[N-1][c] and return the result
        res = 0
        for c in range(26):
            res = max(res, dfs(N - 1, c, dp, s, k))
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2370_LongestIdealSubsequence_Approach2.py`](./Solution2370_LongestIdealSubsequence_Approach2.py)

```python
class Solution2370_LongestIdealSubsequence_Approach2:
    def longestIdealString(self, s: str, k: int) -> int:
        N = len(s)
        dp = [0] * 26

        res = 0
        # Updating dp with the i-th character
        for i in range(N):
            curr = ord(s[i]) - ord('a')
            best = 0
            for prev in range(max(0, curr - k), min(26, curr + k + 1)):
                    best = max(best, dp[prev])

            # Append s[i] to the previous longest ideal subsequence
            dp[curr] =  best + 1
            res = max(res, dp[curr])

        return res
```

### 🐍 Python 3: ✅ One Line Solution — [`Solution2370_LongestIdealSubsequence_Approach3.py`](./Solution2370_LongestIdealSubsequence_Approach3.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

**Code #1.1 - One Line**

Time complexity: $$O(n*k)$$. Space complexity: $$O(1)$$.

[Ref](https://leetcode.com/problems/longest-ideal-subsequence/solutions/2390512/java-c-python-dp-solution/)

**Code #1.2 - Unwrapped**

(Disclaimer 2: code above is just a product of fantasy packed into one line, it is not considered as 'true' oneliners - please, remind about drawbacks only if you know how to make it better)

_Explanation source: [original post](https://leetcode.com/problems/longest-ideal-subsequence/solutions/5070761/)_

```python
class Solution2370_LongestIdealSubsequence_Approach3:
    def longestIdealString(self, s: str, k: int) -> int:
        return (d:=[0]*123) and max(setitem(d,z:=ord(c),1+max(d[z-k:z+k+1])) or d[z] for c in s)
```
