<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #780 — Reaching Points

### *Bit Manipulation & Math · Math, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#780** | 🔴 Hard | Math, Euclidean Algorithm, Greatest Common Divisor | [`Solution0780_ReachingPoints.java`](./Solution0780_ReachingPoints.java) | [Open Problem](https://leetcode.com/problems/reaching-points/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given four integers `sx`, `sy`, `tx`, and `ty`, return `true` _if it is possible to convert the point_`(sx, sy)`_to the point_`(tx, ty)` _through some operations_ _, or_`false` _otherwise_.

The allowed operation on some point `(x, y)` is to convert it to either `(x, x + y)` or `(x + y, y)`.

**Example 1:**
    
    
    **Input:** sx = 1, sy = 1, tx = 3, ty = 5
    **Output:** true
    **Explanation:**
    One series of moves that transforms the starting point to the target is:
    (1, 1) -> (1, 2)
    (1, 2) -> (3, 2)
    (3, 2) -> (3, 5)
    

**Example 2:**
    
    
    **Input:** sx = 1, sy = 1, tx = 2, ty = 2
    **Output:** false
    

**Example 3:**
    
    
    **Input:** sx = 1, sy = 1, tx = 1, ty = 1
    **Output:** true
    

**Constraints:**

  * `1 <= sx, sy, tx, ty <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0780_ReachingPoints.java`](./Solution0780_ReachingPoints.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

***Core Idea:  Keep subtracting the smaller of (tx, ty) from the larger of (tx, ty) and stop if tx becomes less than sx or ty becomes less than sy and then if tx == sx and ty == sy return true.***

**Explanation of Optimized Implementation:-**
  1. Keep subtracting the smaller of (tx, ty) from the larger of (tx, ty) and stop if tx becomes less than sx or ty becomes less than sy.
  2. But before performing subtraction, check if it is a case of one target coordinate (either of X or Y, not talking about both coordinates i.e the entire point) becoming same as corresponding source coordinate, because if that target coordinate becomes same as its corresponding source cordinate, only the other coordinate needs to change afterwards.
For eg. if at any iteration you have your tx and ty as tx = 9 and ty = 3 and your starting coordinates were x = 6 and y = 3, then only tx or simply X coordinate needs to change as Y coordinate has become fixed/same ie 3.
Here, tx can be written as tx = x + n * y (i.e. 6 + 1 * 3)
=> tx - x = n * y
=> taking mod by y or ty(both same)
=> (tx - x) % y = (n * y) % y
=> (tx - x) % y == 0 as (n * y) % y  would be 0.
So with just one condition i.e (tx - x) % y == 0 we can check if tx would reduce down to x or not.
Same property can be use when X coordinate gets same and Y still needs to be changed.
\t\t
3. Now, the solution with subtraction is good, but for very large input coordinates (upto 10^9) this is going to give TLE. So, we need to optimize the subtraction part.
How? Instead of doing tx = tx - ty OR ty = ty - tx we can do tx = tx % ty OR ty = ty % tx. Using % does the same thing but reduces multiple operations to a single one.
Eg. if ty = 100 and tx = 9 then you\'d have, ty = ty - tx executing 11 times to reach ty = 1 and tx = 9 (ty goes 91, 82, 73, 64, 55, 46, 37, 28, 19, 10, 1) by doing 100 % 9 we\'re getting to ty = 1 in just one operation.( % is just getting the remainder of division, which is nothing but doing subtraction certain number of times.)

Dealing with some FAQs:-
Why not start from sx and sy and go upto tx and ty.
\t\t- Ans: Try it out, only to reach TLE since there are multiple paths to try if you start from sx and sy and only one if you go from tx and ty to sx and sy.
Why % instead of subtraction
\t\t- Ans: Answered in point 3.

_Explanation source: [original post](https://leetcode.com/problems/reaching-points/solutions/816596/)_

```java
import java.util.*;

public class Solution0780_ReachingPoints {
    public boolean reachingPoints(int sx, int sy, int tx, int ty) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0780_ReachingPointsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0780_reaching_points/java/Solution0780_ReachingPointsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
