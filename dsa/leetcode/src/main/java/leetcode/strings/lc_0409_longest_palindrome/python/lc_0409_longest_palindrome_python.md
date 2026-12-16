[← Back to Strings](../../README.md)

# 🧩 #409 — Longest Palindrome (Python)

## 📖 Problem Statement

Given a string `s` which consists of lowercase or uppercase letters, return the length of the **longest palindrome** that can be built with those letters.

Letters are **case sensitive** , for example, `"Aa"` is not considered a palindrome.

**Example 1:**
    
    
    **Input:** s = "abccccdd"
    **Output:** 7
    **Explanation:** One longest palindrome that can be built is "dccaccd", whose length is 7.
    

**Example 2:**
    
    
    **Input:** s = "a"
    **Output:** 1
    **Explanation:** The longest palindrome that can be built is "a", whose length is 1.
    

**Constraints:**

  * `1 <= s.length <= 2000`
  * `s` consists of lowercase **and/or** uppercase English letters only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0409_LongestPalindrome_Approach1_test.py`](../../../../../../test/python/strings/lc_0409_longest_palindrome/Solution0409_LongestPalindrome_Approach1_test.py) · [`Solution0409_LongestPalindrome_Approach2_test.py`](../../../../../../test/python/strings/lc_0409_longest_palindrome/Solution0409_LongestPalindrome_Approach2_test.py) · [`Solution0409_LongestPalindrome_Approach3_test.py`](../../../../../../test/python/strings/lc_0409_longest_palindrome/Solution0409_LongestPalindrome_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0409_LongestPalindrome_Approach1.py`](./Solution0409_LongestPalindrome_Approach1.py)

```python
class Solution0409_LongestPalindrome_Approach1:
    def longestPalindrome(self, s: str) -> int:
        # Dictionary to store frequency of occurrence of each character
        frequency_map = {}
        # Count frequencies
        for c in s:
            frequency_map[c] = frequency_map.get(c, 0) + 1

        res = 0
        has_odd_frequency = False
        for freq in frequency_map.values():
            # Check if the frequency is even
            if (freq % 2) == 0:
                res += freq
            else:
                # If the frequency is odd, one occurrence of the
                # character will remain without a match
                res += freq - 1
                has_odd_frequency = True

        # If has_odd_frequency is true, we have at least one unmatched
        # character to make the center of an odd length palindrome.
        if has_odd_frequency:
            return res + 1

        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0409_LongestPalindrome_Approach2.py`](./Solution0409_LongestPalindrome_Approach2.py)

```python
class Solution0409_LongestPalindrome_Approach2:
    def longestPalindrome(self, s: str) -> int:
        odd_freq_chars_count = 0
        frequency_map = {}

        # Loop over the string
        for c in s:
            # Update count of current character
            frequency_map[c] = frequency_map.get(c, 0) + 1

            # If the current frequency of the character is odd,
            # increment odd_freq_chars_count
            if frequency_map[c] % 2 == 1:
                odd_freq_chars_count += 1
            else:
                odd_freq_chars_count -= 1

        # If there are characters with odd frequencies, we are
        # guaranteed to have at least one letter left unmatched,
        # which can make the center of an odd length palindrome.
        if odd_freq_chars_count > 0:
            return len(s) - odd_freq_chars_count + 1
        else:
            return len(s)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0409_LongestPalindrome_Approach3.py`](./Solution0409_LongestPalindrome_Approach3.py)

```python
class Solution0409_LongestPalindrome_Approach3:
    def longestPalindrome(self, s: str) -> int:
        character_set = set()
        res = 0

        # Loop over characters in the string
        for c in s:
            # If set contains the character, match found
            if c in character_set:
                character_set.remove(c)
                # Add the two occurrences to our palindrome
                res += 2
            else:
                # Add the character to the set
                character_set.add(c)

        # If any character remains, we have at least one unmatched
        # character to make the center of an odd length palindrome.
        if character_set:
            res += 1

        return res
```
