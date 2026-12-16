[← Back to Binary Search](../../README.md)

# 🧩 #3116 — Kth Smallest Amount With Single Denomination Combination (Python)

## 📖 Problem Statement

You are given an integer array `coins` representing coins of different denominations and an integer `k`.

You have an infinite number of coins of each denomination. However, you are **not allowed** to combine coins of different denominations.

Return the `k^th` **smallest** amount that can be made using these coins.

**Example 1:**

**Input:** coins = [3,6,9], k = 3

**Output:** 9

**Explanation:** The given coins can make the following amounts:  
Coin 3 produces multiples of 3: 3, 6, 9, 12, 15, etc.  
Coin 6 produces multiples of 6: 6, 12, 18, 24, etc.  
Coin 9 produces multiples of 9: 9, 18, 27, 36, etc.  
All of the coins combined produce: 3, 6, _**9**_ , 12, 15, etc.

**Example 2:**

**Input:** coins = [5,2], k = 7

**Output:** 12 

**Explanation:** The given coins can make the following amounts:  
Coin 5 produces multiples of 5: 5, 10, 15, 20, etc.  
Coin 2 produces multiples of 2: 2, 4, 6, 8, 10, 12, etc.  
All of the coins combined produce: 2, 4, 5, 6, 8, 10, _**12**_ , 14, 15, etc.

**Constraints:**

  * `1 <= coins.length <= 15`
  * `1 <= coins[i] <= 25`
  * `1 <= k <= 2 * 10^9`
  * `coins` contains pairwise distinct integers.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3116_kth_smallest_amount_with_single_denomination_combination/Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1_test.py) · [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3116_kth_smallest_amount_with_single_denomination_combination/Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2_test.py) · [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3116_kth_smallest_amount_with_single_denomination_combination/Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1.py`](./Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1.py)

```python
class Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1:
    def findKthSmallest(self, coins: List[int], k: int) -> int:
        coins.sort()
        n = len(coins)
        m = 1 << n
        left = k
        right = coins[0] * k + 1

        bit_count = [0] * m
        lcm = [0] * m

        for mask in range(1, m):
            cur_lcm = 1

            for i, coin in enumerate(coins):
                if mask >> i & 1:
                    cur_lcm = cur_lcm // gcd(cur_lcm, coin) * coin
                    bit_count[mask] += 1

            lcm[mask] = cur_lcm

        def count(x: int) -> int:
            res = 0

            for mask in range(1, m):
                if lcm[mask] <= x:
                    if bit_count[mask] & 1:
                        res += x // lcm[mask]
                    else:
                        res -= x // lcm[mask]

            return res

        while left < right:
            mid = (left + right) // 2

            if count(mid) >= k:
                right = mid
            else:
                left = mid + 1

        return left
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2.py`](./Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2.py)

```python
class Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2:
    def findKthSmallest(self, coins: List[int], k: int) -> int:
        coins.sort()
        new_coins = []
        for x in coins:
            if all(x % y for y in new_coins):
                new_coins.append(x)
        coins = new_coins

        n = len(coins)
        m = 1 << n
        lcm = [1] * m

        left = k
        right = coins[0] * k + 1

        for mask in range(1, m):
            pre_mask = mask & (mask - 1)
            i = (mask & -mask).bit_length() - 1

            tmp = lcm[pre_mask] // gcd(lcm[pre_mask], coins[i])
            if tmp <= right // coins[i]:
                lcm[mask] = tmp * coins[i]
            else:
                lcm[mask] = right + 1

        def get(x: int) -> int:
            count = 0
            for mask in range(1, m):
                if lcm[mask] > x:
                    continue
                if mask.bit_count() & 1:
                    count += x // lcm[mask]
                else:
                    count -= x // lcm[mask]

            return count

        while left < right:
            mid = (left + right) // 2
            if get(mid) >= k:
                right = mid
            else:
                left = mid + 1

        return left
```

### 🐍 Python 3: Principle of Inclusion-Exclusion | Binary Search | Subsets || Gosper's Hack — [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach3.py`](./Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach3.py)

#### 📝 Explanation

**Intuition**

We need to find the $k$th smallest possible amount.
Instead of generating the $amounts$ explicitly, we count how many $distinct$ amounts are at most $m$.

Take $coins=[2,3,5]$ and $m=30$.

{:align=center}

Adding all raw multiples gives $31$ counts.

---

**Inclusion-Exclusion**

However, some amounts appear in $multiple~groups$ and are therefore counted more than once.

For example, the subset $[2,3]$ represents the amounts divisible by both $2$ and $3$:

$$
\begin{aligned}
6,\ 12,\ 18,\ 24,\ 30
\end{aligned}
$$

These are exactly the multiples of $\operatorname{lcm}(2,3)=6$, so this $overlap$ contributes $5$ counts.

The same happens for the other pairs:

{:align=center}

So, the $pairwise$ overlaps must therefore be subtracted.

---

After $removing$ the pairwise overlaps, amounts divisible by all three denominations have been removed too many times.

>The only triplet is $[2,3,5]$, and the only amount divisible by all three denominations up to $30$ is $30$, so the three way overlap must be added back.

{:align=center}

---

**Count of Unique Amounts**

Given the counts for each $odd$-sized, and $even$-sized subsets, this gives the inclusion-exclusion pattern:
$$
\begin{aligned}
+odd - even+odd - even+odd - even\dots
\end{aligned}
$$

Hence, the total $count$ of unique achievable amounts up to a given limit $m$ is:

$$
\begin{aligned}
\boxed{count(m)=\sum odd-\sum even}
\end{aligned}
$$

---
For $coins=[2,3,5]$, and $m=30$:

$$
\begin{aligned}
count(m)
&=
\left\lfloor\frac{m}{2}\right\rfloor
+
\left\lfloor\frac{m}{3}\right\rfloor
+
\left\lfloor\frac{m}{5}\right\rfloor \\
&\quad-
\left\lfloor\frac{m}{6}\right\rfloor
-
\left\lfloor\frac{m}{10}\right\rfloor
-
\left\lfloor\frac{m}{15}\right\rfloor \\
&\quad+
\left\lfloor\frac{m}{30}\right\rfloor\\\\
&= (15+10 + 6) -(5+3+2) + (1)\\\\

&=\boxed{22}
\end{aligned}
$$

----

**Subsets**

In order to compute $count(m)$, we need $enumerate$ every nonempty subset of $coins$.

> Subset generation is a standard technique.
For beginners, please solve first Leetcode [78. Subsets.
](https://leetcode.com/problems/subsets/solutions/7056541/iterative-subset-generation-beats-100-su-4mxv)

---
**Binary Search on Answer**

The solution is the smallest $m$ satisfying

$$
\begin{aligned}
count(m)\ge k
\end{aligned}
$$

Since the condition is $monotonic$, the $binary~search$  finds the smallest valid $m$.

**Lower Bound**

The smallest possible amount is the minimum coin value $x$, so

$$
\begin{aligned}
answer\ge x
\end{aligned}
$$

**Upper Bound**

If $x$ is the minimum coin value, the first $k$ multiples of $x$ already give $k$ possible amounts:

$$
\begin{aligned}
x,\ 2x,\ 3x,\ \ldots,\ kx
\end{aligned}
$$

Therefore,

$$
\begin{aligned}
answer\le k\cdot x
\end{aligned}
$$

---
**Implementation**

---

**Reducing the Input Size**

We can sort $coins$ first, then remove any denomination that is a multiple of an earlier denomination.

For example,

$$
\begin{aligned}
coins=[2,3,4,5,6,8,10,12,15]
\end{aligned}
$$

can be reduced to:

$$
\begin{aligned}
coins=[2,3,5]
\end{aligned}
$$

because every multiple of $4$, $6$, $8$, $10$, and $12$ is already a multiple of $2$, while every multiple of $15$ is already a multiple of $3$, etc.

>This reduces the number of subsets we need to consider, improving the exponential factor from $2^n$ to $2^r$.
> In this case, from $512$ to only $8$.

---

---

**Gosper's Hack**

There are multiple ways to generate subsets.

In this case, we will utilize [Gosper's Hack](https://leetcode.com/problems/binary-watch/solutions/7585026/advanced-technique-find-the-next-bit-com-25pl/) to generate subsets of a $fixed~size$, making it convenient to separate subsets by odd and even sizes.

---
$\text{For Example:}$ Let's consider an integer with a  $bit-length$ of $6$, and $hamming~weight$ of $3$:

{:align=center}

Starting from $000111$, we can generate the $next$ valid bit $state$ directly:

$$
\begin{aligned}
000111
\rightarrow
001011
\rightarrow
001101
\rightarrow
001110
\rightarrow
010011
\rightarrow
010101
\rightarrow
010110
\rightarrow\cdots
\end{aligned}
$$

- Gosper's Hack is an elegant technique for iterating through all $combinations$ with exactly $K$ bits set.

- Each next combination is generated in $O(1)$ time using bit manipulation, without checking the intermediate bit patterns.

---

**General Pattern**

There are $3$ simple and straightforward steps for moving to the next $state$:
1. Find the rightmost $1$-bit that can be moved left into a $0$-bit.
2. Move that $1$-bit left one position.
3. Move all $1$-bits that are to the right of that bit all the way to the right.

{:align=center}

---
**Core Logic**

----

**Full Code**

Using the $bitmasks$ generated by Gosper's Hack above, each mask represents a subset of $coins$.

A $set~bit$ means the corresponding denomination belongs to the subset.

For every mask, we compute the $\textbf{LCM}$ of the selected denominations and add its contribution to $oddCount$ or $evenCount$ according to the number of set bits.

**Time Complexity:** $O(n \log n + n\cdot2^n)$
**Space Complexity:** $O(n)$

---

_Explanation source: [original post](https://leetcode.com/problems/kth-smallest-amount-with-single-denomination-combination/solutions/8473394/)_

```python
class Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach3:
    def findKthSmallest(self, coins: List[int], k: int) -> int:    
        def check(m):
            tot = 0
            for x in range(1, len(coins) + 1):
                for c in combinations(coins, x):
                    tot += m // lcm(*c) * pow(-1, x + 1)
            return tot >= k

        return bisect_left(range(k * coins[0] + 1), True, lo=1, key=check)
```
