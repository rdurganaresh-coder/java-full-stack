<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #507 — Perfect Number

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#507** | 🟢 Easy | Math | [`Solution0507_PerfectNumber_Approach1.java`](./Solution0507_PerfectNumber_Approach1.java) · [`Solution0507_PerfectNumber_Approach2.java`](./Solution0507_PerfectNumber_Approach2.java) · [`Solution0507_PerfectNumber_Approach3.java`](./Solution0507_PerfectNumber_Approach3.java) | [Open Problem](https://leetcode.com/problems/perfect-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A [**perfect number**](https://en.wikipedia.org/wiki/Perfect_number) is a **positive integer** that is equal to the sum of its **positive divisors** , excluding the number itself. A **divisor** of an integer `x` is an integer that can divide `x` evenly.

Given an integer `n`, return `true` _if_`n` _is a perfect number, otherwise return_`false`.

**Example 1:**
    
    
    **Input:** num = 28
    **Output:** true
    **Explanation:** 28 = 1 + 2 + 4 + 7 + 14
    1, 2, 4, 7, and 14 are all divisors of 28.
    

**Example 2:**
    
    
    **Input:** num = 7
    **Output:** false
    

**Constraints:**

  * `1 <= num <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0507_PerfectNumber_Approach1.java`](./Solution0507_PerfectNumber_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Get sum of all factors and remove num from factor and compare with num if it is similar then return true else false.

**I Think This Can Help You(For Proof Click on the Image)**

[](https://leetcode.com/problems/perfect-number/submissions/1223883952/)

**Approach**

1. Initilize sum as 0, to store sum of all factors.

2. Find the sum of all Factors.

3. Check if sum-num is equal to the num then return true else false.

**Complexity**

- Time complexity:
O(root_n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/perfect-number/solutions/4977411/)_

```java
import java.util.*;

public class Solution0507_PerfectNumber_Approach1 {
    public boolean checkPerfectNumber(int num) {
        if (num <= 0) {
            return false;
        }
        int sum = 0;
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum += i;
            }

        }
        return sum == num;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0507_PerfectNumber_Approach2.java`](./Solution0507_PerfectNumber_Approach2.java)

```java
import java.util.*;

public class Solution0507_PerfectNumber_Approach2 {
    public boolean checkPerfectNumber(int num) {
        if (num <= 0) {
            return false;
        }
        int sum = 0;
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum += i;
            }
            if(sum>num) {
                return false;
            }
        }
        return sum == num;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0507_PerfectNumber_Approach3.java`](./Solution0507_PerfectNumber_Approach3.java)

```java
import java.util.*;

public class Solution0507_PerfectNumber_Approach3 {
    public boolean checkPerfectNumber(int num) {
            if (num <= 0) {
                return false;
            }
            int sum = 0;
            for (int i = 1; i * i <= num; i++) {
                if (num % i == 0) {
                    sum += i;
                    if (i * i != num) {
                        sum += num / i;
                    }
    
                }
            }
            return sum - num == num;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0507_PerfectNumber_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0507_perfect_number/java/Solution0507_PerfectNumber_Approach1Test.java)
- [`Solution0507_PerfectNumber_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0507_perfect_number/java/Solution0507_PerfectNumber_Approach2Test.java)
- [`Solution0507_PerfectNumber_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0507_perfect_number/java/Solution0507_PerfectNumber_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
