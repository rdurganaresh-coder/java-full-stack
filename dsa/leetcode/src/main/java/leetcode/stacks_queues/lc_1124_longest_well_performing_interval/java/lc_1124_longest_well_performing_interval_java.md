<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1124 — Longest Well-Performing Interval

### *Stacks & Queues · Array, Hash Table, Stack, Monotonic Stack, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1124** | 🟡 Medium | Array, Hash Table, Stack, Monotonic Stack, Prefix Sum | [`Solution1124_LongestWellPerformingInterval.java`](./Solution1124_LongestWellPerformingInterval.java) | [Open Problem](https://leetcode.com/problems/longest-well-performing-interval/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We are given `hours`, a list of the number of hours worked per day for a given employee.

A day is considered to be a _tiring day_ if and only if the number of hours worked is (strictly) greater than `8`.

A _well-performing interval_ is an interval of days for which the number of tiring days is strictly larger than the number of non-tiring days.

Return the length of the longest well-performing interval.

**Example 1:**
    
    
    **Input:** hours = [9,9,6,0,6,6,9]
    **Output:** 3
    **Explanation:** The longest well-performing interval is [9,9,6].
    

**Example 2:**
    
    
    **Input:** hours = [6,6,6]
    **Output:** 0
    

**Constraints:**

  * `1 <= hours.length <= 10^4`
  * `0 <= hours[i] <= 16`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution1124_LongestWellPerformingInterval.java`](./Solution1124_LongestWellPerformingInterval.java)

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

_Explanation source: [original post](https://leetcode.com/problems/longest-well-performing-interval/solutions/8414320/)_

```java
import java.util.*;

public class Solution1124_LongestWellPerformingInterval {
    public int longestWPI(int[] hours) {
        int n = hours.length;
        int ans = 0;
            for(int i=0;i<n;i++)
                {
                    int len=0;
                    int count=0;
                    for(int j=i;j<n;j++)
                    {
                    len++;
                    if(hours[j]>8)count++;
                    else  count--;
                    if(count > 0) ans = Math.max(ans,len);
                    }
                }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1124_LongestWellPerformingIntervalTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1124_longest_well_performing_interval/java/Solution1124_LongestWellPerformingIntervalTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
