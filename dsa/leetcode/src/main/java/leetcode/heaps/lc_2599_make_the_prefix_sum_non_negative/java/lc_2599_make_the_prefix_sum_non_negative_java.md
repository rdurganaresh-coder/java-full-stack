<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2599 — Make the Prefix Sum Non-negative

### *Heaps & Priority Queues · Array, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2599** | 🟡 Medium | Array, Greedy, Heap (Priority Queue) | [`Solution2599_MakeThePrefixSumNonNegative.java`](./Solution2599_MakeThePrefixSumNonNegative.java) | [Open Problem](https://leetcode.com/problems/make-the-prefix-sum-non-negative/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/make-the-prefix-sum-non-negative/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2599_MakeThePrefixSumNonNegative.java`](./Solution2599_MakeThePrefixSumNonNegative.java)

```java
import java.util.*;

public class Solution2599_MakeThePrefixSumNonNegative {

    public int makePrefSumNonNegative(int[] nums) {
        int operations = 0;
        long prefixSum = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int num : nums) {
            // Push negative elements to the min heap.
            if (num < 0) {
                pq.offer(num);
            }

            prefixSum += num;
            // Pop the minimum element from the heap and subtract from the sum.
            if (prefixSum < 0) {
                prefixSum -= pq.poll();
                // Increment the operations required.
                operations++;
            }
        }

        return operations;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2599_MakeThePrefixSumNonNegativeTest.java`](../../../../../../test/java/leetcode/heaps/lc_2599_make_the_prefix_sum_non_negative/java/Solution2599_MakeThePrefixSumNonNegativeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
