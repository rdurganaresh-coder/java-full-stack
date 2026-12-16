<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2170 — Minimum Operations to Make the Array Alternating

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2170** | 🟡 Medium | Array, Hash Table, Greedy, Counting | [`Solution2170_MinimumOperationsToMakeTheArrayAlternating.java`](./Solution2170_MinimumOperationsToMakeTheArrayAlternating.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-the-array-alternating/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` consisting of `n` positive integers.

The array `nums` is called **alternating** if:

  * `nums[i - 2] == nums[i]`, where `2 <= i <= n - 1`.
  * `nums[i - 1] != nums[i]`, where `1 <= i <= n - 1`.



In one **operation** , you can choose an index `i` and **change** `nums[i]` into **any** positive integer.

Return _the**minimum number of operations** required to make the array alternating_.

**Example 1:**
    
    
    **Input:** nums = [3,1,3,2,4,3]
    **Output:** 3
    **Explanation:**
    One way to make the array alternating is by converting it to [3,1,3,_**1**_ ,_**3**_ ,_**1**_].
    The number of operations required in this case is 3.
    It can be proven that it is not possible to make the array alternating in less than 3 operations. 
    

**Example 2:**
    
    
    **Input:** nums = [1,2,2,2,2]
    **Output:** 2
    **Explanation:**
    One way to make the array alternating is by converting it to [1,2,_**1**_ ,2,_**1**_].
    The number of operations required in this case is 2.
    Note that the array cannot be converted to [_**2**_ ,2,2,2,2] because in this case nums[0] == nums[1] which violates the conditions of an alternating array.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2170_MinimumOperationsToMakeTheArrayAlternating.java`](./Solution2170_MinimumOperationsToMakeTheArrayAlternating.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

- Store the frequencies of odd and even indexes.
- Then, keep track of maximum frequency of element in j and k variable.
-  It will give us how many elements __we don\'t need to change__. In last just find how many elements __we have to change by subtracting from total number of elements__.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-the-array-alternating/solutions/1766928/)_

```java
import java.util.*;

public class Solution2170_MinimumOperationsToMakeTheArrayAlternating {
    public int minimumOperations(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2170_MinimumOperationsToMakeTheArrayAlternatingTest.java`](../../../../../../test/java/leetcode/arrays/lc_2170_minimum_operations_to_make_the_array_alternating/java/Solution2170_MinimumOperationsToMakeTheArrayAlternatingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
