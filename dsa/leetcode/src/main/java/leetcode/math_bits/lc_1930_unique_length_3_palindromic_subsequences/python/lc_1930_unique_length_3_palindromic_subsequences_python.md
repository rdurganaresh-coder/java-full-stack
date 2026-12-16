[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1930 — Unique Length-3 Palindromic Subsequences (Python)

## 📖 Problem Statement

Given a string `s`, return _the number of**unique palindromes of length three** that are a **subsequence** of _`s`.

Note that even if there are multiple ways to obtain the same subsequence, it is still only counted **once**.

A **palindrome** is a string that reads the same forwards and backwards.

A **subsequence** of a string is a new string generated from the original string with some characters (can be none) deleted without changing the relative order of the remaining characters.

  * For example, `"ace"` is a subsequence of `"_a_ b _c_ d _e_ "`.



**Example 1:**
    
    
    **Input:** s = "aabca"
    **Output:** 3
    **Explanation:** The 3 palindromic subsequences of length 3 are:
    - "aba" (subsequence of "_a_ a _b_ c _a_ ")
    - "aaa" (subsequence of "_aa_ bc _a_ ")
    - "aca" (subsequence of "_a_ ab _ca_ ")
    

**Example 2:**
    
    
    **Input:** s = "adc"
    **Output:** 0
    **Explanation:** There are no palindromic subsequences of length 3 in "adc".
    

**Example 3:**
    
    
    **Input:** s = "bbcbaba"
    **Output:** 4
    **Explanation:** The 4 palindromic subsequences of length 3 are:
    - "bbb" (subsequence of "_bb_ c _b_ aba")
    - "bcb" (subsequence of "_b_ b _cb_ aba")
    - "bab" (subsequence of "_b_ bcb _ab_ a")
    - "aba" (subsequence of "bbcb _aba_ ")
    

**Constraints:**

  * `3 <= s.length <= 10^5`
  * `s` consists of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1930_UniqueLength3PalindromicSubsequences_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1930_unique_length_3_palindromic_subsequences/Solution1930_UniqueLength3PalindromicSubsequences_Approach1_test.py) · [`Solution1930_UniqueLength3PalindromicSubsequences_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1930_unique_length_3_palindromic_subsequences/Solution1930_UniqueLength3PalindromicSubsequences_Approach2_test.py) · [`Solution1930_UniqueLength3PalindromicSubsequences_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1930_unique_length_3_palindromic_subsequences/Solution1930_UniqueLength3PalindromicSubsequences_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1930_UniqueLength3PalindromicSubsequences_Approach1.py`](./Solution1930_UniqueLength3PalindromicSubsequences_Approach1.py)

```python
class Solution1930_UniqueLength3PalindromicSubsequences_Approach1:
    def countPalindromicSubsequence(self, s: str) -> int:
        letters = set(s)
        ans = 0

        for letter in letters:
            i, j = s.index(letter), s.rindex(letter)
            between = set()

            for k in range(i + 1, j):
                between.add(s[k])

            ans += len(between)

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1930_UniqueLength3PalindromicSubsequences_Approach2.py`](./Solution1930_UniqueLength3PalindromicSubsequences_Approach2.py)

```python
class Solution1930_UniqueLength3PalindromicSubsequences_Approach2:
    def countPalindromicSubsequence(self, s: str) -> int:
        return sum([len(set(s[s.index(letter)+1:s.rindex(letter)])) for letter in set(s)])
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1930_UniqueLength3PalindromicSubsequences_Approach3.py`](./Solution1930_UniqueLength3PalindromicSubsequences_Approach3.py)

```python
class Solution1930_UniqueLength3PalindromicSubsequences_Approach3:
    def countPalindromicSubsequence(self, s: str) -> int:
        first = [-1] * 26
        last = [-1] * 26

        for i in range(len(s)):
            curr = ord(s[i]) - ord("a")
            if first[curr] == -1:
                first[curr] = i

            last[curr] = i

        ans = 0
        for i in range(26):
            if first[i] == -1:
                continue

            between = set()
            for j in range(first[i] + 1, last[i]):
                between.add(s[j])

            ans += len(between)

        return ans
```
