[← Back to topic](../../backtracking_README.md)

# N Queen Problem Backtracking 3 (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/n-queen-problem-backtracking-3/](https://www.geeksforgeeks.org/n-queen-problem-backtracking-3/)

---

Given a number n, place n queens on an n×n chessboard so that no two attack each other (same row, column, or diagonal). Return all valid arrangements, where each solution shows the column position of the queen in each row.

****Examples:****

> ****Input:**** n = 4  
> ****Output:**** [[2, 4, 1, 3], [3, 1, 4, 2]]  
> ****Explanation:**** We mainly print column numbers (from first to last row) of every possible configuration.
> 
> ![puzzle_for_four_alternating_knights_2](./images/gfg_1716_n_queen_problem_backtracking_3_diagram_1.webp)
> 
> ****Input:**** n = 3  
> ****Output:****[]  
> ****Explanation:**** There are no possible solutions for n = 3

[Try It Yourself![redirect icon](./images/gfg_1716_n_queen_problem_backtracking_3_diagram_2.svg)](https://www.geeksforgeeks.org/problems/n-queen-problem0315/1)

Table of Content

  * [Naive Approach] - Using Backtracking
  * [Expected Approach 1] Backtracking with Hashing 
  * [Expected Approach 2] Backtracking with Bit-masking - O(n!) Time and O(n) Space

### [Naive Approach] - Using Backtracking

> Use backtracking to place queens row by row, checking if each position is safe. If safe, place the queen and move to the next row; otherwise, backtrack and try another position. Store the solution when all queens are placed.

![nqueens](./images/gfg_1716_n_queen_problem_backtracking_3_diagram_3.webp)

  
**Output**

Time Complexity: O(n!)  
We try placing queens in different positions, and choices reduce at each step due to conflicts.  
Auxiliary Space: O(n^2)  
We use an n × n board and recursion stack for backtracking.

### [Expected Approach 1] Backtracking with Hashing 

> This is mainly an optimization over the above approach, we optimize the isSafe() by using three arrays to track occupied columns and diagonals. 
> 
> A position is considered valid only if its column and both diagonals are free. When placing a queen, mark these arrays, and while backtracking, unmark them. This allows checking safe positions in constant time O(1).

  
**Output**

Time Complexity: O(n!) – we try placing a queen in every row recursively, pruning invalid positions using the arrays.  
Auxiliary Space: O(n)

### [Expected Approach 2] Backtracking with Bit-masking - O(n!) Time and O(n) Space

> This is a further optimization for small board sizes. The idea is to use three variables to track occupied rows and diagonals. 
> 
> At each step, use bit operations to quickly find safe positions. Place a queen, update the variables, and move forward; if no position works, backtrack and try other options until all solutions are found.

  
**Output**

---

## Java Solutions

### Approach 1 — [`Solution1716_NQueenProblemBacktracking3_Approach1.java`](./Solution1716_NQueenProblemBacktracking3_Approach1.java)

```java
import java.util.*;
import java.util.ArrayList;

public class Solution1716_NQueenProblemBacktracking3_Approach1 {

    // Function to check if it is safe to place
    static int isSafe(int[][] mat, int row, int col) {
        int n = mat.length;
        int i, j;

        // Check this col on upper side
        for (i = 0; i < row; i++)
            if (mat[i][col] == 1)
                return 0;

        // Check upper diagonal on left side
        for (i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--)
            if (mat[i][j] == 1)
                return 0;

        // Check upper diagonal on right side
        for (i = row - 1, j = col + 1; j < n && i >= 0; i--, j++)
            if (mat[i][j] == 1)
                return 0;

        return 1;
    }

    // Recursive function to place queens
    static void placeQueens(int row, int[][] mat, 
                ArrayList<ArrayList<Integer>> result) {
        int n = mat.length;

        // base case: If all queens are placed
        if (row == n) {

            // store current solution
            ArrayList<Integer> ans = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (mat[i][j] == 1) {
                        ans.add(j + 1);
                    }
                }
            }
            result.add(ans);
            return;
        }

        // Consider the row and try placing
        // queen in all columns one by one
        for (int i = 0; i < n; i++) {

            // Check if the queen can be placed
            if (isSafe(mat, row, i) == 1) {
                mat[row][i] = 1;
                placeQueens(row + 1, mat, result);

                // backtrack
                mat[row][i] = 0;
            }
        }
    }

    // Function to find all solutions
    static ArrayList<ArrayList<Integer>> nQueen(int n) {

        // Initialize the board
        int[][] mat = new int[n][n];
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        // Place queens
        placeQueens(0, mat, result);

        return result;
    }

    public static void main(String[] args) {
        int n = 4;
        ArrayList<ArrayList<Integer>> result = nQueen(n);
        for (ArrayList<Integer> ans : result) {
            for (int i : ans) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
```

### Approach 2 — [`Solution1716_NQueenProblemBacktracking3_Approach2.java`](./Solution1716_NQueenProblemBacktracking3_Approach2.java)

```java
import java.util.*;
import java.util.ArrayList;

public class Solution1716_NQueenProblemBacktracking3_Approach2 {

    // Recursive function to place queens
    static void placeQueens(int i, int[] cols, int[] leftDiagonal,
                                   int[] rightDiagonal, ArrayList<Integer> cur,
                                   ArrayList<ArrayList<Integer>> result) {
        int n = cols.length;

        // base case: If all queens are placed
        if (i == n) {
            result.add(new ArrayList<>(cur));
            return;
        }

        // Consider the row and try placing
        // queen in all columns one by one
        for (int j = 0; j < n; j++) {

            // Check if the queen can be placed
            if (cols[j] == 1 || rightDiagonal[i + j] == 1 ||
                leftDiagonal[i - j + n - 1] == 1)
                continue;

            // mark the cell occupied
            cols[j] = 1;
            rightDiagonal[i + j] = 1;
            leftDiagonal[i - j + n - 1] = 1;
            cur.add(j + 1);

            placeQueens(i + 1, cols, leftDiagonal, rightDiagonal, cur, result);

            // remove the queen from current cell
            cur.remove(cur.size() - 1);
            cols[j] = 0;
            rightDiagonal[i + j] = 0;
            leftDiagonal[i - j + n - 1] = 0;
        }
    }

    // Function to find the solution
    // to the N-Queens problem
    static ArrayList<ArrayList<Integer>> nQueen(int n) {

        // array to mark the occupied cells
        int[] cols = new int[n];
        int[] leftDiagonal = new int[n * 2];
        int[] rightDiagonal = new int[n * 2];
        ArrayList<Integer> cur = new ArrayList<>();
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        // Place queens
        placeQueens(0, cols, leftDiagonal, rightDiagonal, cur, result);

        return result;
    }

    public static void main(String[] args) {
        int n = 4;
        ArrayList<ArrayList<Integer>> ans = nQueen(n);
        for (ArrayList<Integer> a : ans) {
            for (int i : a) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
```

### Approach 3 — [`Solution1716_NQueenProblemBacktracking3_Approach3.java`](./Solution1716_NQueenProblemBacktracking3_Approach3.java)

```java
import java.util.*;

public class Solution1716_NQueenProblemBacktracking3_Approach3 {

    // Function to check if the current placement is safe
    static boolean isSafe(int row, int col, int rows, int ld, int rd, int n) {
        return !(((rows >> row) & 1) == 1) && !(((ld >> (row + col)) & 1) == 1) 
                && !(((rd >> (row - col + n)) & 1) == 1);
    }

    // Recursive function to generate all possible permutations
    static void nQueenUtil(int col, int n, ArrayList<Integer> board, 
        ArrayList<ArrayList<Integer>> res, int rows, int ld, int rd) {

        // If all queens are placed, add into res
        if (col > n) {
            res.add(new ArrayList<>(board));
            return;
        }

        // Try placing a queen in each row
        // of the current column
        for (int row = 1; row <= n; ++row) {

            // Check if it's safe to place the queen
            if (isSafe(row, col, rows, ld, rd, n)) {

                // Place the queen
                board.add(row);

                // Recur to place the next queen
                nQueenUtil(col + 1, n, board, res, 
                    rows | (1 << row), (ld | (1 << (row + col))), 
                    (rd | (1 << (row - col + n))));

                // Backtrack: remove the queen
                board.remove(board.size() - 1);
            }
        }
    }

    // Main function to find all distinct 
    // res to the n-queens puzzle
    static ArrayList<ArrayList<Integer>> nQueen(int n) {
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();

        // Current board configuration
        ArrayList<Integer> board = new ArrayList<>();

        // Start solving from the first column
        nQueenUtil(1, n, board, res, 0, 0, 0);
        return res;
    }

    public static void main(String[] args) {
        int n = 4;
        ArrayList<ArrayList<Integer>> res = nQueen(n);

        for (ArrayList<Integer> solution : res) {
            System.out.print("[");
            for (int j = 0; j < n; ++j) {
                System.out.print(solution.get(j));
                if (j != n - 1) System.out.print(" ");
            }
            System.out.println("]");
        }
    }
}
```

### Approach 4 — [`Solution1716_NQueenProblemBacktracking3_Approach4.java`](./Solution1716_NQueenProblemBacktracking3_Approach4.java)

```java
import java.util.*;
public class Solution1716_NQueenProblemBacktracking3_Approach4   { 
      
      // Function to check if it is safe to place 
      static   int   isSafe ( int [,]   mat ,   int   row ,   int   col )   { 
          int   n   =   mat . GetLength ( 0 ); 
          int   i ,   j ; 

          // Check this col on upper side 
          for   ( i   =   0 ;   i   <   row ;   i ++ ) 
              if   ( mat [ i ,   col ]   ==   1 ) 
                  return   0 ; 

          // Check upper diagonal on left side 
          for   ( i   =   row   -   1 ,   j   =   col   -   1 ;   i   >=   0   &&   j   >=   0 ;   i -- ,   j -- ) 
              if   ( mat [ i ,   j ]   ==   1 ) 
                  return   0 ; 

          // Check upper diagonal on right side 
          for   ( i   =   row   -   1 ,   j   =   col   +   1 ;   j   <   n   &&   i   >=   0 ;   i -- ,   j ++ ) 
              if   ( mat [ i ,   j ]   ==   1 ) 
                  return   0 ; 

          return   1 ; 
      } 

      // Recursive function to place queens 
      static   void   placeQueens ( int   row ,   int [,]   mat ,   List < List < int >>   result )   { 
          int   n   =   mat . GetLength ( 0 ); 

          // base case: If all queens are placed 
          if   ( row   ==   n ) 
          { 
              // store current solution 
              List < int >   ans   =   new   List < int > (); 
              for   ( int   i   =   0 ;   i   <   n ;   i ++ ) 
              { 
                  for   ( int   j   =   0 ;   j   <   n ;   j ++ ) 
                  { 
                      if   ( mat [ i ,   j ]   ==   1 ) 
                      { 
                          ans . Add ( j   +   1 ); 
                      } 
                  } 
              } 
              result . Add ( ans ); 
              return ; 
          } 

          // Consider the row and try placing 
          // queen in all columns one by one 
          for   ( int   i   =   0 ;   i   <   n ;   i ++ ) 
          { 
              // Check if the queen can be placed 
              if   ( isSafe ( mat ,   row ,   i )   ==   1 ) 
              { 
                  mat [ row ,   i ]   =   1 ; 
                  placeQueens ( row   +   1 ,   mat ,   result ); 

                  // backtrack 
                  mat [ row ,   i ]   =   0 ; 
              } 
          } 
      } 

      // Function to find all solutions 
      static   List < List < int >>   nQueen ( int   n )   { 
        
          // Initialize the board 
          int [,]   mat   =   new   int [ n ,   n ]; 
          List < List < int >>   result   =   new   List < List < int >> (); 

          // Place queens 
          placeQueens ( 0 ,   mat ,   result ); 

          return   result ; 
      } 

      public   static   void   Main () 
      { 
          int   n   =   4 ; 
          List < List < int >>   result   =   nQueen ( n ); 
          foreach   ( var   ans   in   result ) 
          { 
              foreach   ( var   i   in   ans ) 
              { 
                  Console . Write ( i   +   " " ); 
              } 
              Console . WriteLine (); 
          } 
      } 
 }
```

### Approach 5 — [`Solution1716_NQueenProblemBacktracking3_Approach5.java`](./Solution1716_NQueenProblemBacktracking3_Approach5.java)

```java
import java.util.*;
public class Solution1716_NQueenProblemBacktracking3_Approach5   { 

      // Recursive function to place queens 
      static   void   placeQueens ( int   i ,   int []   cols ,   int []   leftDiagonal ,   int []   rightDiagonal ,   
                              List < int >   cur ,   List < List < int >>   result )   { 
          int   n   =   cols . Length ; 

          // base case: If all queens are placed 
          if   ( i   ==   n )   { 
              result . Add ( new   List < int > ( cur )); 
              return ; 
          } 

          // Consider the row and try placing 
          // queen in all columns one by one 
          for   ( int   j   =   0 ;   j   <   n ;   j ++ )   { 

              // Check if the queen can be placed 
              if   ( cols [ j ]   ==   1   ||   rightDiagonal [ i   +   j ]   ==   1   ||   
                  leftDiagonal [ i   -   j   +   n   -   1 ]   ==   1 ) 
                  continue ; 

              // mark the cell occupied 
              cols [ j ]   =   1 ; 
              rightDiagonal [ i   +   j ]   =   1 ; 
              leftDiagonal [ i   -   j   +   n   -   1 ]   =   1 ; 
              cur . Add ( j   +   1 ); 

              placeQueens ( i   +   1 ,   cols ,   leftDiagonal ,   rightDiagonal ,   cur ,   result ); 

              // remove the queen from current cell 
              cur . RemoveAt ( cur . Count   -   1 ); 
              cols [ j ]   =   0 ; 
              rightDiagonal [ i   +   j ]   =   0 ; 
              leftDiagonal [ i   -   j   +   n   -   1 ]   =   0 ; 
          } 
      } 

      // Function to find the solution 
      // to the N-Queens problem 
      static   List < List < int >>   nQueen ( int   n )   { 

          // array to mark the occupied cells 
          int []   cols   =   new   int [ n ]; 
          int []   leftDiagonal   =   new   int [ 2   *   n ]; 
          int []   rightDiagonal   =   new   int [ 2   *   n ]; 
          List < int >   cur   =   new   List < int > (); 
          List < List < int >>   result   =   new   List < List < int >> (); 

          // Place queens 
          placeQueens ( 0 ,   cols ,   leftDiagonal ,   rightDiagonal ,   cur ,   result ); 

          return   result ; 
      } 

      static   void   Main ()   { 
          int   n   =   4 ; 
          List < List < int >>   ans   =   nQueen ( n ); 
          foreach   ( var   a   in   ans )   { 
              Console . WriteLine ( string . Join ( " " ,   a )); 
          } 
      } 
 }
```

## Tests

- [`Solution1716_NQueenProblemBacktracking3_Approach1Test.java`](../../../../../../test/java/gfg/backtracking/gfg_1716_n_queen_problem_backtracking_3/java/Solution1716_NQueenProblemBacktracking3_Approach1Test.java)
- [`Solution1716_NQueenProblemBacktracking3_Approach2Test.java`](../../../../../../test/java/gfg/backtracking/gfg_1716_n_queen_problem_backtracking_3/java/Solution1716_NQueenProblemBacktracking3_Approach2Test.java)
- [`Solution1716_NQueenProblemBacktracking3_Approach3Test.java`](../../../../../../test/java/gfg/backtracking/gfg_1716_n_queen_problem_backtracking_3/java/Solution1716_NQueenProblemBacktracking3_Approach3Test.java)
- [`Solution1716_NQueenProblemBacktracking3_Approach4Test.java`](../../../../../../test/java/gfg/backtracking/gfg_1716_n_queen_problem_backtracking_3/java/Solution1716_NQueenProblemBacktracking3_Approach4Test.java)
- [`Solution1716_NQueenProblemBacktracking3_Approach5Test.java`](../../../../../../test/java/gfg/backtracking/gfg_1716_n_queen_problem_backtracking_3/java/Solution1716_NQueenProblemBacktracking3_Approach5Test.java)
