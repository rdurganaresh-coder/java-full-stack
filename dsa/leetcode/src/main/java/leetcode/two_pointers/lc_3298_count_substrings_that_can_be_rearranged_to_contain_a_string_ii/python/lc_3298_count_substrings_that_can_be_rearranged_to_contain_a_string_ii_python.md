[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3298 — Count Substrings That Can Be Rearranged to Contain a String II (Python)

## 📖 Problem Statement

You are given two strings `word1` and `word2`.

A string `x` is called **valid** if `x` can be rearranged to have `word2` as a prefix.

Return the total number of **valid** substrings of `word1`.

**Note** that the memory limits in this problem are **smaller** than usual, so you **must** implement a solution with a _linear_ runtime complexity.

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

  * `1 <= word1.length <= 10^6`
  * `1 <= word2.length <= 10^4`
  * `word1` and `word2` consist only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3298_count_substrings_that_can_be_rearranged_to_contain_a_string_ii/Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach1_test.py) · [`Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3298_count_substrings_that_can_be_rearranged_to_contain_a_string_ii/Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach2_test.py)

### 🐍 Python 1: O(n), not O(26n) — [`Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach1.py`](./Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-that-can-be-rearranged-to-contain-a-string-ii/solutions/7626558/)_

```python
from collections import Counter


class Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach1:
    def validSubstringCount(self, word1: str, word2: str) -> int:
        ans = l = k = 0
        cnt = Counter(word2)
        cnt1 = Counter()
        for r in range(len(word1)):
            cnt1[word1[r]] += 1
            if cnt1[word1[r]] == cnt[word1[r]]: k+=1

            while k == len(cnt):
                cnt1[word1[l]]-=1
                if cnt1[word1[l]] == cnt[word1[l]]-1:
                    k-=1
                l+=1
            ans+=l
        return ans
```

### 🐍 Python 2: Simple Python Solution - Beats 100% — [`Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach2.py`](./Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach2.py)

```python
class Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach2:
    def validSubstringCount(self, word1: str, word2: str) -> int:
        need = [0]*26
        a = ord('a')
        for c in word2:
            need[ord(c)-a] += 1
        curr = [0]*26
        miss = len(word2)
        cnt, left = 0, 0
        for right, ch in enumerate(word1):
            j = ord(ch)-a
            curr[j] += 1
            if need[j] and curr[j] <= need[j]:
                miss -= 1
            while left <= right and miss == 0 and curr[ord(word1[left])-a] > need[ord(word1[left])-a]:
                curr[ord(word1[left])-a] -= 1
                left += 1
            if miss == 0:
                cnt += left+1
        return cnt
```
