<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #3102 — Minimize Manhattan Distances

### *Design & Data Structures · Array, Math, Geometry, Sorting, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3102** | 🔴 Hard | Array, Math, Geometry, Sorting, Ordered Set | [`Solution3102_MinimizeManhattanDistances.java`](./Solution3102_MinimizeManhattanDistances.java) | [Open Problem](https://leetcode.com/problems/minimize-manhattan-distances/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `points` representing integer coordinates of some points on a 2D plane, where `points[i] = [x_i, y_i]`.

The distance between two points is defined as their Manhattan distance.

Return _the**minimum** possible value for **maximum** distance between any two points by removing exactly one point_.

**Example 1:**

**Input:** points = [[3,10],[5,15],[10,2],[4,4]]

**Output:** 12

**Explanation:**

The maximum distance after removing each point is the following:

  * After removing the 0^th point the maximum distance is between points (5, 15) and (10, 2), which is `|5 - 10| + |15 - 2| = 18`.
  * After removing the 1^st point the maximum distance is between points (3, 10) and (10, 2), which is `|3 - 10| + |10 - 2| = 15`.
  * After removing the 2^nd point the maximum distance is between points (5, 15) and (4, 4), which is `|5 - 4| + |15 - 4| = 12`.
  * After removing the 3^rd point the maximum distance is between points (5, 15) and (10, 2), which is `|5 - 10| + |15 - 2| = 18`.



12 is the minimum possible maximum distance between any two points after removing exactly one point.

**Example 2:**

**Input:** points = [[1,1],[1,1],[1,1]]

**Output:** 0

**Explanation:**

Removing any of the points results in the maximum distance between any two points of 0.

**Constraints:**

  * `3 <= points.length <= 10^5`
  * `points[i].length == 2`
  * `1 <= points[i][0], points[i][1] <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3102_MinimizeManhattanDistances.java`](./Solution3102_MinimizeManhattanDistances.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

First solve a smaller problem. Given an array of points, how can we find the maximum Manhattan distance between any pair of points, and their indices? Keep in mind that checking all possible pairs in $O(n^2)$ time is not feasible.

Let\'s write the formula for Manhattan distance:

$$
\\text{Manhattan}(P_i, P_j) = \\vert x_i-x_j \\vert + \\vert y_i-y_j \\vert$$

$$=
\\begin{cases}
x_i-x_j + y_i-y_j & \\text{if } x_i \\ge x_j \\text{ and } y_i \\ge y_j \\\\
x_i-x_j - y_i+y_j & \\text{if } x_i \\ge x_j \\text{ and } y_i < y_j \\\\
-x_i+x_j + y_i-y_j & \\text{if } x_i < x_j \\text{ and } y_i \\ge y_j \\\\
-x_i+x_j - y_i+y_j & \\text{if } x_i < x_j \\text{ and } y_i < y_j
\\end{cases}
$$

Rearranging the terms such that $i$s are together and $j$s are together:

$$
=
\\begin{cases}
(x_i + y_i) - (x_j + y_j) & \\text{if } x_i \\ge x_j \\text{ and } y_i \\ge y_j \\\\
(x_i - y_i) - (x_j - y_j) & \\text{if } x_i \\ge x_j \\text{ and } y_i < y_j \\\\
-(x_i - y_i) + (x_j - y_j) & \\text{if } x_i < x_j \\text{ and } y_i \\ge y_j \\\\
-(x_i + y_i) + (x_j + y_j) & \\text{if } x_i < x_j \\text{ and } y_i < y_j
\\end{cases}
$$

Looking at the formula above, let\'s define two variables:

$$
\\text{sum}_i = s_i = x_i + y_i \\\\
\\text{diff}_i = d_i = x_i - y_i
$$

Rewriting the formula:

$$
=
\\begin{cases}
s_i - s_j & \\text{if } x_i \\ge x_j \\text{ and } y_i \\ge y_j \\\\
d_i - d_j & \\text{if } x_i \\ge x_j \\text{ and } y_i < y_j \\\\
-d_i + d_j & \\text{if } x_i < x_j \\text{ and } y_i \\ge y_j \\\\
-s_i + s_j & \\text{if } x_i < x_j \\text{ and } y_i < y_j
\\end{cases}
$$

Hence, maximum Manhattan distance can be found if we try to maximize the following formula:

$$
\\displaystyle\\max_{i,j} \\text{Manhattan}(P_i, P_j) = \\displaystyle\\max_{i, j} \\left(\\max(\\vert s_i-s_j\\vert, \\vert d_i-d_j\\vert)\\right)
$$

So, if we make separate arrays of `sums` and `differences`, then maximum Manhattan distance will be the larger of the
1. Difference between maximum of `sums` and minimum of `sums`, and
2. Difference between maximum of `differences` and minimum of `differences`.

$$
\\displaystyle\\max_{i,j} \\text{Manhattan}(P_i, P_j) = \\max(s_{imax} - s_{imin}, d_{imax} - d_{imin})
$$

Now, coming back to the original problem, suppose we have found maximum Manhattan distance without removing anything and the maximum is for indices $mi$ and $mj$.

**This maximum Manhattan distance will not change if we are removing anything other than $mi$ and $mj$.** So, you already have the answer for maximum Manhattan distance for $n-2$ possible removals.

For the remaining 2 cases, we can first remove $mi$ and calculate maximum Manhttan distance again. Then we can insert back $mi$ and remove $mj$ and calculate maximum Manhattan distance again.

Final answer will be the minimum of these 3 possibilities.

As pointed by [@intelliCode](/intelliCode), we can remove first case where we didn\'t removed $mi$ and $mj$ (answer of $n-2$ possible removals).

From the image, we can see that if we removed any of $mi$ or $mj$, then maximum Manhattan distance will only decrease as farthest points will be closer. And we are interested in finding the minimum, so we can safely ignore the first case.

**Complexity**

- Time complexity: $O(n)$
- Space complexity: $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/minimize-manhattan-distances/solutions/4949614/)_

```java
import java.util.*;

public class Solution3102_MinimizeManhattanDistances {
    public int minimumDistance(int[][] points) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3102_MinimizeManhattanDistancesTest.java`](../../../../../../test/java/leetcode/design/lc_3102_minimize_manhattan_distances/java/Solution3102_MinimizeManhattanDistancesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
