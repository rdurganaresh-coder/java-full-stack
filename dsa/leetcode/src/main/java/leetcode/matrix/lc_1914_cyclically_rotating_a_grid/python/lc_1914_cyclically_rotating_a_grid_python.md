[← Back to Matrices & Grids](../../README.md)

# 🧩 #1914 — Cyclically Rotating a Grid (Python)

## 📖 Problem Statement

You are given an `m x n` integer matrix `grid`​​​, where `m` and `n` are both **even** integers, and an integer `k`.

The matrix is composed of several layers, which is shown in the below image, where each color is its own layer:

![](../java/images/lc_1914_cyclically_rotating_a_grid_img1.png)

A cyclic rotation of the matrix is done by cyclically rotating **each layer** in the matrix. To cyclically rotate a layer once, each element in the layer will take the place of the adjacent element in the **counter-clockwise** direction. An example rotation is shown below:

![](../java/images/lc_1914_cyclically_rotating_a_grid_img2.jpg)

Return _the matrix after applying_`k` _cyclic rotations to it_.

**Example 1:**

![](../java/images/lc_1914_cyclically_rotating_a_grid_img3.png)
    
    

    **Input:** grid = [[40,10],[30,20]], k = 1

    **Output:** [[10,20],[40,30]]

    **Explanation:** The figures above represent the grid at every state.

    

**Example 2:**

**![](../java/images/lc_1914_cyclically_rotating_a_grid_img4.png)****![](../java/images/lc_1914_cyclically_rotating_a_grid_img5.png)****![](../java/images/lc_1914_cyclically_rotating_a_grid_img6.png)**
    
    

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

## 🐍 Python Solutions

**Python tests:** [`Solution1914_CyclicallyRotatingAGrid_Approach1_test.py`](../../../../../../test/python/matrix/lc_1914_cyclically_rotating_a_grid/Solution1914_CyclicallyRotatingAGrid_Approach1_test.py) · [`Solution1914_CyclicallyRotatingAGrid_Approach2_test.py`](../../../../../../test/python/matrix/lc_1914_cyclically_rotating_a_grid/Solution1914_CyclicallyRotatingAGrid_Approach2_test.py) · [`Solution1914_CyclicallyRotatingAGrid_Approach3_test.py`](../../../../../../test/python/matrix/lc_1914_cyclically_rotating_a_grid/Solution1914_CyclicallyRotatingAGrid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1914_CyclicallyRotatingAGrid_Approach1.py`](./Solution1914_CyclicallyRotatingAGrid_Approach1.py)

```python
class Solution1914_CyclicallyRotatingAGrid_Approach1:
    def rotateGrid(self, grid: List[List[int]], k: int) -> List[List[int]]:
        m, n = len(grid), len(grid[0])
        nlayer = min(m // 2, n // 2)  # level count
        # enumerate each layer counterclockwise starting from the top-left corner
        for layer in range(nlayer):
            r = []  # row index of each element
            c = []  # column index of each element
            val = []  # value of each element
            for i in range(layer, m - layer - 1):  # down
                r.append(i)
                c.append(layer)
                val.append(grid[i][layer])
            for j in range(layer, n - layer - 1):  # right
                r.append(m - layer - 1)
                c.append(j)
                val.append(grid[m - layer - 1][j])
            for i in range(m - layer - 1, layer, -1):  # up
                r.append(i)
                c.append(n - layer - 1)
                val.append(grid[i][n - layer - 1])
            for j in range(n - layer - 1, layer, -1):  # left
                r.append(layer)
                c.append(j)
                val.append(grid[layer][j])
            total = len(val)  # total number of elements in each layer
            kk = k % total  # equivalent number of rotations
            # find the value at each index after rotation
            for i in range(total):
                idx = (
                    i + total - kk
                ) % total  # the index corresponding to the value after rotation
                grid[r[i]][c[i]] = val[idx]
        return grid
```

### 🐍 Python 2: Simple and Easy | 4-pointer explanation | O(1) Space | No-Pointer — [`Solution1914_CyclicallyRotatingAGrid_Approach2.py`](./Solution1914_CyclicallyRotatingAGrid_Approach2.py)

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

```python
class Solution1914_CyclicallyRotatingAGrid_Approach2:
    def rotateGrid(self, grid: List[List[int]], k: int) -> List[List[int]]:
        T, L = 0, 0
        B, R = len(grid) - 1, len(grid[0]) - 1

        while T < B and L < R:
            ln, wid = B - T, R - L
            perimeter = 2 * ln + 2 * wid
            r = k % perimeter

            while r:
                tmp = grid[T][L]

                for i in range(L, R):
                    grid[T][i] = grid[T][i + 1]

                for i in range(T, B):
                    grid[i][R] = grid[i + 1][R]

                for i in range(R, L, -1):
                    grid[B][i] = grid[B][i - 1]

                for i in range(B, T, -1):
                    grid[i][L] = grid[i - 1][L]

                grid[T + 1][L] = tmp
                r -= 1

            T += 1
            L += 1
            B -= 1
            R -= 1

        return grid
```

### 🐍 Python 3: Layer Simulation  + Circular array rotation | Without actual rotation | video solution available — [`Solution1914_CyclicallyRotatingAGrid_Approach3.py`](./Solution1914_CyclicallyRotatingAGrid_Approach3.py)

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

```python
class Solution1914_CyclicallyRotatingAGrid_Approach3:
    def rotateGrid(self, grid: List[List[int]], k: int) -> List[List[int]]:
        m = len(grid)
        n = len(grid[0])

        layers = min(m, n) // 2

        for layer in range(layers):

            vals = []

            top = layer
            left = layer

            bottom = m - layer - 1
            right = n - layer - 1

            # top row
            for j in range(left, right + 1):
                vals.append(grid[top][j])

            # right column
            for i in range(top + 1, bottom):
                vals.append(grid[i][right])

            # bottom row
            for j in range(right, left - 1, -1):
                vals.append(grid[bottom][j])

            # left column
            for i in range(bottom - 1, top, -1):
                vals.append(grid[i][left])

            sz = len(vals)

            idx = k % sz

            # top row
            for j in range(left, right + 1):

                grid[top][j] = vals[idx]

                idx += 1

                if idx == sz:
                    idx = 0

            # right column
            for i in range(top + 1, bottom):

                grid[i][right] = vals[idx]

                idx += 1

                if idx == sz:
                    idx = 0

            # bottom row
            for j in range(right, left - 1, -1):

                grid[bottom][j] = vals[idx]

                idx += 1

                if idx == sz:
                    idx = 0

            # left column
            for i in range(bottom - 1, top, -1):

                grid[i][left] = vals[idx]

                idx += 1

                if idx == sz:
                    idx = 0

        return grid
```
