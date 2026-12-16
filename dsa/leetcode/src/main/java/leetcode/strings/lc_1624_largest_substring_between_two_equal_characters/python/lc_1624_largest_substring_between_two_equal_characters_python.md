[← Back to Strings](../../README.md)

# 🧩 #1624 — Largest Substring Between Two Equal Characters (Python)

## 📖 Problem Statement

Given a string `s`, return _the length of the longest substring between two equal characters, excluding the two characters._ If there is no such substring return `-1`.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "aa"
    **Output:** 0
    **Explanation:** The optimal substring here is an empty substring between the two 'a's.

**Example 2:**
    
    
    **Input:** s = "abca"
    **Output:** 2
    **Explanation:** The optimal substring here is "bc".
    

**Example 3:**
    
    
    **Input:** s = "cbzxy"
    **Output:** -1
    **Explanation:** There are no characters that appear twice in s.
    

**Constraints:**

  * `1 <= s.length <= 300`
  * `s` contains only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1_test.py`](../../../../../../test/python/strings/lc_1624_largest_substring_between_two_equal_characters/Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1_test.py) · [`Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach2_test.py`](../../../../../../test/python/strings/lc_1624_largest_substring_between_two_equal_characters/Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1.py`](./Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1.py)

```python
class Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1:
    def maxLengthBetweenEqualCharacters(self, s: str) -> int:
        ans = -1

        for left in range(len(s)):
            for right in range(left + 1, len(s)):
                if s[left] == s[right]:
                    ans = max(ans, right - left - 1)

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach2.py`](./Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach2.py)

```python
class Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach2:
    def maxLengthBetweenEqualCharacters(self, s: str) -> int:
        first_index = {}
        ans = -1

        for i in range(len(s)):
            if s[i] in first_index:
                ans = max(ans, i - first_index[s[i]] - 1)
            else:
                first_index[s[i]] = i

        return ans
```
