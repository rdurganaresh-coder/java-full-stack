[← Back to topic](../../matrix_README.md)

# A Square Matrix As Sum Of Symmetric And Skew Symmetric Matrices (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/a-square-matrix-as-sum-of-symmetric-and-skew-symmetric-matrices/](https://www.geeksforgeeks.org/a-square-matrix-as-sum-of-symmetric-and-skew-symmetric-matrices/)

---

Let ****A**** be a square matrix with all real number entries. Find two ****symmetric matrix P**** and ****skew symmetric matrix Q**** such that P + Q = A.

****Symmetric Matrix:-**** A square matrix is said to be symmetric matrix if the transpose of the matrix is same as the original matrix.   
****Skew Symmetric Matrix:-**** A square matrix is said to be skew symmetric matrix if the negative transpose of matrix is same as the original matrix.

****Examples :****
    
    
    Input :  
              {{ 2, -2, -4},  
         mat=  {-1,  3,  4},  
               { 1, -2, -3}};  
    Output :  
    Symmetric matrix-  
            2  -1.5 -1.5  
          -1.5   3    1  
          -1.5   1   -3  
    Skew Symmetric Matrix-  
           0 -0.5 -2.5  
         0.5   0   3  
         2.5  -3   0  
    Explanation : The first matrix is symmetric as  
    transpose of it is same as the given matrix. The  
    second matrix is Skew Symmetric as negative transpose  
    is same as this matrix. Also sum of the two matrices  
    is same as mat[][].  
      
      
    Input:  
              {{5, 6, 8},  
         mat = {3, 4, 9},  
               {7, 2, 3}};  
    Output :  
    Symmetric matrix-  
           5   4.5   7.5  
          4.5   4    5.5  
          7.5  5.5    3  
    Skew Symmetric Matrix-  
          0   1.5   0.5  
        -1.5   0    3.5  
        -0.5 -3.5    0

Let A be a square matrix, then   
****A = (1/2)*(A + A') + (1/2)*(A - A')**** Where A' is the transpose matrix of A. In the above formula ****(1/2)*(A + A')**** represents ****symmetric matrix**** and ****(1/2)*(A - A')**** represents ****skew symmetric matrix****. If we take a closer look, we can notice that the two matrices are [symmetric and skew symmetric](https://www.geeksforgeeks.org/maths/what-is-symmetric-matrix-and-skew-symmetric-matrix/) (We are basically distributing half of two cell values to both). 

****Implementation:****

  
**Output**

****Time Complexity:**** ****O(N*N)**** , as nested loops are used  
****Auxiliary Space:**** ****O(N*N)**** , as extra space of (N*N) is used to create matrix

---

## Python Solutions

### Approach 1 — [`Solution1157_ASquareMatrixAsSumOfSymmetricAndSkewSymmetricMatrices.py`](./Solution1157_ASquareMatrixAsSumOfSymmetricAndSkewSymmetricMatrices.py)

```python
# Let A be a square matrix with all real number entries. Find two symmetric matrix P and skew
# symmetric matrix Q such that P + Q = A.
# Symmetric Matrix:- A square matrix is said to be symmetric matrix if the transpose of the matrix is
# same as the original matrix. Skew Symmetric Matrix:- A square matrix is said to be skew symmetric
# matrix if the negative transpose of matrix is same as the original matrix.
# Examples :
# Input :          [[ 2, -2, -4],     mat=  [-1,  3,  4],           [ 1, -2, -3]];Output :Symmetric
# matrix-        2  -1.5 -1.5      -1.5   3    1      -1.5   1   -3Skew Symmetric Matrix-       0 -0.5
# -2.5     0.5   0   3     2.5  -3   0Explanation : The first matrix is symmetric astranspose of it is
# same as the given matrix. Thesecond matrix is Skew Symmetric as negative transposeis same as this
# matrix. Also sum of the two matricesis same as mat.Input:          [[5, 6, 8],     mat = [3, 4, 9],
# [7, 2, 3]];Output :Symmetric matrix-       5   4.5   7.5      4.5   4    5.5      7.5  5.5    3Skew
# Symmetric Matrix-      0   1.5   0.5    -1.5   0    3.5    -0.5 -3.5    0
# Let A be a square matrix, then A = (1/2)*(A + A') + (1/2)*(A - A') Where A' is the transpose matrix
# of A. In the above formula (1/2)*(A + A') represents symmetric matrix and (1/2)*(A - A') represents
# skew symmetric matrix. If we take a closer look, we can notice that the two matrices are symmetric
# and skew symmetric (We are basically distributing half of two cell values to both).
# Implementation:
# Time Complexity: O(N*N), as nested loops are usedAuxiliary Space: O(N*N), as extra space of (N*N) is
# used to create matrix

# Python3 program to distribute a 
# square matrix into symmetric
# and skew symmetric matrix.
N = 3;

def printMatrix(mat):

    for i in range(N):
        for j in range(N):
            print(mat[i][j], end = " ");
        print("");

def printDistribution(mat):

    # tr is the transpose
    # of matrix mat.
    tr = [[0 for x in range(N)] 
             for y in range(N)];

    # Find transpose of matrix.
    for i in range(N):
        for j in range(N):
            tr[i][j] = mat[j][i];

    # Declare two square 
    # matrix symm and
    # skewsymm of size N.
    symm = [[0 for x in range(N)] 
               for y in range(N)] ;
    skewsymm = [[0 for x in range(N)] 
                   for y in range(N)];

    # Loop to find symmetric 
    # and skew symmetric and 
    # store it into symm and 
    # skewsymm matrix.
    for i in range(N):
        for j in range(N): 
            symm[i][j] = (mat[i][j] + tr[i][j]) / 2;
            skewsymm[i][j] = (mat[i][j] - tr[i][j]) / 2;

    print("Symmetric matrix-");
    printMatrix(symm);

    print("Skew Symmetric matrix");
    printMatrix(skewsymm);

# Driver Code

# mat is the N * N 
# square matrix.
mat = [[2, -2, -4], [-1, 3, 4], [1, -2, -3]];
printDistribution(mat);

# This code is contributed by mits.
```

## Tests

- [`Solution1157_ASquareMatrixAsSumOfSymmetricAndSkewSymmetricMatrices_test.py`](../../../../../../test/python/matrix/gfg_1157_a_square_matrix_as_sum_of_symmetric_and_skew_symmetric_matrices/Solution1157_ASquareMatrixAsSumOfSymmetricAndSkewSymmetricMatrices_test.py)
