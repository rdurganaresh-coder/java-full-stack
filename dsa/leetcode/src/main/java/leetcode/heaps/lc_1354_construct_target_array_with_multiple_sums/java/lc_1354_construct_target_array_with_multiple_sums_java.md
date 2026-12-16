<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1354 — Construct Target Array With Multiple Sums

### *Heaps & Priority Queues · Array, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1354** | 🔴 Hard | Array, Heap (Priority Queue) | [`Solution1354_ConstructTargetArrayWithMultipleSums.java`](./Solution1354_ConstructTargetArrayWithMultipleSums.java) | [Open Problem](https://leetcode.com/problems/construct-target-array-with-multiple-sums/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `target` of n integers. From a starting array `arr` consisting of `n` 1's, you may perform the following procedure :

  * let `x` be the sum of all elements currently in your array.
  * choose index `i`, such that `0 <= i < n` and set the value of `arr` at index `i` to `x`.
  * You may repeat this procedure as many times as needed.



Return `true` _if it is possible to construct the_ `target` _array from_ `arr` _, otherwise, return_ `false`.

**Example 1:**
    
    
    **Input:** target = [9,3,5]
    **Output:** true
    **Explanation:** Start with arr = [1, 1, 1] 
    [1, 1, 1], sum = 3 choose index 1
    [1, 3, 1], sum = 5 choose index 2
    [1, 3, 5], sum = 9 choose index 0
    [9, 3, 5] Done
    

**Example 2:**
    
    
    **Input:** target = [1,1,1,2]
    **Output:** false
    **Explanation:** Impossible to create target array from [1,1,1,1].
    

**Example 3:**
    
    
    **Input:** target = [8,5]
    **Output:** true
    

**Constraints:**

  * `n == target.length`
  * `1 <= n <= 5 * 10^4`
  * `1 <= target[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Priority Queue || Easy solution || C++ || Java || Python  — [`Solution1354_ConstructTargetArrayWithMultipleSums.java`](./Solution1354_ConstructTargetArrayWithMultipleSums.java)

#### 📝 Explanation

**Intuition**

Trying to **build the target array forward** from an array of all`1`s is difficult because there are many choices at each step.

Instead, notice an important fact about the operation:

- In one operation, we replace one element with the sum of the entire array.

- Therefore, the element modified in the **last operation must be the largest element** in the array.

So rather than constructing the array forward, we **reverse the process:**

Start from the `target` array.

- Repeatedly undo the last operation until all elements become `1`.

- If at any point undoing the operation becomes impossible, then the target array cannot be constructed.

**Approach**

1. Use a **max heap (priority queue)** to always access the largest element efficiently.

1. Compute the total sum of the array.

1. Repeat the following steps:

   - Extract the largest element `maxVal`.

   - Let `rest = sum - maxVal` be the sum of all remaining elements.

1. Handle base cases:

    - If `maxVal == 1`, all elements are `1` → return `true`.

   - If `rest == 1`, the largest element can always be reduced to `1` → return `true`.

1. Detect invalid cases:

   - If `rest == 0` or` maxVal <= rest`, construction is impossible → return false.

1. Reverse the last operation:

   - The previous value of `maxVal` must be `maxVal % rest`.

   - If `prev == 0`, it is invalid → return `false`.

1. Push `prev` back into the heap and update the sum.

1. Continue until a result is determined.

Using modulo avoids repeated subtraction and makes the solution efficient for large numbers.
**Complexity**

- Time complexity:
`O(nlogn)`
Each operation involves heap insertion and removal.

- Space complexity:
`O(n)`
For the priority queue storing all elements.

_Explanation source: [original post](https://leetcode.com/problems/construct-target-array-with-multiple-sums/solutions/7524372/)_

```java
import java.util.*;

import java.util.PriorityQueue;
import java.util.Collections;

public class Solution1354_ConstructTargetArrayWithMultipleSums {
    public boolean isPossible(int[] target) {
        PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());
        long sum = 0;

        for (int x : target) {
            pq.add((long) x);
            sum += x;
        }

        while (true) {
            long mx = pq.poll();
            long rest = sum - mx;

            if (mx == 1) return true;
            if (rest == 1) return true;

            if (rest == 0 || mx <= rest) return false;

            long prev = mx % rest;
            if (prev == 0) return false;

            pq.add(prev);
            sum = rest + prev;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1354_ConstructTargetArrayWithMultipleSumsTest.java`](../../../../../../test/java/leetcode/heaps/lc_1354_construct_target_array_with_multiple_sums/java/Solution1354_ConstructTargetArrayWithMultipleSumsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
