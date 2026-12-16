<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #12 — Integer to Roman

### *Bit Manipulation & Math · Hash Table, Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#12** | 🟡 Medium | Hash Table, Math, String | [`Solution0012_IntegerToRoman_Approach1.java`](./Solution0012_IntegerToRoman_Approach1.java) · [`Solution0012_IntegerToRoman_Approach2.java`](./Solution0012_IntegerToRoman_Approach2.java) | [Open Problem](https://leetcode.com/problems/integer-to-roman/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Seven different symbols represent Roman numerals with the following values:

Symbol | Value  
---|---  
I | 1  
V | 5  
X | 10  
L | 50  
C | 100  
D | 500  
M | 1000  
  
Roman numerals are formed by appending the conversions of decimal place values from highest to lowest. Converting a decimal place value into a Roman numeral has the following rules:

  * If the value does not start with 4 or 9, select the symbol of the maximal value that can be subtracted from the input, append that symbol to the result, subtract its value, and convert the remainder to a Roman numeral.
  * If the value starts with 4 or 9 use the **subtractive form** representing one symbol subtracted from the following symbol, for example, 4 is 1 (`I`) less than 5 (`V`): `IV` and 9 is 1 (`I`) less than 10 (`X`): `IX`. Only the following subtractive forms are used: 4 (`IV`), 9 (`IX`), 40 (`XL`), 90 (`XC`), 400 (`CD`) and 900 (`CM`).
  * Only powers of 10 (`I`, `X`, `C`, `M`) can be appended consecutively at most 3 times to represent multiples of 10. You cannot append 5 (`V`), 50 (`L`), or 500 (`D`) multiple times. If you need to append a symbol 4 times use the **subtractive form**.



Given an integer, convert it to a Roman numeral.

**Example 1:**

**Input:** num = 3749

**Output:** "MMMDCCXLIX"

**Explanation:**
    
    
    3000 = MMM as 1000 (M) + 1000 (M) + 1000 (M)
     700 = DCC as 500 (D) + 100 (C) + 100 (C)
      40 = XL as 10 (X) less of 50 (L)
       9 = IX as 1 (I) less of 10 (X)
    Note: 49 is not 1 (I) less of 50 (L) because the conversion is based on decimal places
    

**Example 2:**

**Input:** num = 58

**Output:** "LVIII"

**Explanation:**
    
    
    50 = L
     8 = VIII
    

**Example 3:**

**Input:** num = 1994

**Output:** "MCMXCIV"

**Explanation:**
    
    
    1000 = M
     900 = CM
      90 = XC
       4 = IV
    

**Constraints:**

  * `1 <= num <= 3999`

---

## ☕ Java Solutions

### 💡 Approach 1: Creating mappings + Bonus coding — [`Solution0012_IntegerToRoman_Approach1.java`](./Solution0012_IntegerToRoman_Approach1.java)

#### 📝 Explanation

**Intuition**

Creating mappings.

**Solution Video**

**[⭐️ Integer to Roman video is available from here](https://youtu.be/SFDETXM6-6Y)**

Thank you for your support!

---

**Approach**

We already knew how to convert the input number to roman.

In this case,

**How can we create the roman?**

Simply, we create number mapping corresponding to roman. From the description, we can create

Then iterate through `value_symbols` one by one. The first value is `1000` and roman is `M`. In this case, we need 3 `M`, so if we divide `num` by `1000`, we can get `3`.

After that, just multiply count(= `3`) by `M`, so that we can get `MMM`.

Next we want to create hundreds place. That's why we should remove thousands place.

Luckily, we have count(= `3`) and `1000` from `value_symbols`. We can do like this.

Next we have `900` and `CM`. We will repeat the same algorithm.

I'll speed up.

Actually, nothing happened, because `num` was already smaller than `900`.

`500` and `D`

Let me skip `400` and `D`. Nothing will happen.

`100` and `C`

Let me skip `90` and `XC`, `50` and `L`. Nothing will happen.

`40` and `XL`

Let me skip `10` and `X`. Nothing will happen.

`9` and `IX`

We stop itertation because we reached `0`.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Initialize the `value_symbols` List**:

   - This list contains tuples where each tuple consists of an integer value and its corresponding Roman numeral symbol.
   - The list is ordered from highest to lowest, ensuring that the largest possible Roman numerals are used first in the conversion.

2. **Initialize the Result List `res`**:

   - This list will store Roman numeral symbols in the correct order as they are determined in the loop.

3. **Loop Through `value_symbols`**:

   - Each iteration extracts a `value` and its corresponding `symbol` from the list `value_symbols`.
   - The loop will keep checking each symbol, starting from the largest (1000) down to the smallest (1).

4. **Check if `num` is Zero**:

   - If `num` is reduced to zero before the loop completes, the loop is exited early to avoid unnecessary iterations.

5. **Determine How Many Times the Current Symbol Fits**:

   - This divides `num` by `value` to get `count`, the number of times the current `symbol` can fit into `num` without exceeding it.
   - For example, if `num` is 3549 and `value` is 1000, `count` will be 3 (`3549 // 1000 = 3`).

6. **Append the Symbol(s) to `res`**:

   - The symbol is appended to `res`, repeated `count` times. This efficiently adds the correct amount of the current symbol to the result.
   - Using the previous example where `count` is 3 for the symbol 'M', `res.append('M' * 3)` would add "MMM" to `res`.

7. **Reduce `num` by the Amount Added**:

   - This subtracts `count * value` from `num`, effectively "using up" that part of the number.
   - In the example, `num` would be reduced from 3549 to 549 (`3549 - (3 * 1000) = 549`).

8. **Continue Loop Until `num` is Zero**:
   - The loop continues, moving to the next `value` and `symbol`, and repeats steps 5 to 7 until `num` is zero.

9. **Return the Final Roman Numeral String**:

   - The `res` list, which now contains the Roman numeral symbols in the correct order, is joined into a single string and returned as the result.

---

**Bonus**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$

---

**Related Question**

**[⭐️ 13. Roman to Integer video is available from here](https://youtu.be/yUYp0LlVXH4)**

_Explanation source: [original post](https://leetcode.com/problems/integer-to-roman/solutions/6034491/)_

```java
import java.util.*;

public class Solution0012_IntegerToRoman_Approach1 {
    public String intToRoman(int num) {
        final int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        final String[] symbols = {"M", "CM", "D",  "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < values.length; ++i) {
            if (num == 0)
                break;
            while (num >= values[i]) {
                sb.append(symbols[i]);
                num -= values[i];
            }
        }

        return sb.toString();        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0012_IntegerToRoman_Approach2.java`](./Solution0012_IntegerToRoman_Approach2.java)

```java
import java.util.*;

public class Solution0012_IntegerToRoman_Approach2 {
    public String intToRoman(int num) {
        int[] vals = new int[] {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = new String[] {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        StringBuilder res = new StringBuilder();
        for (int i = 0; i < vals.length && num >= 0; i++) {
            while (num >= vals[i]) {
                num -= vals[i];
                res.append(symbols[i]);
            }
        }
        return res.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0012_IntegerToRoman_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0012_integer_to_roman/java/Solution0012_IntegerToRoman_Approach1Test.java)
- [`Solution0012_IntegerToRoman_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0012_integer_to_roman/java/Solution0012_IntegerToRoman_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
