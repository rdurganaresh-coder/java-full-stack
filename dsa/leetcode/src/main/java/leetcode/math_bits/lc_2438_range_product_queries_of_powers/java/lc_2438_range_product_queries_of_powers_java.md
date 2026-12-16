<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2438 — Range Product Queries of Powers

### *Bit Manipulation & Math · Array, Bit Manipulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2438** | 🟡 Medium | Array, Bit Manipulation, Prefix Sum | [`Solution2438_RangeProductQueriesOfPowers_Approach1.java`](./Solution2438_RangeProductQueriesOfPowers_Approach1.java) · [`Solution2438_RangeProductQueriesOfPowers_Approach2.java`](./Solution2438_RangeProductQueriesOfPowers_Approach2.java) · [`Solution2438_RangeProductQueriesOfPowers_Approach3.java`](./Solution2438_RangeProductQueriesOfPowers_Approach3.java) | [Open Problem](https://leetcode.com/problems/range-product-queries-of-powers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2438_RangeProductQueriesOfPowers_Approach1.java`](./Solution2438_RangeProductQueriesOfPowers_Approach1.java)

```java
import java.util.*;

public class Solution2438_RangeProductQueriesOfPowers_Approach1 {

    private static final int MOD = 1000000007;

    public int[] productQueries(int n, int[][] queries) {
        List<Integer> bins = new ArrayList<>();
        int rep = 1;
        while (n > 0) {
            if (n % 2 == 1) {
                bins.add(rep);
            }
            n /= 2;
            rep *= 2;
        }

        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            long cur = 1;
            int start = queries[i][0];
            int end = queries[i][1];
            for (int j = start; j <= end; j++) {
                cur = (cur * bins.get(j)) % MOD;
            }
            ans[i] = (int) cur;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2438_RangeProductQueriesOfPowers_Approach2.java`](./Solution2438_RangeProductQueriesOfPowers_Approach2.java)

```java
import java.util.*;

public class Solution2438_RangeProductQueriesOfPowers_Approach2 {

    private static final int MOD = 1000000007;

    public int[] productQueries(int n, int[][] queries) {
        List<Integer> bins = new ArrayList<>();
        int rep = 1;
        while (n > 0) {
            if (n % 2 == 1) {
                bins.add(rep);
            }
            n /= 2;
            rep *= 2;
        }

        int m = bins.size();
        int[][] results = new int[m][m];
        for (int i = 0; i < m; i++) {
            long cur = 1;
            for (int j = i; j < m; j++) {
                cur = (cur * bins.get(j)) % MOD;
                results[i][j] = (int) cur;
            }
        }

        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            ans[i] = results[queries[i][0]][queries[i][1]];
        }
        return ans;
    }
}
```

### 💡 Approach 3: Range Product Queries of Powers || Create a Lookup table || with Full Explanation — [`Solution2438_RangeProductQueriesOfPowers_Approach3.java`](./Solution2438_RangeProductQueriesOfPowers_Approach3.java)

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

```java
import java.util.*;

public class Solution2438_RangeProductQueriesOfPowers_Approach3 {
    public int[] productQueries(int n, int[][] queries) {
        final int MOD = 1000000007;
        List<Integer> powers = new ArrayList<>();
        while (n > 0) {
            int lowBit = n & -n;
            powers.add(lowBit);
            n ^= lowBit;
        }
        int size = powers.size();
        int[][] table = new int[size][size];
        for (int row = 0; row < size; row++) {
            table[row][row] = powers.get(row);
            for (int col = row + 1; col < size; col++) {
                table[row][col] = (int)((long)table[row][col - 1] * powers.get(col) % MOD);
            }
        }
        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int p = queries[i][0];
            int q = queries[i][1];
            result[i] = table[p][q];
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2438_RangeProductQueriesOfPowers_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2438_range_product_queries_of_powers/java/Solution2438_RangeProductQueriesOfPowers_Approach1Test.java)
- [`Solution2438_RangeProductQueriesOfPowers_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2438_range_product_queries_of_powers/java/Solution2438_RangeProductQueriesOfPowers_Approach2Test.java)
- [`Solution2438_RangeProductQueriesOfPowers_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2438_range_product_queries_of_powers/java/Solution2438_RangeProductQueriesOfPowers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
