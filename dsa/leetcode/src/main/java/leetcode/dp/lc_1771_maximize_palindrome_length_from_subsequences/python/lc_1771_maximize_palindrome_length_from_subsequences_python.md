[← Back to Dynamic Programming](../../README.md)

# 🧩 #1771 — Maximize Palindrome Length From Subsequences (Python)

## 📖 Problem Statement

You are given two strings, `word1` and `word2`. You want to construct a string in the following manner:

  * Choose some **non-empty** subsequence `subsequence1` from `word1`.
  * Choose some **non-empty** subsequence `subsequence2` from `word2`.
  * Concatenate the subsequences: `subsequence1 + subsequence2`, to make the string.



Return _the**length** of the longest **palindrome** that can be constructed in the described manner. _If no palindromes can be constructed, return `0`.

A **subsequence** of a string `s` is a string that can be made by deleting some (possibly none) characters from `s` without changing the order of the remaining characters.

A **palindrome** is a string that reads the same forward as well as backward.

**Example 1:**
    
    
    **Input:** word1 = "cacb", word2 = "cbba"
    **Output:** 5
    **Explanation:** Choose "ab" from word1 and "cba" from word2 to make "abcba", which is a palindrome.

**Example 2:**
    
    
    **Input:** word1 = "ab", word2 = "ab"
    **Output:** 3
    **Explanation:** Choose "ab" from word1 and "a" from word2 to make "aba", which is a palindrome.

**Example 3:**
    
    
    **Input:** word1 = "aa", word2 = "bb"
    **Output:** 0
    **Explanation:** You cannot construct a palindrome from the described method, so return 0.

**Constraints:**

  * `1 <= word1.length, word2.length <= 1000`
  * `word1` and `word2` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1771_MaximizePalindromeLengthFromSubsequences_Approach1_test.py`](../../../../../../test/python/dp/lc_1771_maximize_palindrome_length_from_subsequences/Solution1771_MaximizePalindromeLengthFromSubsequences_Approach1_test.py) · [`Solution1771_MaximizePalindromeLengthFromSubsequences_Approach2_test.py`](../../../../../../test/python/dp/lc_1771_maximize_palindrome_length_from_subsequences/Solution1771_MaximizePalindromeLengthFromSubsequences_Approach2_test.py) · [`Solution1771_MaximizePalindromeLengthFromSubsequences_Approach3_test.py`](../../../../../../test/python/dp/lc_1771_maximize_palindrome_length_from_subsequences/Solution1771_MaximizePalindromeLengthFromSubsequences_Approach3_test.py)

### 🐍 Python 1: Maximize Palindrome Length From Subsequences — DP & Longest Palindromic Subsequence Optimization. — [`Solution1771_MaximizePalindromeLengthFromSubsequences_Approach1.py`](./Solution1771_MaximizePalindromeLengthFromSubsequences_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-palindrome-length-from-subsequences/solutions/8132798/)_

```python
class Solution1771_MaximizePalindromeLengthFromSubsequences_Approach1:
    def longestPalindrome(self, word1: str, word2: str) -> int:

        @cache
        def fn(lo, hi):
            """Return length of longest palindromic subsequence."""
            if lo >= hi: return int(lo == hi)
            if word[lo] == word[hi]: return 2 + fn(lo+1, hi-1)
            return max(fn(lo+1, hi), fn(lo, hi-1))

        ans = 0
        word = word1 + word2
        for x in ascii_lowercase: 
            i = word1.find(x) 
            j = word2.rfind(x)
            if i != -1 and j != -1: ans = max(ans, fn(i, j + len(word1)))
        return ans
```

### 🐍 Python 2: A simple solution based on Longest Palindromic Subsequence (LC 516) — [`Solution1771_MaximizePalindromeLengthFromSubsequences_Approach2.py`](./Solution1771_MaximizePalindromeLengthFromSubsequences_Approach2.py)

#### 📝 Explanation

**Intuition**

The key insight is if you concatenate the two words upfront and pick palindromic subsequences, all you have to do is check if the subsequence you chose has an ending on either side of the join index (this implies that the final concatenated combination will have at least 1 char from both words).

**Complexity**

O(n^2) in both dimensions, time and space.

_Explanation source: [original post](https://leetcode.com/problems/maximize-palindrome-length-from-subsequences/solutions/8345206/)_

```python
class Solution1771_MaximizePalindromeLengthFromSubsequences_Approach2:
    def longestPalindrome(self, word1: str, word2: str) -> int:

        # palindrome
        # dp[i][j] == len of longest palindrome within i,j
        # if w[i] == w[j] => dp[i][j] = ...

        # insight: you can just start off with concatenation, and ensure that i and j are on separate sides of the concat index?
        # => requires another if check, but this is cheap
        # => time and space complexity unchanged

        n = len(word1) + len(word2)
        w = word1 + word2
        split_i = len(word1) # i >= split_t => inside word 2
        dp = [[0] * n for _ in range(n)]
        ans = 0

        for i in range(n):
            dp[i][i] = 1

        for l in range(1,n):
            for i in range(n-l):
                j = i + l
                if j - i == 1:
                    dp[i][j] = 2 if w[i] == w[j] else 1 

                    if i < split_i and j >= split_i:
                        ans = max(ans, dp[i][j]) # edge case here if i,j are just on the split cutoff it could get tracked as +1 even if they don't form a palindrome crossing the border
                elif w[i] == w[j]:
                    dp[i][j] = 2 + dp[i+1][j-1]

                    if i < split_i and j >= split_i:
                        ans = max(ans, dp[i][j])
                else:
                    dp[i][j] = max(dp[i+1][j], dp[i][j-1])


        # catch edge case
        return ans if ans != 1 else 0
```

### 🐍 Python 3: Python (Simple DP) — [`Solution1771_MaximizePalindromeLengthFromSubsequences_Approach3.py`](./Solution1771_MaximizePalindromeLengthFromSubsequences_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-palindrome-length-from-subsequences/solutions/7517583/)_

```python
class Solution1771_MaximizePalindromeLengthFromSubsequences_Approach3:
    def longestPalindrome(self, word1, word2):
        word = word1 + word2 

        @lru_cache(None)
        def function(low,high):
            if low > high:
                return 0 

            if low == high:
                return 1 

            if word[low] == word[high]:
                return 2 + function(low+1,high-1)

            return max(function(low+1,high),function(low,high-1))


        max_val, word = 0, word1 + word2 

        for x in "abcdefghijklmnopqrstuvwxyz":
            i = word1.find(x)
            j = word2.rfind(x)

            if i != -1 and j != -1:
                max_val = max(max_val,function(i,j+len(word1)))

        return max_val
```
