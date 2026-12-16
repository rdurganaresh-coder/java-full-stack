<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2717 — Semi-Ordered Permutation

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2717** | 🟢 Easy | Array, Simulation | [`Solution2717_SemiOrderedPermutation.java`](./Solution2717_SemiOrderedPermutation.java) | [Open Problem](https://leetcode.com/problems/semi-ordered-permutation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** permutation of `n` integers `nums`.

A permutation is called **semi-ordered** if the first number equals `1` and the last number equals `n`. You can perform the below operation as many times as you want until you make `nums` a **semi-ordered** permutation:

  * Pick two adjacent elements in `nums`, then swap them.



Return _the minimum number of operations to make_`nums` _a**semi-ordered permutation**_.

A **permutation** is a sequence of integers from `1` to `n` of length `n` containing each number exactly once.

**Example 1:**
    
    
    **Input:** nums = [2,1,4,3]
    **Output:** 2
    **Explanation:** We can make the permutation semi-ordered using these sequence of operations: 
    1 - swap i = 0 and j = 1. The permutation becomes [1,2,4,3].
    2 - swap i = 2 and j = 3. The permutation becomes [1,2,3,4].
    It can be proved that there is no sequence of less than two operations that make nums a semi-ordered permutation. 
    

**Example 2:**
    
    
    **Input:** nums = [2,4,1,3]
    **Output:** 3
    **Explanation:** We can make the permutation semi-ordered using these sequence of operations:
    1 - swap i = 1 and j = 2. The permutation becomes [2,1,4,3].
    2 - swap i = 0 and j = 1. The permutation becomes [1,2,4,3].
    3 - swap i = 2 and j = 3. The permutation becomes [1,2,3,4].
    It can be proved that there is no sequence of less than three operations that make nums a semi-ordered permutation.
    

**Example 3:**
    
    
    **Input:** nums = [1,3,4,2,5]
    **Output:** 0
    **Explanation:** The permutation is already a semi-ordered permutation.
    

**Constraints:**

  * `2 <= nums.length == n <= 50`
  * `1 <= nums[i] <= 50`
  * `nums is a permutation.`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2717_SemiOrderedPermutation.java`](./Solution2717_SemiOrderedPermutation.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

If index of `1` is `i`,
`1` needs `i` swaps to be the first.

If index of `n` is `j`,
`n` needs `n - 1 - j` swaps to be the first.

If `i < j`,
`res` is `i + (n - 1 - j)`.

If `i > j`,
`res` is `i + (n - 1 - j) - 1`,
save one swap when swap `1` and `n`.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/semi-ordered-permutation/solutions/3595297/)_

```java
import java.util.*;

public class Solution2717_SemiOrderedPermutation {
    public int semiOrderedPermutation(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2717_SemiOrderedPermutationTest.java`](../../../../../../test/java/leetcode/arrays/lc_2717_semi_ordered_permutation/java/Solution2717_SemiOrderedPermutationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
