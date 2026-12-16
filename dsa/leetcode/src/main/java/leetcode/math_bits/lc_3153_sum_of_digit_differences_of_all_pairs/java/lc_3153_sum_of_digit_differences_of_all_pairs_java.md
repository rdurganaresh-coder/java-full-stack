<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3153 — Sum of Digit Differences of All Pairs

### *Bit Manipulation & Math · Array, Hash Table, Math, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3153** | 🟡 Medium | Array, Hash Table, Math, Counting | [`Solution3153_SumOfDigitDifferencesOfAllPairs.java`](./Solution3153_SumOfDigitDifferencesOfAllPairs.java) | [Open Problem](https://leetcode.com/problems/sum-of-digit-differences-of-all-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of **positive** integers where all integers have the **same** number of digits.

The **digit difference** between two integers is the _count_ of different digits that are in the **same** position in the two integers.

Return the **sum** of the **digit differences** between **all** pairs of integers in `nums`.

**Example 1:**

**Input:** nums = [13,23,12]

**Output:** 4

**Explanation:**  
We have the following:  
\- The digit difference between **1** 3 and **2** 3 is 1.  
\- The digit difference between 1**3** and 1**2** is 1.  
\- The digit difference between **23** and **12** is 2.  
So the total sum of digit differences between all pairs of integers is `1 + 1 + 2 = 4`.

**Example 2:**

**Input:** nums = [10,10,10,10]

**Output:** 0

**Explanation:**  
All the integers in the array are the same. So the total sum of digit differences between all pairs of integers will be 0.

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i] < 10^9`
  * All integers in `nums` have the same number of digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3153_SumOfDigitDifferencesOfAllPairs.java`](./Solution3153_SumOfDigitDifferencesOfAllPairs.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

There are `n * (n - 1) / 2`,
and `m` digits,
so `res` is atmost `n * (n - 1) / 2 * m`
<br>

**Explanation**

`count[i][v]` means the frequency of `v` of the `i`th digits.
Iterate all numbers and iterate all digits,
`res -= count[i][v]` remove the duplicate same pair of digits,
then increment the count of frequency by `count[i][v]++`

Finally return the result `res`
<br>

**Complexity**

Time `O(mn)`
Space `O(10m)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-digit-differences-of-all-pairs/solutions/5177497/)_

```java
import java.util.*;

public class Solution3153_SumOfDigitDifferencesOfAllPairs {
    public long sumDigitDifferences(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3153_SumOfDigitDifferencesOfAllPairsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3153_sum_of_digit_differences_of_all_pairs/java/Solution3153_SumOfDigitDifferencesOfAllPairsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
