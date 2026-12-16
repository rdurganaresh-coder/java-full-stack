<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1637 — Widest Vertical Area Between Two Points Containing No Points

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1637** | 🟢 Easy | Array, Sorting | [`Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach1.java`](./Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach1.java) · [`Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach2.java`](./Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach2.java) | [Open Problem](https://leetcode.com/problems/widest-vertical-area-between-two-points-containing-no-points/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given `n` `points` on a 2D plane where `points[i] = [x_i, y_i]`, Return _the**widest vertical area** between two points such that no points are inside the area._

A **vertical area** is an area of fixed-width extending infinitely along the y-axis (i.e., infinite height). The **widest vertical area** is the one with the maximum width.

Note that points **on the edge** of a vertical area **are not** considered included in the area.

**Example 1:**

![](./images/lc_1637_widest_vertical_area_between_two_points_containing_no_points_img1.png)​ 
    
    
    **Input:** points = [[8,7],[9,9],[7,4],[9,7]]
    **Output:** 1
    **Explanation:** Both the red and the blue area are optimal.
    

**Example 2:**
    
    
    **Input:** points = [[3,1],[9,0],[1,0],[1,4],[5,3],[8,8]]
    **Output:** 3
    

**Constraints:**

  * `n == points.length`
  * `2 <= n <= 10^5`
  * `points[i].length == 2`
  * `0 <= x_i, y_i <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach1.java`](./Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---
**Intuition**

**The problem asks for the widest vertical area between two points on a 2D plane. To find this, we can sort the given points based on their x-coordinates. After sorting, we can iterate through the sorted points and calculate the horizontal distance between consecutive points. The maximum of these distances will be the widest vertical area.**

---

**Approach**

 1. #### Sort the points based on their x-coordinates.
 2. #### Initialize a variable `max_width` to store the maximum width.
 3. #### Iterate through the sorted points starting from index 1.
 4. #### For each pair of consecutive points, calculate the width by subtracting the x-coordinate of the previous point from the x-coordinate of the current point.
 5. #### Update `max_width` with the maximum of its current value and the calculated width.
 6. #### After the iteration, `max_width` will contain the result.
---
**Complexity**

- ### Time complexity:
**$$O(n * log(n))$$ due to the sorting operation, where n is the number of points.**

- ### Space complexity:
**$$O(1)$$ as we use a constant amount of space for variables.**

---

_Explanation source: [original post](https://leetcode.com/problems/widest-vertical-area-between-two-points-containing-no-points/solutions/4432715/)_

```java
import java.util.*;

public class Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach1 {
    public int maxWidthOfVerticalArea(int[][] points) {
        Arrays.sort(points, (a, b) -> Integer.compare(a[0], b[0]));
        
        int ans = 0;
        for (int i = 1; i < points.length; i++) {
            ans = Math.max(ans, points[i][0] - points[i - 1][0]);
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach2.java`](./Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach2.java)

```java
import java.util.*;

/*--------------------------------
  Time Complexity: O(nlog(n))
  Space Complexity: O(1) 
---------------------------------*/  
public class Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach2 {
    public int maxWidthOfVerticalArea(int[][] points) {
        Arrays.sort(points, (p1, p2) -> p1[0] - p2[0]);

        int res = 0;
        for(int i = 1; i < points.length; i++){
            res = Math.max(res, points[i][0] - points[i-1][0]);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1637_widest_vertical_area_between_two_points_containing_no_points/java/Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach1Test.java)
- [`Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1637_widest_vertical_area_between_two_points_containing_no_points/java/Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
