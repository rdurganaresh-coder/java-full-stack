<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1074 — Number of Submatrices That Sum to Target

### *Matrices & Grids · Array, Hash Table, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1074** | 🔴 Hard | Array, Hash Table, Matrix, Prefix Sum | [`Solution1074_NumberOfSubmatricesThatSumToTarget.java`](./Solution1074_NumberOfSubmatricesThatSumToTarget.java) | [Open Problem](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `matrix` and a `target`, return the number of non-empty submatrices that sum to target.

A submatrix `x1, y1, x2, y2` is the set of all cells `matrix[x][y]` with `x1 <= x <= x2` and `y1 <= y <= y2`.

Two submatrices `(x1, y1, x2, y2)` and `(x1', y1', x2', y2')` are different if they have some coordinate that is different: for example, if `x1 != x1'`.

**Example 1:**

![](./images/lc_1074_number_of_submatrices_that_sum_to_target_img1.jpg)
    
    
    **Input:** matrix = [[0,1,0],[1,1,1],[0,1,0]], target = 0
    **Output:** 4
    **Explanation:** The four 1x1 submatrices that only contain 0.
    

**Example 2:**
    
    
    **Input:** matrix = [[1,-1],[-1,1]], target = 0
    **Output:** 5
    **Explanation:** The two 1x2 submatrices, plus the two 2x1 submatrices, plus the 2x2 submatrix.
    

**Example 3:**
    
    
    **Input:** matrix = [[904]], target = 0
    **Output:** 0
    

**Constraints:**

  * `1 <= matrix.length <= 100`
  * `1 <= matrix[0].length <= 100`
  * `-1000 <= matrix[i][j] <= 1000`
  * `-10^8 <= target <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1074_NumberOfSubmatricesThatSumToTarget.java`](./Solution1074_NumberOfSubmatricesThatSumToTarget.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Before this problem**

>https://leetcode.com/problems/subarray-sum-equals-k/
>https://leetcode.com/problems/subarray-sum-equals-k/discuss/803317/Java-Solution-with-Detailed-Explanation
**Thinkings**

1.  For a matrix, what is the prefix sum ?

\t   sum[x] [y] is the sum of submatrix

\t   (The upper left corner is matrix[0] [0], the lower right corner is matrix[x] [y])

\t

2. How to calculate the sum of all submatrices ***whose upper left corners are matrix[0] [0]*** \uFF1F

   Step 1. Calculate the prefix sum of each line.

\t

\t

   Step 2. Using the prefix sum of each line to calculate the sum of submatrix.

   So, to caculate any sum of submatrices ***whose upper left corner are matrix[0] [0].***

3. How to find all submatrices ?

   1. Any submatrix needs any two rows and any two columns to form, that is to say, four variables and four nested loops are required.

   2. Convert 2D to 1D

      Step 1 : Use the ***prefix sum of each row*** to calculate the matrix sum between the "start" column and "end" column.

      Step 2 : Rotate it 90 degrees to the left, ***it can be regarded as a one-dimensional array.***

\t\t

      Then the problem is transformed into how many sub-arrays whose sum == target ?

      ***It\'s the same with >https://leetcode.com/problems/subarray-sum-equals-k/***

      Step 3 : In the same way, we can use hashmap to optimize the double nested loop for any two lines, and only need one loop

**Update**

For the commet from jun.
1. What\'s the meaning of this sentence ?
+ "Any submatrix needs any two rows and any two columns to form, that is to say, four variables and four nested loops are required."

\teg. |0| is the submatrix I want to find, whose index is [0][0]
\tIn the "sum", the column 1 corresponds to column 0 in "matrix".  SO we bound the area like this

Since we have done prefix sum for every line, we need to do sum[line][end_column] - sum[line][start_column], and in this case elements in start_column is all 0, when we subtract sum[line][0], It actually did nothing.

Also, since "end_cloumn" starts from "end_cloumn = start_column + 1", it is impossible to treat the first column of "sum" as part of our result.

_Explanation source: [original post](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/solutions/803353/)_

```java
import java.util.*;

public class Solution1074_NumberOfSubmatricesThatSumToTarget {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1074_NumberOfSubmatricesThatSumToTargetTest.java`](../../../../../../test/java/leetcode/matrix/lc_1074_number_of_submatrices_that_sum_to_target/java/Solution1074_NumberOfSubmatricesThatSumToTargetTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
