<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2079 — Watering Plants

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2079** | 🟡 Medium | Array, Simulation | [`Solution2079_WateringPlants.java`](./Solution2079_WateringPlants.java) | [Open Problem](https://leetcode.com/problems/watering-plants/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You want to water `n` plants in your garden with a watering can. The plants are arranged in a row and are labeled from `0` to `n - 1` from left to right where the `i^th` plant is located at `x = i`. There is a river at `x = -1` that you can refill your watering can at.

Each plant needs a specific amount of water. You will water the plants in the following way:

  * Water the plants in order from left to right.
  * After watering the current plant, if you do not have enough water to **completely** water the next plant, return to the river to fully refill the watering can.
  * You **cannot** refill the watering can early.



You are initially at the river (i.e., `x = -1`). It takes **one step** to move **one unit** on the x-axis.

Given a **0-indexed** integer array `plants` of `n` integers, where `plants[i]` is the amount of water the `i^th` plant needs, and an integer `capacity` representing the watering can capacity, return _the**number of steps** needed to water all the plants_.

**Example 1:**
    
    
    **Input:** plants = [2,2,3,3], capacity = 5
    **Output:** 14
    **Explanation:** Start at the river with a full watering can:
    - Walk to plant 0 (1 step) and water it. Watering can has 3 units of water.
    - Walk to plant 1 (1 step) and water it. Watering can has 1 unit of water.
    - Since you cannot completely water plant 2, walk back to the river to refill (2 steps).
    - Walk to plant 2 (3 steps) and water it. Watering can has 2 units of water.
    - Since you cannot completely water plant 3, walk back to the river to refill (3 steps).
    - Walk to plant 3 (4 steps) and water it.
    Steps needed = 1 + 1 + 2 + 3 + 3 + 4 = 14.
    

**Example 2:**
    
    
    **Input:** plants = [1,1,1,4,2,3], capacity = 4
    **Output:** 30
    **Explanation:** Start at the river with a full watering can:
    - Water plants 0, 1, and 2 (3 steps). Return to river (3 steps).
    - Water plant 3 (4 steps). Return to river (4 steps).
    - Water plant 4 (5 steps). Return to river (5 steps).
    - Water plant 5 (6 steps).
    Steps needed = 3 + 3 + 4 + 4 + 5 + 5 + 6 = 30.
    

**Example 3:**
    
    
    **Input:** plants = [7,7,7,7,7,7,7], capacity = 8
    **Output:** 49
    **Explanation:** You have to refill before watering each plant.
    Steps needed = 1 + 1 + 2 + 2 + 3 + 3 + 4 + 4 + 5 + 5 + 6 + 6 + 7 = 49.
    

**Constraints:**

  * `n == plants.length`
  * `1 <= n <= 1000`
  * `1 <= plants[i] <= 10^6`
  * `max(plants[i]) <= capacity <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Java ✅🤯 - Best Solution — [`Solution2079_WateringPlants.java`](./Solution2079_WateringPlants.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. --> Simulate the watering process while tracking steps and refills.

**Approach**

<!-- Describe your approach to solving the problem. --> Iterate through the array, decrementing capacity. If capacity is insufficient, return to refill and continue.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/watering-plants/solutions/6361749/)_

```java
import java.util.*;

public class Solution2079_WateringPlants {
    public int wateringPlants(int[] plants, int capacity) {
        int l = plants.length;
        int c = 0;
        int d = capacity;
        for(int i=0; i<l; i++){
            if(plants[i] <= capacity){
                capacity -= plants[i];
                c++;
            }
            else{
                capacity = d - plants[i];
                c += 2*i + 1;
            }
        }
        return c;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2079_WateringPlantsTest.java`](../../../../../../test/java/leetcode/arrays/lc_2079_watering_plants/java/Solution2079_WateringPlantsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
