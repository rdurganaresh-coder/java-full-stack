<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2952 — Minimum Number of Coins to be Added

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2952** | 🟡 Medium | Array, Greedy, Sorting | [`Solution2952_MinimumNumberOfCoinsToBeAdded.java`](./Solution2952_MinimumNumberOfCoinsToBeAdded.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-coins-to-be-added/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `coins`, representing the values of the coins available, and an integer `target`.

An integer `x` is **obtainable** if there exists a subsequence of `coins` that sums to `x`.

Return _the**minimum** number of coins **of any value** that need to be added to the array so that every integer in the range_ `[1, target]`_is**obtainable**_.

A **subsequence** of an array is a new **non-empty** array that is formed from the original array by deleting some (**possibly none**) of the elements without disturbing the relative positions of the remaining elements.

**Example 1:**
    
    
    **Input:** coins = [1,4,10], target = 19
    **Output:** 2
    **Explanation:** We need to add coins 2 and 8. The resulting array will be [1,2,4,8,10].
    It can be shown that all integers from 1 to 19 are obtainable from the resulting array, and that 2 is the minimum number of coins that need to be added to the array. 
    

**Example 2:**
    
    
    **Input:** coins = [1,4,10,5,7,19], target = 19
    **Output:** 1
    **Explanation:** We only need to add the coin 2. The resulting array will be [1,2,4,5,7,10,19].
    It can be shown that all integers from 1 to 19 are obtainable from the resulting array, and that 1 is the minimum number of coins that need to be added to the array. 
    

**Example 3:**
    
    
    **Input:** coins = [1,1,1], target = 20
    **Output:** 3
    **Explanation:** We need to add coins 4, 8, and 16. The resulting array will be [1,1,1,4,8,16].
    It can be shown that all integers from 1 to 20 are obtainable from the resulting array, and that 3 is the minimum number of coins that need to be added to the array.
    

**Constraints:**

  * `1 <= target <= 10^5`
  * `1 <= coins.length <= 10^5`
  * `1 <= coins[i] <= target`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2952_MinimumNumberOfCoinsToBeAdded.java`](./Solution2952_MinimumNumberOfCoinsToBeAdded.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

- The given problem can be solved using a greedy approach.
1. We sort the array initially.
2. Then, we iterate through the sorted array, and for each coin, we check whether it can contribute to the current maximum value or not.
3. If it can\'t, we add a new coin to the array to extend the reach.
4. We continue this process until we reach or exceed the target value.

**Approach**

**Check Contribution of Each Coin:**
- For each coin in the sorted array, check whether it can contribute to the current maximum value `current_max`.

- If the current coin is less than or equal to `current_max + 1`, it means this coin can contribute to the next value in the sequence. Increment the `current_max` by the value of the coin, and move to the next coin.

**Extend Reach by Adding a New Coin:**

- If the current coin cannot contribute to the next value `coins[index] > current_max + 1`, add a new coin to the array to extend the reach.
- Increment the `current_max` by doubling its current value and then incrementing it by 1.
- Increment the additions counter to keep track of the number of coins added.

**Complexity**

- Time complexity : O (NlogN)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-coins-to-be-added/solutions/4356100/)_

```java
import java.util.*;

public class Solution2952_MinimumNumberOfCoinsToBeAdded {
    public int minimumAddedCoins(int[] coins, int target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2952_MinimumNumberOfCoinsToBeAddedTest.java`](../../../../../../test/java/leetcode/arrays/lc_2952_minimum_number_of_coins_to_be_added/java/Solution2952_MinimumNumberOfCoinsToBeAddedTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
