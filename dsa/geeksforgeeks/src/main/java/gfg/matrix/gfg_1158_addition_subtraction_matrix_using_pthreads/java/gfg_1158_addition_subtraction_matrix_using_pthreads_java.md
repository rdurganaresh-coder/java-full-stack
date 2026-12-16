[← Back to topic](../../matrix_README.md)

# Addition Subtraction Matrix Using Pthreads (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/addition-subtraction-matrix-using-pthreads/](https://www.geeksforgeeks.org/addition-subtraction-matrix-using-pthreads/)

---

Addition or Subtraction of matrices takes ****O(n^2)**** time without threads but using threads we don't reduce the time complexity of the program we divide the task into core like if we have 4 core then divide the matrix into 4 part and each core take one part of the matrix and compute the operations and finally when each task is complete then all 4 thread join the main program and show final output. ****Note -**** This method only works when we have more than one CPU core if we have only one core the Don't create the thread because we divide the task and perform on only one CPU so it is waste of time to dividing a task and then compute. ![](./images/gfg_1158_addition_subtraction_matrix_using_pthreads_diagram_1.png)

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

## Java Solutions

### Approach 1 — [`Solution1158_AdditionSubtractionMatrixUsingPthreads.java`](./Solution1158_AdditionSubtractionMatrixUsingPthreads.java)

```java
import java.util.*;
// Java code addition

import java.util.concurrent.*;

public class Solution1158_AdditionSubtractionMatrixUsingPthreads {
    // Size of Matrix
    final static int MAX = 4;

    // matrix A used for muliplication
    static int[][] matA = { { 3, 7, 3, 6 },
                            { 9, 2, 0, 3 },
                            { 0, 2, 1, 7 },
                            { 2, 2, 7, 9 } };

    // matrix B used for multiplication
    static int[][] matB = { { 6, 5, 5, 2 },
                            { 1, 7, 9, 6 },
                            { 6, 6, 8, 9 },
                            { 0, 3, 5, 2 } };

    // matAdd and matSub to store results
    static int[][] matAdd = new int[MAX][MAX];
    static int[][] matSub = new int[MAX][MAX];

    // Function to print matrix in readable format
    static void printMatrix(int[][] mat)
    {
        for (int i = 0; i < MAX; i++) {
            for (int j = 0; j < MAX; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // Function to perform matrix subtraction
    static void subtract(int i)
    {
        // Each thread computes 1/4th of matrix addition
        int start = i * (MAX / 4);
        int end = (i + 1) * (MAX / 4);
        for (int j = start; j < end; j++) {
            for (int k = 0; k < MAX; k++) {
                matSub[j][k] = matA[j][k] - matB[j][k];
            }
        }
    }

    // Function to perform matrix Addition
    static void add(int i)
    {
        // Each thread computes 1/4th of matrix addition
        int start = i * (MAX / 4);
        int end = (i + 1) * (MAX / 4);
        for (int j = start; j < end; j++) {
            for (int k = 0; k < MAX; k++) {
                matAdd[j][k] = matA[j][k] + matB[j][k];
            }
        }
    }

    public static void main(String[] args)
    {
        System.out.println("Matrix A:");
        printMatrix(matA);
        System.out.println("Matrix B:");
        printMatrix(matB);

        // Creating MAX_THEAD number of threads
        ExecutorService executor
            = Executors.newFixedThreadPool(4);
        for (int i = 0; i < 4; i++) {
            int finalI = i;
            executor.submit(() -> {
                subtract(finalI);
                add(finalI);
            });
        }

        // Waiting for all threads to finish
        executor.shutdown();
        while (!executor.isTerminated()) {
            // wait for all threads to complete
        }

        // Printing the resultant matrices
        System.out.println("Sum of Matrix A and B:");
        printMatrix(matAdd);
        System.out.println(
            "Subtraction of Matrix A and B:");
        printMatrix(matSub);
    }
}

// The code is contributed by Nidhi goel.
```

## Tests

- [`Solution1158_AdditionSubtractionMatrixUsingPthreadsTest.java`](../../../../../../test/java/gfg/matrix/gfg_1158_addition_subtraction_matrix_using_pthreads/java/Solution1158_AdditionSubtractionMatrixUsingPthreadsTest.java)
