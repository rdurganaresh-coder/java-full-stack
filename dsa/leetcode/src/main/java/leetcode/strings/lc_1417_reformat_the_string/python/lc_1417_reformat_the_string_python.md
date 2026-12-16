[← Back to Strings](../../README.md)

# 🧩 #1417 — Reformat The String (Python)

## 📖 Problem Statement

You are given an alphanumeric string `s`. (**Alphanumeric string** is a string consisting of lowercase English letters and digits).

You have to find a permutation of the string where no letter is followed by another letter and no digit is followed by another digit. That is, no two adjacent characters have the same type.

Return _the reformatted string_ or return **an empty string** if it is impossible to reformat the string.

**Example 1:**
    
    
    **Input:** s = "a0b1c2"
    **Output:** "0a1b2c"
    **Explanation:** No two adjacent characters have the same type in "0a1b2c". "a0b1c2", "0a1b2c", "0c2a1b" are also valid permutations.
    

**Example 2:**
    
    
    **Input:** s = "leetcode"
    **Output:** ""
    **Explanation:** "leetcode" has only characters so we cannot separate them by digits.
    

**Example 3:**
    
    
    **Input:** s = "1229857369"
    **Output:** ""
    **Explanation:** "1229857369" has only digits so we cannot separate them by characters.
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `s` consists of only lowercase English letters and/or digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1417_ReformatTheString_Approach1_test.py`](../../../../../../test/python/strings/lc_1417_reformat_the_string/Solution1417_ReformatTheString_Approach1_test.py) · [`Solution1417_ReformatTheString_Approach2_test.py`](../../../../../../test/python/strings/lc_1417_reformat_the_string/Solution1417_ReformatTheString_Approach2_test.py)

### 🐍 Python 1: Easy solution — [`Solution1417_ReformatTheString_Approach1.py`](./Solution1417_ReformatTheString_Approach1.py)

#### 📝 Explanation

**Approach**

1. The method first separates the characters into 2 lists: one for letters and one for digits.

2. It checks if the absolute difference between the lengths of the 2 lists > 1.
- If so, it returns an empty string because it's impossible to rearrange them as required.

3. It then interleaves the characters from the longer list and the shorter list to form the final string.

4. It joins the list into a string and returns it.

**Complexity**

- Time complexity:
$$O(n)$$, where n is the length of the string.
-- The first loop iterates through the input string s to separate letters and digits: O(n).
-- The check for the absolute difference in lengths of letters and digits: O(1).
-- Interleaving the characters from the 2 lists: O(n) since we are constructing a new list that will ultimately have the same number of characters as the original string.

- Space complexity:
$$O(n)$$
-- We use 2 lists to store letters and digits. In the worst case, these lists can each hold up to n characters.
-- We also create a result list that can hold up to n characters.

_Explanation source: [original post](https://leetcode.com/problems/reformat-the-string/solutions/6990036/)_

```python
class Solution1417_ReformatTheString_Approach1:
    def reformat(self, s: str) -> str:
        letters = []
        digits = []

        # Separate letters and digits
        for char in s:
            if char.isdigit():
                digits.append(char)
            else:
                letters.append(char)

        # Check the counts of letters and digits
        if abs(len(letters) - len(digits)) > 1:
            return ""

        # We will start with the type that has more characters
        result = []
        if len(letters) > len(digits):
            long_list, short_list = letters, digits
        else:
            long_list, short_list = digits, letters

        # Interleave the characters
        for i in range(len(long_list)):
            result.append(long_list[i])
            if i < len(short_list):
                result.append(short_list[i])

        return ''.join(result)
```

### 🐍 Python 2: python3 — [`Solution1417_ReformatTheString_Approach2.py`](./Solution1417_ReformatTheString_Approach2.py)

```python
class Solution1417_ReformatTheString_Approach2:
    def reformat(self, s: str) -> str:
        letters = [c for c in s if c.isalpha()]
        digits = [c for c in s if c.isdigit()]
        if abs(len(letters) - len(digits)) > 1:
            return ""
        if len(digits) > len(letters):
            letters, digits = digits, letters
        res = ""
        for i in range(len(digits)):
            res += letters[i] + digits[i]
        if len(letters) > len(digits):
            res += letters[-1]
        return res
```
