[← Back to Binary Search](../../README.md)

# 🧩 #1208 — Get Equal Substrings Within Budget (Python)

## 📖 Problem Statement

You are given two strings `s` and `t` of the same length and an integer `maxCost`.

You want to change `s` to `t`. Changing the `i^th` character of `s` to `i^th` character of `t` costs `|s[i] - t[i]|` (i.e., the absolute difference between the ASCII values of the characters).

Return _the maximum length of a substring of_`s` _that can be changed to be the same as the corresponding substring of_`t` _with a cost less than or equal to_`maxCost`. If there is no substring from `s` that can be changed to its corresponding substring from `t`, return `0`.

**Example 1:**
    
    
    **Input:** s = "abcd", t = "bcdf", maxCost = 3
    **Output:** 3
    **Explanation:** "abc" of s can change to "bcd".
    That costs 3, so the maximum length is 3.
    

**Example 2:**
    
    
    **Input:** s = "abcd", t = "cdef", maxCost = 3
    **Output:** 1
    **Explanation:** Each character in s costs 2 to change to character in t,  so the maximum length is 1.
    

**Example 3:**
    
    
    **Input:** s = "abcd", t = "acde", maxCost = 0
    **Output:** 1
    **Explanation:** You cannot make any change, so the maximum length is 1.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `t.length == s.length`
  * `0 <= maxCost <= 10^6`
  * `s` and `t` consist of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1208_GetEqualSubstringsWithinBudget_test.py`](../../../../../../test/python/binary_search/lc_1208_get_equal_substrings_within_budget/Solution1208_GetEqualSubstringsWithinBudget_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1208_GetEqualSubstringsWithinBudget.py`](./Solution1208_GetEqualSubstringsWithinBudget.py)

```python
class Solution1208_GetEqualSubstringsWithinBudget:
    def equalSubstring(self, s: str, t: str, maxCost: int) -> int:
        N = len(s)

        max_len = 0
        # Starting index of the current substring
        start = 0
        # Cost of converting the current substring in s to t
        curr_cost = 0

        for i in range(N):
            # Add the current index to the substring
            curr_cost += abs(ord(s[i]) - ord(t[i]))

            # Remove the indices from the left end till the cost becomes less than or equal to maxCost
            while curr_cost > maxCost:
                curr_cost -= abs(ord(s[start]) - ord(t[start]))
                start += 1

            max_len = max(max_len, i - start + 1)

        return max_len
```
