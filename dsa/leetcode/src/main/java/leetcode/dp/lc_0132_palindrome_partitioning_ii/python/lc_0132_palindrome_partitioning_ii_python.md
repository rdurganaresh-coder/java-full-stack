[← Back to Dynamic Programming](../../README.md)

# 🧩 #132 — Palindrome Partitioning II (Python)

## 📖 Problem Statement

Given a string `s`, partition `s` such that every substring of the partition is a palindrome.

Return _the**minimum** cuts needed for a palindrome partitioning of_ `s`.

**Example 1:**
    
    
    **Input:** s = "aab"
    **Output:** 1
    **Explanation:** The palindrome partitioning ["aa","b"] could be produced using 1 cut.
    

**Example 2:**
    
    
    **Input:** s = "a"
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** s = "ab"
    **Output:** 1
    

**Constraints:**

  * `1 <= s.length <= 2000`
  * `s` consists of lowercase English letters only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0132_PalindromePartitioningIi_test.py`](../../../../../../test/python/dp/lc_0132_palindrome_partitioning_ii/Solution0132_PalindromePartitioningIi_test.py)

### 🐍 Python 1: [Using DP🔥] | Beginner Friendly Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0132_PalindromePartitioningIi.py`](./Solution0132_PalindromePartitioningIi.py)

#### 📝 Explanation

**🧠 Intuition**

The problem asks for the minimum number of cuts needed to partition a string such that every resulting substring is a palindrome.

To solve this efficiently, we use a two-step Dynamic Programming approach:

1. **Palindrome Check:** We need to quickly know if any substring `s[i...j]` is a palindrome. We precompute this in a 2D boolean table to avoid redundant  checks.
2. **Minimum Cut Calculation:** We define `dp[i]` as the minimum cuts needed for the prefix `s[0...i]`. To find `dp[i]`, we look for a position `j` such that `s[j+1...i]` is a palindrome. If it is, then the total cuts could be `dp[j] + 1`.

---

**🚀 Approach**

1. **Palindrome Precomputation (`isPal`):**
* A substring `s[start...end]` is a palindrome if:
* The characters at `start` and `end` are the same.
* The inner substring `s[start+1...end-1]` is also a palindrome (or the length is ).

2. **Cut DP (`dp`):**
* Iterate through the string from `i = 0` to `n-1`.
* **Case 1:** If `s[0...i]` is already a palindrome, `dp[i] = 0` (no cuts needed).
* **Case 2:** If not, initialize `dp[i]` with the maximum possible cuts (`i`). Then, check every possible split point `j < i`. If the suffix `s[j+1...i]` is a palindrome, update:
`dp[i] = Math.min(dp[i], dp[j] + 1)`

3. **Result:** Return `dp[n-1]`.

**⚙️ Dry Run Analogy**

Imagine you are cutting a long chocolate bar. You want to cut it into pieces that are all "symmetrical" (palindromes). Before making the last cut to separate the end piece, you check if that end piece is symmetrical. If it is, you look at the minimum cuts you already made for the rest of the bar and just add one more cut.

---

**📈 Complexity**

* **Time complexity:**  — We use  to precompute the palindrome table and  to fill the `dp` array.
* **Space complexity:**  — Required to store the `isPal` boolean matrix.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/palindrome-partitioning-ii/solutions/7579649/)_

```python
class Solution0132_PalindromePartitioningIi:
    def minCut(self, s: str) -> int:
        n = len(s)
        is_pal = [[False] * n for _ in range(n)]
        for end in range(n):
            for start in range(end + 1):
                if s[start] == s[end] and (end - start <= 2 or is_pal[start + 1][end - 1]):
                    is_pal[start][end] = True

        dp = [0] * n
        for i in range(n):
            if is_pal[0][i]:
                dp[i] = 0
            else:
                dp[i] = i
                for j in range(i):
                    if is_pal[j + 1][i]:
                        dp[i] = min(dp[i], dp[j] + 1)
        return dp[n - 1]
```
