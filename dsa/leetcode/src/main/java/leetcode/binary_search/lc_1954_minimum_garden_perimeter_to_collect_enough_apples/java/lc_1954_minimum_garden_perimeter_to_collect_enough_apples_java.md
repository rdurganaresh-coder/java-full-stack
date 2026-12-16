<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1954 — Minimum Garden Perimeter to Collect Enough Apples

### *Binary Search · Math, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1954** | 🟡 Medium | Math, Binary Search | [`Solution1954_MinimumGardenPerimeterToCollectEnoughApples.java`](./Solution1954_MinimumGardenPerimeterToCollectEnoughApples.java) | [Open Problem](https://leetcode.com/problems/minimum-garden-perimeter-to-collect-enough-apples/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In a garden represented as an infinite 2D grid, there is an apple tree planted at **every** integer coordinate. The apple tree planted at an integer coordinate `(i, j)` has `|i| + |j|` apples growing on it.

You will buy an axis-aligned **square plot** of land that is centered at `(0, 0)`.

Given an integer `neededApples`, return _the**minimum perimeter** of a plot such that **at least**_****`neededApples` _apples are**inside or on** the perimeter of that plot_.

The value of `|x|` is defined as:

  * `x` if `x >= 0`
  * `-x` if `x < 0`



**Example 1:**

![](./images/lc_1954_minimum_garden_perimeter_to_collect_enough_apples_img1.png)
    
    
    **Input:** neededApples = 1
    **Output:** 8
    **Explanation:** A square plot of side length 1 does not contain any apples.
    However, a square plot of side length 2 has 12 apples inside (as depicted in the image above).
    The perimeter is 2 * 4 = 8.
    

**Example 2:**
    
    
    **Input:** neededApples = 13
    **Output:** 16
    

**Example 3:**
    
    
    **Input:** neededApples = 1000000000
    **Output:** 5040
    

**Constraints:**

  * `1 <= neededApples <= 10^15`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution1954_MinimumGardenPerimeterToCollectEnoughApples.java`](./Solution1954_MinimumGardenPerimeterToCollectEnoughApples.java)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-garden-perimeter-to-collect-enough-apples/solutions/8590379/)_

```java
import java.util.*;

public class Solution1954_MinimumGardenPerimeterToCollectEnoughApples {
    public long minimumPerimeter(long neededApples) {
        long apples = 0;
        long n = 0;
        while(apples < neededApples)
        {
            apples += 12*n*n;
            n++;
        }
        return (n-1)*8;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1954_MinimumGardenPerimeterToCollectEnoughApplesTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1954_minimum_garden_perimeter_to_collect_enough_apples/java/Solution1954_MinimumGardenPerimeterToCollectEnoughApplesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
