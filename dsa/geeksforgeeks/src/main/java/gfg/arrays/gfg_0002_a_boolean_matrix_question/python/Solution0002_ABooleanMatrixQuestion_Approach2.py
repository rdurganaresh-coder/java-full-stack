# Problem: A Boolean Matrix Question
# Source: https://www.geeksforgeeks.org/a-boolean-matrix-question/

# Given a boolean matrix mat[][] where each cell contains either 0 or 1, modify the matrix such that
# if a matrix cell mat[i][j] is 1 then all the cells in its ith row and jth column will become 1.
# Examples:
# Input: mat= [[1, 0],                            [0, 0]]Output: [[1, 1],              [1, 0]]
# Input: mat= [[1, 0, 0, 1],                            [0, 0, 1, 0],                           [0, 0,
# 0, 0]]Output: [[1, 1, 1, 1],               [1, 1, 1, 1],              [1, 0, 1, 1]]
# Table of Content
# [Naive Approach] - Marking the Matrix - O((n x m) x (n+m)) Time and O(1) Space
# [Better Approach] - Extra Space - O(n x m) Time and O(n + m) Space
# [Expected Approach] - Without  Extra Space - O(n x m) Time and O(1) Space

def booleanMatrix(mat):
    rows = len(mat)
    cols = len(mat[0])

    # Arrays to keep track of rows and columns to be updated
    rowMarker = [False] * rows
    colMarker = [False] * cols

    # First pass: Mark the rows and columns to be updated
    for i in range(rows):
        for j in range(cols):
            if mat[i][j] == 1:
                rowMarker[i] = True
                colMarker[j] = True

    # Second pass: Update the matrix
    for i in range(rows):
        for j in range(cols):
            if rowMarker[i] or colMarker[j]:
                mat[i][j] = 1

if __name__ == "__main__":
    arr = [[1, 0, 0, 1],
           [0, 0, 1, 0],
           [0, 0, 0, 0]]
    booleanMatrix(arr)
    for row in arr:
        print(" ".join(map(str, row)))
