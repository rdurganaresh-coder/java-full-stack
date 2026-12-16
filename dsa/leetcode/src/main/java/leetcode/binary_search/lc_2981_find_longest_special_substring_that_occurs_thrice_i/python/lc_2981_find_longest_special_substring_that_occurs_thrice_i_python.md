[← Back to Binary Search](../../README.md)

# 🧩 #2981 — Find Longest Special Substring That Occurs Thrice I (Python)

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

  * `3 <= s.length <= 50`
  * `s` consists of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2981_find_longest_special_substring_that_occurs_thrice_i/Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1_test.py) · [`Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2981_find_longest_special_substring_that_occurs_thrice_i/Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1.py`](./Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1.py)

```python
class Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1:
    def maximumLength(self, s: str) -> int:
        # Create a dictionary (equivalent of map in Python) to store the count of all substrings
        count = {}
        for start in range(len(s)):
            curr_string = (
                []
            )  # Use a list to store the characters of the current substring
            for end in range(start, len(s)):
                # If the string is empty, or the current character is equal to
                # the previously added character, then append it to the list.
                # Otherwise, break the iteration.
                if not curr_string or curr_string[-1] == s[end]:
                    curr_string.append(s[end])
                    curr_to_string = "".join(
                        curr_string
                    )  # Convert the list to a string
                    if curr_to_string in count:
                        count[curr_to_string] += 1
                    else:
                        count[curr_to_string] = 1
                else:
                    break

        # Create a variable ans to store the longest length of substring with
        # frequency at least 3.
        ans = 0
        for str, freq in count.items():
            if freq >= 3 and len(str) > ans:
                ans = len(str)

        if ans == 0:
            return -1
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach2.py`](./Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach2.py)

```python
class Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach2:
    def maximumLength(self, s: str) -> int:
        # Create a dictionary to store the count of all substrings.
        count = {}
        for start in range(len(s)):
            character = s[start]
            substring_length = 0
            for end in range(start, len(s)):
                # If the string is empty, or the current character is equal to
                # the previously added character, then add it to the map.
                # Otherwise, break the iteration.
                if character == s[end]:
                    substring_length += 1
                    count[(character, substring_length)] = (
                        count.get((character, substring_length), 0) + 1
                    )
                else:
                    break

        # Create a variable ans to store the longest length of substring with
        # frequency atleast 3.
        ans = -1
        for i in count.items():
            length = i[0][1]
            if i[1] >= 3 and length > ans:
                ans = length

        return ans
```
