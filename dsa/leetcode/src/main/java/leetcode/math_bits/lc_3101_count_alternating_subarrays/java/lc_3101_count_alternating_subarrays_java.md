<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3101 — Count Alternating Subarrays

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3101** | 🟡 Medium | Array, Math | [`Solution3101_CountAlternatingSubarrays.java`](./Solution3101_CountAlternatingSubarrays.java) | [Open Problem](https://leetcode.com/problems/count-alternating-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary array `nums`.

We call a subarray **alternating** if **no** two **adjacent** elements in the subarray have the **same** value.

Return _the number of alternating subarrays in_`nums`.

**Example 1:**

**Input:** nums = [0,1,1,1]

**Output:** 5

**Explanation:**

The following subarrays are alternating: `[0]`, `[1]`, `[1]`, `[1]`, and `[0,1]`.

**Example 2:**

**Input:** nums = [1,0,1,0]

**Output:** 10

**Explanation:**

Every subarray of the array is alternating. There are 10 possible subarrays that we can choose.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums[i]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3101_CountAlternatingSubarrays.java`](./Solution3101_CountAlternatingSubarrays.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- Compare the current element with the previous element.
- If they are different, increase the length of the window.
- If they are same, then calculate the number of subarrays that can be created.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Have two pointers, `start` and `end` to keep track of the current window with alternating `0s` and `1s`. The length of the of the current subarray `length` is given by `end - start`.
- Calculate the number of subarrays that can be formed for any array of length `n` with the following formula.
n
\u2211 i = 1 + 2 + 3 + 4 + ... + n = n*(n+1)/2
i=1
- Update the `start` of the window and `end` of the window.
**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-alternating-subarrays/solutions/4949975/)_

```java
import java.util.*;

public class Solution3101_CountAlternatingSubarrays {
    public long countAlternatingSubarrays(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3101_CountAlternatingSubarraysTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3101_count_alternating_subarrays/java/Solution3101_CountAlternatingSubarraysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
