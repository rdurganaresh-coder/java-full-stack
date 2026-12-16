<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2786 — Visit Array Positions to Maximize Score

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2786** | 🟡 Medium | Array, Dynamic Programming | [`Solution2786_VisitArrayPositionsToMaximizeScore.java`](./Solution2786_VisitArrayPositionsToMaximizeScore.java) | [Open Problem](https://leetcode.com/problems/visit-array-positions-to-maximize-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and a positive integer `x`.

You are **initially** at position `0` in the array and you can visit other positions according to the following rules:

  * If you are currently in position `i`, then you can move to **any** position `j` such that `i < j`.
  * For each position `i` that you visit, you get a score of `nums[i]`.
  * If you move from a position `i` to a position `j` and the **parities** of `nums[i]` and `nums[j]` differ, then you lose a score of `x`.



Return _the**maximum** total score you can get_.

**Note** that initially you have `nums[0]` points.

**Example 1:**
    
    
    **Input:** nums = [2,3,6,1,9,2], x = 5
    **Output:** 13
    **Explanation:** We can visit the following positions in the array: 0 -> 2 -> 3 -> 4.
    The corresponding values are 2, 6, 1 and 9. Since the integers 6 and 1 have different parities, the move 2 -> 3 will make you lose a score of x = 5.
    The total score will be: 2 + 6 + 1 + 9 - 5 = 13.
    

**Example 2:**
    
    
    **Input:** nums = [2,4,6,8], x = 3
    **Output:** 20
    **Explanation:** All the integers in the array have the same parities, so we can visit all of them without losing any score.
    The total score is: 2 + 4 + 6 + 8 = 20.
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i], x <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2786_VisitArrayPositionsToMaximizeScore.java`](./Solution2786_VisitArrayPositionsToMaximizeScore.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The latest status depends on previous score,
so we can solve this problem with dp approach.
<br>

**Explanation**

`dp[0]` means the max score with last visit is even.
`dp[1]` means the max score with last visit is odd.

We initilize `dp[0]` and `dp[1]` with `-x` to be small enough.
Because we start with `A[0]`,
so `dp[A[0] & 1] = A[0]`

Then iterate each `A[i]` where `i > 0`:

One option to reach `A[i]`,
is going from same parities,
and get score `dp[A[i] & 1] + A[i]`.

The other option to reach `A[i]`,
is going from different parities,
and get score `dp[A[i] & 1 ^ 1] + A[i] - x`.

We update `dp[A[i] & 1]` with the max of both option,
continue doing this,
and finally return `max(dp[0], dp[1])`.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/visit-array-positions-to-maximize-score/solutions/3801776/)_

```java
import java.util.*;

public class Solution2786_VisitArrayPositionsToMaximizeScore {
    public long maxScore(int[] nums, int x) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2786_VisitArrayPositionsToMaximizeScoreTest.java`](../../../../../../test/java/leetcode/dp/lc_2786_visit_array_positions_to_maximize_score/java/Solution2786_VisitArrayPositionsToMaximizeScoreTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
