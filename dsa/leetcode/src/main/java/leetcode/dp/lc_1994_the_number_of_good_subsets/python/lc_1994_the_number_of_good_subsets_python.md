[← Back to Dynamic Programming](../../README.md)

# 🧩 #1994 — The Number of Good Subsets (Python)

## 📖 Problem Statement

You are given an integer array `nums`. We call a subset of `nums` **good** if its product can be represented as a product of one or more **distinct prime** numbers.

  * For example, if `nums = [1, 2, 3, 4]`: 
    * `[2, 3]`, `[1, 2, 3]`, and `[1, 3]` are **good** subsets with products `6 = 2*3`, `6 = 2*3`, and `3 = 3` respectively.
    * `[1, 4]` and `[4]` are not **good** subsets with products `4 = 2*2` and `4 = 2*2` respectively.



Return _the number of different**good** subsets in _`nums` _**modulo** _`10^9 + 7`.

A **subset** of `nums` is any array that can be obtained by deleting some (possibly none or all) elements from `nums`. Two subsets are different if and only if the chosen indices to delete are different.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 6
    **Explanation:** The good subsets are:
    - [1,2]: product is 2, which is the product of distinct prime 2.
    - [1,2,3]: product is 6, which is the product of distinct primes 2 and 3.
    - [1,3]: product is 3, which is the product of distinct prime 3.
    - [2]: product is 2, which is the product of distinct prime 2.
    - [2,3]: product is 6, which is the product of distinct primes 2 and 3.
    - [3]: product is 3, which is the product of distinct prime 3.
    

**Example 2:**
    
    
    **Input:** nums = [4,2,3,15]
    **Output:** 5
    **Explanation:** The good subsets are:
    - [2]: product is 2, which is the product of distinct prime 2.
    - [2,3]: product is 6, which is the product of distinct primes 2 and 3.
    - [2,15]: product is 30, which is the product of distinct primes 2, 3, and 5.
    - [3]: product is 3, which is the product of distinct prime 3.
    - [15]: product is 15, which is the product of distinct primes 3 and 5.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 30`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1994_TheNumberOfGoodSubsets_Approach1_test.py`](../../../../../../test/python/dp/lc_1994_the_number_of_good_subsets/Solution1994_TheNumberOfGoodSubsets_Approach1_test.py) · [`Solution1994_TheNumberOfGoodSubsets_Approach2_test.py`](../../../../../../test/python/dp/lc_1994_the_number_of_good_subsets/Solution1994_TheNumberOfGoodSubsets_Approach2_test.py) · [`Solution1994_TheNumberOfGoodSubsets_Approach3_test.py`](../../../../../../test/python/dp/lc_1994_the_number_of_good_subsets/Solution1994_TheNumberOfGoodSubsets_Approach3_test.py)

### 🐍 Python 1: [py3] pick/not pick DP on unique elements * ones contribution — [`Solution1994_TheNumberOfGoodSubsets_Approach1.py`](./Solution1994_TheNumberOfGoodSubsets_Approach1.py)

```python
'''
primes - 2 3 5 7 11 13 17 19 23 29
valid prods - 6 10 14 22 26 15 21
'''
MOD = 10 ** 9 + 7
primes = [2, 3, 5, 7, 11, 13, 17, 19, 23, 29] # 10
class Solution1994_TheNumberOfGoodSubsets_Approach1:
    def numberOfGoodSubsets(self, nums: List[int]) -> int:
        freq = Counter(nums)
        # consider only unique elements from nums greater than 1
        arr = list(x for x in set(nums) if 1 < x)
        N = len(arr) # N < 30

        @cache
        def rec(i, prod):
            if i == N: return prod != 1

            # not pick
            cnt = rec(i + 1, prod)

            # check and pick
            next_prod = prod * arr[i]
            is_distinct_prime_product = all(next_prod % (prime * prime) for prime in primes)
            if is_distinct_prime_product:
                cnt += freq[arr[i]] * rec(i + 1, next_prod)
            # print(i, prod, next_prod, is_distinct_prime_product)

            return cnt % MOD

        ans = rec(0, 1)

        # include contribution of `1`s to all the subsets
        ones = freq[1]
        ones_contribution = pow(2, ones, MOD)
        ans *= ones_contribution

        return ans % MOD
```

### 🐍 Python 2: Solution in Python Beats 100% — [`Solution1994_TheNumberOfGoodSubsets_Approach2.py`](./Solution1994_TheNumberOfGoodSubsets_Approach2.py)

```python
from collections import Counter

class Solution1994_TheNumberOfGoodSubsets_Approach2:
    def numberOfGoodSubsets(self, nums:List[int]) -> int:
        mod = 10**9+7
        primes = [2, 3, 5, 7, 11, 13, 17, 19, 23, 29]
        n = len(primes)
        dp = {0:1}

        count = Counter(nums)

        for num in count:
            if num == 1: 
                continue 

            if num%4==0 or num%9==0 or num%25==0:
                # More than single power of prime
                continue

            num_mask = 0 
            for idx, p in enumerate(primes):
                if num%p == 0:
                    num_mask += (1<<idx)


            for mask in list(dp.keys()):
                if mask & num_mask:
                    # repeated prime number 
                    continue               
                new_mask = num_mask | mask
                dp[new_mask] = (dp.get(new_mask,0) + dp[mask]*count[num])%mod
        return (pow(2, count[1], mod))*(sum(dp.values())-1) % mod
```

### 🐍 Python 3: Easy to read 🧠 O(n)  — [`Solution1994_TheNumberOfGoodSubsets_Approach3.py`](./Solution1994_TheNumberOfGoodSubsets_Approach3.py)

#### 📝 Explanation

**Intuition**

*`The key is to recognize that only subsets with products composed of distinct primes are valid.
So, for example, numbers like 4 (2×2) are invalid, while 6 (2×3) is valid.
We can preprocess all numbers from 1 to 30, build valid prime combinations, and count their appearances in nums.
We exclude numbers with repeated prime factors and use combinatorics to count valid subset products.`*

---

**Approach**

`Frequency Count: Count how many times each number occurs in nums.
We only care about numbers from 1 to 30 (problem constraint).
Handle 1s Separately:
1 can be added freely to any subset without changing its product.
For every valid subset, we can multiply the count by 2^freq[1] to account for 1s.
Group Prime-Only Products:
We define all combinations of the distinct primes [2, 3, 5, 7, 11, 13].
For each combination (e.g., (2,3) = 6), we count how many such valid products we can make using the frequency map.
Handle Big Prime Numbers Directly (17, 19, 23, 29):
These are primes that cannot be combined with others to stay within 30.
We include them multiplicatively: counter[p] + 1 (0 or 1 occurrence).
Multiply results and subtract the empty subset:
Finally, multiply results from 1s, big primes, and valid small prime products.
Subtract 1 to remove the empty subset from the final count.`

---

**Complexity**

- Time complexity:

𝑂(𝑛+2𝑝)=𝑂(𝑛)
n is the length of nums for counting frequencies.
2^p is for iterating through combinations of 6 small primes (constant — p=6).

- Space complexity:

𝑂(1)
All extra structures are fixed size (arrays of size 31, fixed prime combinations).
No recursion, no large auxiliary data structures.

---

_Explanation source: [original post](https://leetcode.com/problems/the-number-of-good-subsets/solutions/6656091/)_

```python
from math import prod

MOD = 1_000_000_007

class Solution1994_TheNumberOfGoodSubsets_Approach3:
    def numberOfGoodSubsets(self, nums: list[int]) -> int:
        # Count frequency of numbers from 1 to 30
        freq = [0] * 31
        for num in nums:
            freq[num] += 1

        # Number of ways to include or exclude 1s (can be in any subset)
        ones_contrib = pow(2, freq[1], MOD)

        # Handle primes with no repeated factors: 17, 19, 23, 29
        large_prime_contrib = prod((freq[p] + 1) for p in (17, 19, 23, 29)) % MOD

        # Build all valid combinations of distinct primes from the small primes
        distinct_prime_groups = [tuple()]
        small_primes = [2, 3, 5, 7, 11, 13]

        for prime in small_primes:
            new_groups = []
            for group in distinct_prime_groups:
                # Add the current prime as a new element
                new_groups.append(group + (prime,))
                # Multiply current prime with each element of the group to form new numbers
                for i, val in enumerate(group):
                    new_number = val * prime
                    new_group = group[:i] + (new_number,) + group[i+1:]
                    new_groups.append(new_group)
            distinct_prime_groups.extend(new_groups)

        # Count how many valid subsets exist for each distinct-prime group
        def group_product_count(group):
            product = 1
            for val in group:
                if val > 30:
                    return 0  # Out of bounds
                product *= freq[val]
            return product % MOD

        subset_count = sum(group_product_count(group) for group in distinct_prime_groups) % MOD

        # Final result = total good subsets * subsets of 1s - invalid empty set
        return ones_contrib * (large_prime_contrib * subset_count % MOD - 1) % MOD
```
