<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1774 — Closest Dessert Cost

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Knapsack Problem, Mixed Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1774** | 🟡 Medium | Array, Dynamic Programming, Backtracking, Knapsack Problem, Mixed Knapsack | [`Solution1774_ClosestDessertCost.java`](./Solution1774_ClosestDessertCost.java) | [Open Problem](https://leetcode.com/problems/closest-dessert-cost/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You would like to make dessert and are preparing to buy the ingredients. You have `n` ice cream base flavors and `m` types of toppings to choose from. You must follow these rules when making your dessert:

  * There must be **exactly one** ice cream base.
  * You can add **one or more** types of topping or have no toppings at all.
  * There are **at most two** of **each type** of topping.



You are given three inputs:

  * `baseCosts`, an integer array of length `n`, where each `baseCosts[i]` represents the price of the `i^th` ice cream base flavor.
  * `toppingCosts`, an integer array of length `m`, where each `toppingCosts[i]` is the price of **one** of the `i^th` topping.
  * `target`, an integer representing your target price for dessert.



You want to make a dessert with a total cost as close to `target` as possible.

Return _the closest possible cost of the dessert to_`target`. If there are multiple, return _the**lower** one._

**Example 1:**
    
    
    **Input:** baseCosts = [1,7], toppingCosts = [3,4], target = 10
    **Output:** 10
    **Explanation:** Consider the following combination (all 0-indexed):
    - Choose base 1: cost 7
    - Take 1 of topping 0: cost 1 x 3 = 3
    - Take 0 of topping 1: cost 0 x 4 = 0
    Total: 7 + 3 + 0 = 10.
    

**Example 2:**
    
    
    **Input:** baseCosts = [2,3], toppingCosts = [4,5,100], target = 18
    **Output:** 17
    **Explanation:** Consider the following combination (all 0-indexed):
    - Choose base 1: cost 3
    - Take 1 of topping 0: cost 1 x 4 = 4
    - Take 2 of topping 1: cost 2 x 5 = 10
    - Take 0 of topping 2: cost 0 x 100 = 0
    Total: 3 + 4 + 10 + 0 = 17. You cannot make a dessert with a total cost of 18.
    

**Example 3:**
    
    
    **Input:** baseCosts = [3,10], toppingCosts = [2,5], target = 9
    **Output:** 8
    **Explanation:** It is possible to make desserts with cost 8 and 10. Return 8 as it is the lower cost.
    

**Constraints:**

  * `n == baseCosts.length`
  * `m == toppingCosts.length`
  * `1 <= n, m <= 10`
  * `1 <= baseCosts[i], toppingCosts[i] <= 10^4`
  * `1 <= target <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1774_ClosestDessertCost.java`](./Solution1774_ClosestDessertCost.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Java recursion with actual backtracking.
Since we need exactly one base, iterate through the bases.
With each base ice cream cost, try out all the toppings. For each topping, there are three options: 0/1/2 of each topping. Recurse into each of these options for the next topping.

Backtracking: stop recursion if cost already exceeds target since each topping has positive costs, we cannot get closer after exceeding.

_Explanation source: [original post](https://leetcode.com/problems/closest-dessert-cost/solutions/1087044/)_

```java
import java.util.*;

public class Solution1774_ClosestDessertCost {
    public int closestCost(int[] baseCosts, int[] toppingCosts, int target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1774_ClosestDessertCostTest.java`](../../../../../../test/java/leetcode/dp/lc_1774_closest_dessert_cost/java/Solution1774_ClosestDessertCostTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
