<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2832 — Maximal Range That Each Element Is Maximum in It

### *Stacks & Queues · Array, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2832** | 🟡 Medium | Array, Stack, Monotonic Stack | [`Solution2832_MaximalRangeThatEachElementIsMaximumInIt.java`](./Solution2832_MaximalRangeThatEachElementIsMaximumInIt.java) | [Open Problem](https://leetcode.com/problems/maximal-range-that-each-element-is-maximum-in-it/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/maximal-range-that-each-element-is-maximum-in-it/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2832_MaximalRangeThatEachElementIsMaximumInIt.java`](./Solution2832_MaximalRangeThatEachElementIsMaximumInIt.java)

```java
import java.util.*;

public class Solution2832_MaximalRangeThatEachElementIsMaximumInIt {

    public int[] maximumLengthOfRanges(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Stack<Integer> idxStack = new Stack<>();

        // Calculate left boundaries
        for (int currIdx = 0; currIdx < n; currIdx++) {
            while (!idxStack.empty() && nums[idxStack.peek()] < nums[currIdx]) {
                idxStack.pop();
            }
            left[currIdx] = idxStack.empty() ? -1 : idxStack.peek();
            idxStack.push(currIdx);
        }

        // Clear the stack for reuse
        idxStack.clear();

        // Calculate right boundaries
        for (int currIdx = n - 1; currIdx >= 0; currIdx--) {
            while (!idxStack.empty() && nums[idxStack.peek()] < nums[currIdx]) {
                idxStack.pop();
            }
            right[currIdx] = idxStack.empty() ? n : idxStack.peek();
            idxStack.push(currIdx);
        }

        // Calculate the maximal range for each element
        int[] ans = new int[n];
        for (int currIdx = 0; currIdx < n; currIdx++) {
            ans[currIdx] = right[currIdx] - left[currIdx] - 1;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2832_MaximalRangeThatEachElementIsMaximumInItTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2832_maximal_range_that_each_element_is_maximum_in_it/java/Solution2832_MaximalRangeThatEachElementIsMaximumInItTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
