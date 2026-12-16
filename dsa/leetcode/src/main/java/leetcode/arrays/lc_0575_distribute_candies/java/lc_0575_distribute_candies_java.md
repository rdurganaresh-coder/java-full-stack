<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #575 — Distribute Candies

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#575** | 🟢 Easy | Array, Hash Table | [`Solution0575_DistributeCandies.java`](./Solution0575_DistributeCandies.java) | [Open Problem](https://leetcode.com/problems/distribute-candies/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice has `n` candies, where the `i^th` candy is of type `candyType[i]`. Alice noticed that she started to gain weight, so she visited a doctor.

The doctor advised Alice to only eat `n / 2` of the candies she has (`n` is always even). Alice likes her candies very much, and she wants to eat the maximum number of different types of candies while still following the doctor's advice.

Given the integer array `candyType` of length `n`, return _the**maximum** number of different types of candies she can eat if she only eats _`n / 2` _of them_.

**Example 1:**
    
    
    **Input:** candyType = [1,1,2,2,3,3]
    **Output:** 3
    **Explanation:** Alice can only eat 6 / 2 = 3 candies. Since there are only 3 types, she can eat one of each type.
    

**Example 2:**
    
    
    **Input:** candyType = [1,1,2,3]
    **Output:** 2
    **Explanation:** Alice can only eat 4 / 2 = 2 candies. Whether she eats types [1,2], [1,3], or [2,3], she still can only eat 2 different types.
    

**Example 3:**
    
    
    **Input:** candyType = [6,6,6,6]
    **Output:** 1
    **Explanation:** Alice can only eat 4 / 2 = 2 candies. Even though she can eat 2 candies, she only has 1 type.
    

**Constraints:**

  * `n == candyType.length`
  * `2 <= n <= 10^4`
  * `n` is even.
  * `-10^5 <= candyType[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0575_DistributeCandies.java`](./Solution0575_DistributeCandies.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Solution is to choose as many unique candy types as we can without exceeding the hard limit of n / 2 so the problem reduces to counting how many distinct candy types are there.

**Approach 1: HashSet**
Most obvious and versatile choice for our use case is to use a HashSet.

**Approach 2: Boolean array**
Leveraging on input limits, we can use a boolean array to achieve better runtime.

**Approach 3: BitSet**
We can alternatively use a bitset if we\'d like to optimize space.

_Explanation source: [original post](https://leetcode.com/problems/distribute-candies/solutions/1087856/)_

```java
import java.util.*;

public class Solution0575_DistributeCandies {
    public int distributeCandies(int[] candyType) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0575_DistributeCandiesTest.java`](../../../../../../test/java/leetcode/arrays/lc_0575_distribute_candies/java/Solution0575_DistributeCandiesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
