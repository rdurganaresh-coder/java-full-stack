<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2470 — Number of Subarrays With LCM Equal to K

### *Bit Manipulation & Math · Array, Math, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2470** | 🟡 Medium | Array, Math, Number Theory | [`Solution2470_NumberOfSubarraysWithLcmEqualToK.java`](./Solution2470_NumberOfSubarraysWithLcmEqualToK.java) | [Open Problem](https://leetcode.com/problems/number-of-subarrays-with-lcm-equal-to-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return _the number of**subarrays** of _`nums` _where the least common multiple of the subarray's elements is_`k`.

A **subarray** is a contiguous non-empty sequence of elements within an array.

The **least common multiple of an array** is the smallest positive integer that is divisible by all the array elements.

**Example 1:**
    
    
    **Input:** nums = [3,6,2,7,1], k = 6
    **Output:** 4
    **Explanation:** The subarrays of nums where 6 is the least common multiple of all the subarray's elements are:
    - [_**3**_ ,_**6**_ ,2,7,1]
    - [_**3**_ ,_**6**_ ,_**2**_ ,7,1]
    - [3,_**6**_ ,2,7,1]
    - [3,_**6**_ ,_**2**_ ,7,1]
    

**Example 2:**
    
    
    **Input:** nums = [3], k = 2
    **Output:** 0
    **Explanation:** There are no subarrays of nums where 2 is the least common multiple of all the subarray's elements.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i], k <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2470_NumberOfSubarraysWithLcmEqualToK.java`](./Solution2470_NumberOfSubarraysWithLcmEqualToK.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

<!-- Describe your approach to solving the problem. -->
Here, we have to simply calculate lcm of every possible sub-array and check if it equal to .

- If yes, increment .
- Else if the lcm becomes greater than , we have to increment the sub-array\'s first index to next position.

**NOTE** -> To calculate lcm, we\'ll use the following formula ->

**Complexity**

- Time complexity: $$O(n^2)$$ - **Beats 100%**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Space complexity: $$O(max(nums[i]))$$ - **Beats 92%** -> *Extra Space will be utilized for call stack $$(recursion)$$.*
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-with-lcm-equal-to-k/solutions/2810211/)_

```java
import java.util.*;

public class Solution2470_NumberOfSubarraysWithLcmEqualToK {
    public int subarrayLCM(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2470_NumberOfSubarraysWithLcmEqualToKTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2470_number_of_subarrays_with_lcm_equal_to_k/java/Solution2470_NumberOfSubarraysWithLcmEqualToKTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
