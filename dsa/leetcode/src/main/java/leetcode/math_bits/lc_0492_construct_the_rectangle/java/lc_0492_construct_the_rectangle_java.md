<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #492 — Construct the Rectangle

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#492** | 🟢 Easy | Math | [`Solution0492_ConstructTheRectangle.java`](./Solution0492_ConstructTheRectangle.java) | [Open Problem](https://leetcode.com/problems/construct-the-rectangle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A web developer needs to know how to design a web page's size. So, given a specific rectangular web page’s area, your job by now is to design a rectangular web page, whose length L and width W satisfy the following requirements:

  1. The area of the rectangular web page you designed must equal to the given target area.
  2. The width `W` should not be larger than the length `L`, which means `L >= W`.
  3. The difference between length `L` and width `W` should be as small as possible.



Return _an array`[L, W]` where `L` and `W` are the length and width of the web page you designed in sequence._

**Example 1:**
    
    
    **Input:** area = 4
    **Output:** [2,2]
    **Explanation:** The target area is 4, and all the possible ways to construct it are [1,4], [2,2], [4,1]. 
    But according to requirement 2, [1,4] is illegal; according to requirement 3,  [4,1] is not optimal compared to [2,2]. So the length L is 2, and the width W is 2.
    

**Example 2:**
    
    
    **Input:** area = 37
    **Output:** [37,1]
    

**Example 3:**
    
    
    **Input:** area = 122122
    **Output:** [427,286]
    

**Constraints:**

  * `1 <= area <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅Beats 100%💥 Leetcoders | Easiest | ✅Java Soln 🎯 | Fast 🚀 | Optimized 🔥 — [`Solution0492_ConstructTheRectangle.java`](./Solution0492_ConstructTheRectangle.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

In the problem its is mention that we want to get minimun differnce btw L and W.
Hence we will start a for loop from its **sqrt(area)** so that we can get minimun differnce.

Example area=120.
its factors=1,2,3,4,5,6,8,10
After **10 we can get its remaining factor just by iteration all the factor from 10**
ie. 120/10=12
120/8=15
20,24,30,60,120.

Hence we can clearly see that minimun differnce btw 2 factors is **12-10=2.**
Hence we can say that all we can** start the loop from sqrt(area)** and if it is divisible then it is the minimum difference multiple.

If we come out of the loop then we can say that **no. is prime  and return [area,1]**
Thank You

_Explanation source: [original post](https://leetcode.com/problems/construct-the-rectangle/solutions/1308882/)_

```java
import java.util.*;

public class Solution0492_ConstructTheRectangle {
    public int[] constructRectangle(int area) {
        int W = (int) Math.sqrt(area);
        
        while (area % W != 0) {
            W--;
        }
        
        int L = area / W;
        
        return new int[]{L, W};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0492_ConstructTheRectangleTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0492_construct_the_rectangle/java/Solution0492_ConstructTheRectangleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
