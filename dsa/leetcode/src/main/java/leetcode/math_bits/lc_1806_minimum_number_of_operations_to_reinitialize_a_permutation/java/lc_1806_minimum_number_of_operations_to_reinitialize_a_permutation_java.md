<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1806 — Minimum Number of Operations to Reinitialize a Permutation

### *Bit Manipulation & Math · Array, Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1806** | 🟡 Medium | Array, Math, Simulation | [`Solution1806_MinimumNumberOfOperationsToReinitializeAPermutation.java`](./Solution1806_MinimumNumberOfOperationsToReinitializeAPermutation.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-reinitialize-a-permutation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an **even** integer `n`​​​​​​. You initially have a permutation `perm` of size `n`​​ where `perm[i] == i`​ **(0-indexed)** ​​​​.

In one operation, you will create a new array `arr`, and for each `i`:

  * If `i % 2 == 0`, then `arr[i] = perm[i / 2]`.
  * If `i % 2 == 1`, then `arr[i] = perm[n / 2 + (i - 1) / 2]`.



You will then assign `arr`​​​​ to `perm`.

Return _the minimum**non-zero** number of operations you need to perform on _`perm` _to return the permutation to its initial value._

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** 1
    **Explanation:** perm = [0,1] initially.
    After the 1^st operation, perm = [0,1]
    So it takes only 1 operation.
    

**Example 2:**
    
    
    **Input:** n = 4
    **Output:** 2
    **Explanation:** perm = [0,1,2,3] initially.
    After the 1^st operation, perm = [0,2,1,3]
    After the 2^nd operation, perm = [0,1,2,3]
    So it takes only 2 operations.
    

**Example 3:**
    
    
    **Input:** n = 6
    **Output:** 4
    

**Constraints:**

  * `2 <= n <= 1000`
  * `n`​​​​​​ is even.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1806_MinimumNumberOfOperationsToReinitializeAPermutation.java`](./Solution1806_MinimumNumberOfOperationsToReinitializeAPermutation.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

First i tried to find the pattern. After taking example the question conveterd to

`Imagine there is a infinite list and you are just tracking the index of  1. After how many repetation you find the `1` in the same position as it was in intial array i.e in index 1 . `

And the position of 1 gets updated as 2,4,8....Why? Because you know in every reps, even index gets value from `[index/2] `.

ex -> in 1st rep `list[2] = list [1]`. in 2nd rep` list[4] = list[2]`  .And so on

But we don\'t have infinite list. So index gets wrap around (n-1).
So when again the index  is 1 we return our ans.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-reinitialize-a-permutation/solutions/1131138/)_

```java
import java.util.*;

public class Solution1806_MinimumNumberOfOperationsToReinitializeAPermutation {
    public int reinitializePermutation(int n) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1806_MinimumNumberOfOperationsToReinitializeAPermutationTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1806_minimum_number_of_operations_to_reinitialize_a_permutation/java/Solution1806_MinimumNumberOfOperationsToReinitializeAPermutationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
