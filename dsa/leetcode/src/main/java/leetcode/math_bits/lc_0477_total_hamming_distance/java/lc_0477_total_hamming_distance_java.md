<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #477 — Total Hamming Distance

### *Bit Manipulation & Math · Array, Math, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#477** | 🟡 Medium | Array, Math, Bit Manipulation | [`Solution0477_TotalHammingDistance.java`](./Solution0477_TotalHammingDistance.java) | [Open Problem](https://leetcode.com/problems/total-hamming-distance/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The [Hamming distance](https://en.wikipedia.org/wiki/Hamming_distance) between two integers is the number of positions at which the corresponding bits are different.

Given an integer array `nums`, return _the sum of**Hamming distances** between all the pairs of the integers in_ `nums`.

**Example 1:**
    
    
    **Input:** nums = [4,14,2]
    **Output:** 6
    **Explanation:** In binary representation, the 4 is 0100, 14 is 1110, and 2 is 0010 (just
    showing the four bits relevant in this case).
    The answer will be:
    HammingDistance(4, 14) + HammingDistance(4, 2) + HammingDistance(14, 2) = 2 + 2 + 2 = 6.
    

**Example 2:**
    
    
    **Input:** nums = [4,14,4]
    **Output:** 4
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `0 <= nums[i] <= 10^9`
  * The answer for the given input will fit in a **32-bit** integer.

---

## ☕ Java Solutions

### 💡 Approach 1: simple sol for classic pairwise bit-difference problem — [`Solution0477_TotalHammingDistance.java`](./Solution0477_TotalHammingDistance.java)

#### 📝 Explanation

**Intuition**

Given an array nums[], return the sum of Hamming distances between all pairs of numbers.

Hamming distance between two numbers = count of bit positions where they differ.
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

Think bit by bit:

At each bit position b (0–31 for int):

Count how many numbers have 1 in this bit (ones).

Then zeros = n - ones.

Each differing pair at this bit contributes ones × zeros to the total.

Why?
Because each 1 at this position will differ with each 0.

Finally, sum over all 32 bits.
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(32 * n) = O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/total-hamming-distance/solutions/7093489/)_

```java
import java.util.*;

public class Solution0477_TotalHammingDistance {
    public int totalHammingDistance(int[] nums) {
        int n = nums.length;
        int total = 0;
        for (int bit = 0; bit < 32; bit++) {
            int ones = 0;
            for (int num : nums) {
                if ((num & (1 << bit)) != 0) {
                    ones++;
                }
            }
            int zeros = n - ones;
            total += ones * zeros; 
        }

        return total;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0477_TotalHammingDistanceTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0477_total_hamming_distance/java/Solution0477_TotalHammingDistanceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
