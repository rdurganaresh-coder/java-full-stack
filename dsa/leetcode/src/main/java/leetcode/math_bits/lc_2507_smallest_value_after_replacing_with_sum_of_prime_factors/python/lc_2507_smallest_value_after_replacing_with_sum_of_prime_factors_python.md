[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2507 — Smallest Value After Replacing With Sum of Prime Factors (Python)

## 📖 Problem Statement

You are given a positive integer `n`.

Continuously replace `n` with the sum of its **prime factors**.

  * Note that if a prime factor divides `n` multiple times, it should be included in the sum as many times as it divides `n`.



Return _the smallest value_`n` _will take on._

**Example 1:**
    
    
    **Input:** n = 15
    **Output:** 5
    **Explanation:** Initially, n = 15.
    15 = 3 * 5, so replace n with 3 + 5 = 8.
    8 = 2 * 2 * 2, so replace n with 2 + 2 + 2 = 6.
    6 = 2 * 3, so replace n with 2 + 3 = 5.
    5 is the smallest value n will take on.
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** 3
    **Explanation:** Initially, n = 3.
    3 is the smallest value n will take on.
    

**Constraints:**

  * `2 <= n <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors_test.py`](../../../../../../test/python/math_bits/lc_2507_smallest_value_after_replacing_with_sum_of_prime_factors/Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors_test.py)

### 🐍 Python 1: Smallest Value After Prime Factor Sum (2507Q) — [`Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors.py`](./Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors.py)

#### 📝 Explanation

**Intuition**

- The key insight is that repeatedly replacing a number with the sum of its prime factors eventually stabilizes at a prime number.

- If a number is composite, its factor sum is usually smaller.

- If it is prime, it stays unchanged. Thus, the process always converges to the smallest prime reachable.

---

**Approach**

1. **Prime factorization**:

   * For each number `n`, divide it by possible primes up to `sqrt(n)` and accumulate factors.
   * If any prime divides multiple times, include it multiple times in the sum.
2. **Replacement loop**:

   * If the sum of prime factors equals the original number, it’s already minimal → return it.
   * Otherwise, set `n` to the sum and repeat.
3. **Stopping condition**:

   * The process stops once `n` is prime, because the sum of its prime factors will equal itself.

We use a simple loop with trial division for factorization.

---

**Complexity**

* **Time Complexity:**
  `O(√n * log n)` worst case, since each replacement involves factorization and `n` decreases.
* **Space Complexity:**
  `O(1)`, only constant extra storage.

---

**Programming Languages**

---

**Result**

The algorithm efficiently finds the smallest value obtained by repeatedly replacing `n` with the sum of its prime factors until stabilization.

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-value-after-replacing-with-sum-of-prime-factors/solutions/7118021/)_

```python
class Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors:
    def smallestValue(self, n: int) -> int:
        def prime_factor_sum(x: int) -> int:
            total, num = 0, x
            factor = 2
            while factor * factor <= num:
                while num % factor == 0:
                    total += factor
                    num //= factor
                factor += 1
            if num > 1:
                total += num
            return total

        while True:
            s = prime_factor_sum(n)
            if s == n:  # stable (prime case)
                return n
            n = s
```
