<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1232 — Check If It Is a Straight Line

### *Bit Manipulation & Math · Array, Math, Geometry*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1232** | 🟢 Easy | Array, Math, Geometry | [`Solution1232_CheckIfItIsAStraightLine.java`](./Solution1232_CheckIfItIsAStraightLine.java) | [Open Problem](https://leetcode.com/problems/check-if-it-is-a-straight-line/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `coordinates`, `coordinates[i] = [x, y]`, where `[x, y]` represents the coordinate of a point. Check if these points make a straight line in the XY plane.

**Example 1:**

![](./images/lc_1232_check_if_it_is_a_straight_line_img1.jpg)
    
    
    **Input:** coordinates = [[1,2],[2,3],[3,4],[4,5],[5,6],[6,7]]
    **Output:** true
    

**Example 2:**

**![](./images/lc_1232_check_if_it_is_a_straight_line_img2.jpg)**
    
    
    **Input:** coordinates = [[1,1],[2,2],[3,4],[4,5],[5,6],[7,7]]
    **Output:** false
    

**Constraints:**

  * `2 <= coordinates.length <= 1000`
  * `coordinates[i].length == 2`
  * `-10^4 <= coordinates[i][0], coordinates[i][1] <= 10^4`
  * `coordinates` contains no duplicate point.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1232_CheckIfItIsAStraightLine.java`](./Solution1232_CheckIfItIsAStraightLine.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The slope for a line through any 2 points `(x0, y0)` and `(x1, y1)` is `(y1 - y0) / (x1 - x0)`; Therefore, for any given 3 points (denote the 3rd point as `(x, y)`), if they are in a straight line, the slopes of the lines from the 3rd point to the 2nd point and the 2nd point to the 1st point must be equal:

In order to avoid being divided by 0, use multiplication form:

Now imagine connecting the 2nd points respectively with others one by one, Check if all of the slopes are equal.

or simpler:

**Analysis**

Time: O(n), space: O(1), where n = coordinates.length.

_Explanation source: [original post](https://leetcode.com/problems/check-if-it-is-a-straight-line/solutions/408984/)_

```java
import java.util.*;

public class Solution1232_CheckIfItIsAStraightLine {
    public boolean checkStraightLine(int[][] coordinates) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1232_CheckIfItIsAStraightLineTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1232_check_if_it_is_a_straight_line/java/Solution1232_CheckIfItIsAStraightLineTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
