<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1891 — Cutting Ribbons

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1891** | 🟡 Medium | Array, Binary Search | [`Solution1891_CuttingRibbons.java`](./Solution1891_CuttingRibbons.java) | [Open Problem](https://leetcode.com/problems/cutting-ribbons/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/cutting-ribbons/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1891_CuttingRibbons.java`](./Solution1891_CuttingRibbons.java)

```java
import java.util.*;

public class Solution1891_CuttingRibbons {

    public int maxLength(int[] ribbons, int k) {
        // Binary search bounds
        int left = 0;
        int right = Arrays.stream(ribbons).max().getAsInt();

        // Perform binary search on the ribbon length
        while (left < right) {
            int middle = (left + right + 1) / 2; // Use upper mid to prevent infinite loops
            if (isPossible(middle, ribbons, k)) {
                // If it's possible to make `k` pieces of length `middle`, search the higher range
                left = middle;
            } else {
                // Otherwise, search the lower range
                right = middle - 1;
            }
        }
        return left;
    }

    // Helper function to determine if it's possible to cut the ribbons into at least `k` pieces
    // of the given `x`
    private boolean isPossible(int x, int[] ribbons, int k) {
        int totalRibbons = 0;
        for (int ribbon : ribbons) {
            // Number of pieces the current ribbon can contribute
            totalRibbons += ribbon / x;
            // If the total reaches or exceeds `k`, we can stop early
            if (totalRibbons >= k) {
                return true;
            }
        }
        // It's not possible to make the cut
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1891_CuttingRibbonsTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1891_cutting_ribbons/java/Solution1891_CuttingRibbonsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
