<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2600 — K Items With the Maximum Sum

### *Bit Manipulation & Math · Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2600** | 🟢 Easy | Math, Greedy | [`Solution2600_KItemsWithTheMaximumSum.java`](./Solution2600_KItemsWithTheMaximumSum.java) | [Open Problem](https://leetcode.com/problems/k-items-with-the-maximum-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a bag that consists of items, each item has a number `1`, `0`, or `-1` written on it.

You are given four **non-negative** integers `numOnes`, `numZeros`, `numNegOnes`, and `k`.

The bag initially contains:

  * `numOnes` items with `1`s written on them.
  * `numZeroes` items with `0`s written on them.
  * `numNegOnes` items with `-1`s written on them.



We want to pick exactly `k` items among the available items. Return _the**maximum** possible sum of numbers written on the items_.

**Example 1:**
    
    
    **Input:** numOnes = 3, numZeros = 2, numNegOnes = 0, k = 2
    **Output:** 2
    **Explanation:** We have a bag of items with numbers written on them {1, 1, 1, 0, 0}. We take 2 items with 1 written on them and get a sum in a total of 2.
    It can be proven that 2 is the maximum possible sum.
    

**Example 2:**
    
    
    **Input:** numOnes = 3, numZeros = 2, numNegOnes = 0, k = 4
    **Output:** 3
    **Explanation:** We have a bag of items with numbers written on them {1, 1, 1, 0, 0}. We take 3 items with 1 written on them, and 1 item with 0 written on it, and get a sum in a total of 3.
    It can be proven that 3 is the maximum possible sum.
    

**Constraints:**

  * `0 <= numOnes, numZeros, numNegOnes <= 50`
  * `0 <= k <= numOnes + numZeros + numNegOnes`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% || Super simple solution — [`Solution2600_KItemsWithTheMaximumSum.java`](./Solution2600_KItemsWithTheMaximumSum.java)

#### 📝 Explanation

**Complexity**

- Time complexity: `O(1)`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: `O(1)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/k-items-with-the-maximum-sum/solutions/8352232/)_

```java
import java.util.*;

public class Solution2600_KItemsWithTheMaximumSum {
    public int kItemsWithMaximumSum(int numOnes, int numZeros, int numNegOnes, int k) {
        if (k < numOnes)
            return k;
        else if (k < (numOnes + numZeros))
            return numOnes;
        else {
            k -= (numOnes + numZeros);
            return numOnes - k;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2600_KItemsWithTheMaximumSumTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2600_k_items_with_the_maximum_sum/java/Solution2600_KItemsWithTheMaximumSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
