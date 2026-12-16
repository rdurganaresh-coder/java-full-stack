# Problem: N Queen Problem Backtracking 3
# Source: https://www.geeksforgeeks.org/n-queen-problem-backtracking-3/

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
