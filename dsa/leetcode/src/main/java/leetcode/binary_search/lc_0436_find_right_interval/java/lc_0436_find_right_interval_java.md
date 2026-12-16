<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #436 — Find Right Interval

### *Binary Search · Array, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#436** | 🟡 Medium | Array, Binary Search, Sorting | [`Solution0436_FindRightInterval.java`](./Solution0436_FindRightInterval.java) | [Open Problem](https://leetcode.com/problems/find-right-interval/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of `intervals`, where `intervals[i] = [start_i, end_i]` and each `start_i` is **unique**.

The **right interval** for an interval `i` is an interval `j` such that `start_j >= end_i` and `start_j` is **minimized**. Note that `i` may equal `j`.

Return _an array of**right interval** indices for each interval `i`_. If no **right interval** exists for interval `i`, then put `-1` at index `i`.

**Example 1:**
    
    
    **Input:** intervals = [[1,2]]
    **Output:** [-1]
    **Explanation:** There is only one interval in the collection, so it outputs -1.
    

**Example 2:**
    
    
    **Input:** intervals = [[3,4],[2,3],[1,2]]
    **Output:** [-1,0,1]
    **Explanation:** There is no right interval for [3,4].
    The right interval for [2,3] is [3,4] since start_0 = 3 is the smallest start that is >= end_1 = 3.
    The right interval for [1,2] is [2,3] since start_1 = 2 is the smallest start that is >= end_2 = 2.
    

**Example 3:**
    
    
    **Input:** intervals = [[1,4],[2,3],[3,4]]
    **Output:** [-1,2,-1]
    **Explanation:** There is no right interval for [1,4] and [3,4].
    The right interval for [2,3] is [3,4] since start_2 = 3 is the smallest start that is >= end_1 = 3.
    

**Constraints:**

  * `1 <= intervals.length <= 2 * 10^4`
  * `intervals[i].length == 2`
  * `-10^6 <= start_i <= end_i <= 10^6`
  * The start point of each interval is **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0436_FindRightInterval.java`](./Solution0436_FindRightInterval.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. One pass (N) to store all start points intervals[i][0] into the TreeMap which provides (log n) to sort the entries
2. Create answer array to store output next closest intervals
3. One pass (N) to find next closest (relatively to the end) start of the interval if present
4. That\'s it, Enjoy :)

_Explanation source: [original post](https://leetcode.com/problems/find-right-interval/solutions/814472/)_

```java
import java.util.*;

public class Solution0436_FindRightInterval {
    public int[] findRightInterval(int[][] intervals) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0436_FindRightIntervalTest.java`](../../../../../../test/java/leetcode/binary_search/lc_0436_find_right_interval/java/Solution0436_FindRightIntervalTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
