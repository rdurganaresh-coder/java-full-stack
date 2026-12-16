<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #908 — Smallest Range I

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#908** | 🟢 Easy | Array, Math | [`Solution0908_SmallestRangeI.java`](./Solution0908_SmallestRangeI.java) | [Open Problem](https://leetcode.com/problems/smallest-range-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

In one operation, you can choose any index `i` where `0 <= i < nums.length` and change `nums[i]` to `nums[i] + x` where `x` is an integer from the range `[-k, k]`. You can apply this operation **at most once** for each index `i`.

The **score** of `nums` is the difference between the maximum and minimum elements in `nums`.

Return _the minimum**score** of _`nums` _after applying the mentioned operation at most once for each index in it_.

**Example 1:**
    
    
    **Input:** nums = [1], k = 0
    **Output:** 0
    **Explanation:** The score is max(nums) - min(nums) = 1 - 1 = 0.
    

**Example 2:**
    
    
    **Input:** nums = [0,10], k = 2
    **Output:** 6
    **Explanation:** Change nums to be [2, 8]. The score is max(nums) - min(nums) = 8 - 2 = 6.
    

**Example 3:**
    
    
    **Input:** nums = [1,3,6], k = 3
    **Output:** 0
    **Explanation:** Change nums to be [4, 4, 4]. The score is max(nums) - min(nums) = 4 - 4 = 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `0 <= nums[i] <= 10^4`
  * `0 <= k <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Java 📝|| Min & Max🧠|| Beats 100% ⚡ — [`Solution0908_SmallestRangeI.java`](./Solution0908_SmallestRangeI.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
                        Minimum and Max Simple logic
**Approach**

<!-- Describe your approach to solving the problem. -->
- traverse over the array

- find the min and max value in the array

- in min we will add k
- in max will subtract -k
- if any how min becomes more than max return 0
- other wise return the diff between numbers

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/smallest-range-i/solutions/7432471/)_

```java
import java.util.*;

public class Solution0908_SmallestRangeI {
    public int smallestRangeI(int[] nums, int k) {
      int min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;
        for(int val:nums){
            if(val<min)min=val;
            if(val>max)max=val;
        }
        return (min+k)>(max-k)?0:(max-k)-(min+k);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0908_SmallestRangeITest.java`](../../../../../../test/java/leetcode/math_bits/lc_0908_smallest_range_i/java/Solution0908_SmallestRangeITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
