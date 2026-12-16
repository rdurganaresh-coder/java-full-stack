[← Back to Strings](../../README.md)

# 🧩 #1328 — Break a Palindrome (Python)

## 📖 Problem Statement

Given a palindromic string of lowercase English letters `palindrome`, replace **exactly one** character with any lowercase English letter so that the resulting string is **not** a palindrome and that it is the **lexicographically smallest** one possible.

Return _the resulting string. If there is no way to replace a character to make it not a palindrome, return an**empty string**._

A string `a` is lexicographically smaller than a string `b` (of the same length) if in the first position where `a` and `b` differ, `a` has a character strictly smaller than the corresponding character in `b`. For example, `"abcc"` is lexicographically smaller than `"abcd"` because the first position they differ is at the fourth character, and `'c'` is smaller than `'d'`.

**Example 1:**
    
    
    **Input:** palindrome = "abccba"
    **Output:** "aaccba"
    **Explanation:** There are many ways to make "abccba" not a palindrome, such as "_z_ bccba", "a _a_ ccba", and "ab _a_ cba".
    Of all the ways, "aaccba" is the lexicographically smallest.
    

**Example 2:**
    
    
    **Input:** palindrome = "a"
    **Output:** ""
    **Explanation:** There is no way to replace a single character to make "a" not a palindrome, so return an empty string.
    

**Constraints:**

  * `1 <= palindrome.length <= 1000`
  * `palindrome` consists of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1328_BreakAPalindrome_test.py`](../../../../../../test/python/strings/lc_1328_break_a_palindrome/Solution1328_BreakAPalindrome_test.py)

### 🐍 Python 1: Break a Palindrome | Animation + Visualization | Easy Greedy Solution — [`Solution1328_BreakAPalindrome.py`](./Solution1328_BreakAPalindrome.py)

#### 📝 Explanation

**Steps**

1. If the string has only one character, return `""`.
2. Convert the string into a character array.
3. Check only the first half of the string.
4. Find the first character that is not `'a'`.
5. Change that character to `'a'` and return the result.
6. If all characters in the first half are `'a'`, change the last character to `'b'`.
7. Return the resulting string.

**Complexity**

- Time complexity: **O(n)**
- Space complexity: **O(n)**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/break-a-palindrome/solutions/8470711/)_

```python
class Solution1328_BreakAPalindrome:
    def breakPalindrome(self, str):

        if len(str) == 1:
            return ""

        arr = list(str)
        n = len(arr)

        for i in range(n // 2):

            if arr[i] != 'a':
                arr[i] = 'a'
                return ''.join(arr)

        arr[n - 1] = 'b'

        return ''.join(arr)
```
