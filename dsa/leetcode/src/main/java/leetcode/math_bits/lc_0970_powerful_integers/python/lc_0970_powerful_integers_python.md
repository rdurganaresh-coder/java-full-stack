[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #970 — Powerful Integers (Python)

## 📖 Problem Statement

Given three integers `x`, `y`, and `bound`, return _a list of all the**powerful integers** that have a value less than or equal to_ `bound`.

An integer is **powerful** if it can be represented as `x^i + y^j` for some integers `i >= 0` and `j >= 0`.

You may return the answer in **any order**. In your answer, each value should occur **at most once**.

**Example 1:**
    
    
    **Input:** x = 2, y = 3, bound = 10
    **Output:** [2,3,4,5,7,9,10]
    **Explanation:**
    2 = 2^0 + 3^0
    3 = 2^1 + 3^0
    4 = 2^0 + 3^1
    5 = 2^1 + 3^1
    7 = 2^2 + 3^1
    9 = 2^3 + 3^0
    10 = 2^0 + 3^2
    

**Example 2:**
    
    
    **Input:** x = 3, y = 5, bound = 15
    **Output:** [2,4,6,8,10,14]
    

**Constraints:**

  * `1 <= x, y <= 100`
  * `0 <= bound <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0970_PowerfulIntegers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0970_powerful_integers/Solution0970_PowerfulIntegers_Approach1_test.py) · [`Solution0970_PowerfulIntegers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0970_powerful_integers/Solution0970_PowerfulIntegers_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0970_PowerfulIntegers_Approach1.py`](./Solution0970_PowerfulIntegers_Approach1.py)

```python
class Solution0970_PowerfulIntegers_Approach1:
    def powerfulIntegers(self, x: int, y: int, bound: int) -> List[int]:

        a = bound if x == 1 else int(log(bound, x))
        b = bound if y == 1 else int(log(bound, y))

        powerful_integers = set([])

        for i in range(a + 1):
            for j in range(b + 1):

                value = x**i + y**j

                if value <= bound:
                    powerful_integers.add(value)

                if y == 1:
                    break

            if x == 1:
                break

        return list(powerful_integers)
```

### 🐍 Python 2: 100 % | Easy | Log(Bound) | HashMap and Enumeration  — [`Solution0970_PowerfulIntegers_Approach2.py`](./Solution0970_PowerfulIntegers_Approach2.py)

#### 📝 Explanation

**Intuition**

A powerful integer has the form `x^i + y^j` where `i, j ≥ 0` and the sum stays within `bound`. Since `x` and `y` can be as small as `1`, we need to be careful about infinite loops (since `1^i` never grows). The core idea in both approaches is to enumerate all valid exponents for `x` and `y`, then combine every pair of powers and keep those within `bound`.

**Approach**

**Approach 1 — Direct Multiplication (Growing Powers)**
Instead of computing exponent limits upfront, just start with `a = 1` (i.e., `x^0`) and keep multiplying by `x` until `a ≥ bound`. Do the same for `b` with `y` in a nested loop. Add `a + b` to a set whenever it's within `bound`. Special-case `x == 1` or `y == 1` to avoid infinite loops (since multiplying by 1 never changes the value).

**Approach 2 — Logarithmic Bound Calculation**
Precompute the maximum possible exponent for `x` and `y` using logarithms: `log(bound) / log(x)` tells you how many times you can multiply `x` before exceeding `bound`. Then loop `i` and `j` from `0` to these max exponents, compute `x^i + y^j` using `Math.pow`, and keep sums within `bound`. This avoids the growing-loop style but introduces floating-point precision risk, so bounds should be treated as approximate (ceiling is used to avoid undercounting).

**Complexity**

**Approach 1**
- Time complexity: $$O(\log_x(bound) \cdot \log_y(bound))$$
- Space complexity: $$O(\log_x(bound) \cdot \log_y(bound))$$ for the result set

**Approach 2**
- Time complexity: $$O(\log_x(bound) \cdot \log_y(bound))$$
- Space complexity: $$O(\log_x(bound) \cdot \log_y(bound))$$
- Note: relies on floating-point `log`/`pow`, so precision issues can arise near exact powers.

**Approach 1: Direct Multiplication**

**Approach 2: Logarithmic Bound Calculation**

_Explanation source: [original post](https://leetcode.com/problems/powerful-integers/solutions/8481252/)_

```python
class Solution0970_PowerfulIntegers_Approach2:
    def powerfulIntegers(self, x: int, y: int, bound: int) -> List[int]:
        result = set()
        a = 1
        while a < bound:
            b = 1
            while a + b <= bound:
                result.add(a + b)
                if y == 1:
                    break
                b *= y
            if x == 1:
                break
            a *= x
        return list(result)
```
