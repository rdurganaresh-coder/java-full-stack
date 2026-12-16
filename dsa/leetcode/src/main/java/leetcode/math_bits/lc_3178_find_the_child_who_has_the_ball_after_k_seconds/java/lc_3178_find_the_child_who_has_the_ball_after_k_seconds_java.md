<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3178 — Find the Child Who Has the Ball After K Seconds

### *Bit Manipulation & Math · Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3178** | 🟢 Easy | Math, Simulation | [`Solution3178_FindTheChildWhoHasTheBallAfterKSeconds.java`](./Solution3178_FindTheChildWhoHasTheBallAfterKSeconds.java) | [Open Problem](https://leetcode.com/problems/find-the-child-who-has-the-ball-after-k-seconds/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **positive** integers `n` and `k`. There are `n` children numbered from `0` to `n - 1` standing in a queue _in order_ from left to right.

Initially, child 0 holds a ball and the direction of passing the ball is towards the right direction. After each second, the child holding the ball passes it to the child next to them. Once the ball reaches **either** end of the line, i.e. child 0 or child `n - 1`, the direction of passing is **reversed**.

Return the number of the child who receives the ball after `k` seconds.

**Example 1:**

**Input:** n = 3, k = 5

**Output:** 1

**Explanation:**

Time elapsed | Children  
---|---  
`0` | `[_0_ , 1, 2]`  
`1` | `[0, _1_ , 2]`  
`2` | `[0, 1, _2_]`  
`3` | `[0, _1_ , 2]`  
`4` | `[_0_ , 1, 2]`  
`5` | `[0, _1_ , 2]`  
  
**Example 2:**

**Input:** n = 5, k = 6

**Output:** 2

**Explanation:**

Time elapsed | Children  
---|---  
`0` | `[_0_ , 1, 2, 3, 4]`  
`1` | `[0, _1_ , 2, 3, 4]`  
`2` | `[0, 1, _2_ , 3, 4]`  
`3` | `[0, 1, 2, _3_ , 4]`  
`4` | `[0, 1, 2, 3, _4_]`  
`5` | `[0, 1, 2, _3_ , 4]`  
`6` | `[0, 1, _2_ , 3, 4]`  
  
**Example 3:**

**Input:** n = 4, k = 2

**Output:** 2

**Explanation:**

Time elapsed | Children  
---|---  
`0` | `[_0_ , 1, 2, 3]`  
`1` | `[0, _1_ , 2, 3]`  
`2` | `[0, 1, _2_ , 3]`  
  
**Constraints:**

  * `2 <= n <= 50`
  * `1 <= k <= 50`



**Note:** This question is the same as [ 2582: Pass the Pillow.](https://leetcode.com/problems/pass-the-pillow/description/)

---

## ☕ Java Solutions

### 💡 Approach 1: CPP / JAVA / PYTHON / GO ||🫅O(1) & O(1)🫅 ||👍beats 100% in all languages ||😊Easy to understand  — [`Solution3178_FindTheChildWhoHasTheBallAfterKSeconds.java`](./Solution3178_FindTheChildWhoHasTheBallAfterKSeconds.java)

#### 📝 Explanation

---
**💡 Intuition**

The problem simulates a ball bouncing left and right among `n` children. Initially, the ball moves to the right and changes direction whenever it hits the ends (0 or n-1). After `k` total passes, we want to find the position of the child who holds the ball.

Instead of simulating each bounce, we observe that the direction of movement changes every `(n - 1)` steps — this forms a complete back-and-forth cycle.

---
**🚀 Approach**

1. Let `ele = k / (n - 1)` represent the number of complete round trips.
2. Let `mod = k % (n - 1)` be the remaining steps in the current direction.
3. If the number of full cycles `ele` is even, the ball is still moving to the right, and the position is `mod`.
4. If `ele` is odd, the ball is moving to the left, and the position is `n - 1 - mod`.

This logic allows us to determine the ball's position in constant time without simulating all movements.

---
**⏱️ Complexity**

- **Time complexity:** $$O(1)$$
- **Space complexity:** $$O(1)$$

---
**✅ Code**

**🔹 C++**

**🔸 Java**

**🐍 Python**

**🟦 Go**

_Explanation source: [original post](https://leetcode.com/problems/find-the-child-who-has-the-ball-after-k-seconds/solutions/6887780/)_

```java
import java.util.*;

public class Solution3178_FindTheChildWhoHasTheBallAfterKSeconds {
    public int numberOfChild(int n, int k) {
        int ele = k / (n - 1);
        int mod = k % (n - 1);
        return ele % 2 == 1 ? n - 1 - mod : mod;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3178_FindTheChildWhoHasTheBallAfterKSecondsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3178_find_the_child_who_has_the_ball_after_k_seconds/java/Solution3178_FindTheChildWhoHasTheBallAfterKSecondsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
