<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2961 — Double Modular Exponentiation

### *Bit Manipulation & Math · Array, Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2961** | 🟡 Medium | Array, Math, Simulation | [`Solution2961_DoubleModularExponentiation.java`](./Solution2961_DoubleModularExponentiation.java) | [Open Problem](https://leetcode.com/problems/double-modular-exponentiation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D array `variables` where `variables[i] = [a_i, b_i, c_i, m_i]`, and an integer `target`.

An index `i` is **good** if the following formula holds:

  * `0 <= i < variables.length`
  * `((a_i^bi % 10)^ci) % m_i == target`



Return _an array consisting of**good** indices in **any order**_.

**Example 1:**
    
    
    **Input:** variables = [[2,3,3,10],[3,3,3,1],[6,1,1,4]], target = 2
    **Output:** [0,2]
    **Explanation:** For each index i in the variables array:
    1) For the index 0, variables[0] = [2,3,3,10], (2^3 % 10)^3 % 10 = 2.
    2) For the index 1, variables[1] = [3,3,3,1], (3^3 % 10)^3 % 1 = 0.
    3) For the index 2, variables[2] = [6,1,1,4], (6^1 % 10)^1 % 4 = 2.
    Therefore we return [0,2] as the answer.
    

**Example 2:**
    
    
    **Input:** variables = [[39,3,1000,1000]], target = 17
    **Output:** []
    **Explanation:** For each index i in the variables array:
    1) For the index 0, variables[0] = [39,3,1000,1000], (39^3 % 10)^1000 % 1000 = 1.
    Therefore we return [] as the answer.
    

**Constraints:**

  * `1 <= variables.length <= 100`
  * `variables[i] == [a_i, b_i, c_i, m_i]`
  * `1 <= a_i, b_i, c_i, m_i <= 10^3`
  * `0 <= target <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2961_DoubleModularExponentiation.java`](./Solution2961_DoubleModularExponentiation.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

**Approaches**

**(Also explained in the code)**

- The code calculates two values, `n1` and `n2`, using the given formula for each subarray in the `variables` vector.
- `n1` is obtained by calculating `$$(m^b)$$ %10` and `n2` is obtained by calculating `$$(n1^c)$$ %d`.
- If `n2` matches the target, the index `k` is added to the ans vector.

**Complexity**

- *Time complexity:*
   $$O(n)$$

- *Space complexity:*
   $$O(1)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/double-modular-exponentiation/solutions/4384579/)_

```java
import java.util.*;

public class Solution2961_DoubleModularExponentiation {
    public List<Integer> getGoodIndices(int[][] variables, int target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2961_DoubleModularExponentiationTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2961_double_modular_exponentiation/java/Solution2961_DoubleModularExponentiationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
