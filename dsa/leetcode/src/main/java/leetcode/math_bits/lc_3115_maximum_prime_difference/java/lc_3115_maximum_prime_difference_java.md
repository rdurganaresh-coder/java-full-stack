<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3115 — Maximum Prime Difference

### *Bit Manipulation & Math · Array, Math, Number Theory, Primality Test*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3115** | 🟡 Medium | Array, Math, Number Theory, Primality Test | [`Solution3115_MaximumPrimeDifference.java`](./Solution3115_MaximumPrimeDifference.java) | [Open Problem](https://leetcode.com/problems/maximum-prime-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

Return an integer that is the **maximum** distance between the **indices** of two (not necessarily different) prime numbers in `nums` _._

**Example 1:**

**Input:** nums = [4,2,9,5,3]

**Output:** 3

**Explanation:** `nums[1]`, `nums[3]`, and `nums[4]` are prime. So the answer is `|4 - 1| = 3`.

**Example 2:**

**Input:** nums = [4,8,2,8]

**Output:** 0

**Explanation:** `nums[2]` is prime. Because there is just one prime number, the answer is `|2 - 2| = 0`.

**Constraints:**

  * `1 <= nums.length <= 3 * 10^5`
  * `1 <= nums[i] <= 100`
  * The input is generated such that the number of prime numbers in the `nums` is at least one.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3115_MaximumPrimeDifference.java`](./Solution3115_MaximumPrimeDifference.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity $$O(n * math.sqrt(n))$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-prime-difference/solutions/5019512/)_

```java
import java.util.*;

public class Solution3115_MaximumPrimeDifference {
    public int maximumPrimeDifference(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3115_MaximumPrimeDifferenceTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3115_maximum_prime_difference/java/Solution3115_MaximumPrimeDifferenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
