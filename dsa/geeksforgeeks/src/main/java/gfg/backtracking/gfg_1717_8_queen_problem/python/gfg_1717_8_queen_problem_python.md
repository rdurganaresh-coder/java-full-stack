[← Back to topic](../../backtracking_README.md)

# 8 Queen Problem (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/8-queen-problem/](https://www.geeksforgeeks.org/8-queen-problem/)

---

Given an 8x8 chessboard, the task is to place 8 queens on the board such that no 2 queens threaten each other. Return a matrix of size 8x8, where 1 represents queen and 0 represents an empty position. 

![ApronusDiagram1595653398](../java/images/gfg_1717_8_queen_problem_diagram_1.png)

****Approach:****

> The idea is to use backtracking to place the queens one by one on the board. Starting from the first row, we try placing queens in different columns and check if it's safe (not under attack from previously placed queens). If a safe position is found, we move to the next row. If at any point no safe position exists in a row, we backtrack to the previous row and try a different column placement. This recursive approach systematically explores all possible configurations until a valid solution is found.

Step by step approach:

  1. Initialize an empty 8×8 chessboard with all positions set to 0.
  2. Start with the first row (row 0) and try placing a queen in each column.
  3. For each placement, check if the position is safe (not attacked by any previously placed queen). A position is unsafe if another queen is in the same column or on the same diagonal.
  4. If a safe position is found, place the queen (set position to 1) and recursively try to place queens in subsequent rows. Otherwise, backtrack by removing the queen and trying the next column.
  5. If all rows are successfully filled (8 queens placed), a valid solution is found.

  
**Output**

****Related Articles:****

  * [ N Queen Problem](https://www.geeksforgeeks.org/dsa/n-queen-problem-backtracking-3/)
  * [N Queen Problem using Branch And Bound](https://www.geeksforgeeks.org/dsa/n-queen-problem-using-branch-and-bound/)

---

## Python Solutions

### Approach 1 — [`Solution1717_Problem8QueenProblem.py`](./Solution1717_Problem8QueenProblem.py)

```python
# Given an 8x8 chessboard, the task is to place 8 queens on the board such that no 2 queens threaten
# each other. Return a matrix of size 8x8, where 1 represents queen and 0 represents an empty
# position.
# Approach:
# The idea is to use backtracking to place the queens one by one on the board. Starting from the first
# row, we try placing queens in different columns and check if it's safe (not under attack from
# previously placed queens). If a safe position is found, we move to the next row. If at any point no
# safe position exists in a row, we backtrack to the previous row and try a different column
# placement. This recursive approach systematically explores all possible configurations until a valid
# solution is found.
# Step by step approach:
# Initialize an empty 8x8 chessboard with all positions set to 0.
# Start with the first row (row 0) and try placing a queen in each column.
# For each placement, check if the position is safe (not attacked by any previously placed queen). A
# position is unsafe if another queen is in the same column or on the same diagonal.
# If a safe position is found, place the queen (set position to 1) and recursively try to place queens
# in subsequent rows. Otherwise, backtrack by removing the queen and trying the next column.
# If all rows are successfully filled (8 queens placed), a valid solution is found.
# Related Articles:
# N Queen Problem
# N Queen Problem using Branch And Bound

# Python program to implement 8 queen problem

# Function to check if it is safe to place
# the queen at board[row][col]
def isSafe(mat, row, col):
    n = len(mat)

    # Check this col on upper side
    for i in range(row):
        if mat[i][col]:
            return False

    # Check upper diagonal on left side
    i, j = row - 1, col - 1
    while i >= 0 and j >= 0:
        if mat[i][j]:
            return False
        i -= 1
        j -= 1

    # Check upper diagonal on right side
    i, j = row - 1, col + 1
    while i >= 0 and j < n:
        if mat[i][j]:
            return False
        i -= 1
        j += 1

    return True

def placeQueens(row, mat):
    n = len(mat)

    # base case: If all queens are placed
    # then return true 
    if row == n:
        return True

    # Consider the row and try placing
    # queen in all columns one by one
    for i in range(n):

        # Check if the queen can be placed
        if isSafe(mat, row, i):
            mat[row][i] = 1
            if placeQueens(row + 1, mat):
                return True
            mat[row][i] = 0
    return False

# Function to find the solution
# to the 8-Queens problem
def queens():
    n = 8

    # Initialize the board
    mat = [[0] * n for _ in range(n)]

    placeQueens(0, mat)

    return mat

if __name__ == "__main__":
    res = queens()
    for v in res:
        print(" ".join(map(str, v)))
```

## Tests

- [`Solution1717_Problem8QueenProblem_test.py`](../../../../../../test/python/backtracking/gfg_1717_8_queen_problem/Solution1717_Problem8QueenProblem_test.py)
