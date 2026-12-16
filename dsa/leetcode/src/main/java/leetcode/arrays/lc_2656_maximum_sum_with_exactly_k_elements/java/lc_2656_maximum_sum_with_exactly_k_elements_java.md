<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2656 — Maximum Sum With Exactly K Elements

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2656** | 🟢 Easy | Array, Greedy | [`Solution2656_MaximumSumWithExactlyKElements.java`](./Solution2656_MaximumSumWithExactlyKElements.java) | [Open Problem](https://leetcode.com/problems/maximum-sum-with-exactly-k-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `k`. Your task is to perform the following operation **exactly** `k` times in order to maximize your score:

  1. Select an element `m` from `nums`.
  2. Remove the selected element `m` from the array.
  3. Add a new element with a value of `m + 1` to the array.
  4. Increase your score by `m`.



Return _the maximum score you can achieve after performing the operation exactly_ `k` _times._

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5], k = 3
    **Output:** 18
    **Explanation:** We need to choose exactly 3 elements from nums to maximize the sum.
    For the first iteration, we choose 5. Then sum is 5 and nums = [1,2,3,4,6]
    For the second iteration, we choose 6. Then sum is 5 + 6 and nums = [1,2,3,4,7]
    For the third iteration, we choose 7. Then sum is 5 + 6 + 7 = 18 and nums = [1,2,3,4,8]
    So, we will return 18.
    It can be proven, that 18 is the maximum answer that we can achieve.
    

**Example 2:**
    
    
    **Input:** nums = [5,5,5], k = 2
    **Output:** 11
    **Explanation:** We need to choose exactly 2 elements from nums to maximize the sum.
    For the first iteration, we choose 5. Then sum is 5 and nums = [5,5,6]
    For the second iteration, we choose 6. Then sum is 5 + 6 = 11 and nums = [5,5,7]
    So, we will return 11.
    It can be proven, that 11 is the maximum answer that we can achieve.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`
  * `1 <= k <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 😼 O(n log n) -> O(n+k) -> O(n) full walk-through :) — [`Solution2656_MaximumSumWithExactlyKElements.java`](./Solution2656_MaximumSumWithExactlyKElements.java)

#### 📝 Explanation

**Contents**

- [#1 Brute Force using Max-Heap](#1-brute-force-using-max-heap)
    - [Idea 1](#idea-1)
- [#2 Simulation without Heap](#2-simulation-without-heap)
    - [Idea 2](#idea-2)
- [#3 Closed Form using Gauss Sum](#3-closed-form-using-gauss-sum)

**1 Brute Force using Max-Heap**

The problem is asking us to repeat this k times: take the current maximum, add it to the score, then put it back increased by 1. The most literal way to implement "always take the current maximum" is a max-heap.

- **Time Complexity:** O(n + k log n)
- **Space Complexity:** O(n)

_Note: I've only implemented it for languages that support heaps easily_

**Idea 1**

Look closely at what actually happens to the heap. We always take the maximum and put back `m + 1`. Since `m` was already greater than or equal to every other element, `m + 1` is also greater than or equal to every other element. That means the same element stays the maximum for every single one of the k operations.

If the maximum never changes identity, we never need to compare it against the rest of the array again, and we never need a heap at all. We only need to know the maximum once, then increment a single counter k times.

**2 Simulation without Heap**

- **Time Complexity:** O(n + k)
- **Space Complexity:** O(1)

**Idea 2**

The loop above adds `max`, then `max + 1`, then `max + 2`, and so on, for k terms in total. That is just an arithmetic series:

$$
r = max + (max+1) + (max+2) + \dots + (max+k-1)
$$

This can be split into k copies of `max`, plus the sum of `0` through `k-1`, which is the classic Gauss sum:

$$
r = k \cdot max + \frac{(k-1)k}{2}
$$

Once we have this formula, the loop over k can be dropped entirely.

**3 Closed Form using Gauss Sum**

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

---

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-with-exactly-k-elements/solutions/8525296/)_

```java
import java.util.*;

public class Solution2656_MaximumSumWithExactlyKElements {
    public int maximizeSum(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int c : nums) {
            heap.add(c);
        }
        int r = 0;
        for (int i = 0; i < k; i++) {
            int m = heap.poll();
            r += m;
            heap.add(m + 1);
        }
        return r;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2656_MaximumSumWithExactlyKElementsTest.java`](../../../../../../test/java/leetcode/arrays/lc_2656_maximum_sum_with_exactly_k_elements/java/Solution2656_MaximumSumWithExactlyKElementsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
