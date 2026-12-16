<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #892 — Surface Area of 3D Shapes

### *Matrices & Grids · Array, Math, Geometry, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#892** | 🟢 Easy | Array, Math, Geometry, Matrix | [`Solution0892_SurfaceAreaOf3dShapes_Approach1.java`](./Solution0892_SurfaceAreaOf3dShapes_Approach1.java) · [`Solution0892_SurfaceAreaOf3dShapes_Approach2.java`](./Solution0892_SurfaceAreaOf3dShapes_Approach2.java) · [`Solution0892_SurfaceAreaOf3dShapes_Approach3.java`](./Solution0892_SurfaceAreaOf3dShapes_Approach3.java) | [Open Problem](https://leetcode.com/problems/surface-area-of-3d-shapes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `n x n` `grid` where you have placed some `1 x 1 x 1` cubes. Each value `v = grid[i][j]` represents a tower of `v` cubes placed on top of cell `(i, j)`.

After placing these cubes, you have decided to glue any directly adjacent cubes to each other, forming several irregular 3D shapes.

Return _the total surface area of the resulting shapes_.

**Note:** The bottom face of each shape counts toward its surface area.

**Example 1:**

![](./images/lc_0892_surface_area_of_3d_shapes_img1.jpg)
    
    
    **Input:** grid = [[1,2],[3,4]]
    **Output:** 34
    

**Example 2:**

![](./images/lc_0892_surface_area_of_3d_shapes_img2.jpg)
    
    
    **Input:** grid = [[1,1,1],[1,0,1],[1,1,1]]
    **Output:** 32
    

**Example 3:**

![](./images/lc_0892_surface_area_of_3d_shapes_img3.jpg)
    
    
    **Input:** grid = [[2,2,2],[2,1,2],[2,2,2]]
    **Output:** 46
    

**Constraints:**

  * `n == grid.length == grid[i].length`
  * `1 <= n <= 50`
  * `0 <= grid[i][j] <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Solution You Ever Seen. — [`Solution0892_SurfaceAreaOf3dShapes_Approach1.java`](./Solution0892_SurfaceAreaOf3dShapes_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/surface-area-of-3d-shapes/solutions/8536636/)_

```java
import java.util.*;

public class Solution0892_SurfaceAreaOf3dShapes_Approach1 {
    public int surfaceArea(int[][] grid) {
        int result = 0;
        for (int i = 0; i < grid.length; i++)
            for (int j = 0; j < grid[0].length; j++)
                result += getArea(grid, i, j);
        return result;
    }

    private int getArea(int[][] grid, int i, int j) {
        int towerHeight = grid[i][j];
        if (towerHeight == 0)
            return 0;
        int area = 2 + (towerHeight * 4);
        if (i > 0)
            area -= Math.min(towerHeight, grid[i - 1][j]);
        if (i < grid.length - 1)
            area -= Math.min(towerHeight, grid[i + 1][j]);
        if (j > 0)
            area -= Math.min(towerHeight, grid[i][j - 1]);
        if (j < grid[0].length - 1)
            area -= Math.min(towerHeight, grid[i][j + 1]);
        return area;
    }
}
```

### 💡 Approach 2: Beginner friendly || Easy to undertstand — [`Solution0892_SurfaceAreaOf3dShapes_Approach2.java`](./Solution0892_SurfaceAreaOf3dShapes_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(m * n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/surface-area-of-3d-shapes/solutions/8460671/)_

```java
import java.util.*;

public class Solution0892_SurfaceAreaOf3dShapes_Approach2 {
    public int surfaceArea(int[][] grid) {
        int surfaceArea = 0;
        //total area including faces that r hidden
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                int height = grid[i][j];

                //when height = 0
                if(height == 0) continue;
                surfaceArea += 4 * height + 2;

                //touching cube pairs
                if(j + 1 < grid[0].length){
                    int right = grid[i][j + 1];
                    surfaceArea -= 2 * Math.min(height, right);
                }

                //Down/Bottom neighbor
                if(i + 1 < grid.length){
                     int down = grid[i + 1][j];
                     surfaceArea -= 2 * Math.min(height, down);
                }
            }
        }
        return surfaceArea;
    }
}
```

### 💡 Approach 3: Surface Area of 3D Shapes — [`Solution0892_SurfaceAreaOf3dShapes_Approach3.java`](./Solution0892_SurfaceAreaOf3dShapes_Approach3.java)

#### 📝 Explanation

Intuition
Each cube has 6 faces, but when cubes are stacked or adjacent, some faces become internal and don’t contribute to the surface area.

For vertical stacks, the internal faces = 2 for each cube above the first one.

For adjacent cells (left/right, top/bottom), the overlapping faces are also not part of the surface.

 Approach
For every cell, calculate initial surface as 6 * v - 2 * (v - 1) where v = grid[i][j].

Subtract shared faces with the top neighbor (grid[i-1][j]) and left neighbor (grid[i][j-1]) to avoid double-counting.

 Complexity
Time Complexity: O(n^2) — We visit each cell once.

Space Complexity: O(1) — Constant space used for calculations.

_Explanation source: [original post](https://leetcode.com/problems/surface-area-of-3d-shapes/solutions/6681987/)_

```java
import java.util.*;

public class Solution0892_SurfaceAreaOf3dShapes_Approach3 {
    public int surfaceArea(int[][] grid) {
        int n = grid.length;
        int area = 0;

        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] > 0) {
                    // Each cube has 6 faces, subtract 2 for each internal face (stacked cubes)
                    area += grid[i][j] * 6 - (grid[i][j] - 1) * 2;
                }

                // Subtract shared faces with neighbor above
                if (i > 0) {
                    area -= Math.min(grid[i][j], grid[i - 1][j]) * 2;
                }

                // Subtract shared faces with neighbor to the left
                if (j > 0) {
                    area -= Math.min(grid[i][j], grid[i][j - 1]) * 2;
                }
            }
        }

        return area;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0892_SurfaceAreaOf3dShapes_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0892_surface_area_of_3d_shapes/java/Solution0892_SurfaceAreaOf3dShapes_Approach1Test.java)
- [`Solution0892_SurfaceAreaOf3dShapes_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0892_surface_area_of_3d_shapes/java/Solution0892_SurfaceAreaOf3dShapes_Approach2Test.java)
- [`Solution0892_SurfaceAreaOf3dShapes_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0892_surface_area_of_3d_shapes/java/Solution0892_SurfaceAreaOf3dShapes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
