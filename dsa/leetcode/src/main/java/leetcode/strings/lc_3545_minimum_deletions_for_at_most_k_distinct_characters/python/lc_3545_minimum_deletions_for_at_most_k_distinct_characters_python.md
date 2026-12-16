[← Back to Strings](../../README.md)

# 🧩 #3545 — Minimum Deletions for At Most K Distinct Characters (Python)

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters, and an integer `k`.

Your task is to delete some (possibly none) of the characters in the string so that the number of **distinct** characters in the resulting string is **at most** `k`.

Return the **minimum** number of deletions required to achieve this.

**Example 1:**

**Input:** s = "abc", k = 2

**Output:** 1

**Explanation:**

  * `s` has three distinct characters: `'a'`, `'b'` and `'c'`, each with a frequency of 1.
  * Since we can have at most `k = 2` distinct characters, remove all occurrences of any one character from the string.
  * For example, removing all occurrences of `'c'` results in at most `k` distinct characters. Thus, the answer is 1.



**Example 2:**

**Input:** s = "aabb", k = 2

**Output:** 0

**Explanation:**

  * `s` has two distinct characters (`'a'` and `'b'`) with frequencies of 2 and 2, respectively.
  * Since we can have at most `k = 2` distinct characters, no deletions are required. Thus, the answer is 0.



**Example 3:**

**Input:** s = "yyyzz", k = 1

**Output:** 2

**Explanation:**

  * `s` has two distinct characters (`'y'` and `'z'`) with frequencies of 3 and 2, respectively.
  * Since we can have at most `k = 1` distinct character, remove all occurrences of any one character from the string.
  * Removing all `'z'` results in at most `k` distinct characters. Thus, the answer is 2.



**Constraints:**

  * `1 <= s.length <= 16`
  * `1 <= k <= 16`
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach1_test.py`](../../../../../../test/python/strings/lc_3545_minimum_deletions_for_at_most_k_distinct_characters/Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach1_test.py) · [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2_test.py`](../../../../../../test/python/strings/lc_3545_minimum_deletions_for_at_most_k_distinct_characters/Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2_test.py) · [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3_test.py`](../../../../../../test/python/strings/lc_3545_minimum_deletions_for_at_most_k_distinct_characters/Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach1.py`](./Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach1.py)

```python
class Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach1:
    def minDeletion(self, s: str, k: int) -> int:
        cnt = sorted(Counter(s).values(), reverse=True)
        return len(s) - sum(cnt[:k])
```

### 🐍 Python 2: Python3 || 2 lines,  nsmallest  || T/S: 99% / 76% — [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2.py`](./Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2.py)

#### 📝 Explanation

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(s)`.

[https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/submissions/1631149612/](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/submissions/1631149612/)

_Explanation source: [original post](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/solutions/6734596/)_

```python
class Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2:
    def minDeletion(self, s: str, k: int) -> int:

        ctr = defaultdict(int)
        for ch in s: ctr[ch]+= 1

        return sum(nsmallest(len(ctr) - k, ctr.values()))
```

### 🐍 Python 3: py one line — [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3.py`](./Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3.py)

```python
class Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3:
    def minDeletion(self, s: str, k: int) -> int:
        return sum(sorted(Counter(s).values())[:-k])
```
