<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2455 — Average Value of Even Numbers That Are Divisible by Three

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2455** | 🟢 Easy | Array, Math | [`Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree.java`](./Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree.java) | [Open Problem](https://leetcode.com/problems/average-value-of-even-numbers-that-are-divisible-by-three/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` of **positive** integers, return _the average value of all even integers that are divisible by_ `3` _._

Note that the **average** of `n` elements is the **sum** of the `n` elements divided by `n` and **rounded down** to the nearest integer.

**Example 1:**
    
    
    **Input:** nums = [1,3,6,10,12,15]
    **Output:** 9
    **Explanation:** 6 and 12 are even numbers that are divisible by 3. (6 + 12) / 2 = 9.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,4,7,10]
    **Output:** 0
    **Explanation:** There is no single number that satisfies the requirement, so return 0.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree.java`](./Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Every number thats divisible by 2 and 3 is divisible by 6

_Explanation source: [original post](https://leetcode.com/problems/average-value-of-even-numbers-that-are-divisible-by-three/solutions/2758042/)_

```java
import java.util.*;

public class Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree {
    public int averageValue(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThreeTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2455_average_value_of_even_numbers_that_are_divisible_by_three/java/Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
