<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1383 — Maximum Performance of a Team

### *Heaps & Priority Queues · Array, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1383** | 🔴 Hard | Array, Greedy, Sorting, Heap (Priority Queue) | [`Solution1383_MaximumPerformanceOfATeam.java`](./Solution1383_MaximumPerformanceOfATeam.java) | [Open Problem](https://leetcode.com/problems/maximum-performance-of-a-team/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `n` and `k` and two integer arrays `speed` and `efficiency` both of length `n`. There are `n` engineers numbered from `1` to `n`. `speed[i]` and `efficiency[i]` represent the speed and efficiency of the `i^th` engineer respectively.

Choose **at most** `k` different engineers out of the `n` engineers to form a team with the maximum **performance**.

The performance of a team is the sum of its engineers' speeds multiplied by the minimum efficiency among its engineers.

Return _the maximum performance of this team_. Since the answer can be a huge number, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 2
    **Output:** 60
    **Explanation:** 
    We have the maximum performance of the team by selecting engineer 2 (with speed=10 and efficiency=4) and engineer 5 (with speed=5 and efficiency=7). That is, performance = (10 + 5) * min(4, 7) = 60.
    

**Example 2:**
    
    
    **Input:** n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 3
    **Output:** 68
    **Explanation:** This is the same example as the first but k = 3. We can select engineer 1, engineer 2 and engineer 5 to get the maximum performance of the team. That is, performance = (2 + 10 + 5) * min(5, 4, 7) = 68.
    

**Example 3:**
    
    
    **Input:** n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 4
    **Output:** 72
    

**Constraints:**

  * `1 <= k <= n <= 10^5`
  * `speed.length == n`
  * `efficiency.length == n`
  * `1 <= speed[i] <= 10^5`
  * `1 <= efficiency[i] <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1383_MaximumPerformanceOfATeam.java`](./Solution1383_MaximumPerformanceOfATeam.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

The trick to this problem, like many best product of **x** and **y** problems, is to find a way to iterate through one of the values in order, then evaluate the other value for each combination and take the **best** result. If we sort the engineers by **efficiency**, we can iterate downward through the engineers while evaluating the combined speed (**totalSpeed**) of the ideal group.

Since the index numbers between **speed** and **efficiency** correspond to each other, we shouldn\'t just sort **efficiency**, however. Instead, we can create another array of arrays (**ord**) with both stats combined into one array, then sort it based on the efficiency.

As we iterate through the engineers in **ord** order and add them to the available pool, we know that all the engineers so far are at or higher than **minEff**, so we\'re free to only choose the **k** fastest engineers for our group. To keep track of the sorted order of speeds of the engineers in our available pool, we can use a **min priority queue** (**sppq**) or **min heap** (**spheap**) structure. This way, we can eliminate the slowest engineer from our pool every time we add an engineer over the **k** limit. At each stop, we should also find the product of **totalSpeed** and the current minimum efficiency and update the **best** result if necessary.

It\'s important to note that the instructions say "at most" **k** engineers, so we should start keeping track of **best** right away. Also, we should remember to **modulo 1e9+7** before we **return best**.

 - _**Time Complexity: O(N * log(N))** where **N** is the length of **speed** or **efficiency**, for the sorting of **ord** and for the priority queue / heap_
 - _**Space Complexity: O(N)** for **ord** and **sppq** / **spheap**_

---

**Implementation**

The Javascript code would be even faster with a custom **heap** implementation. The **MinPriorityQueue()** npm is easier to use, but not as efficient.

Javascript is faster by passing only the index reference into the priority queue, rather than combining both stats into an array before storage.

---

**Javascript Code**

The best result for the code below is **204ms / 57.5MB** (beats 100% / 100%).

---

**Python Code**

The best result for the code below is **368ms / 29.8MB** (beats 95% / 99%).

---

**Java Code**

The best result for the code below is **38ms / 50.8MB** (beats 80% / 93%).

---

**C++ Code**

The best result for the code below is **68ms / 36.6MB** (beats 89% / 83%).

_Explanation source: [original post](https://leetcode.com/problems/maximum-performance-of-a-team/solutions/1252316/)_

```java
import java.util.*;

public class Solution1383_MaximumPerformanceOfATeam {
    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1383_MaximumPerformanceOfATeamTest.java`](../../../../../../test/java/leetcode/heaps/lc_1383_maximum_performance_of_a_team/java/Solution1383_MaximumPerformanceOfATeamTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
