<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2234 — Maximum Total Beauty of the Gardens

### *Binary Search · Array, Two Pointers, Binary Search, Greedy, Sorting, Enumeration, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2234** | 🔴 Hard | Array, Two Pointers, Binary Search, Greedy, Sorting, Enumeration, Prefix Sum | [`Solution2234_MaximumTotalBeautyOfTheGardens.java`](./Solution2234_MaximumTotalBeautyOfTheGardens.java) | [Open Problem](https://leetcode.com/problems/maximum-total-beauty-of-the-gardens/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice is a caretaker of `n` gardens and she wants to plant flowers to maximize the total beauty of all her gardens.

You are given a **0-indexed** integer array `flowers` of size `n`, where `flowers[i]` is the number of flowers already planted in the `i^th` garden. Flowers that are already planted **cannot** be removed. You are then given another integer `newFlowers`, which is the **maximum** number of flowers that Alice can additionally plant. You are also given the integers `target`, `full`, and `partial`.

A garden is considered **complete** if it has **at least** `target` flowers. The **total beauty** of the gardens is then determined as the **sum** of the following:

  * The number of **complete** gardens multiplied by `full`.
  * The **minimum** number of flowers in any of the **incomplete** gardens multiplied by `partial`. If there are no incomplete gardens, then this value will be `0`.



Return _the**maximum** total beauty that Alice can obtain after planting at most _`newFlowers` _flowers._

**Example 1:**
    
    
    **Input:** flowers = [1,3,1,1], newFlowers = 7, target = 6, full = 12, partial = 1
    **Output:** 14
    **Explanation:** Alice can plant
    - 2 flowers in the 0^th garden
    - 3 flowers in the 1^st garden
    - 1 flower in the 2^nd garden
    - 1 flower in the 3^rd garden
    The gardens will then be [3,6,2,2]. She planted a total of 2 + 3 + 1 + 1 = 7 flowers.
    There is 1 garden that is complete.
    The minimum number of flowers in the incomplete gardens is 2.
    Thus, the total beauty is 1 * 12 + 2 * 1 = 12 + 2 = 14.
    No other way of planting flowers can obtain a total beauty higher than 14.
    

**Example 2:**
    
    
    **Input:** flowers = [2,4,5,3], newFlowers = 10, target = 5, full = 2, partial = 6
    **Output:** 30
    **Explanation:** Alice can plant
    - 3 flowers in the 0^th garden
    - 0 flowers in the 1^st garden
    - 0 flowers in the 2^nd garden
    - 2 flowers in the 3^rd garden
    The gardens will then be [5,4,5,5]. She planted a total of 3 + 0 + 0 + 2 = 5 flowers.
    There are 3 gardens that are complete.
    The minimum number of flowers in the incomplete gardens is 4.
    Thus, the total beauty is 3 * 2 + 4 * 6 = 6 + 24 = 30.
    No other way of planting flowers can obtain a total beauty higher than 30.
    Note that Alice could make all the gardens complete but in this case, she would obtain a lower total beauty.
    

**Constraints:**

  * `1 <= flowers.length <= 10^5`
  * `1 <= flowers[i], target <= 10^5`
  * `1 <= newFlowers <= 10^10`
  * `1 <= full, partial <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2234_MaximumTotalBeautyOfTheGardens.java`](./Solution2234_MaximumTotalBeautyOfTheGardens.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Ituition**
* We want to add complete garden gradually and try to maximize the minimum number of the incomplete gardens.
* Apparently sort can help achieve the goal.
* For the complete garden, we can try to increase the number of complete gardens from the end of the array. In this way, we can use the minimum number of flowers to do it.
* To maximize the minimum number of incomplete garden, we can maintain another pointer to test if it can be the mimumum value after we plant the remaining flowers.
* If it can be the minimum value, it means all the other values appears before it must have the same value. If we have a prefix sum array, we can calculate if it\'s doable quickly.
* As the remaining flowers will keep decreasing, the pointer we used must move to the left side accordingly. Hence, we can have O(N) search solution here.
* We also need to handle the case - when we make up the minimum value, we may still have some flowers left and we should try to use all of them.
* Overall time complexity is O(NLogN) as (1) Sorting O(NLogN) (2) prefix sum O(N) (3) Two pointer search O(N)

_Explanation source: [original post](https://leetcode.com/problems/maximum-total-beauty-of-the-gardens/solutions/1932731/)_

```java
import java.util.*;

public class Solution2234_MaximumTotalBeautyOfTheGardens {
    public long maximumBeauty(int[] flowers, long newFlowers, int target, int full, int partial) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2234_MaximumTotalBeautyOfTheGardensTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2234_maximum_total_beauty_of_the_gardens/java/Solution2234_MaximumTotalBeautyOfTheGardensTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
