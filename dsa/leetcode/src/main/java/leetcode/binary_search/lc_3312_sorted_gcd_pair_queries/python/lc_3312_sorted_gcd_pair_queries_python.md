[← Back to Binary Search](../../README.md)

# 🧩 #3312 — Sorted GCD Pair Queries (Python)

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and an integer array `queries`.

Let `gcdPairs` denote an array obtained by calculating the GCD of all possible pairs `(nums[i], nums[j])`, where `0 <= i < j < n`, and then sorting these values in **ascending** order.

For each query `queries[i]`, you need to find the element at index `queries[i]` in `gcdPairs`.

Return an integer array `answer`, where `answer[i]` is the value at `gcdPairs[queries[i]]` for each query.

The term `gcd(a, b)` denotes the **greatest common divisor** of `a` and `b`.

**Example 1:**

**Input:** nums = [2,3,4], queries = [0,2,2]

**Output:** [1,2,2]

**Explanation:**

`gcdPairs = [gcd(nums[0], nums[1]), gcd(nums[0], nums[2]), gcd(nums[1], nums[2])] = [1, 2, 1]`.

After sorting in ascending order, `gcdPairs = [1, 1, 2]`.

So, the answer is `[gcdPairs[queries[0]], gcdPairs[queries[1]], gcdPairs[queries[2]]] = [1, 2, 2]`.

**Example 2:**

**Input:** nums = [4,4,2,1], queries = [5,3,1,0]

**Output:** [4,2,1,1]

**Explanation:**

`gcdPairs` sorted in ascending order is `[1, 1, 1, 2, 2, 4]`.

**Example 3:**

**Input:** nums = [2,2], queries = [0,0]

**Output:** [2,2]

**Explanation:**

`gcdPairs = [2]`.

**Constraints:**

  * `2 <= n == nums.length <= 10^5`
  * `1 <= nums[i] <= 5 * 10^4`
  * `1 <= queries.length <= 10^5`
  * `0 <= queries[i] < n * (n - 1) / 2`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3312_SortedGcdPairQueries_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3312_sorted_gcd_pair_queries/Solution3312_SortedGcdPairQueries_Approach1_test.py) · [`Solution3312_SortedGcdPairQueries_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3312_sorted_gcd_pair_queries/Solution3312_SortedGcdPairQueries_Approach2_test.py) · [`Solution3312_SortedGcdPairQueries_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3312_sorted_gcd_pair_queries/Solution3312_SortedGcdPairQueries_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3312_SortedGcdPairQueries_Approach1.py`](./Solution3312_SortedGcdPairQueries_Approach1.py)

```python
class Solution3312_SortedGcdPairQueries_Approach1:
    def gcdValues(self, nums: List[int], queries: List[int]) -> List[int]:
        m = max(nums)
        cnt = [0] * (m + 1)
        for num in nums:
            cnt[num] += 1
        for i in range(1, m + 1):
            for j in range(i * 2, m + 1, i):
                cnt[i] += cnt[j]
        for i in range(1, m + 1):
            cnt[i] = cnt[i] * (cnt[i] - 1) // 2
        for i in range(m, 0, -1):
            for j in range(i * 2, m + 1, i):
                cnt[i] -= cnt[j]
        for i in range(1, m + 1):
            cnt[i] += cnt[i - 1]
        ans = []
        for q in queries:
            q += 1
            pos = bisect_left(cnt, q)
            ans.append(pos)
        return ans
```

### 🐍 Python 2: Simple Explanation | Compute GCD Counts | Inclusion-Exclusion | PrefixSum | Binary Search — [`Solution3312_SortedGcdPairQueries_Approach2.py`](./Solution3312_SortedGcdPairQueries_Approach2.py)

#### 📝 Explanation

---
**Intuition**

The constraints are too large to enumerate all $O(n^2)$ pairs.

However, the maximum possible value of $nums[i]$ is small enough to work with directly.

- So, instead of $enumating$ every pair, we can utilize the $frequency$ of each value.

- This will allow us to $count$ the number of $pairs$ based on their values rather than their indices.

---

Let's use this $array$ as an example:

$$
\begin{aligned}
A=[9,2,3,4,5,6,4,8,8,6].
\end{aligned}
$$

First, we convert this into a $frequency~array$.

<div align=center>

</div>

---

**Frequency of Multiples**

Here's a clever trick:

- We find the $multiples$ of every array $value$.
> Represented by the index $i$ of the Frequency array.
- Then, we add up its $corresponding~frequencies$.

---

<div align=center>

</div>

---

**Number of Pairs**

Using $mFreq$ array, we can $count$ the number of possible $pairs$ whose $GCD$ is at least $i$:

> Since every element is divisible by $i$, every pair formed from them is guaranteed to have a $GCD$ of at least $i$.

Using $combinatorics$, the $total$ number of possible $pairs$ is simply:

$$
\begin{aligned}
pairs=\frac{n(n-1)}{2}
\end{aligned}
$$

> where $n$ is the number of elements divisible by $i$.

---
However, the computed number of $pairs$ may be $larger$ than the actual count:

- Some of these pairs may have a $GCD$ greater than $i$.
- Since they are also divisible by $i$, they are $included$ in this count as well.

---

**Actual GCD Count | Inclusion-Exclusion**

To obtain or $include$ only the $pairs$ whose $GCD$ is exactly $i$:
- We $exclude$ the $overlapping~pairs$ contributed by the multiples of $i$.

<div align=center>

</div>

---

**Binary Search on Prefix Sum**

For the last step, we convert the $GCD$ array into a $prefix~sum$:

<div align=center>

</div>

The $prefix~sum$ tells us how many pairs have a $GCD$ less than or equal to each value.

Finally, for each $query$, we use a lower-bound $binary~search$ on the $prefix~sum$ array to find the corresponding $GCD$ value.

---
**Code with Explicit Arrays | Easy to Follow**

---
**Time Complexity:** $O(N + M \log M + Q \log M)$
**Space Complexity:** $O(M+Q)$

**⇧⇧ UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/sorted-gcd-pair-queries/solutions/8402129/)_

```python
class Solution3312_SortedGcdPairQueries_Approach2:
    def gcdValues(self, A: list[int], queries: list[int]) -> list[int]:
        mx = max(A)
        freq = [0] * (mx + 1)
        for a in A: 
            freq[a] += 1

        GCD = [0] * (mx + 1)

        for i in range(mx, 0, -1):
            sm = sum(freq[i::i])
            GCD[i] = sm * (sm - 1) // 2 - sum(GCD[i::i])

        GCD = list(accumulate(GCD))

        return [bisect.bisect_right(GCD, q) for q in queries]
```

### 🐍 Python 3: solution using divisor sieve + Inclusion-Exclusion + prefix sum + binary search | video solution avl — [`Solution3312_SortedGcdPairQueries_Approach3.py`](./Solution3312_SortedGcdPairQueries_Approach3.py)

#### 📝 Explanation

**Intuition**

**overall algorithm (steps/approach below)**

**steps**

1. so we need to form all the pairs then finnd the gcd of those and then sort the array and answer the queries.
- but here n <= 10^5, so forming all pairs is not possible. so we have to think some other way.
2. suppose if we somehow find the number of pairs for having gcd g (g can be any number from 1 to maxValue of nums array).
-

- then lets say our query is q = 11, then we can easily tell that at that index we have gcd=2
- so now our goal is to find the number of pairs having gcd = g for every possible value of g.
3. how to find that ??
- for that first we count numbers divisible by every value

- so divCnt[g] will give us the count of numbers that are divisible by g
- now the second thing is using, divCnt[] we will try to find number of pairs having gcd=g
-

4. so now we get exact[g] = number of pairs having gcd=g. next we use prefix sum and then binary search to answer the queries.

_Explanation source: [original post](https://leetcode.com/problems/sorted-gcd-pair-queries/solutions/8402283/)_

```python
class Solution3312_SortedGcdPairQueries_Approach3:
    def gcdValues(self, nums: List[int], queries: List[int]) -> List[int]:
        maxVal = max(nums)

        # frequency of each number
        freq = [0] * (maxVal + 1)
        for x in nums:
            freq[x] += 1

        # divCnt[g] = how many numbers are divisible by g
        divCnt = [0] * (maxVal + 1)

        for g in range(1, maxVal + 1):
            for x in range(g, maxVal + 1, g):
                divCnt[g] += freq[x]

        # exact[g] = number of pairs whose gcd is exactly g
        exact = [0] * (maxVal + 1)

        for g in range(maxVal, 0, -1):

            # choose any two numbers divisible by g
            exact[g] = divCnt[g] * (divCnt[g] - 1) // 2

            # remove pairs whose gcd is a larger multiple of g
            for m in range(2 * g, maxVal + 1, g):
                exact[g] -= exact[m]

        # prefix[g] = number of pairs with gcd <= g
        prefix = [0] * (maxVal + 1)

        for g in range(1, maxVal + 1):
            prefix[g] = prefix[g - 1] + exact[g]

        ans = []

        for q in queries:
            # first gcd whose prefix > q
            g = bisect_left(prefix, q + 1, 1)
            ans.append(g)

        return ans
```
