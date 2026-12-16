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

    for i in range(rows):
        for j in range(cols):
            if mat[i][j] == 1:

                # Replace all the zeros in jth column by -1
                for idx in range(rows):
                    if mat[idx][j] == 0:
                        mat[idx][j] = -1

                # Replace all the zeros in ith row by -1
                for idx in range(cols):
                    if mat[i][idx] == 0:
                        mat[i][idx] = -1

    # Replace all the -1 by 1
    for i in range(rows):
        for j in range(cols):
            if mat[i][j] == -1:
                mat[i][j] = 1


# Driver code
mat = [
    [1, 0, 0, 1],
    [0, 0, 1, 0],
    [0, 0, 0, 0]
]

booleanMatrix(mat)

for row in mat:
    print(*row)
