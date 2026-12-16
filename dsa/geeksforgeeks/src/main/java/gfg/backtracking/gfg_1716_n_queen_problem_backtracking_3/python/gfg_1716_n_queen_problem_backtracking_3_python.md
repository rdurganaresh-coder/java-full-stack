[← Back to topic](../../backtracking_README.md)

# N Queen Problem Backtracking 3 (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/n-queen-problem-backtracking-3/](https://www.geeksforgeeks.org/n-queen-problem-backtracking-3/)

---

Given a number n, place n queens on an n×n chessboard so that no two attack each other (same row, column, or diagonal). Return all valid arrangements, where each solution shows the column position of the queen in each row.

****Examples:****

> ****Input:**** n = 4  
> ****Output:**** [[2, 4, 1, 3], [3, 1, 4, 2]]  
> ****Explanation:**** We mainly print column numbers (from first to last row) of every possible configuration.
> 
> ![puzzle_for_four_alternating_knights_2](../java/images/gfg_1716_n_queen_problem_backtracking_3_diagram_1.webp)
> 
> ****Input:**** n = 3  
> ****Output:****[]  
> ****Explanation:**** There are no possible solutions for n = 3

[Try It Yourself![redirect icon](../java/images/gfg_1716_n_queen_problem_backtracking_3_diagram_2.svg)](https://www.geeksforgeeks.org/problems/n-queen-problem0315/1)

Table of Content

  * [Naive Approach] - Using Backtracking
  * [Expected Approach 1] Backtracking with Hashing 
  * [Expected Approach 2] Backtracking with Bit-masking - O(n!) Time and O(n) Space

### [Naive Approach] - Using Backtracking

> Use backtracking to place queens row by row, checking if each position is safe. If safe, place the queen and move to the next row; otherwise, backtrack and try another position. Store the solution when all queens are placed.

![nqueens](../java/images/gfg_1716_n_queen_problem_backtracking_3_diagram_3.webp)

  
**Output**

Time Complexity: O(n!)  
We try placing queens in different positions, and choices reduce at each step due to conflicts.  
Auxiliary Space: O(n^2)  
We use an n × n board and recursion stack for backtracking.

### [Expected Approach 1] Backtracking with Hashing 

> This is mainly an optimization over the above approach, we optimize the isSafe() by using three arrays to track occupied columns and diagonals. 
> 
> A position is considered valid only if its column and both diagonals are free. When placing a queen, mark these arrays, and while backtracking, unmark them. This allows checking safe positions in constant time O(1).

  
**Output**

Time Complexity: O(n!) – we try placing a queen in every row recursively, pruning invalid positions using the arrays.  
Auxiliary Space: O(n)

### [Expected Approach 2] Backtracking with Bit-masking - O(n!) Time and O(n) Space

> This is a further optimization for small board sizes. The idea is to use three variables to track occupied rows and diagonals. 
> 
> At each step, use bit operations to quickly find safe positions. Place a queen, update the variables, and move forward; if no position works, backtrack and try other options until all solutions are found.

  
**Output**

---

## Python Solutions

### Approach 1 — [`Solution1716_NQueenProblemBacktracking3_Approach1.py`](./Solution1716_NQueenProblemBacktracking3_Approach1.py)

```python
# Given a number n, place n queens on an nxn chessboard so that no two attack each other (same row,
# column, or diagonal). Return all valid arrangements, where each solution shows the column position
# of the queen in each row.
# Examples:
# Input:  n = 4Output: [[2, 4, 1, 3], [3, 1, 4, 2]]Explanation:  We mainly print column numbers (from
# first to last row) of every possible configuration.
# Input: n = 3Output: Explanation: There are no possible solutions for n = 3
# Table of Content
# [Naive Approach] - Using Backtracking
# [Expected Approach 1] Backtracking with Hashing
# [Expected Approach 2] Backtracking with Bit-masking - O(n!) Time and O(n) Space

def isSafe(mat, row, col):
    n = len(mat)

    # Check this col on upper side
    for i in range(row):
        if mat[i][col]:
            return 0

    # Check upper diagonal on left side
    i, j = row - 1, col - 1
    while i >= 0 and j >= 0:
        if mat[i][j]:
            return 0
        i -= 1
        j -= 1

    # Check upper diagonal on right side
    i, j = row - 1, col + 1
    while i >= 0 and j < n:
        if mat[i][j]:
            return 0
        i -= 1
        j += 1

    return 1

# Recursive function to place queens
def placeQueens(row, mat, result):
    n = len(mat)

    # base case: If all queens are placed
    if row == n:

        # store current solution
        ans = []
        for i in range(n):
            for j in range(n):
                if mat[i][j]:
                    ans.append(j + 1)
        result.append(ans)
        return

    # Consider the row and try placing
    # queen in all columns one by one
    for i in range(n):

        # Check if the queen can be placed
        if isSafe(mat, row, i):
            mat[row][i] = 1
            placeQueens(row + 1, mat, result)

            # backtrack
            mat[row][i] = 0

# Function to find all solutions
def nQueen(n):

    # Initialize the board
    mat = [[0] * n for _ in range(n)]
    result = []

    # Place queens
    placeQueens(0, mat, result)

    return result

if __name__ == "__main__":
    n = 4
    result = nQueen(n)
    for ans in result:
        print(" ".join(map(str, ans)))
```

### Approach 2 — [`Solution1716_NQueenProblemBacktracking3_Approach2.py`](./Solution1716_NQueenProblemBacktracking3_Approach2.py)

```python
# Given a number n, place n queens on an nxn chessboard so that no two attack each other (same row,
# column, or diagonal). Return all valid arrangements, where each solution shows the column position
# of the queen in each row.
# Examples:
# Input:  n = 4Output: [[2, 4, 1, 3], [3, 1, 4, 2]]Explanation:  We mainly print column numbers (from
# first to last row) of every possible configuration.
# Input: n = 3Output: Explanation: There are no possible solutions for n = 3
# Table of Content
# [Naive Approach] - Using Backtracking
# [Expected Approach 1] Backtracking with Hashing
# [Expected Approach 2] Backtracking with Bit-masking - O(n!) Time and O(n) Space

# Recursive function to place queens
def placeQueens(i, cols, leftDiagonal, rightDiagonal, cur, result):
    n = len(cols)

    # base case: If all queens are placed
    if i == n:
        result.append(cur[:])
        return

    # Consider the row and try placing
    # queen in all columns one by one
    for j in range(n):

        # Check if the queen can be placed
        if cols[j] or rightDiagonal[i + j] or leftDiagonal[i - j + n - 1]:
            continue

        # mark the cell occupied
        cols[j] = 1
        rightDiagonal[i + j] = 1
        leftDiagonal[i - j + n - 1] = 1
        cur.append(j + 1)

        placeQueens(i + 1, cols, leftDiagonal, rightDiagonal, cur, result)

        # remove the queen from current cell
        cur.pop()
        cols[j] = 0
        rightDiagonal[i + j] = 0
        leftDiagonal[i - j + n - 1] = 0


# Function to find the solution
# to the N-Queens problem
def nQueen(n):

    # array to mark the occupied cells
    cols = [0] * n
    leftDiagonal = [0] * (2 * n)
    rightDiagonal = [0] * (2 * n)
    cur = []
    result = []

    # Place queens
    placeQueens(0, cols, leftDiagonal, rightDiagonal, cur, result)

    return result


if __name__ == "__main__":
    n = 4
    ans = nQueen(n)
    for a in ans:
        print(" ".join(map(str, a)))
```

### Approach 3 — [`Solution1716_NQueenProblemBacktracking3_Approach3.py`](./Solution1716_NQueenProblemBacktracking3_Approach3.py)

```python
# Given a number n, place n queens on an nxn chessboard so that no two attack each other (same row,
# column, or diagonal). Return all valid arrangements, where each solution shows the column position
# of the queen in each row.
# Examples:
# Input:  n = 4Output: [[2, 4, 1, 3], [3, 1, 4, 2]]Explanation:  We mainly print column numbers (from
# first to last row) of every possible configuration.
# Input: n = 3Output: Explanation: There are no possible solutions for n = 3
# Table of Content
# [Naive Approach] - Using Backtracking
# [Expected Approach 1] Backtracking with Hashing
# [Expected Approach 2] Backtracking with Bit-masking - O(n!) Time and O(n) Space

# Function to check if the current placement is safe
def isSafe(row, col, rows, ld, rd, n):
    return not ((rows >> row) & 1) and \
  		   not ((ld >> (row + col)) & 1) and \
           not ((rd >> (row - col + n)) & 1)

# Recursive function to generate all possible permutations
def nQueenUtil(col, n, board, res, rows, ld, rd):

    # If all queens are placed, add into res
    if col > n:
        res.append(board[:])
        return

    # Try placing a queen in each row
    # of the current column
    for row in range(1, n + 1):

        # Check if it's safe to place the queen
        if isSafe(row, col, rows, ld, rd, n):

            # Place the queen
            board.append(row)

            # Recur to place the next queen
            nQueenUtil(col + 1, n, board, res, 
                rows | (1 << row), (ld | (1 << (row + col))), 
                (rd | (1 << (row - col + n))))

            # Backtrack: remove the queen
            board.pop()

# Main function to find all distinct 
# res to the n-queens puzzle
def nQueen(n):
    res = []

    # Current board configuration
    board = []

    # Start solving from the first column
    nQueenUtil(1, n, board, res, 0, 0, 0)
    return res

if __name__ == "__main__":
    n = 4
    res = nQueen(n)

    for solution in res:
        print("[", end="")
        for j in range(n):
            print(solution[j], end="")
            if j != n - 1:
                print(" ", end="")
        print("]")
```

## Tests

- [`Solution1716_NQueenProblemBacktracking3_Approach1_test.py`](../../../../../../test/python/backtracking/gfg_1716_n_queen_problem_backtracking_3/Solution1716_NQueenProblemBacktracking3_Approach1_test.py)
- [`Solution1716_NQueenProblemBacktracking3_Approach2_test.py`](../../../../../../test/python/backtracking/gfg_1716_n_queen_problem_backtracking_3/Solution1716_NQueenProblemBacktracking3_Approach2_test.py)
- [`Solution1716_NQueenProblemBacktracking3_Approach3_test.py`](../../../../../../test/python/backtracking/gfg_1716_n_queen_problem_backtracking_3/Solution1716_NQueenProblemBacktracking3_Approach3_test.py)
