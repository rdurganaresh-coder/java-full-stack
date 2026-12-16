[← Back to topic](../../backtracking_README.md)

# 8 Queen Problem (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/8-queen-problem/](https://www.geeksforgeeks.org/8-queen-problem/)

---

Given an 8x8 chessboard, the task is to place 8 queens on the board such that no 2 queens threaten each other. Return a matrix of size 8x8, where 1 represents queen and 0 represents an empty position. 

![ApronusDiagram1595653398](./images/gfg_1717_8_queen_problem_diagram_1.png)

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

## Java Solutions

### Approach 1 — [`Solution1717_Problem8QueenProblem_Approach1.java`](./Solution1717_Problem8QueenProblem_Approach1.java)

```java
// Java program to implement 8 queen problem
import java.util.*;

public class Solution1717_Problem8QueenProblem_Approach1 {

    // Function to check if it is safe to place
    // the queen at board[row][col]
    static boolean isSafe(int[][] mat, int row, int col) {
        int n = mat.length;
        int i, j;

        // Check this col on upper side
        for (i = 0; i < row; i++)
            if (mat[i][col] == 1)
                return false;

        // Check upper diagonal on left side
        for (i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--)
            if (mat[i][j] == 1)
                return false;

        // Check upper diagonal on right side
        for (i = row - 1, j = col + 1; j < n && i >= 0; i--, j++)
            if (mat[i][j] == 1)
                return false;

        return true;
    }

    static boolean placeQueens(int row, int[][] mat) {
        int n = mat.length;

        // base case: If all queens are placed
        // then return true 
        if (row == n) return true;

        // Consider the row and try placing
        // queen in all columns one by one
        for (int i = 0; i < n; i++) {

            // Check if the queen can be placed
            if (isSafe(mat, row, i)) {
                mat[row][i] = 1;
                if (placeQueens(row + 1, mat))
                    return true;
                mat[row][i] = 0;
            }
        }
        return false;
    }

    // Function to find the solution
    // to the 8-Queens problem
    static int[][] queens() {
        int n = 8;

        // Initialize the board
        int[][] mat = new int[n][n];

        placeQueens(0, mat);

        return mat;
    }

    public static void main(String[] args) {
        int[][] res = queens();
        for (int[] v : res) {
            for (int square : v) {
                System.out.print(square + " ");
            }
            System.out.println();
        }
    }
}
```

### Approach 2 — [`Solution1717_Problem8QueenProblem_Approach2.java`](./Solution1717_Problem8QueenProblem_Approach2.java)

```java
import java.util.*;
public class Solution1717_Problem8QueenProblem_Approach2   { 

      // Function to check if it is safe to place 
      // the queen at board[row][col] 
      static   bool   isSafe ( int [,]   mat ,   int   row ,   int   col )   { 
          int   n   =   mat . GetLength ( 0 ); 
          int   i ,   j ; 

          // Check this col on upper side 
          for   ( i   =   0 ;   i   <   row ;   i ++ ) 
              if   ( mat [ i ,   col ]   ==   1 ) 
                  return   false ; 

          // Check upper diagonal on left side 
          for   ( i   =   row   -   1 ,   j   =   col   -   1 ;   i   >=   0   &&   j   >=   0 ;   i -- ,   j -- ) 
              if   ( mat [ i ,   j ]   ==   1 ) 
                  return   false ; 

          // Check upper diagonal on right side 
          for   ( i   =   row   -   1 ,   j   =   col   +   1 ;   j   <   n   &&   i   >=   0 ;   i -- ,   j ++ ) 
              if   ( mat [ i ,   j ]   ==   1 ) 
                  return   false ; 

          return   true ; 
      } 

      static   bool   placeQueens ( int   row ,   int [,]   mat )   { 
          int   n   =   mat . GetLength ( 0 ); 

          // base case: If all queens are placed 
          // then return true  
          if   ( row   ==   n )   return   true ; 

          // Consider the row and try placing 
          // queen in all columns one by one 
          for   ( int   i   =   0 ;   i   <   n ;   i ++ )   { 

              // Check if the queen can be placed 
              if   ( isSafe ( mat ,   row ,   i ))   { 
                  mat [ row ,   i ]   =   1 ; 
                  if   ( placeQueens ( row   +   1 ,   mat )) 
                      return   true ; 
                  mat [ row ,   i ]   =   0 ; 
              } 
          } 
          return   false ; 
      } 

      // Function to find the solution 
      // to the 8-Queens problem 
      static   int [,]   queens ()   { 
          int   n   =   8 ; 

          // Initialize the board 
          int [,]   mat   =   new   int [ n ,   n ]; 

          placeQueens ( 0 ,   mat ); 

          return   mat ; 
      } 

      static   void   Main ()   { 
          int [,]   res   =   queens (); 
          int   n   =   res . GetLength ( 0 ); 
          for   ( int   i   =   0 ;   i   <   n ;   i ++ )   { 
              for   ( int   j   =   0 ;   j   <   n ;   j ++ )   { 
                  Console . Write ( res [ i ,   j ]   +   " " ); 
              } 
              Console . WriteLine (); 
          } 
      } 
 }
```

## Tests

- [`Solution1717_Problem8QueenProblem_Approach1Test.java`](../../../../../../test/java/gfg/backtracking/gfg_1717_8_queen_problem/java/Solution1717_Problem8QueenProblem_Approach1Test.java)
- [`Solution1717_Problem8QueenProblem_Approach2Test.java`](../../../../../../test/java/gfg/backtracking/gfg_1717_8_queen_problem/java/Solution1717_Problem8QueenProblem_Approach2Test.java)
