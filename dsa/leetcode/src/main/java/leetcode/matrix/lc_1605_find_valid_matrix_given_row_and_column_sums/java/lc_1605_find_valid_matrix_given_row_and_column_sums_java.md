<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1605 — Find Valid Matrix Given Row and Column Sums

### *Matrices & Grids · Array, Greedy, Matrix, Flow Network*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1605** | 🟡 Medium | Array, Greedy, Matrix, Flow Network | [`Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach1.java`](./Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach1.java) · [`Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach2.java`](./Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach2.java) · [`Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach3.java`](./Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-valid-matrix-given-row-and-column-sums/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two arrays `rowSum` and `colSum` of non-negative integers where `rowSum[i]` is the sum of the elements in the `i^th` row and `colSum[j]` is the sum of the elements of the `j^th` column of a 2D matrix. In other words, you do not know the elements of the matrix, but you do know the sums of each row and column.

Find any matrix of **non-negative** integers of size `rowSum.length x colSum.length` that satisfies the `rowSum` and `colSum` requirements.

Return _a 2D array representing**any** matrix that fulfills the requirements_. It's guaranteed that **at least one** matrix that fulfills the requirements exists.

**Example 1:**
    
    
    **Input:** rowSum = [3,8], colSum = [4,7]
    **Output:** [[3,0],
             [1,7]]
    **Explanation:** 
    0^th row: 3 + 0 = 3 == rowSum[0]
    1^st row: 1 + 7 = 8 == rowSum[1]
    0^th column: 3 + 1 = 4 == colSum[0]
    1^st column: 0 + 7 = 7 == colSum[1]
    The row and column sums match, and all matrix elements are non-negative.
    Another possible matrix is: [[1,2],
                                 [3,5]]
    

**Example 2:**
    
    
    **Input:** rowSum = [5,7,10], colSum = [8,6,8]
    **Output:** [[0,5,0],
             [6,1,0],
             [2,0,8]]
    

**Constraints:**

  * `1 <= rowSum.length, colSum.length <= 500`
  * `0 <= rowSum[i], colSum[i] <= 10^8`
  * `sum(rowSum) == sum(colSum)`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach1.java`](./Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<blockquote>
        <p>
            <b>
                You define beauty yourself, society doesn\u2019t define your beauty.
            </b>
        </p>
        <p>
            --- Lady Gaga ---
        </p>
</blockquote>

**\uD83D\uDC51Problem Explanation and Understanding**

**\uD83C\uDFAF Problem Description**

You are given two arrays - `rowSum` and `colSum`. You need to find any valid matrix that satisfy the sum condition.

**\uD83D\uDCE5\u2935\uFE0F Input**

- Integer array `rowSum`
- Integer array `colSum`

**\uD83D\uDCE4\u2934\uFE0F Output**

Any possible matrix that satisfy conditions

---

**1\uFE0F\u20E3\uD83C\uDFC6 Approach: Greedy With 2 Pointers**

**\uD83E\uDD14 Intuition**

For today\'s problem it\'s hard to explain something in plain text, so I\'ve prepared images with explanations for you. But before this - don\'t look at that stupid examples in description, they\'re just distract you, it\'s common for such problem where you need to find one valid answer among several to put some nonsense as example trying to confuse solvers. In fact, problem is much easier, so let\'s look at the pictures and then I\'ll do some more explanations about why this works

First of all, about why this will work for any `n` and `m` - when you came to the last cell you know for sure that you eliminated `cols - 1` columns and `rows - 1` rows, but you came either from top or left, so you\'ve visited either row or column for the FIRST time, what about the sum you left in the other candidate? It\'s accumulated from `cols - 1` columns and `rows - 1` rows. If you came from left then last column was untouched so far and because you visited all columns you\'ve already column sum among all columns `column_sum - this_last_element` and row sum `row_sum - this_last_element`, but you know for sure that `column_sum = row_sum`, from this you can say that if you fill matrix with this method you always end up with the state where last element is defined by equality.

Secondly, you always will create valid result and fill every row and column because the condition for loop is `column is in bounds OR row is in bounds`, so this is possible that you will first go all way to right and only then to the bottom (I think so). Also, there might be a case where, for example, initially `C1 == R1` - then you want to move your pointer not one column or one row but BOTH of them.

This concludes my explanation, hope this makes sense for you - if not feel free to ask any question in comments

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Determine the number of rows (`rows`) from the length of `rowSum`.
- Determine the number of columns (`cols`) from the length of `colSum`.
- Initialize `cur_row` and `cur_col` to track current row and column indices.
- Create a result matrix `res` with dimensions `rows` x `cols`, filled with zeros.
- Use a `while` loop to iterate until all rows and columns of `res` are satisfied:
  - If `cur_row` exceeds `rows`, assign remaining column sums to column in the last row and move to the next column.
  - If `cur_col` exceeds `cols`, assign remaining row sums to this row in the last column and move to the next row.
  - Otherwise, calculate the value to put in the current cell as the minimum of `rowSum[cur_row]` and `colSum[cur_col]`.
  - Subtract this value from the corresponding elements in `rowSum` and `colSum`.
  - Assign the value to the current cell in `res`.
  - Move to the next row if the current row sum is zero.
  - Move to the next column if the current column sum is zero.
- Return the constructed matrix `res`.

**\uD83D\uDCD2 Complexity Analysis**

- \u23F0 Time complexity: O(n + m), since we loop `n + m` times to fill matrix (you also can consider `n * m` because of creating `res` but that doesn\'t make sense because there no way to not construct matrix to return the matrix)
- \uD83E\uDDFA Space complexity: O(1), since no extra space (beside `res`) is used

**\uD83D\uDCBB Code**

**\uD83D\uDCA1\uD83D\uDCA1\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning!\uD83D\uDCDA**

**Please consider *upvote*\u2B06\uFE0F\u2B06\uFE0F\u2B06\uFE0F because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/find-valid-matrix-given-row-and-column-sums/solutions/5504139/)_

```java
import java.util.*;

public class Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach1 {

    public int[][] restoreMatrix(int[] rowSum, int[] colSum) {
        int N = rowSum.length;
        int M = colSum.length;

        int[] currRowSum = new int[N];
        int[] currColSum = new int[M];

        int[][] origMatrix = new int[N][M];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                origMatrix[i][j] = Math.min(
                    rowSum[i] - currRowSum[i],
                    colSum[j] - currColSum[j]
                );

                currRowSum[i] += origMatrix[i][j];
                currColSum[j] += origMatrix[i][j];
            }
        }
        return origMatrix;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach2.java`](./Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach2.java)

```java
import java.util.*;

public class Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach2 {

    public int[][] restoreMatrix(int[] rowSum, int[] colSum) {
        int N = rowSum.length;
        int M = colSum.length;

        int[][] origMatrix = new int[N][M];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                origMatrix[i][j] = Math.min(rowSum[i], colSum[j]);

                rowSum[i] -= origMatrix[i][j];
                colSum[j] -= origMatrix[i][j];
            }
        }

        return origMatrix;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach3.java`](./Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach3.java)

```java
import java.util.*;

public class Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach3 {

    public int[][] restoreMatrix(int[] rowSum, int[] colSum) {
        int N = rowSum.length;
        int M = colSum.length;

        int[][] origMatrix = new int[N][M];
        int i = 0, j = 0;

        while (i < N && j < M) {
            origMatrix[i][j] = Math.min(rowSum[i], colSum[j]);

            rowSum[i] -= origMatrix[i][j];
            colSum[j] -= origMatrix[i][j];

            if (rowSum[i] == 0) {
                i++;
            } else {
                j++;
            }
        }

        return origMatrix;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1605_find_valid_matrix_given_row_and_column_sums/java/Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach1Test.java)
- [`Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1605_find_valid_matrix_given_row_and_column_sums/java/Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach2Test.java)
- [`Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1605_find_valid_matrix_given_row_and_column_sums/java/Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
