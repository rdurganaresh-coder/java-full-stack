[← Back to Dynamic Programming](../../README.md)

# 🧩 #3130 — Find All Possible Stable Binary Arrays II (Python)

## 📖 Problem Statement

You are given 3 positive integers `num_zeros`, `num_ones`, and `limit`.

A binary array `arr` is called **stable** if:

  * The number of occurrences of 0 in `arr` is **exactly**`num_zeros`.
  * The number of occurrences of 1 in `arr` is **exactly** `num_ones`.
  * Each subarray of `arr` with a size greater than `limit` must contain **at least** one occurrence of **both** 0 and 1.



Return an integer denoting the _total_ number of **stable** binary arrays.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** zero = 1, one = 1, limit = 2

**Output:** 2

**Explanation:**

The two possible stable binary arrays are `[1,0]` and `[0,1]`.

**Example 2:**

**Input:** zero = 1, one = 2, limit = 1

**Output:** 1

**Explanation:**

The only possible stable binary array is `[1,0,1]`.

**Example 3:**

**Input:** zero = 3, one = 3, limit = 2

**Output:** 14

**Explanation:**

All the possible stable binary arrays are `[0,0,1,0,1,1]`, `[0,0,1,1,0,1]`, `[0,1,0,0,1,1]`, `[0,1,0,1,0,1]`, `[0,1,0,1,1,0]`, `[0,1,1,0,0,1]`, `[0,1,1,0,1,0]`, `[1,0,0,1,0,1]`, `[1,0,0,1,1,0]`, `[1,0,1,0,0,1]`, `[1,0,1,0,1,0]`, `[1,0,1,1,0,0]`, `[1,1,0,0,1,0]`, and `[1,1,0,1,0,0]`.

**Constraints:**

  * `1 <= zero, one, limit <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach1_test.py`](../../../../../../test/python/dp/lc_3130_find_all_possible_stable_binary_arrays_ii/Solution3130_FindAllPossibleStableBinaryArraysIi_Approach1_test.py) · [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2_test.py`](../../../../../../test/python/dp/lc_3130_find_all_possible_stable_binary_arrays_ii/Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2_test.py) · [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach3_test.py`](../../../../../../test/python/dp/lc_3130_find_all_possible_stable_binary_arrays_ii/Solution3130_FindAllPossibleStableBinaryArraysIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach1.py`](./Solution3130_FindAllPossibleStableBinaryArraysIi_Approach1.py)

```python
class Solution3130_FindAllPossibleStableBinaryArraysIi_Approach1:
    def numberOfStableArrays(self, zero: int, one: int, limit: int) -> int:
        mod = 10**9 + 7

        @cache
        def dp(zero, one, lastBit):
            if zero == 0:
                if lastBit == 0 or one > limit:
                    return 0
                else:
                    return 1
            elif one == 0:
                if lastBit == 1 or zero > limit:
                    return 0
                else:
                    return 1
            if lastBit == 0:
                res = dp(zero - 1, one, 0) + dp(zero - 1, one, 1)
                if zero > limit:
                    res -= dp(zero - limit - 1, one, 1)
            else:
                res = dp(zero, one - 1, 0) + dp(zero, one - 1, 1)
                if one > limit:
                    res -= dp(zero, one - limit - 1, 0)
            return res % mod

        res = (dp(zero, one, 0) + dp(zero, one, 1)) % mod
        dp.cache_clear()
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2.py`](./Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2.py)

```python
class Solution3130_FindAllPossibleStableBinaryArraysIi_Approach2:
    def numberOfStableArrays(self, zero: int, one: int, limit: int) -> int:
        mod = 10**9 + 7

        dp = [[[0, 0] for _ in range(one + 1)] for _ in range(zero + 1)]
        for i in range(zero + 1):
            for j in range(one + 1):
                for lastBit in range(2):
                    if i == 0:
                        if lastBit == 0 or j > limit:
                            dp[i][j][lastBit] = 0
                        else:
                            dp[i][j][lastBit] = 1
                    elif j == 0:
                        if lastBit == 1 or i > limit:
                            dp[i][j][lastBit] = 0
                        else:
                            dp[i][j][lastBit] = 1
                    elif lastBit == 0:
                        dp[i][j][lastBit] = dp[i - 1][j][0] + dp[i - 1][j][1]
                        if i > limit:
                            dp[i][j][lastBit] -= dp[i - limit - 1][j][1]
                    else:
                        dp[i][j][lastBit] = dp[i][j - 1][0] + dp[i][j - 1][1]
                        if j > limit:
                            dp[i][j][lastBit] -= dp[i][j - limit - 1][0]
                    dp[i][j][lastBit] %= mod
        return (dp[-1][-1][0] + dp[-1][-1][1]) % mod
```

### 🐍 Python 3: 🚀 [0 ms] Combinatorics solution: O(n²/limit) time complexity, O(n) space. Extra: O(1) space — [`Solution3130_FindAllPossibleStableBinaryArraysIi_Approach3.py`](./Solution3130_FindAllPossibleStableBinaryArraysIi_Approach3.py)

#### 📝 Explanation

**Submission: [0 ms](https://leetcode.com/problems/find-all-possible-stable-binary-arrays-ii/submissions/1943237185)**

Explanation below!

**Explanation**

At first this is seems like a DP problem, but we can actually visualize it as a combinatorics problem. Instead of building the array bit-by-bit, we treat the array as a sequence of alternating blocks. We partition $Z$ zeros into $k$ blocks, and partition $O$ ones into $j$ blocks.

A **stable array is simply an interleaving of these blocks**. Because they must alternate, if we have $k$ blocks of zeros, we can only have $k-1$, $k$ or $k+1$ blocks of ones. This realization collapses the problem space from 3D DP into 1D combinatorial counting.

We have to count how many ways we can put $n$ items into $k$ bins where each bin is $1 \le x \le limit$. which is $\binom{n-1}{k-1}$. We use the Inclusion-Exclusion Principle (PIE) to handle the upper bound.
- Total ways (no upper limit): $\binom{n-1}{k-1}$
- Subtract violations: subtract cases where at least one bin exceeds the limit
- Add back double-counts: We add back cases where at least two bins exceed the limit, and so on

In math terms:
$S(n, k, \text{limit}) = \sum_{j=0}^{k} (-1)^j \binom{k}{j} \binom{n - j \cdot \text{limit} - 1}{k - 1}$

If we precompute the factorials for the number of ways, we speed up the computation, making this a $O(n/limit)$ time complexity operation, which is incredibly efficient.

Since the total number of blocks $k$ is bounded by the smaller of the two counts ($zero \le one$), we precompute the possible ways to partition the "gaps" (the ones).

In the main loop, we iterate through every possible number of zero-blocks $k$, and for each $k$, we check how many ways we can fit the ones around them:
- $k-1$ blocks: only in the gaps between zeros
- $k$ blocks: in gaps + one end (left or right)
- $k+1$ blocks: in gaps + both ends

For that we can either calculate and store them in arrays or compute on-the-go in a sliding window style.

**Optimizations**

- Start the main loop from the known lower bound: `if k*limit < n`, you cannot create any split, so we start from $\lceil \frac{min(zero,one)}{limit} \rceil$
- Computing the number of ways to partition in a sliding window style removes the need of auxiliary arrays, only needing 3 extra variables
- The `total = (total + flag*term + MOD*MOD) % MOD` is a concise way to fix the annoying [negative modulo problem](https://torstencurdt.com/tech/posts/modulo-of-negative-numbers/). Instead of repeated modulo operation, you just have to make sure your value is positive by adding a weight that is divisible by `MOD`, such as `MOD*MOD`

**Extra optimizations you can use**

I implemented some of these [here](https://leetcode.com/problems/find-all-possible-stable-binary-arrays-ii/submissions/1942551338)
- Enforcing that $zero <= one$ reduces the size of the main loop
- Early return for when $limit = 1$, since there is a very reduced amount of ways to organize the ones and zeros with that restriction
- Early return in `splitways` for obvious bounds
- Symmetry: when $one = zero$, we can skip one of the two calls to `splitways` in the main loop, halving the computation time

**Complexity**

- Time complexity for the optimized version:
  - Exact formula is $\sum_{k=1}^{zero} \left( \lceil \frac{zero-k}{limit} \rceil \right) + \sum_{k=1}^{zero+1} \left( \lceil \frac{one-k}{limit} \rceil \right)$
  - Can be simplified to $\frac{n^2}{\text{limit}}$ where $n = min(zero,one)$
  - Precomputation is $O(n + log(mod))$
  - Worst case is when $limit = 2$ and $zero+1=one$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space comlexity here, e.g. $$O(n)$$ -->

**Extra solution: O(1) space**

We can also compute combinatorials on-the-fly. $O(n³/limit)$ time, 44 lines of code, still branchless.
Submission: [156 ms](https://leetcode.com/problems/find-all-possible-stable-binary-arrays-ii/submissions/1944347786)

**Python**

With cache: [32 ms](https://leetcode.com/problems/find-all-possible-stable-binary-arrays-ii/submissions/1944412138). Without: [47 ms](https://leetcode.com/problems/find-all-possible-stable-binary-arrays-ii/submissions/1943465711)

**Python in 2-lines**

_Explanation source: [original post](https://leetcode.com/problems/find-all-possible-stable-binary-arrays-ii/solutions/7637596/)_

```python
MOD = 1_000_000_007
MAXN = 1000
fact = [0] * (MAXN + 1)
invfact = [0] * (MAXN + 1)

def init():
    fact[0] = 1
    for i in range(1, MAXN + 1):
        fact[i] = (fact[i - 1] * i) % MOD
    invfact[MAXN] = pow(fact[MAXN], MOD - 2, MOD)
    for i in range(MAXN, 0, -1):
        invfact[i - 1] = (invfact[i] * i) % MOD

init()

class Solution3130_FindAllPossibleStableBinaryArraysIi_Approach3:
    def numberOfStableArrays(self, zero: int, one: int, limit: int) -> int:
        zero, one = min(zero, one), max(zero, one)

        if limit == 1:
            if zero == one: return 2
            if zero + 1 == one: return 1
            return 0

        def ncr(n: int, r: int) -> int:
            return fact[n] * invfact[r] * invfact[n - r]

        @cache
        def ways(n: int, k: int) -> int:
            if n == k: return 1
            j, total, flag = 0, 0, True
            while j <= k <= n:
                term = ncr(k, j) * ncr(n - 1, k - 1)
                total = total + term if flag else total - term
                n -= limit
                j += 1
                flag = not flag
            return total

        result = 0
        start = (zero + limit - 1) // limit
        prv, cur, nxt = 0, ways(one, start), ways(one, start + 1)

        for k in range(start, zero + 1):
            result += (prv + 2 * cur + nxt) * ways(zero, k)
            prv, cur, nxt = cur, nxt, ways(one, k + 2)

        ways.cache_clear()
        return result % MOD
```
