[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3405 — Count the Number of Arrays with K Matching Adjacent Elements (Python)

## 📖 Problem Statement

You are given three integers `n`, `m`, `k`. A **good array** `arr` of size `n` is defined as follows:

  * Each element in `arr` is in the **inclusive** range `[1, m]`.
  * _Exactly_ `k` indices `i` (where `1 <= i < n`) satisfy the condition `arr[i - 1] == arr[i]`.



Return the number of **good arrays** that can be formed.

Since the answer may be very large, return it **modulo**`10^9 + 7`.

**Example 1:**

**Input:** n = 3, m = 2, k = 1

**Output:** 4

**Explanation:**

  * There are 4 good arrays. They are `[1, 1, 2]`, `[1, 2, 2]`, `[2, 1, 1]` and `[2, 2, 1]`.
  * Hence, the answer is 4.



**Example 2:**

**Input:** n = 4, m = 2, k = 2

**Output:** 6

**Explanation:**

  * The good arrays are `[1, 1, 1, 2]`, `[1, 1, 2, 2]`, `[1, 2, 2, 2]`, `[2, 1, 1, 1]`, `[2, 2, 1, 1]` and `[2, 2, 2, 1]`.
  * Hence, the answer is 6.



**Example 3:**

**Input:** n = 5, m = 2, k = 0

**Output:** 2

**Explanation:**

  * The good arrays are `[1, 2, 1, 2, 1]` and `[2, 1, 2, 1, 2]`. Hence, the answer is 2.



**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= m <= 10^5`
  * `0 <= k <= n - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3405_count_the_number_of_arrays_with_k_matching_adjacent_elements/Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1_test.py) · [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3405_count_the_number_of_arrays_with_k_matching_adjacent_elements/Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach2_test.py) · [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3405_count_the_number_of_arrays_with_k_matching_adjacent_elements/Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1.py`](./Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1.py)

```python
MOD = 10**9 + 7
MX = 10**5

fact = [0] * MX
inv_fact = [0] * MX


def qpow(x, n):
    res = 1
    while n:
        if n & 1:
            res = res * x % MOD
        x = x * x % MOD
        n >>= 1
    return res


def init():
    if fact[0] != 0:
        return
    fact[0] = 1
    for i in range(1, MX):
        fact[i] = fact[i - 1] * i % MOD
    inv_fact[MX - 1] = qpow(fact[MX - 1], MOD - 2)
    for i in range(MX - 1, 0, -1):
        inv_fact[i - 1] = inv_fact[i] * i % MOD


def comb(n, m):
    return fact[n] * inv_fact[m] % MOD * inv_fact[n - m] % MOD


class Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1:
    def countGoodArrays(self, n: int, m: int, k: int) -> int:
        init()
        return comb(n - 1, k) * m % MOD * qpow(m - 1, n - k - 1) % MOD
```

### 🐍 Python 2: Combinatorics+Number theory optimized to 0ms — [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach2.py`](./Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Solved before. This solution has 3 key points:
1. Use fast modular exponentiation to compute $ x^{exp}\pmod{mod:=10^9+7}$
2. Use the extended Euclidean Algorithm to compute the modular inverse $a^{-1} \pmod{mod}$
3. Compute the combinatorial number $C^{n-1}_k \pmod{mod}$.

The code is not optimal, try later a furthermore speed-up.

The 2nd C++ is an optimization by using look-up table for factorials which can compute the combinatorial numbers in quick, 0ms & beats 100%

----
It's a combinatorial problem with the solving formula
$$
ans=m\times (m-1)^{n-k-1}\times C^{n-1}_k \pmod{mod:=10^9+7}
$$
---
**Python 1-liner |3 sec very slow but accepted**

There are m choice for the k identical elements if the positions for these k elements are fixed
There are $(m-1)^{n-k-1}$ choices for other elements
There are n-1 positions among the numbers to place k times `'='`. i.e. $C^{n-1}_k$.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare `mod=1e9+7` as a global constant
2. Define `modPow` to compute $x^{exp}\pmod{mod}$ by a recursive method using binary expression of `exp`
3. Use Euclidean Algorithm to define `modInverse(int a, int b=mod)` to compute the modular inverse of `a` mod `b=mod`
4. The function `comb(int n, int k)` computes $C^{n-1}_k \pmod{mod:=10^9+7}$
5. In `ntGoodArrays(int n, int m, int k)`  call `return m*modPow(m-1, n-k-1)%mod*comb(n-1, k)%mod`

**Code C++ 15ms**

**C++ optimized code|0ms beats 100%**

What are changed?
1. The function`modPow(long long x, unsigned exp, int Mod=mod)` is changed to a Most-significant-bit first method which is possible furthermore to speed up.
2. The computation for the combinatorial number, say $C^n_k=\frac{n!}{k!(n-k)!}$ which can use the precomputed look-up table for factorials `fact[100000]`
**C++ 0ms**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-arrays-with-k-matching-adjacent-elements/solutions/6852136/)_

```python
class Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach2:
    def countGoodArrays(self, n: int, m: int, k: int) -> int:
        return m*pow(m-1, n-k-1, mod:=10**9+7)*comb(n-1, k)%mod
```

### 🐍 Python 3: 2 Python Solutions! — [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach3.py`](./Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach3.py)

#### 📝 Explanation

**Intuition**

We need to count arrays of length $n$ over $[1,m]$ with exactly $k$ equal adjacent pairs. The standard formula is

$$
m\;\binom{n-1}{k}\;(m-1)^{(n-1)-k}
$$

for calculating the $\binom{n-1}{k}$ via full factorials in $O(n)$ time and space. But since we only need one binomial, we can compute it in $O(r)$ where $r=\min(k,n-1-k)$.

**Approach**

1. Let $d=n-1$, if $k>d$, return 0
2. Set $r=\min(k,d-k)$
3. Build an array of modular inverses `inv[1..r]` in $O(r)$ via the relation

   $$
     \mathtt{inv}[i]=(-\lfloor M/i\rfloor)\times \mathtt{inv}[M\bmod i]\bmod M.
   $$
4. Compute

   $$
     C=\binom{d}{r}
       =\prod_{i=1}^{r}\frac{d-r+i}{i}
       \bmod M
   $$

   in $O(r)$ by multiplying $(d-r+i)$ and $\mathtt{inv}[i]$
5. Return

   $$
     m \times C \times (m-1)^{\,d-k}\bmod M
   $$

**Complexity**

* Time: $O(r+\log n)$, where $r=\min(k,n-1-k)$ and the $\log n$ comes from fast exponentiation
* Space: $O(r)$ for inverse table

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-arrays-with-k-matching-adjacent-elements/solutions/6852150/)_

```python
class Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach3:
    def countGoodArrays(self, n: int, m: int, k: int) -> int:
        # Solution 2: Slightly More Efficient
        mod, d = 10**9 + 7, n - 1
        if k > d:       return 0
        r, C = k, 1
        if r > d - r:   r = d - r
        if r:
            inv = [0] * (r + 1)
            inv[1] = 1
            for i in range(2, r + 1):
                inv[i] = mod - (mod // i) * inv[mod % i] % mod
            for i in range(1, r + 1):
                C = C * (d - r + i) % mod * inv[i] % mod
        return m * C % mod * pow(m - 1, d - k, mod) % mod




        # Solution 1: First Solution
        def comb(a, b):
            return fac[a] * inv[b] % mod * inv[a - b] % mod if 0 <= b <= a else 0

        mod = 10**9 + 7
        if k > n - 1:
            return 0

        fac = [1] * n
        for i in range(1, n):
            fac[i] = fac[i - 1] * i % mod

        inv = [1] * n
        inv[n - 1] = pow(fac[n - 1], mod - 2, mod)
        for i in range(n - 1, 0, -1):
            inv[i - 1] = inv[i] * i % mod

        return m * comb(n - 1, k) % mod * pow(m - 1, n - 1 - k, mod) % mod
```
