<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2032 — Two Out of Three

### *Bit Manipulation & Math · Array, Hash Table, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2032** | 🟢 Easy | Array, Hash Table, Bit Manipulation | [`Solution2032_TwoOutOfThree.java`](./Solution2032_TwoOutOfThree.java) | [Open Problem](https://leetcode.com/problems/two-out-of-three/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given three integer arrays `nums1`, `nums2`, and `nums3`, return _a**distinct** array containing all the values that are present in **at least two** out of the three arrays. You may return the values in **any** order_. 

**Example 1:**
    
    
    **Input:** nums1 = [1,1,3,2], nums2 = [2,3], nums3 = [3]
    **Output:** [3,2]
    **Explanation:** The values that are present in at least two arrays are:
    - 3, in all three arrays.
    - 2, in nums1 and nums2.
    

**Example 2:**
    
    
    **Input:** nums1 = [3,1], nums2 = [2,3], nums3 = [1,2]
    **Output:** [2,3,1]
    **Explanation:** The values that are present in at least two arrays are:
    - 2, in nums2 and nums3.
    - 3, in nums1 and nums2.
    - 1, in nums1 and nums3.
    

**Example 3:**
    
    
    **Input:** nums1 = [1,2,2], nums2 = [4,3,3], nums3 = [5]
    **Output:** []
    **Explanation:** No value is present in at least two arrays.
    

**Constraints:**

  * `1 <= nums1.length, nums2.length, nums3.length <= 100`
  * `1 <= nums1[i], nums2[j], nums3[k] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2032_TwoOutOfThree.java`](./Solution2032_TwoOutOfThree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

An easy way to find a solution without using collections other than the List collection

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
Runtime:  1ms     Beats: 100%
Memory:  43.3 MB  Beats: 38.77%

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/two-out-of-three/solutions/3181557/)_

```java
import java.util.*;

public class Solution2032_TwoOutOfThree {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2032_TwoOutOfThreeTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2032_two_out_of_three/java/Solution2032_TwoOutOfThreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
