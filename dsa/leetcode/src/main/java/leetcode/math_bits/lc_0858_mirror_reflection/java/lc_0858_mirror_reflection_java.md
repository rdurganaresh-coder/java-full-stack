<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #858 — Mirror Reflection

### *Bit Manipulation & Math · Math, Geometry, Number Theory, Least Common Multiple, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#858** | 🟡 Medium | Math, Geometry, Number Theory, Least Common Multiple, Greatest Common Divisor | [`Solution0858_MirrorReflection.java`](./Solution0858_MirrorReflection.java) | [Open Problem](https://leetcode.com/problems/mirror-reflection/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a special square room with mirrors on each of the four walls. Except for the southwest corner, there are receptors on each of the remaining corners, numbered `0`, `1`, and `2`.

The square room has walls of length `p` and a laser ray from the southwest corner first meets the east wall at a distance `q` from the `0^th` receptor.

Given the two integers `p` and `q`, return _the number of the receptor that the ray meets first_.

The test cases are guaranteed so that the ray will meet a receptor eventually.

**Example 1:**

![](./images/lc_0858_mirror_reflection_img1.png)
    
    
    **Input:** p = 2, q = 1
    **Output:** 2
    **Explanation:** The ray meets receptor 2 the first time it gets reflected back to the left wall.
    

**Example 2:**
    
    
    **Input:** p = 3, q = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= q <= p <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0858_MirrorReflection.java`](./Solution0858_MirrorReflection.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Imagine that after the ray goes over the top edge, it will not reflect back but continue going through another box that stacked on the previous box.
**And this current box is a flipped version of the previous box.**

...

...

Because the ray will hit one of the corners eventually so the total height the ray traveled equals to the total height of stacked boxes. We have this equation:

...

...

If `p` and `q` are both even, they are the multiples of 2, so we can divide `p` and `q` by 2 to reduce our equation.

Eventually, only `p` or `q` will be even or both are odd.

* If `p` is even then `q` is odd, and because `s*p = r*q` then `r` should be even
=> **numer of reflecting times is even** means the ray ends at the **top-left corner** which could be only the corner `2`

* Else, the ray ends at the **top-right corner** of a box.
\t* If `q` is even then `p` is odd, and because `s*p = r*q` then `s` should be even
\t=> **the number of stacked boxes is even** means the current box is **the flipped version** of the original box so the top-right corner should be only `0`
\t
\t* Otherwise, neither `2` or `0` then the ray eventually hits `1`

......
......

* Space Complexity is obviously `O(1)`
* Time Complexity is `O(min(log(p), log(q))` but because q <= p so the worst case is only : `O(log(q))`

_Explanation source: [original post](https://leetcode.com/problems/mirror-reflection/solutions/2377070/)_

```java
import java.util.*;

public class Solution0858_MirrorReflection {
    public int mirrorReflection(int p, int q) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0858_MirrorReflectionTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0858_mirror_reflection/java/Solution0858_MirrorReflectionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
