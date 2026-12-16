<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3111 — Minimum Rectangles to Cover Points

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3111** | 🟡 Medium | Array, Greedy, Sorting | [`Solution3111_MinimumRectanglesToCoverPoints.java`](./Solution3111_MinimumRectanglesToCoverPoints.java) | [Open Problem](https://leetcode.com/problems/minimum-rectangles-to-cover-points/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `points`, where `points[i] = [x_i, y_i]`. You are also given an integer `w`. Your task is to **cover** **all** the given points with rectangles.

Each rectangle has its lower end at some point `(x_1, 0)` and its upper end at some point `(x_2, y_2)`, where `x_1 <= x_2`, `y_2 >= 0`, and the condition `x_2 - x_1 <= w` **must** be satisfied for each rectangle.

A point is considered covered by a rectangle if it lies within or on the boundary of the rectangle.

Return an integer denoting the **minimum** number of rectangles needed so that each point is covered by **at least one** rectangle _._

**Note:** A point may be covered by more than one rectangle.

**Example 1:**

![](./images/lc_3111_minimum_rectangles_to_cover_points_img1.png)

**Input:** points = [[2,1],[1,0],[1,4],[1,8],[3,5],[4,6]], w = 1

**Output:** 2

**Explanation:**

The image above shows one possible placement of rectangles to cover the points:

  * A rectangle with a lower end at `(1, 0)` and its upper end at `(2, 8)`
  * A rectangle with a lower end at `(3, 0)` and its upper end at `(4, 8)`



**Example 2:**

![](./images/lc_3111_minimum_rectangles_to_cover_points_img2.png)

**Input:** points = [[0,0],[1,1],[2,2],[3,3],[4,4],[5,5],[6,6]], w = 2

**Output:** 3

**Explanation:**

The image above shows one possible placement of rectangles to cover the points:

  * A rectangle with a lower end at `(0, 0)` and its upper end at `(2, 2)`
  * A rectangle with a lower end at `(3, 0)` and its upper end at `(5, 5)`
  * A rectangle with a lower end at `(6, 0)` and its upper end at `(6, 6)`



**Example 3:**

![](./images/lc_3111_minimum_rectangles_to_cover_points_img3.png)

**Input:** points = [[2,3],[1,2]], w = 0

**Output:** 2

**Explanation:**

The image above shows one possible placement of rectangles to cover the points:

  * A rectangle with a lower end at `(1, 0)` and its upper end at `(1, 2)`
  * A rectangle with a lower end at `(2, 0)` and its upper end at `(2, 3)`



**Constraints:**

  * `1 <= points.length <= 10^5`
  * `points[i].length == 2`
  * `0 <= x_i == points[i][0] <= 10^9`
  * `0 <= y_i == points[i][1] <= 10^9`
  * `0 <= w <= 10^9`
  * All pairs `(x_i, y_i)` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3111_MinimumRectanglesToCoverPoints.java`](./Solution3111_MinimumRectanglesToCoverPoints.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Sort points by x.
Iterate all points,
if not coverd, `res++`,
update the `last` that can cover.
<br>

**Complexity**

Time `O(sort)`
Space `O(sort)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-rectangles-to-cover-points/solutions/5017171/)_

```java
import java.util.*;

public class Solution3111_MinimumRectanglesToCoverPoints {
    public int minRectanglesToCoverPoints(int[][] points, int w) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3111_MinimumRectanglesToCoverPointsTest.java`](../../../../../../test/java/leetcode/arrays/lc_3111_minimum_rectangles_to_cover_points/java/Solution3111_MinimumRectanglesToCoverPointsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
