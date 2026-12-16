<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #883 — Projection Area of 3D Shapes

### *Matrices & Grids · Array, Math, Geometry, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#883** | 🟢 Easy | Array, Math, Geometry, Matrix | [`Solution0883_ProjectionAreaOf3dShapes_Approach1.java`](./Solution0883_ProjectionAreaOf3dShapes_Approach1.java) · [`Solution0883_ProjectionAreaOf3dShapes_Approach2.java`](./Solution0883_ProjectionAreaOf3dShapes_Approach2.java) | [Open Problem](https://leetcode.com/problems/projection-area-of-3d-shapes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `n x n` `grid` where we place some `1 x 1 x 1` cubes that are axis-aligned with the `x`, `y`, and `z` axes.

Each value `v = grid[i][j]` represents a tower of `v` cubes placed on top of the cell `(i, j)`.

We view the projection of these cubes onto the `xy`, `yz`, and `zx` planes.

A **projection** is like a shadow, that maps our **3-dimensional** figure to a **2-dimensional** plane. We are viewing the "shadow" when looking at the cubes from the top, the front, and the side.

Return _the total area of all three projections_.

**Example 1:**

![](./images/lc_0883_projection_area_of_3d_shapes_img1.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0883_ProjectionAreaOf3dShapes_Approach1.java`](./Solution0883_ProjectionAreaOf3dShapes_Approach1.java)

```java
import java.util.*;

public class Solution0883_ProjectionAreaOf3dShapes_Approach1 {
    public int projectionArea(int[][] grid) {
        int N = grid.length;
        int ans = 0;

        for (int i = 0; i < N;  ++i) {
            int bestRow = 0;  // largest of grid[i][j]
            int bestCol = 0;  // largest of grid[j][i]
            for (int j = 0; j < N; ++j) {
                if (grid[i][j] > 0) ans++;  // top shadow
                bestRow = Math.max(bestRow, grid[i][j]);
                bestCol = Math.max(bestCol, grid[j][i]);
            }
            ans += bestRow + bestCol;
        }

        return ans;
    }
}
```

### 💡 Approach 2: o(n2) 100% — [`Solution0883_ProjectionAreaOf3dShapes_Approach2.java`](./Solution0883_ProjectionAreaOf3dShapes_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
take max of each row and column and count all the non 0 elements

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
o(n2)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/projection-area-of-3d-shapes/solutions/6186948/)_

```java
import java.util.*;

public class Solution0883_ProjectionAreaOf3dShapes_Approach2 {
    public int projectionArea(int[][] grid) {
        int[] front=new int[grid.length];
        int base=0,back=0,total=0;
        for(int i=0;i<grid.length;i++)
        {
            int temp=0;
            for(int j=0;j<grid.length;j++)
            {
                if(grid[i][j]!=0)
                {
                    //count all non zeros
                    base+=1;
                    //to get max of row
                    if(grid[i][j]>temp)
                    {
                        temp=grid[i][j];
                    }
                    //store all the max value of columns
                    if(grid[i][j]>front[j])
                    {
                        front[j]=grid[i][j];
                    }
                }
            }
            total+=temp;
        }
        for(int i=0;i<front.length;i++)
        {
            back+=front[i];
        }
        return total+back+base;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0883_ProjectionAreaOf3dShapes_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0883_projection_area_of_3d_shapes/java/Solution0883_ProjectionAreaOf3dShapes_Approach1Test.java)
- [`Solution0883_ProjectionAreaOf3dShapes_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0883_projection_area_of_3d_shapes/java/Solution0883_ProjectionAreaOf3dShapes_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
