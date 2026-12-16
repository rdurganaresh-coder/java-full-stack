<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1779 — Find Nearest Point That Has the Same X or Y Coordinate

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1779** | 🟢 Easy | Array | [`Solution1779_FindNearestPointThatHasTheSameXOrYCoordinate.java`](./Solution1779_FindNearestPointThatHasTheSameXOrYCoordinate.java) | [Open Problem](https://leetcode.com/problems/find-nearest-point-that-has-the-same-x-or-y-coordinate/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers, `x` and `y`, which represent your current location on a Cartesian grid: `(x, y)`. You are also given an array `points` where each `points[i] = [a_i, b_i]` represents that a point exists at `(a_i, b_i)`. A point is **valid** if it shares the same x-coordinate or the same y-coordinate as your location.

Return _the index**(0-indexed)** of the **valid** point with the smallest **Manhattan distance** from your current location_. If there are multiple, return _the valid point with the**smallest** index_. If there are no valid points, return `-1`.

The **Manhattan distance** between two points `(x_1, y_1)` and `(x_2, y_2)` is `abs(x_1 - x_2) + abs(y_1 - y_2)`.

**Example 1:**
    
    
    **Input:** x = 3, y = 4, points = [[1,2],[3,1],[2,4],[2,3],[4,4]]
    **Output:** 2
    **Explanation:** Of all the points, only [3,1], [2,4] and [4,4] are valid. Of the valid points, [2,4] and [4,4] have the smallest Manhattan distance from your current location, with a distance of 1. [2,4] has the smallest index, so return 2.

**Example 2:**
    
    
    **Input:** x = 3, y = 4, points = [[3,4]]
    **Output:** 0
    **Explanation:** The answer is allowed to be on the same location as your current location.

**Example 3:**
    
    
    **Input:** x = 3, y = 4, points = [[2,3]]
    **Output:** -1
    **Explanation:** There are no valid points.

**Constraints:**

  * `1 <= points.length <= 10^4`
  * `points[i].length == 2`
  * `1 <= x, y, a_i, b_i <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1779_FindNearestPointThatHasTheSameXOrYCoordinate.java`](./Solution1779_FindNearestPointThatHasTheSameXOrYCoordinate.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Q & A**

**Q1: Why have you initialized index with -1 and not 0?**

**A1: Make the code more general. e.g., If no point has the same x or y coordinate, then we can still detect it by the return value. Otherwise, if the return value is 0, we would NOT know whether the point at index 0 is the solution or not.**

_Explanation source: [original post](https://leetcode.com/problems/find-nearest-point-that-has-the-same-x-or-y-coordinate/solutions/1859878/)_

```java
import java.util.*;

public class Solution1779_FindNearestPointThatHasTheSameXOrYCoordinate {
    public int nearestValidPoint(int x, int y, int[][] points) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1779_FindNearestPointThatHasTheSameXOrYCoordinateTest.java`](../../../../../../test/java/leetcode/arrays/lc_1779_find_nearest_point_that_has_the_same_x_or_y_coordinate/java/Solution1779_FindNearestPointThatHasTheSameXOrYCoordinateTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
