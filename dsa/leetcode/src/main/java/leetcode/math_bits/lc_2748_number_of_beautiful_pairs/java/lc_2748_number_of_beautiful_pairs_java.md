<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2748 — Number of Beautiful Pairs

### *Bit Manipulation & Math · Array, Hash Table, Math, Counting, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2748** | 🟢 Easy | Array, Hash Table, Math, Counting, Number Theory | [`Solution2748_NumberOfBeautifulPairs.java`](./Solution2748_NumberOfBeautifulPairs.java) | [Open Problem](https://leetcode.com/problems/number-of-beautiful-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. A pair of indices `i`, `j` where `0 <= i < j < nums.length` is called beautiful if the **first digit** of `nums[i]` and the **last digit** of `nums[j]` are **coprime**.

Return _the total number of beautiful pairs in_`nums`.

Two integers `x` and `y` are **coprime** if there is no integer greater than 1 that divides both of them. In other words, `x` and `y` are coprime if `gcd(x, y) == 1`, where `gcd(x, y)` is the **greatest common divisor** of `x` and `y`.

**Example 1:**
    
    
    **Input:** nums = [2,5,1,4]
    **Output:** 5
    **Explanation:** There are 5 beautiful pairs in nums:
    When i = 0 and j = 1: the first digit of nums[0] is 2, and the last digit of nums[1] is 5. We can confirm that 2 and 5 are coprime, since gcd(2,5) == 1.
    When i = 0 and j = 2: the first digit of nums[0] is 2, and the last digit of nums[2] is 1. Indeed, gcd(2,1) == 1.
    When i = 1 and j = 2: the first digit of nums[1] is 5, and the last digit of nums[2] is 1. Indeed, gcd(5,1) == 1.
    When i = 1 and j = 3: the first digit of nums[1] is 5, and the last digit of nums[3] is 4. Indeed, gcd(5,4) == 1.
    When i = 2 and j = 3: the first digit of nums[2] is 1, and the last digit of nums[3] is 4. Indeed, gcd(1,4) == 1.
    Thus, we return 5.
    

**Example 2:**
    
    
    **Input:** nums = [11,21,12]
    **Output:** 2
    **Explanation:** There are 2 beautiful pairs:
    When i = 0 and j = 1: the first digit of nums[0] is 1, and the last digit of nums[1] is 1. Indeed, gcd(1,1) == 1.
    When i = 0 and j = 2: the first digit of nums[0] is 1, and the last digit of nums[2] is 2. Indeed, gcd(1,2) == 1.
    Thus, we return 2.
    

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 9999`
  * `nums[i] % 10 != 0`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2748_NumberOfBeautifulPairs.java`](./Solution2748_NumberOfBeautifulPairs.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Analysis:**
`gcd(x, y)` cost `O(log(min(x, y)))`, therefore

Time: `O(n ^ 2 * log(max(nums)))`, space: `O(1)`, where `n = nums.length`.

_Explanation source: [original post](https://leetcode.com/problems/number-of-beautiful-pairs/solutions/3679155/)_

```java
import java.util.*;

public class Solution2748_NumberOfBeautifulPairs {
    public int countBeautifulPairs(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2748_NumberOfBeautifulPairsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2748_number_of_beautiful_pairs/java/Solution2748_NumberOfBeautifulPairsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
