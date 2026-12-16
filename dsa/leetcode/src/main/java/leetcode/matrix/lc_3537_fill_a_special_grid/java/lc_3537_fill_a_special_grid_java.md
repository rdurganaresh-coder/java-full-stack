<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3537 — Fill a Special Grid

### *Matrices & Grids · Array, Divide and Conquer, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3537** | 🟡 Medium | Array, Divide and Conquer, Matrix | [`Solution3537_FillASpecialGrid_Approach1.java`](./Solution3537_FillASpecialGrid_Approach1.java) · [`Solution3537_FillASpecialGrid_Approach2.java`](./Solution3537_FillASpecialGrid_Approach2.java) · [`Solution3537_FillASpecialGrid_Approach3.java`](./Solution3537_FillASpecialGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/fill-a-special-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a non-negative integer `n` representing a `2^n x 2^n` grid. You must fill the grid with integers from 0 to `2^2n - 1` to make it **special**. A grid is **special** if it satisfies **all** the following conditions:

  * All numbers in the top-right quadrant are smaller than those in the bottom-right quadrant.
  * All numbers in the bottom-right quadrant are smaller than those in the bottom-left quadrant.
  * All numbers in the bottom-left quadrant are smaller than those in the top-left quadrant.
  * Each of its quadrants is also a special grid.



Return the **special** `2^n x 2^n` grid.

**Note** : Any 1x1 grid is special.

**Example 1:**

**Input:** n = 0

**Output:** [[0]]

**Explanation:**

The only number that can be placed is 0, and there is only one possible position in the grid.

**Example 2:**

**Input:** n = 1

**Output:** [[3,0],[2,1]]

**Explanation:**

The numbers in each quadrant are:

  * Top-right: 0
  * Bottom-right: 1
  * Bottom-left: 2
  * Top-left: 3



Since `0 < 1 < 2 < 3`, this satisfies the given constraints.

**Example 3:**

**Input:** n = 2

**Output:** [[15,12,3,0],[14,13,2,1],[11,8,7,4],[10,9,6,5]]

**Explanation:**

![](./images/lc_3537_fill_a_special_grid_img1.png)

The numbers in each quadrant are:

  * Top-right: 3, 0, 2, 1
  * Bottom-right: 7, 4, 6, 5
  * Bottom-left: 11, 8, 10, 9
  * Top-left: 15, 12, 14, 13
  * `max(3, 0, 2, 1) < min(7, 4, 6, 5)`
  * `max(7, 4, 6, 5) < min(11, 8, 10, 9)`
  * `max(11, 8, 10, 9) < min(15, 12, 14, 13)`



This satisfies the first three requirements. Additionally, each quadrant is also a special grid. Thus, this is a special grid.

**Constraints:**

  * `0 <= n <= 10`

---

## ☕ Java Solutions

### 💡 Approach 1: Divide and Conquer | C++, Python, Java — [`Solution3537_FillASpecialGrid_Approach1.java`](./Solution3537_FillASpecialGrid_Approach1.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
We can use a divide and conquer approach to solve. The problem requires a special grid to basically always be increasing in a spiral direction from `top-right -> bottom-right -> bottom-left -> top-left`. If we recursively solve each each quadrant while using a global counter from zero we can fill the grid will maintaining the special property. We would just need to ensure our recursive calls are in the correct order.
**Complexity**

- Time complexity: $$O(2^n * 2^n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(2^n * 2^n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/fill-a-special-grid/solutions/6712423/)_

```java
import java.util.*;

public class Solution3537_FillASpecialGrid_Approach1 {
    public int[][] specialGrid(int n) {
        int size = 1 << n;
        int[][] grid = new int[size][size];
        solve(grid, 0, 0, size);
        return grid;
    }
    private int val = 0;
    private void solve(int[][] grid, int r, int c, int size){
        if (size == 1){
            grid[r][c] = val++;
            return;
        }
        int s = size / 2;
        solve(grid, r, c + s, s); // top right
        solve(grid, r + s, c + s, s); // bottom right
        solve(grid, r + s, c, s); // bottom left
        solve(grid, r, c, s); // top left
    }
}
```

### 💡 Approach 2: Divide & Conqeur + Bit Manipulation [C++/Python/Java] — [`Solution3537_FillASpecialGrid_Approach2.java`](./Solution3537_FillASpecialGrid_Approach2.java)

#### 📝 Explanation

**🚀 Approach**

- We simply use bit manipulation or the lines

- to determine the quadrant in which the current `i`th bit lies.
- Based off of this we add the corresponding value shifted by `2 * i` bits.
---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/fill-a-special-grid/solutions/6712477/)_

```java
import java.util.*;

public class Solution3537_FillASpecialGrid_Approach2 {
    public int[][] specialGrid(int N) {
        int size = 1 << N;
        int[][] grid = new int[size][size];
        for (int i = 0; i < N; i++) {
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    int temp = (r >> i) & 1;
                    int y    = (c >> i) & 1;
                    if (temp == 0) {
                        grid[r][c] += ((y == 0 ? 3 : 0) << (2 * i));
                    } else {
                        grid[r][c] += ((y == 0 ? 2 : 1) << (2 * i));
                    }
                }
            }
        }
        return grid;
    }
}
```

### 💡 Approach 3: No Recursion or Bit Manipulation Needed! Iterative solution by solving from 1 to n, Beats 100%  — [`Solution3537_FillASpecialGrid_Approach3.java`](./Solution3537_FillASpecialGrid_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Please forget about the question description for a while and just check what given examples in description have in common.**

**I found that to fill a matrix of 2^n we must know the matrix of 2^(n-1), i.e, If n=3, we must know the anser for n=2, that is because**

**If you can see the matrix we got for n = 1 is the top right submatrix of n = 2, and the matrix we got for n = 0 is the top right submatrix of n = 0**

**Approach**

<!-- Describe your approach to solving the problem. -->
**So, My approach would be to fill matrix for n = 1 and then use it for matrix n = 2 and then use it in matrix n = 3, and then fill out the rest 3 submatrices using this submatrix**

**So, far this was in my mind, but while coding, I discovered, I need not add the change(4) for every corresponding matrix in clockwise direction, but instead add**

- change * 2 for bottom right matrix
- change * 3 for bottom left matrix
- change * 4 for top left matrix

**So, now a Slight change**

**This way, from the initial matrix only, we can add the factors to fill out the rest of the matrix in 1 loop itself**

**(To summarize, I just found multiplicating the change and adding it is better than repititive addition of change. 😅)**

**Then renitialize current matrix(mat) as initial matrix(initial)**

**And Finally, I initially was adding lim(2^k) as change, but I soon encountered an error for n=3 testcase, where we had to add 16 as change, So, to generalize I used pow(4,k-1), i.e. 4^(3-1) = 4^2 = 16, for n = 3, and this works for all the following test cases.**

**Time Complexity: O(2^(2*n)), i.e, O(4^n)**

**At each level, we copy and updating values for all cells**

For k = 1: 4 cells

For k = 2: 16 cells

....

For k = n: 2 ^ (2*n) = 4^n cells

**Space complexity: O(2^(2*n)), i.e, O(4^n)**

**The final grid of size 2^n * 2^n**

_Explanation source: [original post](https://leetcode.com/problems/fill-a-special-grid/solutions/6717093/)_

```java
import java.util.*;

public class Solution3537_FillASpecialGrid_Approach3 {
    public int[][] specialGrid(int n) {
        if (n == 0) {
            return new int[][]{{0}};
        }

        int[][] initial = {
            {3, 0},
            {2, 1}
        };
        if (n == 1) {
            return initial;
        }

        int k = 2;
        while (k < n + 1) {
            int lim = (int)Math.pow(2, k);
            int[][] mat = new int[lim][lim];

            int a = initial.length;
            int b = initial[0].length;
            int l = lim / 2;
            int change = (int)Math.pow(4, k - 1);

            for (int i = 0; i < a; i++) {
                for (int j = 0; j < b; j++) {
                    mat[i][j + l] = initial[i][j];
                    mat[i + l][j + l] = initial[i][j] + change;
                    mat[i + l][j] = initial[i][j] + 2 * change;
                    mat[i][j] = initial[i][j] + 3 * change;
                }
            }

            initial = mat;
            k += 1;
        }

        return initial;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3537_FillASpecialGrid_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3537_fill_a_special_grid/java/Solution3537_FillASpecialGrid_Approach1Test.java)
- [`Solution3537_FillASpecialGrid_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3537_fill_a_special_grid/java/Solution3537_FillASpecialGrid_Approach2Test.java)
- [`Solution3537_FillASpecialGrid_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3537_fill_a_special_grid/java/Solution3537_FillASpecialGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
