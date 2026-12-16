<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3200 — Maximum Height of a Triangle

### *Arrays, Hashing & Greedy · Array, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3200** | 🟢 Easy | Array, Enumeration | [`Solution3200_MaximumHeightOfATriangle.java`](./Solution3200_MaximumHeightOfATriangle.java) | [Open Problem](https://leetcode.com/problems/maximum-height-of-a-triangle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `red` and `blue` representing the count of red and blue colored balls. You have to arrange these balls to form a triangle such that the 1^st row will have 1 ball, the 2^nd row will have 2 balls, the 3^rd row will have 3 balls, and so on.

All the balls in a particular row should be the **same** color, and adjacent rows should have **different** colors.

Return the **maximum** _height of the triangle_ that can be achieved.

**Example 1:**

**Input:** red = 2, blue = 4

**Output:** 3

**Explanation:**

![](./images/lc_3200_maximum_height_of_a_triangle_img1.png)

The only possible arrangement is shown above.

**Example 2:**

**Input:** red = 2, blue = 1

**Output:** 2

**Explanation:**

![](./images/lc_3200_maximum_height_of_a_triangle_img2.png)  
The only possible arrangement is shown above.

**Example 3:**

**Input:** red = 1, blue = 1

**Output:** 1

**Example 4:**

**Input:** red = 10, blue = 1

**Output:** 2

**Explanation:**

![](./images/lc_3200_maximum_height_of_a_triangle_img3.png)  
The only possible arrangement is shown above.

**Constraints:**

  * `1 <= red, blue <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3200_MaximumHeightOfATriangle.java`](./Solution3200_MaximumHeightOfATriangle.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The problem requires forming a triangle using red and blue balls, where each row alternates in color and increases in the number of balls. The goal is to maximize the height of the triangle given the counts of red and blue balls.

**Approach**

To solve the problem, we employ a function that computes the maximum height of the triangle by considering two starting scenarios: starting with red balls and starting with blue balls. The function iteratively builds the triangle row by row, alternating between red and blue balls until it\'s not possible to form the next row due to insufficient balls.

**Complexity**

- Time complexity: (O(sqrt(N))), where \\(N\\) is the total number of balls (`red + blue`). This is because the function iterates up to the square root of the total number of balls to determine the maximum height.
- Space complexity: \\(O(1)\\). The function uses only a constant amount of extra space regardless of the input size.

**If this solution helped you, please consider giving it an upvote. \u2B06\uFE0F**

Your feedback motivates me to share more insights and solutions.

_Explanation source: [original post](https://leetcode.com/problems/maximum-height-of-a-triangle/solutions/5389255/)_

```java
import java.util.*;

public class Solution3200_MaximumHeightOfATriangle {
    public int maxHeightOfTriangle(int red, int blue) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3200_MaximumHeightOfATriangleTest.java`](../../../../../../test/java/leetcode/arrays/lc_3200_maximum_height_of_a_triangle/java/Solution3200_MaximumHeightOfATriangleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
