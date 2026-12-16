[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #125 — Valid Palindrome (Python)

## 📖 Problem Statement

A phrase is a **palindrome** if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

Given a string `s`, return `true` _if it is a**palindrome** , or _`false` _otherwise_.

**Example 1:**
    
    
    **Input:** s = "A man, a plan, a canal: Panama"
    **Output:** true
    **Explanation:** "amanaplanacanalpanama" is a palindrome.
    

**Example 2:**
    
    
    **Input:** s = "race a car"
    **Output:** false
    **Explanation:** "raceacar" is not a palindrome.
    

**Example 3:**
    
    
    **Input:** s = " "
    **Output:** true
    **Explanation:** s is an empty string "" after removing non-alphanumeric characters.
    Since an empty string reads the same forward and backward, it is a palindrome.
    

**Constraints:**

  * `1 <= s.length <= 2 * 10^5`
  * `s` consists only of printable ASCII characters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0125_ValidPalindrome_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0125_valid_palindrome/Solution0125_ValidPalindrome_Approach1_test.py) · [`Solution0125_ValidPalindrome_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0125_valid_palindrome/Solution0125_ValidPalindrome_Approach2_test.py) · [`Solution0125_ValidPalindrome_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0125_valid_palindrome/Solution0125_ValidPalindrome_Approach3_test.py)

### 🐍 Python 1: 【Video】Transforming the input string — [`Solution0125_ValidPalindrome_Approach1.py`](./Solution0125_ValidPalindrome_Approach1.py)

#### 📝 Explanation

**Intuition**

Transforming the input string.

---

**Solution Video Link**

**[⭐️ Valid Palindrome video is available from here](https://youtu.be/Q5qiN_Dx4Qs)**

Thank you for your support!

---

**Approach**

Simply, We change each alphabet character into lowercase and connect them.

Then, we use two pointers and itrate through from beginning and the last.

If two characters are the same, move both pointers to next, if not, we will return false immediately.

In the end left is greater than right, we stop itretation.

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**Bonus**

For Python users, what if we can't use `isalnum` in real interview? In that case, we can use `regular expression`.

⭐️ Point1

`[^a-zA-Z0-9]` is a regular expression pattern that matches any single character except for those in the range `a-z`, `A-Z`, or `0-9`. In other words, it matches all characters except alphabets and numbers.

If a matching character is found, we will replace it with an empty string.

⭐️ Point2

We can reverse the string with `s[::-1]`.

Actually, you can use it for the first solution.

Thank you for reading!

---

Thank you for reading my post.

---

**Other Palindrome video**

**[⭐️ 9. Palindrome Number is available from here](https://youtu.be/CijisxopxqM)**

_Explanation source: [original post](https://leetcode.com/problems/valid-palindrome/solutions/6170976/)_

```python
class Solution0125_ValidPalindrome_Approach1:
    def isPalindrome(self, s: str) -> bool:
        s = ''.join(c.lower() for c in s if c.isalnum())
        left = 0 
        right = len(s) - 1

        while left < right:
            if s[left] != s[right]:
                return False
            left += 1
            right -= 1

        return True
```

### 🐍 Python 2: Clean & Simple ✨ | Efficient ⚡ | Beginner-Friendly 👶 | Easy Explanation 🧠 — [`Solution0125_ValidPalindrome_Approach2.py`](./Solution0125_ValidPalindrome_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem asks us to determine if a string is a palindrome after removing non-alphanumeric characters and converting to lowercase. We need to filter out spaces, punctuation, and other special characters, then check if the cleaned string reads the same forwards and backwards.

**Approach**

We'll use a filtration and comparison strategy:
1. **Character filtering**: Iterate through each character and keep only alphanumeric ones
2. **Case normalization**: Convert uppercase letters to lowercase for consistent comparison
3. **String building**: Construct a cleaned version containing only normalized alphanumeric characters
4. **Palindrome check**: Compare the cleaned string with its reverse using slicing
5. **Boolean result**: Return true if they match, false otherwise

This approach handles all the preprocessing requirements before performing the actual palindrome verification.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the length of the input string, for character processing and string reversal.

- Space complexity: $$O(n)$$
  We create a new cleaned string that could be up to n characters long in the worst case.

**Code (Efficient)**

_Explanation source: [original post](https://leetcode.com/problems/valid-palindrome/solutions/7197820/)_

```python
class Solution0125_ValidPalindrome_Approach2(object):
    def isPalindrome(self, s):
        new = ""
        for i in s:
            if i.isalnum():
                new += i.lower()
        return new == new[::-1]
```

### 🐍 Python 3: Best Two Pointers approach - Beats 100%🔥| Simple & Clean  — [`Solution0125_ValidPalindrome_Approach3.py`](./Solution0125_ValidPalindrome_Approach3.py)

#### 📝 Explanation

**Intuition**

The code aims to determine whether a given string is a palindrome or not. A palindrome is a string that reads the same forwards and backwards. The code uses two pointers, to traverse the string from the beginning and end simultaneously. It skips non-alphanumeric characters and compares the corresponding characters. If at any point the characters are not equal, the string is not a palindrome. If the pointers meet or cross each other, that means the string is a palindrome.

**Approach**

1. **Initialize two pointers**:
   - `l` starts at the **beginning** of the string.
   - `r` starts at the **end** of the string.
   These pointers will help us compare characters from both ends of the string and move toward the center.

2. **Use a while loop to move the pointers**:
   - Continue looping while `l < r` (i.e., until the two pointers meet or cross).

3. **Skip non-alphanumeric characters**:
   - If the character at position `l` is **not** a letter or digit, increment `l` to skip it until we find the next alphanumeric character.
   - Similarly, if the character at position `r` is **not** a letter or digit, decrement `r` to skip it until we find the next alphanumeric character.

4. **Compare characters (case-insensitively)**:
   - If both `s[l]` and `s[r]` are alphanumeric, compare them **after converting to lowercase**.
   - If they are **not equal**, return `False` because the string is not a palindrome.
   - If they are equal, increment `l` and decrement `r` to move to the next characters and the loop continues.

5. **Final result**:
   - If the loop finishes without returning `False`, it means all corresponding characters were equal, so return `True`.

**Complexity**

- Time complexity: O(n)
- Space complexity: O(1)

**Please "Upvote" if you find it useful.😊**

_Explanation source: [original post](https://leetcode.com/problems/valid-palindrome/solutions/3652672/)_

```python
class Solution0125_ValidPalindrome_Approach3:
    def isPalindrome(self, s: str) -> bool:
        l = 0
        r = len(s) - 1

        while l < r:

            while l < r and s[l].isalnum() == False: 
                l += 1
            while r > l and s[r].isalnum() == False: 
                r -= 1
            if l > r or s[l].lower() != s[r].lower():
                return False
            else:
                l += 1
                r -= 1
        return True
```
