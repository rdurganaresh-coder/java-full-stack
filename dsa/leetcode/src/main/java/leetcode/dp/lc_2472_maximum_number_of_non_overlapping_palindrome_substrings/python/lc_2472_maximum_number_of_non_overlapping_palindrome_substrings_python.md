[← Back to Dynamic Programming](../../README.md)

# 🧩 #2472 — Maximum Number of Non-overlapping Palindrome Substrings (Python)

## 📖 Problem Statement

You are given a string `s` and a **positive** integer `k`.

Select a set of **non-overlapping** substrings from the string `s` that satisfy the following conditions:

  * The **length** of each substring is **at least** `k`.
  * Each substring is a **palindrome**.



Return _the**maximum** number of substrings in an optimal selection_.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "abaccdbbd", k = 3
    **Output:** 2
    **Explanation:** We can select the substrings underlined in s = "_**aba**_ cc _**dbbd**_ ". Both "aba" and "dbbd" are palindromes and have a length of at least k = 3.
    It can be shown that we cannot find a selection with more than two valid substrings.
    

**Example 2:**
    
    
    **Input:** s = "adbcda", k = 2
    **Output:** 0
    **Explanation:** There is no palindrome substring of length at least 2 in the string.
    

**Constraints:**

  * `1 <= k <= s.length <= 2000`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1_test.py`](../../../../../../test/python/dp/lc_2472_maximum_number_of_non_overlapping_palindrome_substrings/Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1_test.py) · [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2_test.py`](../../../../../../test/python/dp/lc_2472_maximum_number_of_non_overlapping_palindrome_substrings/Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2_test.py) · [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3_test.py`](../../../../../../test/python/dp/lc_2472_maximum_number_of_non_overlapping_palindrome_substrings/Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1.py`](./Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1.py)

```python
class Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach1:
    def maxPalindromes(self, s: str, k: int) -> int:
        n = len(s)
        is_palindrome = [[False] * n for _ in range(n)]

        for length in range(1, n + 1):
            for left in range(n - length + 1):
                right = left + length - 1
                is_palindrome[left][right] = s[left] == s[right] and (
                    length <= 2 or is_palindrome[left + 1][right - 1]
                )

        dp = [0] * (n + 1)
        for i in range(1, n + 1):
            dp[i] = dp[i - 1]
            for j in range(i - k + 1):
                if is_palindrome[j][i - 1]:
                    dp[i] = max(dp[i], dp[j] + 1)

        return dp[n]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2.py`](./Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2.py)

```python
class Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2:
    def maxPalindromes(self, s: str, k: int) -> int:
        def check(l: int, r: int) -> bool:
            while l < r:
                if s[l] != s[r]:
                    return False
                l += 1
                r -= 1
            return True

        n = len(s)
        ans = 0
        start = 0

        for r in range(k - 1, n):
            l = r - k + 1
            if l >= start and check(l, r):
                ans += 1
                start = r + 1
                continue

            l = r - k
            if l >= start and check(l, r):
                ans += 1
                start = r + 1

        return ans
```

### 🐍 Python 3: Greedy | Sliding Window | Two-Pointers | Palindrome Core | Beats 100% — [`Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3.py`](./Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3.py)

#### 📝 Explanation

**Intuition**

Suppose we find a $palindromic~substring$ with length at least $k$.

{:align=center}

To select as many $non–overlapping$ palindromes as possible, after selecting a valid substring, the next one must start after its last index.

---

Here, the next palindrome has length $5$, which satisfies $k\ge3$.

{:align=center}

However, choosing all $5$ characters may block other potential palindrome.

---

If we take the $minimum~allowed$ length $k$ instead, the palindrome ends earlier, which gives enough characters for possibly another  palindrome.

{:align=center}

---

**Greedy Approach**

Essentially, we can choose the smallest possible palindromic substring with length $k$, as the $“core”$.

- The $core$ can be $virtually~expanded$ to a larger palindrome (before it overlaps).

{:align=center}

- Since the palindromes can be either $even$ or $odd$ in length:
  - Thus, if the next palindromic substring of length $k$ does not exists, we try the next smallest one, $k+1$.

---

**Note**

If we skip the current $core$, the extra space we gain is only its length, which is $k$ or $k+1$.
- Since every $core$ has length at least $k$, that space can fit at most one replacement $core$.
- Therefore, skipping the current $core$ can never increase the total number of palindromes.

---

**Algorithm**

We $repeat$ this process for the remaining suffix of the string:
- If the $current~index$ starts a valid core, we move the $current~index$ to the position immediately after the core to avoid overlap.
- Otherwise, we move to the next $index$.
- Finally, we $return$ the total number of selected cores.

---

**Time Complexity:** $O(k(n-k))$
**Space Complexity:** $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-non-overlapping-palindrome-substrings/solutions/8521949/)_

```python
class Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3:

    def maxPalindromes(self, s: str, k: int) -> int:

        n = len(s)

        if k == 1: return n


        res = i = 0


        while i <= n - k:

            for d in (k, k + 1):

                if i + d <= n and s[i : i + d] == s[i : i + d][::-1]:

                    res += 1

                    i += d

                    break

            else:

                i += 1


        return res
```
