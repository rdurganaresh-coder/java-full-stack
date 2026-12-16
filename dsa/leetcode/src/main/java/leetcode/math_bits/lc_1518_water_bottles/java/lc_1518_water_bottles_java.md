<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1518 — Water Bottles

### *Bit Manipulation & Math · Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1518** | 🟢 Easy | Math, Simulation | [`Solution1518_WaterBottles_Approach1.java`](./Solution1518_WaterBottles_Approach1.java) · [`Solution1518_WaterBottles_Approach2.java`](./Solution1518_WaterBottles_Approach2.java) · [`Solution1518_WaterBottles_Approach3.java`](./Solution1518_WaterBottles_Approach3.java) | [Open Problem](https://leetcode.com/problems/water-bottles/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `numBottles` water bottles that are initially full of water. You can exchange `numExchange` empty water bottles from the market with one full water bottle.

The operation of drinking a full water bottle turns it into an empty bottle.

Given the two integers `numBottles` and `numExchange`, return _the**maximum** number of water bottles you can drink_.

**Example 1:**

![](./images/lc_1518_water_bottles_img1.png)
    
    
    **Input:** numBottles = 9, numExchange = 3
    **Output:** 13
    **Explanation:** You can exchange 3 empty bottles to get 1 full water bottle.
    Number of water bottles you can drink: 9 + 3 + 1 = 13.
    

**Example 2:**

![](./images/lc_1518_water_bottles_img2.png)
    
    
    **Input:** numBottles = 15, numExchange = 4
    **Output:** 19
    **Explanation:** You can exchange 4 empty bottles to get 1 full water bottle. 
    Number of water bottles you can drink: 15 + 3 + 1 = 19.
    

**Constraints:**

  * `1 <= numBottles <= 100`
  * `2 <= numExchange <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1518_WaterBottles_Approach1.java`](./Solution1518_WaterBottles_Approach1.java)

```java
import java.util.*;

public class Solution1518_WaterBottles_Approach1 {

    public int numWaterBottles(int numBottles, int numExchange) {
        int consumedBottles = 0;

        while (numBottles >= numExchange) {
            // Consume numExchange full bottles.
            consumedBottles += numExchange;
            numBottles -= numExchange;

            // Exchange them for one full bottle.
            numBottles++;
        }

        // Consume the remaining numBottles (<numExchange).
        return consumedBottles + numBottles;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1518_WaterBottles_Approach2.java`](./Solution1518_WaterBottles_Approach2.java)

```java
import java.util.*;

public class Solution1518_WaterBottles_Approach2 {

    public int numWaterBottles(int numBottles, int numExchange) {
        int consumedBottles = 0;

        while (numBottles >= numExchange) {
            // Maximum number of times we can consume numExchange
            // number of bottles using numBottles.
            int K = numBottles / numExchange;

            consumedBottles += numExchange * K;
            numBottles -= numExchange * K;

            numBottles += K;
        }

        return consumedBottles + numBottles;
    }
}
```

### 💡 Approach 3: 💧🥤 O(1) One-Liner Formula Solution | 100% Beats | Math Trick 💡⚡| C++ | JAVA | PYTHON | JAVASCRIPT — [`Solution1518_WaterBottles_Approach3.java`](./Solution1518_WaterBottles_Approach3.java)

#### 📝 Explanation

**Intuition**

Every bottle you drink gives you one empty bottle.
To get an extra full bottle, you need numExchange empties. Since you already have one empty from drinking that bottle, effectively you need numExchange - 1 extra empties to earn an additional drink.

Thus, after finishing all your initial bottles, the total number of extra bottles you can get is (numBottles - 1) / (numExchange - 1). Adding this to your initial numBottles gives the total drunk bottles.

**Approach**

Start with numBottles full bottles. You will drink at least this many.

Each time you exchange numExchange empties, you effectively "reuse" them for one more drink.

The number of extra bottles obtainable is (numBottles - 1) / (numExchange - 1) using integer division.

Return the total: numBottles + (numBottles - 1) / (numExchange - 1).

This avoids simulation and computes the result in O(1) time.

**Complexity**

- Time complexity: O(1)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/water-bottles/solutions/7238287/)_

```java
import java.util.*;

public class Solution1518_WaterBottles_Approach3 {
    public int numWaterBottles(int numBottles, int numExchange) {
        return numBottles + (numBottles - 1) / (numExchange - 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1518_WaterBottles_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1518_water_bottles/java/Solution1518_WaterBottles_Approach1Test.java)
- [`Solution1518_WaterBottles_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1518_water_bottles/java/Solution1518_WaterBottles_Approach2Test.java)
- [`Solution1518_WaterBottles_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1518_water_bottles/java/Solution1518_WaterBottles_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
