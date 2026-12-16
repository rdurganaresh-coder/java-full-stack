<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3065 — Minimum Operations to Exceed Threshold Value I

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3065** | 🟢 Easy | Array | [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1.java`](./Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1.java) · [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2.java`](./Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2.java) · [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach3.java`](./Solution3065_MinimumOperationsToExceedThresholdValueI_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`, and an integer `k`.

In one operation, you can remove one occurrence of the smallest element of `nums`.

Return _the**minimum** number of operations needed so that all elements of the array are greater than or equal to_ `k`.

**Example 1:**
    
    
    **Input:** nums = [2,11,10,1,3], k = 10
    **Output:** 3
    **Explanation:** After one operation, nums becomes equal to [2, 11, 10, 3].
    After two operations, nums becomes equal to [11, 10, 3].
    After three operations, nums becomes equal to [11, 10].
    At this stage, all the elements of nums are greater than or equal to 10 so we can stop.
    It can be shown that 3 is the minimum number of operations needed so that all elements of the array are greater than or equal to 10.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,2,4,9], k = 1
    **Output:** 0
    **Explanation:** All elements of the array are greater than or equal to 1 so we do not need to apply any operations on nums.

**Example 3:**
    
    
    **Input:** nums = [1,1,2,4,9], k = 9
    **Output:** 4
    **Explanation:** only a single element of nums is greater than or equal to 9 so we need to apply the operations 4 times on nums.
    

**Constraints:**

  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= 10^9`
  * The input is generated such that there is at least one index `i` such that `nums[i] >= k`.

---

## ☕ Java Solutions

### 💡 Approach 1: Time: 100% , Space: 94.74% — [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1.java`](./Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires us to count **how many** numbers in the given vector nums are **strictly less** than a target value **k**. This is a straightforward counting problem. There's **no need** for **sorting** or any complex data structures — just a simple comparison for each element.

**Approach**

<!-- Describe your approach to solving the problem. -->
We can iterate through each element of the vector using a range-based for loop. For each number, if it is less than k, we increment our counter. After checking all elements, the counter will contain the number of values less than k.

**Complexity**

- Time complexity: O(n)
We traverse the entire vector once, where n is the number of elements in nums.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
We only use a constant amount of extra space (just the operation counter).
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-i/solutions/6786243/)_

```java
import java.util.*;

public class Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1 {
    public int minOperations(int[] nums, int k) {
        int operation = 0;
        int numsSize = nums.length;
        for (int i = 0 ; i<numsSize;i++) {
            if (nums[i] < k) {
                operation++;
            }
        }
        return operation;
    }
}
```

### 💡 Approach 2:  ✅💯🔥Simple Code📌🚀| 🔥✔️Easy to understand🎯 | 🎓🧠Beginner friendly🔥 — [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2.java`](./Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem requires us to remove occurrences of the smallest elements from the array until all elements become greater than or equal to k.

**Approach**

1. Initialize a variable count to calculate no of possible numbers.
2. Iterate through the nums and increment count if the current number is greater than the k.
3. Return k.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-i/solutions/6417131/)_

```java
import java.util.*;

public class Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2 {
    public int minOperations(int[] nums, int k) {
        int count=0;
        for(int num:nums){
            if(num < k)count++;
        }
        return count;
    }
}
```

### 💡 Approach 3: 😼 O(n) Direct Counting; Beginner Friendly; Brute Force, Sorting; Java | Python | Javascript | C++ — [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach3.java`](./Solution3065_MinimumOperationsToExceedThresholdValueI_Approach3.java)

#### 📝 Explanation

**Contents**

- [#1 Brute Force Simulation](#1-brute-force-simulation)
    - [Idea 1](#idea-1)
- [#2 Sort Approach](#2-sort-approach)
    - [Idea 2](#idea-2)
- [#3 Direct Counting](#3-direct-counting)

**Some Notes**

Every operation removes the current smallest element, and we stop the moment everything left is >= k. This means the set of removed elements is always exactly the elements smaller than k, regardless of the order they're removed in. That observation is what lets us collapse the problem down to a single pass.

Note, that we do not need to return the new array, only the operations need to be done, which makes the solution a bit easier. (See Idea 2)

**1 Brute Force Simulation**

Mirrors the problem statement literally. Repeatedly find the current smallest remaining element, mark it removed, and count. Stop once the smallest remaining element is `>= k`.

- **Time Complexity:** O(n^2)
- **Space Complexity:** O(n)

**Idea 1**

Scanning for the minimum from scratch on every removal is wasteful. If we sort the array once up front, every element smaller than `k` ends up bunched at the front. The index of the first element `>= k` is then exactly the count of elements we would have removed.

**2 Sort Approach**

- **Time Complexity:** O(n log n)
- **Space Complexity:** O(log n) to O(n), depending on the sort implementation

**Idea 2**

We only ever use the sort to find *how many* elements are below `k`, we never actually need them in order. That means sorting is unnecessary work. A single linear pass checking `nums[i] < k` gives the same count directly.

**3 Direct Counting**

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

**IF YOU'VE READ SO FAR PLEASE UPVOTE**

_Please I need a job_

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-i/solutions/8451660/)_

```java
import java.util.*;

public class Solution3065_MinimumOperationsToExceedThresholdValueI_Approach3 {
    public int minOperations(int[] nums, int k) {
        // Intuition: repeatedly remove the current smallest element until all remaining are >= k
        boolean[] removed = new boolean[nums.length];
        int count = 0;

        while (true) {
            int minIdx = -1;
            for (int i = 0; i < nums.length; i++) {
                if (removed[i]) continue;
                if (minIdx == -1 || nums[i] < nums[minIdx]) minIdx = i;
            }
            if (nums[minIdx] >= k) break;
            removed[minIdx] = true;
            count++;
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3065_minimum_operations_to_exceed_threshold_value_i/java/Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1Test.java)
- [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3065_minimum_operations_to_exceed_threshold_value_i/java/Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2Test.java)
- [`Solution3065_MinimumOperationsToExceedThresholdValueI_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3065_minimum_operations_to_exceed_threshold_value_i/java/Solution3065_MinimumOperationsToExceedThresholdValueI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
