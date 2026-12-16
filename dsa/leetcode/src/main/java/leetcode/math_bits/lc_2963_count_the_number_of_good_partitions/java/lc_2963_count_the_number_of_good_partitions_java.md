<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2963 — Count the Number of Good Partitions

### *Bit Manipulation & Math · Array, Hash Table, Math, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2963** | 🔴 Hard | Array, Hash Table, Math, Combinatorics | [`Solution2963_CountTheNumberOfGoodPartitions.java`](./Solution2963_CountTheNumberOfGoodPartitions.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-good-partitions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` consisting of **positive** integers.

A partition of an array into one or more **contiguous** subarrays is called **good** if no two subarrays contain the same number.

Return _the**total number** of good partitions of _`nums`.

Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 8
    **Explanation:** The 8 possible good partitions are: ([1], [2], [3], [4]), ([1], [2], [3,4]), ([1], [2,3], [4]), ([1], [2,3,4]), ([1,2], [3], [4]), ([1,2], [3,4]), ([1,2,3], [4]), and ([1,2,3,4]).
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1,1]
    **Output:** 1
    **Explanation:** The only possible good partition is: ([1,1,1,1]).
    

**Example 3:**
    
    
    **Input:** nums = [1,2,1,3]
    **Output:** 2
    **Explanation:** The 2 possible good partitions are: ([1,2,1], [3]) and ([1,2,1,3]).
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2963_CountTheNumberOfGoodPartitions.java`](./Solution2963_CountTheNumberOfGoodPartitions.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

1. All same integers should be in the same subarray

2. We can concat two subarray in good partition,
and it\'s still good.

3. If we can split into atmost `k` subarray,
then we have `k - 1` spaces we can concat two subarrays.
<br>

**Explanation**

One pass array `A`,
and record the last index of `A[i]` in hashmap `last`.

Initily we have at least one array,
so we initialize `res = 1`.
Then we iterate `A[i]`,
where `j` is the index of last occurrence of `A[i]`.

Each time we compare `i` and `j`:
If `i <= j`, it means the current subarray not finish yet.
If `i > j`, it means we can start a new subarray here.
We have two options here,
so we double our result `res`.

Finally, we return `res`
<br>

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-good-partitions/solutions/4384415/)_

```java
import java.util.*;

public class Solution2963_CountTheNumberOfGoodPartitions {
    public int numberOfGoodPartitions(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2963_CountTheNumberOfGoodPartitionsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2963_count_the_number_of_good_partitions/java/Solution2963_CountTheNumberOfGoodPartitionsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
