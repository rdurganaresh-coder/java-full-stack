<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3402 — Minimum Operations to Make Columns Strictly Increasing

### *Matrices & Grids · Array, Greedy, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3402** | 🟢 Easy | Array, Greedy, Matrix | [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1.java`](./Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1.java) · [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2.java`](./Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2.java) · [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach3.java`](./Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a `m x n` matrix `grid` consisting of **non-negative** integers.

In one operation, you can increment the value of any `grid[i][j]` by 1.

Return the **minimum** number of operations needed to make all columns of `grid` **strictly increasing**.

**Example 1:**

**Input:** grid = [[3,2],[1,3],[3,4],[0,1]]

**Output:** 15

**Explanation:**

  * To make the `0^th` column strictly increasing, we can apply 3 operations on `grid[1][0]`, 2 operations on `grid[2][0]`, and 6 operations on `grid[3][0]`.
  * To make the `1^st` column strictly increasing, we can apply 4 operations on `grid[3][1]`.

![](./images/lc_3402_minimum_operations_to_make_columns_strictly_increasing_img1.png)

**Example 2:**

**Input:** grid = [[3,2,1],[2,1,0],[1,2,3]]

**Output:** 12

**Explanation:**

  * To make the `0^th` column strictly increasing, we can apply 2 operations on `grid[1][0]`, and 4 operations on `grid[2][0]`.
  * To make the `1^st` column strictly increasing, we can apply 2 operations on `grid[1][1]`, and 2 operations on `grid[2][1]`.
  * To make the `2^nd` column strictly increasing, we can apply 2 operations on `grid[1][2]`.

![](./images/lc_3402_minimum_operations_to_make_columns_strictly_increasing_img2.png)

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 50`
  * `0 <= grid[i][j] < 2500`

---

## ☕ Java Solutions

### 💡 Approach 1: 🪟[C++/Java/Python/JavaScript]✅| ⚡BEST SOLUTION 🗝️| BEATS 💯⌛ — [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1.java`](./Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1.java)

#### 📝 Explanation

**Intuition**

To make each column in the grid strictly increasing, we need to ensure that every element in a column is strictly greater than the one above it. If an element is not greater, we calculate the difference required to make it valid and increment the value. This ensures the column maintains the strictly increasing property with the minimum number of operations.

**Approach**

1. Initialize `operations` to 0 to store the total number of operations needed.
2. For each column in the grid:
   - Iterate through the rows starting from the second row (index 1).
   - For the current element, check if it is less than or equal to the element directly above it:
     - If true, calculate the difference needed to make it greater by at least 1.
     - Add the difference to `operations` and update the current element to the new value.
3. After processing all columns, return the total number of `operations`.

**Complexity**

- **Time Complexity**:
  \( O(m \times n) \), where \( m \) is the number of rows and \( n \) is the number of columns.
  We traverse all elements of the grid once.
- **Space Complexity**:
  \( O(1) \), as no additional space proportional to the input size is used.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/solutions/6274154/)_

```java
import java.util.*;

public class Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1 {
    public int minimumOperations(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int operations = 0;

        for (int col = 0; col < n; col++) {
            for (int row = 1; row < m; row++) {
                if (grid[row][col] <= grid[row - 1][col]) {
                    operations += grid[row - 1][col] - grid[row][col] + 1;
                    grid[row][col] = grid[row - 1][col] + 1;
                }
            }
        }
        return operations;
    }
}
```

### 💡 Approach 2: [Java/C++/Python] Straight Forward — [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2.java`](./Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2.java)

#### 📝 Explanation

**Explanation**

Compare `grid[i][j]` with `grid[i - 1][j] + 1`.
If `grid[i][j]` is smaller, add the gap to result `res`.
Return `res` in the end.

**Complexity**

Time `O(mn)`
Space `O(1)`
<br>

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/solutions/6199493/)_

```java
import java.util.*;

public class Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2 {
    public int minimumOperations(int[][] grid) {
            int res = 0;
            for (int j = 0; j < grid[0].length; ++j) {
                for (int i = 1; i < grid.length; ++i) {
                    if (grid[i][j] < grid[i - 1][j] + 1) {
                        res += grid[i - 1][j] + 1 - grid[i][j];
                        grid[i][j] = grid[i - 1][j] + 1;
                    }
                }
            }
            return res;
        }
}
```

### 💡 Approach 3: simple approach — [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach3.java`](./Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
**o(M*N)**

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/solutions/6199496/)_

```java
import java.util.*;

public class Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach3 {
    public int minimumOperations(int[][] grid) {
        int result = 0;
        for (int i = 1; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] <= grid[i - 1][j]) {
                    int value = grid[i - 1][j] - grid[i][j] + 1;
                    result += value;
                    grid[i][j] += value;
                }
            }
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3402_minimum_operations_to_make_columns_strictly_increasing/java/Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1Test.java)
- [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3402_minimum_operations_to_make_columns_strictly_increasing/java/Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2Test.java)
- [`Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3402_minimum_operations_to_make_columns_strictly_increasing/java/Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
