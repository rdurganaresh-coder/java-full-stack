<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1260 — Shift 2D Grid

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1260** | 🟢 Easy | Array, Matrix, Simulation | [`Solution1260_Shift2dGrid_Approach1.java`](./Solution1260_Shift2dGrid_Approach1.java) · [`Solution1260_Shift2dGrid_Approach2.java`](./Solution1260_Shift2dGrid_Approach2.java) · [`Solution1260_Shift2dGrid_Approach3.java`](./Solution1260_Shift2dGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/shift-2d-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a 2D `grid` of size `m x n` and an integer `k`. You need to shift the `grid` `k` times.

In one shift operation:

  * Element at `grid[i][j]` moves to `grid[i][j + 1]`.
  * Element at `grid[i][n - 1]` moves to `grid[i + 1][0]`.
  * Element at `grid[m - 1][n - 1]` moves to `grid[0][0]`.



Return the _2D grid_ after applying shift operation `k` times.

**Example 1:**

![](./images/lc_1260_shift_2d_grid_img1.png)
    
    
    **Input:** grid = [[1,2,3],[4,5,6],[7,8,9]], k = 1
    **Output:** [[9,1,2],[3,4,5],[6,7,8]]
    

**Example 2:**

![](./images/lc_1260_shift_2d_grid_img2.png)
    
    
    **Input:** grid = [[3,8,1,9],[19,7,2,5],[4,6,11,10],[12,0,21,13]], k = 4
    **Output:** [[12,0,21,13],[3,8,1,9],[19,7,2,5],[4,6,11,10]]
    

**Example 3:**
    
    
    **Input:** grid = [[1,2,3],[4,5,6],[7,8,9]], k = 9
    **Output:** [[1,2,3],[4,5,6],[7,8,9]]
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m <= 50`
  * `1 <= n <= 50`
  * `-1000 <= grid[i][j] <= 1000`
  * `0 <= k <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Matrix to 1D Index Mapping | Video solution available — [`Solution1260_Shift2dGrid_Approach1.java`](./Solution1260_Shift2dGrid_Approach1.java)

#### 📝 Explanation

**Intuition**

**steps**

1. observation:

our final answer is same as rotating 1d array k times in right direction and then filling elements back row-wise.
2. do we need to convert 2d => 1d => rotate => refill values ??
- no, instead of doing physical rotation we will do index mapping.
3. index mapping:
-

every row has n elements and lets say we are at (i,j). so number of rows before the current row are i and each row has n elements. so total elements before current row = i*n. position in current row = j
so 1d index = i*n+j.
4. index mapping of rotating k time: (index + k) %(total elements)
- total elements = m*n. so index after rotation = (index + k)% (m * n)
5. Convertig back to 2d
- new row = (index after rotation) / n
- new col = (index after rotation) % n
6. so (i,j) element will go to (new row, new col)
-

_Explanation source: [original post](https://leetcode.com/problems/shift-2d-grid/solutions/8408304/)_

```java
import java.util.*;

public class Solution1260_Shift2dGrid_Approach1 {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;

        int total = m * n;
        k %= total;

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j < n; j++)
                row.add(0);
            ans.add(row);
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // index in 1D array (before rotation)
                int oldIndex = i * n + j;

                // index in 1D array (after rotation)
                int newIndex = (oldIndex + k) % total;

                // changing from 1D back to 2D
                int newRow = newIndex / n;
                int newCol = newIndex % n;

                ans.get(newRow).set(newCol, grid[i][j]);
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1260_Shift2dGrid_Approach2.java`](./Solution1260_Shift2dGrid_Approach2.java)

#### 📝 Explanation

---

**Approach**

I treated the entire grid as a flattened array without actually creating one.

Let:

* `m` = number of rows
* `n` = number of columns
* Total elements = `m * n`

Then I did the following:

1. Find the total number of elements.
2. Reduce `k` using modulo because shifting by the array size brings the grid back to its original state.
3. Create the answer grid with the same dimensions.
4. Visit every cell in the original grid.
5. Convert its `(row, column)` into a single 1D index.
6. Compute its new index after shifting:
   `newIndex = (oldIndex + k) % total`
7. Convert the new 1D index back into `(row, column)`.
8. Store the value at its new position.

This finishes the entire shift in one pass.

---

_Explanation source: [original post](https://leetcode.com/problems/shift-2d-grid/solutions/8408354/)_

```java
import java.util.*;

public class Solution1260_Shift2dGrid_Approach2 {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {

        int m = grid.length;
        int n = grid[0].length;

        int total = m * n;

        k %= total;

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            List<Integer> row = new ArrayList<>();

            for (int j = 0; j < n; j++) {
                row.add(0);
            }

            ans.add(row);
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                int oldIndex = i * n + j;

                int newIndex = (oldIndex + k) % total;

                int newRow = newIndex / n;
                int newCol = newIndex % n;

                ans.get(newRow).set(newCol, grid[i][j]);
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1260_Shift2dGrid_Approach3.java`](./Solution1260_Shift2dGrid_Approach3.java)

```java
import java.util.*;

public class Solution1260_Shift2dGrid_Approach3 {
    static final int ROW = 0, COL = 1;
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        final int M = grid.length, N = grid[0].length;
        
        BiFunction<Integer, Integer, Integer> posToVal = (r, c) ->
            r * N + c;
        Function<Integer, int[]> valToPos = (v) ->
            new int[] {v / N, v % N};
        
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < M; i++) {
            Integer[] tmp = new Integer[N];
            for(int j = 0; j < N; j++)
                tmp[j] = 0;
            res.add(Arrays.asList(tmp));
        }
        for(int r = 0; r < M; r++)
            for(int c = 0; c < N; c++) {
                int newVal = (posToVal.apply(r, c) + k) % (M * N);
                int[] newRC = valToPos.apply(newVal);
                res.get(newRC[ROW]).set(newRC[COL], grid[r][c]);
            }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1260_Shift2dGrid_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1260_shift_2d_grid/java/Solution1260_Shift2dGrid_Approach1Test.java)
- [`Solution1260_Shift2dGrid_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1260_shift_2d_grid/java/Solution1260_Shift2dGrid_Approach2Test.java)
- [`Solution1260_Shift2dGrid_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1260_shift_2d_grid/java/Solution1260_Shift2dGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
