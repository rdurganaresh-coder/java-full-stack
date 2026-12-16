<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #2382 — Maximum Segment Sum After Removals

### *Design & Data Structures · Array, Union-Find, Prefix Sum, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2382** | 🔴 Hard | Array, Union-Find, Prefix Sum, Ordered Set | [`Solution2382_MaximumSegmentSumAfterRemovals.java`](./Solution2382_MaximumSegmentSumAfterRemovals.java) | [Open Problem](https://leetcode.com/problems/maximum-segment-sum-after-removals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `nums` and `removeQueries`, both of length `n`. For the `i^th` query, the element in `nums` at the index `removeQueries[i]` is removed, splitting `nums` into different segments.

A **segment** is a contiguous sequence of **positive** integers in `nums`. A **segment sum** is the sum of every element in a segment.

Return _an integer array_`answer` _, of length_`n` _, where_`answer[i]`_is the**maximum** segment sum after applying the _`i^th` _removal._

**Note:** The same index will **not** be removed more than once.

**Example 1:**
    
    
    **Input:** nums = [1,2,5,6,1], removeQueries = [0,3,2,4,1]
    **Output:** [14,7,2,2,0]
    **Explanation:** Using 0 to indicate a removed element, the answer is as follows:
    Query 1: Remove the 0th element, nums becomes [0,2,5,6,1] and the maximum segment sum is 14 for segment [2,5,6,1].
    Query 2: Remove the 3rd element, nums becomes [0,2,5,0,1] and the maximum segment sum is 7 for segment [2,5].
    Query 3: Remove the 2nd element, nums becomes [0,2,0,0,1] and the maximum segment sum is 2 for segment [2]. 
    Query 4: Remove the 4th element, nums becomes [0,2,0,0,0] and the maximum segment sum is 2 for segment [2]. 
    Query 5: Remove the 1st element, nums becomes [0,0,0,0,0] and the maximum segment sum is 0, since there are no segments.
    Finally, we return [14,7,2,2,0].

**Example 2:**
    
    
    **Input:** nums = [3,2,11,1], removeQueries = [3,2,1,0]
    **Output:** [16,5,3,0]
    **Explanation:** Using 0 to indicate a removed element, the answer is as follows:
    Query 1: Remove the 3rd element, nums becomes [3,2,11,0] and the maximum segment sum is 16 for segment [3,2,11].
    Query 2: Remove the 2nd element, nums becomes [3,2,0,0] and the maximum segment sum is 5 for segment [3,2].
    Query 3: Remove the 1st element, nums becomes [3,0,0,0] and the maximum segment sum is 3 for segment [3].
    Query 4: Remove the 0th element, nums becomes [0,0,0,0] and the maximum segment sum is 0, since there are no segments.
    Finally, we return [16,5,3,0].
    

**Constraints:**

  * `n == nums.length == removeQueries.length`
  * `1 <= n <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `0 <= removeQueries[i] < n`
  * All the values of `removeQueries` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2382_MaximumSegmentSumAfterRemovals.java`](./Solution2382_MaximumSegmentSumAfterRemovals.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. --> Instead of removing elements one by one from the complete set, iterate backwards through removeQueries and start building the segments element by element.

**Approach**

For each element that is either the start or end of a segment, record two things:
 - The other end of the segment
 - The sum of the segment

Whenever a new element is added, it will create a new segment:
- If the recorded sum of the element on the left is nonzero, the left end of our new segment will be
- Otherwise, the left end will be the added element
- Use the same method to find the right end of the new segment
- The sum of the new segment will be
- Compare that sum with a running max to keep track of the sum of the largest segment

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-segment-sum-after-removals/solutions/3066942/)_

```java
import java.util.*;

public class Solution2382_MaximumSegmentSumAfterRemovals {
    public long[] maximumSegmentSum(int[] nums, int[] removeQueries) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2382_MaximumSegmentSumAfterRemovalsTest.java`](../../../../../../test/java/leetcode/design/lc_2382_maximum_segment_sum_after_removals/java/Solution2382_MaximumSegmentSumAfterRemovalsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
