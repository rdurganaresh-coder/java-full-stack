<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1380 — Lucky Numbers in a Matrix

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1380** | 🟢 Easy | Array, Matrix | [`Solution1380_LuckyNumbersInAMatrix_Approach1.java`](./Solution1380_LuckyNumbersInAMatrix_Approach1.java) · [`Solution1380_LuckyNumbersInAMatrix_Approach2.java`](./Solution1380_LuckyNumbersInAMatrix_Approach2.java) | [Open Problem](https://leetcode.com/problems/lucky-numbers-in-a-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` matrix of **distinct** numbers, return _all**lucky numbers** in the matrix in **any** order_.

A **lucky number** is an element of the matrix such that it is the minimum element in its row and maximum in its column.

**Example 1:**
    
    
    **Input:** matrix = [[3,7,8],[9,11,13],[15,16,17]]
    **Output:** [15]
    **Explanation:** 15 is the only lucky number since it is the minimum in its row and the maximum in its column.
    

**Example 2:**
    
    
    **Input:** matrix = [[1,10,4,2],[9,3,8,7],[15,16,17,12]]
    **Output:** [12]
    **Explanation:** 12 is the only lucky number since it is the minimum in its row and the maximum in its column.
    

**Example 3:**
    
    
    **Input:** matrix = [[7,8],[1,2]]
    **Output:** [7]
    **Explanation:** 7 is the only lucky number since it is the minimum in its row and the maximum in its column.
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= n, m <= 50`
  * `1 <= matrix[i][j] <= 10^5`.
  * All elements in the matrix are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1380_LuckyNumbersInAMatrix_Approach1.java`](./Solution1380_LuckyNumbersInAMatrix_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<blockquote>
        <p>
            <b>
                Learn as if you will live forever, live like you will die tomorrow.
            </b>
        </p>
        <p>
            --- Mahatma Gandhi ---
        </p>
</blockquote>

**\uD83D\uDC51Problem Explanation and Understanding**

**\uD83C\uDFAF Problem Description**

You are given a matrix with `n` rows and `m` columns with **distinct** integers. You want to find all lucky numbers which are both minimums in their rows and maximums in their columns.

**\uD83D\uDCE5\u2935\uFE0F Input**

- 2d Integer array `matrix`

**\uD83D\uDCE4\u2934\uFE0F Output**

Array which contains lucky numbers in any order

---

**1\uFE0F\u20E3\uD83E\uDDE0 Approach 1: Storing Maximums And Minimums**

**\uD83E\uDD14 Intuition**

First and very easy approach - just store every minimum for every row and maximum for every column and then for every element in matrix check whether it\'s lucky number. This approach is very easy to implement, so let\'s instead think about very interesting observation in this problem.
- In fact, there can be **UP TO** 1 lucky number - so it\'s only one or there no at all. Why? Let\'s consider the case with, for example, two lucky number (look at the picture)

- Here le1 and le2 - two lucky elements (numbers) in this matrix and el1 and el2 - elements on cross of their rows and columns. What can we say from this picture?
    - If le1 and le2 is lucky numbers then `le1 < el2 and le2 < el1` (row rule) and `le1 > el1 and le2 > el2` (column rule)
    - From this we can get `el1 > le2 > el2` and `el2 > le1 > el1` -> `el1 > el2` and `el2 > el1` - we got a contradiction, which proves that there can be only one lucky number.
    - `P.S. obviously r1 != r2 and c1 != c2 since all numbers are distinct and so there can\'t be two maximums in col or two minimums in row`
- Let\'s write first solution based on this knowledge (this fact is not neccesary to solve problem this way, but this is more optimized in average)

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- **Initialize `rows` and `cols`**: Determine the number of rows and columns in the matrix.
- **Initialize `row_minimums` and `col_maximums`**: Arrays to store the minimums of rows and maximums of columns.
- **Find row minimums and column maximums**: Loop through matrix to update `row_minimums` and `col_maximums`.
- **Identify lucky number**: Loop through matrix to find elements that are both row minimums and column maximums.
- **Return result**: Return the lucky number if found, otherwise return an empty list.

**\uD83D\uDCD5 Complexity Analysis**

- \u23F0 Time complexity: O(n * m), since we visit each element twice which is O(2 * n * m) -> O(n * m)
- \uD83E\uDDFA Space complexity: O(n), since we use to auxiliary arrays for storing rows\' minimums and columns\' maximums

**\uD83D\uDCBB Code**

**2\uFE0F\u20E3\uD83C\uDFC6 Approach 2: Find The Only Lucky Number With Math**

**\uD83E\uDD14 Intuition**

Now let\'s think about the way we can find this lucky number if is exists without additional memory
- In fact, lucky number MUST be the `MAXIMUM of minimums of the rows` and `MINIMUM of maximum of the columns`. Why? Let\'s look at the example with my explanations:

This prove our observation and gives the main point of this approach - if `MAXIMUM of minimums of the rows` and `MINIMUM of maximum of the columns` are equal return any of them, this is valid lucky number, otherwise return empty list since answer doesn\'t exist.

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- **Initialize `rows` and `cols`**: Determine the number of rows and columns in the matrix.
- **Compute `row_maximum_of_minimums`**: Iterate through each row, find the minimum element of each row, and track the maximum of these minimums.
- **Compute `col_minimum_of_maximums`**: Iterate through each column, find the maximum element of each column, and track the minimum of these maximums.
- **Check for lucky number**: If `row_maximum_of_minimums` equals `col_minimum_of_maximums`, return it as the lucky number; otherwise, return an empty list.

**\uD83D\uDCDA Complexity Analysis**

- \u23F0 Time complexity: O(n * m), since we visit each element twice (to find minimums in rows and maximum in columns)
- \uD83E\uDDFA Space complexity: O(1), since no extra space is used

**\uD83D\uDCBB Code**

**\uD83D\uDCA1\uD83D\uDCA1\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning!\uD83D\uDCDA**

**Please consider *upvote*\u2B06\uFE0F\u2B06\uFE0F\u2B06\uFE0F because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/lucky-numbers-in-a-matrix/solutions/5499307/)_

```java
import java.util.*;

public class Solution1380_LuckyNumbersInAMatrix_Approach1 {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int N = matrix.length, M = matrix[0].length;

        List<Integer> rowMin = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            int rMin = Integer.MAX_VALUE;
            for (int j = 0; j < M; j++) {
                rMin = Math.min(rMin, matrix[i][j]);
            }
            rowMin.add(rMin);
        }

        List<Integer> colMax = new ArrayList<>();
        for (int i = 0; i < M; i++) {
            int cMax = Integer.MIN_VALUE;
            for (int j = 0; j < N; j++) {
                cMax = Math.max(cMax, matrix[j][i]);
            }
            colMax.add(cMax);
        }

        List<Integer> luckyNumbers = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (matrix[i][j] == rowMin.get(i) && matrix[i][j] == colMax.get(j)) {
                    luckyNumbers.add(matrix[i][j]);
                }
            }
        }

        return luckyNumbers;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1380_LuckyNumbersInAMatrix_Approach2.java`](./Solution1380_LuckyNumbersInAMatrix_Approach2.java)

```java
import java.util.*;

public class Solution1380_LuckyNumbersInAMatrix_Approach2 {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int N = matrix.length, M = matrix[0].length;

        int rMinMax = Integer.MIN_VALUE;
        for (int i = 0; i < N; i++) {
            int rMin = Integer.MAX_VALUE;
            for (int j = 0; j < M; j++) {
                rMin = Math.min(rMin, matrix[i][j]);
            }
            rMinMax = Math.max(rMinMax, rMin);
        }

        int cMaxMin = Integer.MAX_VALUE;
        for (int i = 0; i < M; i++) {
            int cMax = Integer.MIN_VALUE;
            for (int j = 0; j < N; j++) {
                cMax = Math.max(cMax, matrix[j][i]);
            }
            cMaxMin = Math.min(cMaxMin, cMax);
        }

        if (rMinMax == cMaxMin) {
            return new ArrayList<>(Arrays.asList(rMinMax));
        }

        return new ArrayList<>();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1380_LuckyNumbersInAMatrix_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1380_lucky_numbers_in_a_matrix/java/Solution1380_LuckyNumbersInAMatrix_Approach1Test.java)
- [`Solution1380_LuckyNumbersInAMatrix_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1380_lucky_numbers_in_a_matrix/java/Solution1380_LuckyNumbersInAMatrix_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
