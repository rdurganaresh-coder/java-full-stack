<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3226 — Number of Bit Changes to Make Two Integers Equal

### *Bit Manipulation & Math · Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3226** | 🟢 Easy | Bit Manipulation | [`Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual.java`](./Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual.java) | [Open Problem](https://leetcode.com/problems/number-of-bit-changes-to-make-two-integers-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integers `n` and `k`.

You can choose **any** bit in the **binary representation** of `n` that is equal to 1 and change it to 0.

Return the _number of changes_ needed to make `n` equal to `k`. If it is impossible, return -1.

**Example 1:**

**Input:** n = 13, k = 4

**Output:** 2

**Explanation:**  
Initially, the binary representations of `n` and `k` are `n = (1101)_2` and `k = (0100)_2`.  
We can change the first and fourth bits of `n`. The resulting integer is `n = (_**0**_ 10 _**0**_)_2 = k`.

**Example 2:**

**Input:** n = 21, k = 21

**Output:** 0

**Explanation:**  
`n` and `k` are already equal, so no changes are needed.

**Example 3:**

**Input:** n = 14, k = 13

**Output:** -1

**Explanation:**  
It is not possible to make `n` equal to `k`.

**Constraints:**

  * `1 <= n, k <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy-Peasy O(1) ✅bit-manipulation✅ — [`Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual.java`](./Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
i_th bit set in 'k' but not set in 'n' then return -1

otherwise return  __builtin_popcount(n^k)

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-bit-changes-to-make-two-integers-equal/solutions/6651405/)_

```java
import java.util.*;

public class Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual {
    public int minChanges(int n, int k) {
        for (int i = 0; i < 21; i++) {
            if ((k & (1 << i)) != 0) {
                if ((n & (1 << i)) == 0) return -1;
            }
        }
        return Integer.bitCount(n ^ k);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3226_NumberOfBitChangesToMakeTwoIntegersEqualTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3226_number_of_bit_changes_to_make_two_integers_equal/java/Solution3226_NumberOfBitChangesToMakeTwoIntegersEqualTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
