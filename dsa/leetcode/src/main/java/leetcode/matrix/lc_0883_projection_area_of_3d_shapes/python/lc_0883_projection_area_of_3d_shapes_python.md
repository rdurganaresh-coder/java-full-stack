[← Back to Matrices & Grids](../../README.md)

# 🧩 #883 — Projection Area of 3D Shapes (Python)

## 📖 Problem Statement

You are given an `n x n` `grid` where we place some `1 x 1 x 1` cubes that are axis-aligned with the `x`, `y`, and `z` axes.

Each value `v = grid[i][j]` represents a tower of `v` cubes placed on top of the cell `(i, j)`.

We view the projection of these cubes onto the `xy`, `yz`, and `zx` planes.

A **projection** is like a shadow, that maps our **3-dimensional** figure to a **2-dimensional** plane. We are viewing the "shadow" when looking at the cubes from the top, the front, and the side.

Return _the total area of all three projections_.

**Example 1:**

![](../java/images/lc_0883_projection_area_of_3d_shapes_img1.png)
    
    
    **Input:** grid = [[1,2],[3,4]]
    **Output:** 17
    **Explanation:** Here are the three projections ("shadows") of the shape made with each axis-aligned plane.
    

**Example 2:**
    
    
    **Input:** grid = [[2]]
    **Output:** 5
    

**Example 3:**
    
    
    **Input:** grid = [[1,0],[0,2]]
    **Output:** 8
    

**Constraints:**

  * `n == grid.length == grid[i].length`
  * `1 <= n <= 50`
  * `0 <= grid[i][j] <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0883_ProjectionAreaOf3dShapes_Approach1_test.py`](../../../../../../test/python/matrix/lc_0883_projection_area_of_3d_shapes/Solution0883_ProjectionAreaOf3dShapes_Approach1_test.py) · [`Solution0883_ProjectionAreaOf3dShapes_Approach2_test.py`](../../../../../../test/python/matrix/lc_0883_projection_area_of_3d_shapes/Solution0883_ProjectionAreaOf3dShapes_Approach2_test.py) · [`Solution0883_ProjectionAreaOf3dShapes_Approach3_test.py`](../../../../../../test/python/matrix/lc_0883_projection_area_of_3d_shapes/Solution0883_ProjectionAreaOf3dShapes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0883_ProjectionAreaOf3dShapes_Approach1.py`](./Solution0883_ProjectionAreaOf3dShapes_Approach1.py)

```python
class Solution0883_ProjectionAreaOf3dShapes_Approach1:
    def projectionArea(self, grid):
        N = len(grid)
        ans = 0

        for i in xrange(N):
            best_row = 0  # max of grid[i][j]
            best_col = 0  # max of grid[j][i]
            for j in xrange(N):
                if grid[i][j]: ans += 1  # top shadow
                best_row = max(best_row, grid[i][j])
                best_col = max(best_col, grid[j][i])

            ans += best_row + best_col

        return ans

        """ Alternative solution:
        ans = sum(map(max, grid))
        ans += sum(map(max, zip(*grid)))
        ans += sum(v > 0 for row in grid for v in row)
        """
```

### 🐍 Python 2: Dimensionality Reduction for 3D Projections — [`Solution0883_ProjectionAreaOf3dShapes_Approach2.py`](./Solution0883_ProjectionAreaOf3dShapes_Approach2.py)

#### 📝 Explanation

**Intuition**

This solution provides a robust way to calculate the projection area of 3D shapes by treating the input grid as a volumetric intensity map. By applying dimension reduction techniques—specifically finding the maximum value along orthogonal axes—the problem is solved using principles similar to **Maximum Intensity Projection (MIP)** and **Voxel Occupancy** analysis used in 3D imaging.

**Approach**

To calculate the total surface area of the projections on the XY, YZ, and ZX planes, we decompose the grid into three distinct geometric measurements:

1. **XY Plane (Top-Down Footprint):** This represents the "occupancy" of the grid. Any cell with a height greater than zero contributes exactly 1 unit to the area.
2. **YZ Plane (Side Profile):** For every row in the grid, the silhouette is determined by the tallest tower in that row. The area is the sum of these maximum heights.
3. **ZX Plane (Front Profile):** Similarly, for every column, the silhouette is determined by the tallest tower. Transposing the grid allows us to treat columns as rows for a vectorized summation.

**Complexity**

-** Time complexity**:
$O(N^2)$, where $N$ is the dimension of the grid. We traverse the grid to count non-zero elements, find row maximums, and find column maximums.

- **Space complexity**:
 $O(N)$ for the `zip(*grid)` operation, which creates an iterator of the transposed columns.

**Methodological Insight: From Voxels to Silhouettes**

This approach mirrors the fundamental logic used in reconstructing 3D models from 2D projections (and vice versa). While simple in a discrete grid, these operations—calculating a footprint and identifying the maximum intensity along a ray—are the core components of assessing geometric accuracy and volume in volumetric datasets. By avoiding manual index-based loops, the code remains robust and aligns with vectorized numerical optimization standards.

_Explanation source: [original post](https://leetcode.com/problems/projection-area-of-3d-shapes/solutions/7789698/)_

```python
class Solution0883_ProjectionAreaOf3dShapes_Approach2:
    def projectionArea(self, grid: List[List[int]]) -> int:
        # 1. XY Projection: Count non-zero elements (Surface footprint)
        # In image processing, this is equivalent to a binary mask of the object
        xy_area = sum(1 for row in grid for val in row if val > 0)

        # 2. YZ Projection: Sum of max heights for each row
        # This is essentially finding the profile/silhouette from one side
        yz_area = sum(max(row) for row in grid)

        # 3. ZX Projection: Sum of max heights for each column
        # Equivalent to the profile from the orthogonal side
        zx_area = sum(max(col) for col in zip(*grid))

        return xy_area + yz_area + zx_area
```

### 🐍 Python 3: Projection — [`Solution0883_ProjectionAreaOf3dShapes_Approach3.py`](./Solution0883_ProjectionAreaOf3dShapes_Approach3.py)

```python
class Solution0883_ProjectionAreaOf3dShapes_Approach3:
    def projectionArea(self, grid: List[List[int]]) -> int:
        from_top = sum(v > 0 for row in grid for v in row)
        from_side = sum(max(row) for row in grid)
        from_front = sum(max(col) for col in zip(*grid))
        return from_top + from_side + from_front
```
