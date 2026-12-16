<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1937 — Maximum Number of Points with Cost

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1937** | 🟡 Medium | Array, Dynamic Programming, Matrix | [`Solution1937_MaximumNumberOfPointsWithCost_Approach1.java`](./Solution1937_MaximumNumberOfPointsWithCost_Approach1.java) · [`Solution1937_MaximumNumberOfPointsWithCost_Approach2.java`](./Solution1937_MaximumNumberOfPointsWithCost_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-points-with-cost/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer matrix `points` (**0-indexed**). Starting with `0` points, you want to **maximize** the number of points you can get from the matrix.

To gain points, you must pick one cell in **each row**. Picking the cell at coordinates `(r, c)` will **add** `points[r][c]` to your score.

However, you will lose points if you pick a cell too far from the cell that you picked in the previous row. For every two adjacent rows `r` and `r + 1` (where `0 <= r < m - 1`), picking cells at coordinates `(r, c_1)` and `(r + 1, c_2)` will **subtract** `abs(c_1 - c_2)` from your score.

Return _the**maximum** number of points you can achieve_.

`abs(x)` is defined as:

  * `x` for `x >= 0`.
  * `-x` for `x < 0`.



**Example 1:******

![](./images/lc_1937_maximum_number_of_points_with_cost_img1.png)
    
    
    **Input:** points = [[1,2,3],[1,5,1],[3,1,1]]
    **Output:** 9
    **Explanation:**
    The blue cells denote the optimal cells to pick, which have coordinates (0, 2), (1, 1), and (2, 0).
    You add 3 + 5 + 3 = 11 to your score.
    However, you must subtract abs(2 - 1) + abs(1 - 0) = 2 from your score.
    Your final score is 11 - 2 = 9.
    

**Example 2:**

![](./images/lc_1937_maximum_number_of_points_with_cost_img2.png)
    
    
    **Input:** points = [[1,5],[2,3],[4,2]]
    **Output:** 11
    **Explanation:**
    The blue cells denote the optimal cells to pick, which have coordinates (0, 1), (1, 1), and (2, 0).
    You add 5 + 3 + 4 = 12 to your score.
    However, you must subtract abs(1 - 1) + abs(1 - 0) = 1 from your score.
    Your final score is 12 - 1 = 11.
    

**Constraints:**

  * `m == points.length`
  * `n == points[r].length`
  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 10^5`
  * `0 <= points[r][c] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1937_MaximumNumberOfPointsWithCost_Approach1.java`](./Solution1937_MaximumNumberOfPointsWithCost_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

This is similar to [931. Minimum Falling Path Sum](https://leetcode.com/problems/minimum-falling-path-sum/).

The difference is that, instead of checking 3 items above (\u2B06, \u2196 and \u2197), we need to check the entire row. If we do just that, the complexity will be O(m * n * n) and we will get TLE.

> Also note that the path sum can overflow, so we cannot use the input grid directly.

To make it efficient, we first go left-to-right, and track the running maximum value (`run_max`). For each step, we decrement it to account for the distance, and compare with the value right above. Then, we do the same right-to-left, and add the maximum of two running values to each cell.

**C++**

**Java**

**Complexity Analysis**
- Time: O(m * n)
- Memory: O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-points-with-cost/solutions/1344893/)_

```java
import java.util.*;

public class Solution1937_MaximumNumberOfPointsWithCost_Approach1 {

    public long maxPoints(int[][] points) {
        int rows = points.length, cols = points[0].length;
        long[] previousRow = new long[cols];

        // Initialize the first row
        for (int col = 0; col < cols; ++col) {
            previousRow[col] = points[0][col];
        }

        // Process each row
        for (int row = 0; row < rows - 1; ++row) {
            long[] leftMax = new long[cols];
            long[] rightMax = new long[cols];
            long[] currentRow = new long[cols];

            // Calculate left-to-right maximum
            leftMax[0] = previousRow[0];
            for (int col = 1; col < cols; ++col) {
                leftMax[col] = Math.max(leftMax[col - 1] - 1, previousRow[col]);
            }

            // Calculate right-to-left maximum
            rightMax[cols - 1] = previousRow[cols - 1];
            for (int col = cols - 2; col >= 0; --col) {
                rightMax[col] = Math.max(
                    rightMax[col + 1] - 1,
                    previousRow[col]
                );
            }

            // Calculate the current row's maximum points
            for (int col = 0; col < cols; ++col) {
                currentRow[col] = points[row + 1][col] +
                Math.max(leftMax[col], rightMax[col]);
            }

            // Update previousRow for the next iteration
            previousRow = currentRow;
        }

        // Find the maximum value in the last processed row
        long maxPoints = 0;
        for (int col = 0; col < cols; ++col) {
            maxPoints = Math.max(maxPoints, previousRow[col]);
        }

        return maxPoints;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1937_MaximumNumberOfPointsWithCost_Approach2.java`](./Solution1937_MaximumNumberOfPointsWithCost_Approach2.java)

```java
import java.util.*;

public class Solution1937_MaximumNumberOfPointsWithCost_Approach2 {

    public long maxPoints(int[][] points) {
        int cols = points[0].length;
        long[] previousRow = new long[cols];

        for (int[] row : points) {
            // runningMax holds the maximum value generated in the previous iteration of each loop
            long runningMax = 0;

            // Left to right pass
            for (int col = 0; col < cols; ++col) {
                runningMax = Math.max(runningMax - 1, previousRow[col]);
                previousRow[col] = runningMax;
            }

            runningMax = 0;
            // Right to left pass
            for (int col = cols - 1; col >= 0; --col) {
                runningMax = Math.max(runningMax - 1, previousRow[col]);
                previousRow[col] = Math.max(previousRow[col], runningMax) +
                row[col];
            }
        }

        // Find maximum points in the last row
        long maxPoints = 0;
        for (int col = 0; col < cols; ++col) {
            maxPoints = Math.max(maxPoints, previousRow[col]);
        }

        return maxPoints;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1937_MaximumNumberOfPointsWithCost_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1937_maximum_number_of_points_with_cost/java/Solution1937_MaximumNumberOfPointsWithCost_Approach1Test.java)
- [`Solution1937_MaximumNumberOfPointsWithCost_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1937_maximum_number_of_points_with_cost/java/Solution1937_MaximumNumberOfPointsWithCost_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
