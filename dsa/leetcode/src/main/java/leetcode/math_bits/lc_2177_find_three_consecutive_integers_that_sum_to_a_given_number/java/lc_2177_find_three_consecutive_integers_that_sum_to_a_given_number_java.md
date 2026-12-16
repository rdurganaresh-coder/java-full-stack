<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2177 — Find Three Consecutive Integers That Sum to a Given Number

### *Bit Manipulation & Math · Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2177** | 🟡 Medium | Math, Simulation | [`Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber.java`](./Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber.java) | [Open Problem](https://leetcode.com/problems/find-three-consecutive-integers-that-sum-to-a-given-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `num`, return _three consecutive integers (as a sorted array)__that**sum** to _`num`. If `num` cannot be expressed as the sum of three consecutive integers, return _an**empty** array._

**Example 1:**
    
    
    **Input:** num = 33
    **Output:** [10,11,12]
    **Explanation:** 33 can be expressed as 10 + 11 + 12 = 33.
    10, 11, 12 are 3 consecutive integers, so we return [10, 11, 12].
    

**Example 2:**
    
    
    **Input:** num = 4
    **Output:** []
    **Explanation:** There is no way to express 4 as the sum of 3 consecutive integers.
    

**Constraints:**

  * `0 <= num <= 10^15`

---

## ☕ Java Solutions

### 💡 Approach 1: NO NEED to DECLARE vector<long long> || one-liner  — [`Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber.java`](./Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-three-consecutive-integers-that-sum-to-a-given-number/solutions/5550528/)_

```java
import java.util.*;

public class Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber {
    public long[] sumOfThree(long num) {
        if (num % 3 != 0)
            return new long[]{};
        return new long[]{num / 3 - 1, num / 3, num / 3 + 1};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumberTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2177_find_three_consecutive_integers_that_sum_to_a_given_number/java/Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumberTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
