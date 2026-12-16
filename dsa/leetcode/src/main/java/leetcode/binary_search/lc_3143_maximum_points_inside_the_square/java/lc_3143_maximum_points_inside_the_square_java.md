<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3143 — Maximum Points Inside the Square

### *Binary Search · Array, Hash Table, String, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3143** | 🟡 Medium | Array, Hash Table, String, Binary Search, Sorting | [`Solution3143_MaximumPointsInsideTheSquare.java`](./Solution3143_MaximumPointsInsideTheSquare.java) | [Open Problem](https://leetcode.com/problems/maximum-points-inside-the-square/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D**** array `points` and a string `s` where, `points[i]` represents the coordinates of point `i`, and `s[i]` represents the **tag** of point `i`.

A **valid** square is a square centered at the origin `(0, 0)`, has edges parallel to the axes, and **does not** contain two points with the same tag.

Return the **maximum** number of points contained in a **valid** square.

Note:

  * A point is considered to be inside the square if it lies on or within the square's boundaries.
  * The side length of the square can be zero.



**Example 1:**

![](./images/lc_3143_maximum_points_inside_the_square_img1.png)

**Input:** points = [[2,2],[-1,-2],[-4,4],[-3,1],[3,-3]], s = "abdca"

**Output:** 2

**Explanation:**

The square of side length 4 covers two points `points[0]` and `points[1]`.

**Example 2:**

![](./images/lc_3143_maximum_points_inside_the_square_img2.png)

**Input:** points = [[1,1],[-2,-2],[-2,2]], s = "abb"

**Output:** 1

**Explanation:**

The square of side length 2 covers one point, which is `points[0]`.

**Example 3:**

**Input:** points = [[1,1],[-1,-1],[2,-2]], s = "ccd"

**Output:** 0

**Explanation:**

It's impossible to make any valid squares centered at the origin such that it covers only one point among `points[0]` and `points[1]`.

**Constraints:**

  * `1 <= s.length, points.length <= 10^5`
  * `points[i].length == 2`
  * `-10^9 <= points[i][0], points[i][1] <= 10^9`
  * `s.length == points.length`
  * `points` consists of distinct coordinates.
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution3143_MaximumPointsInsideTheSquare.java`](./Solution3143_MaximumPointsInsideTheSquare.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-points-inside-the-square/solutions/8451204/)_

```java
import java.util.*;

public class Solution3143_MaximumPointsInsideTheSquare {
    public int maxPointsInsideSquare(int[][] points, String s) {
        int n = points.length;
        Map<Character,Integer> map = new HashMap<>();
        int secondMin = Integer.MAX_VALUE,count=0;
        for(int i=0;i<n;i++)
        {
            int len = Math.max(Math.abs(points[i][0]),Math.abs(points[i][1]));
            char ch = s.charAt(i);
        if(!map.containsKey(ch))
        {
            map.put(ch,len);
        }
        else if(len < map.get(ch))
        {
            secondMin = Math.min(secondMin,map.get(ch));
            map.put(ch,len);
        }
        else
        {
            secondMin=Math.min(secondMin,len);
        }
        }
        for(int len : map.values())
        {
            if(len < secondMin)count++;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3143_MaximumPointsInsideTheSquareTest.java`](../../../../../../test/java/leetcode/binary_search/lc_3143_maximum_points_inside_the_square/java/Solution3143_MaximumPointsInsideTheSquareTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
