[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2523 — Closest Prime Numbers in Range (Python)

## 📖 Problem Statement

Given two positive integers `left` and `right`, find the two integers `num1` and `num2` such that:

  * `left <= num1 < num2 <= right `.
  * Both `num1` and `num2` are prime numbers.
  * `num2 - num1` is the **minimum** amongst all other pairs satisfying the above conditions.



Return the positive integer array `ans = [num1, num2]`. If there are multiple pairs satisfying these conditions, return the one with the **smallest** `num1` value. If no such numbers exist, return `[-1, -1]`_._

**Example 1:**
    
    
    **Input:** left = 10, right = 19
    **Output:** [11,13]
    **Explanation:** The prime numbers between 10 and 19 are 11, 13, 17, and 19.
    The closest gap between any pair is 2, which can be achieved by [11,13] or [17,19].
    Since 11 is smaller than 17, we return the first pair.
    

**Example 2:**
    
    
    **Input:** left = 4, right = 6
    **Output:** [-1,-1]
    **Explanation:** There exists only one prime number in the given range, so the conditions cannot be satisfied.
    

**Constraints:**

  * `1 <= left <= right <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2523_ClosestPrimeNumbersInRange_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2523_closest_prime_numbers_in_range/Solution2523_ClosestPrimeNumbersInRange_Approach1_test.py) · [`Solution2523_ClosestPrimeNumbersInRange_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2523_closest_prime_numbers_in_range/Solution2523_ClosestPrimeNumbersInRange_Approach2_test.py) · [`Solution2523_ClosestPrimeNumbersInRange_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2523_closest_prime_numbers_in_range/Solution2523_ClosestPrimeNumbersInRange_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2523_ClosestPrimeNumbersInRange_Approach1.py`](./Solution2523_ClosestPrimeNumbersInRange_Approach1.py)

```python
class Solution2523_ClosestPrimeNumbersInRange_Approach1:
    def _sieve(self, upper_limit):
        # Create an integer list to mark prime numbers (True = prime, False = not prime)
        sieve = [True] * (upper_limit + 1)
        sieve[0] = sieve[1] = False  # 0 and 1 are not prime

        for number in range(2, int(upper_limit**0.5) + 1):
            if sieve[number]:
                # Mark all multiples of 'number' as non-prime
                for multiple in range(number * number, upper_limit + 1, number):
                    sieve[multiple] = False
        return sieve

    def closestPrimes(self, left, right):
        # Step 1: Get all prime numbers up to 'right' using sieve
        sieve_array = self._sieve(right)

        prime_numbers = [
            num for num in range(left, right + 1) if sieve_array[num]
        ]

        # Step 2: Find the closest prime pair
        if len(prime_numbers) < 2:
            return -1, -1  # Less than two primes

        min_difference = float("inf")
        closest_pair = (-1, -1)

        for index in range(1, len(prime_numbers)):
            difference = prime_numbers[index] - prime_numbers[index - 1]
            if difference < min_difference:
                min_difference = difference
                closest_pair = prime_numbers[index - 1], prime_numbers[index]

        return closest_pair
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2523_ClosestPrimeNumbersInRange_Approach2.py`](./Solution2523_ClosestPrimeNumbersInRange_Approach2.py)

```python
class Solution2523_ClosestPrimeNumbersInRange_Approach2:
    def isPrime(self, num):
        if num < 2:
            return False
        if num == 2 or num == 3:
            return True
        if num % 2 == 0:
            return False
        divisor = 3
        while divisor * divisor <= num:
            if num % divisor == 0:
                return False
            divisor += 2
        return True

    def closestPrimes(self, left, right):
        # Step 1: Handle special (2, 3) case
        if left <= 2 and right >= 3:
            return [2, 3]

        prev_prime = -1
        closestA = -1
        closestB = -1
        min_difference = float("inf")

        # Step 2: Iterate and find primes
        for candidate in range(left, right + 1):
            if self.isPrime(candidate):
                if prev_prime != -1:
                    difference = candidate - prev_prime
                    if difference < min_difference:
                        min_difference = difference
                        closestA = prev_prime
                        closestB = candidate
                    # Twin prime optimization
                    if difference == 2:
                        return [prev_prime, candidate]
                prev_prime = candidate

        # Step 3: Return result
        return [closestA, closestB]
```

### 🐍 Python 3: ✔️ Sieve of Eratosthenes & Faster Brute-force | Python | C++ | Java | JS  | C# | Go — [`Solution2523_ClosestPrimeNumbersInRange_Approach3.py`](./Solution2523_ClosestPrimeNumbersInRange_Approach3.py)

#### 📝 Explanation

---

---

**📚 Solution 1**

**Explanation**

This solution uses the **Sieve of Eratosthenes**, which is much more efficient for finding prime numbers in a range:
1. **Sieve of Eratosthenes Implementation:**
    - Create a boolean array `sieve` of size `right+1`, initially all set to True
    - For each number i starting from 2 up to `sqrt(right)`: If `i` is prime (`sieve[i]` is True), mark all its multiples as non-prime
    - After the sieve operation, `sieve[i]` is True if and only if `i` is prime

2. **Collecting Primes:**
    - We collect all numbers in the range `[left, right]` that are marked as prime in our sieve
3. **Finding the Closest Pair:**
    - Iterate through **consecutive pairs** of primes to find the minimum gap
    - If we find a pair with a smaller gap, update our result

**Complexity**

- **Time complexity:** `O(right * log(log(right)))`

- **Space complexity:** `O(right)`

**📚 Solution 2 (Faster Brute-force)**

**Prime Checking Function:** implemented `is_prime` function that efficiently checks if a number is prime by:
  - Handling base cases (1 is not prime, 2 and 3 are prime)
  - Quickly checking divisibility by 2 and 3
  - Using the `6k±1` optimization to check other potential divisors

**Complexity**

  - **Time Complexity:** `O(right * sqrt(right))`
  - **Space Complexity:** `O(number of primes)`

---

_Explanation source: [original post](https://leetcode.com/problems/closest-prime-numbers-in-range/solutions/6507037/)_

```python
class Solution2523_ClosestPrimeNumbersInRange_Approach3:
    def closestPrimes(self, left: int, right: int) -> list[int]:
        sieve = [True] * (right + 1)
        sieve[0] = sieve[1] = False

        for i in range(2, int(right**0.5) + 1):
            if sieve[i]:
                for j in range(i*i, right + 1, i):
                    sieve[j] = False

        primes = [i for i in range(left, right + 1) if sieve[i]]

        if len(primes) < 2:
            return [-1, -1]

        min_gap = float('inf')
        result = [-1, -1]

        for i in range(1, len(primes)):
            gap = primes[i] - primes[i-1]
            if gap < min_gap:
                min_gap = gap
                result = [primes[i-1], primes[i]]

        return result
```
