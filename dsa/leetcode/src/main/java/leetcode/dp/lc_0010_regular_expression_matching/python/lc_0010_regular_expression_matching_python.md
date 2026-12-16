[← Back to Dynamic Programming](../../README.md)

# 🧩 #10 — Regular Expression Matching (Python)

## 📖 Problem Statement

Given an input string `s` and a pattern `p`, implement regular expression matching with support for `'.'` and `'*'` where:

  * `'.'` Matches any single character.​​​​
  * `'*'` Matches zero or more of the preceding element.



Return a boolean indicating whether the matching covers the entire input string (not partial).

**Example 1:**
    
    
    **Input:** s = "aa", p = "a"
    **Output:** false
    **Explanation:** "a" does not match the entire string "aa".
    

**Example 2:**
    
    
    **Input:** s = "aa", p = "a*"
    **Output:** true
    **Explanation:** '*' means zero or more of the preceding element, 'a'. Therefore, by repeating 'a' once, it becomes "aa".
    

**Example 3:**
    
    
    **Input:** s = "ab", p = ".*"
    **Output:** true
    **Explanation:** ".*" means "zero or more (*) of any character (.)".
    

**Constraints:**

  * `1 <= s.length <= 20`
  * `1 <= p.length <= 20`
  * `s` contains only lowercase English letters.
  * `p` contains only lowercase English letters, `'.'`, and `'*'`.
  * It is guaranteed for each appearance of the character `'*'`, there will be a previous valid character to match.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0010_RegularExpressionMatching_Approach1_test.py`](../../../../../../test/python/dp/lc_0010_regular_expression_matching/Solution0010_RegularExpressionMatching_Approach1_test.py) · [`Solution0010_RegularExpressionMatching_Approach2_test.py`](../../../../../../test/python/dp/lc_0010_regular_expression_matching/Solution0010_RegularExpressionMatching_Approach2_test.py) · [`Solution0010_RegularExpressionMatching_Approach3_test.py`](../../../../../../test/python/dp/lc_0010_regular_expression_matching/Solution0010_RegularExpressionMatching_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0010_RegularExpressionMatching_Approach1.py`](./Solution0010_RegularExpressionMatching_Approach1.py)

```python
class Solution0010_RegularExpressionMatching_Approach1(object):
    def isMatch(self, text: str, pattern: str) -> bool:
        if not pattern:
            return not text

        first_match = bool(text) and pattern[0] in {text[0], "."}

        if len(pattern) >= 2 and pattern[1] == "*":
            return (
                self.isMatch(text, pattern[2:])
                or first_match
                and self.isMatch(text[1:], pattern)
            )
        else:
            return first_match and self.isMatch(text[1:], pattern[1:])
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0010_RegularExpressionMatching_Approach2.py`](./Solution0010_RegularExpressionMatching_Approach2.py)

```python
class Solution0010_RegularExpressionMatching_Approach2(object):
    def isMatch(self, text: str, pattern: str) -> bool:
        memo = {}

        def dp(i: int, j: int) -> bool:
            if (i, j) not in memo:
                if j == len(pattern):
                    ans = i == len(text)
                else:
                    first_match = i < len(text) and pattern[j] in {text[i], "."}
                    if j + 1 < len(pattern) and pattern[j + 1] == "*":
                        ans = dp(i, j + 2) or first_match and dp(i + 1, j)
                    else:
                        ans = first_match and dp(i + 1, j + 1)

                memo[i, j] = ans
            return memo[i, j]

        return dp(0, 0)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0010_RegularExpressionMatching_Approach3.py`](./Solution0010_RegularExpressionMatching_Approach3.py)

```python
class Solution0010_RegularExpressionMatching_Approach3(object):
    def isMatch(self, text: str, pattern: str) -> bool:
        dp = [[False] * (len(pattern) + 1) for _ in range(len(text) + 1)]

        dp[-1][-1] = True
        for i in range(len(text), -1, -1):
            for j in range(len(pattern) - 1, -1, -1):
                first_match = i < len(text) and pattern[j] in {text[i], "."}
                if j + 1 < len(pattern) and pattern[j + 1] == "*":
                    dp[i][j] = dp[i][j + 2] or first_match and dp[i + 1][j]
                else:
                    dp[i][j] = first_match and dp[i + 1][j + 1]

        return dp[0][0]
```
