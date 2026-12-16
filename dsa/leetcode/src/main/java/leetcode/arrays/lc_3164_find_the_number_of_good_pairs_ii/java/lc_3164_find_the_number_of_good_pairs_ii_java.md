<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3164 — Find the Number of Good Pairs II

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3164** | 🟡 Medium | Array, Hash Table | [`Solution3164_FindTheNumberOfGoodPairsIi.java`](./Solution3164_FindTheNumberOfGoodPairsIi.java) | [Open Problem](https://leetcode.com/problems/find-the-number-of-good-pairs-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given 2 integer arrays `nums1` and `nums2` of lengths `n` and `m` respectively. You are also given a **positive** integer `k`.

A pair `(i, j)` is called **good** if `nums1[i]` is divisible by `nums2[j] * k` (`0 <= i <= n - 1`, `0 <= j <= m - 1`).

Return the total number of **good** pairs.

**Example 1:**

**Input:** nums1 = [1,3,4], nums2 = [1,3,4], k = 1

**Output:** 5

**Explanation:**

The 5 good pairs are `(0, 0)`, `(1, 0)`, `(1, 1)`, `(2, 0)`, and `(2, 2)`.

**Example 2:**

**Input:** nums1 = [1,2,4,12], nums2 = [2,4], k = 3

**Output:** 2

**Explanation:**

The 2 good pairs are `(3, 0)` and `(3, 1)`.

**Constraints:**

  * `1 <= n, m <= 10^5`
  * `1 <= nums1[i], nums2[j] <= 10^6`
  * `1 <= k <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3164_FindTheNumberOfGoodPairsIi.java`](./Solution3164_FindTheNumberOfGoodPairsIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity: $$O(n* square root n)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-good-pairs-ii/solutions/5208991/)_

```java
import java.util.*;

public class Solution3164_FindTheNumberOfGoodPairsIi {
    public long numberOfPairs(int[] nums1, int[] nums2, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3164_FindTheNumberOfGoodPairsIiTest.java`](../../../../../../test/java/leetcode/arrays/lc_3164_find_the_number_of_good_pairs_ii/java/Solution3164_FindTheNumberOfGoodPairsIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
