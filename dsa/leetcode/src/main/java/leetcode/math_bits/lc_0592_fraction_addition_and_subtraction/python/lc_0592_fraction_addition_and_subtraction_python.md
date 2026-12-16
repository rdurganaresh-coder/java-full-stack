[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #592 — Fraction Addition and Subtraction (Python)

## 📖 Problem Statement

Given a string `expression` representing an expression of fraction addition and subtraction, return the calculation result in string format.

The final result should be an [irreducible fraction](https://en.wikipedia.org/wiki/Irreducible_fraction). If your final result is an integer, change it to the format of a fraction that has a denominator `1`. So in this case, `2` should be converted to `2/1`.

**Example 1:**
    
    
    **Input:** expression = "-1/2+1/2"
    **Output:** "0/1"
    

**Example 2:**
    
    
    **Input:** expression = "-1/2+1/2+1/3"
    **Output:** "1/3"
    

**Example 3:**
    
    
    **Input:** expression = "1/3-1/2"
    **Output:** "-1/6"
    

**Constraints:**

  * The input string only contains `'0'` to `'9'`, `'/'`, `'+'` and `'-'`. So does the output.
  * Each fraction (input and output) has the format `±numerator/denominator`. If the first input fraction or the output is positive, then `'+'` will be omitted.
  * The input only contains valid **irreducible fractions** , where the **numerator** and **denominator** of each fraction will always be in the range `[1, 10]`. If the denominator is `1`, it means this fraction is actually an integer in a fraction format defined above.
  * The number of given fractions will be in the range `[1, 10]`.
  * The numerator and denominator of the **final result** are guaranteed to be valid and in the range of **32-bit** int.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0592_FractionAdditionAndSubtraction_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0592_fraction_addition_and_subtraction/Solution0592_FractionAdditionAndSubtraction_Approach1_test.py) · [`Solution0592_FractionAdditionAndSubtraction_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0592_fraction_addition_and_subtraction/Solution0592_FractionAdditionAndSubtraction_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0592_FractionAdditionAndSubtraction_Approach1.py`](./Solution0592_FractionAdditionAndSubtraction_Approach1.py)

```python
class Solution0592_FractionAdditionAndSubtraction_Approach1:
    def fractionAddition(self, expression):
        num = 0
        denom = 1

        i = 0
        while i < len(expression):
            curr_num = 0
            curr_denom = 0

            is_negative = False

            # check for sign
            if expression[i] == "-" or expression[i] == "+":
                if expression[i] == "-":
                    is_negative = True
                # move to next character
                i += 1

            # build numerator
            while i < len(expression) and expression[i].isdigit():
                val = int(expression[i])
                curr_num = curr_num * 10 + val
                i += 1

            if is_negative:
                curr_num *= -1

            # skip divisor
            i += 1

            # build denominator
            while i < len(expression) and expression[i].isdigit():
                val = int(expression[i])
                curr_denom = curr_denom * 10 + val
                i += 1

            # add fractions together using common denominator
            num = num * curr_denom + curr_num * denom
            denom = denom * curr_denom

        gcd = abs(self._find_gcd(num, denom))

        # reduce fractions
        num //= gcd
        denom //= gcd

        return f"{num}/{denom}"

    def _find_gcd(self, a, b):
        if a == 0:
            return b
        return self._find_gcd(b % a, a)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0592_FractionAdditionAndSubtraction_Approach2.py`](./Solution0592_FractionAdditionAndSubtraction_Approach2.py)

```python
import re


class Solution0592_FractionAdditionAndSubtraction_Approach2:
    def fractionAddition(self, expression: str) -> str:
        num = 0
        denom = 1

        # separate expression into signed numbers
        nums = re.split("/|(?=[-+])", expression)
        nums = list(filter(None, nums))

        for i in range(0, len(nums), 2):
            curr_num = int(nums[i])
            curr_denom = int(nums[i + 1])

            num = num * curr_denom + curr_num * denom
            denom = denom * curr_denom

        gcd = abs(self._find_gcd(num, denom))

        num //= gcd
        denom //= gcd

        return str(num) + "/" + str(denom)

    def _find_gcd(self, a: int, b: int) -> int:
        if a == 0:
            return b
        return self._find_gcd(b % a, a)
```
