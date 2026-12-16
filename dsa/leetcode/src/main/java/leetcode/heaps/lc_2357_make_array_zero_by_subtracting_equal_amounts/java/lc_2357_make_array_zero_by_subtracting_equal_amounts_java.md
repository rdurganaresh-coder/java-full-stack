<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2357 — Make Array Zero by Subtracting Equal Amounts

### *Heaps & Priority Queues · Array, Hash Table, Greedy, Sorting, Heap (Priority Queue), Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2357** | 🟢 Easy | Array, Hash Table, Greedy, Sorting, Heap (Priority Queue), Simulation | [`Solution2357_MakeArrayZeroBySubtractingEqualAmounts.java`](./Solution2357_MakeArrayZeroBySubtractingEqualAmounts.java) | [Open Problem](https://leetcode.com/problems/make-array-zero-by-subtracting-equal-amounts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a non-negative integer array `nums`. In one operation, you must:

  * Choose a positive integer `x` such that `x` is less than or equal to the **smallest non-zero** element in `nums`.
  * Subtract `x` from every **positive** element in `nums`.



Return _the**minimum** number of operations to make every element in _`nums` _equal to_`0`.

**Example 1:**
    
    
    **Input:** nums = [1,5,0,3,5]
    **Output:** 3
    **Explanation:**
    In the first operation, choose x = 1. Now, nums = [0,4,0,2,4].
    In the second operation, choose x = 2. Now, nums = [0,2,0,0,2].
    In the third operation, choose x = 2. Now, nums = [0,0,0,0,0].
    

**Example 2:**
    
    
    **Input:** nums = [0]
    **Output:** 0
    **Explanation:** Each element in nums is already 0 so no operations are needed.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Java — [`Solution2357_MakeArrayZeroBySubtractingEqualAmounts.java`](./Solution2357_MakeArrayZeroBySubtractingEqualAmounts.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Observation**

1. Same elements, are always same
-> Deduplicate

2. Different elements, are always different until 0
-> Counts unique elements
<br>

**Explanation**

Return the number of different positive elements.

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/make-array-zero-by-subtracting-equal-amounts/solutions/2357691/)_

```java
import java.util.*;

public class Solution2357_MakeArrayZeroBySubtractingEqualAmounts {
    public int minimumOperations(int[] nums) {
        HashMap<Integer, Integer> mp = new HashMap<>();
            for(int it:nums){
                if (it!=0){
                    mp.put(it,0);
                }
            }
            return mp.size();
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2357_MakeArrayZeroBySubtractingEqualAmountsTest.java`](../../../../../../test/java/leetcode/heaps/lc_2357_make_array_zero_by_subtracting_equal_amounts/java/Solution2357_MakeArrayZeroBySubtractingEqualAmountsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
