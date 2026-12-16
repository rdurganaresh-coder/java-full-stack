<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3180 — Maximum Total Reward Using Operations I

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3180** | 🟡 Medium | Array, Dynamic Programming, Bit Manipulation, Sorting | [`Solution3180_MaximumTotalRewardUsingOperationsI.java`](./Solution3180_MaximumTotalRewardUsingOperationsI.java) | [Open Problem](https://leetcode.com/problems/maximum-total-reward-using-operations-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `rewardValues` of length `n`, representing the values of rewards.

Initially, your total reward `x` is 0, and all indices are **unmarked**. You are allowed to perform the following operation **any** number of times:

  * Choose an **unmarked** index `i` from the range `[0, n - 1]`.
  * If `rewardValues[i]` is **greater** than your current total reward `x`, then add `rewardValues[i]` to `x` (i.e., `x = x + rewardValues[i]`), and **mark** the index `i`.



Return an integer denoting the **maximum** _total reward_ you can collect by performing the operations optimally.

**Example 1:**

**Input:** rewardValues = [1,1,3,3]

**Output:** 4

**Explanation:**

During the operations, we can choose to mark the indices 0 and 2 in order, and the total reward will be 4, which is the maximum.

**Example 2:**

**Input:** rewardValues = [1,6,4,3,2]

**Output:** 11

**Explanation:**

Mark the indices 0, 2, and 1 in order. The total reward will then be 11, which is the maximum.

**Constraints:**

  * `1 <= rewardValues.length <= 2000`
  * `1 <= rewardValues[i] <= 2000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3180_MaximumTotalRewardUsingOperationsI.java`](./Solution3180_MaximumTotalRewardUsingOperationsI.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Dry Run few examples and observe how you can choose max value

**Easy Video Explanation**

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(N*N)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(N*N)

**If you like the solution Please Upvote and subscribe to my youtube channel**

***It Motivates me to record more videos***

*Thank you* \uD83D\uDE00

_Explanation source: [original post](https://leetcode.com/problems/maximum-total-reward-using-operations-i/solutions/5282063/)_

```java
import java.util.*;

public class Solution3180_MaximumTotalRewardUsingOperationsI {
    public int maxTotalReward(int[] rewardValues) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3180_MaximumTotalRewardUsingOperationsITest.java`](../../../../../../test/java/leetcode/dp/lc_3180_maximum_total_reward_using_operations_i/java/Solution3180_MaximumTotalRewardUsingOperationsITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
