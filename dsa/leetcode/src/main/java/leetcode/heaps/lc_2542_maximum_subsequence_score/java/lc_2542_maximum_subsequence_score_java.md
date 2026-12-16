<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2542 — Maximum Subsequence Score

### *Heaps & Priority Queues · Array, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2542** | 🟡 Medium | Array, Greedy, Sorting, Heap (Priority Queue) | [`Solution2542_MaximumSubsequenceScore.java`](./Solution2542_MaximumSubsequenceScore.java) | [Open Problem](https://leetcode.com/problems/maximum-subsequence-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `nums1` and `nums2` of equal length `n` and a positive integer `k`. You must choose a **subsequence** of indices from `nums1` of length `k`.

For chosen indices `i_0`, `i_1`, ..., `i_k - 1`, your **score** is defined as:

  * The sum of the selected elements from `nums1` multiplied with the **minimum** of the selected elements from `nums2`.
  * It can defined simply as: `(nums1[i_0] + nums1[i_1] +...+ nums1[i_k - 1]) * min(nums2[i_0] , nums2[i_1], ... ,nums2[i_k - 1])`.



Return _the**maximum** possible score._

A **subsequence** of indices of an array is a set that can be derived from the set `{0, 1, ..., n-1}` by deleting some or no elements.

**Example 1:**
    
    
    **Input:** nums1 = [1,3,3,2], nums2 = [2,1,3,4], k = 3
    **Output:** 12
    **Explanation:** 
    The four possible subsequence scores are:
    - We choose the indices 0, 1, and 2 with score = (1+3+3) * min(2,1,3) = 7.
    - We choose the indices 0, 1, and 3 with score = (1+3+2) * min(2,1,4) = 6. 
    - We choose the indices 0, 2, and 3 with score = (1+3+2) * min(2,3,4) = 12. 
    - We choose the indices 1, 2, and 3 with score = (3+3+2) * min(1,3,4) = 8.
    Therefore, we return the max score, which is 12.
    

**Example 2:**
    
    
    **Input:** nums1 = [4,2,3,1,1], nums2 = [7,5,10,9,6], k = 1
    **Output:** 30
    **Explanation:** 
    Choosing index 2 is optimal: nums1[2] * nums2[2] = 3 * 10 = 30 is the maximum possible score.
    

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `1 <= n <= 10^5`
  * `0 <= nums1[i], nums2[j] <= 10^5`
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2542_MaximumSubsequenceScore.java`](./Solution2542_MaximumSubsequenceScore.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Almost exactly same as
[1383. Maximum Performance of a Team](https://leetcode.com/problems/maximum-performance-of-a-team/discuss/539687/JavaC%2B%2BPython-Priority-Queue).
<br>

**Explanation**

We iterate all pairs `(A[i], B[i])` with `B[i]` from big to small,
We keep the priority queue with maximum size of `k`.
Each time when we introduce a new pair of `(A[i], B[i])`,
the current minimum value on B is `B[i]`
the current sum value on A is `sum(priority queue)`

If the size of queue > k,
we pop the minimum `A[i]`.
also update total `sum -= A[i]`

If the size of queue == k,
we update `res = res = max(res, sum * B[i])`
<br>

**Complexity**

Time `O(nlogn)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/maximum-subsequence-score/solutions/3082106/)_

```java
import java.util.*;

public class Solution2542_MaximumSubsequenceScore {
    public long maxScore(int[] nums1, int[] nums2, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2542_MaximumSubsequenceScoreTest.java`](../../../../../../test/java/leetcode/heaps/lc_2542_maximum_subsequence_score/java/Solution2542_MaximumSubsequenceScoreTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
