<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1860 — Incremental Memory Leak

### *Bit Manipulation & Math · Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1860** | 🟡 Medium | Math, Simulation | [`Solution1860_IncrementalMemoryLeak.java`](./Solution1860_IncrementalMemoryLeak.java) | [Open Problem](https://leetcode.com/problems/incremental-memory-leak/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `memory1` and `memory2` representing the available memory in bits on two memory sticks. There is currently a faulty program running that consumes an increasing amount of memory every second.

At the `i^th` second (starting from 1), `i` bits of memory are allocated to the stick with **more available memory** (or from the first memory stick if both have the same available memory). If neither stick has at least `i` bits of available memory, the program **crashes**.

Return _an array containing_`[crashTime, memory1_crash, memory2_crash]`_, where_`crashTime` _is the time (in seconds) when the program crashed and_`memory1_crash` _and_`memory2_crash` _are the available bits of memory in the first and second sticks respectively_.

**Example 1:**
    
    
    **Input:** memory1 = 2, memory2 = 2
    **Output:** [3,1,0]
    **Explanation:** The memory is allocated as follows:
    - At the 1^st second, 1 bit of memory is allocated to stick 1. The first stick now has 1 bit of available memory.
    - At the 2^nd second, 2 bits of memory are allocated to stick 2. The second stick now has 0 bits of available memory.
    - At the 3^rd second, the program crashes. The sticks have 1 and 0 bits available respectively.
    

**Example 2:**
    
    
    **Input:** memory1 = 8, memory2 = 11
    **Output:** [6,0,4]
    **Explanation:** The memory is allocated as follows:
    - At the 1^st second, 1 bit of memory is allocated to stick 2. The second stick now has 10 bit of available memory.
    - At the 2^nd second, 2 bits of memory are allocated to stick 2. The second stick now has 8 bits of available memory.
    - At the 3^rd second, 3 bits of memory are allocated to stick 1. The first stick now has 5 bits of available memory.
    - At the 4^th second, 4 bits of memory are allocated to stick 2. The second stick now has 4 bits of available memory.
    - At the 5^th second, 5 bits of memory are allocated to stick 1. The first stick now has 0 bits of available memory.
    - At the 6^th second, the program crashes. The sticks have 0 and 4 bits available respectively.
    

**Constraints:**

  * `0 <= memory1, memory2 <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution1860_IncrementalMemoryLeak.java`](./Solution1860_IncrementalMemoryLeak.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/incremental-memory-leak/solutions/8482291/)_

```java
import java.util.*;

public class Solution1860_IncrementalMemoryLeak {
    public int[] memLeak(int m1, int m2) {
        int n = (int)Math.pow(2,30);
        for(int i = 1;i<=n;i++)
            {
                if(i>m1 && i>m2)
                {
                    return new int[]{i,m1,m2};
                }
                if(m1 >= m2)m1 -= i;
                else m2 -= i;
            }
        return new int[]{1,m1,m2};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1860_IncrementalMemoryLeakTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1860_incremental_memory_leak/java/Solution1860_IncrementalMemoryLeakTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
