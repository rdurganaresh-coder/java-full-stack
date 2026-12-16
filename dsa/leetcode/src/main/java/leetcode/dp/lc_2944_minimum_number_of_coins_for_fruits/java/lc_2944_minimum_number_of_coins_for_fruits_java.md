<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2944 — Minimum Number of Coins for Fruits

### *Dynamic Programming · Array, Dynamic Programming, Queue, Heap (Priority Queue), Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2944** | 🟡 Medium | Array, Dynamic Programming, Queue, Heap (Priority Queue), Monotonic Queue | [`Solution2944_MinimumNumberOfCoinsForFruits.java`](./Solution2944_MinimumNumberOfCoinsForFruits.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-coins-for-fruits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an **0-indexed** integer array `prices` where `prices[i]` denotes the number of coins needed to purchase the `(i + 1)^th` fruit.

The fruit market has the following reward for each fruit:

  * If you purchase the `(i + 1)^th` fruit at `prices[i]` coins, you can get any number of the next `i` fruits for free.



**Note** that even if you **can** take fruit `j` for free, you can still purchase it for `prices[j - 1]` coins to receive its reward.

Return the **minimum** number of coins needed to acquire all the fruits.

**Example 1:**

**Input:** prices = [3,1,2]

**Output:** 4

**Explanation:**

  * Purchase the 1^st fruit with `prices[0] = 3` coins, you are allowed to take the 2^nd fruit for free.
  * Purchase the 2^nd fruit with `prices[1] = 1` coin, you are allowed to take the 3^rd fruit for free.
  * Take the 3^rd fruit for free.



Note that even though you could take the 2^nd fruit for free as a reward of buying 1^st fruit, you purchase it to receive its reward, which is more optimal.

**Example 2:**

**Input:** prices = [1,10,1,1]

**Output:** 2

**Explanation:**

  * Purchase the 1^st fruit with `prices[0] = 1` coin, you are allowed to take the 2^nd fruit for free.
  * Take the 2^nd fruit for free.
  * Purchase the 3^rd fruit for `prices[2] = 1` coin, you are allowed to take the 4^th fruit for free.
  * Take the 4^t^h fruit for free.



**Example 3:**

**Input:** prices = [26,18,6,12,49,7,45,45]

**Output:** 39

**Explanation:**

  * Purchase the 1^st fruit with `prices[0] = 26` coin, you are allowed to take the 2^nd fruit for free.
  * Take the 2^nd fruit for free.
  * Purchase the 3^rd fruit for `prices[2] = 6` coin, you are allowed to take the 4^th, 5^th and 6^th (the next three) fruits for free.
  * Take the 4^t^h fruit for free.
  * Take the 5^t^h fruit for free.
  * Purchase the 6^th fruit with `prices[5] = 7` coin, you are allowed to take the 8^th and 9^th fruit for free.
  * Take the 7^t^h fruit for free.
  * Take the 8^t^h fruit for free.



Note that even though you could take the 6^th fruit for free as a reward of buying 3^rd fruit, you purchase it to receive its reward, which is more optimal.

**Constraints:**

  * `1 <= prices.length <= 1000`
  * `1 <= prices[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2944_MinimumNumberOfCoinsForFruits.java`](./Solution2944_MinimumNumberOfCoinsForFruits.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Need to know**

You can read other `O(n^2)` brute force solution first,
this will help to understand dp relationship.
<br>

**Explanation**

`dp[i]` is the minimum number of coins needed to acquire all `i` first fruits.
We use a deque `q` to store the previous index of availbale good price.

Iterate each fruit,
we can buy it with price `A[i]`,

Before that we check if we can get it for free,
- we pop from deque front, if they are too small to get the free fruit.
- we pop from deque back, if they are more expensive thancurrent deal `dp[i] + A[i]`

Then we append the current index to the deque,
and use the top deal of deque to get `dp[i + 1] = dp[q[0]] + A[q[0]]``

Finally we return `dp[n]`.
<br>

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-coins-for-fruits/solutions/4331034/)_

```java
import java.util.*;

public class Solution2944_MinimumNumberOfCoinsForFruits {
    public int minimumCoins(int[] prices) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2944_MinimumNumberOfCoinsForFruitsTest.java`](../../../../../../test/java/leetcode/dp/lc_2944_minimum_number_of_coins_for_fruits/java/Solution2944_MinimumNumberOfCoinsForFruitsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
