<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3184 — Count Pairs That Form a Complete Day I

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3184** | 🟢 Easy | Array, Hash Table, Counting | [`Solution3184_CountPairsThatFormACompleteDayI.java`](./Solution3184_CountPairsThatFormACompleteDayI.java) | [Open Problem](https://leetcode.com/problems/count-pairs-that-form-a-complete-day-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `hours` representing times in **hours** , return an integer denoting the number of pairs `i`, `j` where `i < j` and `hours[i] + hours[j]` forms a **complete day**.

A **complete day** is defined as a time duration that is an **exact** **multiple** of 24 hours.

For example, 1 day is 24 hours, 2 days is 48 hours, 3 days is 72 hours, and so on.

**Example 1:**

**Input:** hours = [12,12,30,24,24]

**Output:** 2

**Explanation:**

The pairs of indices that form a complete day are `(0, 1)` and `(3, 4)`.

**Example 2:**

**Input:** hours = [72,48,24,3]

**Output:** 3

**Explanation:**

The pairs of indices that form a complete day are `(0, 1)`, `(0, 2)`, and `(1, 2)`.

**Constraints:**

  * `1 <= hours.length <= 100`
  * `1 <= hours[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 100% Beats || Easy to Understand || Simple — [`Solution3184_CountPairsThatFormACompleteDayI.java`](./Solution3184_CountPairsThatFormACompleteDayI.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-that-form-a-complete-day-i/solutions/6656964/)_

```java
import java.util.*;

public class Solution3184_CountPairsThatFormACompleteDayI {
    public int countCompleteDayPairs(int[] hours) {
        int[] time = new int[25];
        int count = 0;

        for(int x : hours) {
            if(x % 24 == 0) {
                count += time[24];
                time[24]++;
            } else {
                count += time[24 - x % 24];
                time[x % 24]++;
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3184_CountPairsThatFormACompleteDayITest.java`](../../../../../../test/java/leetcode/arrays/lc_3184_count_pairs_that_form_a_complete_day_i/java/Solution3184_CountPairsThatFormACompleteDayITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
