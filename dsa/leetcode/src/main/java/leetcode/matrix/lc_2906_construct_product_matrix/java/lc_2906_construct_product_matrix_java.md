<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2906 — Construct Product Matrix

### *Matrices & Grids · Array, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2906** | 🟡 Medium | Array, Matrix, Prefix Sum | [`Solution2906_ConstructProductMatrix_Approach1.java`](./Solution2906_ConstructProductMatrix_Approach1.java) · [`Solution2906_ConstructProductMatrix_Approach2.java`](./Solution2906_ConstructProductMatrix_Approach2.java) · [`Solution2906_ConstructProductMatrix_Approach3.java`](./Solution2906_ConstructProductMatrix_Approach3.java) | [Open Problem](https://leetcode.com/problems/construct-product-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** 2D integer matrix `grid` of size `n * m`, we define a **0-indexed** 2D matrix `p` of size `n * m` as the **product** matrix of `grid` if the following condition is met:

  * Each element `p[i][j]` is calculated as the product of all elements in `grid` except for the element `grid[i][j]`. This product is then taken modulo `12345`.



Return _the product matrix of_ `grid`.

**Example 1:**
    
    
    **Input:** grid = [[1,2],[3,4]]
    **Output:** [[24,12],[8,6]]
    **Explanation:** p[0][0] = grid[0][1] * grid[1][0] * grid[1][1] = 2 * 3 * 4 = 24
    p[0][1] = grid[0][0] * grid[1][0] * grid[1][1] = 1 * 3 * 4 = 12
    p[1][0] = grid[0][0] * grid[0][1] * grid[1][1] = 1 * 2 * 4 = 8
    p[1][1] = grid[0][0] * grid[0][1] * grid[1][0] = 1 * 2 * 3 = 6
    So the answer is [[24,12],[8,6]].

**Example 2:**
    
    
    **Input:** grid = [[12345],[2],[1]]
    **Output:** [[2],[0],[0]]
    **Explanation:** p[0][0] = grid[0][1] * grid[0][2] = 2 * 1 = 2.
    p[0][1] = grid[0][0] * grid[0][2] = 12345 * 1 = 12345. 12345 % 12345 = 0. So p[0][1] = 0.
    p[0][2] = grid[0][0] * grid[0][1] = 12345 * 2 = 24690. 24690 % 12345 = 0. So p[0][2] = 0.
    So the answer is [[2],[0],[0]].

**Constraints:**

  * `1 <= n == grid.length <= 10^5`
  * `1 <= m == grid[i].length <= 10^5`
  * `2 <= n * m <= 10^5`
  * `1 <= grid[i][j] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2906_ConstructProductMatrix_Approach1.java`](./Solution2906_ConstructProductMatrix_Approach1.java)

```java
import java.util.*;

public class Solution2906_ConstructProductMatrix_Approach1 {

    public int[][] constructProductMatrix(int[][] grid) {
        final int MOD = 12345;
        int n = grid.length;
        int m = grid[0].length;
        int[][] p = new int[n][m];

        long suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                p[i][j] = (int) suffix;
                suffix = (suffix * grid[i][j]) % MOD;
            }
        }

        long prefix = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                p[i][j] = (int) (((long) p[i][j] * prefix) % MOD);
                prefix = (prefix * grid[i][j]) % MOD;
            }
        }

        return p;
    }
}
```

### 💡 Approach 2: Construct Product Matrix - Multi-Language Solution — [`Solution2906_ConstructProductMatrix_Approach2.java`](./Solution2906_ConstructProductMatrix_Approach2.java)

#### 📝 Explanation

**Intuition**

- To compute each cell’s value, we need the product of all elements except itself.
Calculating this separately for every cell would be inefficient.

- Instead, we observe that the result can be formed by multiplying:

- product of all elements before the current cell
product of all elements after the current cell

- This avoids recomputation and eliminates the need for division.

**Approach**

- Traverse the matrix from bottom-right to top-left to compute suffix products
  - Store the suffix product in the result matrix
  - Update suffix by multiplying current element (modulo applied)
- Traverse from top-left to bottom-right to compute prefix products
  - Multiply stored suffix with prefix
  - Update prefix by multiplying current element (modulo applied)
- Use modulo 12345 at each step to handle large values and prevent overflow

**Complexity**

- Time complexity: O(n×m)

- Space complexity: O(n×m)

_Explanation source: [original post](https://leetcode.com/problems/construct-product-matrix/solutions/7686196/)_

```java
import java.util.*;

// This solution was implemented with assistance from ChatGPT
public class Solution2906_ConstructProductMatrix_Approach2 {

    public int[][] constructProductMatrix(int[][] grid) {
        final int MOD = 12345;
        int n = grid.length;
        int m = grid[0].length;
        int[][] p = new int[n][m];

        long suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                p[i][j] = (int) suffix;
                suffix = (suffix * grid[i][j]) % MOD;
            }
        }

        long prefix = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                p[i][j] = (int) (((long) p[i][j] * prefix) % MOD);
                prefix = (prefix * grid[i][j]) % MOD;
            }
        }

        return p;
    }
}
```

### 💡 Approach 3: solved using prefix and suffix | Space Optimized solution O(1) without answer space | video solution — [`Solution2906_ConstructProductMatrix_Approach3.java`](./Solution2906_ConstructProductMatrix_Approach3.java)

#### 📝 Explanation

**Intuition**

**With extra space of prefix and suffix arrays**

steps:
1. product_except_self = (product of elements before) * (product of elements after)
2. so compute prefix and compute suffix
3. ans[i] = prefix[i] * suffix[i]

**Without extra space**

steps:
1. in first iteration compute all the prefix and store in ans grid
2. in 2nd iteration from last, compute the suffix
3. ans[i][j] *= suffix which is same as prefix * suffix
4.

**upvote if you get the solution**

_Explanation source: [original post](https://leetcode.com/problems/construct-product-matrix/solutions/7686213/)_

```java
import java.util.*;

public class Solution2906_ConstructProductMatrix_Approach3 {
    public int[][] constructProductMatrix(int[][] grid) {
        final int MOD = 12345;
        int n = grid.length, m = grid[0].length;

        // Flatten grid
        int N = n * m;
        int[] arr = new int[N];
        int idx = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[idx++] = grid[i][j] % MOD;
            }
        }

        // Prefix and suffix arrays
        int[] prefix = new int[N];
        int[] suffix = new int[N];

        for (int i = 0; i < N; i++) {
            prefix[i] = 1;
            suffix[i] = 1;
        }

        // Build prefix
        for (int i = 1; i < N; i++) {
            prefix[i] = (int)((1L * prefix[i - 1] * arr[i - 1]) % MOD);
        }

        // Build suffix
        for (int i = N - 2; i >= 0; i--) {
            suffix[i] = (int)((1L * suffix[i + 1] * arr[i + 1]) % MOD);
        }

        // Build result
        int[][] res = new int[n][m];
        idx = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                res[i][j] = (int)((1L * prefix[idx] * suffix[idx]) % MOD);
                idx++;
            }
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2906_ConstructProductMatrix_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2906_construct_product_matrix/java/Solution2906_ConstructProductMatrix_Approach1Test.java)
- [`Solution2906_ConstructProductMatrix_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2906_construct_product_matrix/java/Solution2906_ConstructProductMatrix_Approach2Test.java)
- [`Solution2906_ConstructProductMatrix_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_2906_construct_product_matrix/java/Solution2906_ConstructProductMatrix_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
