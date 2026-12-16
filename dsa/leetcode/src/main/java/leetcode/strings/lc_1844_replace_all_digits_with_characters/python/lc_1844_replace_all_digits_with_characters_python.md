[← Back to Strings](../../README.md)

# 🧩 #1844 — Replace All Digits with Characters (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `s` that has lowercase English letters in its **even** indices and digits in its **odd** indices.

You must perform an operation `shift(c, x)`, where `c` is a character and `x` is a digit, that returns the `x^th` character after `c`.

  * For example, `shift('a', 5) = 'f'` and `shift('x', 0) = 'x'`.



For every **odd** index `i`, you want to replace the digit `s[i]` with the result of the `shift(s[i-1], s[i])` operation.

Return `s` __ after replacing all digits. It is **guaranteed** that __`shift(s[i-1], s[i])`__ will never exceed __`'z'`.

**Note** that `shift(c, x)` is **not** a preloaded function, but an operation _to be implemented_ as part of the solution.

**Example 1:**
    
    
    **Input:** s = "a1c1e1"
    **Output:** "abcdef"
    **Explanation:** The digits are replaced as follows:
    - s[1] -> shift('a',1) = 'b'
    - s[3] -> shift('c',1) = 'd'
    - s[5] -> shift('e',1) = 'f'

**Example 2:**
    
    
    **Input:** s = "a1b2c3d4e"
    **Output:** "abbdcfdhe"
    **Explanation:** The digits are replaced as follows:
    - s[1] -> shift('a',1) = 'b'
    - s[3] -> shift('b',2) = 'd'
    - s[5] -> shift('c',3) = 'f'
    - s[7] -> shift('d',4) = 'h'

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists only of lowercase English letters and digits.
  * `shift(s[i-1], s[i]) <= 'z'` for all **odd** indices `i`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1844_ReplaceAllDigitsWithCharacters_Approach1_test.py`](../../../../../../test/python/strings/lc_1844_replace_all_digits_with_characters/Solution1844_ReplaceAllDigitsWithCharacters_Approach1_test.py) · [`Solution1844_ReplaceAllDigitsWithCharacters_Approach2_test.py`](../../../../../../test/python/strings/lc_1844_replace_all_digits_with_characters/Solution1844_ReplaceAllDigitsWithCharacters_Approach2_test.py) · [`Solution1844_ReplaceAllDigitsWithCharacters_Approach3_test.py`](../../../../../../test/python/strings/lc_1844_replace_all_digits_with_characters/Solution1844_ReplaceAllDigitsWithCharacters_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1844_ReplaceAllDigitsWithCharacters_Approach1.py`](./Solution1844_ReplaceAllDigitsWithCharacters_Approach1.py)

```python
class Solution1844_ReplaceAllDigitsWithCharacters_Approach1:
    def replaceDigits(self, s: str) -> str:
        n = len(s)
        arr = list(s)
        for i in range(1, n, 2):
            arr[i] = chr(ord(arr[i - 1]) + int(arr[i]))
        return "".join(arr)
```

### 🐍 Python 2: ✅ Shift Happens on Every Odd Index | Simple Loop | In Place — [`Solution1844_ReplaceAllDigitsWithCharacters_Approach2.py`](./Solution1844_ReplaceAllDigitsWithCharacters_Approach2.py)

#### 📝 Explanation

The problem is pretty straightforward: for every odd index, replace the digit with the letter before it, shifted by that digit.

**One detail**
The digit is stored as a character, and its code is  ( is ascii code for ). So adding the code of the previous letter and subtracting  gives exactly the code of the shifted letter.

**Complexity**

$$O(n)$$ Time and $$O(n)$$ Space

The loop itself works in place. The $$O(n)$$ space is only for copying the string into something mutable, which is needed in every language where strings are immutable. In C++ the string is mutable, so there it is $$O(1)$$ extra space.

_Explanation source: [original post](https://leetcode.com/problems/replace-all-digits-with-characters/solutions/8644916/)_

```python
class Solution1844_ReplaceAllDigitsWithCharacters_Approach2:
    def replaceDigits(self, s: str) -> str:
        b = bytearray(s, 'ascii')
        for i in range(1, len(b), 2):
            b[i] += b[i - 1] - 48
        return b.decode()
```

### 🐍 Python 3: God is Great 553 — [`Solution1844_ReplaceAllDigitsWithCharacters_Approach3.py`](./Solution1844_ReplaceAllDigitsWithCharacters_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/replace-all-digits-with-characters/solutions/8645066/)_

```python
class Solution1844_ReplaceAllDigitsWithCharacters_Approach3:
    def replaceDigits(self, s: str) -> str:
        l = ""
        val = 0
        for i in s:
            if i.isalpha():
                l += i
                val = ord(i)
            else:
                l += str(chr(val+int(i)))
        return l
```
