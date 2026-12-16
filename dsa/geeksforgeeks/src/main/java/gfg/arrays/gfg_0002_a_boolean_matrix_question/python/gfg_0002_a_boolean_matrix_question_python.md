[← Back to topic](../../arrays_README.md)

# A Boolean Matrix Question (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/a-boolean-matrix-question/](https://www.geeksforgeeks.org/a-boolean-matrix-question/)

---

Given a boolean matrix ****mat[][]**** where each cell contains either 0 or 1, modify the matrix such that if a matrix cell mat[i][j] is 1 then all the cells in its ****i********th************ row and ****j********th************ column will become 1.

****Examples:****

> ****Input:**** mat[][]****=**** [[1, 0],  
>  [0, 0]]  
> ****Output:**** [[1, 1],  
>  [1, 0]]
> 
> ****Input: mat[][]=**** [[1, 0, 0, 1],  
>  [0, 0, 1, 0],  
>  [0, 0, 0, 0]]  
> ****Output:**** [[1, 1, 1, 1],  
>  [1, 1, 1, 1],  
>  [1, 0, 1, 1]]

[Try It Yourself![redirect icon](../java/images/gfg_0002_a_boolean_matrix_question_diagram_1.svg)](https://www.geeksforgeeks.org/problems/boolean-matrix-problem-1587115620/1)

Table of Content

  * [Naive Approach] - Marking the Matrix - O((n × m) × (n+m)) Time and O(1) Space
  * [Better Approach] - Extra Space - O(n × m) Time and O(n + m) Space
  * [Expected Approach] - Without Extra Space - O(n × m) Time and O(1) Space

### [Naive Approach] - Marking the Matrix - O((n × m) × (n+m)) Time and O(1) Space

> Assuming all the elements in the matrix are non-negative, traverse through the matrix. 
> 
>   * If you find an element with the value 1, change all the zeros in its row and column to -1. 
>   * The reason for using -1 instead of 1 is to avoid affecting other rows and columns during the traversal.
>   * Finally traverse through the matrix again and if an element is -1 change it to 1.
> 

  
**Output**

### [Better Approach] - Extra Space - O(n × m) Time and O(n + m) Space

> The idea is to use two temporary arrays, rowMarker[] and colMarker[], to keep track of which rows and columns need to be updated. 

Following are the steps for this approach

  * Create two temporary arrays rowMarker[] and colMarker[]. Initialize all values of rowMarker[] and colMarker[] as 0. 
  * Traverse the input matrix mat[][]. If you finds mat[i][j] as 1, then mark rowMarker[i] and colMarker[j] as true. 
  * Traverse the input matrix mat[][] again. For each entry mat[i][j], check the values of rowMarker[i] and colMarker[j]. If any of the two values (rowMarker[i] or colMarker[j]) is true, then mark mat[i][j] as 1.

  
**Output**

### [Expected Approach] - Without Extra Space - O(n × m) Time and O(1) Space

> Instead of two auxiliary arrays, we use the first row and first column of the matrix for the same work. 

  * During the second traversal, updating the first row or first column too early may affect the remaining cells. Therefore, we traverse the matrix in reverse order to avoid incorrect updates. 
  * Since `mat[0][0]` is common to both the first row and first column, we use a ****s**** eparate variable `col0` to track whether the first column should be updated. The value of `mat[0][0]` is used to determine whether the first row should be updated. 
  * Finally, traverse the matrix from bottom-right to top-left. For each cell, if `mat[i][0] == 1` or `mat[0][j] == 1`, set `mat[i][j] = 1`; otherwise, leave it unchanged.

  
**Output**

---

## Python Solutions

### Approach 1 — [`Solution0002_ABooleanMatrixQuestion_Approach1.py`](./Solution0002_ABooleanMatrixQuestion_Approach1.py)

```python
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
```

### Approach 2 — [`Solution0002_ABooleanMatrixQuestion_Approach2.py`](./Solution0002_ABooleanMatrixQuestion_Approach2.py)

```python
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
```

### Approach 3 — [`Solution0002_ABooleanMatrixQuestion_Approach3.py`](./Solution0002_ABooleanMatrixQuestion_Approach3.py)

```python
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
    col0 = 0
    rows = len(mat)
    cols = len(mat[0])

    # Step 1: Mark the first row and column
    # if there is a 1 in the matrix
    for i in range(rows):

        # Check if 0th column contains 1
        if mat[i][0] == 1:
            col0 = 1  
        for j in range(1, cols):
            if mat[i][j] == 1:
                mat[i][0] = 1  
                mat[0][j] = 1  

    # Step 2: Traverse the matrix in reverse
    # direction and update values
    for i in range(rows - 1, -1, -1):
        for j in range(cols - 1, 0, -1):
            if mat[i][0] == 1 or mat[0][j] == 1:
                mat[i][j] = 1  
        if col0 == 1:
            mat[i][0] = 1 

if __name__ == "__main__":
    arr = [
        [1, 0, 0, 1],
        [0, 0, 1, 0],
        [0, 0, 0, 0]
    ]

    booleanMatrix(arr)

    for row in arr:
        print(" ".join(map(str, row)))
```

## Tests

- [`Solution0002_ABooleanMatrixQuestion_Approach1_test.py`](../../../../../../test/python/arrays/gfg_0002_a_boolean_matrix_question/Solution0002_ABooleanMatrixQuestion_Approach1_test.py)
- [`Solution0002_ABooleanMatrixQuestion_Approach2_test.py`](../../../../../../test/python/arrays/gfg_0002_a_boolean_matrix_question/Solution0002_ABooleanMatrixQuestion_Approach2_test.py)
- [`Solution0002_ABooleanMatrixQuestion_Approach3_test.py`](../../../../../../test/python/arrays/gfg_0002_a_boolean_matrix_question/Solution0002_ABooleanMatrixQuestion_Approach3_test.py)
