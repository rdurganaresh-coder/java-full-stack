[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1358 — Number of Substrings Containing All Three Characters (Python)

## 📖 Problem Statement

Given a string `s` consisting only of characters _a_ , _b_ and _c_.

Return the number of substrings containing **at least** one occurrence of all these characters _a_ , _b_ and _c_.

**Example 1:**
    
    
    **Input:** s = "abcabc"
    **Output:** 10
    **Explanation:** The substrings containing at least one occurrence of the characters  _a_ ,  _b_ and  _c are "_ abc _", "_ abca _", "_ abcab _", "_ abcabc _", "_ bca _", "_ bcab _", "_ bcabc _", "_ cab _", "_ cabc _"_ and _"_ abc _"_(**again**)_._
    

**Example 2:**
    
    
    **Input:** s = "aaacb"
    **Output:** 3
    **Explanation:** The substrings containing at least one occurrence of the characters  _a_ ,  _b_ and  _c are "_ aaacb _", "_ aacb _"_ and _"_ acb _".___
    

**Example 3:**
    
    
    **Input:** s = "abc"
    **Output:** 1
    

**Constraints:**

  * `3 <= s.length <= 5 x 10^4`
  * `s` only consists of `'a'`, `'b'` or `'c'` characters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1358_number_of_substrings_containing_all_three_characters/Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1_test.py) · [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1358_number_of_substrings_containing_all_three_characters/Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach2_test.py) · [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_1358_number_of_substrings_containing_all_three_characters/Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1.py`](./Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1.py)

```python
class Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1:
    def numberOfSubstrings(self, s: str) -> int:
        left = right = total = 0
        # Track frequency of a, b, c
        freq = [0] * 3

        while right < len(s):
            # Add character at right pointer to frequency array
            freq[ord(s[right]) - ord("a")] += 1

            # While we have all required characters
            while self._has_all_chars(freq):
                # All substrings from current window to end are valid
                # Add count of valid substrings
                total += len(s) - right

                # Remove leftmost character and move left pointer
                freq[ord(s[left]) - ord("a")] -= 1
                left += 1

            right += 1

        return total

    def _has_all_chars(self, freq: list) -> bool:
        # Check if we have at least one of each character
        return all(f > 0 for f in freq)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach2.py`](./Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach2.py)

```python
class Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach2:
    def numberOfSubstrings(self, s: str) -> int:
        # Track last position of a, b, c
        last_pos = [-1] * 3
        total = 0

        for pos in range(len(s)):
            # Update last position of current character
            last_pos[ord(s[pos]) - ord("a")] = pos

            # Add count of valid substrings ending at current position
            # If any character is missing, min will be -1
            # Else min gives leftmost required character position
            total += 1 + min(last_pos)

        return total
```

### 🐍 Python 3: ✔️ Sliding Window | Python | C++ | Java | JS | C# | Go | Rust | Swift | Kotlin — [`Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3.py`](./Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3.py)

#### 📝 Explanation

**Intuition**

We need to count all substrings that contain at least one occurrence of `'a'`, `'b'`, and `'c'`. My first thought was to use a **sliding window** approach, as it's well-suited for finding substrings with specific character constraints.

**Approach**

The key insight is using a sliding window with two pointers (`left` and `right`) to efficiently find all valid substrings:
  1. Maintain a sliding window and a **hash map** (dictionary) to count occurrences of `'a'`, `'b'`, and `'c'`.
  2. Expand the window by moving the `right` pointer and incrementing the count of the character at that position.
  3. When the window contains at least one of each required character, we have a valid window.
  4. For each valid window from `[left, right]`, all substrings that start at position `left` and end at or after position `right` will also be valid. There are `len(s) - right` such substrings.
  5. Contract the window from the `left` by incrementing the `left `pointer and decrementing the character count, until the window is no longer valid.
  6. Repeat this process until the `right` pointer reaches the end of the string.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/solutions/6522736/)_

```python
class Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3:
    def numberOfSubstrings(self, s: str) -> int:
        count = 0
        left = 0
        char_count = {'a': 0, 'b': 0, 'c': 0}

        for right in range(len(s)):
            char_count[s[right]] += 1

            while char_count['a'] > 0 and char_count['b'] > 0 and char_count['c'] > 0:
                count += len(s) - right
                char_count[s[left]] -= 1
                left += 1

        return count
```
