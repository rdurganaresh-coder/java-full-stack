<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1952 — Three Divisors

### *Bit Manipulation & Math · Math, Enumeration, Number Theory, Prime Factorization, Sieve Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1952** | 🟢 Easy | Math, Enumeration, Number Theory, Prime Factorization, Sieve Theory | [`Solution1952_ThreeDivisors.java`](./Solution1952_ThreeDivisors.java) | [Open Problem](https://leetcode.com/problems/three-divisors/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return `true` _if_`n` _has**exactly three positive divisors**. Otherwise, return _`false`.

An integer `m` is a **divisor** of `n` if there exists an integer `k` such that `n = k * m`.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** false
    **Explantion:** 2 has only two divisors: 1 and 2.
    

**Example 2:**
    
    
    **Input:** n = 4
    **Output:** true
    **Explantion:** 4 has three divisors: 1, 2, and 4.
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: [JAVA] Beats 100%. Better than Brute Force. — [`Solution1952_ThreeDivisors.java`](./Solution1952_ThreeDivisors.java)

#### 📝 Explanation

**Intuition**

Any Positive Integer from 2, will have two divisors - 1 and the number itself. So the number of divisors between 2 and n/2 has to be 1, so the overall count of divisors is 3. If the  number of divisors between 2 and n/2 has is more than 1, then we can return false.

**Approach**

Using a For Loop and iterate from 2 to half of the number and checking if there are numbers which can divide the given integer.

**Complexity**

- Time complexity: O(n)

- Space complexity:O(1)

_Explanation source: [original post](https://leetcode.com/problems/three-divisors/solutions/7667627/)_

```java
import java.util.*;

public class Solution1952_ThreeDivisors 
{
    public boolean isThree(int n) 
    {
        int count = 0;
        for(int i = 2; i <= n/2;i++)
        {
            if(n % i == 0) count++;
            if(count > 1) return false;
        }

        return count == 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1952_ThreeDivisorsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1952_three_divisors/java/Solution1952_ThreeDivisorsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
