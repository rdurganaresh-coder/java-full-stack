<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #963 — Minimum Area Rectangle II

### *Bit Manipulation & Math · Array, Hash Table, Math, Geometry*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#963** | 🟡 Medium | Array, Hash Table, Math, Geometry | [`Solution0963_MinimumAreaRectangleIi.java`](./Solution0963_MinimumAreaRectangleIi.java) | [Open Problem](https://leetcode.com/problems/minimum-area-rectangle-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of points in the **X-Y** plane `points` where `points[i] = [x_i, y_i]`.

Return _the minimum area of any rectangle formed from these points, with sides**not necessarily parallel** to the X and Y axes_. If there is not any such rectangle, return `0`.

Answers within `10^-5` of the actual answer will be accepted.

**Example 1:**

![](./images/lc_0963_minimum_area_rectangle_ii_img1.png)
    
    
    **Input:** points = [[1,2],[2,1],[1,0],[0,1]]
    **Output:** 2.00000
    **Explanation:** The minimum area rectangle occurs at [1,2],[2,1],[1,0],[0,1], with an area of 2.
    

**Example 2:**

![](./images/lc_0963_minimum_area_rectangle_ii_img2.png)
    
    
    **Input:** points = [[0,1],[2,1],[1,1],[1,0],[2,0]]
    **Output:** 1.00000
    **Explanation:** The minimum area rectangle occurs at [1,0],[1,1],[2,1],[2,0], with an area of 1.
    

**Example 3:**

![](./images/lc_0963_minimum_area_rectangle_ii_img3.png)
    
    
    **Input:** points = [[0,3],[1,2],[3,1],[1,3],[2,1]]
    **Output:** 0
    **Explanation:** There is no possible rectangle to form from these points.
    

**Constraints:**

  * `1 <= points.length <= 50`
  * `points[i].length == 2`
  * `0 <= x_i, y_i <= 4 * 10^4`
  * All the given points are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Minimum Area Rectangle II — [`Solution0963_MinimumAreaRectangleIi.java`](./Solution0963_MinimumAreaRectangleIi.java)

#### 📝 Explanation

**Intuition**

In contrast to the axis-aligned rectangle problem, here rectangles can be **rotated**, meaning we need to find rectangles formed by **any four points** such that all internal angles are 90 degrees.

The key observation is that a rectangle can be defined by **two diagonals**:
- The **midpoint** of the diagonal must be the same.
- The **length** of the diagonal must be the same.

So, if two point pairs (p1, p2) and (p3, p4) share the same midpoint and the same diagonal length, then they can be considered diagonals of the same rectangle.

---

**Approach**

1. Iterate through all point pairs and compute:
   - The **midpoint** of each pair.
   - The **distance squared** between the points.
2. Use a `HashMap` where the key is a tuple: `(midpoint_x, midpoint_y, distance_squared)`, and the value is a list of point pairs.
3. For each key, check every pair of stored point pairs:
   - If their vectors are perpendicular (dot product is 0), then they can form a rectangle.
4. Compute the area using distance formula for two adjacent sides and track the minimum.

---

**Complexity**

- **Time complexity:** $$O(n^2 + k^2)$$ where \( n \) is the number of points and \( k \) is the number of entries for each group of same midpoint and distance.
- **Space complexity:** $$O(n^2)$$ for storing all pairs in a map.

_Explanation source: [original post](https://leetcode.com/problems/minimum-area-rectangle-ii/solutions/6682024/)_

```java
import java.util.*;

public class Solution0963_MinimumAreaRectangleIi {
    public double minAreaFreeRect(int[][] points) {
        int n = points.length;
        Map<String, List<int[]>> map = new HashMap<>();
        double minArea = Double.MAX_VALUE;

        // Step 1: Generate all point pairs and group them by same midpoint and diagonal length
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                int x1 = points[i][0], y1 = points[i][1];
                int x2 = points[j][0], y2 = points[j][1];

                int centerX = x1 + x2;
                int centerY = y1 + y2;
                int distSq = (x1 - x2)*(x1 - x2) + (y1 - y2)*(y1 - y2);

                String key = centerX + "," + centerY + "," + distSq;
                map.computeIfAbsent(key, k -> new ArrayList<>()).add(new int[]{i, j});
            }
        }

        // Step 2: For each group with same midpoint and distance, check if they can form a rectangle
        for (List<int[]> group : map.values()) {
            int size = group.size();
            for (int i = 0; i < size; ++i) {
                for (int j = i + 1; j < size; ++j) {
                    int[] pair1 = group.get(i);
                    int[] pair2 = group.get(j);

                    int[] A = points[pair1[0]];
                    int[] B = points[pair1[1]];
                    int[] C = points[pair2[0]];

                    double side1 = distance(A, C);
                    double side2 = distance(B, C);

                    double area = side1 * side2;
                    if (area < minArea && area != 0) {
                        minArea = area;
                    }
                }
            }
        }

        return minArea == Double.MAX_VALUE ? 0 : minArea;
    }

    private double distance(int[] a, int[] b) {
        int dx = a[0] - b[0];
        int dy = a[1] - b[1];
        return Math.sqrt(dx * dx + dy * dy);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0963_MinimumAreaRectangleIiTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0963_minimum_area_rectangle_ii/java/Solution0963_MinimumAreaRectangleIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
