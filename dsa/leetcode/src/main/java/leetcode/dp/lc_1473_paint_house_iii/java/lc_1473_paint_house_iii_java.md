<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1473 — Paint House III

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1473** | 🔴 Hard | Array, Dynamic Programming | [`Solution1473_PaintHouseIii.java`](./Solution1473_PaintHouseIii.java) | [Open Problem](https://leetcode.com/problems/paint-house-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a row of `m` houses in a small city, each house must be painted with one of the `n` colors (labeled from `1` to `n`), some houses that have been painted last summer should not be painted again.

A neighborhood is a maximal group of continuous houses that are painted with the same color.

  * For example: `houses = [1,2,2,3,3,2,1,1]` contains `5` neighborhoods `[{1}, {2,2}, {3,3}, {2}, {1,1}]`.



Given an array `houses`, an `m x n` matrix `cost` and an integer `target` where:

  * `houses[i]`: is the color of the house `i`, and `0` if the house is not painted yet.
  * `cost[i][j]`: is the cost of paint the house `i` with the color `j + 1`.



Return _the minimum cost of painting all the remaining houses in such a way that there are exactly_ `target` _neighborhoods_. If it is not possible, return `-1`.

**Example 1:**
    
    
    **Input:** houses = [0,0,0,0,0], cost = [[1,10],[10,1],[10,1],[1,10],[5,1]], m = 5, n = 2, target = 3
    **Output:** 9
    **Explanation:** Paint houses of this way [1,2,2,1,1]
    This array contains target = 3 neighborhoods, [{1}, {2,2}, {1,1}].
    Cost of paint all houses (1 + 1 + 1 + 1 + 5) = 9.
    

**Example 2:**
    
    
    **Input:** houses = [0,2,1,2,0], cost = [[1,10],[10,1],[10,1],[1,10],[5,1]], m = 5, n = 2, target = 3
    **Output:** 11
    **Explanation:** Some houses are already painted, Paint the houses of this way [2,2,1,2,2]
    This array contains target = 3 neighborhoods, [{2,2}, {1}, {2,2}]. 
    Cost of paint the first and last house (10 + 1) = 11.
    

**Example 3:**
    
    
    **Input:** houses = [3,1,2,3], cost = [[1,1,1],[1,1,1],[1,1,1],[1,1,1]], m = 4, n = 3, target = 3
    **Output:** -1
    **Explanation:** Houses are already painted with a total of 4 neighborhoods [{3},{1},{2},{3}] different of target = 3.
    

**Constraints:**

  * `m == houses.length == cost.length`
  * `n == cost[i].length`
  * `1 <= m <= 100`
  * `1 <= n <= 20`
  * `1 <= target <= m`
  * `0 <= houses[i] <= n`
  * `1 <= cost[i][j] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1473_PaintHouseIii.java`](./Solution1473_PaintHouseIii.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Recursive Step 1(Paint job for house #1) : Choose a color(0, 1, 2.. n) -> start painting house #1. At the end of 1 recursion, we will have 1 neighborhood
Recursive Step 2 (Paint job for house #2): Choose a color(0, 1, 2.. n) -> If this color is same as the last color, we don\'t create a neighbourhood, otherwise we create one. At the end of 2nd recursion, we will  either have 1 neighborhood or 2 neighborhoods based on the color we chose.
.
.
.
Recursive Step #m (Paint job for house #m): If we painted all houses with requested # of neighbours, good. Otherwise return MAX.

Time Complexity: There are (m * n * target) states with n operation(choosing a color for house m) in each of them. Therefore time complexity is

_Explanation source: [original post](https://leetcode.com/problems/paint-house-iii/solutions/674305/)_

```java
import java.util.*;

public class Solution1473_PaintHouseIii {
    public int minCost(int[] houses, int[][] cost, int m, int n, int target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1473_PaintHouseIiiTest.java`](../../../../../../test/java/leetcode/dp/lc_1473_paint_house_iii/java/Solution1473_PaintHouseIiiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
