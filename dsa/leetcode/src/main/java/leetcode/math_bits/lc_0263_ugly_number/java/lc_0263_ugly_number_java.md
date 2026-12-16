<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #263 — Ugly Number

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#263** | 🟢 Easy | Math | [`Solution0263_UglyNumber_Approach1.java`](./Solution0263_UglyNumber_Approach1.java) · [`Solution0263_UglyNumber_Approach2.java`](./Solution0263_UglyNumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/ugly-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An **ugly number** is a _positive_ integer which does not have a prime factor other than 2, 3, and 5.

Given an integer `n`, return `true` _if_ `n` _is an**ugly number**_.

**Example 1:**
    
    
    **Input:** n = 6
    **Output:** true
    **Explanation:** 6 = 2 × 3
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** true
    **Explanation:** 1 has no prime factors.
    

**Example 3:**
    
    
    **Input:** n = 14
    **Output:** false
    **Explanation:** 14 is not ugly since it includes the prime factor 7.
    

**Constraints:**

  * `-2^31 <= n <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Beginner Friendly Solution Using Only LogN Time — [`Solution0263_UglyNumber_Approach1.java`](./Solution0263_UglyNumber_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks us to determine if a number $n$ is an **Ugly Number**. By definition, an Ugly Number is a **positive integer** whose prime factors are limited to **2, 3, and 5**.

Think of the number $n$ as a Lego structure. We want to know if this structure was built using only bricks of size 2, 3, and 5. To verify this, we can try to dismantle the number by repeatedly removing (dividing by) these allowed factors.

- If we strip away all the 2s, 3s, and 5s and we are left with **1**, then it was a pure Ugly Number.

- If we get stuck at a number larger than 1 (e.g., 7, 11, 13) that we cannot divide further by 2, 3, or 5, it means there is an "impurity" (a forbidden prime factor), so it is not Ugly.

**Approach**

<!-- Describe your approach to solving the problem. -->
**1. Edge Case (Non-Positive):**

- Ugly numbers must be positive integers. If $n <= 0$, return $false$ immediately.

- Why? 0 is not positive, and negative numbers technically have -1 as a factor (or complex prime rules), but the problem constrains to positive integers.

**2. Iterative Reduction:**

- Start a loop that runs while $n > 1$.

- Inside the loop, check divisibility in any order:

    - If $n$ is divisible by 2, divide it: $n = n / 2$.

    - Else if $n$ is divisible by 3, divide it: $n = n / 3$.

    - Else if $n$ is divisible by 5, divide it: $n = n / 5$.

    - Crucial Step: If $n$ is not divisible by any of these (and is still > 1), we have found a forbidden factor. Return $false$.

**3. Final Check:**

- If the loop finishes successfully, $n$ will be reduced to exactly $1$. Return $true$.

**Complexity**

- Time complexity: $O(\log N)$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(1)$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/ugly-number/solutions/7543072/)_

```java
import java.util.*;

public class Solution0263_UglyNumber_Approach1 {
    public boolean isUgly(int n) {
        if(n<=0) return false;
        while(n>1){
            if(n%2==0) n /=2;
            else if(n%3==0) n /= 3;
            else if(n%5==0) n /= 5;
            else return false;
        }
        return true;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0263_UglyNumber_Approach2.java`](./Solution0263_UglyNumber_Approach2.java)

```java
import java.util.*;

public class Solution0263_UglyNumber_Approach2 {
    public boolean isUgly(int n) {
        if(n <= 0)
            return false;
        
        for(int p: new int[] {2, 3, 5})
            while(n % p == 0)
                n = n / p;
        return n == 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0263_UglyNumber_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0263_ugly_number/java/Solution0263_UglyNumber_Approach1Test.java)
- [`Solution0263_UglyNumber_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0263_ugly_number/java/Solution0263_UglyNumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
