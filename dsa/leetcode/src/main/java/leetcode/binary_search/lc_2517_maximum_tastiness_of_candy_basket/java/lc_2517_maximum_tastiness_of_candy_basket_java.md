<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2517 — Maximum Tastiness of Candy Basket

### *Binary Search · Array, Binary Search, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2517** | 🟡 Medium | Array, Binary Search, Greedy, Sorting | [`Solution2517_MaximumTastinessOfCandyBasket.java`](./Solution2517_MaximumTastinessOfCandyBasket.java) | [Open Problem](https://leetcode.com/problems/maximum-tastiness-of-candy-basket/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of positive integers `price` where `price[i]` denotes the price of the `i^th` candy and a positive integer `k`.

The store sells baskets of `k` **distinct** candies. The **tastiness** of a candy basket is the smallest absolute difference of the **prices** of any two candies in the basket.

Return _the**maximum** tastiness of a candy basket._

**Example 1:**
    
    
    **Input:** price = [13,5,1,8,21,2], k = 3
    **Output:** 8
    **Explanation:** Choose the candies with the prices [13,5,21].
    The tastiness of the candy basket is: min(|13 - 5|, |13 - 21|, |5 - 21|) = min(8, 8, 16) = 8.
    It can be proven that 8 is the maximum tastiness that can be achieved.
    

**Example 2:**
    
    
    **Input:** price = [1,3,1], k = 2
    **Output:** 2
    **Explanation:** Choose the candies with the prices [1,3].
    The tastiness of the candy basket is: min(|1 - 3|) = min(2) = 2.
    It can be proven that 2 is the maximum tastiness that can be achieved.
    

**Example 3:**
    
    
    **Input:** price = [7,7,7,7], k = 2
    **Output:** 0
    **Explanation:** Choosing any two distinct candies from the candies we have will result in a tastiness of 0.
    

**Constraints:**

  * `2 <= k <= price.length <= 10^5`
  * `1 <= price[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2517_MaximumTastinessOfCandyBasket.java`](./Solution2517_MaximumTastinessOfCandyBasket.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

We can use binary search to search the minimum difference. Since range is `0 - 10^9`, Time complexity will be `n * log(10 ^ 9) = 10 ^ 5 * 30`. This should be within constraints.

**Approach**

* Sort `prices`
* Run a binary search in the range `0 to 10 ^ 9`
* The check function iterates over the array `prices` and checks if the given value `x` can be the minimum difference for any subsequence of the array prices

**Complexity**

- Time complexity: O(nlog(10^9))

- Space complexity: O(sort)

_Explanation source: [original post](https://leetcode.com/problems/maximum-tastiness-of-candy-basket/solutions/2947983/)_

```java
import java.util.*;

public class Solution2517_MaximumTastinessOfCandyBasket {
    public int maximumTastiness(int[] price, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2517_MaximumTastinessOfCandyBasketTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2517_maximum_tastiness_of_candy_basket/java/Solution2517_MaximumTastinessOfCandyBasketTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
