<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #629 — K Inverse Pairs Array

### *Dynamic Programming · Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#629** | 🔴 Hard | Dynamic Programming | [`Solution0629_KInversePairsArray.java`](./Solution0629_KInversePairsArray.java) | [Open Problem](https://leetcode.com/problems/k-inverse-pairs-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

For an integer array `nums`, an **inverse pair** is a pair of integers `[i, j]` where `0 <= i < j < nums.length` and `nums[i] > nums[j]`.

Given two integers n and k, return the number of different arrays consisting of numbers from `1` to `n` such that there are exactly `k` **inverse pairs**. Since the answer can be huge, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 3, k = 0
    **Output:** 1
    **Explanation:** Only the array [1,2,3] which consists of numbers from 1 to 3 has exactly 0 inverse pairs.
    

**Example 2:**
    
    
    **Input:** n = 3, k = 1
    **Output:** 2
    **Explanation:** The array [1,3,2] and [2,1,3] have exactly 1 inverse pair.
    

**Constraints:**

  * `1 <= n <= 1000`
  * `0 <= k <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0629_KInversePairsArray.java`](./Solution0629_KInversePairsArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

**Approaches**

(Also explained in the code)

1. **Dynamic Programming:**

    - Use a 2D array `dp` to store the number of arrays with at most `k` inverse pairs for each size i and number of inverse pairs `j`.
Initialize `dp[0][0]` to 1 as a base case.
1. **Recurrence Relation:**

    - For each `i` and `j`, iterate over `x` to compute the number of arrays with at most `k` inverse pairs.
    - Update `dp[i][j]` based on the recurrence relation: `dp[i][j] = (dp[i][j] + dp[i - 1][j - x]) % 1000000007`.
1. **Result:**

    - The final result is stored in `dp[n][k]`, representing the number of arrays with at most `k` inverse pairs for an array of size `n`.

**Complexity**

- Time complexity:
   $$O(n*k^2)$$

- Space complexity:
   $$O(n*k)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/k-inverse-pairs-array/solutions/4632048/)_

```java
import java.util.*;

public class Solution0629_KInversePairsArray {
    public int kInversePairs(int n, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0629_KInversePairsArrayTest.java`](../../../../../../test/java/leetcode/dp/lc_0629_k_inverse_pairs_array/java/Solution0629_KInversePairsArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
