<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2585 — Number of Ways to Earn Points

### *Dynamic Programming · Array, Dynamic Programming, Knapsack Problem, Multiple Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2585** | 🔴 Hard | Array, Dynamic Programming, Knapsack Problem, Multiple Knapsack | [`Solution2585_NumberOfWaysToEarnPoints.java`](./Solution2585_NumberOfWaysToEarnPoints.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-earn-points/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a test that has `n` types of questions. You are given an integer `target` and a **0-indexed** 2D integer array `types` where `types[i] = [count_i, marks_i]` indicates that there are `count_i` questions of the `i^th` type, and each one of them is worth `marks_i` points.




Return _the number of ways you can earn**exactly** _`target` _points in the exam_. Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Note** that questions of the same type are indistinguishable.

  * For example, if there are `3` questions of the same type, then solving the `1^st` and `2^nd` questions is the same as solving the `1^st` and `3^rd` questions, or the `2^nd` and `3^rd` questions.



**Example 1:**
    
    
    **Input:** target = 6, types = [[6,1],[3,2],[2,3]]
    **Output:** 7
    **Explanation:** You can earn 6 points in one of the seven ways:
    - Solve 6 questions of the 0^th type: 1 + 1 + 1 + 1 + 1 + 1 = 6
    - Solve 4 questions of the 0^th type and 1 question of the 1^st type: 1 + 1 + 1 + 1 + 2 = 6
    - Solve 2 questions of the 0^th type and 2 questions of the 1^st type: 1 + 1 + 2 + 2 = 6
    - Solve 3 questions of the 0^th type and 1 question of the 2^nd type: 1 + 1 + 1 + 3 = 6
    - Solve 1 question of the 0^th type, 1 question of the 1^st type and 1 question of the 2^nd type: 1 + 2 + 3 = 6
    - Solve 3 questions of the 1^st type: 2 + 2 + 2 = 6
    - Solve 2 questions of the 2^nd type: 3 + 3 = 6
    

**Example 2:**
    
    
    **Input:** target = 5, types = [[50,1],[50,2],[50,5]]
    **Output:** 4
    **Explanation:** You can earn 5 points in one of the four ways:
    - Solve 5 questions of the 0^th type: 1 + 1 + 1 + 1 + 1 = 5
    - Solve 3 questions of the 0^th type and 1 question of the 1^st type: 1 + 1 + 1 + 2 = 5
    - Solve 1 questions of the 0^th type and 2 questions of the 1^st type: 1 + 2 + 2 = 5
    - Solve 1 question of the 2^nd type: 5
    

**Example 3:**
    
    
    **Input:** target = 18, types = [[6,1],[3,2],[2,3]]
    **Output:** 1
    **Explanation:** You can only earn 18 points by answering all questions.
    

**Constraints:**

  * `1 <= target <= 1000`
  * `n == types.length`
  * `1 <= n <= 50`
  * `types[i].length == 2`
  * `1 <= count_i, marks_i <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2585_NumberOfWaysToEarnPoints.java`](./Solution2585_NumberOfWaysToEarnPoints.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Classical [Knapsack Problems](https://en.wikipedia.org/wiki/List_of_knapsack_problems)
<br>

**Explanation**

`dp[i]` means the ways to reach `i` points.

Iterative each `[count, mark]` in question of all `types`.
we can do `1,2...,count` question right,
`dp[i]` can be reached from `dp[i - mark], dp[i - mark * 2] ... dp[i - mark * count]`.

Note that `dp[big]` depends on `dp[small]`,
if you change `dp[small]`first, we need to update `dp[big]` from old `dp[small]`.
So here I iterative from `dp[big]` to `dp[small]`.

We continuely do this and finally return `dp[target`.
<br>

**Complexity**

Time `O(target * n * count)`
Space `O(target)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-earn-points/solutions/3258120/)_

```java
import java.util.*;

public class Solution2585_NumberOfWaysToEarnPoints {
    public int waysToReachTarget(int target, int[][] types) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2585_NumberOfWaysToEarnPointsTest.java`](../../../../../../test/java/leetcode/dp/lc_2585_number_of_ways_to_earn_points/java/Solution2585_NumberOfWaysToEarnPointsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
