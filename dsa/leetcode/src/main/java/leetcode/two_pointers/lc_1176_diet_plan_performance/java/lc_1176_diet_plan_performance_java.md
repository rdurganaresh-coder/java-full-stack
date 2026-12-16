<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1176 — Diet Plan Performance

### *Sliding Window & Two Pointers · Array, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1176** | 🟢 Easy | Array, Sliding Window | [`Solution1176_DietPlanPerformance.java`](./Solution1176_DietPlanPerformance.java) | [Open Problem](https://leetcode.com/problems/diet-plan-performance/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/diet-plan-performance/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1176_DietPlanPerformance.java`](./Solution1176_DietPlanPerformance.java)

```java
import java.util.*;

public class Solution1176_DietPlanPerformance {

    public int dietPlanPerformance(
        int[] calories,
        int k,
        int lower,
        int upper
    ) {
        int sum = 0;
        int score = 0;
        for (int i = 0; i < k; i++) {
            sum += calories[i];
        }
        for (int i = k; i < calories.length; i++) {
            if (sum < lower) {
                score--;
            } else if (sum > upper) {
                score++;
            }
            sum += calories[i] - calories[i - k];
        }
        if (sum < lower) {
            score--;
        } else if (sum > upper) {
            score++;
        }
        return score;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1176_DietPlanPerformanceTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1176_diet_plan_performance/java/Solution1176_DietPlanPerformanceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
