[← Back to Trees & Tries](../../README.md)

# 🧩 #2193 — Minimum Number of Moves to Make Palindrome (Python)

## 📖 Problem Statement

You are given a string `s` consisting only of lowercase English letters.

In one **move** , you can select any two **adjacent** characters of `s` and swap them.

Return _the**minimum number of moves** needed to make_ `s` _a palindrome_.

**Note** that the input will be generated such that `s` can always be converted to a palindrome.

**Example 1:**
    
    
    **Input:** s = "aabb"
    **Output:** 2
    **Explanation:**
    We can obtain two palindromes from s, "abba" and "baab". 
    - We can obtain "abba" from s in 2 moves: "a _**ab**_ b" -> "ab _**ab**_ " -> "abba".
    - We can obtain "baab" from s in 2 moves: "a _**ab**_ b" -> "_**ab**_ ab" -> "baab".
    Thus, the minimum number of moves needed to make s a palindrome is 2.
    

**Example 2:**
    
    
    **Input:** s = "letelt"
    **Output:** 2
    **Explanation:**
    One of the palindromes we can obtain from s in 2 moves is "lettel".
    One of the ways we can obtain it is "lete _**lt**_ " -> "let _**et**_ l" -> "lettel".
    Other palindromes such as "tleelt" can also be obtained in 2 moves.
    It can be shown that it is not possible to obtain a palindrome in less than 2 moves.
    

**Constraints:**

  * `1 <= s.length <= 2000`
  * `s` consists only of lowercase English letters.
  * `s` can be converted to a palindrome using a finite number of moves.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2193_MinimumNumberOfMovesToMakePalindrome_test.py`](../../../../../../test/python/trees/lc_2193_minimum_number_of_moves_to_make_palindrome/Solution2193_MinimumNumberOfMovesToMakePalindrome_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution2193_MinimumNumberOfMovesToMakePalindrome.py`](./Solution2193_MinimumNumberOfMovesToMakePalindrome.py)

```python
class Solution2193_MinimumNumberOfMovesToMakePalindrome:
    def minMovesToMakePalindrome(self, s: str) -> int:
        s =list(s)
        i = 0
        n = len(s)-1
        ans = 0
        while i<n:
            k = n
            while k > i and s[k] != s[i]:
                k -= 1
            if k == i:
                s[i], s[i+1] = s[i+1], s[i]
                ans += 1
            else:
                while k < n:
                    s[k], s[k+1] = s[k+1], s[k]
                    k += 1
                    ans += 1
                i += 1
                n -= 1
        return ans
```
