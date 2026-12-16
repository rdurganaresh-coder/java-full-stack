<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2543 — Check if Point Is Reachable

### *Bit Manipulation & Math · Math, Number Theory, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2543** | 🔴 Hard | Math, Number Theory, Euclidean Algorithm, Greatest Common Divisor | [`Solution2543_CheckIfPointIsReachable.java`](./Solution2543_CheckIfPointIsReachable.java) | [Open Problem](https://leetcode.com/problems/check-if-point-is-reachable/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There exists an infinitely large grid. You are currently at point `(1, 1)`, and you need to reach the point `(targetX, targetY)` using a finite number of steps.

In one **step** , you can move from point `(x, y)` to any one of the following points:

  * `(x, y - x)`
  * `(x - y, y)`
  * `(2 * x, y)`
  * `(x, 2 * y)`



Given two integers `targetX` and `targetY` representing the X-coordinate and Y-coordinate of your final position, return `true` _if you can reach the point from_ `(1, 1)` _using some number of steps, and_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** targetX = 6, targetY = 9
    **Output:** false
    **Explanation:** It is impossible to reach (6,9) from (1,1) using any sequence of moves, so false is returned.
    

**Example 2:**
    
    
    **Input:** targetX = 4, targetY = 7
    **Output:** true
    **Explanation:** You can follow the path (1,1) -> (1,2) -> (1,4) -> (1,8) -> (1,7) -> (2,7) -> (4,7).
    

**Constraints:**

  * `1 <= targetX, targetY <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2543_CheckIfPointIsReachable.java`](./Solution2543_CheckIfPointIsReachable.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Try go from `(x, y)` to `(1,1)`
Consider the reverse operation of
`(x, y - x)`
`(x - y, y)`
`(2 * x, y)`
`(x, 2 * y)`

that is
`(x, y + x)`
`(x + y, y)`
`(x / 2, y)` if `x % 2 == 0`
`(x, y / 2)` if `y % 2 == 0`
<br>

**Necessary Condition**

Assume `x` and `y` have a common divisor `v` bigger than 2,
Since
`(x + y) % v == 0`
`(x / 2) % v == 0` if `x` is even
`(y / 2) % v == 0` if `y` is even
The new value always can be divided by `v`

No matter what operation we use,
we can\'t reach `(1,1)`

To go from `(x,y)` to `(1,1)`,
we have the necessary condition :
`gcd(x,y) = 2 ^ k`
<br>

**Sufficient Condition**

Assume `gcd(x,y) = 2 ^ k`
If `x` is even, we can go `(x / 2, y)`
If `y` is even, we can go `(x, y / 2)`
If both odd and `x < y`, we can go `(x, (x+y)/2)`
If both odd and `x > y`, we can go `((x+y)/2, y)`
`(x, y)` can continue go smaller,
until `(x, y)` both odd and `x == y`,
that is `x == y == 1`

**Conclusion**

Based on the **Necessary Condition** and **Sufficient Condition**,
we conclude that
"`(1, 1)` can go forward to `(x, y)`"
equals to
"`(x, y)` can go back to `(1, 1)`"
equals
`gcd(x,y)` is pow of `2`.
<br>

**Pow of 2**

Many ways to check if `x` is pow of `2`.

**Option 1**
We can continuely divide `x` by `2` and
check if stops at `1`.

**Option 2**
Also we can check `x` **lowbit** by `x & -x`.
<br>

**Complexity**

Time `O(logX + logY))`
Space `O(1)`
<br>

**Solution 1**

**Java**
Implement `gcd` or import `java.math.BigInteger`

**C++**

<br>

**Solution 2: Use lowbit**

**Java**

**C++**

**Python**

<br>

**Solution 3: Use bit count**

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/check-if-point-is-reachable/solutions/3082073/)_

```java
import java.util.*;

public class Solution2543_CheckIfPointIsReachable {
    public boolean isReachable(int targetX, int targetY) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2543_CheckIfPointIsReachableTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2543_check_if_point_is_reachable/java/Solution2543_CheckIfPointIsReachableTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
