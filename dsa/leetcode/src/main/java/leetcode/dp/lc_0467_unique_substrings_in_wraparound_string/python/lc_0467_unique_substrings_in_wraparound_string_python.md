[← Back to Dynamic Programming](../../README.md)

# 🧩 #467 — Unique Substrings in Wraparound String (Python)

## 📖 Problem Statement

We define the string `base` to be the infinite wraparound string of `"abcdefghijklmnopqrstuvwxyz"`, so `base` will look like this:

  * `"...zabcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyzabcd...."`.



Given a string `s`, return _the number of**unique non-empty substrings** of _`s` _are present in_`base`.

**Example 1:**
    
    
    **Input:** s = "a"
    **Output:** 1
    **Explanation:** Only the substring "a" of s is in base.
    

**Example 2:**
    
    
    **Input:** s = "cac"
    **Output:** 2
    **Explanation:** There are two substrings ("a", "c") of s in base.
    

**Example 3:**
    
    
    **Input:** s = "zab"
    **Output:** 6
    **Explanation:** There are six substrings ("z", "a", "b", "za", "ab", and "zab") of s in base.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0467_UniqueSubstringsInWraparoundString_test.py`](../../../../../../test/python/dp/lc_0467_unique_substrings_in_wraparound_string/Solution0467_UniqueSubstringsInWraparoundString_test.py)

### 🐍 Python 1: Python3 | Dynamic Programming | Two Solutions ! | Memoization | Tabulation 🔥🔥🔥 — [`Solution0467_UniqueSubstringsInWraparoundString.py`](./Solution0467_UniqueSubstringsInWraparoundString.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this problem with both memoization and tabulation. Both of them has the exact same logic, but one is iterative from bottom to up, and the other is recursive, from top to bottom.

Our base case is when the given index is 0, we simply return 1. Then we check if the current is the correct next character is the correct wraparound character from the previous character, if so, we can recrusively or go down the dp table to continuously check. Otherwise, thec current value in `dp` is just one.

Then outside the dp logic, we need to create a dictionary to store the best value of each characters. Then in the end we return the total sum of this dictionary.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!**

_Explanation source: [original post](https://leetcode.com/problems/unique-substrings-in-wraparound-string/solutions/7399018/)_

```python
class Solution0467_UniqueSubstringsInWraparoundString:
    """My Recursive Memoization Solution"""
    def findSubstringInWraproundString(self, s: str) -> int:
        n = len(s)

        def dp(i, memo: dict):
            if i == 0:
                return 1
            if i not in memo:
                if (ord(s[i]) - ord(s[i - 1])) % 26 == 1:
                    memo[i] = dp(i - 1, memo) + 1
                else:
                    memo[i] = 1
            return memo[i]

        memo_dict = {}
        best = {}
        for j in range(n):
            if s[j] not in best:
                best[s[j]] = 0
            best[s[j]] = max(best[s[j]], dp(j, memo_dict))
        return sum(best[i] for i in best)
```
