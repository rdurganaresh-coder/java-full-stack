<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2568 — Minimum Impossible OR

### *Bit Manipulation & Math · Array, Bit Manipulation, Brainteaser*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2568** | 🟡 Medium | Array, Bit Manipulation, Brainteaser | [`Solution2568_MinimumImpossibleOr.java`](./Solution2568_MinimumImpossibleOr.java) | [Open Problem](https://leetcode.com/problems/minimum-impossible-or/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

We say that an integer x is **expressible** from `nums` if there exist some integers `0 <= index_1 < index_2 < ... < index_k < nums.length` for which `nums[index_1] | nums[index_2] | ... | nums[index_k] = x`. In other words, an integer is expressible if it can be written as the bitwise OR of some subsequence of `nums`.

Return _the minimum**positive non-zero integer** that is not __expressible from_`nums`.

**Example 1:**
    
    
    **Input:** nums = [2,1]
    **Output:** 4
    **Explanation:** 1 and 2 are already present in the array. We know that 3 is expressible, since nums[0] | nums[1] = 2 | 1 = 3. Since 4 is not expressible, we return 4.
    

**Example 2:**
    
    
    **Input:** nums = [5,3,2]
    **Output:** 1
    **Explanation:** We can show that 1 is the smallest number that is not expressible.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2568_MinimumImpossibleOr.java`](./Solution2568_MinimumImpossibleOr.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

If 1 not in A, we return 1.
If 2 not in A, we return 2.
<br>

**Explanation**

If 1 not in `A`,
we return 1,
otherwise we can have x = 1.

If 2 not in `A`,
we return 2.
otherwise we can have x = 2.

Since we can have x = 1 and x = 2,
then we can have x = 1 | 2 = 3.

If 4 not in `A`,
we return 4,
otherwise we have x = 4

Since we can have x = 1 and x = 4, then we can have x = 1 | 4 = 5.
Since we can have x = 2 and x = 4, then we can have x = 2 | 4 = 6.
Since we can have x = 1,2,4, then we can have x = 1 | 2 | 4 = 7.

So we can find the rule here,
find out the minimum pow of 2,
which is not in `A`.

The process of prove is same as above.
<br>

**Complexity**

Time `O(32n)`
Space `O(32n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-impossible-or/solutions/3201897/)_

```java
import java.util.*;

public class Solution2568_MinimumImpossibleOr {
    public int minImpossibleOR(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2568_MinimumImpossibleOrTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2568_minimum_impossible_or/java/Solution2568_MinimumImpossibleOrTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
