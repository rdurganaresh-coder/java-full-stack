<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2592 — Maximize Greatness of an Array

### *Sliding Window & Two Pointers · Array, Two Pointers, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2592** | 🟡 Medium | Array, Two Pointers, Greedy, Sorting | [`Solution2592_MaximizeGreatnessOfAnArray.java`](./Solution2592_MaximizeGreatnessOfAnArray.java) | [Open Problem](https://leetcode.com/problems/maximize-greatness-of-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 0-indexed integer array `nums`. You are allowed to permute `nums` into a new array `perm` of your choosing.

We define the **greatness** of `nums` be the number of indices `0 <= i < nums.length` for which `perm[i] > nums[i]`.

Return _the**maximum** possible greatness you can achieve after permuting_ `nums`.

**Example 1:**
    
    
    **Input:** nums = [1,3,5,2,1,3,1]
    **Output:** 4
    **Explanation:** One of the optimal rearrangements is perm = [2,5,1,3,3,1,1].
    At indices = 0, 1, 3, and 4, perm[i] > nums[i]. Hence, we return 4.

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 3
    **Explanation:** We can prove the optimal perm is [2,3,4,1].
    At indices = 0, 1, and 2, perm[i] > nums[i]. Hence, we return 3.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2592_MaximizeGreatnessOfAnArray.java`](./Solution2592_MaximizeGreatnessOfAnArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Solution 1**

Intuition is to compare elements, need to sort first.

To get as many `perm[i] > nums[i]` as possible,
we will try to put smallest `A[i]` on the right.

So we iterate `A`, and check if it\'s greater than `A[0]`.
If `A[0]` is done, we then try `A[1]` and so on.

So we can start with `res = 0` and `A[res]` is the next element to compare.

Finally return `res` directly.

**Complexity**

Time `O(sort)`
Space `O(sort)`
<br>

**Java**

**C++**

**Python**

<br>

**Solution 2**

Imagine `A` is sorted,
and we try to satify as many as possible but `k` elements.

How will we arrange the list?

before: `A[0] A[1]   ... A[n - 1 - k]`
after:  `A[k] A[1+k] ... A[n - 1]`

where
`A[0] < A[k]`
`A[1] < A[1 + k]`
`A[2] < A[2 + k]`
...
`A[n - 1 - k] < A[n - 1]`

This greedy arrange is the best plan to satify as many pairs as possible.
Note that `k` need to be bigger than the biggest frequency of `A[i]`,
otherwise there will be at least one `A[i] == A[i + k]`.

So the problem now is to find out the maximum frequency of `A`.
<br>

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**
Idea from @theabbie

_Explanation source: [original post](https://leetcode.com/problems/maximize-greatness-of-an-array/solutions/3312061/)_

```java
import java.util.*;

public class Solution2592_MaximizeGreatnessOfAnArray {
    public int maximizeGreatness(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2592_MaximizeGreatnessOfAnArrayTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2592_maximize_greatness_of_an_array/java/Solution2592_MaximizeGreatnessOfAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
