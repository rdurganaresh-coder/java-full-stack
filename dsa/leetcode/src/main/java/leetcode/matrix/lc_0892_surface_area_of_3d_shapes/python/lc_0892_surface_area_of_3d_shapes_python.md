[← Back to Matrices & Grids](../../README.md)

# 🧩 #892 — Surface Area of 3D Shapes (Python)

## 📖 Problem Statement

You are given an `n x n` `grid` where you have placed some `1 x 1 x 1` cubes. Each value `v = grid[i][j]` represents a tower of `v` cubes placed on top of cell `(i, j)`.

After placing these cubes, you have decided to glue any directly adjacent cubes to each other, forming several irregular 3D shapes.

Return _the total surface area of the resulting shapes_.

**Note:** The bottom face of each shape counts toward its surface area.

**Example 1:**

![](../java/images/lc_0892_surface_area_of_3d_shapes_img1.jpg)
    
    
    **Input:** grid = [[1,2],[3,4]]
    **Output:** 34
    

**Example 2:**

![](../java/images/lc_0892_surface_area_of_3d_shapes_img2.jpg)
    
    
    **Input:** grid = [[1,1,1],[1,0,1],[1,1,1]]
    **Output:** 32
    

**Example 3:**

![](../java/images/lc_0892_surface_area_of_3d_shapes_img3.jpg)
    
    
    **Input:** grid = [[2,2,2],[2,1,2],[2,2,2]]
    **Output:** 46
    

**Constraints:**

  * `n == grid.length == grid[i].length`
  * `1 <= n <= 50`
  * `0 <= grid[i][j] <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0892_SurfaceAreaOf3dShapes_test.py`](../../../../../../test/python/matrix/lc_0892_surface_area_of_3d_shapes/Solution0892_SurfaceAreaOf3dShapes_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution0892_SurfaceAreaOf3dShapes.py`](./Solution0892_SurfaceAreaOf3dShapes.py)

```python
class Solution0892_SurfaceAreaOf3dShapes:
    def surfaceArea(self, grid: list[list[int]]) -> int:
        n = len(grid)
        area = 0
        for i in range(n):
            for j in range(n):
                if grid[i][j]:
                    #Base area for each stack
                    area += grid[i][j] * 6
                    #Remove internal vertical faces
                    area -= (grid[i][j] - 1) * 2

                    #Subtract adjacent faces(right and down)
                    if i + 1 < n:
                        area -= 2 * min(grid[i][j], grid[i + 1][j])
                    if j + 1 < n:
                        area -= 2 * min(grid[i][j], grid[i][j + 1])
        return area
```
