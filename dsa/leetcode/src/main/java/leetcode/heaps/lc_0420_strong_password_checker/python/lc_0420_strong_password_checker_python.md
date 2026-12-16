[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #420 — Strong Password Checker (Python)

## 📖 Problem Statement

A password is considered strong if the below conditions are all met:

  * It has at least `6` characters and at most `20` characters.
  * It contains at least **one lowercase** letter, at least **one uppercase** letter, and at least **one digit**.
  * It does not contain three repeating characters in a row (i.e., `"B _**aaa**_ bb0"` is weak, but `"B** _aa_** b _**a**_ 0"` is strong).



Given a string `password`, return _the minimum number of steps required to make`password` strong. If `password` is already strong, return `0`._

In one step, you can:

  * Insert one character to `password`,
  * Delete one character from `password`, or
  * Replace one character of `password` with another character.



**Example 1:**
    
    
    **Input:** password = "a"
    **Output:** 5
    

**Example 2:**
    
    
    **Input:** password = "aA1"
    **Output:** 3
    

**Example 3:**
    
    
    **Input:** password = "1337C0d3"
    **Output:** 0
    

**Constraints:**

  * `1 <= password.length <= 50`
  * `password` consists of letters, digits, dot `'.'` or exclamation mark `'!'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0420_StrongPasswordChecker_test.py`](../../../../../../test/python/heaps/lc_0420_strong_password_checker/Solution0420_StrongPasswordChecker_test.py)

### 🐍 Python 1: 🌟Step by Step Solution✅🔥||Using Hashmap and Greedy — [`Solution0420_StrongPasswordChecker.py`](./Solution0420_StrongPasswordChecker.py)

#### 📝 Explanation

**Intuition**

- This is a simple approach where, after analyzing the problem, we are naturally drawn toward determining if the password is strong using a hashmap, while considering edge cases to ensure correctness.

---
**Approach**

- Here, we first:
1. **Check for the edge case** when the size of the inputted password is `0`. In this case, we can simply return `6`, as this is the minimum length required for a strong password (the alphanumeric characters are already accounted for).
2. **Check for the edge case** when the size of the inputted password is `1`. Here, we can return `5` because, using a simple formula, the minimum required length (`6`) minus the length of the string (`1`) gives the value to be returned.
3. **Check for consecutive characters**: We then check the string for consecutive digits or alphabets. This will help us calculate the number of replacements or removals (`cnt`) needed to ensure the password is strong.
4. **Create a hashmap (`mpp`)** to track the count of uppercase letters, lowercase letters, and digits in the password. This helps us determine what additions are required to make the password valid.
5. **Check missing types**: If there are missing character types (uppercase, lowercase, or digits), and the size of the password is less than `6`, we return the maximum of `(6 - size of password)` to add characters or `cnt1`, which is the number of missing types we need to add to ensure a valid password.
6. **Handle consecutive sequences**: There is a special case where we have 3 consecutive identical characters (e.g., in the case `"aaaaAAAAAA000000123456"`). To fix this, we use a vector (`res`) to track how many reductions we need to make in order to address the 3 consecutive characters in the series.
7. **Ensure the password size is within limits**: We use a loop to ensure the size is less than or equal to `20` after performing the necessary operations on the password.
8. **Final return**: If the password size is within the required limits, we return the maximum of `cnt1` (the number of missing alphanumeric characters) or `cnt` (the number of consecutive characters to fix).

---
**Complexity**

- **Time complexity:**
$$O(n)$$, where \( n \) is the length of the string `s`.
- **Space complexity:**
$$O(1)$$, as the space used is constant.

---
**Implementation**

_Explanation source: [original post](https://leetcode.com/problems/strong-password-checker/solutions/6037385/)_

```python
class Solution0420_StrongPasswordChecker(object):
    def strongPasswordChecker(self, s):
        # edge case where s size is 0
        if len(s) == 0:
            return 6
        # edge case where s size is 1
        if len(s) == 1:
            return 5

        cnt = 0  # no. of changes needed for consecutive characters
        mpp = {"uppercase": 0, "lowercase": 0, "digits": 0}
        i = 0

        # We use a hashmap to check the number of 1.) Uppercases' 2.) Lowercases' 3.) Numbers
        while i < len(s):
            if s[i].isupper(): mpp["uppercase"] += 1
            elif s[i].islower(): mpp["lowercase"] += 1
            elif s[i].isdigit(): mpp["digits"] += 1

            # checking if there are 3 consecutive characters
            j = i
            while j < len(s) and s[i] == s[j]:
                j += 1
            length = j - i
            if length >= 3:
                cnt += length // 3
            i = j

        cnt1 = 0  # To check if one of the alphanumeric's is not present in the password
        if mpp["uppercase"] == 0: cnt1 += 1
        if mpp["lowercase"] == 0: cnt1 += 1
        if mpp["digits"] == 0: cnt1 += 1

        # If the password size is less than 6, return the number of characters needed to reach size 6
        if len(s) < 6:
            return max(6 - len(s), cnt1)
        elif len(s) > 20:
            length = len(s) - 20
            res = [0] * 3  # No. of reductions needed when 3 consecutive characters are present in a series
            i = 0
            while i < len(s):
                j = i
                while j < len(s) and s[i] == s[j]:
                    j += 1
                lenConsec = j - i
                if lenConsec >= 3:
                    res[lenConsec % 3] += 1
                i = j

            for k in range(3):
                if length <= 0:
                    break
                mini = min(res[k], length // (k + 1))
                cnt -= mini
                length -= mini * (k + 1)

            cnt -= length // 3
            return (len(s) - 20) + max(cnt, cnt1)

        # If the size is within limits, return maximum of missing types or required consecutive fixes
        return max(cnt, cnt1)
```
