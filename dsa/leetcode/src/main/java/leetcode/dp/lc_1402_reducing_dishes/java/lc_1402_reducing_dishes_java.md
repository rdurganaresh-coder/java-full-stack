<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1402 — Reducing Dishes

### *Dynamic Programming · Array, Dynamic Programming, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1402** | 🔴 Hard | Array, Dynamic Programming, Greedy, Sorting | [`Solution1402_ReducingDishes.java`](./Solution1402_ReducingDishes.java) | [Open Problem](https://leetcode.com/problems/reducing-dishes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A chef has collected data on the `satisfaction` level of his `n` dishes. Chef can cook any dish in 1 unit of time.

**Like-time coefficient** of a dish is defined as the time taken to cook that dish including previous dishes multiplied by its satisfaction level i.e. `time[i] * satisfaction[i]`.

Return the maximum sum of **like-time coefficient** that the chef can obtain after preparing some amount of dishes.

Dishes can be prepared in **any** order and the chef can discard some dishes to get this maximum value.

**Example 1:**
    
    
    **Input:** satisfaction = [-1,-8,0,5,-9]
    **Output:** 14
    **Explanation:** After Removing the second and last dish, the maximum total **like-time coefficient** will be equal to (-1*1 + 0*2 + 5*3 = 14).
    Each dish is prepared in one unit of time.

**Example 2:**
    
    
    **Input:** satisfaction = [4,3,2]
    **Output:** 20
    **Explanation:** Dishes can be prepared in any order, (2*1 + 3*2 + 4*3 = 20)
    

**Example 3:**
    
    
    **Input:** satisfaction = [-1,-4,-5]
    **Output:** 0
    **Explanation:** People do not like the dishes. No dish is prepared.
    

**Constraints:**

  * `n == satisfaction.length`
  * `1 <= n <= 500`
  * `-1000 <= satisfaction[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1402_ReducingDishes.java`](./Solution1402_ReducingDishes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please UPVOTE \uD83D\uDC4D**

**!! BIG ANNOUNCEMENT !!**

**Approach**

The problem can be solved using a greedy approach. First, we sort the input array in decreasing order. Then, we iterate over the array and calculate the prefix sums of the elements, adding each prefix sum to the result as long as it remains non-negative. If the prefix sum becomes negative at any point, we stop the iteration and return the current result.

**Intuition**

- The intuition behind the greedy approach is that the maximum satisfaction value is obtained by serving the most popular dishes first, and the least popular dishes last. By sorting the dishes in decreasing order of popularity, we can ensure that we serve the most popular dishes first, and thus maximize the satisfaction value.

- Next, we calculate the prefix sums of the sorted dishes, starting from the most popular dish. The prefix sum at index i represents the total satisfaction value obtained by serving the i most popular dishes in decreasing order. If the prefix sum at any point becomes negative, it means that the remaining dishes have a net negative contribution to the total satisfaction value, and we can stop serving them.

- By stopping the iteration as soon as the prefix sum becomes negative, we can ensure that we don\'t serve any dishes that have a net negative contribution to the total satisfaction value. This allows us to obtain the maximum satisfaction value while minimizing the number of dishes served.

**Please UPVOTE \uD83D\uDC4D**

_Explanation source: [original post](https://leetcode.com/problems/reducing-dishes/solutions/3353418/)_

```java
import java.util.*;

public class Solution1402_ReducingDishes {
    public int maxSatisfaction(int[] satisfaction) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1402_ReducingDishesTest.java`](../../../../../../test/java/leetcode/dp/lc_1402_reducing_dishes/java/Solution1402_ReducingDishesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
