<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3189 — Minimum Moves to Get a Peaceful Board

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting, Counting Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3189** | 🟡 Medium | Array, Greedy, Sorting, Counting Sort | [`Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1.java`](./Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1.java) · [`Solution3189_MinimumMovesToGetAPeacefulBoard_Approach2.java`](./Solution3189_MinimumMovesToGetAPeacefulBoard_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-moves-to-get-a-peaceful-board/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/minimum-moves-to-get-a-peaceful-board/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1.java`](./Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1.java)

```java
import java.util.*;

public class Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1 {

    public int minMoves(int[][] rooks) {
        int minMoves = 0;

        Arrays.sort(rooks, (a, b) -> a[0] - b[0]);
        // Moves required to place rooks in each row
        for (int i = 0; i < rooks.length; i++) {
            minMoves += Math.abs(i - rooks[i][0]);
        }

        Arrays.sort(rooks, (a, b) -> a[1] - b[1]);
        // Moves required to place rooks in each column
        for (int i = 0; i < rooks.length; i++) {
            minMoves += Math.abs(i - rooks[i][1]);
        }

        return minMoves;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3189_MinimumMovesToGetAPeacefulBoard_Approach2.java`](./Solution3189_MinimumMovesToGetAPeacefulBoard_Approach2.java)

```java
import java.util.*;

public class Solution3189_MinimumMovesToGetAPeacefulBoard_Approach2 {

    public int minMoves(int[][] rooks) {
        int minMoves = 0;

        // Store the count of rooks in each row and column.
        int[] row = new int[rooks.length];
        int[] col = new int[rooks.length];
        for (int i = 0; i < rooks.length; i++) {
            row[rooks[i][0]]++;
            col[rooks[i][1]]++;
        }

        int rowMinMoves = 0, colMinMoves = 0;
        for (int i = 0; i < rooks.length; i++) {
            // Difference between the rooks count at row and column and one.
            rowMinMoves += row[i] - 1;
            colMinMoves += col[i] - 1;

            // Moves required for row and column constraints.
            minMoves += Math.abs(rowMinMoves) + Math.abs(colMinMoves);
        }

        return minMoves;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3189_minimum_moves_to_get_a_peaceful_board/java/Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1Test.java)
- [`Solution3189_MinimumMovesToGetAPeacefulBoard_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3189_minimum_moves_to_get_a_peaceful_board/java/Solution3189_MinimumMovesToGetAPeacefulBoard_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
