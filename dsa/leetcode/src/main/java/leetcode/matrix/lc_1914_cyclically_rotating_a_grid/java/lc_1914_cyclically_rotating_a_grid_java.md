<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1914 — Cyclically Rotating a Grid

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1914** | 🟡 Medium | Array, Matrix, Simulation | [`Solution1914_CyclicallyRotatingAGrid_Approach1.java`](./Solution1914_CyclicallyRotatingAGrid_Approach1.java) · [`Solution1914_CyclicallyRotatingAGrid_Approach2.java`](./Solution1914_CyclicallyRotatingAGrid_Approach2.java) · [`Solution1914_CyclicallyRotatingAGrid_Approach3.java`](./Solution1914_CyclicallyRotatingAGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/cyclically-rotating-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer matrix `grid`​​​, where `m` and `n` are both **even** integers, and an integer `k`.

The matrix is composed of several layers, which is shown in the below image, where each color is its own layer:

![](./images/lc_1914_cyclically_rotating_a_grid_img1.png)

A cyclic rotation of the matrix is done by cyclically rotating **each layer** in the matrix. To cyclically rotate a layer once, each element in the layer will take the place of the adjacent element in the **counter-clockwise** direction. An example rotation is shown below:

![](./images/lc_1914_cyclically_rotating_a_grid_img2.jpg)

Return _the matrix after applying_`k` _cyclic rotations to it_.

**Example 1:**

![](./images/lc_1914_cyclically_rotating_a_grid_img3.png)
    
    
    **Input:** grid = [[40,10],[30,20]], k = 1
    **Output:** [[10,20],[40,30]]
    **Explanation:** The figures above represent the grid at every state.
    

**Example 2:**

**![](./images/lc_1914_cyclically_rotating_a_grid_img4.png)****![](./images/lc_1914_cyclically_rotating_a_grid_img5.png)****![](./images/lc_1914_cyclically_rotating_a_grid_img6.png)**
    
    
    **Input:** grid = [[1,2,3,4],[5,6,7,8],[9,10,11,12],[13,14,15,16]], k = 2
    **Output:** [[3,4,8,12],[2,11,10,16],[1,7,6,15],[5,9,13,14]]
    **Explanation:** The figures above represent the grid at every state.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `2 <= m, n <= 50`
  * Both `m` and `n` are **even** integers.
  * `1 <= grid[i][j] <=^ 5000`
  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1914_CyclicallyRotatingAGrid_Approach1.java`](./Solution1914_CyclicallyRotatingAGrid_Approach1.java)

```java
import java.util.*;

public class Solution1914_CyclicallyRotatingAGrid_Approach1 {

    public int[][] rotateGrid(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int nlayer = Math.min(m / 2, n / 2); // level count
        // enumerate each layer counterclockwise starting from the top-left corner
        for (int layer = 0; layer < nlayer; ++layer) {
            List<Integer> r = new ArrayList<>();
            List<Integer> c = new ArrayList<>();
            List<Integer> val = new ArrayList<>(); // each element's row index, column index, and value
            for (int i = layer; i < m - layer - 1; ++i) { // down
                r.add(i);
                c.add(layer);
                val.add(grid[i][layer]);
            }
            for (int j = layer; j < n - layer - 1; ++j) { // right
                r.add(m - layer - 1);
                c.add(j);
                val.add(grid[m - layer - 1][j]);
            }
            for (int i = m - layer - 1; i > layer; --i) { // up
                r.add(i);
                c.add(n - layer - 1);
                val.add(grid[i][n - layer - 1]);
            }
            for (int j = n - layer - 1; j > layer; --j) { // left
                r.add(layer);
                c.add(j);
                val.add(grid[layer][j]);
            }
            int total = val.size(); // total number of elements in each layer
            int kk = k % total; // equivalent number of rotations
            // find the value at each index after rotation
            for (int i = 0; i < total; ++i) {
                int idx = (i + total - kk) % total; // the index corresponding to the value after rotation
                grid[r.get(i)][c.get(i)] = val.get(idx);
            }
        }
        return grid;
    }
}
```

### 💡 Approach 2: Simple and Easy | 4-pointer explanation | O(1) Space | No-Pointer — [`Solution1914_CyclicallyRotatingAGrid_Approach2.java`](./Solution1914_CyclicallyRotatingAGrid_Approach2.java)

#### 📝 Explanation

**Intuition**

Each layer of the matrix forms a closed cycle along its perimeter.
A single rotation shifts every value in the layer one step in the counter-clockwise direction.

Instead of simulating all `k` rotations directly, we observe that after every full perimeter rotation the layer returns to its original state. Therefore, for each layer we only need to rotate: `k % perimeter`.

The grid can then be processed layer by layer from the outermost rectangle toward the center.

**Approach**

We maintain four boundaries for the current layer:

* `T` → top row
* `B` → bottom row
* `L` → left column
* `R` → right column

For each layer:

1. Compute its perimeter `P` size:
   `P=2L + 2W`

2. Reduce rotations:
   `r = k % P`
3. Perform `r` cyclic counter-clockwise rotations.
   Each rotation consists of:

   * shifting the top row left
   * shifting the right column up
   * shifting the bottom row right
   * shifting the left column down

4. Move inward to the next layer by incrementing/decrementing the directional pointers:

   * `T++, L++`
   * `B--, R--`

The process continues until all layers are rotated.

**Complexity**

* Time complexity: `O(m × n × k')`
  where `k'` is the reduced rotation count per layer after modulo optimization.

* Space complexity: `O(1)`

**NO-POINTER USING POP()**

_Explanation source: [original post](https://leetcode.com/problems/cyclically-rotating-a-grid/solutions/8174783/)_

```java
import java.util.*;

public class Solution1914_CyclicallyRotatingAGrid_Approach2 {
    public int[][] rotateGrid(int[][] grid, int k) {
        int T = 0, L = 0;
        int B = grid.length - 1, R = grid[0].length - 1;

        while (T < B && L < R) {
            int len = B - T, wid = R - L;
            int perimeter = 2 * len + 2 * wid;
            int r = k % perimeter;

            while (r-- > 0) {
                int tmp = grid[T][L];

                for (int i = L; i < R; i++)
                    grid[T][i] = grid[T][i + 1];

                for (int i = T; i < B; i++)
                    grid[i][R] = grid[i + 1][R];

                for (int i = R; i > L; i--)
                    grid[B][i] = grid[B][i - 1];

                for (int i = B; i > T; i--)
                    grid[i][L] = grid[i - 1][L];

                grid[T + 1][L] = tmp;
            }

            T++; L++;
            B--; R--;
        }

        return grid;
    }
}
```

### 💡 Approach 3: Layer Simulation  + Circular array rotation | Without actual rotation | video solution available — [`Solution1914_CyclicallyRotatingAGrid_Approach3.java`](./Solution1914_CyclicallyRotatingAGrid_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. number of layers = min(m,n)/2
2. process layer by layer
3. extract elements from the layer and store in an array
4. now instead of doing actual rotation we do virtual rotation
5. then reinsert the elements
6. this we do for all layers and get our rotated grid

_Explanation source: [original post](https://leetcode.com/problems/cyclically-rotating-a-grid/solutions/8174551/)_

```java
import java.util.*;

public class Solution1914_CyclicallyRotatingAGrid_Approach3 {
    public int[][] rotateGrid(int[][] grid, int k) {

        int m = grid.length;
        int n = grid[0].length;

        int layers = Math.min(m, n) / 2;

        for(int layer = 0; layer < layers; layer++) {

            ArrayList<Integer> vals = new ArrayList<>();

            int top = layer;
            int left = layer;

            int bottom = m - layer - 1;
            int right = n - layer - 1;

            // top row
            for(int j = left; j <= right; j++) {
                vals.add(grid[top][j]);
            }

            // right column
            for(int i = top + 1; i <= bottom - 1; i++) {
                vals.add(grid[i][right]);
            }

            // bottom row
            for(int j = right; j >= left; j--) {
                vals.add(grid[bottom][j]);
            }

            // left column
            for(int i = bottom - 1; i >= top + 1; i--) {
                vals.add(grid[i][left]);
            }

            int sz = vals.size();

            int idx = k % sz;

            // top row
            for(int j = left; j <= right; j++) {

                grid[top][j] = vals.get(idx);

                idx++;

                if(idx == sz) {
                    idx = 0;
                }
            }

            // right column
            for(int i = top + 1; i <= bottom - 1; i++) {

                grid[i][right] = vals.get(idx);

                idx++;

                if(idx == sz) {
                    idx = 0;
                }
            }

            // bottom row
            for(int j = right; j >= left; j--) {

                grid[bottom][j] = vals.get(idx);

                idx++;

                if(idx == sz) {
                    idx = 0;
                }
            }

            // left column
            for(int i = bottom - 1; i >= top + 1; i--) {

                grid[i][left] = vals.get(idx);

                idx++;

                if(idx == sz) {
                    idx = 0;
                }
            }
        }

        return grid;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1914_CyclicallyRotatingAGrid_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1914_cyclically_rotating_a_grid/java/Solution1914_CyclicallyRotatingAGrid_Approach1Test.java)
- [`Solution1914_CyclicallyRotatingAGrid_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1914_cyclically_rotating_a_grid/java/Solution1914_CyclicallyRotatingAGrid_Approach2Test.java)
- [`Solution1914_CyclicallyRotatingAGrid_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1914_cyclically_rotating_a_grid/java/Solution1914_CyclicallyRotatingAGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
