<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1566 — Detect Pattern of Length M Repeated K or More Times

### *Arrays, Hashing & Greedy · Array, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1566** | 🟢 Easy | Array, Enumeration | [`Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes.java`](./Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes.java) | [Open Problem](https://leetcode.com/problems/detect-pattern-of-length-m-repeated-k-or-more-times/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of positive integers `arr`, find a pattern of length `m` that is repeated `k` or more times.

A **pattern** is a subarray (consecutive sub-sequence) that consists of one or more values, repeated multiple times **consecutively** without overlapping. A pattern is defined by its length and the number of repetitions.

Return `true` _if there exists a pattern of length_ `m` _that is repeated_ `k` _or more times, otherwise return_ `false`.

**Example 1:**
    
    
    **Input:** arr = [1,2,4,4,4,4], m = 1, k = 3
    **Output:** true
    **Explanation:** The pattern **(4)** of length 1 is repeated 4 consecutive times. Notice that pattern can be repeated k or more times but not less.
    

**Example 2:**
    
    
    **Input:** arr = [1,2,1,2,1,1,1,3], m = 2, k = 2
    **Output:** true
    **Explanation:** The pattern **(1,2)** of length 2 is repeated 2 consecutive times. Another valid pattern **(2,1) is** also repeated 2 times.
    

**Example 3:**
    
    
    **Input:** arr = [1,2,1,2,1,3], m = 2, k = 3
    **Output:** false
    **Explanation:** The pattern (1,2) is of length 2 but is repeated only 2 times. There is no pattern of length 2 that is repeated 3 or more times.
    

**Constraints:**

  * `2 <= arr.length <= 100`
  * `1 <= arr[i] <= 100`
  * `1 <= m <= 100`
  * `2 <= k <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Solution in JAVA and C++ — [`Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes.java`](./Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
looping
**Approach**

<!-- Describe your approach to solving the problem. -->
checking
**Complexity**

- Time complexity:O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/detect-pattern-of-length-m-repeated-k-or-more-times/solutions/8639935/)_

```java
import java.util.*;

public class Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes {
    public boolean containsPattern(int[] a, int m, int k) {
        int c=0;
        for(int i=0,j=i+m;j<a.length;i++,j++)
        {
            if(a[i]!=a[j])
            c=0;
            else{
                c++;
                if(c>=(k-1)*m)
                return true;
            }
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimesTest.java`](../../../../../../test/java/leetcode/arrays/lc_1566_detect_pattern_of_length_m_repeated_k_or_more_times/java/Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
