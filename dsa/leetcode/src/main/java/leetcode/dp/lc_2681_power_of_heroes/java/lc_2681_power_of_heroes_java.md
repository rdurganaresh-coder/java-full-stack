<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2681 — Power of Heroes

### *Dynamic Programming · Array, Math, Dynamic Programming, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2681** | 🔴 Hard | Array, Math, Dynamic Programming, Sorting, Prefix Sum | [`Solution2681_PowerOfHeroes.java`](./Solution2681_PowerOfHeroes.java) | [Open Problem](https://leetcode.com/problems/power-of-heroes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` representing the strength of some heroes. The**power** of a group of heroes is defined as follows:

  * Let `i_0`, `i_1`, ... ,`i_k` be the indices of the heroes in a group. Then, the power of this group is `max(nums[i_0], nums[i_1], ... ,nums[i_k])^2 * min(nums[i_0], nums[i_1], ... ,nums[i_k])`.



Return _the sum of the**power** of all **non-empty** groups of heroes possible._ Since the sum could be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [2,1,4]
    **Output:** 141
    **Explanation:** 
    1^st group: [2] has power = 2^2 * 2 = 8.
    2^nd group: [1] has power = 1^2 * 1 = 1. 
    3^rd group: [4] has power = 4^2 * 4 = 64. 
    4^th group: [2,1] has power = 2^2 * 1 = 4. 
    5^th group: [2,4] has power = 4^2 * 2 = 32. 
    6^th group: [1,4] has power = 4^2 * 1 = 16. 
    ​​​​​​​7^th group: [2,1,4] has power = 4^2​​​​​​​ * 1 = 16. 
    The sum of powers of all groups is 8 + 1 + 64 + 4 + 32 + 16 + 16 = 141.
    
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** 7
    **Explanation:** A total of 7 groups are possible, and the power of each group will be 1. Therefore, the sum of the powers of all groups is 7.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2681_PowerOfHeroes.java`](./Solution2681_PowerOfHeroes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

> **I know almost nothing about English, pointing out the mistakes in my article would be much appreciated.**

> **In addition, I\'m too weak, please be critical of my ideas.**
---

**Intuition**

1. Since we just consider "combination" instead of "permutation", **sorting doesn\'t affect the final result.**
2. After sorting, we try to enumerate all (minimum $$a_i$$, maximum $$a_j$$) pairs, guarantee that $$i<j$$.
    For each pair, all elements between $$i$$ and $$j$$ can be independently selected to be included or not. **So there will be $$2^{j-i-1}$$ different combinations with minimum $$a_i$$ and maximum $$a_j$$.**

    The contribution of pair$$(a_i, a_j)$$ to the answer will be:
    $$c(i,j) = {a_{j}}^{2} \\cdot a_i \\cdot 2^{j-i-1}$$
3. As a result, the contribution of $$a_j$$ is the sum of all valid $$(i,j)$$\'s contribution:
    $$c(j) =\\sum\\limits_{i=0}^{j}c(i,j)$$
    In step 2, we have discussed the case $$i<j$$. And obviously, when $$i=j$$, the contribution is:
    $$c(j,j)={a_j}^3$$
    **So the total contribution of $$j$$ is:**
    $$c(j) = c(j,j) + \\sum\\limits_{i=0}^{j-1}c(i,j) ={a_{j}}^{3} + {a_{j}}^{2} \\cdot \\sum\\limits_{i=0}^{j-1} a_i \\cdot 2^{j-i-1}$$
4. Let\'s set $$S(j) = \\sum\\limits_{i=0}^{j-1} a_i \\cdot 2^{j-i-1}$$, so the $$c(j)$$ changes to:
    $$c(j) = {a_{j}}^{2} \\cdot [a_j + S(j)]$$
    Now, our task is to calculate $$S(j)$$ in a low average time, such as $$O(1)$$.
5. Obviously there is a sense that it is possible to **recursively derive $$S(j)$$ from $$S(j-1)$$.** We can easily get that:
    $$S(0) = 0$$
    $$S(j) = a_{j-1} + 2 \\cdot \\sum\\limits_{i=0}^{j-2} a_i \\cdot 2^{j-i-2} =  a_{j-1} + 2 S(j-1), j > 0$$
    *(That\'s because from $$j-1$$ to $$j$$, $$a_{j-1}$$ will be included for all $$i$$, so it offers a new independent choice.)*

6. Therefore, sort firstly, then traverse the array from front to back, and constantly maintain $$S(j)$$ and count.

**Complexity**

- Time complexity: $$O(n \\log n)$$
- Space complexity: $$O(1)$$ or $$O(\\log n)$$ or $$O(n)$$, depends on `sort` implementation.

_Explanation source: [original post](https://leetcode.com/problems/power-of-heroes/solutions/3520233/)_

```java
import java.util.*;

public class Solution2681_PowerOfHeroes {
    public int sumOfPower(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2681_PowerOfHeroesTest.java`](../../../../../../test/java/leetcode/dp/lc_2681_power_of_heroes/java/Solution2681_PowerOfHeroesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
