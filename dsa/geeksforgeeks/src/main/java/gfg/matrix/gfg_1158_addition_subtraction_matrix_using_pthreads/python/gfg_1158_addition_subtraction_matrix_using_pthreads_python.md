[← Back to topic](../../matrix_README.md)

# Addition Subtraction Matrix Using Pthreads (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/addition-subtraction-matrix-using-pthreads/](https://www.geeksforgeeks.org/addition-subtraction-matrix-using-pthreads/)

---

Addition or Subtraction of matrices takes ****O(n^2)**** time without threads but using threads we don't reduce the time complexity of the program we divide the task into core like if we have 4 core then divide the matrix into 4 part and each core take one part of the matrix and compute the operations and finally when each task is complete then all 4 thread join the main program and show final output. ****Note -**** This method only works when we have more than one CPU core if we have only one core the Don't create the thread because we divide the task and perform on only one CPU so it is waste of time to dividing a task and then compute. ![](../java/images/gfg_1158_addition_subtraction_matrix_using_pthreads_diagram_1.png)

****Examples:****
    
    
    ****Input :****  
      
     Matrix A:  
    3 7 3 6   
    9 2 0 3   
    0 2 1 7   
    2 2 7 9   
      
    Matrix B:  
    6 5 5 2   
    1 7 9 6   
    6 6 8 9   
    0 3 5 2   
      
    ****Output :****  
      
     Sum of Matrix A and B:  
    9   12   8   8     
    10   9   9   9     
    6   8   9   16     
    2   5   12   11     
      
    Subtraction of Matrix A and B:  
    -3   2  -2   4     
     8  -5  -9  -3     
    -6  -4  -7  -2     
     2  -1   2   7 

****Code -**** It is advised to execute the program in Linux based system. 

  
**Output**

---

## Python Solutions

### Approach 1 — [`Solution1158_AdditionSubtractionMatrixUsingPthreads.py`](./Solution1158_AdditionSubtractionMatrixUsingPthreads.py)

```python
# Addition or Subtraction of matrices takes O(n^2) time without threads but using threads we don't
# reduce the time complexity of the program we divide the task into core like if we have 4 core then
# divide the matrix into 4 part and each core take one part of the matrix and compute the operations
# and finally when each task is complete then all 4 thread join the main program and show final
# output. Note -This method only works when we have more than one CPU core if we have only one core
# the Don't create the thread because we divide the task and perform on only one CPU so it is waste of
# time to dividing a task and then compute.
# Examples:
# Input : Matrix A:3 7 3 6 9 2 0 3 0 2 1 7 2 2 7 9 Matrix B:6 5 5 2 1 7 9 6 6 6 8 9 0 3 5 2 Output
# :Sum of Matrix A and B:9   12   8   8   10   9   9   9   6   8   9   16   2   5   12   11
# Subtraction of Matrix A and B:-3   2  -2   4    8  -5  -9  -3   -6  -4  -7  -2    2  -1   2   7
# Code - It is advised to execute the program in Linux based system.

# Python3 Program to find sum of array
# using multi-threading
from threading import Thread

# Size of Matrix
MAX = 4
# Maximum number of threads
MAX_THREAD = 4

# matAdd and matSub to store results
matAdd = [[0 for i in range(MAX)] for j in range(MAX)]
matSub = [[0 for i in range(MAX)] for j in range(MAX)]
step_add, step_sub = 0, 0

# Function to print matrix in readable format


def printMatrix(mat):
    for row in mat:
        print(row)
    print()


# Function to perform matrix subtraction
def Subtraction():
    global step_sub
    index = step_sub
    step_sub += 1
    # Each thread computes 1/4th of matrix addition
    start, end = int(index*(MAX/4)), int((index+1)*(MAX/4))
    for i in range(start, end):
        for j in range(0, MAX):
            matSub[i][j] = matA[i][j] - matB[i][j]


# Function to perform matrix Addition
def Addition():
    global step_add
    index = step_add
    step_add += 1
    # Each thread computes 1/4th of matrix addition
    start, end = int(index*(MAX/4)), int((index+1)*(MAX/4))
    for i in range(start, end):
        for j in range(0, MAX):
            matAdd[i][j] = matA[i][j] + matB[i][j]


if __name__ == "__main__":
            # matrix A used for muliplication
    matA = [[3, 7, 3, 6],
            [9, 2, 0, 3],
            [0, 2, 1, 7],
            [2, 2, 7, 9]]

    # matrix B used for multiplication
    matB = [[6, 5, 5, 2],
            [1, 7, 9, 6],
            [6, 6, 8, 9],
            [0, 3, 5, 2]]

    print("Matrix A:")
    printMatrix(matA)
    print("Matrix B:")
    printMatrix(matB)
    # Creating list of size MAX_THREAD
    add_thread = list(range(MAX_THREAD))
    sub_thread = list(range(MAX_THREAD))
    # Creating MAX_THEAD number of threads
    for i in range(MAX_THREAD):
        add_thread[i] = Thread(target=Addition)
        add_thread[i].start()
        sub_thread[i] = Thread(target=Subtraction)
        sub_thread[i].start()

    # Waiting for all threads to finish
    for i in range(MAX_THREAD):
        add_thread[i].join()
        sub_thread[i].join()

    # Printing the resultant matrices
    print("Sum of Matrix A and B:")
    printMatrix(matAdd)
    print("Subtraction of Matrix A and B")
    printMatrix(matSub)
```

## Tests

- [`Solution1158_AdditionSubtractionMatrixUsingPthreads_test.py`](../../../../../../test/python/matrix/gfg_1158_addition_subtraction_matrix_using_pthreads/Solution1158_AdditionSubtractionMatrixUsingPthreads_test.py)
