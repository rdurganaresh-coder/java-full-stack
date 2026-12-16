[← Back to Strings](../../README.md)

# 🧩 #2810 — Faulty Keyboard (Python)

## 📖 Problem Statement

Your laptop keyboard is faulty, and whenever you type a character `'i'` on it, it reverses the string that you have written. Typing other characters works as expected.

You are given a **0-indexed** string `s`, and you type each character of `s` using your faulty keyboard.

Return _the final string that will be present on your laptop screen._

**Example 1:**
    
    
    **Input:** s = "string"
    **Output:** "rtsng"
    **Explanation:** 
    After typing first character, the text on the screen is "s".
    After the second character, the text is "st". 
    After the third character, the text is "str".
    Since the fourth character is an 'i', the text gets reversed and becomes "rts".
    After the fifth character, the text is "rtsn". 
    After the sixth character, the text is "rtsng". 
    Therefore, we return "rtsng".
    

**Example 2:**
    
    
    **Input:** s = "poiinter"
    **Output:** "ponter"
    **Explanation:** 
    After the first character, the text on the screen is "p".
    After the second character, the text is "po". 
    Since the third character you type is an 'i', the text gets reversed and becomes "op". 
    Since the fourth character you type is an 'i', the text gets reversed and becomes "po".
    After the fifth character, the text is "pon".
    After the sixth character, the text is "pont". 
    After the seventh character, the text is "ponte". 
    After the eighth character, the text is "ponter". 
    Therefore, we return "ponter".

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of lowercase English letters.
  * `s[0] != 'i'`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2810_FaultyKeyboard_Approach1_test.py`](../../../../../../test/python/strings/lc_2810_faulty_keyboard/Solution2810_FaultyKeyboard_Approach1_test.py) · [`Solution2810_FaultyKeyboard_Approach2_test.py`](../../../../../../test/python/strings/lc_2810_faulty_keyboard/Solution2810_FaultyKeyboard_Approach2_test.py)

### 🐍 Python 1: 2810. Faulty Keyboard, Time complexity: O(N), Space complexity: O(N) — [`Solution2810_FaultyKeyboard_Approach1.py`](./Solution2810_FaultyKeyboard_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/faulty-keyboard/solutions/6177551/)_

```python
class Solution2810_FaultyKeyboard_Approach1:
    def finalString(self, s):
        len_s = len(s)

        ret_val = ''

        i = 0
        while (i < len_s):
            if (s[i] == 'i'):
                ret_val = ret_val[::-1]
            else:
                ret_val += s[i]

            i += 1

        return ret_val
```

### 🐍 Python 2: Very simple and easy. — [`Solution2810_FaultyKeyboard_Approach2.py`](./Solution2810_FaultyKeyboard_Approach2.py)

```python
class Solution2810_FaultyKeyboard_Approach2:
    def finalString(self, s: str) -> str:
        result = []
        # Process each character in the input string
        for char in s:
            if char == 'i':
                # Reverse the current string when 'i' is encountered
                result.reverse()
            else:
                # Append normal characters
                result.append(char)
    return ''.join(result)
```
