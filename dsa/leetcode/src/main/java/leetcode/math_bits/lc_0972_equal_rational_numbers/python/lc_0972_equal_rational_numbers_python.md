[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #972 — Equal Rational Numbers (Python)

## 📖 Problem Statement

Given two strings `s` and `t`, each of which represents a non-negative rational number, return `true` if and only if they represent the same number. The strings may use parentheses to denote the repeating part of the rational number.

A **rational number** can be represented using up to three parts: `<IntegerPart>`, `<NonRepeatingPart>`, and a `<RepeatingPart>`. The number will be represented in one of the following three ways:

  * `<IntegerPart>`
    * For example, `12`, `0`, and `123`.
  * `<IntegerPart>**<.>**<NonRepeatingPart>`
    * For example, `0.5`, `1.`, `2.12`, and `123.0001`.
  * `<IntegerPart>**<.>**<NonRepeatingPart>**<(>**<RepeatingPart>**<)>**`
    * For example, `0.1(6)`, `1.(9)`, `123.00(1212)`.



The repeating portion of a decimal expansion is conventionally denoted within a pair of round brackets. For example:

  * `1/6 = 0.16666666... = 0.1(6) = 0.1666(6) = 0.166(66)`.



**Example 1:**
    
    
    **Input:** s = "0.(52)", t = "0.5(25)"
    **Output:** true
    **Explanation:** Because "0.(52)" represents 0.52525252..., and "0.5(25)" represents 0.52525252525..... , the strings represent the same number.
    

**Example 2:**
    
    
    **Input:** s = "0.1666(6)", t = "0.166(66)"
    **Output:** true
    

**Example 3:**
    
    
    **Input:** s = "0.9(9)", t = "1."
    **Output:** true
    **Explanation:** "0.9(9)" represents 0.999999999... repeated forever, which equals 1.  [[See this link for an explanation.](https://en.wikipedia.org/wiki/0.999...)]
    "1." represents the number 1, which is formed correctly: (IntegerPart) = "1" and (NonRepeatingPart) = "".
    

**Constraints:**

  * Each part consists only of digits.
  * The `<IntegerPart>` does not have leading zeros (except for the zero itself).
  * `1 <= <IntegerPart>.length <= 4`
  * `0 <= <NonRepeatingPart>.length <= 4`
  * `1 <= <RepeatingPart>.length <= 4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0972_EqualRationalNumbers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0972_equal_rational_numbers/Solution0972_EqualRationalNumbers_Approach1_test.py) · [`Solution0972_EqualRationalNumbers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0972_equal_rational_numbers/Solution0972_EqualRationalNumbers_Approach2_test.py) · [`Solution0972_EqualRationalNumbers_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0972_equal_rational_numbers/Solution0972_EqualRationalNumbers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0972_EqualRationalNumbers_Approach1.py`](./Solution0972_EqualRationalNumbers_Approach1.py)

```python
from fractions import Fraction

class Solution0972_EqualRationalNumbers_Approach1(object):
    def isRationalEqual(self, S, T):
        def convert(S):
            if '.' not in S:
                return Fraction(int(S), 1)
            i = S.index('.')
            ans = Fraction(int(S[:i]), 1)
            S = S[i+1:]
            if '(' not in S:
                if S:
                    ans += Fraction(int(S), 10 ** len(S))
                return ans

            i = S.index('(')
            if i:
                ans += Fraction(int(S[:i]), 10 ** i)
            S = S[i+1:-1]
            j = len(S)
            ans += Fraction(int(S), 10**i * (10**j - 1))
            return ans

        return convert(S) == convert(T)
```

### 🐍 Python 2: [Python3] Solution with explanation — [`Solution0972_EqualRationalNumbers_Approach2.py`](./Solution0972_EqualRationalNumbers_Approach2.py)

#### 📝 Explanation

The main idea is to represent strings as **float** numbers, and then **rounding** down and comparing with each other.
First we **separate** the periodic part of the fraction, then **remove** the brackets from the string. Finally, we add the periodic part to the end of the string several times (8) in order to avoid errors when **rounding down** up to 8 decimal places, taking into account the conditions of the problem.

For example:
"8.123(4567)" -> 8.123456745674567456745674567456745674567 -> 8.12345675
"8.123(4566)" -> 8.123456645664566456645664566456645664566 -> 8.12345665

Convert function could be written with slicing in more short/elegant way, like in [lee215](https://leetcode.com/problems/equal-rational-numbers/discuss/214203/JavaC%2B%2BPython-Easy-Cheat)'s solution

_Explanation source: [original post](https://leetcode.com/problems/equal-rational-numbers/solutions/3363270/)_

```python
class Solution0972_EqualRationalNumbers_Approach2:
    def isRationalEqual(self, s: str, t: str) -> bool:
        def convert(string):
            if '(' in string:
                rep_part = string[string.index('(') + 1:string.index(')')]
                string = string.replace('(', '').replace(')', '')
                string += rep_part * 8

            return string

        def round_down(num, decimals):
            return math.floor(float(num) * 10 ** decimals + 0.5) / 10 ** decimals

        return round_down(convert(s), 8) == round_down(convert(t), 8)
```

### 🐍 Python 3: python3 — [`Solution0972_EqualRationalNumbers_Approach3.py`](./Solution0972_EqualRationalNumbers_Approach3.py)

```python
from fractions import Fraction

class Solution0972_EqualRationalNumbers_Approach3:
    def isRationalEqual(self, S, T):
        def f(s):
            i = s.find('(')
            if i >= 0:
                s = s[:i] + s[i + 1:-1] * 20
            return float(s[:20])
        return f(S) == f(T)
```
