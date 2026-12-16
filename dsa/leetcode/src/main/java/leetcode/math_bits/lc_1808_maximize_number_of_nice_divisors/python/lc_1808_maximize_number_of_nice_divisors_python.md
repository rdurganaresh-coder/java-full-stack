[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1808 — Maximize Number of Nice Divisors (Python)

## 📖 Problem Statement

You are given a positive integer `primeFactors`. You are asked to construct a positive integer `n` that satisfies the following conditions:

  * The number of prime factors of `n` (not necessarily distinct) is **at most** `primeFactors`.
  * The number of nice divisors of `n` is maximized. Note that a divisor of `n` is **nice** if it is divisible by every prime factor of `n`. For example, if `n = 12`, then its prime factors are `[2,2,3]`, then `6` and `12` are nice divisors, while `3` and `4` are not.



Return _the number of nice divisors of_ `n`. Since that number can be too large, return it **modulo** `10^9 + 7`.

Note that a prime number is a natural number greater than `1` that is not a product of two smaller natural numbers. The prime factors of a number `n` is a list of prime numbers such that their product equals `n`.

**Example 1:**
    
    

    **Input:** primeFactors = 5

    **Output:** 6

    **Explanation:** 200 is a valid value of n.

    It has 5 prime factors: [2,2,2,5,5], and it has 6 nice divisors: [10,20,40,50,100,200].

    There is not other value of n that has at most 5 prime factors and more nice divisors.

    

**Example 2:**
    
    

    **Input:** primeFactors = 8

    **Output:** 18

    

**Constraints:**

  * `1 <= primeFactors <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1808_MaximizeNumberOfNiceDivisors_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1808_maximize_number_of_nice_divisors/Solution1808_MaximizeNumberOfNiceDivisors_Approach1_test.py) · [`Solution1808_MaximizeNumberOfNiceDivisors_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1808_maximize_number_of_nice_divisors/Solution1808_MaximizeNumberOfNiceDivisors_Approach2_test.py)

### 🐍 Python 1: Well known property of math — [`Solution1808_MaximizeNumberOfNiceDivisors_Approach1.py`](./Solution1808_MaximizeNumberOfNiceDivisors_Approach1.py)

```python
class Solution1808_MaximizeNumberOfNiceDivisors_Approach1:
    def maxNiceDivisors(self, primeFactors: int) -> int:
        # 2,2,2 5,5 -> 6 options in total

        # we want as even splits as possible that sum to <= primeFactors

        # we want to triple as much as we can then use a double

        doubles = 0
        triples = 0
        if primeFactors % 3 == 0:
            triples = primeFactors // 3
        elif primeFactors % 3 == 1:
            triples = (primeFactors - 4) // 3
            doubles = (primeFactors - (3 * triples)) // 2
        elif primeFactors % 3 == 2:
            triples = primeFactors // 3
            doubles = 1

        if primeFactors == 1:
            doubles = triples = 0

        MOD = 10**9 + 7

        @cache
        def modPow(base, e):
            if e == 0:
                return 1
            if e % 2:
                return (base * modPow(base, e - 1)) % MOD
            half = modPow(base, e // 2)
            return (half * half) % MOD

        return ((modPow(3, triples) if triples else 1) * (modPow(2, doubles) if doubles else 1)) % MOD
```

### 🐍 Python 2: Python 1-liner — [`Solution1808_MaximizeNumberOfNiceDivisors_Approach2.py`](./Solution1808_MaximizeNumberOfNiceDivisors_Approach2.py)

```python
class Solution1808_MaximizeNumberOfNiceDivisors_Approach2:
    def maxNiceDivisors(self, v: int) -> int:
        return 1 if v==1 else pow(3,v//3,10**9+7) * [1,333333337,2][v%3] % (10**9+7)
```
