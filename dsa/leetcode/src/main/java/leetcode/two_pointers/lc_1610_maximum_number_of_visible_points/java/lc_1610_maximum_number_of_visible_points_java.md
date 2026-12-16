<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1610 — Maximum Number of Visible Points

### *Sliding Window & Two Pointers · Array, Math, Geometry, Sliding Window, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1610** | 🔴 Hard | Array, Math, Geometry, Sliding Window, Sorting | [`Solution1610_MaximumNumberOfVisiblePoints.java`](./Solution1610_MaximumNumberOfVisiblePoints.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-visible-points/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `points`, an integer `angle`, and your `location`, where `location = [pos_x, pos_y]` and `points[i] = [x_i, y_i]` both denote **integral coordinates** on the X-Y plane.

Initially, you are facing directly east from your position. You **cannot move** from your position, but you can **rotate**. In other words, `pos_x` and `pos_y` cannot be changed. Your field of view in **degrees** is represented by `angle`, determining how wide you can see from any given view direction. Let `d` be the amount in degrees that you rotate counterclockwise. Then, your field of view is the **inclusive** range of angles `[d - angle/2, d + angle/2]`.

Your browser does not support the video tag or this video format.

You can **see** some set of points if, for each point, the **angle** formed by the point, your position, and the immediate east direction from your position is **in your field of view**.

There can be multiple points at one coordinate. There may be points at your location, and you can always see these points regardless of your rotation. Points do not obstruct your vision to other points.

Return _the maximum number of points you can see_.

**Example 1:**

![](./images/lc_1610_maximum_number_of_visible_points_img1.png)
    
    
    **Input:** points = [[2,1],[2,2],[3,3]], angle = 90, location = [1,1]
    **Output:** 3
    **Explanation:** The shaded region represents your field of view. All points can be made visible in your field of view, including [3,3] even though [2,2] is in front and in the same line of sight.
    

**Example 2:**
    
    
    **Input:** points = [[2,1],[2,2],[3,4],[1,1]], angle = 90, location = [1,1]
    **Output:** 4
    **Explanation:** All points can be made visible in your field of view, including the one at your location.
    

**Example 3:**

![](./images/lc_1610_maximum_number_of_visible_points_img2.png)
    
    
    **Input:** points = [[1,0],[2,1]], angle = 13, location = [1,1]
    **Output:** 1
    **Explanation:** You can only see one of the two points, as shown above.
    

**Constraints:**

  * `1 <= points.length <= 10^5`
  * `points[i].length == 2`
  * `location.length == 2`
  * `0 <= angle < 360`
  * `0 <= pos_x, pos_y, x_i, y_i <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1610_MaximumNumberOfVisiblePoints.java`](./Solution1610_MaximumNumberOfVisiblePoints.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Sliding window as piece of pie. &#127856;

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-visible-points/solutions/1135124/)_

```java
import java.util.*;

public class Solution1610_MaximumNumberOfVisiblePoints {
    public int visiblePoints(List<List<Integer>> points, int angle, List<Integer> location) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1610_MaximumNumberOfVisiblePointsTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1610_maximum_number_of_visible_points/java/Solution1610_MaximumNumberOfVisiblePointsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
