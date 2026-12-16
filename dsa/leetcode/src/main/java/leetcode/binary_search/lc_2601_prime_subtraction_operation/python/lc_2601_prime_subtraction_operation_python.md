[← Back to Binary Search](../../README.md)

# 🧩 #2601 — Prime Subtraction Operation (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of length `n`.

You can perform the following operation as many times as you want:

  * Pick an index `i` that you haven’t picked before, and pick a prime `p` **strictly less than** `nums[i]`, then subtract `p` from `nums[i]`.



Return _true if you can make`nums` a strictly increasing array using the above operation and false otherwise._

A **strictly increasing array** is an array whose each element is strictly greater than its preceding element.

**Example 1:**
    
    
    **Input:** nums = [4,9,6,10]
    **Output:** true
    **Explanation:** In the first operation: Pick i = 0 and p = 3, and then subtract 3 from nums[0], so that nums becomes [1,9,6,10].
    In the second operation: i = 1, p = 7, subtract 7 from nums[1], so nums becomes equal to [1,2,6,10].
    After the second operation, nums is sorted in strictly increasing order, so the answer is true.

**Example 2:**
    
    
    **Input:** nums = [6,8,11,12]
    **Output:** true
    **Explanation:** Initially nums is sorted in strictly increasing order, so we don't need to make any operations.

**Example 3:**
    
    
    **Input:** nums = [5,8,3]
    **Output:** false
    **Explanation:** It can be proven that there is no way to perform operations to make nums sorted in strictly increasing order, so the answer is false.

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`
  * `nums.length == n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2601_PrimeSubtractionOperation_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2601_prime_subtraction_operation/Solution2601_PrimeSubtractionOperation_Approach1_test.py) · [`Solution2601_PrimeSubtractionOperation_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2601_prime_subtraction_operation/Solution2601_PrimeSubtractionOperation_Approach2_test.py) · [`Solution2601_PrimeSubtractionOperation_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2601_prime_subtraction_operation/Solution2601_PrimeSubtractionOperation_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2601_PrimeSubtractionOperation_Approach1.py`](./Solution2601_PrimeSubtractionOperation_Approach1.py)

```python
class Solution2601_PrimeSubtractionOperation_Approach1:
    def check_prime(self, x: int) -> bool:
        for i in range(2, int(x**0.5) + 1):
            if x % i == 0:
                return False
        return True

    def primeSubOperation(self, nums: List[int]) -> bool:
        for i in range(len(nums)):
            # In case of first index, we need to find the largest prime less than nums[0].
            if i == 0:
                bound = nums[0]
            else:
                # Otherwise, we need to find the largest prime, that makes the current element
                # closest to the previous element.
                bound = nums[i] - nums[i - 1]

            # If the bound is less than or equal to 0, then the array cannot be made strictly increasing.
            if bound <= 0:
                return False

            # Find the largest prime less than bound.
            largest_prime = 0
            for j in range(bound - 1, 1, -1):
                if self.check_prime(j):
                    largest_prime = j
                    break

            # Subtract this value from nums[i].
            nums[i] = nums[i] - largest_prime
        return True
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2601_PrimeSubtractionOperation_Approach2.py`](./Solution2601_PrimeSubtractionOperation_Approach2.py)

```python
class Solution2601_PrimeSubtractionOperation_Approach2:
    def isprime(self, n):
        for i in range(2, isqrt(n) + 1):
            if n % i == 0:
                return False
        return True

    def primeSubOperation(self, nums):
        maxElement = max(nums)

        # Store the previousPrime array.
        previous_prime = [0] * (maxElement + 1)
        for i in range(2, maxElement + 1):
            if self.isprime(i):
                previous_prime[i] = i
            else:
                previous_prime[i] = previous_prime[i - 1]

        for i in range(len(nums)):

            # In case of first index, we need to find the largest prime less
            # than nums[0].
            if i == 0:
                bound = nums[0]
            else:
                # Otherwise, we need to find the largest prime, that makes the
                # current element closest to the previous element.
                bound = nums[i] - nums[i - 1]

            # If the bound is less than or equal to 0, then the array cannot be
            # made strictly increasing.
            if bound <= 0:
                return False

            # Find the largest prime less than bound.
            largest_prime = previous_prime[bound - 1]

            # Subtract this value from nums[i].
            nums[i] -= largest_prime

        return True
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2601_PrimeSubtractionOperation_Approach3.py`](./Solution2601_PrimeSubtractionOperation_Approach3.py)

```python
class Solution2601_PrimeSubtractionOperation_Approach3:
    def primeSubOperation(self, nums):
        max_element = max(nums)

        # Store the sieve array.
        sieve = [1] * (max_element + 1)
        sieve[1] = 0
        for i in range(2, int(math.sqrt(max_element + 1)) + 1):
            if sieve[i] == 1:
                for j in range(i * i, max_element + 1, i):
                    sieve[j] = 0

        # Start by storing the currValue as 1, and the initial index as 0.
        curr_value = 1
        i = 0
        while i < len(nums):
            # Store the difference needed to make nums[i] equal to currValue.
            difference = nums[i] - curr_value

            # If difference is less than 0, then nums[i] is already less than
            # currValue. Return false in this case.
            if difference < 0:
                return False

            # If the difference is prime or zero, then nums[i] can be made
            # equal to currValue.
            if sieve[difference] or difference == 0:
                i += 1
                curr_value += 1
            else:
                # Otherwise, try for the next currValue.
                curr_value += 1
        return True
```
