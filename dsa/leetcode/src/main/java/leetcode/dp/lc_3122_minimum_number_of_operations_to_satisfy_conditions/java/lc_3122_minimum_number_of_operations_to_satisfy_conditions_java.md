<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3122 — Minimum Number of Operations to Satisfy Conditions

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3122** | 🟡 Medium | Array, Dynamic Programming, Matrix | [`Solution3122_MinimumNumberOfOperationsToSatisfyConditions.java`](./Solution3122_MinimumNumberOfOperationsToSatisfyConditions.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-satisfy-conditions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D matrix `grid` of size `m x n`. In one **operation** , you can change the value of **any** cell to **any** non-negative number. You need to perform some **operations** such that each cell `grid[i][j]` is:

  * Equal to the cell below it, i.e. `grid[i][j] == grid[i + 1][j]` (if it exists).
  * Different from the cell to its right, i.e. `grid[i][j] != grid[i][j + 1]` (if it exists).



Return the **minimum** number of operations needed.

**Example 1:**

**Input:** grid = [[1,0,2],[1,0,2]]

**Output:** 0

**Explanation:**

**![](./images/lc_3122_minimum_number_of_operations_to_satisfy_conditions_img1.png)**

All the cells in the matrix already satisfy the properties.

**Example 2:**

**Input:** grid = [[1,1,1],[0,0,0]]

**Output:** 3

**Explanation:**

**![](./images/lc_3122_minimum_number_of_operations_to_satisfy_conditions_img2.png)**

The matrix becomes `[[1,0,1],[1,0,1]]` which satisfies the properties, by doing these 3 operations:

  * Change `grid[1][0]` to 1.
  * Change `grid[0][1]` to 0.
  * Change `grid[1][2]` to 1.



**Example 3:**

**Input:** grid = [[1],[2],[3]]

**Output:** 2

**Explanation:**

![](./images/lc_3122_minimum_number_of_operations_to_satisfy_conditions_img3.png)

There is a single column. We can change the value to 1 in each cell using 2 operations.

**Constraints:**

  * `1 <= n, m <= 1000`
  * `0 <= grid[i][j] <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3122_MinimumNumberOfOperationsToSatisfyConditions.java`](./Solution3122_MinimumNumberOfOperationsToSatisfyConditions.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition -**

The problem is a classic dynamic programming problem where we are trying to minimize the operations required to transform the grid into a lexicographically smallest grid. The intuition behind the solution is to calculate the number of operations required to change each column to each possible value and then use dynamic programming to find the minimum total operations.

**Approach -**

1. **Preprocessing**: First, we calculate the `count` array where `count[column][value]` is the number of operations required to change column `column` to value `value`. This is done by counting the number of elements in column `column` that are not equal to `value`.

2. **Dynamic Programming**: We use a bottom-up dynamic programming approach to find the minimum operations required to transform the grid. We define `dp[column][value]` as the minimum operations required to transform the first `column` columns of the grid, where the `column`-th column is changed to value `value`. The transition function is `dp[column][value] = min(dp[column][value], count[column][value] + dp[column+1][i])` for all `i` not equal to `value`. This means that we try all possible values for the next column and add the operations required to change the current column to `value`.

3. **Result**: The minimum operations required to transform the grid is `min(dp[0])`, which is the minimum operations required to transform the first column to any value.

**Complexity -**

- **Time complexity**: The time complexity is $$O(n*m*10)$$, where `n` is the number of rows in the grid and `m` is the number of columns in the grid. This is because we need to iterate over all rows and columns to calculate the `count` array, and then we need to iterate over all columns and all possible values to calculate the `dp` array.

- **Space complexity**: The space complexity is $$O(m*10)$$, which is the space required to store the `dp` and `count` arrays.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-satisfy-conditions/solutions/5052842/)_

```java
import java.util.*;

public class Solution3122_MinimumNumberOfOperationsToSatisfyConditions {
    public int minimumOperations(int[][] grid) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3122_MinimumNumberOfOperationsToSatisfyConditionsTest.java`](../../../../../../test/java/leetcode/dp/lc_3122_minimum_number_of_operations_to_satisfy_conditions/java/Solution3122_MinimumNumberOfOperationsToSatisfyConditionsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
