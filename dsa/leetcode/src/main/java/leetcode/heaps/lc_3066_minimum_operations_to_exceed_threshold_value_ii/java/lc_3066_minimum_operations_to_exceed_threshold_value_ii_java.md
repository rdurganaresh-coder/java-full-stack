<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3066 — Minimum Operations to Exceed Threshold Value II

### *Heaps & Priority Queues · Array, Heap (Priority Queue), Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3066** | 🟡 Medium | Array, Heap (Priority Queue), Simulation | [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1.java`](./Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1.java) · [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach2.java`](./Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach2.java) · [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3.java`](./Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`, and an integer `k`.

You are allowed to perform some operations on `nums`, where in a single operation, you can:

  * Select the two **smallest** integers `x` and `y` from `nums`.
  * Remove `x` and `y` from `nums`.
  * Insert `(min(x, y) * 2 + max(x, y))` at any position in the array.



**Note** that you can only apply the described operation if `nums` contains **at least** two elements.

Return the **minimum** number of operations needed so that all elements of the array are **greater than or equal to** `k`.

**Example 1:**

**Input:** nums = [2,11,10,1,3], k = 10

**Output:** 2

**Explanation:**

  1. In the first operation, we remove elements 1 and 2, then add `1 * 2 + 2` to `nums`. `nums` becomes equal to `[4, 11, 10, 3]`.
  2. In the second operation, we remove elements 3 and 4, then add `3 * 2 + 4` to `nums`. `nums` becomes equal to `[10, 11, 10]`.



At this stage, all the elements of nums are greater than or equal to 10 so we can stop. 

It can be shown that 2 is the minimum number of operations needed so that all elements of the array are greater than or equal to 10.

**Example 2:**

**Input:** nums = [1,1,2,4,9], k = 20

**Output:** 4

**Explanation:**

  1. After one operation, `nums` becomes equal to `[2, 4, 9, 3]`. 
  2. After two operations, `nums` becomes equal to `[7, 4, 9]`. 
  3. After three operations, `nums` becomes equal to `[15, 9]`. 
  4. After four operations, `nums` becomes equal to `[33]`.



At this stage, all the elements of `nums` are greater than 20 so we can stop. 

It can be shown that 4 is the minimum number of operations needed so that all elements of the array are greater than or equal to 20.

**Constraints:**

  * `2 <= nums.length <= 2 * 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= 10^9`
  * The input is generated such that an answer always exists. That is, after performing some number of operations, all elements of the array are greater than or equal to `k`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1.java`](./Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1.java)

```java
import java.util.*;

public class Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1 {

    public int minOperations(int[] nums, int k) {
        PriorityQueue<Long> minHeap = new PriorityQueue<Long>(
            Arrays.stream(nums)
                .mapToLong(i -> (long) i)
                .boxed()
                .collect(Collectors.toList())
        );
        int numOperations = 0;

        while (minHeap.peek() < k) {
            long x = minHeap.remove();
            long y = minHeap.remove();
            minHeap.add(Math.min(x, y) * 2 + Math.max(x, y));

            numOperations++;
        }
        return numOperations;
    }
}
```

### 💡 Approach 2: Beats 100% | 🔥 Efficient Minimum Operations Approach 💡 | Algorithm Explained — [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach2.java`](./Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach2.java)

#### 📝 Explanation

**Youtube**

---
**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**🚀 **Beats 100% | 🔥 Efficient Minimum Operations Approach 💡 | Algorithm Explained**

---

**💡 Problem Breakdown**

Given an array `nums` and an integer `k`, perform a series of operations to make all elements greater than or equal to `k`. In each operation:
- Take the two smallest integers `x` and `y`.
- Remove them from the array and insert `2 * min(x, y) + max(x, y)`.

Return the minimum number of operations. If it’s not possible, return `-1`.

---

**Example**

**Input:**

**Output:**

**Explanation:**
1. Combine `2` and `1` to get `4`.
2. Combine `4` and `3` to get `10`.

All elements are now `≥ 10`.

---

**📝 Game Plan**

1️⃣ **Min-Heap Creation:** Use a Min-Heap (`PriorityQueue`) to track the smallest elements.

2️⃣ **Combine Smallest Elements:** Repeatedly extract the two smallest elements and combine them using `2 * min(x, y) + max(x, y)`.

---

**🟢 Java Solution**

---

**📊 Complexity Analysis**

**Time Complexity: O(n log n)**

1. **Heap Construction:**
   - Adding all elements less than `k` into the heap takes **O(n log n)** (each insertion into the heap takes **O(log n)**, and in the worst case, all `n` elements might be inserted).

2. **Heap Operations:**
   - For each operation, we remove two smallest elements (poll twice, each operation **O(log n)**) and add a new value (**O(log n)**).
   - In the worst case, there are `n` elements initially, so **O(n log n)** for heap operations.

3. **Overall:** **O(n log n)**.

**Space Complexity: O(n)**

1. **Heap Storage:** The Min-Heap (`PriorityQueue`) can contain up to `n` elements, requiring **O(n)** space.
2. **Variables:** A few integers used for tracking operations (**O(1)**).

**Overall:** **O(n)**.

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-ii/solutions/6415910/)_

```java
import java.util.*;

public class Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach2 {
    public int minOperations(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int num : nums) {
            if (num < k) pq.add(num);
        }

        int operations = 0;

        while (!pq.isEmpty()) {
            int x = pq.poll();
            operations++;

            if (pq.isEmpty()) break;

            int y = pq.poll();
            long newValue = 2L * x + y;

            if (newValue < k) pq.add((int) newValue);
        }

        return operations;
    }
}
```

### 💡 Approach 3: Better than Queue(Heap). Beats 100.00% runtime, 100.00% memory — [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3.java`](./Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3.java)

#### 📝 Explanation

**Intuition**

The simplest solution is to use a minimum heap (priority queue). However, this is not necessary. It is enough to sort initial array once. And then use another array for store `min(x, y) * 2 + max(x, y)`, which will also go in ascending order, being already sorted. ~~The main thing is not to mix it in one array, then re-sorting will not be required and the minimum heap will not be needed.~~

__UPDATE__
Since we are moving through the original array `a` faster than array `b` is growing, we can use the beginning of array `a` to store `x * 2 + y` using an additional index (operation counter). I have added solutions for all languages ​​using only one array `a`.

Thanks to __HARINATHREDDY_13__ and __novbalu__ for the idea in the comments.

**Approach (2 arrays)**

1. Sort inital array `a`.
2. Create empty array `b`.
3. Get the minimum element `x` from two arrays `a` and `b`.
4. If `x` is not less than `k`, then it's the end.
5. Get the minimum element from the two arrays again. This time `y`.
6. Add a new element `x * 2 + y` to array `b`.

**New approach (1 array)**

1. Sort inital array `a`.
2. Use the beginning of array `a` as array `b`, using operation counter as index.
... everything else is the same.

The time complexity will be the same as for the minimal heap of $$O(nlogn)$$ due to sorting at the beginning. But it works much faster.

**Complexity**

- Time complexity: $$O(nlogn)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$ for 2 arrays and Queue(Heap)
- Space complexity: $$O(1)$$ for 1 array
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Code 1 Array**

**Code 2 Arrays**

**Code Priority Queue (Min Heap)**

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-ii/solutions/6415396/)_

```java
import java.util.*;

public class Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3 {
    public int minOperations(int[] a, int k) {
        Arrays.sort(a);
        for (int i = 0, j = 0, count = 0, x, y; ; ++count) {
            if (i < a.length && (j >= count || a[i] <= a[j])) x = a[i++];
            else x = a[j++];
            if (x >= k) return count;
            if (i < a.length && (j >= count || a[i] <= a[j])) y = a[i++];
            else y = a[j++];
            long t = 2L * x + y; // test overflow
            a[count] = t < k ? (int) t : k;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3066_minimum_operations_to_exceed_threshold_value_ii/java/Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1Test.java)
- [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3066_minimum_operations_to_exceed_threshold_value_ii/java/Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach2Test.java)
- [`Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_3066_minimum_operations_to_exceed_threshold_value_ii/java/Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
