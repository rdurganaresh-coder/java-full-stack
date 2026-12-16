[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3297 — Count Substrings That Can Be Rearranged to Contain a String I (Python)

## 📖 Problem Statement

You are given two strings `word1` and `word2`.

A string `x` is called **valid** if `x` can be rearranged to have `word2` as a prefix.

Return the total number of **valid** substrings of `word1`.

**Example 1:**

**Input:** word1 = "bcca", word2 = "abc"

**Output:** 1

**Explanation:**

The only valid substring is `"bcca"` which can be rearranged to `"abcc"` having `"abc"` as a prefix.

**Example 2:**

**Input:** word1 = "abcabc", word2 = "abc"

**Output:** 10

**Explanation:**

All the substrings except substrings of size 1 and size 2 are valid.

**Example 3:**

**Input:** word1 = "abcabc", word2 = "aaabc"

**Output:** 0

**Constraints:**

  * `1 <= word1.length <= 10^5`
  * `1 <= word2.length <= 10^4`
  * `word1` and `word2` consist only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3297_CountSubstringsThatCanBeRearrangedToContainAStringI_test.py`](../../../../../../test/python/two_pointers/lc_3297_count_substrings_that_can_be_rearranged_to_contain_a_string_i/Solution3297_CountSubstringsThatCanBeRearrangedToContainAStringI_test.py)

### 🐍 Python 1: easy solution — [`Solution3297_CountSubstringsThatCanBeRearrangedToContainAStringI.py`](./Solution3297_CountSubstringsThatCanBeRearrangedToContainAStringI.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
use sliding window with a dictionary

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-that-can-be-rearranged-to-contain-a-string-i/solutions/6570592/)_

```python
class Solution3297_CountSubstringsThatCanBeRearrangedToContainAStringI:
    def validSubstringCount(self, word1: str, word2: str) -> int:
        l = 0
        d = Counter()
        key = Counter(word2)
        res = 0
        for r in range(len(word1)):
            d[word1[r]] += 1
            while d >= key and l <= r:
                res += (len(word1) - r)
                d[word1[l]] -= 1
                if d[word1[l]] == 0:
                    del d[word1[l]]
                l += 1
        return res
```
