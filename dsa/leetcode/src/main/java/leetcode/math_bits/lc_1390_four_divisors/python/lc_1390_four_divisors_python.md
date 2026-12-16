[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1390 — Four Divisors (Python)

## 📖 Problem Statement

Given an integer array `nums`, return _the sum of divisors of the integers in that array that have exactly four divisors_. If there is no such integer in the array, return `0`.

**Example 1:**
    
    
    **Input:** nums = [21,4,7]
    **Output:** 32
    **Explanation:** 
    21 has 4 divisors: 1, 3, 7, 21
    4 has 3 divisors: 1, 2, 4
    7 has 2 divisors: 1, 7
    The answer is the sum of divisors of 21 only.
    

**Example 2:**
    
    
    **Input:** nums = [21,21]
    **Output:** 64
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1390_FourDivisors_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1390_four_divisors/Solution1390_FourDivisors_Approach1_test.py) · [`Solution1390_FourDivisors_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1390_four_divisors/Solution1390_FourDivisors_Approach2_test.py) · [`Solution1390_FourDivisors_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1390_four_divisors/Solution1390_FourDivisors_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1390_FourDivisors_Approach1.py`](./Solution1390_FourDivisors_Approach1.py)

```python
class Solution1390_FourDivisors_Approach1:
    def sumFourDivisors(self, nums: List[int]) -> int:
        ans = 0
        for num in nums:
            # factor_cnt: number of factors
            # factor_sum: sum of factors
            factor_cnt = factor_sum = 0
            i = 1
            while i * i <= num:
                if num % i == 0:
                    factor_cnt += 1
                    factor_sum += i
                    if (
                        i * i != num
                    ):  # check if i and num/i are equal; if not, consider num/i as a new factor.
                        factor_cnt += 1
                        factor_sum += num // i
                i += 1
            if factor_cnt == 4:
                ans += factor_sum
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1390_FourDivisors_Approach2.py`](./Solution1390_FourDivisors_Approach2.py)

```python
class Solution1390_FourDivisors_Approach2:
    def sumFourDivisors(self, nums: List[int]) -> int:
        # C is the upper bound of the array nums, and C3 is the cube root of C.
        C, C3 = 100000, 46

        isprime = [True] * (C + 1)
        primes = list()

        # Sieve of Eratosthenes
        for i in range(2, C + 1):
            if isprime[i]:
                primes.append(i)
            for j in range(i + i, C + 1, i):
                isprime[j] = False

        # Sieve of Euler
        """
        for i in range(2, C + 1):
            if isprime[i]:
                primes.append(i)
            for prime in primes:
                if i * prime > C:
                    break
                isprime[i * prime] = False
                if i % prime == 0:
                    break
        """

        # Construct all four factors using the prime table
        factor4 = dict()
        for prime in primes:
            if prime <= C3:
                factor4[prime**3] = 1 + prime + prime**2 + prime**3
        for i in range(len(primes)):
            for j in range(i + 1, len(primes)):
                if primes[i] * primes[j] <= C:
                    factor4[primes[i] * primes[j]] = (
                        1 + primes[i] + primes[j] + primes[i] * primes[j]
                    )
                else:
                    break

        ans = 0
        for num in nums:
            if num in factor4:
                ans += factor4[num]
        return ans
```

### 🐍 Python 3: ✅ CLEAN CODE ✅ ⚡ MATH ⚡ SIMPLE LOGIC — [`Solution1390_FourDivisors_Approach3.py`](./Solution1390_FourDivisors_Approach3.py)

#### 📝 Explanation

Primarily coded in **Java**. Time/Space complexity for other codes may vary. Have used AI for generating other codes.

**What the code logic?**

A number has exactly 4 divisors if and only if it is one of these two forms:
> Case 1: p^3
> Case 2: p×q (Where p and q are two distinct primes)

_Explanation source: [original post](https://leetcode.com/problems/four-divisors/solutions/7463605/)_

```python
class Solution1390_FourDivisors_Approach3:
    def sumFourDivisors(self, nums: list[int]) -> int:
        res = 0
        for n in nums:
            val = self.sumOne(n)
            if val != -1:
                res += val
        return res

    def sumOne(self, n: int) -> int:
        p = round(n ** (1/3))
        if p ** 3 == n and self.isPrime(p):
            return 1 + p + p*p + p*p*p

        for i in range(2, int(n ** 0.5) + 1):
            if n % i == 0:
                a, b = i, n // i
                if a != b and self.isPrime(a) and self.isPrime(b):
                    return 1 + a + b + n
                return -1
        return -1

    def isPrime(self, x: int) -> bool:
        if x < 2:
            return False
        for i in range(2, int(x ** 0.5) + 1):
            if x % i == 0:
                return False
        return True
```
