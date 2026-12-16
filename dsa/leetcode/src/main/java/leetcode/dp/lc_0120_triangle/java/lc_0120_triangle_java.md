<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #120 — Triangle

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#120** | 🟡 Medium | Array, Dynamic Programming | [`Solution0120_Triangle.java`](./Solution0120_Triangle.java) | [Open Problem](https://leetcode.com/problems/triangle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `triangle` array, return _the minimum path sum from top to bottom_.

For each step, you may move to an adjacent number of the row below. More formally, if you are on index `i` on the current row, you may move to either index `i` or index `i + 1` on the next row.

**Example 1:**
    
    
    **Input:** triangle = [[2],[3,4],[6,5,7],[4,1,8,3]]
    **Output:** 11
    **Explanation:** The triangle looks like:
       _2_
      _3_ 4
     6 _5_ 7
    4 _1_ 8 3
    The minimum path sum from top to bottom is 2 + 3 + 5 + 1 = 11 (underlined above).
    

**Example 2:**
    
    
    **Input:** triangle = [[-10]]
    **Output:** -10
    

**Constraints:**

  * `1 <= triangle.length <= 200`
  * `triangle[0].length == 1`
  * `triangle[i].length == triangle[i - 1].length + 1`
  * `-10^4 <= triangle[i][j] <= 10^4`



**Follow up:** Could you do this using only `O(n)` extra space, where `n` is the total number of rows in the triangle?

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0120_Triangle.java`](./Solution0120_Triangle.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Algorithm**

The simplest way of implementing this is to overwrite the input (in-place).

When this algorithm has finished running, each cell $(row, col)$ of the input triangle will be overwritten with the minimal path sum from the bottom of the triangle up to and including $(row, col)$.

- We need to be quite careful designing our algorithm: the rows and columns are all different sizes, greatly increasing the risk of off-by-one errors.

- The rows are numbered from top to bottom (so the triangle tip is the first row), and the columns are numbered left to right.
- Here is a diagram showing the $(row, col)$ coordinate for a triangle with $4$ rows.

Instead of working from top to bottom, we use a **bottom-up approach** that starts from the last row and works upward. This allows us to build up the minimum path sums as we go.

For each cell $(i, j)$ in our triangle (except the bottom row), we can reach two cells in the row below:
- The cell directly below: $(i + 1, j)$
- The cell diagonally below-right: $(i + 1, j + 1)$

Since we're working bottom-up, when we process cell $(i, j)$, the cells below it already contain their optimal path sums.

---

Putting everything together, we get the following algorithm.

<div align=center>

</div>

---
- **Iterate from bottom to top**: Start from row $n-2$ (second-to-last row) and go up to row $0$ (where $n$ is the number of rows in triangle):

- **For each element in current row**: Process all valid column indices from $0$ to $row$ inclusive:

- **Update with minimum path sum**: For each element at position $(i, j)$, replace it with the minimum of two possible paths:

---
• The sum of current element and the element $directly~below$:
$$
\begin{aligned}
below = \text{triangle}[i + 1][j]
\end{aligned}
$$

• The sum of current element and the element diagonally below-right:
 $$
\begin{aligned}
belowRight = \text{triangle}[i + 1][j + 1]
\end{aligned}
$$

• **Set current element**:
 $$
\begin{aligned}
\text{triangle}[i][j]~\text{+=}~\min(below, belowRight)
\end{aligned}
$$

---
Finally, After processing all rows, $triangle[0][0]$ contains the minimum path sum from top to bottom.

---

Here is more readable version:

_Explanation source: [original post](https://leetcode.com/problems/triangle/solutions/7221386/)_

```java
import java.util.*;

public class Solution0120_Triangle {
    public int minimumTotal(List<List<Integer>> triangle) {
        int l = triangle.size();
        int[] dp = new int[l + 1];

        for (int row = l - 1; row > -1; --row) {
            for (int col = 0; col < row + 1; ++col) {
                dp[col] = triangle.get(row).get(col) + Math.min(dp[col], dp[col + 1]);
            }
        }

        return dp[0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0120_TriangleTest.java`](../../../../../../test/java/leetcode/dp/lc_0120_triangle/java/Solution0120_TriangleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
