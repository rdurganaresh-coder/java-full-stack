[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2438 — Range Product Queries of Powers (Python)

## 📖 Problem Statement

Given a positive integer `n`, there exists a **0-indexed** array called `powers`, composed of the **minimum** number of powers of `2` that sum to `n`. The array is sorted in **non-decreasing** order, and there is **only one** way to form the array.

You are also given a **0-indexed** 2D integer array `queries`, where `queries[i] = [left_i, right_i]`. Each `queries[i]` represents a query where you have to find the product of all `powers[j]` with `left_i <= j <= right_i`.

Return _an array_`answers` _, equal in length to_`queries` _, where_`answers[i]`_is the answer to the_`i^th` _query_. Since the answer to the `i^th` query may be too large, each `answers[i]` should be returned **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 15, queries = [[0,1],[2,2],[0,3]]
    **Output:** [2,4,64]
    **Explanation:**
    For n = 15, powers = [1,2,4,8]. It can be shown that powers cannot be a smaller size.
    Answer to 1st query: powers[0] * powers[1] = 1 * 2 = 2.
    Answer to 2nd query: powers[2] = 4.
    Answer to 3rd query: powers[0] * powers[1] * powers[2] * powers[3] = 1 * 2 * 4 * 8 = 64.
    Each answer modulo 10^9 + 7 yields the same answer, so [2,4,64] is returned.
    

**Example 2:**
    
    
    **Input:** n = 2, queries = [[0,0]]
    **Output:** [2]
    **Explanation:**
    For n = 2, powers = [2].
    The answer to the only query is powers[0] = 2. The answer modulo 10^9 + 7 is the same, so [2] is returned.
    

**Constraints:**

  * `1 <= n <= 10^9`
  * `1 <= queries.length <= 10^5`
  * `0 <= start_i <= end_i < powers.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2438_RangeProductQueriesOfPowers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2438_range_product_queries_of_powers/Solution2438_RangeProductQueriesOfPowers_Approach1_test.py) · [`Solution2438_RangeProductQueriesOfPowers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2438_range_product_queries_of_powers/Solution2438_RangeProductQueriesOfPowers_Approach2_test.py) · [`Solution2438_RangeProductQueriesOfPowers_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2438_range_product_queries_of_powers/Solution2438_RangeProductQueriesOfPowers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2438_RangeProductQueriesOfPowers_Approach1.py`](./Solution2438_RangeProductQueriesOfPowers_Approach1.py)

```python
class Solution2438_RangeProductQueriesOfPowers_Approach1:
    def productQueries(self, n: int, queries: List[List[int]]) -> List[int]:
        mod = 10**9 + 7

        bins, rep = [], 1
        while n > 0:
            if n % 2 == 1:
                bins.append(rep)
            n //= 2
            rep *= 2

        ans = []
        for left, right in queries:
            cur = 1
            for i in range(left, right + 1):
                cur = cur * bins[i] % mod
            ans.append(cur)
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2438_RangeProductQueriesOfPowers_Approach2.py`](./Solution2438_RangeProductQueriesOfPowers_Approach2.py)

```python
class Solution2438_RangeProductQueriesOfPowers_Approach2:
    def productQueries(self, n: int, queries: List[List[int]]) -> List[int]:
        mod = 10**9 + 7

        bins, rep = [], 1
        while n > 0:
            if n % 2 == 1:
                bins.append(rep)
            n //= 2
            rep *= 2

        m = len(bins)
        results = [[0] * m for _ in range(m)]
        for i in range(m):
            cur = 1
            for j in range(i, m):
                cur = cur * bins[j] % mod
                results[i][j] = cur

        ans = []
        for left, right in queries:
            ans.append(results[left][right])
        return ans
```

### 🐍 Python 3: Range Product Queries of Powers || Create a Lookup table || with Full Explanation — [`Solution2438_RangeProductQueriesOfPowers_Approach3.py`](./Solution2438_RangeProductQueriesOfPowers_Approach3.py)

#### 📝 Explanation

Instead of computing the product of each query (which can be very expensive), we can instead create a look-up table matrix for constant time access:

---

**Explanation:**

- first, we extract Powers of $2$ of the number using bit manipulation :

  - Performing a $\text{BITWISE AND}$ to $num$ and its two's complement $(-num)$ will extract the LOWEST SET BIT:

- then, build $Product~Table$ by creating a 2D table where $\text{table[i][j]}$ stores the product of elements from index $i$ to $j$.

---
$In~the~Product~Table:$
- Fill Diagonal: Each element on the diagonal is just the power itself.
- Fill Upper Triangle: Use previous results to compute products efficiently.

$$
\begin{aligned}
\text{table[row][col]} = \text{table[row][col-1]} \times \text{powers[col]} % (10^9 + 7)
\end{aligned}
$$

---
- Finally, Answer Queries:

  -  For each query $\text{[p, q]}$, return $\text{table[p][q]}$.

---
**EXAMPLE 1**

$$\text{Original number}: 15 = 00001111₂ $$

---
$\text{1: Extract Powers of 2}$

**Powers of 2 extracted:**

---

$\text{2: Build Product Table}$

<div align=center>

$$
\begin{aligned}
\text{table[row][col]} = \text{table[row][col-1]} \times \text{powers[col]} % (10^9 + 7)
\end{aligned}
$$

|  | $0$ | $1$ | $2$ | $3$  |
| :---: | - | - | - | -- |
| $0$   | 1 | 2 | 8 | 64 |
| $1$   | — | 2 | 8 | 64 |
| $2$   | — | — | 4 | 32 |
| $3$   | — | — | — | 8  |

</div>

$\text{3: Answer Queries}$

---
* Time complexity: $O(k^2 + q)$.
* Space complexity: $O(k^2)$.

_Explanation source: [original post](https://leetcode.com/problems/range-product-queries-of-powers/solutions/7066090/)_

```python
class Solution2438_RangeProductQueriesOfPowers_Approach3:
    def productQueries(self, num: int, queries: List[List[int]]) -> List[int]:
        powers = []
        while num:
            lowBit = num & -num
            powers.append(lowBit)
            num ^= lowBit

        size = len(powers)
        table = [[0] * size for _ in range(size)]
        for row, val in enumerate(powers):
            table[row][row] = val
            for col in range(row + 1, size):
                table[row][col] = (
                    table[row][col - 1] * powers[col] % (10**9 + 7)
                )

        return [table[p][q] for p, q in queries]
```
