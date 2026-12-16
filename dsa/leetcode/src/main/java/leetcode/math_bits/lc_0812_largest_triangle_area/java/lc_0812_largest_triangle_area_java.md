<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #812 — Largest Triangle Area

### *Bit Manipulation & Math · Array, Math, Geometry, Polygons*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#812** | 🟢 Easy | Array, Math, Geometry, Polygons | [`Solution0812_LargestTriangleArea_Approach1.java`](./Solution0812_LargestTriangleArea_Approach1.java) · [`Solution0812_LargestTriangleArea_Approach2.java`](./Solution0812_LargestTriangleArea_Approach2.java) · [`Solution0812_LargestTriangleArea_Approach3.java`](./Solution0812_LargestTriangleArea_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-triangle-area/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of points on the **X-Y** plane `points` where `points[i] = [x_i, y_i]`, return _the area of the largest triangle that can be formed by any three different points_. Answers within `10^-5` of the actual answer will be accepted.

**Example 1:**

![](./images/lc_0812_largest_triangle_area_img1.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Clean & Simple ✅ | Beats 100% 🚀 | One-Liner Py💡 | Efficient ⚡ | Easy Explanation 🧠 — [`Solution0812_LargestTriangleArea_Approach1.java`](./Solution0812_LargestTriangleArea_Approach1.java)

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

```java
import java.util.*;

public class Solution0812_LargestTriangleArea_Approach1 {
    public double largestTriangleArea(int[][] points) {
        double maxArea = 0.0;
        int n = points.length;
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                for (int k = j + 1; k < n; ++k) {
                    int x1 = points[i][0], y1 = points[i][1];
                    int x2 = points[j][0], y2 = points[j][1];
                    int x3 = points[k][0], y3 = points[k][1];
                    double area = 0.5 * Math.abs(x1*(y2 - y3) + x2*(y3 - y1) + x3*(y1 - y2));
                    maxArea = Math.max(maxArea, area);
                }
            }
        }
        return maxArea;
    }
}
```

### 💡 Approach 2: Most Easiest With 2 Aprroaches || beats 100% || JAVA,C++,PYTHON — [`Solution0812_LargestTriangleArea_Approach2.java`](./Solution0812_LargestTriangleArea_Approach2.java)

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

```java
import java.util.*;

public class Solution0812_LargestTriangleArea_Approach2 {
    public double largestTriangleArea(int[][] points) {
        double maxArea = 0;
        int n = points.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    // Calculate side lengths of the triangle
                    double a = getDist(points[i], points[j]);
                    double b = getDist(points[j], points[k]);
                    double c = getDist(points[k], points[i]);

                    // Semi-perimeter
                    double S = (a + b + c) / 2.0;

                    // Heron's formula: Area^2 = S(S-a)(S-b)(S-c)
                    double radicand = S * (S - a) * (S - b) * (S - c);

                    // Numerical safeguard: avoid negative due to floating-point precision
                    radicand = Math.max(0.0, radicand);

                    double area = Math.sqrt(radicand);

                    // Track the maximum area
                    maxArea = Math.max(maxArea, area);
                }
            }
        }
        return maxArea;
    }

    // Helper method to compute Euclidean distance between two points
    private double getDist(int[] p1, int[] p2) {
        int dx = p1[0] - p2[0];
        int dy = p1[1] - p2[1];
        return Math.sqrt(dx * dx + dy * dy);
    }
```

### 💡 Approach 3: A detailed Shoelace Formula explanation | Multiple Languages ✅ — [`Solution0812_LargestTriangleArea_Approach3.java`](./Solution0812_LargestTriangleArea_Approach3.java)

#### 📝 Explanation

**Intuition**

> *Finding the largest triangle from a set of points is like being a treasure hunter - you need to check every possible combination of 3 points to find the *golden triangle*!* 💡

We are asked to find the **largest possible triangle area** formed by any three points from a set. The key here is that the number of points is small (at most 50), so a brute force solution is not only acceptable but also straightforward.

The area of a triangle given three points can be found using the **shoelace formula** (determinant method). For points $A(x_1, y_1), B(x_2, y_2), C(x_3, y_3)$, the area is:

$$
Area = \frac{1}{2} \Big| x_1(y_2 - y_3) + x_2(y_3 - y_1) + x_3(y_1 - y_2) \Big|
$$

This works for all triangles (even degenerate ones where the area is zero).

The key insight here is that we can use the **Shoelace Formula** (also called the surveyor's formula) to calculate the area of any triangle given three points. It's like having a magical ruler that works with coordinates.

---

**Approach**

**Brute Force Idea (The Only Way!)**

* Loop over all combinations of three points.
* Use the shoelace formula to compute the area.
* Keep track of the maximum.

**Why this works well?**

* Number of triplets: $\binom{50}{3} = 19600$, which is totally fine.
* No need for fancy geometry tricks.

Since we have at most 50 points, and we need to find the largest triangle, there's really only one solid approach: **try all possible combinations of 3 points**.

Here's the flow of our algorithm:

**The Shoelace Formula Magic ✨**

For three points $$A(x₁,y₁)$$, $$B(x₂,y₂)$$, $$C(x₃,y₃)$$, the area is:

>$$Area = \frac{1}{2} |x_1(y_2 - y_3) + x_2(y_3 - y_1) + x_3(y_1 - y_2)|$$

Why does this work? Think of it as a clever way to calculate the area using cross products in 2D space!

**Step-by-Step Breakdown**

1. **Triple Loop Structure**: We use three nested loops to generate all combinations

2. **Area Calculation**: Apply the shoelace formula for each triplet

3. **Track Maximum**: Keep updating our answer with the largest area found

**Test Cases Walkthrough**

**Test Case 1**: `points = [[0,0],[0,1],[1,0],[0,2],[2,0]]`

**Test Case 2**: `points = [[1,0],[0,0],[0,1]]`

<!-- ### Visual Flow

 -->

---

<!-- # Complexity

* Time complexity: $O(n^3)$ because we check all triplets.
* Space complexity: $O(1)$, we just track a max. -->

**Complexity**

- **Time complexity**: $$O(n^3)$$
  - We have three nested loops, each running up to n times
  - With the constraint that `n ≤ 50`, this gives us at most 125,000 operations - totally manageable!

- **Space complexity**: $$O(1)$$
  - We only use a few variables to store the current maximum area and loop indices
  - No additional data structures needed

<!-- ---

**Example Walkthrough**

Input:

Some candidate triangles:

* (0,0), (0,1), (1,0) → area = 0.5
* (0,0), (0,2), (2,0) → area = 2.0 (this is the max)

Output:

 -->
---

_Explanation source: [original post](https://leetcode.com/problems/largest-triangle-area/solutions/7227075/)_

```java
import java.util.*;

public class Solution0812_LargestTriangleArea_Approach3 {
    public double largestTriangleArea(int[][] p) {
        double ans = 0;
        int n = p.length;
        // brute force all triplets
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                for (int k = j+1; k < n; k++) {
                    int x1 = p[i][0], y1 = p[i][1];
                    int x2 = p[j][0], y2 = p[j][1];
                    int x3 = p[k][0], y3 = p[k][1];
                    // shoelace formula
                    double area = 0.5 * Math.abs(
                        x1*(y2-y3) + x2*(y3-y1) + x3*(y1-y2)
                    );
                    ans = Math.max(ans, area);
                }
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0812_LargestTriangleArea_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0812_largest_triangle_area/java/Solution0812_LargestTriangleArea_Approach1Test.java)
- [`Solution0812_LargestTriangleArea_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0812_largest_triangle_area/java/Solution0812_LargestTriangleArea_Approach2Test.java)
- [`Solution0812_LargestTriangleArea_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0812_largest_triangle_area/java/Solution0812_LargestTriangleArea_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
