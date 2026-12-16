<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2453 — Destroy Sequential Targets

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2453** | 🟡 Medium | Array, Hash Table, Counting | [`Solution2453_DestroySequentialTargets.java`](./Solution2453_DestroySequentialTargets.java) | [Open Problem](https://leetcode.com/problems/destroy-sequential-targets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` consisting of positive integers, representing targets on a number line. You are also given an integer `space`.

You have a machine which can destroy targets. **Seeding** the machine with some `nums[i]` allows it to destroy all targets with values that can be represented as `nums[i] + c * space`, where `c` is any non-negative integer. You want to destroy the **maximum** number of targets in `nums`.

Return _the**minimum value** of _`nums[i]`_you can seed the machine with to destroy the maximum number of targets._

**Example 1:**
    
    
    **Input:** nums = [3,7,8,1,1,5], space = 2
    **Output:** 1
    **Explanation:** If we seed the machine with nums[3], then we destroy all targets equal to 1,3,5,7,9,... 
    In this case, we would destroy 5 total targets (all except for nums[2]). 
    It is impossible to destroy more than 5 targets, so we return nums[3].
    

**Example 2:**
    
    
    **Input:** nums = [1,3,5,2,4,6], space = 2
    **Output:** 1
    **Explanation:** Seeding the machine with nums[0], or nums[3] destroys 3 targets. 
    It is not possible to destroy more than 3 targets.
    Since nums[0] is the minimal integer that can destroy 3 targets, we return 1.
    

**Example 3:**
    
    
    **Input:** nums = [6,2,5], space = 100
    **Output:** 2
    **Explanation:** Whatever initial seed we select, we can only destroy 1 target. The minimal seed is nums[1].
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= space <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2453_DestroySequentialTargets.java`](./Solution2453_DestroySequentialTargets.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Q & A**

Q1: What does `freqs.merge(n, 1, Integer::sum)` mean in Java code?
A1: `freqs.merge(n, 1, Integer::sum)` is simiar to `freqs.put(n, freqs.getOrDefault(n, 0) + 1)`, which increase the frequency (occurrence) of `n` by `1`; The difference between them is that `merge` return the increased frequency but `put` returns old value: the frequency before being increased (or `null`).

**End of Q & A**

----

1. Count the frequencies of `remainder = nums[i] % space`;
2. Traverse the input array `nums` again and locate the minimum.

**Analysis:**

Time & space: `O(n)`, where `n = nums.length`.

----

_Explanation source: [original post](https://leetcode.com/problems/destroy-sequential-targets/solutions/2756360/)_

```java
import java.util.*;

public class Solution2453_DestroySequentialTargets {
    public int destroyTargets(int[] nums, int space) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2453_DestroySequentialTargetsTest.java`](../../../../../../test/java/leetcode/arrays/lc_2453_destroy_sequential_targets/java/Solution2453_DestroySequentialTargetsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
