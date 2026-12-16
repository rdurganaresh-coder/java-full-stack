[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #405 — Convert a Number to Hexadecimal (Python)

## 📖 Problem Statement

Given a 32-bit integer `num`, return _a string representing its hexadecimal representation_. For negative integers, [two’s complement](https://en.wikipedia.org/wiki/Two%27s_complement) method is used.

All the letters in the answer string should be lowercase characters, and there should not be any leading zeros in the answer except for the zero itself.

**Note:** You are not allowed to use any built-in library method to directly solve this problem.

**Example 1:**
    
    
    **Input:** num = 26
    **Output:** "1a"
    

**Example 2:**
    
    
    **Input:** num = -1
    **Output:** "ffffffff"
    

**Constraints:**

  * `-2^31 <= num <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0405_ConvertANumberToHexadecimal_test.py`](../../../../../../test/python/math_bits/lc_0405_convert_a_number_to_hexadecimal/Solution0405_ConvertANumberToHexadecimal_test.py)

### 🐍 Python 1: [Python3] One line — [`Solution0405_ConvertANumberToHexadecimal.py`](./Solution0405_ConvertANumberToHexadecimal.py)

#### 📝 Explanation

Using **str.format()** method we can convert to **hexadecimal** format. This option is also aviable for **binary**, **octal** and **decimal** representation with 'b', 'o', 'd' case respectively.

_Explanation source: [original post](https://leetcode.com/problems/convert-a-number-to-hexadecimal/solutions/2241800/)_

```python
class Solution0405_ConvertANumberToHexadecimal:
    def toHex(self, num: int) -> str:
        return "{0:x}".format(num) if num >= 0 else "{0:x}".format(num + 2 ** 32)
```
