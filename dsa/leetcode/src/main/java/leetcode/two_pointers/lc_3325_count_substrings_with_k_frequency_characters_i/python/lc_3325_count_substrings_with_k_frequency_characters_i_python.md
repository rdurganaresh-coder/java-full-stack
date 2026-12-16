[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3325 — Count Substrings With K-Frequency Characters I (Python)

## 📖 Problem Statement

Given a string `s` and an integer `k`, return the total number of substrings of `s` where **at least one** character appears **at least** `k` times.

**Example 1:**

**Input:** s = "abacb", k = 2

**Output:** 4

**Explanation:**

The valid substrings are:

  * `"aba"` (character `'a'` appears 2 times).
  * `"abac"` (character `'a'` appears 2 times).
  * `"abacb"` (character `'a'` appears 2 times).
  * `"bacb"` (character `'b'` appears 2 times).



**Example 2:**

**Input:** s = "abcde", k = 1

**Output:** 15

**Explanation:**

All substrings are valid because every character appears at least once.

**Constraints:**

  * `1 <= s.length <= 3000`
  * `1 <= k <= s.length`
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3325_count_substrings_with_k_frequency_characters_i/Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach1_test.py) · [`Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3325_count_substrings_with_k_frequency_characters_i/Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach2_test.py)

### 🐍 Python 1: O(n) — [`Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach1.py`](./Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-with-k-frequency-characters-i/solutions/7626462/)_

```python
from collections import Counter


class Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach1:
    def numberOfSubstrings(self, s: str, k: int) -> int:
        cnt = Counter()
        l = ans = 0
        nk = 0
        for r in range(len(s)):
            cnt[s[r]] += 1
            if cnt[s[r]] == k: nk+=1
            while nk > 0:
                cnt[s[l]] -= 1
                if cnt[s[l]] == k-1:nk-=1
                l+=1
            ans += l
        return ans
```

### 🐍 Python 2: [Python] Sliding Window O(n), count all substrings that include valid window — [`Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach2.py`](./Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity:
$$O(n)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-with-k-frequency-characters-i/solutions/7581726/)_

```python
class Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach2:
    def numberOfSubstrings(self, s: str, k: int) -> int:
        """
        When we got to k repeated characters in our window all substrings 
        that include that window will satisfy the constraint, 
        that's len(s) - r number of substrings.
        Start shrinking the window, if the condition still holds, that's a new 
        window for which we need to add all substrings to the result.
        """
        res = 0
        freq = defaultdict(int)

        l = 0
        for r in range(len(s)):
            char = s[r]
            freq[char] += 1

            while freq[char] == k:
                res += len(s) - r
                freq[s[l]] -= 1
                l += 1

        return res
```
