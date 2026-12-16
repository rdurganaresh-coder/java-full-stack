<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2894 — Divisible and Non-divisible Sums Difference

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2894** | 🟢 Easy | Math | [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach1.java`](./Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach1.java) · [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2.java`](./Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2.java) · [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3.java`](./Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3.java) | [Open Problem](https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given positive integers `n` and `m`.

Define two integers as follows:

  * `num1`: The sum of all integers in the range `[1, n]` (both **inclusive**) that are **not divisible** by `m`.
  * `num2`: The sum of all integers in the range `[1, n]` (both **inclusive**) that are **divisible** by `m`.



Return _the integer_ `num1 - num2`.

**Example 1:**
    
    
    **Input:** n = 10, m = 3
    **Output:** 19
    **Explanation:** In the given example:
    - Integers in the range [1, 10] that are not divisible by 3 are [1,2,4,5,7,8,10], num1 is the sum of those integers = 37.
    - Integers in the range [1, 10] that are divisible by 3 are [3,6,9], num2 is the sum of those integers = 18.
    We return 37 - 18 = 19 as the answer.
    

**Example 2:**
    
    
    **Input:** n = 5, m = 6
    **Output:** 15
    **Explanation:** In the given example:
    - Integers in the range [1, 5] that are not divisible by 6 are [1,2,3,4,5], num1 is the sum of those integers = 15.
    - Integers in the range [1, 5] that are divisible by 6 are [], num2 is the sum of those integers = 0.
    We return 15 - 0 = 15 as the answer.
    

**Example 3:**
    
    
    **Input:** n = 5, m = 1
    **Output:** -15
    **Explanation:** In the given example:
    - Integers in the range [1, 5] that are not divisible by 1 are [], num1 is the sum of those integers = 0.
    - Integers in the range [1, 5] that are divisible by 1 are [1,2,3,4,5], num2 is the sum of those integers = 15.
    We return 0 - 15 = -15 as the answer.
    

**Constraints:**

  * `1 <= n, m <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach1.java`](./Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach1.java)

```java
import java.util.*;

public class Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach1 {

    public int differenceOfSums(int n, int m) {
        int ans = 0;
        for (int i = 1; i <= n; i++) {
            if (i % m == 0) {
                ans -= i;
            } else {
                ans += i;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2.java`](./Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2.java)

```java
import java.util.*;

public class Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2 {

    public int differenceOfSums(int n, int m) {
        int k = n / m;
        return (n * (n + 1)) / 2 - k * (k + 1) * m;
    }
}
```

### 💡 Approach 3: Math In-Depth |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3.java`](./Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3.java)

#### 📝 Explanation

**🐢 Using Brute Force**

- For the brute force we directly implement what is asked in the problem statement.
- We traverse from `[1, n]` and find
- `num2` **:** Sum of numbers **divisible** by `m`
- `num1` **:** Sum of numbers **not divisible** by `m`
- And return their **difference**.
---
**💻 Implementation**

---
**💡 Using Math**

- We need to find **sum of divisible - sum of non divisibles**.
- But what numbers will be divisibles of m?

- **For example :** for `n = 11` and `m = 2`,

- So basically we only need to find the **sum of multiples** of `m`.
- Now for the **sum of non-divisibles** we can simply use :

- So therefore the final equation that we get is :

- So the formula for the **sum of first** `n` **natural numbers** is :
- $$ n * (n + 1) / 2$$
- And the formula for the **sum of first** `n` **multiples** of a number `m` is :
- $$m * k \ *  (k + 1) / 2$$, where $$k = n/m$$ (**number of multiples** in `[1...n]`)
- So we get the **equation** as :
-  $$(n * (n + 1) / 2) - (2 * m * k * (k + 1) \ / \ 2)$$
- We remove the `2` from the **numerator** and **denominater** from the **second term** as its both multipled as well as divided and we're now left with :
- **Final Answer :** $$n * (n + 1) / 2$$ - $$m * k * (k + 1)$$
---
**🔥 Implementation**

---
**😮 One Liners**

- For a shorter cooler code, here are the one liners,

---

_Explanation source: [original post](https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/solutions/6784735/)_

```java
import java.util.*;

public class Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3 {
    public int differenceOfSums(int n, int m) {
        int num1 = 0, num2 = 0;
        for (int i = 1; i <= n; i++) {
            if (i % m == 0) num2 += i;
            else num1 += i;
        }
        return num1 - num2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2894_divisible_and_non_divisible_sums_difference/java/Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach1Test.java)
- [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2894_divisible_and_non_divisible_sums_difference/java/Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2Test.java)
- [`Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2894_divisible_and_non_divisible_sums_difference/java/Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
