<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2167 — Minimum Time to Remove All Cars Containing Illegal Goods

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2167** | 🔴 Hard | String, Dynamic Programming | [`Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods.java`](./Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-remove-all-cars-containing-illegal-goods/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** binary string `s` which represents a sequence of train cars. `s[i] = '0'` denotes that the `i^th` car does **not** contain illegal goods and `s[i] = '1'` denotes that the `i^th` car does contain illegal goods.

As the train conductor, you would like to get rid of all the cars containing illegal goods. You can do any of the following three operations **any** number of times:

  1. Remove a train car from the **left** end (i.e., remove `s[0]`) which takes 1 unit of time.
  2. Remove a train car from the **right** end (i.e., remove `s[s.length - 1]`) which takes 1 unit of time.
  3. Remove a train car from **anywhere** in the sequence which takes 2 units of time.



Return _the**minimum** time to remove all the cars containing illegal goods_.

Note that an empty sequence of cars is considered to have no cars containing illegal goods.

**Example 1:**
    
    
    **Input:** s = "**_11_** 00** _1_** 0** _1_** "
    **Output:** 5
    **Explanation:** 
    One way to remove all the cars containing illegal goods from the sequence is to
    - remove a car from the left end 2 times. Time taken is 2 * 1 = 2.
    - remove a car from the right end. Time taken is 1.
    - remove the car containing illegal goods found in the middle. Time taken is 2.
    This obtains a total time of 2 + 1 + 2 = 5. 
    
    An alternative way is to
    - remove a car from the left end 2 times. Time taken is 2 * 1 = 2.
    - remove a car from the right end 3 times. Time taken is 3 * 1 = 3.
    This also obtains a total time of 2 + 3 = 5.
    
    5 is the minimum time taken to remove all the cars containing illegal goods. 
    There are no other ways to remove them with less time.
    

**Example 2:**
    
    
    **Input:** s = "00** _1_** 0"
    **Output:** 2
    **Explanation:**
    One way to remove all the cars containing illegal goods from the sequence is to
    - remove a car from the left end 3 times. Time taken is 3 * 1 = 3.
    This obtains a total time of 3.
    
    Another way to remove all the cars containing illegal goods from the sequence is to
    - remove the car containing illegal goods found in the middle. Time taken is 2.
    This obtains a total time of 2.
    
    Another way to remove all the cars containing illegal goods from the sequence is to 
    - remove a car from the right end 2 times. Time taken is 2 * 1 = 2. 
    This obtains a total time of 2.
    
    2 is the minimum time taken to remove all the cars containing illegal goods. 
    There are no other ways to remove them with less time.

**Constraints:**

  * `1 <= s.length <= 2 * 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods.java`](./Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

One pass from left to right.
`left` counts the cost to clear all illegal goods from `s[0]` to `s[i]`
`right` counts the cost to clear all illegal goods from `s[i+1]` to `s[n-1]`

If `s[i] == 1`, then update `left` value,
we take the minimum of these 2 options:
1) `i + 1`, by removing all left cars, `i + 1`
2) `left + 2`, previously remove cose + removing the current `s[i]`

`right = n - 1 - i`, be removing all right cars.
<br>

**Q&A**

Question:
- Right is not the minimum, it can be less than that `n - 1 - i`
Answer:
- Yes, that\'s true.
Imagine in best case, `s[i+1]` to `s[n-1]` is removed as the right part.
The cost for this case can be calculated when we iterate `s[i]`.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-remove-all-cars-containing-illegal-goods/solutions/1748704/)_

```java
import java.util.*;

public class Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods {
    public int minimumTime(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoodsTest.java`](../../../../../../test/java/leetcode/dp/lc_2167_minimum_time_to_remove_all_cars_containing_illegal_goods/java/Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoodsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
