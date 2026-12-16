<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3285 — Find Indices of Stable Mountains

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3285** | 🟢 Easy | Array | [`Solution3285_FindIndicesOfStableMountains.java`](./Solution3285_FindIndicesOfStableMountains.java) | [Open Problem](https://leetcode.com/problems/find-indices-of-stable-mountains/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` mountains in a row, and each mountain has a height. You are given an integer array `height` where `height[i]` represents the height of mountain `i`, and an integer `threshold`.

A mountain is called **stable** if the mountain just before it (**if it exists**) has a height **strictly greater** than `threshold`. **Note** that mountain 0 is **not** stable.

Return an array containing the indices of _all_ **stable** mountains in **any** order.

**Example 1:**

**Input:** height = [1,2,3,4,5], threshold = 2

**Output:** [3,4]

**Explanation:**

  * Mountain 3 is stable because `height[2] == 3` is greater than `threshold == 2`.
  * Mountain 4 is stable because `height[3] == 4` is greater than `threshold == 2`.



**Example 2:**

**Input:** height = [10,1,10,1,10], threshold = 3

**Output:** [1,3]

**Example 3:**

**Input:** height = [10,1,10,1,10], threshold = 10

**Output:** []

**Constraints:**

  * `2 <= n == height.length <= 100`
  * `1 <= height[i] <= 100`
  * `1 <= threshold <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Clean & Simple ✅ | Beats 100% ⚡ | Efficient 🚀 | Easy Explanation 📖 | Beginner Friendly 🌟 — [`Solution3285_FindIndicesOfStableMountains.java`](./Solution3285_FindIndicesOfStableMountains.java)

#### 📝 Explanation

**Intuition**

This problem asks us to find all mountains that are "stable" - meaning the mountain immediately before them has a height greater than a given threshold. We need to check each mountain (starting from index 1) and see if its predecessor meets the height requirement for stability.

**Approach**

We'll use a sequential validation approach:
1. **Skip first mountain**: Start iteration from index 1 since mountain 0 has no predecessor
2. **Predecessor check**: For each mountain at index i, examine the height of mountain at index i-1
3. **Threshold comparison**: Compare the predecessor's height with the given threshold
4. **Index collection**: If predecessor height exceeds threshold, add current mountain's index to results
5. **Complete scan**: Process all mountains except the first one

This approach identifies stable mountains by validating their predecessors against the stability threshold.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the number of mountains, as we examine each mountain once (except the first).

- Space complexity: $$O(k)$$
  Where k is the number of stable mountains found, for storing the result indices.

_Explanation source: [original post](https://leetcode.com/problems/find-indices-of-stable-mountains/solutions/7220152/)_

```java
import java.util.*;

public class Solution3285_FindIndicesOfStableMountains {
    public List<Integer> stableMountains(int[] height, int threshold) {
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i < height.length; i++) {
            if (height[i-1] > threshold) {
                result.add(i);
            }
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3285_FindIndicesOfStableMountainsTest.java`](../../../../../../test/java/leetcode/arrays/lc_3285_find_indices_of_stable_mountains/java/Solution3285_FindIndicesOfStableMountainsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
