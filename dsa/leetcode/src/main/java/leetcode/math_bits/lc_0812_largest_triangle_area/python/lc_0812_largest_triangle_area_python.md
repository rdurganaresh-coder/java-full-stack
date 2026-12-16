[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #812 — Largest Triangle Area (Python)

## 📖 Problem Statement

Given an array of points on the **X-Y** plane `points` where `points[i] = [x_i, y_i]`, return _the area of the largest triangle that can be formed by any three different points_. Answers within `10^-5` of the actual answer will be accepted.

**Example 1:**

![](../java/images/lc_0812_largest_triangle_area_img1.png)
    
    
    **Input:** points = [[0,0],[0,1],[1,0],[0,2],[2,0]]
    **Output:** 2.00000
    **Explanation:** The five points are shown in the above figure. The red triangle is the largest.
    

**Example 2:**
    
    
    **Input:** points = [[1,0],[0,0],[0,1]]
    **Output:** 0.50000
    

**Constraints:**

  * `3 <= points.length <= 50`
  * `-50 <= x_i, y_i <= 50`
  * All the given points are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0812_LargestTriangleArea_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0812_largest_triangle_area/Solution0812_LargestTriangleArea_Approach1_test.py) · [`Solution0812_LargestTriangleArea_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0812_largest_triangle_area/Solution0812_LargestTriangleArea_Approach2_test.py) · [`Solution0812_LargestTriangleArea_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0812_largest_triangle_area/Solution0812_LargestTriangleArea_Approach3_test.py)

### 🐍 Python 1: Clean & Simple ✅ | Beats 100% 🚀 | One-Liner Py💡 | Efficient ⚡ | Easy Explanation 🧠 — [`Solution0812_LargestTriangleArea_Approach1.py`](./Solution0812_LargestTriangleArea_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem asks us to find the largest possible triangle area from a set of points. We need to consider all possible combinations of 3 points and calculate their triangle areas, keeping track of the maximum. The area calculation uses the shoelace formula (cross product method) which works for any three points in 2D space.

**Approach**

We'll use a triple nested loop with geometric area calculation:
1. **Triple combination generation**: Use three nested loops to generate all possible point triplets
2. **Coordinate extraction**: Extract x and y coordinates for each of the three points
3. **Shoelace formula application**: Use the determinant formula: Area = 0.5 × |x1(y2-y3) + x2(y3-y1) + x3(y1-y2)|
4. **Maximum tracking**: Compare each calculated area with the current maximum
5. **Absolute value**: Ensure positive area regardless of point orientation

This approach guarantees finding the optimal solution by exhaustively checking all possible triangles.

**Complexity**

- Time complexity: $$O(n^3)$$
  Where n is the number of points, as we examine all possible combinations of 3 points.

- Space complexity: $$O(1)$$
  We only use constant extra space for coordinate variables and area calculations.

**Code (My approach)**

**Code (Clean version)**

**Code (Optimised and Beats 100%)**

**Code (Optimised One Liner)**

_Explanation source: [original post](https://leetcode.com/problems/largest-triangle-area/solutions/7227033/)_

```python
class Solution0812_LargestTriangleArea_Approach1(object):
    def largestTriangleArea(self, points):
        length = len(points)
        area = 0
        for i in range(length):
            for j in range(i, length):
                for k in range (j, length):
                    x1 = points[i][0]
                    x2 = points[j][0]
                    x3 = points[k][0]

                    y1 = points[i][1]
                    y2 = points[j][1]
                    y3 = points[k][1]

                    area = max(abs(0.5 * (x1*(y2-y3) + x2*(y3 - y1) + x3*(y1-y2))), area)
        return area
```

### 🐍 Python 2: Triangle area formula-> convex Hull||beats 100% — [`Solution0812_LargestTriangleArea_Approach2.py`](./Solution0812_LargestTriangleArea_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Let $P_i=(a_0, a_1), P_j=(b_0, b_1), P_k＝(c_0, c_1)$ be the the coordinates for the vertices of the triangle. The area is
$\frac{|(b_0-a_0)(c_1-a_1)-(b_1-a_1)(c_0-a_0)|}{2}$ which is the in fact the half of the absolute value for the determinant of the vectors $P_j-P_i$ & $P_k-P_i$ (or cross product?); that I learned from the school Math.

Since several people gave comments on Hull convex, let me implement also a solution using Convex hull.
**Approach**

<!-- Describe your approach to solving the problem. -->
Triple loop computes the formula given above & finds the max area.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n^3)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ 0ms**

**Notes on Convex hull**

Convex hull is a good idea & comes from algorithms on Geometry. It finds the points on the boundary of the convex polygon( All points are inside of this convex polygon); the rest is to do the same thing as a trple loop over these points.

There are several different algoithms which are far beyond as marked "easy".
https://en.wikipedia.org/wiki/Convex_hull_algorithms
One doable method is so-called "Monotone chain" (https://en.wikibooks.org/wiki/Algorithm_Implementation/Geometry/Convex_hull/Monotone_chain)

**Code using Convex Hull |0ms**

_Explanation source: [original post](https://leetcode.com/problems/largest-triangle-area/solutions/7226791/)_

```python
class Solution0812_LargestTriangleArea_Approach2:
    def largestTriangleArea(self, points: List[List[int]]) -> float:
        n=len(points)
        maxA=0
        for i in range(n-2):
            a0, a1=points[i]
            for j in range(i+1, n-1):
                b0, b1=points[j]
                for k in range(j+1, n):
                    c0, c1=points[k]
                    area=(b0-a0)*(c1-a1)-(b1-a1)*(c0-a0)
                    maxA=max(maxA, abs(area))
        return 0.5*maxA
```

### 🐍 Python 3: Most Easiest With 2 Aprroaches || beats 100% || JAVA,C++,PYTHON — [`Solution0812_LargestTriangleArea_Approach3.py`](./Solution0812_LargestTriangleArea_Approach3.py)

#### 📝 Explanation

**Intuition**

We need to find the maximum area of a triangle formed by any 3 points.
A direct way is to check every triplet of points and calculate the area.
Using **Heron’s formula**:
- For sides `a, b, c`
- Semi-perimeter: `S = (a+b+c)/2`
- Area = `√(S * (S-a) * (S-b) * (S-c))`

**Approach**

1. Iterate over all combinations of 3 points `(i, j, k)`.
2. Compute the pairwise distances:
   - `a = dist(points[i], points[j])`
   - `b = dist(points[j], points[k])`
   - `c = dist(points[k], points[i])`
3. Use **Heron’s formula** to calculate the triangle area.
4. Track the maximum area encountered.
5. Return the maximum area.

**Complexity**

- **Time Complexity:** `O(n^3)` → we check every triplet.
- **Space Complexity:** `O(1)` → only a few variables are used.

**Code (Java)**

**Approach2**

1. Loop through all triplets of points `(i, j, k)`.
2. Apply the Shoelace Formula to compute the area.
3. Track the maximum area encountered.
4. Return the maximum area.

**Complexity**

- **Time Complexity:** `O(n^3)` (check all triplets).
- **Space Complexity:** `O(1)` (only variables used).

---

_Explanation source: [original post](https://leetcode.com/problems/largest-triangle-area/solutions/7227436/)_

```python
import math
from typing import List

class Solution0812_LargestTriangleArea_Approach3:
    def largestTriangleArea(self, points: List[List[int]]) -> float:
        def getDist(p1, p2):
            dx = p1[0] - p2[0]
            dy = p1[1] - p2[1]
            return math.sqrt(dx * dx + dy * dy)

        max_area = 0.0
        n = len(points)

        for i in range(n):
            for j in range(i + 1, n):
                for k in range(j + 1, n):
                    a = getDist(points[i], points[j])
                    b = getDist(points[j], points[k])
                    c = getDist(points[k], points[i])

                    S = (a + b + c) / 2.0

                    radicand = S * (S - a) * (S - b) * (S - c)
                    radicand = max(0.0, radicand)  # safeguard

                    area = math.sqrt(radicand)
                    max_area = max(max_area, area)

        return max_area
```
