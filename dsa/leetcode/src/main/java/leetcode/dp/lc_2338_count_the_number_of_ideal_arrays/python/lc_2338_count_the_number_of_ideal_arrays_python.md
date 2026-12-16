[← Back to Dynamic Programming](../../README.md)

# 🧩 #2338 — Count the Number of Ideal Arrays (Python)

## 📖 Problem Statement

You are given two integers `n` and `maxValue`, which are used to describe an **ideal** array.

A **0-indexed** integer array `arr` of length `n` is considered **ideal** if the following conditions hold:

  * Every `arr[i]` is a value from `1` to `maxValue`, for `0 <= i < n`.
  * Every `arr[i]` is divisible by `arr[i - 1]`, for `0 < i < n`.



Return _the number of**distinct** ideal arrays of length _`n`. Since the answer may be very large, return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 2, maxValue = 5
    **Output:** 10
    **Explanation:** The following are the possible ideal arrays:
    - Arrays starting with the value 1 (5 arrays): [1,1], [1,2], [1,3], [1,4], [1,5]
    - Arrays starting with the value 2 (2 arrays): [2,2], [2,4]
    - Arrays starting with the value 3 (1 array): [3,3]
    - Arrays starting with the value 4 (1 array): [4,4]
    - Arrays starting with the value 5 (1 array): [5,5]
    There are a total of 5 + 2 + 1 + 1 + 1 = 10 distinct ideal arrays.
    

**Example 2:**
    
    
    **Input:** n = 5, maxValue = 3
    **Output:** 11
    **Explanation:** The following are the possible ideal arrays:
    - Arrays starting with the value 1 (9 arrays): 
       - With no other distinct values (1 array): [1,1,1,1,1] 
       - With 2^nd distinct value 2 (4 arrays): [1,1,1,1,2], [1,1,1,2,2], [1,1,2,2,2], [1,2,2,2,2]
       - With 2^nd distinct value 3 (4 arrays): [1,1,1,1,3], [1,1,1,3,3], [1,1,3,3,3], [1,3,3,3,3]
    - Arrays starting with the value 2 (1 array): [2,2,2,2,2]
    - Arrays starting with the value 3 (1 array): [3,3,3,3,3]
    There are a total of 9 + 1 + 1 = 11 distinct ideal arrays.
    

**Constraints:**

  * `2 <= n <= 10^4`
  * `1 <= maxValue <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2338_CountTheNumberOfIdealArrays_Approach1_test.py`](../../../../../../test/python/dp/lc_2338_count_the_number_of_ideal_arrays/Solution2338_CountTheNumberOfIdealArrays_Approach1_test.py) · [`Solution2338_CountTheNumberOfIdealArrays_Approach2_test.py`](../../../../../../test/python/dp/lc_2338_count_the_number_of_ideal_arrays/Solution2338_CountTheNumberOfIdealArrays_Approach2_test.py) · [`Solution2338_CountTheNumberOfIdealArrays_Approach3_test.py`](../../../../../../test/python/dp/lc_2338_count_the_number_of_ideal_arrays/Solution2338_CountTheNumberOfIdealArrays_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2338_CountTheNumberOfIdealArrays_Approach1.py`](./Solution2338_CountTheNumberOfIdealArrays_Approach1.py)

```python
MOD = 10**9 + 7
MAX_N = 10**4 + 10
MAX_P = 15  # At most 15 prime factors

sieve = [0] * MAX_N  # Smallest prime factor

for i in range(2, MAX_N):
    if sieve[i] == 0:
        for j in range(i, MAX_N, i):
            sieve[j] = i

ps = [[] for _ in range(MAX_N)]

for i in range(2, MAX_N):
    x = i
    while x > 1:
        p = sieve[x]
        cnt = 0
        while x % p == 0:
            x //= p
            cnt += 1
        ps[i].append(cnt)

c = [[0] * (MAX_P + 1) for _ in range(MAX_N + MAX_P)]

c[0][0] = 1
for i in range(1, MAX_N + MAX_P):
    c[i][0] = 1
    for j in range(1, min(i, MAX_P) + 1):
        c[i][j] = (c[i - 1][j] + c[i - 1][j - 1]) % MOD


class Solution2338_CountTheNumberOfIdealArrays_Approach1:
    def idealArrays(self, n: int, maxValue: int) -> int:
        ans = 0
        for x in range(1, maxValue + 1):
            mul = 1
            for p in ps[x]:
                mul = mul * c[n + p - 1][p] % MOD
            ans = (ans + mul) % MOD
        return ans
```

### 🐍 Python 2: ✅ Easiest Beginner Friendly Sol — [`Solution2338_CountTheNumberOfIdealArrays_Approach2.py`](./Solution2338_CountTheNumberOfIdealArrays_Approach2.py)

```python
from math import isqrt
from collections import defaultdict
from functools import lru_cache

MODULO = 10**9 + 7

class Solution2338_CountTheNumberOfIdealArrays_Approach2:
    def idealArrays(self, array_length: int, max_value: int) -> int:

        def generate_primes(limit):
            is_prime = [True] * (limit + 1)
            primes = []
            for num in range(2, limit + 1):
                if is_prime[num]:
                    primes.append(num)
                    for multiple in range(num * num, limit + 1, num):
                        is_prime[multiple] = False
            return primes

        def build_factor_map(prime_list, limit):
            factor_map = defaultdict(list)
            prime_count = len(prime_list)


            for idx, prime in enumerate(prime_list):
                factor_map[prime] = [0] * prime_count
                factor_map[prime][idx] = 1

            for value in range(3, limit + 1):
                if value not in factor_map:
                    factor_map[value] = [0] * prime_count
                    for idx, prime in enumerate(prime_list):
                        if value % prime == 0:
                            factor_map[value] = factor_map[value // prime].copy()
                            factor_map[value][idx] += 1
                            break

            return factor_map

        @lru_cache(None)
        def calculate_combinations(x, y):
            if y == 0:
                return 1
            if y == 1:
                return x
            if y > x:
                return 0
            return (calculate_combinations(x - 1, y) + calculate_combinations(x - 1, y - 1)) % MODULO


        primes = generate_primes(max_value)
        factor_map = build_factor_map(primes, max_value)


        total_arrays = 0
        for value in range(1, max_value + 1):
            factors = factor_map[value]
            combinations_product = 1
            for factor_count in factors:
                if factor_count > 0:
                    combinations_product *= calculate_combinations(factor_count + array_length - 1, min(array_length - 1, factor_count))
                    combinations_product %= MODULO
            total_arrays = (total_arrays + combinations_product) % MODULO

        return total_arrays
```

### 🐍 Python 3: Beat 100% || With Explanation — [`Solution2338_CountTheNumberOfIdealArrays_Approach3.py`](./Solution2338_CountTheNumberOfIdealArrays_Approach3.py)

#### 📝 Explanation

**Intuition**

✅ GOAL:
You need to count how many arrays of length n are possible, such that:

Each element is between 1 and maxValue

Each element is divisible by the one before it
→ i.e., arr[i] % arr[i-1] == 0

✅ Step-by-Step in Words:
🧠 Step 1: Understand the type of sequences we want
We are only interested in multiplicative sequences like:

[1, 2, 4] → each value is a multiple of the one before

[3, 6, 12] is valid

[4, 5, 6] is not valid because 5 is not divisible by 4

So we are looking for chains of numbers where each is divisible by the previous one.

🏗️ Step 2: Precompute all possible chains
We precompute all such chains by length:

All chains of length 1
(Just single numbers: [1], [2], [3], … up to maxValue)

All chains of length 2
For example: [1,2], [1,3], [2,4], [3,6]

All chains of length 3
For example: [1,2,4], [2,4,8], etc.

We build up these chain counts using dynamic programming:

Start from length 1

For each value, go through its multiples to form the next value in the chain

Repeat until the value exceeds maxValue

In the end, we have a list STRICT_COUNTS[k][v], which tells:

How many chains of length k+1 end with a number ≤ v + base - 1

🧮 Step 3: Stretch each chain into a full-length array
Let’s say we found a valid chain of distinct values:
[1, 2, 4] → 3 values

But we want arrays of length n (maybe n=5)

So, we stretch this chain like:

[1,1,2,2,4]

[1,2,2,4,4]

[1,1,1,2,4]

These are all valid!
We’re just repeating some values, keeping them in order.

How many ways can we stretch a chain of k values to length n?

The answer is combinations:
C(n-1, k-1)
This comes from "stars and bars" (a combinatorics trick).

🔄 Step 4: Go through each chain length and calculate total arrays
We go through all possible chain lengths:

For each chain length k:

Look up how many chains of length k we found (STRICT_COUNTS[k-1])

Multiply it by C(n-1, k-1) (ways to stretch into length n)

Add that to the final answer

We keep doing this until:

The chain base (smallest number in the chain) exceeds maxValue, or

We’ve tried all valid lengths up to n

🔚 Step 5: Return the final count modulo 1e9+7
Because the number of arrays can be huge, we use modulo 1_000_000_007 to keep the number within bounds.

✅ Example (in Words):
Say n = 3, maxValue = 5

Possible valid chains:

Length 1: [1], [2], [3], [4], [5] → 5 total
Stretch to length 3: only 1 way each → 5 total arrays

Length 2: [1,2], [1,3], [1,4], [1,5], [2,4] → 5 total
Each stretched to length 3 in C(2,1) = 2 ways → 5 × 2 = 10 arrays

Length 3: [1,2,4] → 1 total
Stretched to length 3 in C(2,2) = 1 way → 1 array

Total arrays = 5 + 10 + 1 = 16

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-ideal-arrays/solutions/6675631/)_

```python
MODULO = int(1e9 + 7)
MAX_VALUE = 10_000

STRICT_COUNTS = [[i + 1 for i in range(MAX_VALUE)]]
prev_row = [1] * MAX_VALUE
next_row = [0] * MAX_VALUE
prev_base = 1

while (prev_base << 1) <= MAX_VALUE:
    next_base = prev_base << 1
    for i in range(next_base - 1, MAX_VALUE):
        next_row[i] = 0
    for prev_num in range(prev_base, MAX_VALUE + 1):
        prev_count = prev_row[prev_num - 1]
        for mult in range(2, MAX_VALUE + 1):
            product = prev_num * mult
            if product > MAX_VALUE:
                break
            next_row[product - 1] = (next_row[product - 1] + prev_count) % MODULO
    current_counts = [next_row[next_base - 1]]
    for next_num in range(next_base, MAX_VALUE):
        current_counts.append((current_counts[-1] + next_row[next_num]) % MODULO)
    STRICT_COUNTS.append(current_counts)
    prev_base = next_base
    prev_row, next_row = next_row, prev_row

class Solution2338_CountTheNumberOfIdealArrays_Approach3:
    def idealArrays(self, n: int, maxValue: int) -> int:
        count = 0
        combo = 1
        top = n - 1
        bottom = 1
        base = 1
        for k in range(min(n, len(STRICT_COUNTS))):
            if base <= maxValue:
                count = (count + combo * STRICT_COUNTS[k][maxValue - base]) % MODULO
            else:
                break
            combo = combo * top // bottom
            top -= 1
            bottom += 1
            base <<= 1
        return count
```
