[← Back to Dynamic Programming](../../README.md)

# 🧩 #44 — Wildcard Matching (Python)

## 📖 Problem Statement

Given an input string (`s`) and a pattern (`p`), implement wildcard pattern matching with support for `'?'` and `'*'` where:

  * `'?'` Matches any single character.
  * `'*'` Matches any sequence of characters (including the empty sequence).



The matching should cover the **entire** input string (not partial).

**Example 1:**
    
    
    **Input:** s = "aa", p = "a"
    **Output:** false
    **Explanation:** "a" does not match the entire string "aa".
    

**Example 2:**
    
    
    **Input:** s = "aa", p = "*"
    **Output:** true
    **Explanation:** '*' matches any sequence.
    

**Example 3:**
    
    
    **Input:** s = "cb", p = "?a"
    **Output:** false
    **Explanation:** '?' matches 'c', but the second letter is 'a', which does not match 'b'.
    

**Constraints:**

  * `0 <= s.length, p.length <= 2000`
  * `s` contains only lowercase English letters.
  * `p` contains only lowercase English letters, `'?'` or `'*'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0044_WildcardMatching_Approach1_test.py`](../../../../../../test/python/dp/lc_0044_wildcard_matching/Solution0044_WildcardMatching_Approach1_test.py) · [`Solution0044_WildcardMatching_Approach2_test.py`](../../../../../../test/python/dp/lc_0044_wildcard_matching/Solution0044_WildcardMatching_Approach2_test.py)

### 🐍 Python 1: ✅Easy and Optimal || 4 Approaches : Recursive || Memoization || Tabulation || Space Optimization — [`Solution0044_WildcardMatching_Approach1.py`](./Solution0044_WildcardMatching_Approach1.py)

#### 📝 Explanation

**Intuition and Approach**

1. Recursive Function Definition:
    Define f(i, j) to check if s[0:i] matches p[0:j]:
    i is the current index of the string s.
    j is the current index of the pattern p.
2. Handling ?:
    If p[j] == '?',it matches any single character.Move both          indices: f(i-1, j-1).

3. Handling *:
can match zero or more characters. Two possibilities:
Skip *: f(i, j-1).
Use *: f(i-1, j).

4. Base Cases:
    Both i and j are 0: Return true (both strings are exhausted).
    Only one is 0: Return false (one string is exhausted).
    If p has remaining characters, ensure they are all *.

5. Exploration:
Explore all possibilities recursively to check if s matches p.

**Approach 1 : Recursive Approach**

This approach uses recursion to check all possible matches between text and pattern. Wildcards ? match any single character, and * matches any sequence of characters. If either string is exhausted, conditions are checked recursively. This method explores all combinations, leading to exponential time complexity.

**Complexity**

- Time complexity:$$O(2^n*2^m)$$
- Space complexity:$$O(n+m)$$

**Approach 2 : Memoization Approach**

Memoization optimizes the recursive solution by storing intermediate results in a dp table. This avoids redundant computations by returning precomputed results when similar states are revisited. This approach significantly reduces the time complexity.
**Complexity**

- Time complexity:$$O(n*m)$$
- Space complexity:$$O(n+m)$$[Recursive Stack Space]+$$O(n*m)$$[Dp Array]

**Approach 3 : Tabulation Approach**

This bottom-up dynamic programming approach fills a dp table iteratively. Each cell represents whether the substring of text up to index i matches the substring of pattern up to index j. The result is stored in the last cell.
**Complexity**

- Time complexity:$$O(n*m)$$
- Space complexity:$$O(n*m)$$[Dp Array]

**Approach 4 : Space Optimization**

Space optimization reduces the dp table to two 1D arrays (prev and curr), representing the current and previous rows of the table. By overwriting results, memory usage is minimized to $$O(n)$$
**Complexity**

- Time complexity:$$O(n*m)$$
- Space complexity:$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/wildcard-matching/solutions/6214136/)_

```python
class Solution0044_WildcardMatching_Approach1:
    def solve(self, index1, index2, text, pattern):
        if index1 < 0 and index2 < 0:
            return True
        if index2 < 0 and index1 >= 0:
            return False
        if index1 < 0 and index2 >= 0:
            for i in range(index2 + 1):
                if pattern[i] != '*':
                    return False
            return True

        if text[index1] == pattern[index2] or pattern[index2] == '?':
            return self.solve(index1 - 1, index2 - 1, text, pattern)

        if pattern[index2] == '*':
            return self.solve(index1 - 1, index2, text, pattern) or self.solve(index1, index2 - 1, text, pattern)

        return False

    def isMatch(self, s: str, p: str) -> bool:
        n1 = len(s)
        n2 = len(p)
        return self.solve(n1 - 1, n2 - 1, s, p)
```

### 🐍 Python 2: NeetCode Python — [`Solution0044_WildcardMatching_Approach2.py`](./Solution0044_WildcardMatching_Approach2.py)

```python
class Solution0044_WildcardMatching_Approach2(object):
    def isMatch(self, s, p):
        dp = [[False] * (len(p) + 1) for _ in range(len(s) + 1)]
        dp[-1][-1] = True
        for i in range(len(s), -1, -1):
            for j in range(len(p) - 1, -1, -1):
                if p[j] == '*':
                    dp[i][j] = dp[i][j + 1] or (i < len(s) and dp[i + 1][j])
                else:
                    dp[i][j] = i < len(s) and (p[j] == s[i] or p[j] == '?') and dp[i + 1][j + 1]
        return dp[0][0]
```
