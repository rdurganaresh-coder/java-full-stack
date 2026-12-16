<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3242 — Design Neighbor Sum Service

### *Matrices & Grids · Array, Hash Table, Design, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3242** | 🟢 Easy | Array, Hash Table, Design, Matrix, Simulation | [`Solution3242_DesignNeighborSumService_Approach1.java`](./Solution3242_DesignNeighborSumService_Approach1.java) · [`Solution3242_DesignNeighborSumService_Approach2.java`](./Solution3242_DesignNeighborSumService_Approach2.java) | [Open Problem](https://leetcode.com/problems/design-neighbor-sum-service/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a `n x n` 2D array `grid` containing **distinct** elements in the range `[0, n^2 - 1]`.

Implement the `NeighborSum` class:

  * `NeighborSum(int [][]grid)` initializes the object.
  * `int adjacentSum(int value)` returns the **sum** of elements which are adjacent neighbors of `value`, that is either to the top, left, right, or bottom of `value` in `grid`.
  * `int diagonalSum(int value)` returns the **sum** of elements which are diagonal neighbors of `value`, that is either to the top-left, top-right, bottom-left, or bottom-right of `value` in `grid`.



![](./images/lc_3242_design_neighbor_sum_service_img1.png)

**Example 1:**

**Input:**

["NeighborSum", "adjacentSum", "adjacentSum", "diagonalSum", "diagonalSum"]

[[[[0, 1, 2], [3, 4, 5], [6, 7, 8]]], [1], [4], [4], [8]]

**Output:** [null, 6, 16, 16, 4]

**Explanation:**

**![](./images/lc_3242_design_neighbor_sum_service_img2.png)**

  * The adjacent neighbors of 1 are 0, 2, and 4.
  * The adjacent neighbors of 4 are 1, 3, 5, and 7.
  * The diagonal neighbors of 4 are 0, 2, 6, and 8.
  * The diagonal neighbor of 8 is 4.



**Example 2:**

**Input:**

["NeighborSum", "adjacentSum", "diagonalSum"]

[[[[1, 2, 0, 3], [4, 7, 15, 6], [8, 9, 10, 11], [12, 13, 14, 5]]], [15], [9]]

**Output:** [null, 23, 45]

**Explanation:**

**![](./images/lc_3242_design_neighbor_sum_service_img3.png)**

  * The adjacent neighbors of 15 are 0, 10, 7, and 6.
  * The diagonal neighbors of 9 are 4, 12, 14, and 15.



**Constraints:**

  * `3 <= n == grid.length == grid[0].length <= 10`
  * `0 <= grid[i][j] <= n^2 - 1`
  * All `grid[i][j]` are distinct.
  * `value` in `adjacentSum` and `diagonalSum` will be in the range `[0, n^2 - 1]`.
  * At most `2 * n^2` calls will be made to `adjacentSum` and `diagonalSum`.

---

## ☕ Java Solutions

### 💡 Approach 1: Matrix Intelligence: Designing a Smart NeighborSum Grid Analyzer — [`Solution3242_DesignNeighborSumService_Approach1.java`](./Solution3242_DesignNeighborSumService_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are given a **square grid** (matrix) of integers.
We need to design a class `NeighborSum` that supports two operations for any given `value` present in the grid:

1. `adjacentSum(value)` → Returns the **sum of values** that are **directly adjacent (up, down, left, right)** to the given value’s position.
2. `diagonalSum(value)` → Returns the **sum of values** that are **diagonally adjacent** to the given value’s position.

**Approach**

<!-- Describe your approach to solving the problem. -->
- During initialization, we store every element’s **(row, column)** position inside a dictionary called `positions`.
- This allows **O(1)** lookup of the position for any given value.

**Step 2: Computing Adjacent Sum**

For a given value, we:

Retrieve its position `(i, j)` from the dictionary.

- Define the 4 possible adjacent directions:

Add up all valid neighbor values that lie within the grid boundaries.

**Step 3: Computing Diagonal Sum**

Similarly, for diagonals we consider `4 diagonal directions`:

- Then, sum all valid ones.
**Example**

For value = 5, position is (1,1).

Adjacent cells: 2, 4, 6, 8 → Sum = 20

Diagonal cells: 1, 3, 7, 9 → Sum = 20

**Complexity**

| Operation       | Time Complexity | Space Complexity | Explanation                |
| --------------- | --------------- | ---------------- | -------------------------- |
| `__init__`      | O(n²)           | O(n²)            | Build position map         |
| `adjacentSum()` | O(1)            | O(1)             | Constant number of lookups |
| `diagonalSum()` | O(1)            | O(1)             | Constant number of lookups |

**Up vote Dude!**

_Explanation source: [original post](https://leetcode.com/problems/design-neighbor-sum-service/solutions/7292088/)_

```java
public class Solution3242_DesignNeighborSumService_Approach1 {
    import java.util.*;
    
    class NeighborSum {
        private int[][] grid;
        private int length;
        private Map<Integer, int[]> positions;
    
        public NeighborSum(int[][] grid) {
            this.grid = grid;
            this.length = grid.length;
            this.positions = new HashMap<>();
    
            for (int i = 0; i < length; i++) {
                for (int j = 0; j < length; j++) {
                    positions.put(grid[i][j], new int[]{i, j});
                }
            }
        }
    
        public int adjacentSum(int value) {
            int[] pos = positions.get(value);
            int i = pos[0], j = pos[1];
            int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            int result = 0;
    
            for (int[] d : dirs) {
                int x = i + d[0], y = j + d[1];
                if (x >= 0 && x < length && y >= 0 && y < length) {
                    result += grid[x][y];
                }
            }
            return result;
        }
    
        public int diagonalSum(int value) {
            int[] pos = positions.get(value);
            int i = pos[0], j = pos[1];
            int[][] dirs = {{-1, -1}, {1, 1}, {-1, 1}, {1, -1}};
            int result = 0;
    
            for (int[] d : dirs) {
                int x = i + d[0], y = j + d[1];
                if (x >= 0 && x < length && y >= 0 && y < length) {
                    result += grid[x][y];
                }
            }
            return result;
        }
    }
}
```

### 💡 Approach 2: Design Neighbor Sum Service - 📏 — [`Solution3242_DesignNeighborSumService_Approach2.java`](./Solution3242_DesignNeighborSumService_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity:O(N*M)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/design-neighbor-sum-service/solutions/7546167/)_

```java
import java.util.*;

public class Solution3242_DesignNeighborSumService_Approach2 {
    class NeighborSum {
        int arr[][];
        public NeighborSum(int[][] grid) {
            arr=new int[grid.length][grid[0].length];
            for(int i=0;i<grid.length;i++){
                for(int j=0;j<grid[0].length;j++){
                    arr[i][j]=grid[i][j];
                }
            }
        }
        
        public int adjacentSum(int value) {
            int sum=0;
            int c=0;
            int d=0;
            for(int i=0;i<arr.length;i++){
                for(int j=0;j<arr[0].length;j++){
                    if(value==arr[i][j]){
                        c=i;
                        d=j;
                        break;
                    }
                }
            }
            if(c>0) sum+=arr[c-1][d];
            if(c<arr.length-1) sum+=arr[c+1][d];
            if(d>0) sum+=arr[c][d-1];
            if(d<arr.length-1) sum+=arr[c][d+1];
            return sum;
        }
        
        public int diagonalSum(int value) {
            int sum=0;
            int c=0;
            int d=0;
            for(int i=0;i<arr.length;i++){
                for(int j=0;j<arr[0].length;j++){
                    if(value==arr[i][j]){
                        c=i;
                        d=j;
                        break;
                    }
                }
            }
            if(c>0 && d<arr.length-1) sum+=arr[c-1][d+1];
            if(c>0 && d>0) sum+=arr[c-1][d-1];
            if(c<arr.length-1 && d<arr.length-1) sum+=arr[c+1][d+1];
            if(c<arr.length-1 && d>0) sum+=arr[c+1][d-1];
            return sum;
        }
    }
    
    /**
     * Your NeighborSum object will be instantiated and called as such:
     * NeighborSum obj = new NeighborSum(grid);
     * int param_1 = obj.adjacentSum(value);
     * int param_2 = obj.diagonalSum(value);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3242_DesignNeighborSumService_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3242_design_neighbor_sum_service/java/Solution3242_DesignNeighborSumService_Approach1Test.java)
- [`Solution3242_DesignNeighborSumService_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3242_design_neighbor_sum_service/java/Solution3242_DesignNeighborSumService_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
