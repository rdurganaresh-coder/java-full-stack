<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #600 — Non-negative Integers without Consecutive Ones

### *Dynamic Programming · Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#600** | 🔴 Hard | Dynamic Programming | [`Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach1.java`](./Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach1.java) · [`Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach2.java`](./Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach2.java) · [`Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach3.java`](./Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach3.java) | [Open Problem](https://leetcode.com/problems/non-negative-integers-without-consecutive-ones/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer `n`, return the number of the integers in the range `[0, n]` whose binary representations **do not** contain consecutive ones.

**Example 1:**
    
    
    **Input:** n = 5
    **Output:** 5
    **Explanation:**
    Here are the non-negative integers <= 5 with their corresponding binary representations:
    0 : 0
    1 : 1
    2 : 10
    3 : 11
    4 : 100
    5 : 101
    Among them, only integer 3 disobeys the rule (two consecutive ones) and the other 5 satisfy the rule. 
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** n = 2
    **Output:** 3
    

**Constraints:**

  * `1 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach1.java`](./Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

We start with 1. And then append 0 everytime and 1 only when previous char is not 1.
While appending we calculate the value and stop when it exceed n.

Appending 0 means we multiply the number by 2.
(Example : num = 101 (5). Append 0; num = 1010 which is nothing but 5*2 = 10)

Appending 1 means we multiply the number by 2 and add 1

_Explanation source: [original post](https://leetcode.com/problems/non-negative-integers-without-consecutive-ones/solutions/1362331/)_

```java
import java.util.*;

public class Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach1 {
    public int findIntegers(int num) {
        int count = 0;
        for (int i = 0; i <= num; i++)
            if (check(i))
                count++;
        return count;
    }
    public boolean check(int n) {
        int i = 31;
        while (i > 0) {
            if ((n & (1 << i)) != 0 && (n & (1 << (i - 1))) != 0)
                return false;
            i--;
        }
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach2.java`](./Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach2.java)

```java
import java.util.*;

public class Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach2 {
    public int findIntegers(int num) {
        return find(0, 0, num, false);
    }
    public int find(int i, int sum, int num, boolean prev) {
        if (sum > num)
            return 0;
        if (1<<i > num)
            return 1;
        if (prev)
            return find(i + 1, sum, num, false);
        return find(i + 1, sum, num, false) + find(i + 1, sum + (1 << i), num, true);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach3.java`](./Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach3.java)

```java
import java.util.*;

public class Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach3 {
    public int findIntegers(int num) {
        int[] f = new int[32];
        f[0] = 1;
        f[1] = 2;
        for (int i = 2; i < f.length; i++)
            f[i] = f[i - 1] + f[i - 2];
        int i = 30, sum = 0, prev_bit = 0;
        while (i >= 0) {
            if ((num & (1 << i)) != 0) {
                sum += f[i];
                if (prev_bit == 1) {
                    sum--;
                    break;
                }
                prev_bit = 1;
            } else
                prev_bit = 0;
            i--;
        }
        return sum + 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0600_non_negative_integers_without_consecutive_ones/java/Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach1Test.java)
- [`Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0600_non_negative_integers_without_consecutive_ones/java/Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach2Test.java)
- [`Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0600_non_negative_integers_without_consecutive_ones/java/Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
