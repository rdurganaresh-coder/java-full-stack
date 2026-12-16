<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1037 — Valid Boomerang

### *Bit Manipulation & Math · Array, Math, Geometry*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1037** | 🟢 Easy | Array, Math, Geometry | [`Solution1037_ValidBoomerang.java`](./Solution1037_ValidBoomerang.java) | [Open Problem](https://leetcode.com/problems/valid-boomerang/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `points` where `points[i] = [x_i, y_i]` represents a point on the **X-Y** plane, return `true` _if these points are a**boomerang**_.

A **boomerang** is a set of three points that are **all distinct** and **not in a straight line**.

**Example 1:**
    
    
    **Input:** points = [[1,1],[2,3],[3,2]]
    **Output:** true
    

**Example 2:**
    
    
    **Input:** points = [[1,1],[2,2],[3,3]]
    **Output:** false
    

**Constraints:**

  * `points.length == 3`
  * `points[i].length == 2`
  * `0 <= x_i, y_i <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 100 % Beats || Simple || One Line of Code — [`Solution1037_ValidBoomerang.java`](./Solution1037_ValidBoomerang.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/valid-boomerang/solutions/6582512/)_

```java
import java.util.*;

public class Solution1037_ValidBoomerang {
    public boolean isBoomerang(int[][] pt) {
        
        return (pt[0][0] * (pt[1][1] - pt[2][1]) +
                   pt[1][0] * (pt[2][1] - pt[0][1]) +
                   pt[2][0] * (pt[0][1] - pt[1][1])) != 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1037_ValidBoomerangTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1037_valid_boomerang/java/Solution1037_ValidBoomerangTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
