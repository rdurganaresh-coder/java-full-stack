<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2862 — Maximum Element-Sum of a Complete Subset of Indices

### *Bit Manipulation & Math · Array, Math, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2862** | 🔴 Hard | Array, Math, Number Theory | [`Solution2862_MaximumElementSumOfACompleteSubsetOfIndices.java`](./Solution2862_MaximumElementSumOfACompleteSubsetOfIndices.java) | [Open Problem](https://leetcode.com/problems/maximum-element-sum-of-a-complete-subset-of-indices/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **1****-indexed** array `nums`. Your task is to select a **complete subset** from `nums` where every pair of selected indices multiplied is a perfect square,. i. e. if you select `a_i` and `a_j`, `i * j` must be a perfect square.

Return the _sum_ of the complete subset with the _maximum sum_.

**Example 1:**

**Input:** nums = [8,7,3,5,7,2,4,9]

**Output:** 16

**Explanation:**

We select elements at indices 2 and 8 and `2 * 8` is a perfect square.

**Example 2:**

**Input:** nums = [8,10,3,8,1,13,7,9,4]

**Output:** 20

**Explanation:**

We select elements at indices 1, 4, and 9. `1 * 4`, `1 * 9`, `4 * 9` are perfect squares.

**Constraints:**

  * `1 <= n == nums.length <= 10^4`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Shortest and simplest solution  — [`Solution2862_MaximumElementSumOfACompleteSubsetOfIndices.java`](./Solution2862_MaximumElementSumOfACompleteSubsetOfIndices.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

One thing u have to notice here is that
A product of two perfect squares is a perfect square.

Now adding one number to each of them will work

Here the product will still be a perfect square
Hence we loop through this way and find for which i it gives tha max sum

**Complexity**

- Time complexity:

- Space complexity:

_Explanation source: [original post](https://leetcode.com/problems/maximum-element-sum-of-a-complete-subset-of-indices/solutions/7204322/)_

```java
import java.util.*;

public class Solution2862_MaximumElementSumOfACompleteSubsetOfIndices {
    public long maximumSum(List<Integer> nums) {

        long ans = 0 ;
        for(int i = 1 ; i <= 1000 ; i++ ) {

            long tp = 0 ; 
            for(int j = 1 ; i*j*j <= nums.size()  ; j++ ) {
                tp += nums.get( i*j*j -1  ) ;
            }
            ans = Math.max( tp , ans ) ;

        }

        return ans ; 
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2862_MaximumElementSumOfACompleteSubsetOfIndicesTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2862_maximum_element_sum_of_a_complete_subset_of_indices/java/Solution2862_MaximumElementSumOfACompleteSubsetOfIndicesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
