<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1121 — Divide Array Into Increasing Sequences

### *Arrays, Hashing & Greedy · Array, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1121** | 🔴 Hard | Array, Counting | [`Solution1121_DivideArrayIntoIncreasingSequences.java`](./Solution1121_DivideArrayIntoIncreasingSequences.java) | [Open Problem](https://leetcode.com/problems/divide-array-into-increasing-sequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/divide-array-into-increasing-sequences/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1121_DivideArrayIntoIncreasingSequences.java`](./Solution1121_DivideArrayIntoIncreasingSequences.java)

```java
import java.util.*;

public class Solution1121_DivideArrayIntoIncreasingSequences {

    public boolean canDivideIntoSubsequences(int[] nums, int k) {
        int pre = nums[0];
        int cnt = 0;
        for (int n : nums) {
            if (n == pre) {
                cnt++;
            } else {
                pre = n;
                cnt = 1;
            }
            if (cnt * k > nums.length) {
                return false;
            }
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1121_DivideArrayIntoIncreasingSequencesTest.java`](../../../../../../test/java/leetcode/arrays/lc_1121_divide_array_into_increasing_sequences/java/Solution1121_DivideArrayIntoIncreasingSequencesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
