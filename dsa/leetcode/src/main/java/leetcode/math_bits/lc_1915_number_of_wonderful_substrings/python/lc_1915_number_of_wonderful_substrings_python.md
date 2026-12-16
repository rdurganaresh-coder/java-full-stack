[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1915 — Number of Wonderful Substrings (Python)

## 📖 Problem Statement

A **wonderful** string is a string where **at most one** letter appears an **odd** number of times.

  * For example, `"ccjjc"` and `"abab"` are wonderful, but `"ab"` is not.



Given a string `word` that consists of the first ten lowercase English letters (`'a'` through `'j'`), return _the**number of wonderful non-empty substrings** in _`word` _. If the same substring appears multiple times in_`word` _, then count**each occurrence** separately._

A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    

    **Input:** word = "aba"

    **Output:** 4

    **Explanation:** The four wonderful substrings are underlined below:

    - "_**a**_ ba" -> "a"

    - "a _**b**_ a" -> "b"

    - "ab _**a**_ " -> "a"

    - "_**aba**_ " -> "aba"

    

**Example 2:**
    
    

    **Input:** word = "aabb"

    **Output:** 9

    **Explanation:** The nine wonderful substrings are underlined below:

    - "**_a_** abb" -> "a"

    - "_**aa**_ bb" -> "aa"

    - "_**aab**_ b" -> "aab"

    - "_**aabb**_ " -> "aabb"

    - "a _**a**_ bb" -> "a"

    - "a _**abb**_ " -> "abb"

    - "aa _**b**_ b" -> "b"

    - "aa _**bb**_ " -> "bb"

    - "aab _**b**_ " -> "b"

    

**Example 3:**
    
    

    **Input:** word = "he"

    **Output:** 2

    **Explanation:** The two wonderful substrings are underlined below:

    - "**_h_** e" -> "h"

    - "h** _e_** " -> "e"

    

**Constraints:**

  * `1 <= word.length <= 10^5`
  * `word` consists of lowercase English letters from `'a'` to `'j'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1915_NumberOfWonderfulSubstrings_test.py`](../../../../../../test/python/math_bits/lc_1915_number_of_wonderful_substrings/Solution1915_NumberOfWonderfulSubstrings_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1915_NumberOfWonderfulSubstrings.py`](./Solution1915_NumberOfWonderfulSubstrings.py)

```python
class Solution1915_NumberOfWonderfulSubstrings(object):
    def wonderfulSubstrings(self, word):
        """
        :type word: str
        :rtype: int
        """
        # Create the frequency map
        # Key = bitmask, Value = frequency of bitmask key
        freq = {}

        # The empty prefix can be the smaller prefix, which is handled like this
        freq[0] = 1

        mask = 0
        res = 0
        for c in word:
            bit = ord(c) - 97

            # Flip the parity of the c-th bit in the running prefix mask
            mask ^= (1 << bit)

            # Count smaller prefixes that create substrings with no odd occurring letters
            if mask in freq:
                res += freq[mask]
                freq[mask] += 1
            else:
                freq[mask] = 1

            # Loop through every possible letter that can appear an odd number of times in a substring
            for odd_c in range(0, 10):
                if (mask ^ (1 << odd_c)) in freq:
                    res += freq[mask ^ (1 << odd_c)]

        return res
```
