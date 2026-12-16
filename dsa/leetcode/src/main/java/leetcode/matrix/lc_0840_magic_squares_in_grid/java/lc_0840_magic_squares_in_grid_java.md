<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #840 — Magic Squares In Grid

### *Matrices & Grids · Array, Hash Table, Math, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#840** | 🟡 Medium | Array, Hash Table, Math, Matrix | [`Solution0840_MagicSquaresInGrid_Approach1.java`](./Solution0840_MagicSquaresInGrid_Approach1.java) · [`Solution0840_MagicSquaresInGrid_Approach2.java`](./Solution0840_MagicSquaresInGrid_Approach2.java) · [`Solution0840_MagicSquaresInGrid_Approach3.java`](./Solution0840_MagicSquaresInGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/magic-squares-in-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A `3 x 3` **magic square** is a `3 x 3` grid filled with distinct numbers **from** 1**to** 9 such that each row, column, and both diagonals all have the same sum.

Given a `row x col` `grid` of integers, how many `3 x 3` magic square subgrids are there?

Note: while a magic square can only contain numbers from 1 to 9, `grid` may contain numbers up to 15.

**Example 1:**

![](./images/lc_0840_magic_squares_in_grid_img1.jpg)
    
    
    **Input:** grid = [[4,3,8,4],[9,5,1,9],[2,7,6,2]]
    **Output:** 1
    **Explanation:**
    The following subgrid is a 3 x 3 magic square:
    ![](./images/lc_0840_magic_squares_in_grid_img2.jpg)
    while this one is not:
    ![](./images/lc_0840_magic_squares_in_grid_img3.jpg)
    In total, there is only one magic square inside the given grid.
    

**Example 2:**
    
    
    **Input:** grid = [[8]]
    **Output:** 0
    

**Constraints:**

  * `row == grid.length`
  * `col == grid[i].length`
  * `1 <= row, col <= 10`
  * `0 <= grid[i][j] <= 15`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0840_MagicSquaresInGrid_Approach1.java`](./Solution0840_MagicSquaresInGrid_Approach1.java)

```java
import java.util.*;

public class Solution0840_MagicSquaresInGrid_Approach1 {

    public int numMagicSquaresInside(int[][] grid) {
        int ans = 0;
        int m = grid.length;
        int n = grid[0].length;
        for (int row = 0; row + 2 < m; row++) {
            for (int col = 0; col + 2 < n; col++) {
                if (isMagicSquare(grid, row, col)) {
                    ans++;
                }
            }
        }
        return ans;
    }

    private boolean isMagicSquare(int[][] grid, int row, int col) {
        boolean[] seen = new boolean[10];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int num = grid[row + i][col + j];
                if (num < 1 || num > 9) return false;
                if (seen[num]) return false;
                seen[num] = true;
            }
        }

        // check if diagonal sums are same value
        int diagonal1 =
            grid[row][col] + grid[row + 1][col + 1] + grid[row + 2][col + 2];
        int diagonal2 =
            grid[row + 2][col] + grid[row + 1][col + 1] + grid[row][col + 2];

        if (diagonal1 != diagonal2) return false;

        // check if all row sums share the same value as the diagonal sums
        int row1 = grid[row][col] + grid[row][col + 1] + grid[row][col + 2];
        int row2 =
            grid[row + 1][col] +
            grid[row + 1][col + 1] +
            grid[row + 1][col + 2];
        int row3 =
            grid[row + 2][col] +
            grid[row + 2][col + 1] +
            grid[row + 2][col + 2];

        if (!(row1 == diagonal1 && row2 == diagonal1 && row3 == diagonal1)) {
            return false;
        }

        // check if all column sums share same value as the diagonal sums
        int col1 = grid[row][col] + grid[row + 1][col] + grid[row + 2][col];
        int col2 =
            grid[row][col + 1] +
            grid[row + 1][col + 1] +
            grid[row + 2][col + 1];
        int col3 =
            grid[row][col + 2] +
            grid[row + 1][col + 2] +
            grid[row + 2][col + 2];

        if (!(col1 == diagonal1 && col2 == diagonal1 && col3 == diagonal2)) {
            return false;
        }

        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0840_MagicSquaresInGrid_Approach2.java`](./Solution0840_MagicSquaresInGrid_Approach2.java)

```java
import java.util.*;

public class Solution0840_MagicSquaresInGrid_Approach2 {

    public int numMagicSquaresInside(int[][] grid) {
        int ans = 0;
        int m = grid.length;
        int n = grid[0].length;
        for (int row = 0; row + 2 < m; row++) {
            for (int col = 0; col + 2 < n; col++) {
                if (isMagicSquare(grid, row, col)) {
                    ans++;
                }
            }
        }
        return ans;
    }

    private boolean isMagicSquare(int[][] grid, int row, int col) {
        // The sequences are each repeated twice to account for
        // the different possible starting points of the sequence
        // in the magic square
        String sequence = "2943816729438167";
        String sequenceReversed = "7618349276183492";

        StringBuilder border = new StringBuilder();
        // Flattened indices for bordering elements of 3x3 grid
        int[] borderIndices = new int[] { 0, 1, 2, 5, 8, 7, 6, 3 };
        for (int i : borderIndices) {
            int num = grid[row + i / 3][col + (i % 3)];
            border.append(num);
        }

        String borderConverted = border.toString();

        // Make sure the sequence starts at one of the corners
        return (
            grid[row][col] % 2 == 0 &&
            (sequence.contains(borderConverted) ||
                sequenceReversed.contains(borderConverted)) &&
            grid[row + 1][col + 1] == 5
        );
    }
}
```

### 💡 Approach 3: ☠️Beats 100 % ☠️ Brute Force + Observation Based Optimizations 🔥 — [`Solution0840_MagicSquaresInGrid_Approach3.java`](./Solution0840_MagicSquaresInGrid_Approach3.java)

#### 📝 Explanation

**Brute Force Solution**

**Intuition**

A 3×3 magic square must use numbers 1 to 9 once and all rows, columns, and diagonals must have the same sum.

Just simulate the process as asked.
**Approach**

Loop from (0,0) to (m-3,n-3) so each position is the top-left corner of a 3×3 subgrid.

Take the sum of the first row of the 3×3 square.(you can take first column too)

Every other row,column, and diagonal must match this sum.

Just check for these 3 conditions :
Use a HashSet to ensure every number is between 1 and 9
Check row and column sums
Check both diagonals

Increase count of valid magic squares if all above 3 conditions are satisfied.

return the count at the end.
**Complexity**

- Time complexity: O(m*n)
- Space complexity: O(1)

**Optimized Solution 0 ms Beats 100% (Observation Based)**

Observations

-> In a 3×3 magic square using numbers 1 to 9, the total of each row, column, and diagonal is always 15.

-> The center element has to be 5.If it isn’t, the square can’t be magic.

-> Cells opposite to each other (across the center) always add up to 10.

-> The corner cells are even numbers (2,4,6,8) and the edge cells are odd numbers (1,3,7,9).

Because of these properties, you can reject most 3×3 grids immediately without checking everything.

**Time Complexity : O(m*n)**

**Space Complexity : O(1)**

_Explanation source: [original post](https://leetcode.com/problems/magic-squares-in-grid/solutions/7449986/)_

```java
import java.util.*;

public class Solution0840_MagicSquaresInGrid_Approach3 {
    public boolean isMagicSquare(int[][] grid,int r,int c){
        int sum = grid[r][c] + grid[r][c+1] + grid[r][c+2];
        HashSet<Integer> set = new HashSet<>();
 
        for(int i=0;i<3;i++){ // 1 - 9 checking
            for(int j=0;j<3;j++){
                int num = grid[r+i][c+j];
                if(num<1 || num>9 || set.contains(num)) return false;
                set.add(num);
            }
        }
        
        for(int i=0;i<3;i++){ // row and col sum checking
            if((grid[r][c+i] + grid[r+1][c+i] + grid[r+2][c+i]) != sum) return false;
            if(grid[r+i][c] + grid[r+i][c+1] + grid[r+i][c+2] != sum) return false;
        }

        //diagonal sum checking
        if((grid[r][c] + grid[r+1][c+1] + grid[r+2][c+2]) != sum) return false;
        if(grid[r][c+2] + grid[r+1][c+1] + grid[r+2][c] != sum) return false;
        return true;
    }

    public int numMagicSquaresInside(int[][] grid) {
        int m = grid.length,n = grid[0].length;
        int c = 0;
        for(int i=0;i<=m-3;i++){
            for(int j=0;j<=n-3;j++){
                if(isMagicSquare(grid,i,j)) c++;
            }
        }
        return c;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0840_MagicSquaresInGrid_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0840_magic_squares_in_grid/java/Solution0840_MagicSquaresInGrid_Approach1Test.java)
- [`Solution0840_MagicSquaresInGrid_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0840_magic_squares_in_grid/java/Solution0840_MagicSquaresInGrid_Approach2Test.java)
- [`Solution0840_MagicSquaresInGrid_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0840_magic_squares_in_grid/java/Solution0840_MagicSquaresInGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
