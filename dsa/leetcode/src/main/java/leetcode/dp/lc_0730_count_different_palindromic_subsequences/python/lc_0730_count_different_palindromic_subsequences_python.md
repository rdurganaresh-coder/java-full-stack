[← Back to Dynamic Programming](../../README.md)

# 🧩 #730 — Count Different Palindromic Subsequences (Python)

## 📖 Problem Statement

Given a string s, return _the number of different non-empty palindromic subsequences in_ `s`. Since the answer may be very large, return it **modulo** `10^9 + 7`.

A subsequence of a string is obtained by deleting zero or more characters from the string.

A sequence is palindromic if it is equal to the sequence reversed.

Two sequences `a_1, a_2, ...` and `b_1, b_2, ...` are different if there is some `i` for which `a_i != b_i`.

**Example 1:**
    
    
    **Input:** s = "bccb"
    **Output:** 6
    **Explanation:** The 6 different non-empty palindromic subsequences are 'b', 'c', 'bb', 'cc', 'bcb', 'bccb'.
    Note that 'bcb' is counted only once, even though it occurs twice.
    

**Example 2:**
    
    
    **Input:** s = "abcdabcdabcdabcdabcdabcdabcdabcddcbadcbadcbadcbadcbadcbadcbadcba"
    **Output:** 104860361
    **Explanation:** There are 3104860382 different non-empty palindromic subsequences, which is 104860361 modulo 10^9 + 7.
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is either `'a'`, `'b'`, `'c'`, or `'d'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0730_CountDifferentPalindromicSubsequences_test.py`](../../../../../../test/python/dp/lc_0730_count_different_palindromic_subsequences/Solution0730_CountDifferentPalindromicSubsequences_test.py)

### 🐍 Python 1: Count Different Palindromic Subsequences — DP with Interval Expansion & Deduplication Optimization. — [`Solution0730_CountDifferentPalindromicSubsequences.py`](./Solution0730_CountDifferentPalindromicSubsequences.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-different-palindromic-subsequences/solutions/7698675/)_

```python
class Solution0730_CountDifferentPalindromicSubsequences:
    def countPalindromicSubsequences(self, s: str) -> int:

        @lru_cache(None)
        def dp(left: int, rght: int, res = 0):

            for ch in 'abcd':

                l, r = s.find(ch,left,rght), s.rfind(ch,left,rght)

                res+= 0 if l==-1 else 1 if l==r else dp(l+1,r)+2

            return res %1_000_000_007

        return dp(0,len(s))
```
