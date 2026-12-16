<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #36 — Valid Sudoku

### *Matrices & Grids · Array, Hash Table, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#36** | 🟡 Medium | Array, Hash Table, Matrix | [`Solution0036_ValidSudoku_Approach1.java`](./Solution0036_ValidSudoku_Approach1.java) · [`Solution0036_ValidSudoku_Approach2.java`](./Solution0036_ValidSudoku_Approach2.java) | [Open Problem](https://leetcode.com/problems/valid-sudoku/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Determine if a `9 x 9` Sudoku board is valid. Only the filled cells need to be validated **according to the following rules** :

  1. Each row must contain the digits `1-9` without repetition.
  2. Each column must contain the digits `1-9` without repetition.
  3. Each of the nine `3 x 3` sub-boxes of the grid must contain the digits `1-9` without repetition.



**Note:**

  * A Sudoku board (partially filled) could be valid but is not necessarily solvable.
  * Only the filled cells need to be validated according to the mentioned rules.



**Example 1:**

![](./images/lc_0036_valid_sudoku_img1.png)
    
    
    **Input:** board = 
    [["5","3",".",".","7",".",".",".","."]
    ,["6",".",".","1","9","5",".",".","."]
    ,[".","9","8",".",".",".",".","6","."]
    ,["8",".",".",".","6",".",".",".","3"]
    ,["4",".",".","8",".","3",".",".","1"]
    ,["7",".",".",".","2",".",".",".","6"]
    ,[".","6",".",".",".",".","2","8","."]
    ,[".",".",".","4","1","9",".",".","5"]
    ,[".",".",".",".","8",".",".","7","9"]]
    **Output:** true
    

**Example 2:**
    
    
    **Input:** board = 
    [["8","3",".",".","7",".",".",".","."]
    ,["6",".",".","1","9","5",".",".","."]
    ,[".","9","8",".",".",".",".","6","."]
    ,["8",".",".",".","6",".",".",".","3"]
    ,["4",".",".","8",".","3",".",".","1"]
    ,["7",".",".",".","2",".",".",".","6"]
    ,[".","6",".",".",".",".","2","8","."]
    ,[".",".",".","4","1","9",".",".","5"]
    ,[".",".",".",".","8",".",".","7","9"]]
    **Output:** false
    **Explanation:** Same as Example 1, except with the **5** in the top left corner being modified to **8**. Since there are two 8's in the top left 3x3 sub-box, it is invalid.
    

**Constraints:**

  * `board.length == 9`
  * `board[i].length == 9`
  * `board[i][j]` is a digit `1-9` or `'.'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Valid Sudoku | 100% Beat | O (1) | Java | C++ | C | C# | Python3 | Go | JavaScript | TypeScript — [`Solution0036_ValidSudoku_Approach1.java`](./Solution0036_ValidSudoku_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The problem asks us to check whether a given partially filled Sudoku board is valid.
- The key observation is that a Sudoku is valid only if:
  - No digit is repeated in the same row.
  - No digit is repeated in the same column.
  - No digit is repeated in the same 3×3 sub-box.
- So instead of solving the whole Sudoku, we just need to verify these constraints for the already filled cells.
- The idea is to keep track of which numbers have appeared in each row, column, and box while scanning the board.
- If a number appears again in the same row, column, or box, the board is invalid.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Create three 2D boolean arrays:
  - rows[9][9] → to track digits seen in each row.
  - cols[9][9] → to track digits seen in each column.
  - boxes[9][9] → to track digits seen in each 3×3 sub-box.
- Iterate over each cell (i, j) in the board:
  - If the cell is empty ('.'), skip it.
  - Otherwise, convert the character digit into an integer index
  num = board[i][j] - '1' (so '1' → 0, '9' → 8).
  - Compute the box index: boxIndex = (i / 3) * 3 + (j / 3) (this uniquely identifies each of the 9 sub-boxes).
- Check if the digit num is already present in:
  - rows[i][num], or
  - cols[j][num], or
  - boxes[boxIndex][num].
If yes, return false because it violates Sudoku rules.
- Otherwise, mark the digit as seen:
rows[i][num] = cols[j][num] = boxes[boxIndex][num] = true;
- After scanning the entire board, if no conflicts are found, return true.
**Complexity**

- Time complexity: O (1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/valid-sudoku/solutions/7136639/)_

```java
import java.util.*;

public class Solution0036_ValidSudoku_Approach1 {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != '.') {
                    int num = board[i][j] - '1';
                    int boxIndex = (i / 3) * 3 + (j / 3);

                    if (rows[i][num] || cols[j][num] || boxes[boxIndex][num]) {
                        return false;
                    }

                    rows[i][num] = cols[j][num] = boxes[boxIndex][num] = true;
                }
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0036_ValidSudoku_Approach2.java`](./Solution0036_ValidSudoku_Approach2.java)

```java
import java.util.*;

public class Solution0036_ValidSudoku_Approach2 {

    public boolean isValidSudoku(char[][] board) {
        //neetcode solution, slightly modified

        //a set of the characters that we have already come across (excluding '.' which denotes an empty space)
        Set<Character> rowSet = null;
        Set<Character> colSet = null;


        for (int i = 0; i < 9; i++) {
            //reinitialize the sets so we don't carry over found characters from the previous run
            rowSet = new HashSet<>();
            colSet = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                char r = board[i][j];
                char c = board[j][i];
                if (r != '.'){
                    if (rowSet.contains(r)){
                        return false;
                    } else {
                        rowSet.add(r);
                    }
                }
                if (c != '.'){
                    if (colSet.contains(c)){
                        return false;
                    } else {
                        colSet.add(c);
                    }
                }
            }
        }

        //block
        //loop controls advance by 3 each time to jump through the boxes
        for (int i = 0; i < 9; i = i + 3) {
            for (int j = 0; j < 9; j = j + 3) {
                //checkBlock will return true if valid
                if (!checkBlock(i, j, board)) {
                    return false;
                }
            }
        }
        //passed all tests, therefore valid board
        return true;
    }

    public boolean checkBlock(int idxI, int idxJ, char[][] board) {
        Set<Character> blockSet = new HashSet<>();
        //if idxI = 3 and indJ = 0
        //rows = 6 and cols = 3
        int rows = idxI + 3;
        int cols = idxJ + 3;
        //and because i initializes to idxI but only goes to rows, we loop 3 times (once for each row)
        for (int i = idxI; i < rows; i++) {
            //same for columns
            for (int j = idxJ; j < cols; j++) {
                if (board[i][j] == '.') {
                    continue;
                }
                
                if (blockSet.contains(board[i][j])) {
                    return false;
                }

                blockSet.add(board[i][j]);
            }
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0036_ValidSudoku_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0036_valid_sudoku/java/Solution0036_ValidSudoku_Approach1Test.java)
- [`Solution0036_ValidSudoku_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0036_valid_sudoku/java/Solution0036_ValidSudoku_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
