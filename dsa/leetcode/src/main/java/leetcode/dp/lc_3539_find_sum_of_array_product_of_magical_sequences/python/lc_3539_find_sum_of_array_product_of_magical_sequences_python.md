[← Back to Dynamic Programming](../../README.md)

# 🧩 #3539 — Find Sum of Array Product of Magical Sequences (Python)

## 📖 Problem Statement

You are given two integers, `m` and `k`, and an integer array `nums`.

A sequence of integers `seq` is called **magical** if: 

  * `seq` has a size of `m`.
  * `0 <= seq[i] < nums.length`
  * The **binary representation** of `2^seq[0] + 2^seq[1] + ... + 2^seq[m - 1]` has `k` **set bits**.



The **array product** of this sequence is defined as `prod(seq) = (nums[seq[0]] * nums[seq[1]] * ... * nums[seq[m - 1]])`.

Return the **sum** of the **array products** for all valid **magical** sequences.

Since the answer may be large, return it **modulo** `10^9 + 7`.

A **set bit** refers to a bit in the binary representation of a number that has a value of 1.

**Example 1:**

**Input:** m = 5, k = 5, nums = [1,10,100,10000,1000000]

**Output:** 991600007

**Explanation:**

All permutations of `[0, 1, 2, 3, 4]` are magical sequences, each with an array product of 10^13.

**Example 2:**

**Input:** m = 2, k = 2, nums = [5,4,3,2,1]

**Output:** 170

**Explanation:**

The magical sequences are `[0, 1]`, `[0, 2]`, `[0, 3]`, `[0, 4]`, `[1, 0]`, `[1, 2]`, `[1, 3]`, `[1, 4]`, `[2, 0]`, `[2, 1]`, `[2, 3]`, `[2, 4]`, `[3, 0]`, `[3, 1]`, `[3, 2]`, `[3, 4]`, `[4, 0]`, `[4, 1]`, `[4, 2]`, and `[4, 3]`.

**Example 3:**

**Input:** m = 1, k = 1, nums = [28]

**Output:** 28

**Explanation:**

The only magical sequence is `[0]`.

**Constraints:**

  * `1 <= k <= m <= 30`
  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1_test.py`](../../../../../../test/python/dp/lc_3539_find_sum_of_array_product_of_magical_sequences/Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1_test.py) · [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach2_test.py`](../../../../../../test/python/dp/lc_3539_find_sum_of_array_product_of_magical_sequences/Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach2_test.py) · [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach3_test.py`](../../../../../../test/python/dp/lc_3539_find_sum_of_array_product_of_magical_sequences/Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1.py`](./Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1.py)

```python
class Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1:
    def quickmul(self, x: int, y: int, mod: int) -> int:
        res, cur = 1, x % mod
        while y:
            if y & 1:
                res = res * cur % mod
            y >>= 1
            cur = cur * cur % mod
        return res

    def magicalSum(self, m: int, k: int, nums: List[int]) -> int:
        n = len(nums)
        mod = 10**9 + 7

        fac = [1] * (m + 1)
        for i in range(1, m + 1):
            fac[i] = fac[i - 1] * i % mod

        ifac = [1] * (m + 1)
        for i in range(2, m + 1):
            ifac[i] = self.quickmul(i, mod - 2, mod)
        for i in range(2, m + 1):
            ifac[i] = ifac[i - 1] * ifac[i] % mod

        numsPower = [[1] * (m + 1) for _ in range(n)]
        for i in range(n):
            for j in range(1, m + 1):
                numsPower[i][j] = numsPower[i][j - 1] * nums[i] % mod

        f = [
            [[[0] * (k + 1) for _ in range(m * 2 + 1)] for _ in range(m + 1)]
            for _ in range(n)
        ]

        for j in range(m + 1):
            f[0][j][j][0] = numsPower[0][j] * ifac[j] % mod

        for i in range(n - 1):
            for j in range(m + 1):
                for p in range(m * 2 + 1):
                    for q in range(k + 1):
                        if f[i][j][p][q] == 0:
                            continue
                        q2 = (p % 2) + q
                        if q2 > k:
                            break
                        for r in range(m - j + 1):
                            p2 = (p // 2) + r
                            if p2 > m * 2:
                                continue
                            f[i + 1][j + r][p2][q2] = (
                                f[i + 1][j + r][p2][q2]
                                + f[i][j][p][q]
                                * numsPower[i + 1][r]
                                % mod
                                * ifac[r]
                                % mod
                            ) % mod

        res = 0
        for p in range(m * 2 + 1):
            for q in range(k + 1):
                if bin(p).count("1") + q == k:
                    res = (res + f[n - 1][m][p][q] * fac[m] % mod) % mod
        return res
```

### 🐍 Python 2: Beats 99% | Explained — [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach2.py`](./Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach2.py)

#### 📝 Explanation

**Explanation**

> **Note:** I have used different variable names for clarity in my solution:
>- total_count corresponds to m (size of the sequence)
>- target_odd corresponds to k (number of set bits in the binary sum)
>- numbers corresponds to nums (input array)

We need to pick exactly total_count numbers from a list so that exactly target_odd numbers (or their effect) are odd. Each number can be used multiple times. The solution explores all possibilities recursively, keeping track of how many numbers are left to pick and how many odd numbers are still needed. Memoization speeds things up by avoiding repeated calculations.

**Line 1-4:** Import necessary modules and define a large modulo constant to avoid integer overflow.

        MOD = 10**9 + 7
        from functools import lru_cache
        import math
        from typing import List

**Line 5-6:** Define the Solution class and the magicalSum method.
It takes total_count (number of elements to pick), target_odd (number of odd sums needed), and numbers (the list of numbers we can use).

        class Solution:
            def magicalSum(self, total_count: int, target_odd: int, numbers: List[int]) -> int:

Define a recursive helper dfs with memoization (lru_cache) to explore all combinations efficiently.

* *remaining:* How many numbers we still need to pick.

* *odd_needed:* How many odd numbers we need to satisfy the target.

* *index:* Current number we are considering from the list.

* *carry:* Keeps track of binary carry as we combine numbers.

Parameters:

        @lru_cache(None)
        def dfs(remaining, odd_needed, index, carry):

**Line 9-10:** Base case: if we overshoot remaining numbers, overshoot odd requirements, or can’t reach the odd target with current carry, return 0 (no valid way).

        if remaining < 0 or odd_needed < 0 or remaining + carry.bit_count() < odd_needed:
        return 0

**Line 11-12:** If we have no remaining numbers, check if the number of odd bits in the carry matches the target. Return 1 if yes, else 0.

        if remaining == 0:
            return 1 if odd_needed == carry.bit_count() else 0

**Line 13-14:** If we’ve exhausted all numbers but still have remaining picks, return 0.

        if index >= len(numbers):
        return 0

**Line 16:** Initialize the answer for this state.

        ans = 0

**Line 17-22:** Try taking take elements of the current number (0 up to remaining), compute the number of ways to choose them using combinatorics, update the carry, and recurse for the next index.

        for take in range(remaining + 1):
        ways = math.comb(remaining, take) * pow(numbers[index], take, MOD) % MOD
        new_carry = carry + take
        ans += ways * dfs(remaining - take, odd_needed - (new_carry % 2), index + 1, new_carry // 2)
        ans %= MOD

**Line 23:** Return the number of valid combinations for this state.

        return ans

**Line 25-26:** Start the recursion with all numbers remaining, all odd numbers needed, starting at index 0, and carry 0.

        return dfs(total_count, target_odd, 0, 0)

___

**Complexity**

- **Time complexity:** O(len(numbers) * total_count² * target_odd) - Due to memoized recursion exploring all unique states for remaining, odd_needed, index, and carry.

- **Space complexity:** O(len(numbers) * total_count * target_odd) - For storing all unique states in the lru_cache and recursion stack.

_Explanation source: [original post](https://leetcode.com/problems/find-sum-of-array-product-of-magical-sequences/solutions/7267995/)_

```python
MOD = 10**9 + 7
from functools import lru_cache
import math
from typing import List

class Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach2:
    def magicalSum(self, total_count: int, target_odd: int, numbers: List[int]) -> int:

        @lru_cache(None)
        def dfs(remaining, odd_needed, index, carry):
            if remaining < 0 or odd_needed < 0 or remaining + carry.bit_count() < odd_needed:
                return 0
            if remaining == 0:
                return 1 if odd_needed == carry.bit_count() else 0
            if index >= len(numbers):
                return 0

            ans = 0
            for take in range(remaining + 1):
                ways = math.comb(remaining, take) * pow(numbers[index], take, MOD) % MOD
                new_carry = carry + take
                ans += ways * dfs(remaining - take, odd_needed - (new_carry % 2), index + 1, new_carry // 2)
                ans %= MOD
            return ans

        return dfs(total_count, target_odd, 0, 0)
```

### 🐍 Python 3: From Brute force to Optimal DP Solution | C++ | Java | JavaScript | Python ✅ — [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach3.py`](./Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach3.py)

#### 📝 Explanation

<!-- # Magical Sum Problem - Editorial -->

**What's the problem asking?**

We need to find sequences of length `m` where each element is an index from the `nums` array. The twist? When we treat these indices as powers of 2 and sum them up (like $$2^{seq[0]} + 2^{seq[1]} + ...$$), the resulting binary number should have exactly `k` set bits (1s).

We must compute the sum of products:
<div align="center">

$$
\large
\sum\limits_{\text{magical seq}}
\prod_{i=0}^{m-1} nums[seq[i]]
\;\bmod\; (10^9 + 7)
$$

</div>

For each valid "magical" sequence, we calculate the product of the corresponding numbers from `nums`, and sum all these products together.

---

**Intuition**

The key insight is realizing this is about **binary addition with repetition allowed**!

Instead of enumerating every sequence (which explodes combinatorially), we notice something subtle:

*Each sequence corresponds to a **multiset of indices**. What matters is **how many times each index appears**, not the order.*

Here's how we think of it :
- Instead of "sequence of indices", think "how many times do we pick each index?"
- When we add powers of 2, we're literally doing binary addition!

So this becomes a **digit DP problem** where we process each index (bit position) and track:
1. How many indices we've used so far
2. The carry from previous additions
3. How many 1s we've accumulated in our result

---

**Approach**

**Brute Force**

The naive approach would be:
1. Generate **all possible sequences** of length `m` (with repetition allowed)
2. For each sequence, calculate $$2^{seq[0]} + 2^{seq[1]} + ...$$
3. Count set bits in the result
4. If count equals `k`, add the product to our answer

**Why this fails:** With `n=50` and `m=30`, we'd have $$50^{30}$$ sequences to check. That's astronomically large!

**Optimal Solution**

Instead of generating sequences, we use **multiset counting with binary simulation**:

**Key Observations:**
1. Order doesn't matter for bit counting! `[0,1,2]` and `[2,0,1]` give the same binary sum
2. We only care about **how many times** each index appears
3. We can simulate binary addition bit by bit, tracking the carry

**The DP State:**

**Transition Logic:**

**Visual DP Transition:**

**The Magic of Combinatorics:**

When we choose to pick index `i` exactly `cnt` times out of `m` positions, and we've already used `used` positions:
- Remaining positions: `m - used`
- Ways to place `cnt` copies: $$\binom{m-used}{cnt}$$
- Product contribution: $$nums[i]^{cnt}$$

**Complexity**

- **Time complexity:** $$O(n \cdot m^3 \cdot k)$$
  - States: `n` positions × `m` carry values × `m` used count × `k` ones count
  - Each state tries `m` transitions
  - With memoization, each state computed once

- **Space complexity:** $$O(n \cdot m^2 \cdot k)$$
  - DP table size: `55 × 35 × 35 × 35` (using static arrays with max constraints)
  - Precomputed tables: $$O(n \cdot m)$$ for powers, $$O(m^2)$$ for combinations

**Test Cases Walkthrough**

**Test Case 1: Simple Example**

**Test Case 2: With Repetition**

**Test Case 3: Understanding Carry**

<!-- # Code

 -->

**Key Takeaways**

1. **Transform the problem**: From "sequences" to "multisets with counts"
2. **Binary addition insight**: Process bit-by-bit with carry simulation
3. **Combinatorics matter**: Use $$\binom{n}{k}$$ to count arrangements without generating them
4. **Memoization is crucial**: The same state can be reached via different paths
5. **Handle edge cases**: Don't forget the final carry bits at the end!

The beauty of this solution is how it elegantly combines DP, combinatorics, and bit manipulation to solve what initially seems like an intractable counting problem.

_Explanation source: [original post](https://leetcode.com/problems/find-sum-of-array-product-of-magical-sequences/solutions/7268878/)_

```python
MOD = 10**9 + 7

class Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach3:
    def magicalSum(self, m, k, nums):
        n = len(nums)

        # precompute power table nums[i]^cnt % MOD
        powNum = [[1] * (m + 1) for _ in range(n)]
        for i in range(n):
            for j in range(1, m + 1):
                powNum[i][j] = powNum[i][j - 1] * nums[i] % MOD

        # nCk table
        C = [[0] * (m + 1) for _ in range(m + 1)]
        for i in range(m + 1):
            C[i][0] = C[i][i] = 1
            for j in range(1, i):
                C[i][j] = (C[i - 1][j - 1] + C[i - 1][j]) % MOD

        from functools import lru_cache

        @lru_cache(None)
        def dfs(pos, carry, used, ones):
            # base case: processed all nums
            if pos == n:
                extra = bin(carry).count('1')
                return 1 if used == m and ones + extra == k else 0

            ans = 0
            for cnt in range(m - used + 1):
                total = carry + cnt
                bit = total & 1
                ncarry = total >> 1
                nones = ones + bit
                sub = dfs(pos + 1, ncarry, used + cnt, nones)
                if not sub: 
                    continue
                ways = C[m - used][cnt]
                prod = powNum[pos][cnt]
                ans = (ans + sub * ways % MOD * prod) % MOD
            return ans

        return dfs(0, 0, 0, 0)
```
