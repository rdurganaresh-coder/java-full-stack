<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1453 — Maximum Number of Darts Inside of a Circular Dartboard

### *Bit Manipulation & Math · Array, Math, Geometry*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1453** | 🔴 Hard | Array, Math, Geometry | [`Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1.java`](./Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1.java) · [`Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2.java`](./Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-darts-inside-of-a-circular-dartboard/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice is throwing `n` darts on a very large wall. You are given an array `darts` where `darts[i] = [x_i, y_i]` is the position of the `i^th` dart that Alice threw on the wall.

Bob knows the positions of the `n` darts on the wall. He wants to place a dartboard of radius `r` on the wall so that the maximum number of darts that Alice throws lie on the dartboard.

Given the integer `r`, return _the maximum number of darts that can lie on the dartboard_.

**Example 1:**

![](./images/lc_1453_maximum_number_of_darts_inside_of_a_circular_dartboard_img1.png)
    
    
    **Input:** darts = [[-2,0],[2,0],[0,2],[0,-2]], r = 2
    **Output:** 4
    **Explanation:** Circle dartboard with center in (0,0) and radius = 2 contain all points.
    

**Example 2:**

![](./images/lc_1453_maximum_number_of_darts_inside_of_a_circular_dartboard_img2.png)
    
    
    **Input:** darts = [[-3,0],[3,0],[2,6],[5,4],[0,9],[7,8]], r = 5
    **Output:** 5
    **Explanation:** Circle dartboard with center in (0,4) and radius = 5 contain all points except the point (7,8).
    

**Constraints:**

  * `1 <= darts.length <= 100`
  * `darts[i].length == 2`
  * `-10^4 <= x_i, y_i <= 10^4`
  * All the `darts` are unique
  * `1 <= r <= 5000`

---

## ☕ Java Solutions

### 💡 Approach 1: SIMPLE ELEGANT SOLUTION — [`Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1.java`](./Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1.java)

#### 📝 Explanation

**Approach**

Just rotate the circle 360 degrees on each dart point and count the number of darts that are included within that circle.

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-darts-inside-of-a-circular-dartboard/solutions/6270836/)_

```java
import java.util.*;

public class Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1 {
    int maximum = 0;
    double EPSILON = 0.001;

    public int numPoints(int[][] darts, int r) {
        for (int i = 0; i < darts.length; i++) calculate(darts, darts[i], r);
        return maximum;
    }

    void calculate(int[][] darts, int[] dart, int r) {
        for (int deg = 0; deg < 360; deg++) {
            double centerX = dart[0]+r*Math.cos(deg);
            double centerY = dart[1]+r*Math.sin(deg);
            int count = checkCircle(centerX, centerY, r, darts);
            if (count > maximum) maximum = count;
        }
    }

    int checkCircle(double x, double y, int r, int[][] darts) {
        int count = 0;
        for (int i = 0; i < darts.length; i++) {
            double dist = Math.sqrt(Math.pow(darts[i][0]-x,2)+Math.pow(darts[i][1]-y,2));
            if (dist - r <= EPSILON) count++;
        }
        return count;
    }
}
```

### 💡 Approach 2: SIMPLE ELEGANT SOLUTION — [`Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2.java`](./Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2.java)

#### 📝 Explanation

**Approach**

Just rotate the circle 360 degrees on each dart point and count the number of darts that are included within that circle.

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-darts-inside-of-a-circular-dartboard/solutions/6270836/)_

```java
import java.util.*;

public class Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2 {
    int maximum = 0;
    double EPSILON = 0.001;

    public int numPoints(int[][] darts, int r) {
        for (int i = 0; i < darts.length; i++) calculate(darts, darts[i], r);
        return maximum;
    }

    void calculate(int[][] darts, int[] dart, int r) {
        for (int deg = 0; deg < 360; deg++) {
            if (maximum == darts.length) return; // short circuit
            double centerX = dart[0]+r*Math.cos(deg);
            double centerY = dart[1]+r*Math.sin(deg);
            int count = checkCircle(centerX, centerY, r, darts);
            if (count > maximum) maximum = count;
        }
    }

    int checkCircle(double x, double y, int r, int[][] darts) {
        int count = 0;
        for (int i = 0; i < darts.length; i++) {
            double dist = Math.sqrt(Math.pow(darts[i][0]-x,2)+Math.pow(darts[i][1]-y,2));
            if (dist - r <= EPSILON) count++;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1453_maximum_number_of_darts_inside_of_a_circular_dartboard/java/Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1Test.java)
- [`Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1453_maximum_number_of_darts_inside_of_a_circular_dartboard/java/Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
