[← Back to topic](../../branch_and_bound_README.md)

# N Queen Problem Using Branch And Bound (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/n-queen-problem-using-branch-and-bound/](https://www.geeksforgeeks.org/n-queen-problem-using-branch-and-bound/)

---

The ****N queens puzzle**** is the problem of placing N [chess](https://en.wikipedia.org/wiki/Chess) [queens](https://en.wikipedia.org/wiki/Queen_%28chess%29) on an N×N chessboard so that no two queens threaten each other. Thus, a solution requires that no two queens share the same row, column, or diagonal.

The backtracking Algorithm for N-Queen is already discussed [here](https://www.geeksforgeeks.org/dsa/n-queen-problem-backtracking-3/). In a backtracking solution, we backtrack when we hit a dead end. _****In Branch and Bound solution, after building a partial solution, we figure out that there is no point going any deeper as we are going to hit a dead end****_ __.__

Let’s begin by describing the backtracking solution. “The idea is to place queens one by one in different columns, starting from the leftmost column. When we place a queen in a column, we check for clashes with already placed queens. In the current column, if we find a row for which there is no clash, we mark this row and column as part of the solution. If we do not find such a row due to clashes, then we backtrack and return false.”

![NQueen](../java/images/gfg_2153_n_queen_problem_using_branch_and_bound_diagram_1.jpg)

![Placing 1st queen on \(3, 0\) and 2nd queen on \(5, 1\)](../java/images/gfg_2153_n_queen_problem_using_branch_and_bound_diagram_2.jpg)Placing 1st queen on (3, 0) and 2nd queen on (5, 1)

  1. For the 1st Queen, there are total 8 possibilities as we can place 1st Queen in any row of first column. Let’s place Queen 1 on row 3.
  2. After placing 1st Queen, there are 7 possibilities left for the 2nd Queen. But wait, we don't really have 7 possibilities. We cannot place Queen 2 on rows 2, 3 or 4 as those cells are under attack from Queen 1. So, Queen 2 has only 8 - 3 = 5 valid positions left.
  3. After picking a position for Queen 2, Queen 3 has even fewer options as most of the cells in its column are under attack from the first 2 Queens.

We need to figure out an efficient way of keeping track of which cells are under attack. In previous solution we kept an 8­-by­-8 Boolean matrix and update it each time we placed a queen, but that required linear time to update as we need to check for safe cells.  
Basically, we have to ensure 4 things:   
1\. No two queens share a column.   
2\. No two queens share a row.   
3\. No two queens share a top-right to left-bottom diagonal.   
4\. No two queens share a top-left to bottom-right diagonal.

Number 1 is automatic because of the way we store the solution. For number 2, 3 and 4, we can perform updates in O(1) time. The idea is to keep ****three Boolean arrays that tell us which rows and which diagonals are occupied****.

Lets do some pre-processing first. Let’s create two N x N matrix one for / diagonal and other one for \ diagonal. Let’s call them slashCode and backslashCode respectively. The trick is to fill them in such a way that two queens sharing a same /­diagonal will have the same value in matrix slashCode, and if they share same \­diagonal, they will have the same value in backslashCode matrix.  
For an N x N matrix, fill slashCode and backslashCode matrix using below formula -  
slashCode[row][col] = row + col   
backslashCode[row][col] = row – col + (N-1)

Using above formula will result in below matrices   

![NQueen2](../java/images/gfg_2153_n_queen_problem_using_branch_and_bound_diagram_3.jpg)

  

![NQueen2](../java/images/gfg_2153_n_queen_problem_using_branch_and_bound_diagram_4.jpg)

  
The 'N - 1' in the backslash code is there to ensure that the codes are never negative because we will be using the codes as indices in an array.  
Now before we place queen i on row j, we first check whether row j is used (use an array to store row info). Then we check whether slash code ( j + i ) or backslash code ( j - i + 7 ) are used (keep two arrays that will tell us which diagonals are occupied). If yes, then we have to try a different location for queen i. If not, then we mark the row and the two diagonals as used and recurse on queen i + 1. After the recursive call returns and before we try another position for queen i, we need to reset the row, slash code and backslash code as unused again, like in the code from the previous notes.

Below is the implementation of above idea – 

This code Takes the Dynamic Input:

****Input:****

Enter the no of rows for the square Board : 8

****Output :****

****The time and space complexity of the N-Queen problem solver implemented in the provided code are:****

****Time Complexity:**** The time complexity of the solver algorithm is O(N!), where N is the number of rows and columns in the square board. This is because for each column, the algorithm tries to place a queen in each row and then recursively tries to place the queens in the remaining columns. The number of possible combinations of queen placements in the board is N! since there can be only one queen in each row and each column.

****Space Complexity:**** The space complexity of the solver algorithm is O(N^2), where N is the number of rows and columns in the square board. This is because we are using a 2D vector to represent the board, which takes up N^2 space. Additionally, we are using three boolean arrays to keep track of the occupied rows and diagonals, which take up 2N-1 space each. Therefore, the total space complexity is O(N^2 + 6N - 3), which is equivalent to O(N^2).  
********

---

## Python Solutions

### Approach 1 — [`Solution2153_NQueenProblemUsingBranchAndBound.py`](./Solution2153_NQueenProblemUsingBranchAndBound.py)

```python
# The N queens puzzle is the problem of placing N chess queens on an NxN chessboard so that no two
# queens threaten each other. Thus, a solution requires that no two queens share the same row, column,
# or diagonal.
# The backtracking Algorithm for N-Queen is already discussed here. In a backtracking solution, we
# backtrack when we hit a dead end. In Branch and Bound solution, after building a partial solution,
# we figure out that there is no point going any deeper as we are going to hit a dead end.
# Let's begin by describing the backtracking solution. "The idea is to place queens one by one in
# different columns, starting from the leftmost column. When we place a queen in a column, we check
# for clashes with already placed queens. In the current column, if we find a row for which there is
# no clash, we mark this row and column as part of the solution. If we do not find such a row due to
# clashes, then we backtrack and return false."
# For the 1st Queen, there are total 8 possibilities as we can place 1st Queen in any row of first
# column. Let's place Queen 1 on row 3.
# After placing 1st Queen, there are 7 possibilities left for the 2nd Queen. But wait, we don't really
# have 7 possibilities. We cannot place Queen 2 on rows 2, 3 or 4 as those cells are under attack from
# Queen 1. So, Queen 2 has only 8 - 3 = 5 valid positions left.
# After picking a position for Queen 2, Queen 3 has even fewer options as most of the cells in its
# column are under attack from the first 2 Queens.
# We need to figure out an efficient way of keeping track of which cells are under attack. In previous
# solution we kept an 8-by-8 Boolean matrix and update it each time we placed a queen, but that
# required linear time to update as we need to check for safe cells.Basically, we have to ensure 4
# things: 1. No two queens share a column. 2. No two queens share a row. 3. No two queens share a top-
# right to left-bottom diagonal. 4. No two queens share a top-left to bottom-right diagonal.
# Number 1 is automatic because of the way we store the solution. For number 2, 3 and 4, we can
# perform updates in O(1) time. The idea is to keep three Boolean arrays that tell us which rows and
# which diagonals are occupied.
# Lets do some pre-processing first. Let's create two N x N matrix one for / diagonal and other one
# for \ diagonal. Let's call them slashCode and backslashCode respectively. The trick is to fill them
# in such a way that two queens sharing a same /diagonal will have the same value in matrix slashCode,
# and if they share same \diagonal, they will have the same value in backslashCode matrix.For an N x N
# matrix, fill slashCode and backslashCode matrix using below formula -slashCode[row][col] = row + col
# backslashCode[row][col] = row - col + (N-1)
# Using above formula will result in below matrices
# The 'N - 1' in the backslash code is there to ensure that the codes are never negative because we
# will be using the codes as indices in an array.Now before we place queen i on row j, we first check
# whether row j is used (use an array to store row info). Then we check whether slash code ( j + i )
# or backslash code ( j - i + 7 ) are used (keep two arrays that will tell us which diagonals are
# occupied). If yes, then we have to try a different location for queen i. If not, then we mark the
# row and the two diagonals as used and recurse on queen i + 1. After the recursive call returns and
# before we try another position for queen i, we need to reset the row, slash code and backslash code
# as unused again, like in the code from the previous notes.
# Below is the implementation of above idea -
# This code Takes the Dynamic Input:
# Input:
# Enter the no of rows for the square Board : 8
# Output :
# The time and space complexity of the N-Queen problem solver implemented in the provided code are:
# Time Complexity: The time complexity of the solver algorithm is O(N!), where N is the number of rows
# and columns in the square board. This is because for each column, the algorithm tries to place a
# queen in each row and then recursively tries to place the queens in the remaining columns. The
# number of possible combinations of queen placements in the board is N! since there can be only one
# queen in each row and each column.
# Space Complexity: The space complexity of the solver algorithm is O(N^2), where N is the number of
# rows and columns in the square board. This is because we are using a 2D vector to represent the
# board, which takes up N^2 space. Additionally, we are using three boolean arrays to keep track of
# the occupied rows and diagonals, which take up 2N-1 space each. Therefore, the total space
# complexity is O(N^2 + 6N - 3), which is equivalent to O(N^2).

""" Python3 program to solve N Queen Problem 
using Branch or Bound """

N = 8

""" A utility function to print solution """
def printSolution(board):
    for i in range(N):
        for j in range(N):
            print(board[i][j], end = " ")
        print()

""" A Optimized function to check if 
a queen can be placed on board[row][col] """
def isSafe(row, col, slashCode, backslashCode, 
           rowLookup, slashCodeLookup, 
                       backslashCodeLookup):
    if (slashCodeLookup[slashCode[row][col]] or
        backslashCodeLookup[backslashCode[row][col]] or
        rowLookup[row]):
        return False
    return True

""" A recursive utility function 
   to solve N Queen problem """
def solveNQueensUtil(board, col, slashCode, backslashCode, 
                     rowLookup, slashCodeLookup,
                     backslashCodeLookup):

    """ base case: If all queens are 
       placed then return True """
    if(col >= N):
        return True
    for i in range(N):
        if(isSafe(i, col, slashCode, backslashCode, 
                  rowLookup, slashCodeLookup,
                  backslashCodeLookup)):

            """ Place this queen in board[i][col] """
            board[i][col] = 1
            rowLookup[i] = True
            slashCodeLookup[slashCode[i][col]] = True
            backslashCodeLookup[backslashCode[i][col]] = True

            """ recur to place rest of the queens """
            if(solveNQueensUtil(board, col + 1, 
                                slashCode, backslashCode, 
                                rowLookup, slashCodeLookup, 
                                backslashCodeLookup)):
                return True

            """ If placing queen in board[i][col] 
            doesn't lead to a solution,then backtrack """

            """ Remove queen from board[i][col] """
            board[i][col] = 0
            rowLookup[i] = False
            slashCodeLookup[slashCode[i][col]] = False
            backslashCodeLookup[backslashCode[i][col]] = False

    """ If queen can not be place in any row in 
    this column col then return False """
    return False

""" This function solves the N Queen problem using 
Branch or Bound. It mainly uses solveNQueensUtil()to 
solve the problem. It returns False if queens 
cannot be placed,otherwise return True or 
prints placement of queens in the form of 1s. 
Please note that there may be more than one 
solutions,this function prints one of the 
feasible solutions."""
def solveNQueens():
    board = [[0 for i in range(N)] 
                for j in range(N)]

    # helper matrices 
    slashCode = [[0 for i in range(N)] 
                    for j in range(N)]
    backslashCode = [[0 for i in range(N)] 
                        for j in range(N)]

    # arrays to tell us which rows are occupied 
    rowLookup = [False] * N

    # keep two arrays to tell us 
    # which diagonals are occupied 
    x = 2 * N - 1
    slashCodeLookup = [False] * x
    backslashCodeLookup = [False] * x

    # initialize helper matrices 
    for rr in range(N):
        for cc in range(N):
            slashCode[rr][cc] = rr + cc
            backslashCode[rr][cc] = rr - cc + 7

    if(solveNQueensUtil(board, 0, slashCode, backslashCode, 
                        rowLookup, slashCodeLookup, 
                        backslashCodeLookup) == False):
        print("Solution does not exist")
        return False

    # solution found 
    printSolution(board)
    return True

# Driver Code
solveNQueens()

# This code is contributed by SHUBHAMSINGH10
```

## Tests

- [`Solution2153_NQueenProblemUsingBranchAndBound_test.py`](../../../../../../test/python/branch_and_bound/gfg_2153_n_queen_problem_using_branch_and_bound/Solution2153_NQueenProblemUsingBranchAndBound_test.py)
