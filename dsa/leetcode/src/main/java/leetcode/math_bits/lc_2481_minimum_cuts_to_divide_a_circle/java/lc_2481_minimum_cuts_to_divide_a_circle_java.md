<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2481 — Minimum Cuts to Divide a Circle

### *Bit Manipulation & Math · Math, Geometry*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2481** | 🟢 Easy | Math, Geometry | [`Solution2481_MinimumCutsToDivideACircle.java`](./Solution2481_MinimumCutsToDivideACircle.java) | [Open Problem](https://leetcode.com/problems/minimum-cuts-to-divide-a-circle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **valid cut** in a circle can be:

  * A cut that is represented by a straight line that touches two points on the edge of the circle and passes through its center, or
  * A cut that is represented by a straight line that touches one point on the edge of the circle and its center.



Some valid and invalid cuts are shown in the figures below.

![](./images/lc_2481_minimum_cuts_to_divide_a_circle_img1.png)

Given the integer `n`, return _the**minimum** number of cuts needed to divide a circle into _`n` _equal slices_.

**Example 1:**

![](./images/lc_2481_minimum_cuts_to_divide_a_circle_img2.png)
    
    
    **Input:** n = 4
    **Output:** 2
    **Explanation:** 
    The above figure shows how cutting the circle twice through the middle divides it into 4 equal slices.
    

**Example 2:**

![](./images/lc_2481_minimum_cuts_to_divide_a_circle_img3.png)
    
    
    **Input:** n = 3
    **Output:** 3
    **Explanation:**
    At least 3 cuts are needed to divide the circle into 3 equal slices. 
    It can be shown that less than 3 cuts cannot result in 3 slices of equal size and shape.
    Also note that the first cut will not divide the circle into distinct parts.
    

**Constraints:**

  * `1 <= n <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 100 Beats 🍏|| Java 🎯|| O(1) ⚡ — [`Solution2481_MinimumCutsToDivideACircle.java`](./Solution2481_MinimumCutsToDivideACircle.java)

#### 📝 Explanation

**Approach**

Odd and even approach
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-cuts-to-divide-a-circle/solutions/6503459/)_

```java
import java.util.*;

public class Solution2481_MinimumCutsToDivideACircle {
    public int numberOfCuts(int n) {
       if(n==1)return 0;
       if(n%2==0){
        return n/2;
       }else{
        return n;
       }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2481_MinimumCutsToDivideACircleTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2481_minimum_cuts_to_divide_a_circle/java/Solution2481_MinimumCutsToDivideACircleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
