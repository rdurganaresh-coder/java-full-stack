[← Back to Dynamic Programming](../../README.md)

# 🧩 #3129 — Find All Possible Stable Binary Arrays I (Python)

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

The two possible stable binary arrays are `[1,0]` and `[0,1]`, as both arrays have a single 0 and a single 1, and no subarray has a length greater than 2.

**Example 2:**

**Input:** zero = 1, one = 2, limit = 1

**Output:** 1

**Explanation:**

The only possible stable binary array is `[1,0,1]`.

Note that the binary arrays `[1,1,0]` and `[0,1,1]` have subarrays of length 2 with identical elements, hence, they are not stable.

**Example 3:**

**Input:** zero = 3, one = 3, limit = 2

**Output:** 14

**Explanation:**

All the possible stable binary arrays are `[0,0,1,0,1,1]`, `[0,0,1,1,0,1]`, `[0,1,0,0,1,1]`, `[0,1,0,1,0,1]`, `[0,1,0,1,1,0]`, `[0,1,1,0,0,1]`, `[0,1,1,0,1,0]`, `[1,0,0,1,0,1]`, `[1,0,0,1,1,0]`, `[1,0,1,0,0,1]`, `[1,0,1,0,1,0]`, `[1,0,1,1,0,0]`, `[1,1,0,0,1,0]`, and `[1,1,0,1,0,0]`.

**Constraints:**

  * `1 <= zero, one, limit <= 200`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach1_test.py`](../../../../../../test/python/dp/lc_3129_find_all_possible_stable_binary_arrays_i/Solution3129_FindAllPossibleStableBinaryArraysI_Approach1_test.py) · [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach2_test.py`](../../../../../../test/python/dp/lc_3129_find_all_possible_stable_binary_arrays_i/Solution3129_FindAllPossibleStableBinaryArraysI_Approach2_test.py) · [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach3_test.py`](../../../../../../test/python/dp/lc_3129_find_all_possible_stable_binary_arrays_i/Solution3129_FindAllPossibleStableBinaryArraysI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach1.py`](./Solution3129_FindAllPossibleStableBinaryArraysI_Approach1.py)

```python
class Solution3129_FindAllPossibleStableBinaryArraysI_Approach1:
    def numberOfStableArrays(self, zero: int, one: int, limit: int) -> int:
        dp = [[[0, 0] for _ in range(one + 1)] for _ in range(zero + 1)]
        mod = int(1e9 + 7)
        for i in range(min(zero, limit) + 1):
            dp[i][0][0] = 1
        for j in range(min(one, limit) + 1):
            dp[0][j][1] = 1
        for i in range(1, zero + 1):
            for j in range(1, one + 1):
                if i > limit:
                    dp[i][j][0] = (
                        dp[i - 1][j][0]
                        + dp[i - 1][j][1]
                        - dp[i - limit - 1][j][1]
                    )
                else:
                    dp[i][j][0] = dp[i - 1][j][0] + dp[i - 1][j][1]
                dp[i][j][0] = (dp[i][j][0] % mod + mod) % mod
                if j > limit:
                    dp[i][j][1] = (
                        dp[i][j - 1][1]
                        + dp[i][j - 1][0]
                        - dp[i][j - limit - 1][0]
                    )
                else:
                    dp[i][j][1] = dp[i][j - 1][1] + dp[i][j - 1][0]
                dp[i][j][1] = (dp[i][j][1] % mod + mod) % mod
        return (dp[zero][one][0] + dp[zero][one][1]) % mod
```

### 🐍 Python 2: Combinatorics: Stars & Bars + Inclusion-Exclusion | Beats 100% | Detailed Breakdown — [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach2.py`](./Solution3129_FindAllPossibleStableBinaryArraysI_Approach2.py)

#### 📝 Explanation

**Intuition**

To form a valid binary array, we can group consecutive identical elements (0s and 1s) into distinct "blocks." The problem translates to finding the number of ways to arrange these blocks such that no block has a length strictly greater than `limit`.

If we divide the 0s into exactly $k$ blocks, the 1s must be divided into $k-1$, $k$, or $k+1$ blocks so they can perfectly alternate.By calculating the number of ways to distribute $N$ identical items into $K$ blocks of size at most $L$, we can simply iterate over all possible numbers of 0-blocks and sum up the valid alternating combinations.

---

**Approach**

1. **The Concept of "Blocks"**
To guarantee that the binary array is perfectly stable, we can group consecutive 0s and 1s into "blocks." For example, the array `[0, 0, 1, 0, 1, 1]` can be viewed as alternating blocks: `(0,0)`, `(1)`, `(0)`, `(1,1)`.
    - Because adjacent blocks must be of different types, 0-blocks and 1-blocks must strictly alternate.
    - If we have exactly $k$ blocks of 0s, the array can only be valid if the number of 1-blocks is $k-1$, $k$, or $k+1$. Any other number of 1-blocks would force two blocks of the same type to sit next to each other, merging them and breaking our count.

2. **Counting Ways to Form Blocks (Stars and Bars + Inclusion-Exclusion)**
We need a helper function, $F(N, K, L)$, which calculates the number of ways to distribute $N$ identical items (like our 0s or 1s) into exactly $K$ blocks, where every block has at least $1$ item and at most $L$ items (the `limit`).
    - Without the limit: By the classic Stars and Bars theorem, the number of ways to divide $N$ items into $K$ non-empty buckets is $\binom{N - 1}{K - 1}$.
    - With the limit (Inclusion-Exclusion): We must subtract the invalid configurations where one or more blocks have more than $L$ items (i.e., at least $L + 1$ items).
        - We choose $j$ blocks to intentionally overfill: $\binom{K}{j}$ ways.
        - We place $L$ items into each of those $j$ blocks to guarantee they overfill once we add the mandatory 1 item per block. We've now used $j \times L$ items.
        - We distribute the remaining $N - j \cdot L$ items into the $K$ buckets: $\binom{N - j \cdot L - 1}{K - 1}$ ways.
        - By the Principle of Inclusion-Exclusion, we alternate adding and subtracting these configurations based on the number of overfilled blocks ($j$):
        $$F(N, K, L) = \sum_{j=0}^{\lfloor (N-K)/L \rfloor} (-1)^j \binom{K}{j} \binom{N - j \cdot L - 1}{K - 1}$$

3. **Precomputing Combinatorics for Speed**
Because we need to calculate combinations $\binom{n}{k}$ many times inside a loop, calculating them on the fly would be too slow.
    - We precompute an array of `fact` (factorials) up to the maximum possible length of the array (`zero + one`).
    - We use Fermat's Little Theorem and modular exponentiation to compute the modulo inverse of the largest factorial, then work backwards to populate an invFact array.
    - This setup allows our $C(n, k)$ function to return combinations in $O(1)$ time using the formula: $\text{fact}[n] \times \text{invFact}[k] \times \text{invFact}[n - k] \pmod M$.

4. **Interleaving the Blocks**
Finally, we iterate through the possible number of 0-blocks, $k$, from $1$ up to `zero`. For each valid $k$, we calculate the number of ways to form those 0-blocks: $fz = F(\text{zero}, k, \text{limit})$. If $fz > 0$, we find the valid ways to interleave the 1-blocks:
    - $k-1$ blocks of 1s: The array strictly starts and ends with a 0-block (e.g., `0 1 0 1 0`). Ways = $F(\text{one}, k-1, \text{limit})$.
    - $k$ blocks of 1s: The array can start with a 0 and end with a 1 (`0 1 0 1`), OR start with a 1 and end with a 0 (`1 0 1 0`). Because there are two distinct valid alternating patterns, we multiply this count by 2. Ways = $2 \times F(\text{one}, k, \text{limit})$.
    - $k+1$ blocks of 1s: The array strictly starts and ends with a 1-block (e.g., `1 0 1 0 1`). Ways = $F(\text{one}, k+1, \text{limit})$.

We add these valid 1-block configurations together, multiply by $fz$, and add the result to our total running sum, taking modulo $10^9 + 7$ at each addition step to prevent overflow.

---

**Walkthrough: Example 2**

**Inputs:** `zero = 1`, `one = 2`, `limit = 1`
**Expected Output:** `1` (The only valid array is `[1, 0, 1]`)

---

**Step 1: Determine the number of 0-blocks (`k`)**

We iterate `k` (the number of 0-blocks) from 1 up to `min(zero, one + 1)`.
* Here, `min(1, 2 + 1)` is 1.
* So, our loop only runs for **`k = 1`**. This means all valid arrays in this example *must* contain exactly one block of 0s.

**Step 2: Calculate ways to form the 0-blocks**

We need to distribute our 1 zero into 1 block, with a max size of 1.
Using our helper function: **`fz = F(1, 1, 1)`**

* Max overfilled blocks: $j_{max} = \lfloor (1 - 1) / 1 \rfloor = 0$.
* Since `j` can only be 0, we plug it into the Inclusion-Exclusion formula:
  $$(-1)^0 \binom{1}{0} \binom{1 - 0 - 1}{1 - 1} = 1 \times 1 \times \binom{0}{0} = 1$$
* **Result:** `fz = 1`. (There is exactly 1 way to make a single block of zeros: `[0]`).

**Step 3: Calculate ways to form the 1-blocks**

Since `k = 1`, the 1s can theoretically be distributed into `k - 1` (0 blocks), `k` (1 block), or `k + 1` (2 blocks). We calculate the possibilities for all three:

**1. Distributing two 1s into 0 blocks:** `fOne[0] = F(2, 0, 1)`
* It is impossible to distribute 2 items into 0 blocks.
* **Result:** 0.

**2. Distributing two 1s into 1 block:** `fOne[1] = F(2, 1, 1)`
* Max overfilled blocks: $j_{max} = \lfloor (2 - 1) / 1 \rfloor = 1$.
* For `j = 0`: $1 \times \binom{1}{0} \binom{2 - 0 - 1}{0} = 1$
* For `j = 1`: $(-1)^1 \binom{1}{1} \binom{2 - 1 - 1}{0} = -1$
* Sum = 1 - 1 = 0.
* **Result:** 0. (Makes perfect sense: you cannot put two 1s in a single block because the `limit` is 1).

**3. Distributing two 1s into 2 blocks:** `fOne[2] = F(2, 2, 1)`
* Max overfilled blocks: $j_{max} = \lfloor (2 - 2) / 1 \rfloor = 0$.
* For `j = 0`: $1 \times \binom{2}{0} \binom{2 - 0 - 1}{2 - 1} = 1 \times 1 \times \binom{1}{1} = 1$
* **Result:** 1. (There is exactly 1 way to split two 1s into two blocks of size 1: `[1]` and `[1]`).

**Step 4: Interleave the blocks**

Now we combine the results for `k = 1` using our interleaving formula:
$$\text{Total} = fz \times \Big[ fOne[0] + 2 \times fOne[1] + fOne[2] \Big]$$

Let's plug in our numbers:
$$\text{Total} = 1 \times \Big[ 0 + 2(0) + 1 \Big] = 1$$

**Conclusion**

The math outputs exactly **1**, which perfectly matches the example's output!
* `fOne[0]` represents starting and ending with 0s (Impossible here).
* `fOne[1]` represents alternating starting with 0 or 1 (Impossible because we can't fit both 1s into a single block).
* `fOne[2]` represents starting and ending with 1s (Valid: `[1]` `[0]` `[1]`).

---

**Complexity**

- Time complexity:  $O(N + \frac{N^2}{L})$
Let $N = \max(\text{zero}, \text{one})$ and $L = \text{limit}$. Precomputing the factorials takes $O(N)$ time. The inner loop of our $F$ function runs $\approx \frac{N}{L}$ times, and we call it for $K$ from $1$ to $N$. Summing this arithmetic progression gives $O(\frac{N^2}{L})$. Given the constraints ($N \le 200$), this operates well within the time limit.

- Space complexity: $O(N)$
We use arrays of size up to $\text{zero} + \text{one}$ to store the factorials and inverse factorials, taking linear space.

---

**Result**

---

_Explanation source: [original post](https://leetcode.com/problems/find-all-possible-stable-binary-arrays-i/solutions/7635882/)_

```python
class Solution3129_FindAllPossibleStableBinaryArraysI_Approach2:
    def numberOfStableArrays(self, zero: int, one: int, limit: int) -> int:
        MOD = 1000000007
        maxN = zero + one

        fact = [0] * (maxN + 1)
        invFact = [0] * (maxN + 1)

        fact[0] = 1
        invFact[0] = 1
        for i in range(1, maxN + 1):
            fact[i] = (fact[i - 1] * i) % MOD

        invFact[maxN] = pow(fact[maxN], MOD - 2, MOD)
        for i in range(maxN - 1, 0, -1):
            invFact[i] = (invFact[i + 1] * (i + 1)) % MOD

        def C(n, k):
            if k < 0 or k > n:
                return 0
            return fact[n] * invFact[k] % MOD * invFact[n - k] % MOD

        def F(N, K, L):
            if K <= 0 or K > N:
                return 0
            ans = 0
            maxJ = (N - K) // L
            for j in range(maxJ + 1):
                term = C(K, j) * C(N - j * L - 1, K - 1) % MOD
                if j & 1:
                    ans = (ans - term + MOD) % MOD
                else:
                    ans = (ans + term) % MOD
            return ans

        maxK = min(zero, one + 1)
        fOne = [0] * (maxK + 2)
        for k in range(1, maxK + 2):
            fOne[k] = F(one, k, limit)

        ans = 0
        for k in range(1, maxK + 1):
            fz = F(zero, k, limit)
            if fz == 0:
                continue
            fo = (fOne[k - 1] + 2 * fOne[k] + fOne[k + 1]) % MOD
            ans = (ans + fz * fo) % MOD

        return ans
```

### 🐍 Python 3: 🔥 Naruto BEATS 100% VIDEO SEE IT IN ACTION 🔥 — [`Solution3129_FindAllPossibleStableBinaryArraysI_Approach3.py`](./Solution3129_FindAllPossibleStableBinaryArraysI_Approach3.py)

#### 📝 Explanation

<!-- Site -->
> [Tap the image to SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/3129-find-all-possible-stable-binary-arrays-i) 👇🔗

[](https://code-crusaders-leetcode.vercel.app/potd/3129-find-all-possible-stable-binary-arrays-i)

- [potd/3129-find-all-possible-stable-binary-arrays-i](http://code-crusaders-leetcode.vercel.app/potd/3129-find-all-possible-stable-binary-arrays-i) 👈🔗

---

---

**🍥 [Naruto Analogy](https://youtu.be/LicRVlhCz2c?t=9)**

> Skip if not interested!

**Shadow Clone Formation 🌀**

<details>
<summary> 👈 Tap to open </summary>

<br>

During a training exercise, **Naruto** creates formations of **shadow clones**.

But **Kakashi** gives a rule:

> No more than **limit clones of the same type in a row**.

Example rule:

Valid formations:

Invalid:

Naruto builds formations **step by step**.

Track:

If a formation creates **limit+1 clones**, Kakashi removes it.

That is exactly what DP does:

</details>

---

**[What Are We Actually Doing?](https://youtu.be/LicRVlhCz2c?t=71)**

>Tap the title to understand quickly 👆

We build binary arrays with:

Rule

Example

Valid

Invalid

Goal

---

**[Key Insight](https://youtu.be/LicRVlhCz2c?t=127)**

While building we track:

State

---

**[Pattern](https://youtu.be/LicRVlhCz2c?t=127)**

| Signal | Technique |
|---|---|
count sequences | DP
consecutive constraint | track last digit
limit on runs | subtract overflow
large answer | modulo

Pattern → **3-D Dynamic Programming**

---

**[Example + DP Idea](https://youtu.be/LicRVlhCz2c?t=277)**

**[SEE IT IN ACTION](http://code-crusaders-leetcode.vercel.app/potd/3129-find-all-possible-stable-binary-arrays-i)**

Input

| Array | Valid | Reason |
|---|---|---|
101 | ✅ | no run >1
110 | ❌ | two 1s
011 | ❌ | two 1s

---

**[Code](https://youtu.be/LicRVlhCz2c?t=394)**

>Tap the title to understand quickly 👆

---

**[Complexity](https://youtu.be/LicRVlhCz2c?t=459)**

| Metric | Value        |
| ------ | ------------ |
| Time   | **O(z × o)** |
| Space  | **O(z × o)** |

---

**[Recap](https://youtu.be/LicRVlhCz2c?t=1)**

Core pattern:

Pattern name:

---

| ------------------------------------------------------------------------------------------------------------------ |
|  |

_Explanation source: [original post](https://leetcode.com/problems/find-all-possible-stable-binary-arrays-i/solutions/7636118/)_

```python
class Solution3129_FindAllPossibleStableBinaryArraysI_Approach3:
    def numberOfStableArrays(self, zero: int, one: int, limit: int) -> int:
        MOD = 10**9 + 7
        dp = [[[0,0] for _ in range(one+1)] for _ in range(zero+1)]

        for i in range(1, min(zero,limit)+1):
            dp[i][0][0] = 1
        for j in range(1, min(one,limit)+1):
            dp[0][j][1] = 1

        for i in range(1, zero+1):
            for j in range(1, one+1):
                over0 = dp[i-limit-1][j][1] if i-limit >= 1 else 0
                over1 = dp[i][j-limit-1][0] if j-limit >= 1 else 0

                dp[i][j][0] = (dp[i-1][j][0] + dp[i-1][j][1] - over0) % MOD
                dp[i][j][1] = (dp[i][j-1][0] + dp[i][j-1][1] - over1) % MOD

        return (dp[zero][one][0] + dp[zero][one][1]) % MOD
```
