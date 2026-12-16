<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2639 — Find the Width of Columns of a Grid

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2639** | 🟢 Easy | Array, Matrix | [`Solution2639_FindTheWidthOfColumnsOfAGrid_Approach1.java`](./Solution2639_FindTheWidthOfColumnsOfAGrid_Approach1.java) · [`Solution2639_FindTheWidthOfColumnsOfAGrid_Approach2.java`](./Solution2639_FindTheWidthOfColumnsOfAGrid_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-width-of-columns-of-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** `m x n` integer matrix `grid`. The width of a column is the maximum **length** of its integers.

  * For example, if `grid = [[-10], [3], [12]]`, the width of the only column is `3` since `-10` is of length `3`.



Return _an integer array_ `ans` _of size_ `n` _where_ `ans[i]` _is the width of the_ `i^th` _column_.

The **length** of an integer `x` with `len` digits is equal to `len` if `x` is non-negative, and `len + 1` otherwise.

**Example 1:**
    
    
    **Input:** grid = [[1],[22],[333]]
    **Output:** [3]
    **Explanation:** In the 0^th column, 333 is of length 3.
    

**Example 2:**
    
    
    **Input:** grid = [[-15,1,3],[15,7,12],[5,6,-2]]
    **Output:** [3,1,2]
    **Explanation:** 
    In the 0^th column, only -15 is of length 3.
    In the 1^st column, all integers are of length 1. 
    In the 2^nd column, both 12 and -2 are of length 2.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 100 `
  * `-10^9 <= grid[r][c] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy | Beats 94% | Java — [`Solution2639_FindTheWidthOfColumnsOfAGrid_Approach1.java`](./Solution2639_FindTheWidthOfColumnsOfAGrid_Approach1.java)

#### 📝 Explanation

**Approach**

- Variable `m` stores the number of rows in `grid`
- Variable `n` stores the number of columns in `grid`
- Variable `rez` is an array where each index stores the maximum width for the corresponding column
- Iterate through each row `i` in `grid`
	- Iterate through each column `j` in the current row
		- Call `getLen` with `grid[i][j]` to calculate the number of characters needed to represent that integer
		- If `rez[j]` is less than `len` update `rez[j]` to `len`
- Return `rez` containing the maximum width for each column
-
- `getLen` determines the character length of a given integer `num`
- `len` is initialized to `1` if `num` is `<= 0` (to account for the `-` sign or the single `0` digit) otherwise to `0`
- Iterate while `num != 0` dividing `num` by `10` on each iteration and incrementing `len`
- Return `len` as the total number of characters required to display the number

**Complexity**

- Time complexity:
O(m × n × d) - We traverse every element in `grid` and process up to `d` digits for each number

- Space complexity:
O(n) - The `rez` array stores one width value for each column

_Explanation source: [original post](https://leetcode.com/problems/find-the-width-of-columns-of-a-grid/solutions/8189827/)_

```java
import java.util.*;

public class Solution2639_FindTheWidthOfColumnsOfAGrid_Approach1 {
    public int[] findColumnWidth(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] rez = new int[n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                int len = getLen(grid[i][j]);

                if (rez[j] < len) {
                    rez[j] = len;
                }

            }
        }

        return rez;
    }

    private int getLen(int num) {
        int len = num <= 0 ? 1 : 0;

        while (num != 0) {
            num /= 10;
            len++;
        }

        return len;
    }
}
```

### 💡 Approach 2: Easy & Simple JAVA Solution — [`Solution2639_FindTheWidthOfColumnsOfAGrid_Approach2.java`](./Solution2639_FindTheWidthOfColumnsOfAGrid_Approach2.java)

```java
import java.util.*;

public class Solution2639_FindTheWidthOfColumnsOfAGrid_Approach2 {
    public int[] findColumnWidth(int[][] grid) {
        int ans[]= new int[grid[0].length];
        for(int j=0;j<grid[0].length;j++){
            int max=0;
            for(int i =0;i<grid.length;i++){
                int len = (grid[i][j]+"").length();
                max = Math.max(max,len);
            }
            ans[j]=max;
        }
        return ans; 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2639_FindTheWidthOfColumnsOfAGrid_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2639_find_the_width_of_columns_of_a_grid/java/Solution2639_FindTheWidthOfColumnsOfAGrid_Approach1Test.java)
- [`Solution2639_FindTheWidthOfColumnsOfAGrid_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2639_find_the_width_of_columns_of_a_grid/java/Solution2639_FindTheWidthOfColumnsOfAGrid_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
