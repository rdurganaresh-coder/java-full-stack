<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3240 — Minimum Number of Flips to Make Binary Grid Palindromic II

### *Sliding Window & Two Pointers · Array, Two Pointers, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3240** | 🟡 Medium | Array, Two Pointers, Matrix | [`Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi.java`](./Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid`.

A row or column is considered **palindromic** if its values read the same forward and backward.

You can **flip** any number of cells in `grid` from `0` to `1`, or from `1` to `0`.

Return the **minimum** number of cells that need to be flipped to make **all** rows and columns **palindromic** , and the total number of `1`'s in `grid` **divisible** by `4`.

**Example 1:**

**Input:** grid = [[1,0,0],[0,1,0],[0,0,1]]

**Output:** 3

**Explanation:**

![](./images/lc_3240_minimum_number_of_flips_to_make_binary_grid_palindromic_ii_img1.png)

**Example 2:**

**Input:** grid = [[0,1],[0,1],[0,0]]

**Output:** 2

**Explanation:**

![](./images/lc_3240_minimum_number_of_flips_to_make_binary_grid_palindromic_ii_img2.png)

**Example 3:**

**Input:** grid = [[1],[1]]

**Output:** 2

**Explanation:**

![](./images/lc_3240_minimum_number_of_flips_to_make_binary_grid_palindromic_ii_img3.png)

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m * n <= 2 * 10^5`
  * `0 <= grid[i][j] <= 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Approach and Easy to Understand (Beginner Friendly) 😊😊 — [`Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi.java`](./Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi.java)

#### 📝 Explanation

**🚀 Intuition**

We need to make the grid satisfy:

        ✔ Every row is palindrome

        ✔ Every column is palindrome

        ✔ Total number of 1's should be divisible by 4

Because both row and column should become palindrome,
each cell is connected with its 3 mirror positions.

For a cell:

        grid[i][j]

Its mirror group is:

        grid[i][j]

        grid[i][n-j-1]

        grid[m-i-1][j]

        grid[m-i-1][n-j-1]

All these 4 cells must become equal.

Example:

        a . . b

        . . . .

        c . . d

The cells:

        a,b,c,d

must either become:

        0 0 0 0

or

        1 1 1 1

So we always choose the minimum flips.

**🧠 Approach**

**1️⃣ Handle groups of 4 cells**

Take four symmetric positions:

        top-left

        top-right

        bottom-left

        bottom-right

Count number of zeros:

        zero

Two choices:

Make all 0:

        flips = number of ones

              = 4 - zero

Make all 1:

        flips = number of zeros

              = zero

Choose minimum:

        min(zero, 4-zero)

Add it into answer.

**🔥 Example**

Group:

        1 0

        1 1

Here:

        zero = 1

Option 1:

Make all zero:

        flips = 3

Option 2:

Make all one:

        flips = 1

Choose:

        min(3,1)=1

Only one flip needed ✔

**⚠️ Middle Row / Middle Column Case**

If rows or columns are odd,
some cells do not form groups of 4.

They only have one mirror:

Example middle column:

        x

        .

        y

Only:

        x and y

need to match.

There are two cases:

**🔹 Different pair**

Example:

        1
        0

We must flip one cell.

After fixing:

        00

or

        11

Number of ones contribution changes by 2.

Store:

        chgOne += 2

**🔹 Same pair containing ones**

Example:

        1
        1

Already palindrome.

But contributes:

        two extra ones

Store:

        extraOne += 2

**🎯 Center Cell Handling**

For odd rows AND odd columns:

There is exactly one center cell.

Example:

        . . .

        . x .

        . . .

This cell mirrors with itself.

Since total number of ones must be divisible by 4:

If:

        center = 1

We must flip it:

        answer++

**🧩 Adjust Number of Ones**

After fixing all palindrome requirements:

Check remaining middle pairs.

If:

        (extraOne + chgOne) % 4 == 0

Already valid ✔

Or:

If chgOne > 0

We can use required flips from mismatched pairs
to adjust the number of ones.

Answer:

        req + chgOne/2

Otherwise:

Only pairs like:

        11

are remaining.

We need:

        11 → 00

Cost:

        2 flips

So add:

        +2

**🔥 Example Walkthrough**

Grid:

        1 0 1

        0 1 0

        1 0 0

First handle corners:

        (0,0),(0,2),(2,0),(2,2)

Values:

        1,1,1,0

Need one flip:

        req = 1

Middle row and column are checked separately.

Center:

        1

Flip it:

        req++

Finally adjust remaining ones count.

**⏱ Complexity Analysis**

Let:

        m = number of rows

        n = number of columns

**Time Complexity**

        O(m * n)

Every cell is processed only once.

**Space Complexity**

        O(1)

Only counters are used.

No extra data structure required.

**✅ Summary**

✔ Use symmetry of palindrome property

✔ Process 4 mirror cells together

✔ Convert each group into all 0 or all 1

✔ Handle middle row/column separately

✔ Handle center cell

✔ Adjust total number of ones to become divisible by 4

Greedy choice on every symmetric group gives minimum flips 🚀

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-ii/solutions/8336852/)_

```java
import java.util.*;

public class Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi {
    public int minFlips(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;

        int req = 0;
        int colI = 0;
        int colJ = col-1;
        while(colI < colJ){

            int rowI = 0;
            int rowJ = row-1;
            while(rowI < rowJ){
                
                int zero = 0;
                if(grid[rowI][colI] == 0) zero++;
                if(grid[rowJ][colI] == 0) zero++;
                if(grid[rowI][colJ] == 0) zero++;
                if(grid[rowJ][colJ] == 0) zero++;

                req += Math.min(Math.abs(zero-4), zero);

                rowI++;
                rowJ--;
            }

            colI++;
            colJ--;
        }

        int chgOne = 0;
        int extraOne = 0;
        int midOne = 0;
        if(col%2 != 0){
            int mid = col/2;
            int i = 0;
            int j = row-1;

            while(i <= j){
                if(grid[i][mid] != grid[j][mid]) chgOne += 2;
                else if(i != j && grid[i][mid] == 1) extraOne += 2;

                if(i == j && grid[i][mid] == 1) midOne = 1;
                i++;
                j--;
            }
        }

        if(row%2 != 0){
            int mid = row/2;
            int i = 0;
            int j = col-1;

            while(i <= j){
                if(grid[mid][i] != grid[mid][j]) chgOne += 2;
                else if(i != j && grid[mid][i] == 1) extraOne += 2;

                if(i == j && col%2 == 0 && grid[mid][i] == 1) midOne = 1;
                i++;
                j--;
            }
        }
        if(midOne == 1) req++;

        if((extraOne+chgOne)%4 == 0 || chgOne > 0) return req+(chgOne/2);
        else return req+2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIiTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_3240_minimum_number_of_flips_to_make_binary_grid_palindromic_ii/java/Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
