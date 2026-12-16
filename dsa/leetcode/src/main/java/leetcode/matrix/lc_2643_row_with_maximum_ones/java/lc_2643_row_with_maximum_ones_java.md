<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2643 — Row With Maximum Ones

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2643** | 🟢 Easy | Array, Matrix | [`Solution2643_RowWithMaximumOnes.java`](./Solution2643_RowWithMaximumOnes.java) | [Open Problem](https://leetcode.com/problems/row-with-maximum-ones/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `m x n` binary matrix `mat`, find the **0-indexed** position of the row that contains the **maximum** count of **ones,** and the number of ones in that row.

In case there are multiple rows that have the maximum count of ones, the row with the **smallest row number** should be selected.

Return _an array containing the index of the row, and the number of ones in it._

**Example 1:**
    
    
    **Input:** mat = [[0,1],[1,0]]
    **Output:** [0,1]
    **Explanation:** Both rows have the same number of 1's. So we return the index of the smaller row, 0, and the maximum count of ones (1). So, the answer is [0,1]. 
    

**Example 2:**
    
    
    **Input:** mat = [[0,0,0],[0,1,1]]
    **Output:** [1,2]
    **Explanation:** The row indexed 1 has the maximum count of ones (2). So we return its index, 1, and the count. So, the answer is [1,2].
    

**Example 3:**
    
    
    **Input:** mat = [[0,0],[1,1],[0,0]]
    **Output:** [1,2]
    **Explanation:** The row indexed 1 has the maximum count of ones (2). So the answer is [1,2].
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 100`
  * `mat[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: leetcodedaybyday - Beats 100% C++ - 56.47% Python3 - 100% Java - 100% JS - 85.71% TS — [`Solution2643_RowWithMaximumOnes.java`](./Solution2643_RowWithMaximumOnes.java)

#### 📝 Explanation

**Intuition**

The task is to identify the row in a binary matrix (`mat`) that contains the maximum number of `1`s. If multiple rows have the same maximum count, we return the row with the smallest index.

**Approach**

- **Iterate over the rows** of the matrix.
- **Count the number of `1`s** in each row.
- Keep track of the **maximum count of `1`s** and the **index of the row** with the maximum count.
- After iterating over all rows, the result will be the row index and the count of `1`s in that row.

**Steps**

1. For each row, count how many `1`s are present.
2. If the count of `1`s in the current row is greater than the maximum found so far, update the result.
3. After processing all rows, return the row index and the count of `1`s in that row.

**Complexity**

- **Time complexity:** O(m * n), where `m` is the number of rows and `n` is the number of columns. We need to iterate over all elements in the matrix to count the number of `1`s in each row.
- **Space complexity:** O(1), since we are only using a constant amount of extra space for the result (`res`).

_Explanation source: [original post](https://leetcode.com/problems/row-with-maximum-ones/solutions/6554877/)_

```java
import java.util.*;

public class Solution2643_RowWithMaximumOnes {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int[] res = {0, 0};
        int row = mat.length;

        for (int i = 0; i < row; i++){
            int count = 0;
            for (int j = 0; j < mat[i].length; j++){
                count += mat[i][j];
            }
            if (count > res[1]){
                res[0] = i;
                res[1] = count;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2643_RowWithMaximumOnesTest.java`](../../../../../../test/java/leetcode/matrix/lc_2643_row_with_maximum_ones/java/Solution2643_RowWithMaximumOnesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
