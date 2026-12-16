<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2518 — Number of Great Partitions

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2518** | 🔴 Hard | Array, Dynamic Programming | [`Solution2518_NumberOfGreatPartitions.java`](./Solution2518_NumberOfGreatPartitions.java) | [Open Problem](https://leetcode.com/problems/number-of-great-partitions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of **positive** integers and an integer `k`.

**Partition** the array into two ordered **groups** such that each element is in exactly **one** group. A partition is called great if the **sum** of elements of each group is greater than or equal to `k`.

Return _the number of**distinct** great partitions_. Since the answer may be too large, return it **modulo** `10^9 + 7`.

Two partitions are considered distinct if some element `nums[i]` is in different groups in the two partitions.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4], k = 4
    **Output:** 6
    **Explanation:** The great partitions are: ([1,2,3], [4]), ([1,3], [2,4]), ([1,4], [2,3]), ([2,3], [1,4]), ([2,4], [1,3]) and ([4], [1,2,3]).
    

**Example 2:**
    
    
    **Input:** nums = [3,3,3], k = 4
    **Output:** 0
    **Explanation:** There are no great partitions for this array.
    

**Example 3:**
    
    
    **Input:** nums = [6,6], k = 2
    **Output:** 2
    **Explanation:** We can either put nums[0] in the first partition or in the second partition.
    The great partitions will be ([6], [6]) and ([6], [6]).
    

**Constraints:**

  * `1 <= nums.length, k <= 1000`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2518_NumberOfGreatPartitions.java`](./Solution2518_NumberOfGreatPartitions.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

we are asked to find the number of arrangement that both have size > k.
We can find out the number of cases that have size <= k,
then that a more regular Knapsack problem.
<br>

**Explanation**

If `sum(A) < k + k`,
two groups can not have enough size at the same time,
we can directly return `0`.

Since each integer can be put in either group 1 or group 2,
We have `2 ^ n` possible partition.

Now we are calculting the number of cases we need to eliminate.

We can apply Knapsack solution to find out `dp[i]`,
which indicates the number of cases that we have a group with size `i`.

For case that group 1 has size smaller than `k`,
`res -= dp[i]` for `i < k`.

For case that group 1 has size smaller than `k`,
`res -= dp[i]` for `i < k`.

In the above,
we duplicatly count the case that both groups have size smaller than `k`,
According to the Principle of Inclusion and Exclusion,
we need to do `res += dp[i]` for `i` that `sum(A) - i < k`.
<br>

**Complexity**

Time `O(nk)`
Space `O(k)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/number-of-great-partitions/solutions/2948009/)_

```java
import java.util.*;

public class Solution2518_NumberOfGreatPartitions {
    public int countPartitions(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2518_NumberOfGreatPartitionsTest.java`](../../../../../../test/java/leetcode/dp/lc_2518_number_of_great_partitions/java/Solution2518_NumberOfGreatPartitionsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
