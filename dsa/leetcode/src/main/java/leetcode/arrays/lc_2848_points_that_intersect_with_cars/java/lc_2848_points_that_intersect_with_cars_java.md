<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2848 — Points That Intersect With Cars

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2848** | 🟢 Easy | Array, Hash Table, Prefix Sum | [`Solution2848_PointsThatIntersectWithCars.java`](./Solution2848_PointsThatIntersectWithCars.java) | [Open Problem](https://leetcode.com/problems/points-that-intersect-with-cars/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `nums` representing the coordinates of the cars parking on a number line. For any index `i`, `nums[i] = [start_i, end_i]` where `start_i` is the starting point of the `i^th` car and `end_i` is the ending point of the `i^th` car.

Return _the number of integer points on the line that are covered with**any part** of a car._

**Example 1:**
    
    
    **Input:** nums = [[3,6],[1,5],[4,7]]
    **Output:** 7
    **Explanation:** All the points from 1 to 7 intersect at least one car, therefore the answer would be 7.
    

**Example 2:**
    
    
    **Input:** nums = [[1,3],[5,8]]
    **Output:** 7
    **Explanation:** Points intersecting at least one car are 1, 2, 3, 5, 6, 7, 8. There are a total of 7 points, therefore the answer would be 7.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `nums[i].length == 2`
  * `1 <= start_i <= end_i <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2848_PointsThatIntersectWithCars.java`](./Solution2848_PointsThatIntersectWithCars.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. In the constraints section, we are told the max length of the array will be 100.
2. Using that information we can build an array (`line`) to help track the **start** and **end** points of the car.
3. The array `line`, will be set to a fixed size of **102**.  This will help translate the `start` and `end points` to the correct index location.
3. The `start point` will be marked in the array by incrementing its count by 1.
4. The (`end point + 1`) will be marked by decrementing its count by 1.
5. Once all the points have been added to the array, we will fill the space in between points. `line[i] += line[i - 1]`
6. After we do so, we can check the number of points on the line.
7. A point will be on the line if its `line[index] != 0`.

**Example**

1. Constraint for example: `nums.length <= 10`
2. nums: `[[2, 4], [5,9]`
3. line array = `[0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]`
4. point = `[2, 4]`
5. line array = `[0, 0, 1, 0, 0, -1, 0, 0, 0, 0, 0, 0]`
6. point = `[5, 9]`
7. line array = `[0, 0, 1, 0, 0, 0, 0, 0, 0, 0, -1, 0]`
8. line array = `[0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0]`
9. points on line = `8`

**Complexity**

- Time complexity: $$O(N)$$, $$N$$ is the number of coordinates
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/points-that-intersect-with-cars/solutions/4233066/)_

```java
import java.util.*;

public class Solution2848_PointsThatIntersectWithCars {
    public int numberOfPoints(List<List<Integer>> nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2848_PointsThatIntersectWithCarsTest.java`](../../../../../../test/java/leetcode/arrays/lc_2848_points_that_intersect_with_cars/java/Solution2848_PointsThatIntersectWithCarsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
