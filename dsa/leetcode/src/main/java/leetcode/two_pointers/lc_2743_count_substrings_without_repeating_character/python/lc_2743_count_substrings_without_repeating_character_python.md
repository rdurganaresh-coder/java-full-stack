[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2743 — Count Substrings Without Repeating Character (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/count-substrings-without-repeating-character/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2743_CountSubstringsWithoutRepeatingCharacter_test.py`](../../../../../../test/python/two_pointers/lc_2743_count_substrings_without_repeating_character/Solution2743_CountSubstringsWithoutRepeatingCharacter_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2743_CountSubstringsWithoutRepeatingCharacter.py`](./Solution2743_CountSubstringsWithoutRepeatingCharacter.py)

```python
class Solution2743_CountSubstringsWithoutRepeatingCharacter:
    def numberOfSpecialSubstrings(self, s: str) -> int:
        substring_count = 0

        start = 0
        freq = [0] * 26
        for end in range(len(s)):
            freq[ord(s[end]) - ord("a")] += 1

            while freq[ord(s[end]) - ord("a")] > 1:
                freq[ord(s[start]) - ord("a")] -= 1
                start += 1

            substring_count += end - start + 1

        return substring_count
```
