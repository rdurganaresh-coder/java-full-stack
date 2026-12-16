[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #166 — Fraction to Recurring Decimal (Python)

## 📖 Problem Statement

Given two integers representing the `numerator` and `denominator` of a fraction, return _the fraction in string format_.

If the fractional part is repeating, enclose the repeating part in parentheses

If multiple answers are possible, return **any of them**.

It is **guaranteed** that the length of the answer string is less than `10^4` for all the given inputs.

**Note** that if the fraction can be represented as a _finite length string_ , you **must** return it.

**Example 1:**
    
    
    **Input:** numerator = 1, denominator = 2
    **Output:** "0.5"
    

**Example 2:**
    
    
    **Input:** numerator = 2, denominator = 1
    **Output:** "2"
    

**Example 3:**
    
    
    **Input:** numerator = 4, denominator = 333
    **Output:** "0.(012)"
    

**Constraints:**

  * `-2^31 <= numerator, denominator <= 2^31 - 1`
  * `denominator != 0`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0166_FractionToRecurringDecimal_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0166_fraction_to_recurring_decimal/Solution0166_FractionToRecurringDecimal_Approach1_test.py) · [`Solution0166_FractionToRecurringDecimal_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0166_fraction_to_recurring_decimal/Solution0166_FractionToRecurringDecimal_Approach2_test.py) · [`Solution0166_FractionToRecurringDecimal_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0166_fraction_to_recurring_decimal/Solution0166_FractionToRecurringDecimal_Approach3_test.py)

### 🐍 Python 1: Arithmetic on Recurring decimals||beats 100% — [`Solution0166_FractionToRecurringDecimal_Approach1.py`](./Solution0166_FractionToRecurringDecimal_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done before. Recurring decimals should be learned in school
Similiar to [29. Divide Two Integers](https://leetcode.com/problems/divide-two-integers/solutions/3795128/c-follow-the-rules-only-use-int-beats-100/)

**Approach**

<!-- Describe your approach to solving the problem. -->
1. When the decimal expressions are finite, it is very easy to handel. If the fraction is reduced; the denominator has only prime factors 2, 5, that's  the case; otherwise not.
2. But there are such cases, eg. `3/7=0.42857142857....`, it has infintely many digits in its decimal expansion, in fact `0.(428571)`.
3. The repeating part has length `< |denominator|`(it does not matter whether the fraction is reduced); it can be found by using hashmap for the digits.
4. Let's consider the example 3/7=0.428571[4]2857...., the digit `4` is seen at position `0` before with the same remainder `r=3`, so the repeating part is `(428571)`. The following output was produced by the submitted code:

5. Add a Python code.
**Some Notes**

1. Suppose that the fraction is reduced, specially when the denominator is a prime, the repeating part of the decimal expansion might have a length of p−1; for example 1/97=`0.(010309278350515463917525773195876288659793814432989690721649484536082474226804123711340206185567)`
2. In Math `1=0.(9)`, but Leetcode would not accept this.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(\phi(|den|))$ where $\phi(n)$ denotes the Euler-$\phi$, i.e. the number of integers among (0, n] coprime to n.
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(|den|)$
**Code||C++ 0ms**

**Python |0ms**

**There are not many LC questions with "Fraction"**

[[592. Fraction Addition and Subtraction](https://leetcode.com/problems/fraction-addition-and-subtraction/solutions/5677011/convert-to-fractions-then-do-school-math-beats-100/). Please turn on the English subtitles if necessarry]

_Explanation source: [original post](https://leetcode.com/problems/fraction-to-recurring-decimal/solutions/7218670/)_

```python
class Solution0166_FractionToRecurringDecimal_Approach1:
    def fractionToDecimal(self, numerator: int, denominator: int) -> str:
        if numerator==0: return '0'
        ans=[]
        if (numerator<0)^(denominator<0): ans.append('-')
        num=abs(numerator)
        den=abs(denominator)

        q, r=divmod(num, den)
        ans.append(str(q))

        if r==0: return "".join(ans)
        ans.append('.')
        mp={}
        frac=[]

        i=0
        while r!=0:
            if r in mp:
                frac.insert(mp[r], '(')
                frac.append(')')
                break
            mp[r]=i
            r*=10
            frac.append(str(r//den))
            r%=den
            i+=1
        return "".join(ans+frac)
```

### 🐍 Python 2: 🌟 Beats 100.00% 👏 || Easy and Step-by-Step Breakdown 💯🔥 — [`Solution0166_FractionToRecurringDecimal_Approach2.py`](./Solution0166_FractionToRecurringDecimal_Approach2.py)

#### 📝 Explanation

**Daily LeetCode Solutions + Explanation : [join now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. If numerator is `0` return `"0"`.
2. Determine the sign of the result. If numerator and denominator have different signs, the result is negative.
3. Work with absolute values (use 64-bit / BigInt when needed to avoid overflow).
4. Compute integer part = `abs(numerator) / abs(denominator)` and the initial remainder = `abs(numerator) % abs(denominator)`.
5. If remainder is `0`, return integer part (with sign).
6. Otherwise append `.` and simulate long division: multiply remainder by 10, compute next digit = remainder / denominator, update remainder = remainder % denominator. Before generating a digit for a remainder, record the position (index) where this remainder first appears. If a remainder repeats, insert `(` at its first position and append `)` at the end — then stop.
7. Return the built string.

---

_Explanation source: [original post](https://leetcode.com/problems/fraction-to-recurring-decimal/solutions/7218742/)_

```python
class Solution0166_FractionToRecurringDecimal_Approach2:
    def fractionToDecimal(self, numerator: int, denominator: int) -> str:
        if numerator == 0:
            return "0"

        res = []
        if (numerator < 0) ^ (denominator < 0):
            res.append('-')

        n = abs(numerator)
        d = abs(denominator)

        res.append(str(n // d))
        rem = n % d
        if rem == 0:
            return ''.join(res)

        res.append('.')
        seen = {}

        while rem:
            if rem in seen:
                idx = seen[rem]
                res.insert(idx, '(')
                res.append(')')
                break
            seen[rem] = len(res)
            rem *= 10
            res.append(str(rem // d))
            rem = rem % d

        return ''.join(res)
```

### 🐍 Python 3: Have a Look at it Beat 100% anyone Screenshot Attached — [`Solution0166_FractionToRecurringDecimal_Approach3.py`](./Solution0166_FractionToRecurringDecimal_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/fraction-to-recurring-decimal/solutions/7218999/)_

```python
class Solution0166_FractionToRecurringDecimal_Approach3:
    def fractionToDecimal(self, numerator: int, denominator: int) -> str:
        if numerator % denominator == 0:
            return str(numerator // denominator)

        negative = (numerator < 0) ^ (denominator < 0)
        numerator, denominator = abs(numerator), abs(denominator)

        integer_part = numerator // denominator
        result = "-" if negative else ""
        result += str(integer_part) + "."

        remainder = numerator % denominator
        remainders = {}
        decimal_part = []

        while remainder != 0:
            if remainder in remainders:
                repeat_index = remainders[remainder]
                decimal_part.insert(repeat_index, "(")
                decimal_part.append(")")
                break

            remainders[remainder] = len(decimal_part)
            remainder *= 10
            digit = remainder // denominator
            decimal_part.append(str(digit))
            remainder %= denominator

        return result + "".join(decimal_part)
```
