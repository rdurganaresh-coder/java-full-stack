<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2741 — Special Permutations

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2741** | 🟡 Medium | Array, Dynamic Programming, Bit Manipulation, Bitmask | [`Solution2741_SpecialPermutations.java`](./Solution2741_SpecialPermutations.java) | [Open Problem](https://leetcode.com/problems/special-permutations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` containing `n` **distinct** positive integers. A permutation of `nums` is called special if:

  * For all indexes `0 <= i < n - 1`, either `nums[i] % nums[i+1] == 0` or `nums[i+1] % nums[i] == 0`.



Return  _the total number of special permutations._ As the answer could be large, return it **modulo**`10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [2,3,6]
    **Output:** 2
    **Explanation:** [3,6,2] and [2,6,3] are the two special permutations of nums.
    

**Example 2:**
    
    
    **Input:** nums = [1,4,3]
    **Output:** 2
    **Explanation:** [3,1,4] and [4,1,3] are the two special permutations of nums.
    

**Constraints:**

  * `2 <= nums.length <= 14`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2741_SpecialPermutations.java`](./Solution2741_SpecialPermutations.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The intuition of the solution is that we can break down the problem of counting the number of special permutations into smaller subproblems. Each subproblem corresponds to a state, where the state is represented by a bitmask that indicates which numbers have already been used.

We can solve each subproblem recursively. The base case is when the state is all zeros, which corresponds to the case where no numbers have been used. In this case, there is only one special permutation, which is the empty permutation.

For the recursive case, we iterate over all the numbers that have not been used yet. For each number, we check if it is divisible by any of the numbers that have already been used. If it is, then we can add the number of special permutations for the next state to the total.

The total number of special permutations is the sum of the number of special permutations for all the states.

- Time complexity: O(N * (2 ^ N) * N)

- Space complexity: O(N * (2 ^ N) * N)

**C++ Code**

**Java Code**

**Python Code**

_Explanation source: [original post](https://leetcode.com/problems/special-permutations/solutions/3650962/)_

```java
import java.util.*;

public class Solution2741_SpecialPermutations {
    public int specialPerm(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2741_SpecialPermutationsTest.java`](../../../../../../test/java/leetcode/dp/lc_2741_special_permutations/java/Solution2741_SpecialPermutationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
