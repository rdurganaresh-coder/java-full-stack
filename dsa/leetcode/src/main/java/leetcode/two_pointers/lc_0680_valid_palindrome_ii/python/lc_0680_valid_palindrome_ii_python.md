[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #680 — Valid Palindrome II (Python)

## 📖 Problem Statement

Given a string `s`, return `true` _if the_`s` _can be palindrome after deleting**at most one** character from it_.

**Example 1:**
    
    
    **Input:** s = "aba"
    **Output:** true
    

**Example 2:**
    
    
    **Input:** s = "abca"
    **Output:** true
    **Explanation:** You could delete the character 'c'.
    

**Example 3:**
    
    
    **Input:** s = "abc"
    **Output:** false
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0680_ValidPalindromeIi_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0680_valid_palindrome_ii/Solution0680_ValidPalindromeIi_Approach1_test.py) · [`Solution0680_ValidPalindromeIi_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0680_valid_palindrome_ii/Solution0680_ValidPalindromeIi_Approach2_test.py) · [`Solution0680_ValidPalindromeIi_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0680_valid_palindrome_ii/Solution0680_ValidPalindromeIi_Approach3_test.py)

### 🐍 Python 1: CPP / JAVA / PYTHON ||🫅GREEDY ||👍100% BEATS ||😊EASY TO UNDERSTAND  — [`Solution0680_ValidPalindromeIi_Approach1.py`](./Solution0680_ValidPalindromeIi_Approach1.py)

#### 📝 Explanation

**Intuition**

To determine whether a string can be converted into a palindrome by removing at most one character, we can simulate checking for a palindrome while allowing one chance to skip a mismatched character.

Our first thought is to use a two-pointer technique to compare characters from both ends of the string. If a mismatch is found, we attempt to skip either the left or the right character and check if the remaining substring is a palindrome.

---
**Approach**

1. Use two pointers: `left` starting from the beginning and `right` from the end of the string.
2. While the characters at `left` and `right` are equal, move both pointers inward.
3. If a mismatch occurs:
   - Try skipping the character at `left` and check if the substring is a palindrome.
   - Or try skipping the character at `right` and check again.
4. If either of the two substrings is a palindrome, return `true`. Otherwise, return `false`.

Helper function `val(s, left, right)` checks whether the substring `s[left:right+1]` is a palindrome.

---
**Complexity**

- **Time complexity**:
  $$O(n)$$
  - We traverse the string at most twice: once for the main loop and possibly again when checking substrings.

- **Space complexity**:
  $$O(1)$$
  - We do not use any additional space apart from a few variables.

---

_Explanation source: [original post](https://leetcode.com/problems/valid-palindrome-ii/solutions/6828871/)_

```python
class Solution0680_ValidPalindromeIi_Approach1(object):
    def is_palindrome(self, s, left, right):
        while left < right:
            if s[left] != s[right]:
                return False
            left += 1
            right -= 1
        return True

    def validPalindrome(self, s):
        left, right = 0, len(s) - 1

        while left < right:
            if s[left] != s[right]:
                return self.is_palindrome(s, left + 1, right) or self.is_palindrome(s, left, right - 1)
            left += 1
            right -= 1

        return True
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0680_ValidPalindromeIi_Approach2.py`](./Solution0680_ValidPalindromeIi_Approach2.py)

#### 📝 Explanation

---

---

**🚀 Intuition**

We need to determine whether a given string `s` can be converted into a **palindrome** by removing **at most one character**.

A **palindrome** is a string that reads the same forward and backward, like **"madam"** or **"racecar"**.

To solve this problem, we can use the **two-pointer technique**:
1. Compare characters from the **left** and **right** ends of the string.
2. If they match, continue moving inward.
3. If a mismatch occurs, we have **one chance** to remove a character (either from the left or the right).

---

**💡 Approach**

**🔹 Two-Pointer Method with Skip Check 🔹**

- Use two pointers, `left` and `right`, starting at the beginning and end of the string.
- If characters at `left` and `right` match, move inward.
- If a mismatch occurs, check **two cases**:
  - **Skip the left character** and check if the remaining string is a palindrome.
  - **Skip the right character** and check if the remaining string is a palindrome.
- If either case returns `true`, the string is a **valid palindrome** after removing one character.
- If both fail, return `false`.

---

**📝 Complexity Analysis**

- **Time Complexity:** **O(n)** → We traverse the string at most twice.
- **Space Complexity:** **O(1)** → We use only a few extra variables.

---
**💻 Code Implementations in Multiple Languages 🚀**

---

**✨ Summary Table**

| Language   | Time Complexity | Space Complexity |
|------------|---------------|----------------|
| **Dart**   | **O(n)**      | **O(1)** |
| **Java**   | **O(n)**      | **O(1)** |
| **Python** | **O(n)**      | **O(1)** |
| **C++**    | **O(n)**      | **O(1)** |
| **JS**     | **O(n)**      | **O(1)** |

---

**🔥 Why This Solution is the Best?**

✅ **Beats 100% in Speed** → **O(n) time** complexity.
✅ **Simple Two-Pointer Approach** → Efficient and easy to understand.
✅ **Handles Edge Cases** → Works for **empty strings**, **single-character strings**, and **already palindromic strings**.
✅ **Optimized Space Usage** → Uses **O(1)** extra space.

🚀 **Hope this helps! Happy Coding!** 🚀

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/valid-palindrome-ii/solutions/6445414/)_

```python
class Solution0680_ValidPalindromeIi_Approach2:
    def validPalindrome(self, s: str) -> bool:
        def is_palindrome(left, right):
            while left < right:
                if s[left] != s[right]:
                    return False
                left += 1
                right -= 1
            return True

        left, right = 0, len(s) - 1
        while left < right:
            if s[left] != s[right]:
                return is_palindrome(left + 1, right) or is_palindrome(left, right - 1)
            left += 1
            right -= 1
        return True
```

### 🐍 Python 3: NeetCode Python — [`Solution0680_ValidPalindromeIi_Approach3.py`](./Solution0680_ValidPalindromeIi_Approach3.py)

```python
class Solution0680_ValidPalindromeIi_Approach3:
    def validPalindrome(self, s: str) -> bool:
        i, j = 0, len(s) - 1
        
        while i < j:
            if s[i] == s[j]:
                i += 1
                j -= 1
            else:
                return self.validPalindromeUtil(s, i + 1, j) or self.validPalindromeUtil(s, i, j - 1)
        return True
    
    def validPalindromeUtil(self, s, i, j):
        while i < j:
            if s[i] == s[j]:
                i += 1
                j -= 1
            else:
                return False
        
        return True
```
