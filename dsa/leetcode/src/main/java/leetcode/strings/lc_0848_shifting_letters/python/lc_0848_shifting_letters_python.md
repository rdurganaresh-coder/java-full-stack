[← Back to Strings](../../README.md)

# 🧩 #848 — Shifting Letters (Python)

## 📖 Problem Statement

You are given a string `s` of lowercase English letters and an integer array `shifts` of the same length.

Call the `shift()` of a letter, the next letter in the alphabet, (wrapping around so that `'z'` becomes `'a'`).

  * For example, `shift('a') = 'b'`, `shift('t') = 'u'`, and `shift('z') = 'a'`.



Now for each `shifts[i] = x`, we want to shift the first `i + 1` letters of `s`, `x` times.

Return _the final string after all such shifts to s are applied_.

**Example 1:**
    
    
    **Input:** s = "abc", shifts = [3,5,9]
    **Output:** "rpl"
    **Explanation:** We start with "abc".
    After shifting the first 1 letters of s by 3, we have "dbc".
    After shifting the first 2 letters of s by 5, we have "igc".
    After shifting the first 3 letters of s by 9, we have "rpl", the answer.
    

**Example 2:**
    
    
    **Input:** s = "aaa", shifts = [1,2,3]
    **Output:** "gfd"
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.
  * `shifts.length == s.length`
  * `0 <= shifts[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0848_ShiftingLetters_Approach1_test.py`](../../../../../../test/python/strings/lc_0848_shifting_letters/Solution0848_ShiftingLetters_Approach1_test.py) · [`Solution0848_ShiftingLetters_Approach2_test.py`](../../../../../../test/python/strings/lc_0848_shifting_letters/Solution0848_ShiftingLetters_Approach2_test.py) · [`Solution0848_ShiftingLetters_Approach3_test.py`](../../../../../../test/python/strings/lc_0848_shifting_letters/Solution0848_ShiftingLetters_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0848_ShiftingLetters_Approach1.py`](./Solution0848_ShiftingLetters_Approach1.py)

```python
class Solution0848_ShiftingLetters_Approach1(object):
    def shiftingLetters(self, S, shifts):
        ans = []
        X = sum(shifts) % 26
        for i, c in enumerate(S):
            index = ord(c) - ord('a')
            ans.append(chr(ord('a') + (index + X) % 26))
            X = (X - shifts[i]) % 26

        return "".join(ans)
```

### 🐍 Python 2: ✅[2-lines Single loop]✅ SUPER SIMPLE CODE🗝️| BEATS 100%⚡🍨(all💯) w EXPLANATION — [`Solution0848_ShiftingLetters_Approach2.py`](./Solution0848_ShiftingLetters_Approach2.py)

#### 📝 Explanation

**Intuition**

We are given a string `s` and a vector `shifts`. The goal is to shift each character of the string `s` by a cumulative sum of the corresponding shifts, starting from the rightmost character. The sum of shifts for each character is accumulated and then applied to the character, ensuring that the result stays within the bounds of lowercase letters.

**Approach**

1. Initialize a variable `maxi` to store the cumulative shift sum.
2. Iterate through the `shifts` vector from the last index to the first.
    - For each character at index `i` in `s`, add `shifts[i]` to `maxi`.
    - Modify `s[i]` by shifting it by `maxi` positions, ensuring the result stays within the lowercase letters (`'a'` to `'z'`) using modulo 26.
3. Return the modified string `s`.

**Complexity**

- **Time Complexity**:
  - Iterating through the `shifts` vector takes O(n) time, where `n` is the size of the `shifts` vector.
  - For each iteration, applying the shift to the character involves constant-time operations.
  - Overall: **O(n)**.

- **Space Complexity**:
  - We only use a few extra variables (`maxi`), and no additional space is used beyond modifying the string `s` in place.
  - Overall: **O(1)**.

**Code**:

**Example**

Imagine we’re shifting `'b'` with a cumulative shift of 28:
1. `'b' - 'a' = 1` (numeric position of `'b'`).
2. Add the shift: `1 + 28 = 29`.
3. Wrap around the alphabet: `29 % 26 = 3`.
4. Convert back to a character: `'a' + 3 = 'd'`.

Result: `'b'` shifts to `'d'`. This process handles all edge cases, like wrapping past `'z'`.

---
(HAVEN'T GIVEN SOLUTION EXACTLY THIS WAY FOR OTHER LANGUAGES, THIS TIME , anyway ill share code thats almost 100% efficient)
OTHER LANGUAGES HAVE DIFFERENT WAY OF HANDLING ASCII , SO KEEP THAT IN MIND WHILE YOU IMPLEMENT THIS CODE IN YOUR LANGUAGE <3

```

_Explanation source: [original post](https://leetcode.com/problems/shifting-letters/solutions/6313868/)_

```python
class Solution0848_ShiftingLetters_Approach2:
    def shiftingLetters(self, s: str, shifts: List[int]) -> str:
        result = [''] * len(s)
        cumulative_shift = 0

        for index in range(len(s) - 1, -1, -1):
            cumulative_shift = cumulative_shift + shifts[index]
            result[index] = chr((ord(s[index]) - 97 + cumulative_shift) % 26 + 97)

        return ''.join(result)
```

### 🐍 Python 3:  [Beats 99.03%🔥] | Easiest Solution🚀 | Java, Python, C++, JavaScript — [`Solution0848_ShiftingLetters_Approach3.py`](./Solution0848_ShiftingLetters_Approach3.py)

#### 📝 Explanation

**💡 Intuition**

To apply a shift for each character, we notice the **total shift at each index is cumulative** from the end to the start.
We use a running sum from the back and apply modulo 26 to avoid overflow and wrap around the alphabet.

---

**🛠️ Approach**

- Traverse the string from the end.
- Keep a `sum` of shifts in reverse order.
- For each character:
  - Convert it to its alphabetical index (`0-25`).
  - Add the running `sum` of shifts.
  - Use modulo 26 for wrapping.
  - Convert back to character.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(n)$$ (for character array)

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/shifting-letters/solutions/6914663/)_

```python
class Solution0848_ShiftingLetters_Approach3:
    def shiftingLetters(self, s: str, shifts: List[int]) -> str:
        total = 0
        res = list(s)
        for i in range(len(s)-1, -1, -1):
            total += shifts[i]
            res[i] = chr((ord(s[i]) - ord('a') + total) % 26 + ord('a'))
        return ''.join(res)
```
