<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3148 — Maximum Difference Score in a Grid

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3148** | 🟡 Medium | Array, Dynamic Programming, Matrix | [`Solution3148_MaximumDifferenceScoreInAGrid.java`](./Solution3148_MaximumDifferenceScoreInAGrid.java) | [Open Problem](https://leetcode.com/problems/maximum-difference-score-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` matrix `grid` consisting of **positive** integers. You can move from a cell in the matrix to **any** other cell that is either to the bottom or to the right (not necessarily adjacent). The score of a move from a cell with the value `c1` to a cell with the value `c2` is `c2 - c1`.

You can start at **any** cell, and you have to make **at least** one move.

Return the **maximum** total score you can achieve.

**Example 1:**

![](./images/lc_3148_maximum_difference_score_in_a_grid_img1.png)

**Input:** grid = [[9,5,7,3],[8,9,6,1],[6,7,14,3],[2,5,3,1]]

**Output:** 9

**Explanation:** We start at the cell `(0, 1)`, and we perform the following moves:  
\- Move from the cell `(0, 1)` to `(2, 1)` with a score of `7 - 5 = 2`.  
\- Move from the cell `(2, 1)` to `(2, 2)` with a score of `14 - 7 = 7`.  
The total score is `2 + 7 = 9`.

**Example 2:**

![](./images/lc_3148_maximum_difference_score_in_a_grid_img2.png)

**Input:** grid = [[4,3,2],[3,2,1]]

**Output:** -1

**Explanation:** We start at the cell `(0, 0)`, and we perform one move: `(0, 0)` to `(0, 1)`. The score is `3 - 4 = -1`.

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `2 <= m, n <= 1000`
  * `4 <= m * n <= 10^5`
  * `1 <= grid[i][j] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3148_MaximumDifferenceScoreInAGrid.java`](./Solution3148_MaximumDifferenceScoreInAGrid.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Move from `c1` to `ck` with path `c1,c2,..,ck`,
`res = (c2 - c1) + (c3 - c2) + .... = ck - c1`
<br>

**Explanation**

To calculate the best score ending at a cell `ck`,
just need to find out the minimum `c1` on its top left area.

To do this, we can define `dp[i][j]` as the minimum in `A[i][j]` and its top-left.
`dp[i][j] = min(A[i][j], dp[i-1][j], dp[i][j-1]))`

Instead of create an array for DP,
we can also do it in-palce of `A`,
to same some codes and spaces.
<br>

**Complexity**

Time `O(mn)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

<br>

**More DP problems**

Here is small DP problem list.
Good luck and have fun.
- 3148. [Maximum Difference Score in a Grid](https://leetcode.com/problems/maximum-difference-score-in-a-grid/discuss/5145704/JavaC%2B%2BPython-Minimum-on-Top-Left)
- 3147. [Taking Maximum Energy From the Mystic Dungeon](https://leetcode.com/problems/taking-maximum-energy-from-the-mystic-dungeon/discuss/5145723/JavaC%2B%2BPython-DP)
- 2920. [Maximum Points After Collecting Coins From All Nodes](https://leetcode.com/problems/maximum-points-after-collecting-coins-from-all-nodes/discuss/4220643/JavaC%2B%2BPython-DP)
- 2919. [Minimum Increment Operations to Make Array Beautiful](https://leetcode.com/problems/minimum-increment-operations-to-make-array-beautiful/discuss/4220717/JavaC%2B%2BPython-Easy-and-Concise-DP-O(1)-Space)
- 2896. [Apply Operations to Make Two Strings Equal](https://leetcode.com/problems/apply-operations-to-make-two-strings-equal/discuss/4144041/JavaC%2B%2BPython-DP-One-Pass-O(1)-Space)
- 2830. [Maximize the Profit as the Salesman](https://leetcode.com/problems/maximize-the-profit-as-the-salesman/discuss/3934188/JavaC%2B%2BPython-DP)
- 2008. [Maximum Earnings From Taxi](https://leetcode.com/problems/maximum-earnings-from-taxi/discuss/1470941/JavaC%2B%2BPython-DP-solution)
- 1751. [Maximum Number of Events That Can Be Attended II](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended-ii/discuss/1052581/Python-DP)
- 1235. [Maximum Profit in Job Scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/discuss/409009/Python-DP-Solution)

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-score-in-a-grid/solutions/5145704/)_

```java
import java.util.*;

public class Solution3148_MaximumDifferenceScoreInAGrid {
    public int maxScore(List<List<Integer>> grid) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3148_MaximumDifferenceScoreInAGridTest.java`](../../../../../../test/java/leetcode/dp/lc_3148_maximum_difference_score_in_a_grid/java/Solution3148_MaximumDifferenceScoreInAGridTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
