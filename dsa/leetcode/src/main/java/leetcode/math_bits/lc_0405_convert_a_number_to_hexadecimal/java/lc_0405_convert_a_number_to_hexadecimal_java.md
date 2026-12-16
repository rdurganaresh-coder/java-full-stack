<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #405 — Convert a Number to Hexadecimal

### *Bit Manipulation & Math · Math, String, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#405** | 🟢 Easy | Math, String, Bit Manipulation | [`Solution0405_ConvertANumberToHexadecimal.java`](./Solution0405_ConvertANumberToHexadecimal.java) | [Open Problem](https://leetcode.com/problems/convert-a-number-to-hexadecimal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution0405_ConvertANumberToHexadecimal.java`](./Solution0405_ConvertANumberToHexadecimal.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

**1. `if (num == 0) return "0";`**

- **Why?**
  If the number `num` is zero, then its hexadecimal representation is simply `"0"'.
- **Why?**
  To avoid performing unnecessary calculations for zero.

---

**2. `char[] hexChars = "0123456789abcdef".toCharArray();`**

- **Why?**
  This is a "table" of characters for hexadecimal digits.:
  `0, 1, 2, ..., 9, a, b, c, d, e, f`.
- **Why?**
  When we divide a number by 16, the remainder (`0` to `15`) will match the character from this table.
  For example:
- Remainder `10` → symbol `a",
- Remainder `15` → symbol `f".

---

**3. `StringBuilder sb = new StringBuilder();`**

- **Why?**
`StringBuilder` is needed to assemble a string step by step (it is more efficient than concatenation of `String').

---

**4. `while (num != 0) { ... }`**

- **Why?**
  The loop runs until the number `num` becomes zero.
- **Why?**
  At each step, we "cut off" the last 4 bits (1 hexadecimal digit) from the number and reduce the `num`.

---

**5. `int rem = num & 15;`**

- **Why?**
  We take the last 4 bits of the number (this is equivalent to `num %16`).
- **Why?**
  The hexadecimal digit is the remainder of the division by 16.
  The operation `num & 15' is faster than `%'.

---

**6. `sb.append(hexChars[rem]);`**

- **Why?**
  Adding the character corresponding to the remainder of `rem` to the `StringBuilder'.
- **Example:**
  If `rem = 11`, then `hexChars[11] = 'b'.

---

**7. `num >>>= 4;`**

- **Why?**
  We shift the bits of the number to the right by 4 (it's like dividing by 16, but faster).
- **Why `>>>` and not `>>'?**
`>>>` is an unsigned shift (handles negative numbers correctly).

---

**8. `return sb.reverse().toString();`**

- **Why?**
  We collected the numbers ** from the youngest to the oldest** (for example, for `26` there was `a", then `1"), but we need the reverse order (`"1a"`).
- **Why?**
  In hexadecimal notation, the upper digits are written on the left.

---

**Example for `num = 26` (16-bit: "1a")**

1. **The first iteration:**
   - `rem = 26 & 15 = 10` → `'a'`
   - `num = 26 >>> 4 = 1`
   - `sb = ["a"]`

2. **The second iteration:**
- `rem = 1 & 15 = 1` → `1"
- ` num = 1 >>> 4 = 0` ( the loop ends)
- `sb = ["a", "1"]`

3. **Reverse:**
   - `sb.reverse()` → `"1a"`

---

_Explanation source: [original post](https://leetcode.com/problems/convert-a-number-to-hexadecimal/solutions/7080965/)_

```java
import java.util.*;

public class Solution0405_ConvertANumberToHexadecimal {
    public String toHex(int num) {
        return Integer.toHexString(num);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0405_ConvertANumberToHexadecimalTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0405_convert_a_number_to_hexadecimal/java/Solution0405_ConvertANumberToHexadecimalTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
