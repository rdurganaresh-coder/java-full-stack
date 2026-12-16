[← Back to Strings](../../README.md)

# 🧩 #3517 — Smallest Palindromic Rearrangement I (Python)

## 📖 Problem Statement

You are given a **palindromic** string `s`.

Return the **lexicographically smallest** palindromic permutation of `s`.

**Example 1:**

**Input:** s = "z"

**Output:** "z"

**Explanation:**

A string of only one character is already the lexicographically smallest palindrome.

**Example 2:**

**Input:** s = "babab"

**Output:** "abbba"

**Explanation:**

Rearranging `"babab"` → `"abbba"` gives the smallest lexicographic palindrome.

**Example 3:**

**Input:** s = "daccad"

**Output:** "acddca"

**Explanation:**

Rearranging `"daccad"` → `"acddca"` gives the smallest lexicographic palindrome.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.
  * `s` is guaranteed to be palindromic.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3517_SmallestPalindromicRearrangementI_Approach1_test.py`](../../../../../../test/python/strings/lc_3517_smallest_palindromic_rearrangement_i/Solution3517_SmallestPalindromicRearrangementI_Approach1_test.py) · [`Solution3517_SmallestPalindromicRearrangementI_Approach2_test.py`](../../../../../../test/python/strings/lc_3517_smallest_palindromic_rearrangement_i/Solution3517_SmallestPalindromicRearrangementI_Approach2_test.py) · [`Solution3517_SmallestPalindromicRearrangementI_Approach3_test.py`](../../../../../../test/python/strings/lc_3517_smallest_palindromic_rearrangement_i/Solution3517_SmallestPalindromicRearrangementI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3517_SmallestPalindromicRearrangementI_Approach1.py`](./Solution3517_SmallestPalindromicRearrangementI_Approach1.py)

```python
class Solution3517_SmallestPalindromicRearrangementI_Approach1:
    def smallestPalindrome(self, s: str) -> str:
        partition = len(s) // 2

        base = sorted(s[:partition])
        mid = [s[partition]] if len(s) % 2 == 1 else []
        reversed_base = base[::-1]

        return "".join(base + mid + reversed_base)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3517_SmallestPalindromicRearrangementI_Approach2.py`](./Solution3517_SmallestPalindromicRearrangementI_Approach2.py)

```python
class Solution3517_SmallestPalindromicRearrangementI_Approach2:
    def smallestPalindrome(self, s: str) -> str:
        partition = len(s) // 2
        bucket = [0] * 26

        for i in range(partition):
            bucket[ord(s[i]) - 97] += 1

        left = "".join(
            [chr(i + 97) * bucket[i] for i in range(26) if bucket[i] > 0]
        )

        mid = s[partition] if len(s) % 2 != 0 else ""
        right = left[::-1]

        return left + mid + right
```

### 🐍 Python 3: Sort the First Half and Reverse | Counting Sort | Beats 100% — [`Solution3517_SmallestPalindromicRearrangementI_Approach3.py`](./Solution3517_SmallestPalindromicRearrangementI_Approach3.py)

#### 📝 Explanation

---

**Intuition**

Since the input is guaranteed to be $palindromic$:

- By definition, the $first$ and $second$ halves of a $palindrome$ are symmetric (mirrors of each other).
  - Both halves contain the same multiset of characters, so we can safely $ignore$ the second half.
- Hence, we can reduce the problem to $constructing$ the $lexicographically$ $smallest$ first half of $s$.
- Then, we can $reconstruct$ the  $smallest~palindrome$ by appending the mirrored version of this string.

---

$Let:$

$$
\begin{aligned}
s=“cbaddabc”
\end{aligned}
$$

Each $character$ contributes half of its occurrences to the $first~half$.

$$
\begin{aligned}
s=“\underbrace{{cbad}}_{s_{half}}~\leftrightarrow~dabc”
\end{aligned}
$$

- Thus, $sorting$ these characters in $ascending~order$ produces the smallest possible string.

$$
\begin{aligned}
s_{half}&=“cbad”\longrightarrow“\underline{abcd}”\\
\end{aligned}
$$

- Then, we create the $mirrored~version$ by $reversing$ this string:

$$
\begin{aligned}
s'_{half}&=“abcd”\longrightarrow“\underline{dcba}”\\
\end{aligned}
$$

- Finally, we append both $s_{half}$ and  $s'_{half}$ to reconstruct the smallest palindrome:

$$
\begin{aligned}

ans&=“abcd”+“dcba”\\
&=“abcddcba”\\
\end{aligned}
$$

---

**Edge Case**

If the $length$ is $odd$, the $middle$ character is unpaired, and is $fixed$ in the center:
$$
\begin{aligned}
ans&=“cbad\color{orange}x\color{x}dabc”\\
&=“abcd”+“\color{orange}x\color{x}”+“dcba”\\
&=“abcd\color{orange}x\color{x}dcba”\\
\end{aligned}
$$

> Otherwise, the $middle$ character is an $empty~string$.
---

**Essentially**

$$
\begin{aligned}
\boxed{ans=sort(s_{half})+middle+reverse(sort(s_{half}))}
\end{aligned}
$$

---
**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$ $\color{gray}\text{(except for the output)}$

**⇧⇧ UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/smallest-palindromic-rearrangement-i/solutions/8424952/)_

```python
class Solution3517_SmallestPalindromicRearrangementI_Approach3:
    def smallestPalindrome(self, s: str) -> str:
        n = len(s)
        freq = Counter(s[:n >> 1])

        half = "".join(c * freq[c] for c in ascii_lowercase)
        mid = s[n >> 1] if n & 1 else ""

        return half + mid + half[::-1]
```
