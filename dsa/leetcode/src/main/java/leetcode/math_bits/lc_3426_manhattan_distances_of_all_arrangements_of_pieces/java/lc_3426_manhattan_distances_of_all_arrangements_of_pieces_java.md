<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3426 — Manhattan Distances of All Arrangements of Pieces

### *Bit Manipulation & Math · Math, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3426** | 🔴 Hard | Math, Combinatorics | [`Solution3426_ManhattanDistancesOfAllArrangementsOfPieces.java`](./Solution3426_ManhattanDistancesOfAllArrangementsOfPieces.java) | [Open Problem](https://leetcode.com/problems/manhattan-distances-of-all-arrangements-of-pieces/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given three integers `m`, `n`, and `k`.

There is a rectangular grid of size `m × n` containing `k` identical pieces. Return the sum of Manhattan distances between every pair of pieces over all **valid arrangements** of pieces.

A **valid arrangement** is a placement of all `k` pieces on the grid with **at most** one piece per cell.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

The Manhattan Distance between two cells `(x_i, y_i)` and `(x_j, y_j)` is `|x_i - x_j| + |y_i - y_j|`.

**Example 1:**

**Input:** m = 2, n = 2, k = 2

**Output:** 8

**Explanation:**

The valid arrangements of pieces on the board are:

![](./images/lc_3426_manhattan_distances_of_all_arrangements_of_pieces_img1.png)![](./images/lc_3426_manhattan_distances_of_all_arrangements_of_pieces_img2.png)

  * In the first 4 arrangements, the Manhattan distance between the two pieces is 1.
  * In the last 2 arrangements, the Manhattan distance between the two pieces is 2.



Thus, the total Manhattan distance across all valid arrangements is `1 + 1 + 1 + 1 + 2 + 2 = 8`.

**Example 2:**

**Input:** m = 1, n = 4, k = 3

**Output:** 20

**Explanation:**

The valid arrangements of pieces on the board are:

![](./images/lc_3426_manhattan_distances_of_all_arrangements_of_pieces_img3.png)

  * The first and last arrangements have a total Manhattan distance of `1 + 1 + 2 = 4`.
  * The middle two arrangements have a total Manhattan distance of `1 + 2 + 3 = 6`.



The total Manhattan distance between all pairs of pieces across all arrangements is `4 + 6 + 6 + 4 = 20`.

**Constraints:**

  * `1 <= m, n <= 10^5`
  * `2 <= m * n <= 10^5`
  * `2 <= k <= m * n`

---

## ☕ Java Solutions

### 💡 Approach 1: [Java/C++/Python] Combinations, O(m + n) — [`Solution3426_ManhattanDistancesOfAllArrangementsOfPieces.java`](./Solution3426_ManhattanDistancesOfAllArrangementsOfPieces.java)

#### 📝 Explanation

**Explanation**

Consider the contribution of distance from two different rows:

If the distance of rows is `d = 1`,
there are `m - 1` combination: (0,1),(1,2) ...
If the distance of rows is `d = 2`,
there are `m - 2` combination: (0,2),(1,3) ...
For distance `d`, there are `m - d` combinations.

For each combination of `(xi, xj)` above,
the `yi` has `n` options,
`yj` has `n` options,
the rest of points has `comb(m - n - 2, k - 2)` combinations.

Same process for contribution from two different cols.

**Complexity**

Time `O(m + n + k)`
Space `O(1)`
<br>

_Explanation source: [original post](https://leetcode.com/problems/manhattan-distances-of-all-arrangements-of-pieces/solutions/6299217/)_

```java
import java.util.*;

public class Solution3426_ManhattanDistancesOfAllArrangementsOfPieces {
    private long comb(long a, long b, long mod) {
            if (b > a) return 0;
            long numer = 1, denom = 1;
            for (long i = 0; i < b; ++i) {
                numer = numer * (a - i) % mod;
                denom = denom * (i + 1) % mod;
            }
            // Fermat's Little Theorem
            long denom_inv = 1;
            long exp = mod - 2;
            while (exp > 0) {
                if (exp % 2 > 0) {
                    denom_inv = denom_inv * denom % mod;
                }
                denom = denom * denom % mod;
                exp /= 2;
            }
            return numer * denom_inv % mod;
        }
    
        public int distanceSum(int m, int n, int k) {
            long res = 0, mod = 1000000007;
            long base = comb(m * n - 2, k - 2, mod);
            for (int d = 1; d < n; ++d) {
                res = (res + 1L * d * (n - d) % mod * m % mod * m % mod) % mod;
            }
            for (int d = 1; d < m; ++d) {
                res = (res + 1L * d * (m - d) % mod * n % mod * n % mod) % mod;
            }
            return (int)(res * base % mod);
        }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3426_ManhattanDistancesOfAllArrangementsOfPiecesTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3426_manhattan_distances_of_all_arrangements_of_pieces/java/Solution3426_ManhattanDistancesOfAllArrangementsOfPiecesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
