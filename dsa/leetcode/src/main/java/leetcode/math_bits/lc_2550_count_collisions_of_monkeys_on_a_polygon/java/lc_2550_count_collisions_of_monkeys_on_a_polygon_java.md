<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2550 — Count Collisions of Monkeys on a Polygon

### *Bit Manipulation & Math · Math, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2550** | 🟡 Medium | Math, Recursion | [`Solution2550_CountCollisionsOfMonkeysOnAPolygon.java`](./Solution2550_CountCollisionsOfMonkeysOnAPolygon.java) | [Open Problem](https://leetcode.com/problems/count-collisions-of-monkeys-on-a-polygon/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a regular convex polygon with `n` vertices. The vertices are labeled from `0` to `n - 1` in a clockwise direction, and each vertex has **exactly one monkey**. The following figure shows a convex polygon of `6` vertices.

![](./images/lc_2550_count_collisions_of_monkeys_on_a_polygon_img1.jpg)

Simultaneously, each monkey moves to a neighboring vertex. A **collision** happens if at least two monkeys reside on the same vertex after the movement or intersect on an edge.

Return the number of ways the monkeys can move so that at least **one collision** happens. Since the answer may be very large, return it modulo `10^9 + 7`.

**Example 1:**

**Input:** n = 3

**Output:** 6

**Explanation:**

There are 8 total possible movements.  
Two ways such that they collide at some point are:

  * Monkey 1 moves in a clockwise direction; monkey 2 moves in an anticlockwise direction; monkey 3 moves in a clockwise direction. Monkeys 1 and 2 collide.
  * Monkey 1 moves in an anticlockwise direction; monkey 2 moves in an anticlockwise direction; monkey 3 moves in a clockwise direction. Monkeys 1 and 3 collide.



**Example 2:**

**Input:** n = 4

**Output:** 14

**Constraints:**

  * `3 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Math + Fast Power | Java Solution — [`Solution2550_CountCollisionsOfMonkeysOnAPolygon.java`](./Solution2550_CountCollisionsOfMonkeysOnAPolygon.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Each monkey is standing on a vertex of an n-sided polygon.

In one move, every monkey must go either:
- left neighbor
- right neighbor

So each monkey has 2 choices, therefore total possible moves: `2^n`

Now, to avoid collision completely, monkeys must move in the same direction:

1. all clockwise

1. all anti-clockwise

Only these 2 ways are safe.

So number of ways where at least one collision happens:` 2^n − 2`

Since answer can be huge, we compute it modulo 10^9 + 7.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Compute 2^n mod MOD using Binary Exponentiation(fast power).
- Instead of multiplying 2 n times, we divide power by 2 each step.
2. Subtract 2 (safe movements) and take modulo properly:
    `(pow(n) - 2 + MOD) % MOD`

+MOD ensures the value never becomes negative.

**Complexity**

- Time complexity: O(logn)
as n becomes n/2 in each recursive call
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(logn)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-collisions-of-monkeys-on-a-polygon/solutions/7516302/)_

```java
import java.util.*;

public class Solution2550_CountCollisionsOfMonkeysOnAPolygon {
    static final long MOD = 1000000007;
    public int monkeyMove(int n) {
        long ans = (pow(n) - 2 + MOD) % MOD;
        return (int) ans;
    }
    public static long pow(int n) {
        if (n == 0) return 1;      
        if (n == 1) return 2;

        long half = pow(n / 2);
        long res = (half * half) % MOD;
        if (n % 2 == 1) {
            res = (res * 2) % MOD;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2550_CountCollisionsOfMonkeysOnAPolygonTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2550_count_collisions_of_monkeys_on_a_polygon/java/Solution2550_CountCollisionsOfMonkeysOnAPolygonTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
