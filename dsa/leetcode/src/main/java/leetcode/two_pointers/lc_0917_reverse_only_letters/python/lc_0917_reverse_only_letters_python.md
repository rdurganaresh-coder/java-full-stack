[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #917 — Reverse Only Letters (Python)

## 📖 Problem Statement

Given a string `s`, reverse the string according to the following rules:

  * All the characters that are not English letters remain in the same position.
  * All the English letters (lowercase or uppercase) should be reversed.



Return `s` _after reversing it_.

**Example 1:**
    
    
    **Input:** s = "ab-cd"
    **Output:** "dc-ba"
    

**Example 2:**
    
    
    **Input:** s = "a-bC-dEf-ghIj"
    **Output:** "j-Ih-gfE-dCba"
    

**Example 3:**
    
    
    **Input:** s = "Test1ng-Leet=code-Q!"
    **Output:** "Qedo1ct-eeLg=ntse-T!"
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of characters with ASCII values in the range `[33, 122]`.
  * `s` does not contain `'\"'` or `'\\'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0917_ReverseOnlyLetters_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0917_reverse_only_letters/Solution0917_ReverseOnlyLetters_Approach1_test.py) · [`Solution0917_ReverseOnlyLetters_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0917_reverse_only_letters/Solution0917_ReverseOnlyLetters_Approach2_test.py) · [`Solution0917_ReverseOnlyLetters_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0917_reverse_only_letters/Solution0917_ReverseOnlyLetters_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0917_ReverseOnlyLetters_Approach1.py`](./Solution0917_ReverseOnlyLetters_Approach1.py)

```python
class Solution0917_ReverseOnlyLetters_Approach1(object):
    def reverseOnlyLetters(self, S):
        letters = [c for c in S if c.isalpha()]
        ans = []
        for c in S:
            if c.isalpha():
                ans.append(letters.pop())
            else:
                ans.append(c)
        return "".join(ans)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0917_ReverseOnlyLetters_Approach2.py`](./Solution0917_ReverseOnlyLetters_Approach2.py)

```python
class Solution0917_ReverseOnlyLetters_Approach2(object):
    def reverseOnlyLetters(self, S):
        ans = []
        j = len(ans) - 1
        for i, x in enumerate(S):
            if x.isalpha():
                while not S[j].isalpha():
                    j -= 1
                ans.append(S[j])
                j -= 1
            else:
                ans.append(x)

        return "".join(ans)
```

### 🐍 Python 3: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution0917_ReverseOnlyLetters_Approach3.py`](./Solution0917_ReverseOnlyLetters_Approach3.py)

#### 📝 Explanation

**Intuition**

When I first approached this problem, I realized we need to reverse only the letters while keeping non-letter characters in their original positions. A two-pointer approach seemed perfect - one pointer from the start and one from the end, swapping letters when both pointers point to alphabetic characters.

**Approach**

The solution uses a two-pointer technique:
1. Initialize two pointers: `start` at the beginning and `end` at the end of the string
2. Convert the string to a list for easier character swapping
3. Loop while the pointers haven't crossed:
   - If both characters at `start` and `end` are letters, swap them and move both pointers inward
   - If the character at `start` is not a letter, move `start` forward to find the next letter
   - If the character at `end` is not a letter, move `end` backward to find the next letter
4. Continue until the pointers meet or cross
5. Join the list back into a string and return it

This approach efficiently reverses only the alphabetic characters without affecting non-letter characters.

**Complexity**

- Time complexity: $$O(n)$$
  where n is the length of the string. We traverse the string once with our two pointers, and each character is visited at most once.

- Space complexity: $$O(n)$$
  where n is the length of the string. We convert the string to a list for in-place modification, which requires O(n) space.

_Explanation source: [original post](https://leetcode.com/problems/reverse-only-letters/solutions/7318468/)_

```python
class Solution0917_ReverseOnlyLetters_Approach3(object):
    def reverseOnlyLetters(self, s):
        start = 0
        end = len(s) - 1
        s = list(s)
        while True:
            if start >= end:
                break

            if s[start].isalpha() and s[end].isalpha():
                s[start], s[end] = s[end], s[start]
                start += 1
                end -= 1

            elif not s[start].isalpha():
                start += 1

            else:
                end -= 1

        return ''.join(s)
```
