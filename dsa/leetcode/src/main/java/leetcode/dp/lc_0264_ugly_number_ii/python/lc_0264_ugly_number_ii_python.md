[← Back to Dynamic Programming](../../README.md)

# 🧩 #264 — Ugly Number II (Python)

## 📖 Problem Statement

An **ugly number** is a positive integer whose prime factors are limited to `2`, `3`, and `5`.

Given an integer `n`, return _the_ `n^th` _**ugly number**_.

**Example 1:**
    
    
    **Input:** n = 10
    **Output:** 12
    **Explanation:** [1, 2, 3, 4, 5, 6, 8, 9, 10, 12] is the sequence of the first 10 ugly numbers.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 1
    **Explanation:** 1 has no prime factors, therefore all of its prime factors are limited to 2, 3, and 5.
    

**Constraints:**

  * `1 <= n <= 1690`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0264_UglyNumberIi_Approach1_test.py`](../../../../../../test/python/dp/lc_0264_ugly_number_ii/Solution0264_UglyNumberIi_Approach1_test.py) · [`Solution0264_UglyNumberIi_Approach2_test.py`](../../../../../../test/python/dp/lc_0264_ugly_number_ii/Solution0264_UglyNumberIi_Approach2_test.py) · [`Solution0264_UglyNumberIi_Approach3_test.py`](../../../../../../test/python/dp/lc_0264_ugly_number_ii/Solution0264_UglyNumberIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0264_UglyNumberIi_Approach1.py`](./Solution0264_UglyNumberIi_Approach1.py)

```python
class Solution0264_UglyNumberIi_Approach1:
    def nthUglyNumber(self, n: int) -> int:
        # Set to store potential ugly numbers
        ugly_numbers_set = set()
        # Start with 1, the first ugly number
        ugly_numbers_set.add(1)

        current_ugly = 1
        for i in range(n):
            # Get the smallest number from the set
            current_ugly = min(ugly_numbers_set)
            # Remove it from the set
            ugly_numbers_set.remove(current_ugly)

            # Insert the next potential ugly numbers
            ugly_numbers_set.add(current_ugly * 2)
            ugly_numbers_set.add(current_ugly * 3)
            ugly_numbers_set.add(current_ugly * 5)

        # Return the nth ugly number
        return current_ugly
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0264_UglyNumberIi_Approach2.py`](./Solution0264_UglyNumberIi_Approach2.py)

```python
import heapq


class Solution0264_UglyNumberIi_Approach2:
    def nthUglyNumber(self, n: int) -> int:
        min_heap = []  # min-heap to store and retrieve the smallest ugly number
        seen_numbers = set()  # set to avoid duplicates
        prime_factors = [2, 3, 5]  # factors for generating new ugly numbers

        heapq.heappush(min_heap, 1)
        seen_numbers.add(1)

        current_ugly = 1
        for _ in range(n):
            current_ugly = heapq.heappop(min_heap)  # get the smallest number

            # generate and push the next ugly numbers
            for prime in prime_factors:
                next_ugly = current_ugly * prime
                if next_ugly not in seen_numbers:  # avoid duplicates
                    heapq.heappush(min_heap, next_ugly)
                    seen_numbers.add(next_ugly)

        return current_ugly  # return the nth ugly number
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0264_UglyNumberIi_Approach3.py`](./Solution0264_UglyNumberIi_Approach3.py)

```python
class Solution0264_UglyNumberIi_Approach3:
    def nthUglyNumber(self, n: int) -> int:
        ugly_numbers = [0] * n  # DP array to store ugly numbers
        ugly_numbers[0] = 1  # The first ugly number is 1

        # Three pointers for the multiples of 2, 3, and 5
        index_multiple_of_2, index_multiple_of_3, index_multiple_of_5 = 0, 0, 0
        next_multiple_of_2, next_multiple_of_3, next_multiple_of_5 = 2, 3, 5

        # Generate ugly numbers until we reach the nth one
        for i in range(1, n):
            # Find the next ugly number as the minimum of the next multiples
            next_ugly_number = min(
                [next_multiple_of_2, next_multiple_of_3, next_multiple_of_5]
            )
            ugly_numbers[i] = next_ugly_number

            # Update the corresponding pointer and next multiple
            if next_ugly_number == next_multiple_of_2:
                index_multiple_of_2 += 1
                next_multiple_of_2 = ugly_numbers[index_multiple_of_2] * 2
            if next_ugly_number == next_multiple_of_3:
                index_multiple_of_3 += 1
                next_multiple_of_3 = ugly_numbers[index_multiple_of_3] * 3
            if next_ugly_number == next_multiple_of_5:
                index_multiple_of_5 += 1
                next_multiple_of_5 = ugly_numbers[index_multiple_of_5] * 5

        return ugly_numbers[n - 1]  # Return the nth ugly number
```
