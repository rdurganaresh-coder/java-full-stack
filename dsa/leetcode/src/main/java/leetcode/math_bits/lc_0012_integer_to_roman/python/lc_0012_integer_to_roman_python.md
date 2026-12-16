[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #12 — Integer to Roman (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0012_IntegerToRoman_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0012_integer_to_roman/Solution0012_IntegerToRoman_Approach1_test.py) · [`Solution0012_IntegerToRoman_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0012_integer_to_roman/Solution0012_IntegerToRoman_Approach2_test.py)

### 🐍 Python 1: Creating mappings + Bonus coding — [`Solution0012_IntegerToRoman_Approach1.py`](./Solution0012_IntegerToRoman_Approach1.py)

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

```python
class Solution0012_IntegerToRoman_Approach1:
    def intToRoman(self, num: int) -> str:
        value_symbols = [
            (1000, 'M'), (900, 'CM'), (500, 'D'), (400, 'CD'),
            (100, 'C'), (90, 'XC'), (50, 'L'), (40, 'XL'), (10, 'X'),
            (9, 'IX'), (5, 'V'), (4, 'IV'), (1, 'I')
        ]

        res = []

        for value, symbol in value_symbols:
            if num == 0:
                break
            count = num // value
            res.append(symbol * count)
            num -= count * value

        return ''.join(res)
```

### 🐍 Python 2: NeetCode Python — [`Solution0012_IntegerToRoman_Approach2.py`](./Solution0012_IntegerToRoman_Approach2.py)

```python
class Solution0012_IntegerToRoman_Approach2:
    def intToRoman(self, num: int) -> str:
        symList = [
            ["I", 1],
            ["IV", 4],
            ["V", 5],
            ["IX", 9],
            ["X", 10],
            ["XL", 40],
            ["L", 50],
            ["XC", 90],
            ["C", 100],
            ["CD", 400],
            ["D", 500],
            ["CM", 900],
            ["M", 1000],
        ]
        res = ""
        for sym, val in reversed(symList):
            if num // val:
                count = num // val
                res += sym * count
                num = num % val
        return res
```
