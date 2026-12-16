[← Back to Strings](../../README.md)

# 🧩 #3138 — Minimum Length of Anagram Concatenation (Python)

## 📖 Problem Statement

You are given a string `s`, which is known to be a concatenation of **anagrams** of some string `t`.

Return the **minimum** possible length of the string `t`.

An **anagram** is formed by rearranging the letters of a string. For example, "aab", "aba", and, "baa" are anagrams of "aab".

**Example 1:**

**Input:** s = "abba"

**Output:** 2

**Explanation:**

One possible string `t` could be `"ba"`.

**Example 2:**

**Input:** s = "cdef"

**Output:** 4

**Explanation:**

One possible string `t` could be `"cdef"`, notice that `t` can be equal to `s`.

**Example 2:**

**Input:** s = "abcbcacabbaccba"

**Output:** 3

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consist only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3138_MinimumLengthOfAnagramConcatenation_Approach1_test.py`](../../../../../../test/python/strings/lc_3138_minimum_length_of_anagram_concatenation/Solution3138_MinimumLengthOfAnagramConcatenation_Approach1_test.py) · [`Solution3138_MinimumLengthOfAnagramConcatenation_Approach2_test.py`](../../../../../../test/python/strings/lc_3138_minimum_length_of_anagram_concatenation/Solution3138_MinimumLengthOfAnagramConcatenation_Approach2_test.py)

### 🐍 Python 1: ✅ Correct solution explained, no GCD — [`Solution3138_MinimumLengthOfAnagramConcatenation_Approach1.py`](./Solution3138_MinimumLengthOfAnagramConcatenation_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
First, let's understand why GCD approach doesn't work.
For "aabb" since gcd = 2 and the answer is gonna be 4 / 2 = 2, but aa and bb are not anagrams. The problem is that GCD approach doesn't take into account the order of letters.

So we have to check directly each length of anagrams. Each check is straightforward and takes O(n).

Next thing is how to generate candidates for anagram length.
We need only divisors of len(s). There are on average ~ O(log(n)) divisors so total time complexity is gonna be ~O(nlog(n)).

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(nlog(n))

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n) since we always use two Counters of max size len(s) / 2.

_Explanation source: [original post](https://leetcode.com/problems/minimum-length-of-anagram-concatenation/solutions/7331286/)_

```python
import math
from collections import Counter


class Solution3138_MinimumLengthOfAnagramConcatenation_Approach1:
    def minAnagramLength(self, s: str) -> int:
        def is_anagrams(size):
            anacounts = Counter(s[:size])
            for start in range(size, len(s), size):
                if Counter(s[start:start + size]) != anacounts:
                    return False
            return True

        for anasize in range(1, len(s) // 2 + 1):
            if len(s) % anasize != 0:
                continue

            if is_anagrams(anasize):
                return anasize

        return len(s)
```

### 🐍 Python 2: Python solution with explanation. Runtime: 92 ms. Beats 98.17%. — [`Solution3138_MinimumLengthOfAnagramConcatenation_Approach2.py`](./Solution3138_MinimumLengthOfAnagramConcatenation_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This idea is to combine parts of gcd based approach (where we divide the length of s with gcd of the count of all letters in s) and string sorting based approach (where we pick a size, divide s into sections equal to size and check whether all sections are equal upon sorting).

**Approach**

<!-- Describe your approach to solving the problem. -->
**Basic approach**

1. Fix a length `size` for the anagram.
2. Divide the string `s` into substrings of length `size`.
3. Check if all substring are same upon sorting, i.e, they really are anagrams.

**Optimization**

We don't need to check for every value of `size`. Let's say `d = n / gcd(count of all letters in s)`, the we only need to check for multiples of `d` upto `n / 2`, where `n` is the length of `s`.
We are starting with `d` because anything lesser wouldn't allow us to accomodate all letters required to make up the anagram.
We end with `n / 2` because the only possible length for the anagram after that is `n` which is the length of the whole string.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(nlogn)$$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-length-of-anagram-concatenation/solutions/6228475/)_

```python
from collections import Counter
from math import gcd

class Solution3138_MinimumLengthOfAnagramConcatenation_Approach2:
    def minAnagramLength(self, s: str) -> int:
        n = len(s)
        count = Counter(s)
        d = n // gcd(*count.values())
        for size in range(d, n // 2 + 1, d):
            if n % size != 0:
                continue
            for j in range(size, n, size):
                if sorted(s[:size]) != sorted(s[j:j+size]): break
            else:
                return size
        return n
```
