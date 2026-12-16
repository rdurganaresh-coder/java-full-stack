<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3257 — Maximum Value Sum by Placing Three Rooks II

### *Dynamic Programming · Array, Dynamic Programming, Matrix, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3257** | 🔴 Hard | Array, Dynamic Programming, Matrix, Enumeration | [`Solution3257_MaximumValueSumByPlacingThreeRooksIi.java`](./Solution3257_MaximumValueSumByPlacingThreeRooksIi.java) | [Open Problem](https://leetcode.com/problems/maximum-value-sum-by-placing-three-rooks-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a `m x n` 2D array `board` representing a chessboard, where `board[i][j]` represents the **value** of the cell `(i, j)`.

Rooks in the **same** row or column **attack** each other. You need to place _three_ rooks on the chessboard such that the rooks **do not** **attack** each other.

Return the **maximum** sum of the cell **values** on which the rooks are placed.

**Example 1:**

**Input:** board = [[-3,1,1,1],[-3,1,-3,1],[-3,2,1,1]]

**Output:** 4

**Explanation:**

![](./images/lc_3257_maximum_value_sum_by_placing_three_rooks_ii_img1.png)

We can place the rooks in the cells `(0, 2)`, `(1, 3)`, and `(2, 1)` for a sum of `1 + 1 + 2 = 4`.

**Example 2:**

**Input:** board = [[1,2,3],[4,5,6],[7,8,9]]

**Output:** 15

**Explanation:**

We can place the rooks in the cells `(0, 0)`, `(1, 1)`, and `(2, 2)` for a sum of `1 + 5 + 9 = 15`.

**Example 3:**

**Input:** board = [[1,1,1],[1,1,1],[1,1,1]]

**Output:** 3

**Explanation:**

We can place the rooks in the cells `(0, 2)`, `(1, 1)`, and `(2, 0)` for a sum of `1 + 1 + 1 = 3`.

**Constraints:**

  * `3 <= m == board.length <= 500`
  * `3 <= n == board[i].length <= 500`
  * `-10^9 <= board[i][j] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Best Solution  — [`Solution3257_MaximumValueSumByPlacingThreeRooksIi.java`](./Solution3257_MaximumValueSumByPlacingThreeRooksIi.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

The goal is to maximize the sum of values selected from a 2D board while ensuring that no two selected cells are in the same row or column. The challenge is efficiently selecting the best candidates while maintaining this constraint.

**Approach**

<!-- Describe your approach to solving the problem. -->

1. Extract Top Values from Each Row

- Iterate through each row and use a min-heap (PriorityQueue) to maintain the top 3 highest values.
- Once we have processed a row, extract the top 3 values and store them in a list.
2. Sort Extracted Values

- After processing all rows, we sort the collected values in descending order to prioritize larger values.
3. Filter Based on Column Constraints

- Use a HashMap to track how many times a column has been used.
- Only allow a maximum of 3 values from any single column.
3. Find the Maximum Sum of 3 Non-Conflicting Cells

- Iterate through all possible combinations of 3 cells.
- Ensure that no two cells share the same row or column.
- Track the maximum valid sum.
**Complexity**

- Time complexity:O(m.n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(m+n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-sum-by-placing-three-rooks-ii/solutions/6422389/)_

```java
import java.util.*;

public class Solution3257_MaximumValueSumByPlacingThreeRooksIi {
    class Cell {
        int i;
        int j;
        int val;
    public Cell(int i, int j, int val) {
        this.i = i;
        this.j = j;
        this.val = val;
    }
        }
    public long maximumValueSum(int[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        List<Cell> cellList = new ArrayList<>();
            for (int i = 0; i < rows; i++) {
                PriorityQueue<Cell> minHeap = new PriorityQueue<>((a, b) -> a.val - b.val);
                for (int j = 0; j < cols; j++) {
                    minHeap.offer(new Cell(i, j, board[i][j]));
                    if (minHeap.size() > 3) {
                        minHeap.poll();
                    }
                }
                while (!minHeap.isEmpty()) {
                    cellList.add(minHeap.poll());
                }
            }
        Collections.sort(cellList, (a, b) -> b.val - a.val);
        List<Cell> filteredList = new ArrayList<>();
        Map<Integer, Integer> columnCount = new HashMap<>();
        for (Cell cell : cellList) {
            int j = cell.j;
            if (columnCount.getOrDefault(j, 0) < 3) {
                filteredList.add(cell);
                columnCount.put(j, columnCount.getOrDefault(j, 0) + 1);
            }
        }
        long ans = Long.MIN_VALUE;
        for (int i = 0; i < Math.min(filteredList.size(), 15); i++) {
            for (int j = i+1; j < Math.min(filteredList.size(), 15); j++) {
                for (int k = j+1; k < Math.min(filteredList.size(), 15); k++) {
                    Cell cellI = filteredList.get(i);
                    Cell cellJ = filteredList.get(j);
                    Cell cellK = filteredList.get(k);
                    if (cellI.i == cellJ.i || cellI.i == cellK.i || cellJ.i == cellK.i ||
                        cellI.j == cellJ.j || cellI.j == cellK.j || cellJ.j == cellK.j) {
                        continue;
                    }
                    ans = Math.max(ans, 0L + cellI.val + cellJ.val + cellK.val);
                }
            }
        }
    return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3257_MaximumValueSumByPlacingThreeRooksIiTest.java`](../../../../../../test/java/leetcode/dp/lc_3257_maximum_value_sum_by_placing_three_rooks_ii/java/Solution3257_MaximumValueSumByPlacingThreeRooksIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
