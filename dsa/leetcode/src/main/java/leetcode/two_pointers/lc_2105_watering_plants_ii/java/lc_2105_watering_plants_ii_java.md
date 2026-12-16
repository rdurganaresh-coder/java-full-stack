<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2105 — Watering Plants II

### *Sliding Window & Two Pointers · Array, Two Pointers, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2105** | 🟡 Medium | Array, Two Pointers, Simulation | [`Solution2105_WateringPlantsIi.java`](./Solution2105_WateringPlantsIi.java) | [Open Problem](https://leetcode.com/problems/watering-plants-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob want to water `n` plants in their garden. The plants are arranged in a row and are labeled from `0` to `n - 1` from left to right where the `i^th` plant is located at `x = i`.

Each plant needs a specific amount of water. Alice and Bob have a watering can each, **initially full**. They water the plants in the following way:

  * Alice waters the plants in order from **left to right** , starting from the `0^th` plant. Bob waters the plants in order from **right to left** , starting from the `(n - 1)^th` plant. They begin watering the plants **simultaneously**.
  * It takes the same amount of time to water each plant regardless of how much water it needs.
  * Alice/Bob **must** water the plant if they have enough in their can to **fully** water it. Otherwise, they **first** refill their can (instantaneously) then water the plant.
  * In case both Alice and Bob reach the same plant, the one with **more** water currently in his/her watering can should water this plant. If they have the same amount of water, then Alice should water this plant.



Given a **0-indexed** integer array `plants` of `n` integers, where `plants[i]` is the amount of water the `i^th` plant needs, and two integers `capacityA` and `capacityB` representing the capacities of Alice's and Bob's watering cans respectively, return _the**number of times** they have to refill to water all the plants_.

**Example 1:**
    
    
    **Input:** plants = [2,2,3,3], capacityA = 5, capacityB = 5
    **Output:** 1
    **Explanation:**
    - Initially, Alice and Bob have 5 units of water each in their watering cans.
    - Alice waters plant 0, Bob waters plant 3.
    - Alice and Bob now have 3 units and 2 units of water respectively.
    - Alice has enough water for plant 1, so she waters it. Bob does not have enough water for plant 2, so he refills his can then waters it.
    So, the total number of times they have to refill to water all the plants is 0 + 0 + 1 + 0 = 1.
    

**Example 2:**
    
    
    **Input:** plants = [2,2,3,3], capacityA = 3, capacityB = 4
    **Output:** 2
    **Explanation:**
    - Initially, Alice and Bob have 3 units and 4 units of water in their watering cans respectively.
    - Alice waters plant 0, Bob waters plant 3.
    - Alice and Bob now have 1 unit of water each, and need to water plants 1 and 2 respectively.
    - Since neither of them have enough water for their current plants, they refill their cans and then water the plants.
    So, the total number of times they have to refill to water all the plants is 0 + 1 + 1 + 0 = 2.
    

**Example 3:**
    
    
    **Input:** plants = [5], capacityA = 10, capacityB = 8
    **Output:** 0
    **Explanation:**
    - There is only one plant.
    - Alice's watering can has 10 units of water, whereas Bob's can has 8 units. Since Alice has more water in her can, she waters this plant.
    So, the total number of times they have to refill is 0.
    

**Constraints:**

  * `n == plants.length`
  * `1 <= n <= 10^5`
  * `1 <= plants[i] <= 10^6`
  * `max(plants[i]) <= capacityA, capacityB <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Beginner Friendly Java Solution || Beats 100% — [`Solution2105_WateringPlantsIi.java`](./Solution2105_WateringPlantsIi.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/watering-plants-ii/solutions/7623160/)_

```java
import java.util.*;

public class Solution2105_WateringPlantsIi {
    public int minimumRefill(int[] plants, int capacityA, int capacityB) 
    {
        int iCount = 0;

        int low = 0; 
        int high = plants.length - 1;
        int iValue1 = capacityA;
        int iValue2 = capacityB;

        while(low <= high)
        {
            if(low == high)
            {
                if(iValue1 >= plants[low])
                {
                    return iCount;
                }
                else if(iValue2 >= plants[high])
                {
                    return iCount;
                }
                else 
                {
                    return iCount + 1;
                }
            }

            if(iValue1 < plants[low])
            {
                iCount++;
                iValue1 = capacityA - plants[low];
                low++;
            }
            else
            {
                iValue1 = iValue1 - plants[low];
                low++;
            }

            if(iValue2 < plants[high])
            {
                iCount++;
                iValue2 = capacityB - plants[high];
                high--;
            }
            else
            {
                iValue2 = iValue2 - plants[high];
                high--;
            }

        }
        return iCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2105_WateringPlantsIiTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2105_watering_plants_ii/java/Solution2105_WateringPlantsIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
