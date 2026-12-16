<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3380 — Maximum Area Rectangle With Point Constraints I

### *Trees & Tries · Array, Math, Binary Indexed Tree, Segment Tree, Geometry, Sorting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3380** | 🟡 Medium | Array, Math, Binary Indexed Tree, Segment Tree, Geometry, Sorting, Enumeration | [`Solution3380_MaximumAreaRectangleWithPointConstraintsI.java`](./Solution3380_MaximumAreaRectangleWithPointConstraintsI.java) | [Open Problem](https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `points` where `points[i] = [x_i, y_i]` represents the coordinates of a point on an infinite plane.

Your task is to find the **maximum** area of a rectangle that:

  * Can be formed using **four** of these points as its corners.
  * Does **not** contain any other point inside or on its border.
  * Has its edges **parallel** to the axes.



Return the **maximum area** that you can obtain or -1 if no such rectangle is possible.

**Example 1:**

**Input:** points = [[1,1],[1,3],[3,1],[3,3]]

**Output:** 4

**Explanation:**

**![Example 1 diagram](./images/lc_3380_maximum_area_rectangle_with_point_constraints_i_img1.png)**

We can make a rectangle with these 4 points as corners and there is no other point that lies inside or on the border. Hence, the maximum possible area would be 4.

**Example 2:**

**Input:** points = [[1,1],[1,3],[3,1],[3,3],[2,2]]

**Output:****** -1

**Explanation:**

**![Example 2 diagram](./images/lc_3380_maximum_area_rectangle_with_point_constraints_i_img2.png)**

There is only one rectangle possible is with points `[1,1], [1,3], [3,1]` and `[3,3]` but `[2,2]` will always lie inside it. Hence, returning -1.

**Example 3:**

**Input:** points = [[1,1],[1,3],[3,1],[3,3],[1,2],[3,2]]

**Output:** 2

**Explanation:**

**![Example 3 diagram](./images/lc_3380_maximum_area_rectangle_with_point_constraints_i_img3.png)**

The maximum area rectangle is formed by the points `[1,3], [1,2], [3,2], [3,3]`, which has an area of 2. Additionally, the points `[1,1], [1,2], [3,1], [3,2]` also form a valid rectangle with the same area.

**Constraints:**

  * `1 <= points.length <= 10`
  * `points[i].length == 2`
  * `0 <= x_i, y_i <= 100`
  * All the given points are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: O(n^2) Approach using TreeMap and Hashmap — [`Solution3380_MaximumAreaRectangleWithPointConstraintsI.java`](./Solution3380_MaximumAreaRectangleWithPointConstraintsI.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

This algorithm calculates the maximum area of a rectangle that can be formed from a given set of points in a 2D plane.

Core Idea:

The algorithm leverages the fact that any rectangle can be defined by its left and right vertical edges. It systematically iterates through potential left edges and identifies corresponding right edges to construct valid rectangles.

Data Structures:

`xMap`: A TreeMap storing points sorted by their x-coordinates. The keys are x-coordinates, and the values are TreeSets containing the corresponding y-coordinates. This allows efficient retrieval of points with the same x-coordinate and quick identification of potential left edges.

`yMap`: A HashMap storing points sorted by their y-coordinates. The keys are y-coordinates, and the values are TreeSets containing the corresponding x-coordinates. This aids in finding potential right edges for a given left edge.

**Complexity**

- Time complexity: $$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-i/solutions/6319772/)_

```java
import java.util.*;

public class Solution3380_MaximumAreaRectangleWithPointConstraintsI {
    public int maxRectangleArea(int[][] points) {
        TreeMap<Integer, TreeSet<Integer>> xMap = new TreeMap<>();
        HashMap<Integer, TreeSet<Integer>> yMap = new HashMap<>();

        for (int[] point : points) {
            xMap.computeIfAbsent(point[0], k -> new TreeSet<>()).add(point[1]);
            yMap.computeIfAbsent(point[1], k -> new TreeSet<>()).add(point[0]);
        }

        // Traverse through all the vertical edges and try to form a valid rectangle.
        int maxArea = -1;
        for (Map.Entry<Integer, TreeSet<Integer>> x : xMap.entrySet()) {
            // Found a vertical left edge.
            if (x.getValue().size() > 1) {
                int leftEdgeX = x.getKey();
                List<Integer> y = x.getValue().stream().toList();
                // Iterate through all the vertical left edges of a rectangle for same x.
                for (int i = 1; i < y.size(); i++) {
                    Integer rightEdgeX = yMap.get(y.get(i)).higher(leftEdgeX);
                    // Check for valid rectangle.
                    if (rightEdgeX == null
                            || !rightEdgeX.equals(yMap.get(y.get(i - 1)).higher(leftEdgeX))
                            || !isValidRectangle(xMap, leftEdgeX, rightEdgeX, y.get(i - 1), y.get(i))) {
                        continue;
                    }
                    maxArea = Math.max(
                            maxArea, (rightEdgeX - leftEdgeX) * (y.get(i) - y.get(i - 1)));
                }
            }
        }
        return maxArea;
    }

    private boolean isValidRectangle(TreeMap<Integer, TreeSet<Integer>> sortedPointsX, int x1, int x2, int y1, int y2) {
        Map<Integer, TreeSet<Integer>> betweenX = sortedPointsX.subMap(x1, true, x2, true);
        int count = 0;
        for (TreeSet<Integer> ySet : betweenX.values()) {
            // Count the number of points that fall on rectangle.
            for (Integer y : ySet) {
                if (y >= y1 && y <= y2) {
                    count++;
                }
            }
        }
        // There should always be 4 right corner points given the constraints for valid
        // rectangle.
        return count == 4;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3380_MaximumAreaRectangleWithPointConstraintsITest.java`](../../../../../../test/java/leetcode/trees/lc_3380_maximum_area_rectangle_with_point_constraints_i/java/Solution3380_MaximumAreaRectangleWithPointConstraintsITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
