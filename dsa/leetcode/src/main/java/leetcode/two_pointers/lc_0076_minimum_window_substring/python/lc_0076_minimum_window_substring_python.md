[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #76 — Minimum Window Substring (Python)

## 📖 Problem Statement

Given two strings `s` and `t` of lengths `m` and `n` respectively, return _the**minimum window**_ **_substring_** _of_`s` _such that every character in_`t` _(**including duplicates**) is included in the window_. If there is no such substring, return _the empty string_`""`.

The testcases will be generated such that the answer is **unique**.

**Example 1:**
    
    
    **Input:** s = "ADOBECODEBANC", t = "ABC"
    **Output:** "BANC"
    **Explanation:** The minimum window substring "BANC" includes 'A', 'B', and 'C' from string t.
    

**Example 2:**
    
    
    **Input:** s = "a", t = "a"
    **Output:** "a"
    **Explanation:** The entire string s is the minimum window.
    

**Example 3:**
    
    
    **Input:** s = "a", t = "aa"
    **Output:** ""
    **Explanation:** Both 'a's from t must be included in the window.
    Since the largest window of s only has one 'a', return empty string.
    

**Constraints:**

  * `m == s.length`
  * `n == t.length`
  * `1 <= m, n <= 10^5`
  * `s` and `t` consist of uppercase and lowercase English letters.



**Follow up:** Could you find an algorithm that runs in `O(m + n)` time?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0076_MinimumWindowSubstring_test.py`](../../../../../../test/python/two_pointers/lc_0076_minimum_window_substring/Solution0076_MinimumWindowSubstring_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0076_MinimumWindowSubstring.py`](./Solution0076_MinimumWindowSubstring.py)

```python
class Solution0076_MinimumWindowSubstring:
    def minWindow(self, s: str, t: str) -> str:
        if len(s) < len(t):
            return ""

        countT, window = {}, {}
        for c in t:
            countT[c] = 1 + countT.get(c, 0)

        have, need = 0, len(countT)
        res, resLen = [-1, -1], float("infinity")
        l = 0
        for r in range(len(s)):
            c = s[r]
            window[c] = 1 + window.get(c, 0)

            if c in countT and window[c] == countT[c]:
                have += 1

            while have == need:
                # update our result
                if (r - l + 1) < resLen:
                    res = [l, r]
                    resLen = r - l + 1
                # pop from the left of our window
                window[s[l]] -= 1
                if s[l] in countT and window[s[l]] < countT[s[l]]:
                    have -= 1
                l += 1
        l, r = res
        return s[l : r + 1] if resLen != float("infinity") else ""
```
