<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #598 — Range Addition II

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#598** | 🟢 Easy | Array, Math | [`Solution0598_RangeAdditionIi.java`](./Solution0598_RangeAdditionIi.java) | [Open Problem](https://leetcode.com/problems/range-addition-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` matrix `M` initialized with all `0`'s and an array of operations `ops`, where `ops[i] = [a_i, b_i]` means `M[x][y]` should be incremented by one for all `0 <= x < a_i` and `0 <= y < b_i`.

Count and return _the number of maximum integers in the matrix after performing all the operations_.

**Example 1:**

![](./images/lc_0598_range_addition_ii_img1.jpg)
    
    
    **Input:** m = 3, n = 3, ops = [[2,2],[3,3]]
    **Output:** 4
    **Explanation:** The maximum integer in M is 2, and there are four of it in M. So return 4.
    

**Example 2:**
    
    
    **Input:** m = 3, n = 3, ops = [[2,2],[3,3],[3,3],[3,3],[2,2],[3,3],[3,3],[3,3],[2,2],[3,3],[3,3],[3,3]]
    **Output:** 4
    

**Example 3:**
    
    
    **Input:** m = 3, n = 3, ops = []
    **Output:** 9
    

**Constraints:**

  * `1 <= m, n <= 4 * 10^4`
  * `0 <= ops.length <= 10^4`
  * `ops[i].length == 2`
  * `1 <= a_i <= m`
  * `1 <= b_i <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Range Addition II — [`Solution0598_RangeAdditionIi.java`](./Solution0598_RangeAdditionIi.java)

#### 📝 Explanation

**Intuition**

Each operation (a, b) increments all cells in the sub‑matrix from (0,0) to (a‑1, b‑1).
The cells that receive every operation’s increment will have the maximum value.
So we only need the intersection of all these sub‑matrices.
That intersection size is given by:
minimum a × minimum b among all operations

**Approach**

If ops is empty, no increments are applied, and the entire matrix remains uniform → answer is m * n.

Otherwise:

Track the smallest row limit (minRow) across all operations.
Track the smallest column limit (minCol) across all operations.

The number of maximum-value cells is simply:
minRow * minCol

**Complexity**

- Time complexity:
O(n) where n = ops.length.

- Space complexity:
O(1) — only a few variables used.

_Explanation source: [original post](https://leetcode.com/problems/range-addition-ii/solutions/7630116/)_

```java
import java.util.*;

public class Solution0598_RangeAdditionIi {
    public int maxCount(int m, int n, int[][] ops) {
        if (ops.length == 0) return m * n;
        int minRow = m;
        int minCol = n;
        for (int[] op : ops) {
            minRow = Math.min(minRow, op[0]);
            minCol = Math.min(minCol, op[1]);
        }
        return minRow * minCol;
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0598_RangeAdditionIiTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0598_range_addition_ii/java/Solution0598_RangeAdditionIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
