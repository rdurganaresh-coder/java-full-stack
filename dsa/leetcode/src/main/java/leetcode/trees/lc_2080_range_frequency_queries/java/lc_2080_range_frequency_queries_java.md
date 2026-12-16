<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2080 — Range Frequency Queries

### *Trees & Tries · Array, Hash Table, Binary Search, Design, Segment Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2080** | 🟡 Medium | Array, Hash Table, Binary Search, Design, Segment Tree | [`Solution2080_RangeFrequencyQueries.java`](./Solution2080_RangeFrequencyQueries.java) | [Open Problem](https://leetcode.com/problems/range-frequency-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a data structure to find the **frequency** of a given value in a given subarray.

The **frequency** of a value in a subarray is the number of occurrences of that value in the subarray.

Implement the `RangeFreqQuery` class:

  * `RangeFreqQuery(int[] arr)` Constructs an instance of the class with the given **0-indexed** integer array `arr`.
  * `int query(int left, int right, int value)` Returns the **frequency** of `value` in the subarray `arr[left...right]`.



A **subarray** is a contiguous sequence of elements within an array. `arr[left...right]` denotes the subarray that contains the elements of `nums` between indices `left` and `right` (**inclusive**).

**Example 1:**
    
    
    **Input**
    ["RangeFreqQuery", "query", "query"]
    [[[12, 33, 4, 56, 22, 2, 34, 33, 22, 12, 34, 56]], [1, 2, 4], [0, 11, 33]]
    **Output**
    [null, 1, 2]
    
    **Explanation**
    RangeFreqQuery rangeFreqQuery = new RangeFreqQuery([12, 33, 4, 56, 22, 2, 34, 33, 22, 12, 34, 56]);
    rangeFreqQuery.query(1, 2, 4); // return 1. The value 4 occurs 1 time in the subarray [33, 4]
    rangeFreqQuery.query(0, 11, 33); // return 2. The value 33 occurs 2 times in the whole array.
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i], value <= 10^4`
  * `0 <= left <= right < arr.length`
  * At most `10^5` calls will be made to `query`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2080_RangeFrequencyQueries.java`](./Solution2080_RangeFrequencyQueries.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Since the value is limited to 10,000, we can just store positions for each value and then binary-search for the range.

> Note: a lot of folks got TLE because they collected frequencies for each number and each position. This allows answering queries in O(1), but populating the array takes O(n * m) time and space.

**Java**

**Python 3**

**C++**

_Explanation source: [original post](https://leetcode.com/problems/range-frequency-queries/solutions/1589077/)_

```java
import java.util.*;

public class Solution2080_RangeFrequencyQueries {
    class RangeFreqQuery {
    
        public RangeFreqQuery(int[] arr) {
            
        }
        
        public int query(int left, int right, int value) {
            
        }
    }
    
    /**
     * Your RangeFreqQuery object will be instantiated and called as such:
     * RangeFreqQuery obj = new RangeFreqQuery(arr);
     * int param_1 = obj.query(left,right,value);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2080_RangeFrequencyQueriesTest.java`](../../../../../../test/java/leetcode/trees/lc_2080_range_frequency_queries/java/Solution2080_RangeFrequencyQueriesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
