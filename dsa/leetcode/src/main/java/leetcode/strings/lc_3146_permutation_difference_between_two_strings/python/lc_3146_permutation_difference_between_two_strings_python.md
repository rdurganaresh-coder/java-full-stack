[← Back to Strings](../../README.md)

# 🧩 #3146 — Permutation Difference between Two Strings (Python)

## 📖 Problem Statement

You are given two strings `s` and `t` such that every character occurs **at most** once in `s` and `t` is a **permutation** of `s`.

The **permutation difference** between `s` and `t` is defined as the **sum** of the **absolute difference** between the index of the occurrence of each character in `s` and the index of the occurrence of the same character in `t`.

Return the **permutation difference** between `s` and `t`.

**Example 1:**

**Input:** s = "abc", t = "bac"

**Output:** 2

**Explanation:**

For `s = "abc"` and `t = "bac"`, the permutation difference of `s` and `t` is equal to the sum of:

  * The absolute difference between the index of the occurrence of `"a"` in `s` and the index of the occurrence of `"a"` in `t`.
  * The absolute difference between the index of the occurrence of `"b"` in `s` and the index of the occurrence of `"b"` in `t`.
  * The absolute difference between the index of the occurrence of `"c"` in `s` and the index of the occurrence of `"c"` in `t`.



That is, the permutation difference between `s` and `t` is equal to `|0 - 1| + |1 - 0| + |2 - 2| = 2`.

**Example 2:**

**Input:** s = "abcde", t = "edbac"

**Output:** 12

**Explanation:** The permutation difference between `s` and `t` is equal to `|0 - 3| + |1 - 2| + |2 - 4| + |3 - 1| + |4 - 0| = 12`.

**Constraints:**

  * `1 <= s.length <= 26`
  * Each character occurs at most once in `s`.
  * `t` is a permutation of `s`.
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3146_PermutationDifferenceBetweenTwoStrings_test.py`](../../../../../../test/python/strings/lc_3146_permutation_difference_between_two_strings/Solution3146_PermutationDifferenceBetweenTwoStrings_test.py)

### 🐍 Python 1: O(n) || Hashmap — [`Solution3146_PermutationDifferenceBetweenTwoStrings.py`](./Solution3146_PermutationDifferenceBetweenTwoStrings.py)

#### 📝 Explanation

**Intuition**

- Use a map to store indices of characters of either string.
- Iterative over the other string and add to the answer, the absolute difference of indices of both character.
<!-- Describe your first thoughts on how to solve this problem. -->

<!-- # Approach -->
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/permutation-difference-between-two-strings/solutions/5145646/)_

```python
class Solution3146_PermutationDifferenceBetweenTwoStrings:
    def findPermutationDifference(self, s: str, t: str) -> int:
        mp = {}
        for i in range(len(t)):
            mp[t[i]] = i
        res = 0
        for i in range(len(s)):
            res += abs(i - mp[s[i]])
        return res
```
