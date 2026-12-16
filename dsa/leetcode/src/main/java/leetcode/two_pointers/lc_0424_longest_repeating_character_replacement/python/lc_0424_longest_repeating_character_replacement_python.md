[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #424 — Longest Repeating Character Replacement (Python)

## 📖 Problem Statement

You are given a string `s` and an integer `k`. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most `k` times.

Return _the length of the longest substring containing the same letter you can get after performing the above operations_.

**Example 1:**
    
    
    **Input:** s = "ABAB", k = 2
    **Output:** 4
    **Explanation:** Replace the two 'A's with two 'B's or vice versa.
    

**Example 2:**
    
    
    **Input:** s = "AABABBA", k = 1
    **Output:** 4
    **Explanation:** Replace the one 'A' in the middle with 'B' and form "AABBBBA".
    The substring "BBBB" has the longest repeating letters, which is 4.
    There may exists other ways to achieve this answer too.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of only uppercase English letters.
  * `0 <= k <= s.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0424_LongestRepeatingCharacterReplacement_test.py`](../../../../../../test/python/two_pointers/lc_0424_longest_repeating_character_replacement/Solution0424_LongestRepeatingCharacterReplacement_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0424_LongestRepeatingCharacterReplacement.py`](./Solution0424_LongestRepeatingCharacterReplacement.py)

```python
class Solution0424_LongestRepeatingCharacterReplacement:
    def characterReplacement(self, s: str, k: int) -> int:
        count = {}
        
        l = 0
        maxf = 0
        for r in range(len(s)):
            count[s[r]] = 1 + count.get(s[r], 0)
            maxf = max(maxf, count[s[r]])

            if (r - l + 1) - maxf > k:
                count[s[l]] -= 1
                l += 1

        return (r - l + 1)
```
