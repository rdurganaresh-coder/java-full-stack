<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1828 — Queries on Number of Points Inside a Circle

### *Bit Manipulation & Math · Array, Math, Geometry*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1828** | 🟡 Medium | Array, Math, Geometry | [`Solution1828_QueriesOnNumberOfPointsInsideACircle.java`](./Solution1828_QueriesOnNumberOfPointsInsideACircle.java) | [Open Problem](https://leetcode.com/problems/queries-on-number-of-points-inside-a-circle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `points` where `points[i] = [x_i, y_i]` is the coordinates of the `i^th` point on a 2D plane. Multiple points can have the **same** coordinates.

You are also given an array `queries` where `queries[j] = [x_j, y_j, r_j]` describes a circle centered at `(x_j, y_j)` with a radius of `r_j`.

For each query `queries[j]`, compute the number of points **inside** the `j^th` circle. Points **on the border** of the circle are considered **inside**.

Return _an array_`answer` _, where_`answer[j]`_is the answer to the_`j^th` _query_.

**Example 1:**

![](./images/lc_1828_queries_on_number_of_points_inside_a_circle_img1.png)
    
    
    **Input:** points = [[1,3],[3,3],[5,3],[2,2]], queries = [[2,3,1],[4,3,1],[1,1,2]]
    **Output:** [3,2,2]
    **Explanation:** The points and circles are shown above.
    queries[0] is the green circle, queries[1] is the red circle, and queries[2] is the blue circle.
    

**Example 2:**

![](./images/lc_1828_queries_on_number_of_points_inside_a_circle_img2.png)
    
    
    **Input:** points = [[1,1],[2,2],[3,3],[4,4],[5,5]], queries = [[1,2,2],[2,2,2],[4,3,2],[4,3,3]]
    **Output:** [2,3,2,4]
    **Explanation:** The points and circles are shown above.
    queries[0] is green, queries[1] is red, queries[2] is blue, and queries[3] is purple.
    

**Constraints:**

  * `1 <= points.length <= 500`
  * `points[i].length == 2`
  * `0 <= x_​​​​​​i, y_​​​​​​i <= 500`
  * `1 <= queries.length <= 500`
  * `queries[j].length == 3`
  * `0 <= x_j, y_j <= 500`
  * `1 <= r_j <= 500`
  * All coordinates are integers.



**Follow up:** Could you find the answer for each query in better complexity than `O(n)`?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1828_QueriesOnNumberOfPointsInsideACircle.java`](./Solution1828_QueriesOnNumberOfPointsInsideACircle.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Easiest approach we see is using brute force for each query we\'ll iterate over all points and find weather particular point is in circle or not this will take O(n) time for each Query

Follow Up Solution
To reduce comparisons we can think of that in each query we are serching points by comparing each and every point with central point and by this argument first intution comes in mind to fasten every searching we use binary search.

1. Sort points array on basis of one axis either x or y (here we are using x axis)
2. For each query:
\ta.  Now if we find the first point fp which is coming inside or on boundry of circle on the x axis then we won\'t need to iterate other points (it\'s saving our extra comparison)
\tb. Because points array is sorted on the basis of x-axis so we just need to iterate from fp point to untill we get out from the circle (we can imagine like we are travelling on parallel line of x-axis that is intersecting centre point of circle)
\tc. now we can just compare point with centre point to know weather it\'s inside or outside.

C++   CODE --

JAVA CODE --

It won\'t reduce our time complexity from O(n) to smaller because to count we have to compare points in certain search space but in above code we are reducing our search space so it will definately speed up with above optimizations.

Improvements or suggestions would be highly appreciated in comments :)

_Explanation source: [original post](https://leetcode.com/problems/queries-on-number-of-points-inside-a-circle/solutions/1206199/)_

```java
import java.util.*;

public class Solution1828_QueriesOnNumberOfPointsInsideACircle {
    public int[] countPoints(int[][] points, int[][] queries) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1828_QueriesOnNumberOfPointsInsideACircleTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1828_queries_on_number_of_points_inside_a_circle/java/Solution1828_QueriesOnNumberOfPointsInsideACircleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
