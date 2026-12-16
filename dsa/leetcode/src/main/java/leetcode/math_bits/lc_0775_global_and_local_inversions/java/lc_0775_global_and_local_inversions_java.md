<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #775 — Global and Local Inversions

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#775** | 🟡 Medium | Array, Math | [`Solution0775_GlobalAndLocalInversions.java`](./Solution0775_GlobalAndLocalInversions.java) | [Open Problem](https://leetcode.com/problems/global-and-local-inversions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n` which represents a permutation of all the integers in the range `[0, n - 1]`.

The number of **global inversions** is the number of the different pairs `(i, j)` where:

  * `0 <= i < j < n`
  * `nums[i] > nums[j]`



The number of **local inversions** is the number of indices `i` where:

  * `0 <= i < n - 1`
  * `nums[i] > nums[i + 1]`



Return `true` _if the number of**global inversions** is equal to the number of **local inversions**_.

**Example 1:**
    
    
    **Input:** nums = [1,0,2]
    **Output:** true
    **Explanation:** There is 1 global inversion and 1 local inversion.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,0]
    **Output:** false
    **Explanation:** There are 2 global inversions and 1 local inversion.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `0 <= nums[i] < n`
  * All the integers of `nums` are **unique**.
  * `nums` is a permutation of all the numbers in the range `[0, n - 1]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0775_GlobalAndLocalInversions.java`](./Solution0775_GlobalAndLocalInversions.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

So the critical thing to understand here is that *every local inversion is also, by definition, a global inversion*. Any number that represents part of a global inversion, however, could represent more than one global inversion.

So then we should consider that the ideal version of **A** without any inversions would be one which is **strictly increasing**, which means that for all **i**, **A[i] = i**. *Any deviation from this results in an inversion*.

Also, the further **A[i]** deviates from **i**, the more global inversions are ultimately triggered. In fact, *the only possible way for the number of global inversions to be equal to the number of local inversions is if each number has a maximum deviation from ideal of only **1**, meaning that it represents only a single global inversion and a single local inversion*.

Consider the two cases:

**Case A**) A number is more than one *higher* than the ideal; for example, **i = 3**, **A[i] = 5**.

When **i** is **3**, that means we\'ve seen **3** numbers already, yet there are **5** numbers that are less than **5**. That then means that there are **at least 2** numbers that are less than **5** that we have not yet seen, which in turn means that there are **at least 2** global inversions triggered by this one deviation.

**Case B**) A number is more than one *lower* than the ideal; for example, **i = 3**, **A[i] = 1**.

When **i** is **3**, that means we\'ve seen **3** numbers already, yet only **1** number is less than **1**. That then means that **at least 2** of the numbers we\'ve seen are higher than **1**, which in turn means that we\'ve already triggered **at least 2** gobal inversions because of this one deviation.

Any move to offset these extra global inversions with additional local inversions would only trigger at least as many more global inversions.

So if we iterate through **A** and find any number that deviates more than **1** from its ideal, we can immediately **return false**. If we reach the end without triggering this, we can **return true**.

---

**Implementation**

This code is very basic in all languages.

---

**Javascript Code**

The best result for the code below is **84ms / 42.3MB** (beats 100% / 93%).

---

**Python Code**

The best result for the code below is **308ms / 14.9MB** (beats 100% / 92%).

---

**Java Code**

The best result for the code below is **0ms / 39.3MB** (beats 100% / 80%).

---

**C++ Code**

The best result for the code below is **36ms / 35.5MB** (beats 97% / 81%).

_Explanation source: [original post](https://leetcode.com/problems/global-and-local-inversions/solutions/1143422/)_

```java
import java.util.*;

public class Solution0775_GlobalAndLocalInversions {
    public boolean isIdealPermutation(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0775_GlobalAndLocalInversionsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0775_global_and_local_inversions/java/Solution0775_GlobalAndLocalInversionsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
