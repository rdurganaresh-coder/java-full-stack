[← Back to Strings](../../README.md)

# 🧩 #3137 — Minimum Number of Operations to Make Word K-Periodic (Python)

## 📖 Problem Statement

You are given a string `word` of size `n`, and an integer `k` such that `k` divides `n`.

In one operation, you can pick any two indices `i` and `j`, that are divisible by `k`, then replace the substring of length `k` starting at `i` with the substring of length `k` starting at `j`. That is, replace the substring `word[i..i + k - 1]` with the substring `word[j..j + k - 1]`.

Return _the**minimum** number of operations required to make_ `word` _**k-periodic**_.

We say that `word` is **k-periodic** if there is some string `s` of length `k` such that `word` can be obtained by concatenating `s` an arbitrary number of times. For example, if `word == “ababab”`, then `word` is 2-periodic for `s = "ab"`.

**Example 1:**

**Input:** word = "leetcodeleet", k = 4

**Output:** 1

**Explanation:**

We can obtain a 4-periodic string by picking i = 4 and j = 0. After this operation, word becomes equal to "leetleetleet".

**Example 2:**

**Input:** word = "leetcoleet", k = 2

**Output:** 3

**Explanation:**

We can obtain a 2-periodic string by applying the operations in the table below.

i | j | word  
---|---|---  
0 | 2 | etetcoleet  
4 | 0 | etetetleet  
6 | 0 | etetetetet  
  
**Constraints:**

  * `1 <= n == word.length <= 10^5`
  * `1 <= k <= word.length`
  * `k` divides `word.length`.
  * `word` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic_test.py`](../../../../../../test/python/strings/lc_3137_minimum_number_of_operations_to_make_word_k_periodic/Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic.py`](./Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic.py)

```python
from collections import Counter

class Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic:
    def minimumOperationsToMakeKPeriodic(self, word: str, k: int) -> int:
        n = len(word)
        blocks = [word[i:i+k] for i in range(0, n, k)]
        freq = Counter(blocks)
        return len(blocks) - max(freq.values())
```
