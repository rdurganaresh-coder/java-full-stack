[← Back to Dynamic Programming](../../README.md)

# 🧩 #2911 — Minimum Changes to Make K Semi-palindromes (Python)

## 📖 Problem Statement

Given a string `s` and an integer `k`, partition `s` into `k` **substrings** such that the letter changes needed to make each substring a **semi-palindrome** are minimized.

Return the _**minimum** number of letter changes_ required _._

A **semi-palindrome** is a special type of string that can be divided into **palindromes** based on a repeating pattern. To check if a string is a semi-palindrome:​

  1. Choose a positive divisor `d` of the string's length. `d` can range from `1` up to, but not including, the string's length. For a string of length `1`, it does not have a valid divisor as per this definition, since the only divisor is its length, which is not allowed.
  2. For a given divisor `d`, divide the string into groups where each group contains characters from the string that follow a repeating pattern of length `d`. Specifically, the first group consists of characters at positions `1`, `1 + d`, `1 + 2d`, and so on; the second group includes characters at positions `2`, `2 + d`, `2 + 2d`, etc.
  3. The string is considered a semi-palindrome if each of these groups forms a palindrome.



Consider the string `"abcabc"`:

  * The length of `"abcabc"` is `6`. Valid divisors are `1`, `2`, and `3`.
  * For `d = 1`: The entire string `"abcabc"` forms one group. Not a palindrome.
  * For `d = 2`: 
    * Group 1 (positions `1, 3, 5`): `"acb"`
    * Group 2 (positions `2, 4, 6`): `"bac"`
    * Neither group forms a palindrome.
  * For `d = 3`: 
    * Group 1 (positions `1, 4`): `"aa"`
    * Group 2 (positions `2, 5`): `"bb"`
    * Group 3 (positions `3, 6`): `"cc"`
    * All groups form palindromes. Therefore, `"abcabc"` is a semi-palindrome.



**Example 1:**

**Input:** s = "abcac", k = 2 

**Output:** 1 

**Explanation:** Divide `s` into `"ab"` and `"cac"`. `"cac"` is already semi-palindrome. Change `"ab"` to `"aa"`, it becomes semi-palindrome with `d = 1`.

**Example 2:**

**Input:** s = "abcdef", k = 2 

**Output:** 2 

**Explanation:** Divide `s` into substrings `"abc"` and `"def"`. Each needs one change to become semi-palindrome.

**Example 3:**

**Input:** s = "aabbaa", k = 3 

**Output:** 0 

**Explanation:** Divide `s` into substrings `"aa"`, `"bb"` and `"aa"`. All are already semi-palindromes.

**Constraints:**

  * `2 <= s.length <= 200`
  * `1 <= k <= s.length / 2`
  * `s` contains only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1_test.py`](../../../../../../test/python/dp/lc_2911_minimum_changes_to_make_k_semi_palindromes/Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1_test.py) · [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2_test.py`](../../../../../../test/python/dp/lc_2911_minimum_changes_to_make_k_semi_palindromes/Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2_test.py) · [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach3_test.py`](../../../../../../test/python/dp/lc_2911_minimum_changes_to_make_k_semi_palindromes/Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1.py`](./Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1.py)

```python
def segmentCost(s: str, l: int, m: int, factors: list) -> int:
    best = m
    for d in factors[m]:
        groups = m // d  # Each group contains groups characters
        changes = 0
        for offset in range(d):
            for t in range(
                groups // 2
            ):  # Pair characters from opposite ends of the group
                if (
                    s[l + offset + t * d]
                    != s[l + offset + (groups - 1 - t) * d]
                ):
                    changes += 1
        best = min(best, changes)
    return best


class Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1:
    def minimumChanges(self, s: str, k: int) -> int:
        n = len(s)
        factors = [[] for _ in range(n + 1)]
        # Precompute the proper divisors of each number
        for d in range(1, n // 2 + 1):
            for m in range(d * 2, n + 1, d):
                factors[m].append(d)
        cost = [[0] * n for _ in range(n)]
        for l in range(n - 1):
            for r in range(
                l + 1, n
            ):  # Each substring must have length at least 2
                cost[l][r] = segmentCost(s, l, r - l + 1, factors)

        @cache
        def solve(seg: int, start: int) -> int:
            if seg == 1:  # Only one segment remains
                return cost[start][n - 1]
            limit = (
                n - 1 - 2 * (seg - 1)
            )  # Leave room for seg-1 segments after the first segment
            return min(
                cost[start][e] + solve(seg - 1, e + 1)
                for e in range(start + 1, limit + 1)
            )

        return solve(k, 0)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2.py`](./Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2.py)

```python
def segmentCost(s: str, l: int, m: int, factors: list) -> int:
    best = m
    for d in factors[m]:
        groups = m // d  # Each group contains groups characters
        changes = 0
        for offset in range(d):
            for t in range(
                groups // 2
            ):  # Pair characters from opposite ends of the group
                if (
                    s[l + offset + t * d]
                    != s[l + offset + (groups - 1 - t) * d]
                ):
                    changes += 1
        best = min(best, changes)
    return best


class Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2:
    def minimumChanges(self, s: str, k: int) -> int:
        n = len(s)
        factors = [[] for _ in range(n + 1)]
        # Precompute the proper divisors of each number
        for d in range(1, n // 2 + 1):
            for m in range(d * 2, n + 1, d):
                factors[m].append(d)
        cost = [[0] * n for _ in range(n)]
        for l in range(n - 1):
            for r in range(
                l + 1, n
            ):  # Each substring must have length at least 2
                cost[l][r] = segmentCost(s, l, r - l + 1, factors)

        prev = [cost[start][n - 1] for start in range(n)]  # The case seg = 1
        for seg in range(
            2, k + 1
        ):  # Increase the number of segments from 2 to k
            cur = [n] * n
            limit = n - 1 - 2 * (seg - 1)
            for start in range(
                n - 2 * seg + 1
            ):  # Leave at least 2*seg characters
                cur[start] = min(
                    cost[start][e] + prev[e + 1]
                    for e in range(start + 1, limit + 1)
                )
            prev = cur
        return prev[0]
```

### 🐍 Python 3: ✅ Think in Blocks, Not Groups | Peel Pairs, Cut in Rounds | Beats 100% — [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach3.py`](./Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach3.py)

#### 📝 Explanation

**What We Need to Do**

Cut  into exactly  pieces, then change as few letters as possible so that every piece becomes a semi-palindrome. That's two separate questions:
1. How many changes does one piece need?
2. Where should the cuts go so that the total is smallest?

**The Cost of One Piece**

**Semi-palindromes in blocks.**
Pick a  that divides the piece's length, with , and cut the piece into blocks of . Every group (every -th letter) has one letter in each block. So a group's first letter is in the first block and its last letter is in the last block. All groups are palindromes exactly when the first block matches the last block letter by letter, the second block matches the second-to-last, and so on:

**Peel the outer pair of blocks, then repeat inside.**
Zero blocks or one block left costs nothing.

**List the valid  once.**
The valid  depend only on the length, so each  goes to every multiple from  on, which keeps :

**A piece takes its best .**
A single letter gets an empty list, so every piece needs at least 2 letters.

**Cutting into k Pieces**

Keep , the fewest changes for  cut into the pieces placed so far. Before the first piece only the empty prefix exists, at no cost: .

**Every piece needs 2 letters.**
The pieces placed so far need at least  letters, and the  still to come need 2 each after the cut:

These limits also make the extremes cheap:  is a single , and  leaves exactly one spot for every cut.

**Place the pieces one by one.**
Each new piece  starts at an old cut  and gets at least 2 letters:

**The last piece ends at .**
After  pieces every cut is at most , so any of them can start it.

**Complexity**

**Time** $$O(n^3)$$: the block comparisons over all pieces and divisors add up to at most about $$n^3 / 10$$ letters, and each of the  rounds tries at most $$(n - 2k + 1)^2$$ pairs of a cut and an end.
**Space** $$O(n^2 \log n)$$ for the cached  values.

**Bonus: Every Start at Once | Beats 100%**

[63ms](https://leetcode.com/problems/minimum-changes-to-make-k-semi-palindromes/submissions/2197502563/) vs [295ms](https://leetcode.com/problems/minimum-changes-to-make-k-semi-palindromes/submissions/2197503017/) main, both beat 100%

**Every start at once.**
The pieces and the rounds stay the same. Each step now handles every start of one length together, so the loops run inside  in C.

**Outer pairs from prefix counts.**
The outer pair of blocks compares letters  apart. Count the mismatches at every distance once, as prefix sums, and each outer pair becomes one subtraction:

**Peel from the inside out.**
Start from the free middle, nothing or a single block, and wrap one more pair of blocks at each step. Every length keeps its best :

**Rounds by length.**
For one length, the old cuts are one slice of , and their ends are the same slice shifted by that length. Lengths stop at : the longest piece leaves 2 letters for each of the others.

**One piece needs no table.**
With  compare  with its blocks in reverse order. Every mismatched pair shows up twice:

**Complexity**

**Time** $$O(n^3)$$ at worst: $$O(n^2 \log n)$$ for the table and $$O(k \cdot (n - 2k)^2)$$ for the rounds, but only $$O(n^2)$$ steps in Python.
**Space** $$O(n^2)$$ for the prefix counts and the cost table.

_Explanation source: [original post](https://leetcode.com/problems/minimum-changes-to-make-k-semi-palindromes/solutions/8615226/)_

```python
class Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach3:
    def minimumChanges(self, s: str, k: int) -> int:
        n = len(s)
        divisors = [[] for _ in range(n + 1)]  # divisors[length]: every d < length that divides it
        for d in range(1, n):
            for length in range(2 * d, n + 1, d):
                divisors[length].append(d)

        @cache
        def peel(i: int, j: int, d: int) -> int:  # s[i:j] in blocks of d: the outer pair of blocks, then the inside
            if j - i <= d:
                return 0  # no blocks or a single block: nothing to pair
            return sum(map(ne, s[i:i + d], s[j - d:j])) + peel(i + d, j - d, d)

        @cache
        def cost(i: int, j: int) -> int:  # changes to make s[i:j] a semi-palindrome
            return min(peel(i, j, d) for d in divisors[j - i])

        best = {0: 0}  # best[j]: the fewest changes for s[:j] cut into the pieces placed so far
        for pieces in range(1, k):  # every piece but the last
            room = range(2 * pieces, n - 2 * (k - pieces) + 1)  # 2 letters for each piece, placed or still to come
            best = {j: min(best[i] + cost(i, j) for i in best if i <= j - 2) for j in room}
        return min(best[i] + cost(i, n) for i in best)  # the last piece ends at n
```
