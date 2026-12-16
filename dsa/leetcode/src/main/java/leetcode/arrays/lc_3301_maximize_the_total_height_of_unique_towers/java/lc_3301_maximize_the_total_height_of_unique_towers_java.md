<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3301 — Maximize the Total Height of Unique Towers

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3301** | 🟡 Medium | Array, Greedy, Sorting | [`Solution3301_MaximizeTheTotalHeightOfUniqueTowers.java`](./Solution3301_MaximizeTheTotalHeightOfUniqueTowers.java) | [Open Problem](https://leetcode.com/problems/maximize-the-total-height-of-unique-towers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `maximumHeight`, where `maximumHeight[i]` denotes the **maximum** height the `i^th` tower can be assigned.

Your task is to assign a height to each tower so that:

  1. The height of the `i^th` tower is a positive integer and does not exceed `maximumHeight[i]`.
  2. No two towers have the same height.



Return the **maximum** possible total sum of the tower heights. If it's not possible to assign heights, return `-1`.

**Example 1:**

**Input:** maximumHeight = [2,3,4,3]

**Output:** 10

**Explanation:**

We can assign heights in the following way: `[1, 2, 4, 3]`.

**Example 2:**

**Input:** maximumHeight = [15,10]

**Output:** 25

**Explanation:**

We can assign heights in the following way: `[15, 10]`.

**Example 3:**

**Input:** maximumHeight = [2,2,1]

**Output:** -1

**Explanation:**

It's impossible to assign positive heights to each index so that no two towers have the same height.

**Constraints:**

  * `1 <= maximumHeight.length <= 10^5`
  * `1 <= maximumHeight[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3301_MaximizeTheTotalHeightOfUniqueTowers.java`](./Solution3301_MaximizeTheTotalHeightOfUniqueTowers.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

- To maximize the total height while ensuring no two heights are the same, start from the tallest height and adjust downward as necessary.

**Approach**

- Sort the heights in ascending order.
- Iterate from the tallest to the shortest height, adjusting each height to ensure it\'s less than the previous assigned height, while keeping it above zero.

**Complexity**

- Time complexity:
  $$O(n \\log n)$$ \u2014 Sorting the array takes \\(O(n \\log n)\\), followed by a linear scan of \\(O(n)\\).

- Space complexity:
  $$O(1)$$ \u2014 No additional data structures are used; only variables for tracking.

**Upvote if you found this helpful! \uD83D\uDE0A**

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-total-height-of-unique-towers/solutions/5844348/)_

```java
import java.util.*;

public class Solution3301_MaximizeTheTotalHeightOfUniqueTowers {
    public long maximumTotalSum(int[] maximumHeight) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3301_MaximizeTheTotalHeightOfUniqueTowersTest.java`](../../../../../../test/java/leetcode/arrays/lc_3301_maximize_the_total_height_of_unique_towers/java/Solution3301_MaximizeTheTotalHeightOfUniqueTowersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
