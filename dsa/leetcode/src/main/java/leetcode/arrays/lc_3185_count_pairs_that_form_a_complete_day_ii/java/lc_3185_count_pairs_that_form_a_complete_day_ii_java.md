<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3185 — Count Pairs That Form a Complete Day II

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3185** | 🟡 Medium | Array, Hash Table, Counting | [`Solution3185_CountPairsThatFormACompleteDayIi.java`](./Solution3185_CountPairsThatFormACompleteDayIi.java) | [Open Problem](https://leetcode.com/problems/count-pairs-that-form-a-complete-day-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `hours` representing times in **hours** , return an integer denoting the number of pairs `i`, `j` where `i < j` and `hours[i] + hours[j]` forms a **complete day**.

A **complete day** is defined as a time duration that is an **exact** **multiple** of 24 hours.

For example, 1 day is 24 hours, 2 days is 48 hours, 3 days is 72 hours, and so on.

**Example 1:**

**Input:** hours = [12,12,30,24,24]

**Output:** 2

**Explanation:** The pairs of indices that form a complete day are `(0, 1)` and `(3, 4)`.

**Example 2:**

**Input:** hours = [72,48,24,3]

**Output:** 3

**Explanation:** The pairs of indices that form a complete day are `(0, 1)`, `(0, 2)`, and `(1, 2)`.

**Constraints:**

  * `1 <= hours.length <= 5 * 10^5`
  * `1 <= hours[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3185_CountPairsThatFormACompleteDayIi.java`](./Solution3185_CountPairsThatFormACompleteDayIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Topic** :  HashTable
Hash Table is a data structure which stores data in an associative manner. In a hash table, data is stored in an array format, where each data value has its own unique index value. Access of data becomes very fast if we know the index of the desired data.

Thus, it becomes a data structure in which insertion and search operations are very fast irrespective of the size of the data. Hash Table uses an array as a storage medium and uses hash technique to generate an index where an element is to be inserted or is to be located from. (Tutorialspoint)
___

**Solution**

Does the task of finding two numbers that satisfy a condition sound familiar to you? Yes, this is the first time when you open Leetcode. [Two Sum](https://leetcode.com/problems/two-sum/)

In this task, our objective is to find pairs of numbers whose sum is divisible by `24`. To find pairs of numbers whose sum is divisible by `24`, they must satisfy:
* `(num1 + num2) % 24 = 0` or
* `(24 - num1 % 24) % 24 = num2 % 24`

Deviation

With the approach described above, we store `hours[i] % 24` in our hashtable for fast look-up. To find an index `j` such that `(hours[j] + hours[i]) % 24 = 0` where `j < i`, we simply check how many `j` satisfy `(24 - hours[i] % 24) % 24 = hours[j] % 24`.  As `hours[j] % 24` is already stored in out hashtable, this allows us to efficiently count pairs of hours that sum to a multiple of 24.

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-that-form-a-complete-day-ii/solutions/5319811/)_

```java
import java.util.*;

public class Solution3185_CountPairsThatFormACompleteDayIi {
    public long countCompleteDayPairs(int[] hours) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3185_CountPairsThatFormACompleteDayIiTest.java`](../../../../../../test/java/leetcode/arrays/lc_3185_count_pairs_that_form_a_complete_day_ii/java/Solution3185_CountPairsThatFormACompleteDayIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
