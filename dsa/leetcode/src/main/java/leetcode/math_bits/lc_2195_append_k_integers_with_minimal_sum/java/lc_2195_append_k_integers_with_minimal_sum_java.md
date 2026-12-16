<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2195 — Append K Integers With Minimal Sum

### *Bit Manipulation & Math · Array, Math, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2195** | 🟡 Medium | Array, Math, Greedy, Sorting | [`Solution2195_AppendKIntegersWithMinimalSum.java`](./Solution2195_AppendKIntegersWithMinimalSum.java) | [Open Problem](https://leetcode.com/problems/append-k-integers-with-minimal-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`. Append `k` **unique positive** integers that do **not** appear in `nums` to `nums` such that the resulting total sum is **minimum**.

Return _the sum of the_ `k` _integers appended to_ `nums`.

**Example 1:**
    
    
    **Input:** nums = [1,4,25,10,25], k = 2
    **Output:** 5
    **Explanation:** The two unique positive integers that do not appear in nums which we append are 2 and 3.
    The resulting sum of nums is 1 + 4 + 25 + 10 + 25 + 2 + 3 = 70, which is the minimum.
    The sum of the two integers appended is 2 + 3 = 5, so we return 5.

**Example 2:**
    
    
    **Input:** nums = [5,6], k = 6
    **Output:** 25
    **Explanation:** The six unique positive integers that do not appear in nums which we append are 1, 2, 3, 4, 7, and 8.
    The resulting sum of nums is 5 + 6 + 1 + 2 + 3 + 4 + 7 + 8 = 36, which is the minimum. 
    The sum of the six integers appended is 1 + 2 + 3 + 4 + 7 + 8 = 25, so we return 25.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2195_AppendKIntegersWithMinimalSum.java`](./Solution2195_AppendKIntegersWithMinimalSum.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Arrays.sort(nums);
        Set<Integer> set = new HashSet<>();
        long sum = 0;

        for (int num: nums) {
            if (!set.contains(num) && num <= k) {
                k++;
                sum += num;
            }
            set.add(num);
        }

        long res = (long)(1 + k) * k / 2 - sum;
        return res;
    }

_Explanation source: [original post](https://leetcode.com/problems/append-k-integers-with-minimal-sum/solutions/1823848/)_

```java
import java.util.*;

public class Solution2195_AppendKIntegersWithMinimalSum {
    public long minimalKSum(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2195_AppendKIntegersWithMinimalSumTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2195_append_k_integers_with_minimal_sum/java/Solution2195_AppendKIntegersWithMinimalSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
