[← Back to topic](../../matrix_README.md)

# Bisymmetric Matrix (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/bisymmetric-matrix/](https://www.geeksforgeeks.org/bisymmetric-matrix/)

---

A [Bisymmetric matrix ](https://en.wikipedia.org/wiki/Bisymmetric_matrix)is a square matrix that is symmetric about both of its main diagonals. Given a matrix of size **n x n**. The task is to check if it is bisymmetric or not.

**Examples :**
    
    
    **Input :** n = 3, m[][] = { { 1, 2, 3 },
                             { 2, 5, 2 },
                             { 3, 2, 1 } };
                     
    **Output :** Yes
    Given matrix is symmetric along both the diagonal.
    
    **Input :** n = 3, m[][] = { { 1, 2, 3 },
                             { 9, 5, 2 },
                             { 3, 2, 1 } };
    **Output :** No

The idea is to check if the given matrix is symmetric along both the diagonal or not. For diagonal from top-left to bottom-right, check if element at m[i][j] is equal to m[j][i]. For diagonal from top-right to bottom-left, check if element at m[i][j] is equal to m[n - j - 1][n - i - 1].  
If both the above condition is true, then the given matrix is Bisymmetric matrix, otherwise not. 

**Implementation:**

  
**Output**

---

## Python Solutions

### Approach 1 — [`Solution1160_BisymmetricMatrix.py`](./Solution1160_BisymmetricMatrix.py)

```python
# A Bisymmetric matrix is a square matrix that is symmetric about both of its main diagonals. Given a
# matrix of size n x n. The task is to check if it is bisymmetric or not.
# Examples :
# Input : n = 3, m = [ [ 1, 2, 3 ],
#                          { 2, 5, 2 },
#                          { 3, 2, 1 } };
#
# Output : Yes
# Given matrix is symmetric along both the diagonal.
#
# Input : n = 3, m = [ [ 1, 2, 3 ],
#                          { 9, 5, 2 },
#                          { 3, 2, 1 } };
# Output : No
# The idea is to check if the given matrix is symmetric along both the diagonal or not. For diagonal
# from top-left to bottom-right, check if element at m[i][j] is equal to m[j][i]. For diagonal from
# top-right to bottom-left, check if element at m[i][j] is equal to m[n - j - 1][n - i - 1].If both
# the above condition is true, then the given matrix is Bisymmetric matrix, otherwise not.
# Implementation:

# Python3 Program to check if a
# given matrix is Bisymmetric
# matrix

# Return if the given matrix
# is Bisymmetric matrix
def checkBisymmetric(m, n) :

    # Checking Across 
    # Forward Diagonal
    for i in range(0, n) :
        for j in range(0, i) : 
            # check if corresponding 
            # position element are equal.
            if (m[i][j] != m[j][i]) : 
                return false             

    # Backward Diagonal
    for i in range(0, n) : 
        # for each column, 
        # upto main diagonal
        for j in range(0, n - i) : 

            # check if corresponding 
            # position element are 
            # equal.
            if (m[i][j] != 
             m[n - j - 1][n - i - 1]) :
                return False
    return True;

# Driven Code
n = 3;
m = [[ 1, 2, 3 ],
     [ 2, 5, 2 ],
     [ 3, 2, 1 ]]

if(checkBisymmetric(m, n)) :
    print ("Yes") 
else :
    print ("No")

# This code is contributed by 
# Manish Shaw (manishshaw1)
```

## Tests

- [`Solution1160_BisymmetricMatrix_test.py`](../../../../../../test/python/matrix/gfg_1160_bisymmetric_matrix/Solution1160_BisymmetricMatrix_test.py)
