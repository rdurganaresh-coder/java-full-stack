<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2500 — Delete Greatest Value in Each Row

### *Heaps & Priority Queues · Array, Sorting, Heap (Priority Queue), Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2500** | 🟢 Easy | Array, Sorting, Heap (Priority Queue), Matrix, Simulation | [`Solution2500_DeleteGreatestValueInEachRow.java`](./Solution2500_DeleteGreatestValueInEachRow.java) | [Open Problem](https://leetcode.com/problems/delete-greatest-value-in-each-row/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` matrix `grid` consisting of positive integers.

Perform the following operation until `grid` becomes empty:

  * Delete the element with the greatest value from each row. If multiple such elements exist, delete any of them.
  * Add the maximum of deleted elements to the answer.



**Note** that the number of columns decreases by one after each operation.

Return _the answer after performing the operations described above_.

**Example 1:**

![](./images/lc_2500_delete_greatest_value_in_each_row_img1.jpg)
    
    
    **Input:** grid = [[1,2,4],[3,3,1]]
    **Output:** 8
    **Explanation:** The diagram above shows the removed values in each step.
    - In the first operation, we remove 4 from the first row and 3 from the second row (notice that, there are two cells with value 3 and we can remove any of them). We add 4 to the answer.
    - In the second operation, we remove 2 from the first row and 3 from the second row. We add 3 to the answer.
    - In the third operation, we remove 1 from the first row and 1 from the second row. We add 1 to the answer.
    The final answer = 4 + 3 + 1 = 8.
    

**Example 2:**

![](./images/lc_2500_delete_greatest_value_in_each_row_img2.jpg)
    
    
    **Input:** grid = [[10]]
    **Output:** 10
    **Explanation:** The diagram above shows the removed values in each step.
    - In the first operation, we remove 10 from the first row. We add 10 to the answer.
    The final answer = 10.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 50`
  * `1 <= grid[i][j] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution2500_DeleteGreatestValueInEachRow.java`](./Solution2500_DeleteGreatestValueInEachRow.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**Explanation:**

The code simulates the process of deleting the greatest value from each row in a grid multiple times. In each "round," we delete the largest number from each row, and we take the *maximum* of all the numbers that were deleted.  We then add this maximum to a running sum.

To efficiently simulate this, the code *first* sorts each row of the grid.  Then, by iterating through the *columns*, it effectively finds the maximum value that *would have been deleted* in each round.

**Example Iteration (using `grid = [[1,2,4],[3,3,1]]`):**

| Iteration (Column) | Grid (After Row Sort) | maxVal (in column) | sum | Explanation                                                                                     |
|----------------------|-----------------------|----------------------|-----|-------------------------------------------------------------------------------------------------|
| j = 0                | `[[1,2,4],[1,3,3]]`   | 1                    | 1   | `maxVal` becomes the maximum of the first column (1 and 1). `sum` becomes 1.                       |
| j = 1                | `[[1,2,4],[1,3,3]]`   | 3                    | 4   | `maxVal` becomes the maximum of the second column (2 and 3). `sum` becomes 1 + 3 = 4.                  |
| j = 2                | `[[1,2,4],[1,3,3]]`   | 4                    | 8   | `maxVal` becomes the maximum of the third column (4 and 3). `sum` becomes 4 + 4 = 8.              |

**Time and Space Complexity:**

*   **Time Complexity:** O(m * n * log n), where 'm' is the number of rows and 'n' is the number of columns. This is because sorting each row takes O(n log n) time, and we perform this operation 'm' times.  The subsequent column iteration takes O(m * n) time, but this is dominated by the sorting.
*   **Space Complexity:** O(1).  The sorting is done in-place (modifying the original array), so we don't use any significant extra space.

**Architecture / Sequence of Operations:**

1.  **Input:** The function receives a 2D integer array `grid`.
2.  **Initialization:**  It initializes variables `m` (number of rows), `n` (number of columns), and `sum` (to store the accumulated maximums).
3.  **Row Sorting:**  It sorts each row of the `grid` in ascending order using `Arrays.sort()`.
4.  **Column Iteration:**  It iterates through each column of the sorted `grid`.
5.  **Maximum Calculation:** For each column, it finds the maximum value in that column.
6.  **Sum Accumulation:**  It adds the maximum value found in the column to the `sum`.
7.  **Return Value:** Finally, it returns the accumulated `sum`.

_Explanation source: [original post](https://leetcode.com/problems/delete-greatest-value-in-each-row/solutions/6775736/)_

```java
import java.util.*;

import java.util.Arrays; // Import the Arrays class to use sorting functions

public class Solution2500_DeleteGreatestValueInEachRow {
    public int deleteGreatestValue(int[][] grid) {
        // 'grid' is the 2D array (matrix) of numbers we're working with.

        int m = grid.length;       // 'm' stores the number of rows in the grid.
        int n = grid[0].length;    // 'n' stores the number of columns in the grid (assuming all rows have the same length).
        int sum = 0;                // 'sum' will accumulate the maximum values we find in each column.  We start it at zero.

        // First, we sort each row of the grid in ascending order. 🚀
        // This makes it easy to find the "deleted" greatest value in each round.
        for (int[] row : grid) {
            Arrays.sort(row); // Sorts the current row in ascending order.
        }

        // Now, we iterate through each column of the sorted grid. 🏢
        for (int j = 0; j < n; j++) {
            int maxVal = 0; // 'maxVal' will store the maximum value found in the current column.

            // For each column, we iterate through each row to find the maximum value. 🔎
            for (int i = 0; i < m; i++) {
                maxVal = Math.max(maxVal, grid[i][j]); // Update maxVal if the current element is larger.
            }

            sum += maxVal; // Add the maximum value of the current column to the total sum. ➕
        }

        return sum; // Return the final sum of all the maximum values. 🎉
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2500_DeleteGreatestValueInEachRowTest.java`](../../../../../../test/java/leetcode/heaps/lc_2500_delete_greatest_value_in_each_row/java/Solution2500_DeleteGreatestValueInEachRowTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
