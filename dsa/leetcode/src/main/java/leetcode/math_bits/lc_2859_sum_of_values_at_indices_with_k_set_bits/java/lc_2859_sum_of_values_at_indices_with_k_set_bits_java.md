<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2859 — Sum of Values at Indices With K Set Bits

### *Bit Manipulation & Math · Array, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2859** | 🟢 Easy | Array, Bit Manipulation | [`Solution2859_SumOfValuesAtIndicesWithKSetBits.java`](./Solution2859_SumOfValuesAtIndicesWithKSetBits.java) | [Open Problem](https://leetcode.com/problems/sum-of-values-at-indices-with-k-set-bits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `k`.

Return _an integer that denotes the**sum** of elements in _`nums` _whose corresponding**indices** have **exactly** _`k` _set bits in their binary representation._

The **set bits** in an integer are the `1`'s present when it is written in binary.

  * For example, the binary representation of `21` is `10101`, which has `3` set bits.



**Example 1:**
    
    
    **Input:** nums = [5,10,1,5,2], k = 1
    **Output:** 13
    **Explanation:** The binary representation of the indices are: 
    0 = 000_2
    1 = 001_2
    2 = 010_2
    3 = 011_2
    4 = 100_2 
    Indices 1, 2, and 4 have k = 1 set bits in their binary representation.
    Hence, the answer is nums[1] + nums[2] + nums[4] = 13.

**Example 2:**
    
    
    **Input:** nums = [4,3,2,1], k = 2
    **Output:** 1
    **Explanation:** The binary representation of the indices are:
    0 = 00_2
    1 = 01_2
    2 = 10_2
    3 = 11_2
    Only index 3 has k = 2 set bits in its binary representation.
    Hence, the answer is nums[3] = 1.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 10^5`
  * `0 <= k <= 10`

---

## ☕ Java Solutions

### 💡 Approach 1: || Super Easy Solution ✅ || TC : O(N) || SC : O(1) || Easy to Understand and Small || Beats 100 % || — [`Solution2859_SumOfValuesAtIndicesWithKSetBits.java`](./Solution2859_SumOfValuesAtIndicesWithKSetBits.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-values-at-indices-with-k-set-bits/solutions/8328369/)_

```java
import java.util.*;

public class Solution2859_SumOfValuesAtIndicesWithKSetBits {
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int sum = 0;
        for (int i = 0; i < nums.size(); i++) {
            if (Integer.bitCount(i) == k) {
                sum += nums.get(i);
            }
        }
        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2859_SumOfValuesAtIndicesWithKSetBitsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2859_sum_of_values_at_indices_with_k_set_bits/java/Solution2859_SumOfValuesAtIndicesWithKSetBitsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
