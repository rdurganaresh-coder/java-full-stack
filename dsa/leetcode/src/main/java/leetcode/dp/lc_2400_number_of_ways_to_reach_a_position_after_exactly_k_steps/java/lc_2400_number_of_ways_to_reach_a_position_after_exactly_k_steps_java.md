<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2400 — Number of Ways to Reach a Position After Exactly k Steps

### *Dynamic Programming · Math, Dynamic Programming, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2400** | 🟡 Medium | Math, Dynamic Programming, Combinatorics | [`Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps.java`](./Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-reach-a-position-after-exactly-k-steps/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **positive** integers `startPos` and `endPos`. Initially, you are standing at position `startPos` on an **infinite** number line. With one step, you can move either one position to the left, or one position to the right.

Given a positive integer `k`, return _the number of**different** ways to reach the position _`endPos` _starting from_`startPos` _, such that you perform**exactly** _`k` _steps_. Since the answer may be very large, return it **modulo** `10^9 + 7`.

Two ways are considered different if the order of the steps made is not exactly the same.

**Note** that the number line includes negative integers.

**Example 1:**
    
    
    **Input:** startPos = 1, endPos = 2, k = 3
    **Output:** 3
    **Explanation:** We can reach position 2 from 1 in exactly 3 steps in three ways:
    - 1 -> 2 -> 3 -> 2.
    - 1 -> 2 -> 1 -> 2.
    - 1 -> 0 -> 1 -> 2.
    It can be proven that no other way is possible, so we return 3.

**Example 2:**
    
    
    **Input:** startPos = 2, endPos = 5, k = 10
    **Output:** 0
    **Explanation:** It is impossible to reach position 5 from position 2 in exactly 10 steps.
    

**Constraints:**

  * `1 <= startPos, endPos, k <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps.java`](./Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Two sufficient and necessary conditions from `a` to `b` with `k` steps:
1. `abs(a - b) <= k`
2. `(a - b - k) % 2 == 0`

Otherwice no ways, directly return 0.

Now two eqations
`left + right = k`
`right - left = b - a`

So we can have `right = (b - a + k) / 2`.
The combinations is to pick `right` steps from `k` steps to go right.
return result `combination(k, right)`
<br>

**Complexity**

Time `O(klogk)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-reach-a-position-after-exactly-k-steps/solutions/2527381/)_

```java
import java.util.*;

public class Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps {
    public int numberOfWays(int startPos, int endPos, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2400_NumberOfWaysToReachAPositionAfterExactlyKStepsTest.java`](../../../../../../test/java/leetcode/dp/lc_2400_number_of_ways_to_reach_a_position_after_exactly_k_steps/java/Solution2400_NumberOfWaysToReachAPositionAfterExactlyKStepsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
