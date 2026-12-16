[← Back to Backtracking](../../README.md)

# 🧩 #37 — Sudoku Solver (Python)

## 📖 Problem Statement

Write a program to solve a Sudoku puzzle by filling the empty cells.

A sudoku solution must satisfy **all of the following rules** :

  1. Each of the digits `1-9` must occur exactly once in each row.
  2. Each of the digits `1-9` must occur exactly once in each column.
  3. Each of the digits `1-9` must occur exactly once in each of the 9 `3x3` sub-boxes of the grid.



The `'.'` character indicates empty cells.

**Example 1:**

![](../java/images/lc_0037_sudoku_solver_img1.png)
    
    
    **Input:** board = [["5","3",".",".","7",".",".",".","."],["6",".",".","1","9","5",".",".","."],[".","9","8",".",".",".",".","6","."],["8",".",".",".","6",".",".",".","3"],["4",".",".","8",".","3",".",".","1"],["7",".",".",".","2",".",".",".","6"],[".","6",".",".",".",".","2","8","."],[".",".",".","4","1","9",".",".","5"],[".",".",".",".","8",".",".","7","9"]]
    **Output:** [["5","3","4","6","7","8","9","1","2"],["6","7","2","1","9","5","3","4","8"],["1","9","8","3","4","2","5","6","7"],["8","5","9","7","6","1","4","2","3"],["4","2","6","8","5","3","7","9","1"],["7","1","3","9","2","4","8","5","6"],["9","6","1","5","3","7","2","8","4"],["2","8","7","4","1","9","6","3","5"],["3","4","5","2","8","6","1","7","9"]]
    **Explanation:** The input board is shown above and the only valid solution is shown below:
    
    ![](../java/images/lc_0037_sudoku_solver_img2.png)
    

**Constraints:**

  * `board.length == 9`
  * `board[i].length == 9`
  * `board[i][j]` is a digit or `'.'`.
  * It is **guaranteed** that the input board has only one solution.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0037_SudokuSolver_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0037_sudoku_solver/Solution0037_SudokuSolver_Approach1_test.py) · [`Solution0037_SudokuSolver_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0037_sudoku_solver/Solution0037_SudokuSolver_Approach2_test.py) · [`Solution0037_SudokuSolver_Approach3_test.py`](../../../../../../test/python/backtracking/lc_0037_sudoku_solver/Solution0037_SudokuSolver_Approach3_test.py)

### 🐍 Python 1: LeetCode Editorial || Sudoku Solver || 0ms Beats 100% — [`Solution0037_SudokuSolver_Approach1.py`](./Solution0037_SudokuSolver_Approach1.py)

#### 📝 Explanation

**Solution**

---

---

>Constraints propagation: no more $1$'s in $row[0]$, $columns[2]$, and $boxes[0]$

---
> The second one is called $bactracking$

---

---

---

**Implementation**

---

---

**Thanks for reading! Here's the 100% Approach**

**Please UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/sudoku-solver/solutions/7139970/)_

```python
class Solution0037_SudokuSolver_Approach1:
    def solveSudoku(self, board: list[list[str]]) -> None:
        n, N = 3, 9
        rows = [[0] * (N + 1) for _ in range(N)]
        cols = [[0] * (N + 1) for _ in range(N)]
        boxes = [[0] * (N + 1) for _ in range(N)]
        sudokuSolved = False

        def couldPlace(d, row, col):
            idx = (row // n) * n + col // n
            return rows[row][d] + cols[col][d] + boxes[idx][d] == 0

        def placeNumber(d, row, col):
            idx = (row // n) * n + col // n
            rows[row][d] += 1
            cols[col][d] += 1
            boxes[idx][d] += 1
            board[row][col] = str(d)

        def removeNumber(d, row, col):
            idx = (row // n) * n + col // n
            rows[row][d] -= 1
            cols[col][d] -= 1
            boxes[idx][d] -= 1
            board[row][col] = '.'

        def placeNextNumbers(row, col):
            nonlocal sudokuSolved
            if row == N - 1 and col == N - 1:
                sudokuSolved = True
            elif col == N - 1:
                backtrack(row + 1, 0)
            else:
                backtrack(row, col + 1)

        def backtrack(row, col):
            nonlocal sudokuSolved
            if board[row][col] == '.':
                for d in range(1, 10):
                    if couldPlace(d, row, col):
                        placeNumber(d, row, col)
                        placeNextNumbers(row, col)
                        if not sudokuSolved:
                            removeNumber(d, row, col)
            else:
                placeNextNumbers(row, col)

        for i in range(N):
            for j in range(N):
                if board[i][j] != '.':
                    placeNumber(int(board[i][j]), i, j)
        backtrack(0, 0)
```

### 🐍 Python 2: New sol Bitmask+Backtracking|Beats 100% — [`Solution0037_SudokuSolver_Approach2.py`](./Solution0037_SudokuSolver_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This solution is different from the old ones 2 years ago.
During this time period, LC added more testcases to make old solutions slow; so make a new one by using bitmask & not using the solution for [LC 36](https://leetcode.com/problems/valid-sudoku/solutions/7136621/bitset-vs-bool-array-vs-hashsetbeats-100-nai4/)
[Please turn on the English subtitles if necessary]
A 0ms code is added thanks to comments from @Kostiantyn Lazukin & @xxxxkav
**Approach**

<!-- Describe your approach to solving the problem. -->
1. No need to construct a function like `isValid` to check 27 conditions; insteadly use bitmask `unsigned Row[9]={0};
    unsigned Col[9]={0};
    unsigned Block[9]={0};` Using `isValid` it needs to test numbers 1-9 & to backtrack, but using bitmask can reduce the times of testings.
2. Define the function `set3Cond(int i, int j,  int x)` to update the bitmasks as follows

3. define the function `setup(vector<vector<char>>& board)` to setup for `(i, j)`: if `board[i][j]=='.'` add the pair `(i, j)` to `uncertain`; otherwise `set3Cond(i, j, c-'1')`
4. Use recursive DFS way to define the backtracking function `bool solve(vector<vector<char>>& board, int idx)`
    - `idx` is the index for `uncertain`
    - base case: `idx==uncertain.size()`  return true
    - let `[i, j]=uncertain[idx]`, `bidx=(i/3)*3 +j/3`; let the bitmask `notMask=~(Row[i]|Col[j]|Block[bidx]) & 0b111111111` which denotes the bitmask for possible candidate for filling numbers
    - let `Bit` denote the most significant bit of  `notMask`
    -  the key loop is as follows (but if the loop is through return false)

5. in `solveSudoku(vector<vector<char>>& board)` proceed

6. Python code is added.
7. Thanks to comments by @Kostiantyn Lazukin & @xxxxkav . Add a C++ by using MRV (Minimum Remaining Values) which runs in 0ms
**Old solutions**

Old solutions [ref](https://leetcode.com/problems/sudoku-solver/solutions/3622243/beats-99-27-c-c-solves-via-backtracking-bool-arrays-in-3-ms/)
[Please turn on the English subtitle]
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(9^{81})$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(27+|uncertain|)$
**Code|9ms Beats 98.17%**

**Old solutions use valid checking |C++ 379ms|C 198ms**

**Code using MVR optimization|0ms**

_Explanation source: [original post](https://leetcode.com/problems/sudoku-solver/solutions/7139967/)_

```python
class Solution0037_SudokuSolver_Approach2:
    def solveSudoku(self, board: List[List[str]]) -> None:
        """
        Do not return anything, modify board in-place instead.
        """
        Row, Col, Block=[0]*9, [0]*9, [0]*9
        uncertain=[]
        def set3Cond(i, j, x):
            x2=1<<x
            Row[i]|=x2
            Col[j]|=x2
            Block[(i//3)*3 +j//3]|=x2
        def setup():
            for i, row in enumerate(board):
                for j, c in enumerate(row):
                    if c=='.':
                        uncertain.append((i, j))
                    else:
                        set3Cond(i, j, ord(c)-ord('1'))
        def solve(idx):
            if idx==len(uncertain): return True
            i, j=uncertain[idx]
            bidx=(i//3)*3+j//3
            notMask=~(Row[i]|Col[j]|Block[bidx]) & 0b111111111
            while notMask:
                x=notMask.bit_length()-1
                Bit=1<<x
                board[i][j]=chr(ord('1')+x)
                Row[i]|=Bit
                Col[j]|=Bit
                Block[bidx]|=Bit
                if solve(idx+1): return True
                board[i][j]='.'
                Row[i]^=Bit
                Col[j]^=Bit
                Block[bidx]^=Bit
                notMask^=Bit
            return False
        setup()
        solve(0)
```

### 🐍 Python 3: Beats 100% ⚡🔥 | Easy-to-Understand 🧠 | Backtracking + Optimized Bitmask 💡 — [`Solution0037_SudokuSolver_Approach3.py`](./Solution0037_SudokuSolver_Approach3.py)

#### 📝 Explanation

**Contents**

* [Intuition](#intuition)
* [Approach 1: Basic Backtracking](#approach-1-basic-backtracking)
* [Code for Approach 1](#code-for-approach-1)
* [Approach 2: Optimized Bitmask + MRV](#approach-2-optimized-bitmask--mrv)
* [Code for Approach 2](#code-for-approach-2)
* [Comparing Approaches](#comparing-approaches)

---

**Intuition**

We need to solve a Sudoku puzzle. A Sudoku is a 9x9 grid where every row, every column, and every 3x3 subgrid must contain digits **1 to 9** exactly once. Empty cells are marked with a dot (`.`).

The challenge is to fill all the empty cells such that the final board follows Sudoku rules. There can be multiple ways to approach this problem:

1. **A basic approach using backtracking** : where we try numbers one by one in each empty cell and check validity recursively.
2. **An optimized approach using Bitmasking + MRV (Minimum Remaining Values)** : where we prune the search space using bit operations and heuristics to solve faster.

We’ll explore both approaches step by step.

---

**Approach 1: Basic Backtracking**

**Key Idea**

This is the classic recursive solution:

* We write **two functions**:

  * One function to attempt solving the board recursively.
  * One helper function to check whether placing a digit in a particular cell is valid (i.e., it doesn’t violate Sudoku rules).
* For each empty cell, we try all possible digits (1 to 9).
* If the placement is valid, we move to the next cell.
* If later we get stuck, we backtrack (remove the digit) and try the next possibility.
* Eventually, the recursion fills the board.

**Steps**

1. **Scan the board**: Find the next empty cell.
2. **Try digits 1–9**: For each digit:

   * Check if placing it is valid (no duplicates in row, column, sub-box).
   * If valid, place the digit and recurse.
   * If recursion succeeds, puzzle is solved.
   * Otherwise, backtrack (reset the cell to empty).
3. **End condition**: If no empty cells are left, the puzzle is solved.

---

**Code for Approach 1**

---

**Approach 2: Optimized Bitmask + MRV**

**Why This Approach?**

While backtracking works, it can be slow because we try digits blindly. We need smarter pruning:

* **Bitmasking** lets us represent which numbers are already used in a row, column, or box using just an integer.
* **MRV heuristic** (Minimum Remaining Values) chooses the most constrained cell first, the one with the fewest possible options, reducing unnecessary branching.
* **Backtracking** is still used, but with these optimizations, it becomes significantly faster.

**Key Ideas**

1. **Bitmask Representation**

   * Each row, column, and box has a 9-bit integer.
   * Example: `010011001` → digits {1,4,5,7} are already used.
   * Checking availability becomes a bitwise AND operation.

2. **MRV (Minimum Remaining Values)**

   * Always pick the empty cell with the least number of possible candidates.
   * This reduces search depth drastically.

3. **Recursive Backtracking**

   * Still recursive, but each recursive step is now highly optimized.

**Steps**

1. Initialize masks for rows, columns, and boxes.
2. Store empty cells in a list.
3. For each recursive step:

   * Pick the cell with **minimum candidates**.
   * Try filling with each possible number (from bitmask).
   * Update masks and recurse.
   * If stuck, undo the placement (backtrack).
4. End when all empty cells are filled.

---

**Code for Approach 2**

---

**Comparing Approaches**

| Aspect                     | Approach 1: Basic Backtracking           | Approach 2: Bitmask + MRV                     |
| -------------------------- | ---------------------------------------- | --------------------------------------------- |
| **Time Complexity**        | Exponential in worst case                | Much faster in practice due to pruning        |
| **Space Complexity**       | O(1) extra (besides recursion)           | O(1) extra (bitmasks + recursion)             |
| **Ease of Implementation** | Easier, straightforward recursion        | Harder, requires bit manipulation             |
| **Use Case**               | Great for interviews, quick to implement | Great for performance-critical Sudoku solvers |
| **Readability**            | Very clear                               | Less clear (more mathy)                       |

**Which One to Use?**

* **In interviews**: Go with **Approach 1** first (simple backtracking). It shows clarity and correctness.
* **If asked about optimization**: Mention **Approach 2** and explain bitmasking + MRV.
* **In practice (real solvers/competitions)**: Use **Approach 2** for efficiency.

_Explanation source: [original post](https://leetcode.com/problems/sudoku-solver/solutions/7140352/)_

```python
class Solution0037_SudokuSolver_Approach3:
    def solveSudoku(self, board: List[List[str]]) -> None:
        def isValid(board, row, col, c):
            for i in range(9):
                if board[row][i] == c: return False
                if board[i][col] == c: return False
                if board[3 * (row // 3) + i // 3][3 * (col // 3) + i % 3] == c: 
                    return False
            return True

        def solve(board):
            for i in range(9):
                for j in range(9):
                    if board[i][j] == '.':
                        for c in map(str, range(1, 10)):
                            if isValid(board, i, j, c):
                                board[i][j] = c
                                if solve(board): return True
                                board[i][j] = '.'
                        return False
            return True

        solve(board)
```
