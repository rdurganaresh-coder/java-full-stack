[← Back to Binary Search](../../README.md)

# 🧩 #2982 — Find Longest Special Substring That Occurs Thrice II (Python)

## 📖 Problem Statement

You are given a string `s` that consists of lowercase English letters.

A string is called **special** if it is made up of only a single character. For example, the string `"abc"` is not special, whereas the strings `"ddd"`, `"zz"`, and `"f"` are special.

Return _the length of the**longest special substring** of _`s` _which occurs**at least thrice**_ , _or_`-1` _if no special substring occurs at least thrice_.

A **substring** is a contiguous **non-empty** sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "aaaa"
    **Output:** 2
    **Explanation:** The longest special substring which occurs thrice is "aa": substrings "_**aa**_ aa", "a _**aa**_ a", and "aa _**aa**_ ".
    It can be shown that the maximum length achievable is 2.
    

**Example 2:**
    
    
    **Input:** s = "abcdef"
    **Output:** -1
    **Explanation:** There exists no special substring which occurs at least thrice. Hence return -1.
    

**Example 3:**
    
    
    **Input:** s = "abcaba"
    **Output:** 1
    **Explanation:** The longest special substring which occurs thrice is "a": substrings "_**a**_ bcaba", "abc _**a**_ ba", and "abcab _**a**_ ".
    It can be shown that the maximum length achievable is 1.
    

**Constraints:**

  * `3 <= s.length <= 5 * 10^5`
  * `s` consists of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2982_find_longest_special_substring_that_occurs_thrice_ii/Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1_test.py) · [`Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2982_find_longest_special_substring_that_occurs_thrice_ii/Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1.py`](./Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1.py)

```python
class Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1:
    def maximumLength(self, s: str) -> int:
        frequency = [[0] * (len(s) + 1) for _ in range(26)]
        previous_character = s[0]
        substring_length = 1
        frequency[ord(s[0]) - ord("a")][1] = 1

        ans = -1
        for char_idx in range(1, len(s)):
            current_character = s[char_idx]
            if current_character == previous_character:
                substring_length += 1
                frequency[ord(current_character) - ord("a")][
                    substring_length
                ] += 1
            else:
                previous_character = current_character
                substring_length = 1
                frequency[ord(current_character) - ord("a")][1] += 1

        for char_idx in range(26):
            for length in range(len(s) - 1, 0, -1):
                frequency[char_idx][length] += frequency[char_idx][length + 1]
                if frequency[char_idx][length] >= 3:
                    ans = max(ans, length)
                    break

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2.py`](./Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2.py)

```python
class Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2:
    def maximumLength(self, s: str) -> int:
        substring_length = 0
        ans = -1
        previous_character = ""
        substring_lengths = [[-1, -1, -1] for _ in range(26)]
        for character in s:
            if character == previous_character:
                substring_length += 1
            else:
                substring_length = 1
                previous_character = character

            # Replace the minimum frequency with the current length, if it is
            # greater.
            min_length = min(substring_lengths[ord(character) - ord("a")])
            if substring_length > min_length:
                substring_lengths[ord(character) - ord("a")][
                    substring_lengths[ord(character) - ord("a")].index(
                        min_length
                    )
                ] = substring_length

        # Find the character with the maximum value of its minimum frequency.
        for char_idx in range(26):
            ans = max(ans, min(substring_lengths[char_idx]))

        return ans
```
