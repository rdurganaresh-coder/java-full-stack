<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2530 — Maximal Score After Applying K Operations

### *Heaps & Priority Queues · Array, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2530** | 🟡 Medium | Array, Greedy, Heap (Priority Queue) | [`Solution2530_MaximalScoreAfterApplyingKOperations.java`](./Solution2530_MaximalScoreAfterApplyingKOperations.java) | [Open Problem](https://leetcode.com/problems/maximal-score-after-applying-k-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `k`. You have a **starting score** of `0`.

In one **operation** :

  1. choose an index `i` such that `0 <= i < nums.length`,
  2. increase your **score** by `nums[i]`, and
  3. replace `nums[i]` with `ceil(nums[i] / 3)`.



Return _the maximum possible**score** you can attain after applying **exactly**_ `k` _operations_.

The ceiling function `ceil(val)` is the least integer greater than or equal to `val`.

**Example 1:**
    
    
    **Input:** nums = [10,10,10,10,10], k = 5
    **Output:** 50
    **Explanation:** Apply the operation to each array element exactly once. The final score is 10 + 10 + 10 + 10 + 10 = 50.
    

**Example 2:**
    
    
    **Input:** nums = [1,10,3,3,3], k = 3
    **Output:** 17
    **Explanation:** You can do the following operations:
    Operation 1: Select i = 1, so nums becomes [1,**_4_** ,3,3,3]. Your score increases by 10.
    Operation 2: Select i = 1, so nums becomes [1,**_2_** ,3,3,3]. Your score increases by 4.
    Operation 3: Select i = 2, so nums becomes [1,2,_**1**_ ,3,3]. Your score increases by 3.
    The final score is 10 + 4 + 3 = 17.
    

**Constraints:**

  * `1 <= nums.length, k <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2530_MaximalScoreAfterApplyingKOperations.java`](./Solution2530_MaximalScoreAfterApplyingKOperations.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
we need a max heap that will always keep track of the top k largest elements
that is what we need
**Approach**

<!-- Describe your approach to solving the problem. -->
use inbuilt maxpriorotyqueue function to acheive this
simpley add the top k elemetns in the queue and return the anser while updating the elements along the way
**Complexity**

- Time complexity:O(nlogn)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximal-score-after-applying-k-operations/solutions/5909266/)_

```java
import java.util.*;

public class Solution2530_MaximalScoreAfterApplyingKOperations {
    public long maxKelements(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2530_MaximalScoreAfterApplyingKOperationsTest.java`](../../../../../../test/java/leetcode/heaps/lc_2530_maximal_score_after_applying_k_operations/java/Solution2530_MaximalScoreAfterApplyingKOperationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
