<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1157 — Online Majority Element In Subarray

### *Trees & Tries · Array, Binary Search, Design, Binary Indexed Tree, Segment Tree, Sqrt Decomposition, Boyer–Moore Majority Vote Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1157** | 🔴 Hard | Array, Binary Search, Design, Binary Indexed Tree, Segment Tree, Sqrt Decomposition, Boyer–Moore Majority Vote Algorithm | [`Solution1157_OnlineMajorityElementInSubarray.java`](./Solution1157_OnlineMajorityElementInSubarray.java) | [Open Problem](https://leetcode.com/problems/online-majority-element-in-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a data structure that efficiently finds the **majority element** of a given subarray.

The **majority element** of a subarray is an element that occurs `threshold` times or more in the subarray.

Implementing the `MajorityChecker` class:

  * `MajorityChecker(int[] arr)` Initializes the instance of the class with the given array `arr`.
  * `int query(int left, int right, int threshold)` returns the element in the subarray `arr[left...right]` that occurs at least `threshold` times, or `-1` if no such element exists.



**Example 1:**
    
    
    **Input**
    ["MajorityChecker", "query", "query", "query"]
    [[[1, 1, 2, 2, 1, 1]], [0, 5, 4], [0, 3, 3], [2, 3, 2]]
    **Output**
    [null, 1, -1, 2]
    
    **Explanation**
    MajorityChecker majorityChecker = new MajorityChecker([1, 1, 2, 2, 1, 1]);
    majorityChecker.query(0, 5, 4); // return 1
    majorityChecker.query(0, 3, 3); // return -1
    majorityChecker.query(2, 3, 2); // return 2
    

**Constraints:**

  * `1 <= arr.length <= 2 * 10^4`
  * `1 <= arr[i] <= 2 * 10^4`
  * `0 <= left <= right < arr.length`
  * `threshold <= right - left + 1`
  * `2 * threshold > right - left + 1`
  * At most `10^4` calls will be made to `query`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1157_OnlineMajorityElementInSubarray.java`](./Solution1157_OnlineMajorityElementInSubarray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Observation: If there is a majority element, then each bit of its binary number must also be majority. For example, [3,3,4,7,3]. In binary, it\'s
[**011**,
**011**,
100,
1**11**,
**011**].
Then collect the majority of each bit, we have 011, which is the answer 3.

We can maintain an array presum[i][j], denoting the total number of 1\'s on bit j for the first i numbers. This can be done in initialization. With this, when query, we can get all majority bits in O(1) time (since there are at most 15 bits). If there exists a bit for which we cannot find a majority, return -1. Otherwise, we get a candidate.

However, be careful here. This candidate may not be the final answer. For example, [1,2,3]. In binary, it\'s [01, 10, 11]. Bit-majority is 11, candidate=3. But clearly, we shouldn\'t have a majority here. In order to get rid of the false positive, we need to know exactly how many times this candidate appears in the subarray. This can be achieved in O(logN)-time binary search if we have a list of occurrences of this number.

Overall, O(logN) for each query, and O(N) for initialization, where N is the size of the given array.

Any comment or counter-example is welcome.

_Explanation source: [original post](https://leetcode.com/problems/online-majority-element-in-subarray/solutions/617295/)_

```java
import java.util.*;

public class Solution1157_OnlineMajorityElementInSubarray {
    class MajorityChecker {
    
        public MajorityChecker(int[] arr) {
            
        }
        
        public int query(int left, int right, int threshold) {
            
        }
    }
    
    /**
     * Your MajorityChecker object will be instantiated and called as such:
     * MajorityChecker obj = new MajorityChecker(arr);
     * int param_1 = obj.query(left,right,threshold);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1157_OnlineMajorityElementInSubarrayTest.java`](../../../../../../test/java/leetcode/trees/lc_1157_online_majority_element_in_subarray/java/Solution1157_OnlineMajorityElementInSubarrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
