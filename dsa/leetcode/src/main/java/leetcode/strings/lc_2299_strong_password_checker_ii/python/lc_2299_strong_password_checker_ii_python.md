[← Back to Strings](../../README.md)

# 🧩 #2299 — Strong Password Checker II (Python)

## 📖 Problem Statement

A password is said to be **strong** if it satisfies all the following criteria:

  * It has at least `8` characters.
  * It contains at least **one lowercase** letter.
  * It contains at least **one uppercase** letter.
  * It contains at least **one digit**.
  * It contains at least **one special character**. The special characters are the characters in the following string: `"!@#$%^&*()-+"`.
  * It does **not** contain `2` of the same character in adjacent positions (i.e., `"aab"` violates this condition, but `"aba"` does not).



Given a string `password`, return `true` _if it is a**strong** password_. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** password = "IloveLe3tcode!"
    **Output:** true
    **Explanation:** The password meets all the requirements. Therefore, we return true.
    

**Example 2:**
    
    
    **Input:** password = "Me+You--IsMyDream"
    **Output:** false
    **Explanation:** The password does not contain a digit and also contains 2 of the same character in adjacent positions. Therefore, we return false.
    

**Example 3:**
    
    
    **Input:** password = "1aB!"
    **Output:** false
    **Explanation:** The password does not meet the length requirement. Therefore, we return false.

**Constraints:**

  * `1 <= password.length <= 100`
  * `password` consists of letters, digits, and special characters: `"!@#$%^&*()-+"`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2299_StrongPasswordCheckerIi_test.py`](../../../../../../test/python/strings/lc_2299_strong_password_checker_ii/Solution2299_StrongPasswordCheckerIi_test.py)

### 🐍 Python 1: 2299. Strong Password Checker II, Time complexity: O(N), Space complexity: O(1) — [`Solution2299_StrongPasswordCheckerIi.py`](./Solution2299_StrongPasswordCheckerIi.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/strong-password-checker-ii/solutions/6170565/)_

```python
class Solution2299_StrongPasswordCheckerIi:
    def strongPasswordCheckerII(self, password):
        len_password = len(password)

        condition_1 = len_password >= 8

        condition_2 = False
        i = 0
        while (i < len_password):
            c = password[i]
            if (ord(c) in range(ord('a'), ord('z')+1)):
                condition_2 = True
            i += 1

        condition_3 = False
        i = 0
        while (i < len_password):
            c = password[i]
            if (ord(c) in range(ord('A'), ord('Z')+1)):
                condition_3 = True
            i += 1

        condition_4 = False
        i = 0
        while (i < len_password):
            c = password[i]
            if (ord(c) in range(ord('0'), ord('9')+1)):
                condition_4 = True
            i += 1

        special_chars_map = {'!': True, '@': True, '#':True, '$':True,'%':True,'^':True,'&':True,'*':True,'(':True,')':True,'-':True,'+':True}
        condition_5 = False
        i = 0
        while (i < len_password):
            c = password[i]
            if (c in special_chars_map.keys()):
                condition_5 = True
            i += 1

        condition_6 = True
        prev_c = None
        i = 0
        while (i < len_password):
            c = password[i]
            if (prev_c is not None and c == prev_c):
                condition_6 = False
            prev_c = c
            i += 1

        return condition_1 and condition_2 and condition_3 and condition_4 and condition_5 and condition_6
```
