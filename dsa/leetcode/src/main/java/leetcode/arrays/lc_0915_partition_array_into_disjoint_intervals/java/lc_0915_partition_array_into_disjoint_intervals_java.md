<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #915 — Partition Array into Disjoint Intervals

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#915** | 🟡 Medium | Array | [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach1.java`](./Solution0915_PartitionArrayIntoDisjointIntervals_Approach1.java) · [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach2.java`](./Solution0915_PartitionArrayIntoDisjointIntervals_Approach2.java) · [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach3.java`](./Solution0915_PartitionArrayIntoDisjointIntervals_Approach3.java) | [Open Problem](https://leetcode.com/problems/partition-array-into-disjoint-intervals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, partition it into two (contiguous) subarrays `left` and `right` so that:

  * Every element in `left` is less than or equal to every element in `right`.
  * `left` and `right` are non-empty.
  * `left` has the smallest possible size.



Return _the length of_`left` _after such a partitioning_.

Test cases are generated such that partitioning exists.

**Example 1:**
    
    
    **Input:** nums = [5,0,3,8,6]
    **Output:** 3
    **Explanation:** left = [5,0,3], right = [8,6]
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1,0,6,12]
    **Output:** 4
    **Explanation:** left = [1,1,1,0], right = [6,12]
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^6`
  * There is at least one valid answer for the given input.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach1.java`](./Solution0915_PartitionArrayIntoDisjointIntervals_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**GOAL:** We have to find length of left array so basically have to find idx such that if we make a partition at that idx .All values in left array are less than from values of right array.

**OBSERVATION:** If the maximum from left array is less than minimum from right array then we can make a split at that idx.

**CODE:**

**Dry Run:**
 arr  :     [5,0,3,8,6]
lmax: [5,5,**5**,8,8]
rMin: [0,0,3,**6**,6]
we will make a split at after index 2 . i.e length of left array is 3. we are handling that thing through code.

**Complexity :**
`Time : O(n) and Space:O(n)`

**Follow UP:** `Can you Optimise Space?`

**IDEA:**
while iterating if we keep comparing maximum from left to idx value .
-> we will make a answer initial at 0. assuming that till 0 left array exist.
-> then we will iterate and compare idx  value to maximum from left.
 -> if value is less than maximum of left means this value belong to left array .
      So we need to make a next maximum variable also because now left array is till given idx at which we currently are. (value<leftmax) . So we need maximum of this new left array. which basically equal to nextMax.
Code will clear all your doubts.

**CODE:**
\t

**COMPLEXITY:**
` TIME : O(N) and Space:O(1)`

_Explanation source: [original post](https://leetcode.com/problems/partition-array-into-disjoint-intervals/solutions/1122368/)_

```java
import java.util.*;

public class Solution0915_PartitionArrayIntoDisjointIntervals_Approach1 {
    public int partitionDisjoint(int[] nums) {
        int N = nums.length;
        int[] maxLeft = new int[N];
        int[] minRight = new int[N];
        
        maxLeft[0] = nums[0];
        minRight[N - 1] = nums[N - 1];

        for (int i = 1; i < N; ++i) {
            maxLeft[i] = Math.max(maxLeft[i - 1], nums[i]);
        }

        for (int i = N - 2; i >= 0; --i) {
            minRight[i] = Math.min(minRight[i + 1], nums[i]);
        }

        for (int i = 1; i < N; ++i) {
            if (maxLeft[i - 1] <= minRight[i]) {
                return i;
            }
        }
        // In case there is no solution, we'll return -1
        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach2.java`](./Solution0915_PartitionArrayIntoDisjointIntervals_Approach2.java)

```java
import java.util.*;

public class Solution0915_PartitionArrayIntoDisjointIntervals_Approach2 {
    public int partitionDisjoint(int[] nums) {
        int N = nums.length;
        int[] minRight = new int[N];
        minRight[N - 1] = nums[N - 1];

        for (int i = N - 2; i >= 0; --i) {
            minRight[i] = Math.min(minRight[i + 1], nums[i]);
        }

        int currMax = nums[0];
        for (int i = 1; i < N; ++i) {
            currMax = Math.max(currMax, nums[i - 1]);
            if (currMax <= minRight[i]) {
                return i;
            }
        }
        // In case there is no solution, we'll return -1
        return -1;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach3.java`](./Solution0915_PartitionArrayIntoDisjointIntervals_Approach3.java)

```java
import java.util.*;

public class Solution0915_PartitionArrayIntoDisjointIntervals_Approach3 {
    public int partitionDisjoint(int[] nums) {
        int currMax = nums[0];
        int possibleMax = nums[0];
        int length = 1;
        
        for (int i = 1; i < nums.length; ++i) {
            if (nums[i] < currMax) {
                length = i + 1;
                currMax = possibleMax;
            } else {
                possibleMax = Math.max(possibleMax, nums[i]);
            }
        }
        
        return length;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0915_partition_array_into_disjoint_intervals/java/Solution0915_PartitionArrayIntoDisjointIntervals_Approach1Test.java)
- [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0915_partition_array_into_disjoint_intervals/java/Solution0915_PartitionArrayIntoDisjointIntervals_Approach2Test.java)
- [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0915_partition_array_into_disjoint_intervals/java/Solution0915_PartitionArrayIntoDisjointIntervals_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
