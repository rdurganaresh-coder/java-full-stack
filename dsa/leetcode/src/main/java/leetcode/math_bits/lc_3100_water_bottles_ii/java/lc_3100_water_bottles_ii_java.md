<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3100 — Water Bottles II

### *Bit Manipulation & Math · Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3100** | 🟡 Medium | Math, Simulation | [`Solution3100_WaterBottlesIi_Approach1.java`](./Solution3100_WaterBottlesIi_Approach1.java) · [`Solution3100_WaterBottlesIi_Approach2.java`](./Solution3100_WaterBottlesIi_Approach2.java) · [`Solution3100_WaterBottlesIi_Approach3.java`](./Solution3100_WaterBottlesIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/water-bottles-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `numBottles` and `numExchange`.

`numBottles` represents the number of full water bottles that you initially have. In one operation, you can perform one of the following operations:

  * Drink any number of full water bottles turning them into empty bottles.
  * Exchange `numExchange` empty bottles with one full water bottle. Then, increase `numExchange` by one.



Note that you cannot exchange multiple batches of empty bottles for the same value of `numExchange`. For example, if `numBottles == 3` and `numExchange == 1`, you cannot exchange `3` empty water bottles for `3` full bottles.

Return _the**maximum** number of water bottles you can drink_.

**Example 1:**

![](./images/lc_3100_water_bottles_ii_img1.png)
    
    
    **Input:** numBottles = 13, numExchange = 6
    **Output:** 15
    **Explanation:** The table above shows the number of full water bottles, empty water bottles, the value of numExchange, and the number of bottles drunk.
    

**Example 2:**

![](./images/lc_3100_water_bottles_ii_img2.png)
    
    
    **Input:** numBottles = 10, numExchange = 3
    **Output:** 13
    **Explanation:** The table above shows the number of full water bottles, empty water bottles, the value of numExchange, and the number of bottles drunk.
    

**Constraints:**

  * `1 <= numBottles <= 100 `
  * `1 <= numExchange <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3100_WaterBottlesIi_Approach1.java`](./Solution3100_WaterBottlesIi_Approach1.java)

```java
import java.util.*;

public class Solution3100_WaterBottlesIi_Approach1 {

    public int maxBottlesDrunk(int numBottles, int numExchange) {
        int ans = numBottles;
        for (int empty = numBottles; empty >= numExchange; numExchange++) {
            ans++;
            empty -= numExchange - 1;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3100_WaterBottlesIi_Approach2.java`](./Solution3100_WaterBottlesIi_Approach2.java)

```java
import java.util.*;

public class Solution3100_WaterBottlesIi_Approach2 {

    public int maxBottlesDrunk(int numBottles, int numExchange) {
        int t = 0;
        int empty = t * numExchange + (t * (t - 1)) / 2;
        int total = numBottles + t;
        int a = 1;
        int b = 2 * numExchange - 3;
        int c = -2 * numBottles;
        t = (int) Math.ceil(((-b + Math.sqrt(b * b - 4 * a * c)) / (2 * a)));
        return numBottles + t - 1;
    }
}
```

### 💡 Approach 3: ✅🚀Intuitive Explanation [C++/Python/Java] — [`Solution3100_WaterBottlesIi_Approach3.java`](./Solution3100_WaterBottlesIi_Approach3.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We are given some bottles filled with water, we can drink them to obtain empty bottles.
- We are given a value `numExchange`, which allows us to exchange `x` number of empty bottles, in return for a bottle filled with water.
- This value `x` is initially equal to `numExchange` but keeps incrementing by `1` (the exchange keeps getting more expensive), everytime we perform the exchange once.
- We need to return the **maximum number of bottles that we can drink**?
---
**💡 Intuition**

- You just need to ask yourself two questions here, and then you'll be done with solving this problem.
**1️⃣ What do we need to maximize here?**

- The **number of bottles** we've **drunk**.
- As initially when we are given `numBottles`, we can just simply **drink all of them**.
- This is as, trades can be performed **only using empty bottles**, and drinking full bottles adds onto our result so its better for us.
---
**2️⃣ How do we simulate the trade?**

- For every `numBottles >= x` that we have, we decrement `x - 1`,
    - Well why `x - 1`?
    - This is as, everytime we trade, our **number of empty bottles reduces** by `x`, while our number of **filled bottles increment** by `1`.
    - So inorder to simulate this, we count it as `x` bottles lost and `1` bottle gained.
    - We then **increment** the **count of result (ans)** here as now we can drink the filled bottle obtained and turn it into an empty bottle as well.

---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/water-bottles-ii/solutions/7241229/)_

```java
import java.util.*;

public class Solution3100_WaterBottlesIi_Approach3 {
    public int maxBottlesDrunk(int numBottles, int x) {
        int ans = numBottles;
        while (numBottles >= x) {
            numBottles -= x - 1;
            x++;
            ans++;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3100_WaterBottlesIi_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3100_water_bottles_ii/java/Solution3100_WaterBottlesIi_Approach1Test.java)
- [`Solution3100_WaterBottlesIi_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3100_water_bottles_ii/java/Solution3100_WaterBottlesIi_Approach2Test.java)
- [`Solution3100_WaterBottlesIi_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3100_water_bottles_ii/java/Solution3100_WaterBottlesIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
