<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2218 — Maximum Value of K Coins From Piles

### *Dynamic Programming · Array, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2218** | 🔴 Hard | Array, Dynamic Programming, Prefix Sum | [`Solution2218_MaximumValueOfKCoinsFromPiles.java`](./Solution2218_MaximumValueOfKCoinsFromPiles.java) | [Open Problem](https://leetcode.com/problems/maximum-value-of-k-coins-from-piles/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` **piles** of coins on a table. Each pile consists of a **positive number** of coins of assorted denominations.

In one move, you can choose any coin on **top** of any pile, remove it, and add it to your wallet.

Given a list `piles`, where `piles[i]` is a list of integers denoting the composition of the `i^th` pile from **top to bottom** , and a positive integer `k`, return _the**maximum total value** of coins you can have in your wallet if you choose **exactly**_ `k` _coins optimally_.

**Example 1:**

![](./images/lc_2218_maximum_value_of_k_coins_from_piles_img1.png)
    
    
    **Input:** piles = [[1,100,3],[7,8,9]], k = 2
    **Output:** 101
    **Explanation:**
    The above diagram shows the different ways we can choose k coins.
    The maximum total we can obtain is 101.
    

**Example 2:**
    
    
    **Input:** piles = [[100],[100],[100],[100],[100],[100],[1,1,1,1,1,1,700]], k = 7
    **Output:** 706
    **Explanation:** The maximum total can be obtained if we choose all coins from the last pile.
    

**Constraints:**

  * `n == piles.length`
  * `1 <= n <= 1000`
  * `1 <= piles[i][j] <= 10^5`
  * `1 <= k <= sum(piles[i].length) <= 2000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2218_MaximumValueOfKCoinsFromPiles.java`](./Solution2218_MaximumValueOfKCoinsFromPiles.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Top down dynamic programming.
Also noticed that some people already get accepted, a dp program.
<br>

**Explanation**

`dp[i,k]` means picking `k` elements from `pile[i]` to `pile[n-1]`.
We can pick 0,1,2,3... elements from the current `pile[i]` one by one.
It asks for the maximum total value of coins we can have,
so we need to return `max` of all the options.
<br>

**Complexity**

Time `O(nm)`
Space `O(nk)`
where `m = sum(piles[i].length) <= 2000`
<br>

**Java**
From @ssmegentle

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-of-k-coins-from-piles/solutions/1887010/)_

```java
import java.util.*;

public class Solution2218_MaximumValueOfKCoinsFromPiles {
    public int maxValueOfCoins(List<List<Integer>> piles, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2218_MaximumValueOfKCoinsFromPilesTest.java`](../../../../../../test/java/leetcode/dp/lc_2218_maximum_value_of_k_coins_from_piles/java/Solution2218_MaximumValueOfKCoinsFromPilesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
