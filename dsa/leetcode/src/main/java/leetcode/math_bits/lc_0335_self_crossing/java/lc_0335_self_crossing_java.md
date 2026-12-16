<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #335 — Self Crossing

### *Bit Manipulation & Math · Array, Math, Geometry*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#335** | 🔴 Hard | Array, Math, Geometry | [`Solution0335_SelfCrossing.java`](./Solution0335_SelfCrossing.java) | [Open Problem](https://leetcode.com/problems/self-crossing/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `distance`.

You start at the point `(0, 0)` on an **X-Y plane,** and you move `distance[0]` meters to the north, then `distance[1]` meters to the west, `distance[2]` meters to the south, `distance[3]` meters to the east, and so on. In other words, after each move, your direction changes counter-clockwise.

Return `true` _if your path crosses itself or_`false` _if it does not_.

**Example 1:**

![](./images/lc_0335_self_crossing_img1.jpg)
    
    
    **Input:** distance = [2,1,1,2]
    **Output:** true
    **Explanation:** The path crosses itself at the point (0, 1).
    

**Example 2:**

![](./images/lc_0335_self_crossing_img2.jpg)
    
    
    **Input:** distance = [1,2,3,4]
    **Output:** false
    **Explanation:** The path does not cross itself at any point.
    

**Example 3:**

![](./images/lc_0335_self_crossing_img3.jpg)
    
    
    **Input:** distance = [1,1,1,2,1]
    **Output:** true
    **Explanation:** The path crosses itself at the point (0, 0).
    

**Constraints:**

  * `1 <= distance.length <= 10^5`
  * `1 <= distance[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0335_SelfCrossing.java`](./Solution0335_SelfCrossing.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

public class Solution {
        public boolean isSelfCrossing(int[] x) {
            if (x.length <= 3) {
                return false;
            }
            int i = 2;
            // keep spiraling outward
            while (i < x.length && x[i] > x[i - 2]) {
                i++;
            }
            if (i >= x.length) {
                return false;
            }
            // transition from spiraling outward to spiraling inward
            if ((i >= 4 && x[i] >= x[i - 2] - x[i - 4]) ||
                    (i == 3 && x[i] == x[i - 2])) {
                x[i - 1] -= x[i - 3];
            }
            i++;
            // keep spiraling inward
            while (i < x.length) {
                if (x[i] >= x[i - 2]) {
                    return true;
                }
                i++;
            }
            return false;
        }
    }

_Explanation source: [original post](https://leetcode.com/problems/self-crossing/solutions/79168/)_

```java
import java.util.*;

public class Solution0335_SelfCrossing {
    public boolean isSelfCrossing(int[] distance) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0335_SelfCrossingTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0335_self_crossing/java/Solution0335_SelfCrossingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
