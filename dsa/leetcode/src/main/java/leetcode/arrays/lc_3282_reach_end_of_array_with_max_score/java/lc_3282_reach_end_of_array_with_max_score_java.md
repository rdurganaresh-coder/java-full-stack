<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3282 — Reach End of Array With Max Score

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3282** | 🟡 Medium | Array, Greedy | [`Solution3282_ReachEndOfArrayWithMaxScore.java`](./Solution3282_ReachEndOfArrayWithMaxScore.java) | [Open Problem](https://leetcode.com/problems/reach-end-of-array-with-max-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n`.

Your goal is to start at index `0` and reach index `n - 1`. You can only jump to indices **greater** than your current index.

The score for a jump from index `i` to index `j` is calculated as `(j - i) * nums[i]`.

Return the **maximum** possible **total score** by the time you reach the last index.

**Example 1:**

**Input:** nums = [1,3,1,5]

**Output:** 7

**Explanation:**

First, jump to index 1 and then jump to the last index. The final score is `1 * 1 + 2 * 3 = 7`.

**Example 2:**

**Input:** nums = [4,3,1,3,2]

**Output:** 16

**Explanation:**

Jump directly to the last index. The final score is `4 * 4 = 16`.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3282_ReachEndOfArrayWithMaxScore.java`](./Solution3282_ReachEndOfArrayWithMaxScore.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

`(j - i) * A[i]`
same to add `A[i]` for each step.

So the stradgy is greedy,
jump when `A[i] < A[j]`.
<br>

**Explanation**

For each step,
we increment `res += ma`,
where `ma` is the max `A[i]` up to now.
then we update `ma = max(ma, a)`
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**C++, version 2**

**Python**

**Python 1-line**

_Explanation source: [original post](https://leetcode.com/problems/reach-end-of-array-with-max-score/solutions/5753394/)_

```java
import java.util.*;

public class Solution3282_ReachEndOfArrayWithMaxScore {
    public long findMaximumScore(List<Integer> nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3282_ReachEndOfArrayWithMaxScoreTest.java`](../../../../../../test/java/leetcode/arrays/lc_3282_reach_end_of_array_with_max_score/java/Solution3282_ReachEndOfArrayWithMaxScoreTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
