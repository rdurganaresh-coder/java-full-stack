<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2335 — Minimum Amount of Time to Fill Cups

### *Heaps & Priority Queues · Array, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2335** | 🟢 Easy | Array, Greedy, Sorting, Heap (Priority Queue) | [`Solution2335_MinimumAmountOfTimeToFillCups.java`](./Solution2335_MinimumAmountOfTimeToFillCups.java) | [Open Problem](https://leetcode.com/problems/minimum-amount-of-time-to-fill-cups/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a water dispenser that can dispense cold, warm, and hot water. Every second, you can either fill up `2` cups with **different** types of water, or `1` cup of any type of water.

You are given a **0-indexed** integer array `amount` of length `3` where `amount[0]`, `amount[1]`, and `amount[2]` denote the number of cold, warm, and hot water cups you need to fill respectively. Return _the**minimum** number of seconds needed to fill up all the cups_.

**Example 1:**
    
    
    **Input:** amount = [1,4,2]
    **Output:** 4
    **Explanation:** One way to fill up the cups is:
    Second 1: Fill up a cold cup and a warm cup.
    Second 2: Fill up a warm cup and a hot cup.
    Second 3: Fill up a warm cup and a hot cup.
    Second 4: Fill up a warm cup.
    It can be proven that 4 is the minimum number of seconds needed.
    

**Example 2:**
    
    
    **Input:** amount = [5,4,4]
    **Output:** 7
    **Explanation:** One way to fill up the cups is:
    Second 1: Fill up a cold cup, and a hot cup.
    Second 2: Fill up a cold cup, and a warm cup.
    Second 3: Fill up a cold cup, and a warm cup.
    Second 4: Fill up a warm cup, and a hot cup.
    Second 5: Fill up a cold cup, and a hot cup.
    Second 6: Fill up a cold cup, and a warm cup.
    Second 7: Fill up a hot cup.
    

**Example 3:**
    
    
    **Input:** amount = [5,0,0]
    **Output:** 5
    **Explanation:** Every second, we fill up a cold cup.
    

**Constraints:**

  * `amount.length == 3`
  * `0 <= amount[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2335_MinimumAmountOfTimeToFillCups.java`](./Solution2335_MinimumAmountOfTimeToFillCups.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

It\'s a brain-teaser.

**Necessary conditions (lower bound)**
1. `res >= max(A)`
Because each time,
one type can reduce at most 1 cup,
so the final result is bigger or equal to `max(A)`

2. `res >= ceil(sum(A) / 2)`
Because each time,
we can fill up to 2 cups,
so the final result is bigger or equal to `ceil(sum(A) / 2)`

**Sufficient considtion (realizeable)**
One strategy is to greedily fill up 2 cups with different types of water.
Each step, we pick the 2 types with the most number of cups, until there is only one kind.

**Conclusion**
The lower bound is realizable,
so it\'s proved as the minimum steps.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-amount-of-time-to-fill-cups/solutions/2261394/)_

```java
import java.util.*;

public class Solution2335_MinimumAmountOfTimeToFillCups {
    public int fillCups(int[] amount) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2335_MinimumAmountOfTimeToFillCupsTest.java`](../../../../../../test/java/leetcode/heaps/lc_2335_minimum_amount_of_time_to_fill_cups/java/Solution2335_MinimumAmountOfTimeToFillCupsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
