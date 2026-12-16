[← Back to topic](../../backtracking_README.md)

# The Knights Tour Problem Backtracking 1 (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/the-knights-tour-problem-backtracking-1/](https://www.geeksforgeeks.org/the-knights-tour-problem-backtracking-1/)

---

Given an integer ****n**** , representing the size of an n × n chessboard. A Knight moves two cells in one direction and one cell perpendicular to that direction. 

  * Knight starts at the top-left corner (0, 0) of the board. 
  * Your task is to find a valid tour, in which the Knight visits every cell of the board exactly once. Return an n × n matrix in which each cell contains the order in which it is visited. 
  * If a valid tour does not exist, return an empty list. 
  * There can be multiple valid tours, you may return any one.

****Examples:****

> ****Input:**** n = 5  
> ****Output:****  
> [[0, 11, 2, 17, 20],  
> [3, 16, 19, 12, 7],  
> [10, 1, 6, 21, 18],  
> [15, 4, 23, 8, 13],  
> [24, 9, 14, 5, 22]]  
> ****Explanation:**** A possible knight's tour in a 5 x 5 chessboard is given above where each number represents the step at which the Knight visits that cell, starting from (0, 0) as step 0.
> 
> ****Input:**** n = 4  
> ****Output:**** []  
> ****Explanation:**** For n = 4, no sequence of knight moves can visit all 16 cells exactly once, starting from the top-left cell. Hence, the answer is an empty array [].

[Try It Yourself![redirect icon](./images/gfg_1714_the_knights_tour_problem_backtracking_1_diagram_1.svg)](https://www.geeksforgeeks.org/problems/the-knights-tour-problem/1)

Table of Content

  * Recursion + Backtracking - O(8^(n * n)) Time and O(n^2) Space 
  * Warnsdorff's Algorithm - O(8^(n * n)) Time and O(n^2) Space 

### Recursion + Backtracking - O(8^(n * n)) Time and O(n^2) Space 

> The idea is to use recursion and backtracking to find a knight's tour that visits every cell exactly once. 
> 
>   * Start at (0, 0), mark it as 0, and try all 8 possible knight moves from the current cell. 
>   * If a move leads to a dead end, undo it (backtrack) and try another move. 
>   * Stop when all n*n cells are visited or no valid tour exists.
> 

  * Initialize an n × n board with -1 and mark the top-left cell as 0.
  * Define the eight possible moves of a knight using dx and dy arrays.
  * At each step, try all eight possible knight moves from the current cell.
  * If a move is within bounds and visits an unvisited cell, mark it with the current step number.
  * Recursively continue from the new cell. If the path fails, backtrack by resetting the cell to -1.
  * If all n² cells are visited, return the board; if no valid tour exists, return an empty array.

  
**Output**

###  Warnsdorff's Algorithm - O(8^(n * n)) Time and O(n^2) Space 

> Backtracking works but is inefficient because it explores many unnecessary paths. If the correct move happens to be the last option, the algorithm wastes time trying all the wrong ones first.
> 
> [Warnsdorff’s Algorithm](https://www.geeksforgeeks.org/dsa/warnsdorffs-algorithm-knights-tour-problem/) uses a heuristic to reduce backtracking. Instead of trying moves in random order, it always chooses the next move with the fewest onward moves (the cell with the smallest degree). 

****Illustration:****

![ezg3](./images/gfg_1714_the_knights_tour_problem_backtracking_1_diagram_2.gif)

  * Initialize an n × n board with -1 and mark the top-left cell as 0.
  * From the current cell, find all valid moves to unvisited cells.
  * For each valid move, count the number of unvisited cells the knight can move to next.
  * Sort the valid moves in ascending order of their onward-move counts.
  * Try the moves in sorted order, recursively continuing the tour and backtracking if a move leads to failure.
  * If all n*n cells are visited, return the completed board; otherwise, return an empty array if no tour is found.

  
**Output**

---

## Java Solutions

### Approach 1 — [`Solution1714_TheKnightsTourProblemBacktracking1_Approach1.java`](./Solution1714_TheKnightsTourProblemBacktracking1_Approach1.java)

```java
import java.util.*;

public class Solution1714_TheKnightsTourProblemBacktracking1_Approach1 {

    // 8 directions of knight moves
    static int[] dx = { 2, 1, -1, -2, -2, -1, 1, 2 };
    static int[] dy = { 1, 2, 2, 1, -1, -2, -2, -1 };

    // Utility function to check if the
    // move is valid
    static boolean
    isSafe(int x, int y, int n,
           ArrayList<ArrayList<Integer> > board)
    {
        return (x >= 0 && y >= 0 && x < n && y < n
                && board.get(x).get(y) == -1);
    }

    // Recursive function to solve Knight's Tour
    static boolean
    knightTourUtil(int x, int y, int step, int n,
                   ArrayList<ArrayList<Integer> > board)
    {
        // If all squares are visited
        if (step == n * n) {
            return true;
        }

        // Try all 8 possible knight moves
        for (int i = 0; i < 8; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];

            if (isSafe(nx, ny, n, board)) {
                board.get(nx).set(ny, step);

                if (knightTourUtil(nx, ny, step + 1, n,
                                   board)) {
                    return true;
                }

                // Backtrack
                board.get(nx).set(ny, -1);
            }
        }

        return false;
    }

    // Function to start Knight's Tour
    static ArrayList<ArrayList<Integer> > knightTour(int n)
    {
        ArrayList<ArrayList<Integer> > board
            = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                row.add(-1);
            }
            board.add(row);
        }

        // Start from top-left corner
        board.get(0).set(0, 0);

        if (knightTourUtil(0, 0, 1, n, board)) {
            return board;
        }

        return new ArrayList<>();
    }

    public static void main(String[] args)
    {
        int n = 5;
        ArrayList<ArrayList<Integer> > res = knightTour(n);

        for (ArrayList<Integer> row : res) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
```

### Approach 2 — [`Solution1714_TheKnightsTourProblemBacktracking1_Approach2.java`](./Solution1714_TheKnightsTourProblemBacktracking1_Approach2.java)

```java
import java.util.*;

public class Solution1714_TheKnightsTourProblemBacktracking1_Approach2 {

    // Count the number of onward moves from position (x, y)
    static int
    countOptions(ArrayList<ArrayList<Integer> > board,
                 int x, int y, int[][] dir)
    {
        int count = 0;
        int n = board.size();

        for (int i = 0; i < 8; i++) {
            int nx = x + dir[i][0];
            int ny = y + dir[i][1];

            if (nx >= 0 && ny >= 0 && nx < n && ny < n
                && board.get(nx).get(ny) == -1) {
                count++;
            }
        }
        return count;
    }

    // Generate valid knight moves from (x, y), sorted by
    // fewest onward moves
    static ArrayList<ArrayList<Integer> >
    getSortedMoves(ArrayList<ArrayList<Integer> > board,
                   int x, int y, int[][] dir)
    {
        ArrayList<ArrayList<Integer> > moveList
            = new ArrayList<>();
        int n = board.size();

        for (int i = 0; i < 8; i++) {
            int nx = x + dir[i][0];
            int ny = y + dir[i][1];

            if (nx >= 0 && ny >= 0 && nx < n && ny < n
                && board.get(nx).get(ny) == -1) {
                int options
                    = countOptions(board, nx, ny, dir);
                moveList.add(new ArrayList<>(
                    Arrays.asList(options, i)));
            }
        }

        // Sort using lexicographic comparison
        moveList.sort((a, b) -> {
            if (!a.get(0).equals(b.get(0))) {
                return Integer.compare(a.get(0), b.get(0));
            }
            return Integer.compare(a.get(1), b.get(1));
        });

        return moveList;
    }

    // Recursive function to solve the Knight's Tour
    static boolean knightTourUtil(int x, int y, int step, int n,
                   ArrayList<ArrayList<Integer> > board,
                   int[][] dir)
    {
        if (step == n * n)
            return true;

        ArrayList<ArrayList<Integer> > moves
            = getSortedMoves(board, x, y, dir);

        for (ArrayList<Integer> move : moves) {
            int dirIdx = move.get(1);
            int nx = x + dir[dirIdx][0];
            int ny = y + dir[dirIdx][1];

            board.get(nx).set(ny, step);

            if (knightTourUtil(nx, ny, step + 1, n, board,
                               dir))
                return true;

            // Backtrack
            board.get(nx).set(ny, -1);
        }
        return false;
    }

    // Function to start Knight's Tour
    static ArrayList<ArrayList<Integer> > knightTour(int n)
    {
        // Define 8 knight moves
        int[][] dir = { { 2, 1 },  { 1, 2 },   { -1, 2 },
                        { -2, 1 }, { -2, -1 }, { -1, -2 },
                        { 1, -2 }, { 2, -1 } };

        ArrayList<ArrayList<Integer> > board
            = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < n; j++)
                row.add(-1);
            board.add(row);
        }

        // Start from top-left corner
        board.get(0).set(0, 0);

        if (knightTourUtil(0, 0, 1, n, board, dir)) {
            return board;
        }

        return new ArrayList<>();
    }

    public static void main(String[] args)
    {
        int n = 5;
        ArrayList<ArrayList<Integer> > result
            = knightTour(n);

        for (ArrayList<Integer> row : result) {
            for (int val : row)
                System.out.print(val + " ");
            System.out.println();
        }
    }
}
```

### Approach 3 — [`Solution1714_TheKnightsTourProblemBacktracking1_Approach3.java`](./Solution1714_TheKnightsTourProblemBacktracking1_Approach3.java)

```java
import java.util.*;
public class Solution1714_TheKnightsTourProblemBacktracking1_Approach3   { 
      
      // 8 directions of knight moves 
      static   int []   dx   =   {   2 ,   1 ,   - 1 ,   - 2 ,   - 2 ,   - 1 ,   1 ,   2   }; 
      static   int []   dy   =   {   1 ,   2 ,   2 ,   1 ,   - 1 ,   - 2 ,   - 2 ,   - 1   }; 

      // Utility function to check if the 
      // move is valid 
      static   bool   isSafe ( int   x ,   int   y ,   int   n , 
                         List < List < int >   >   board ) 
      { 
          return   ( x   >=   0   &&   y   >=   0   &&   x   <   n   &&   y   <   n 
                  &&   board [ x ][ y ]   ==   - 1 ); 
      } 

      // Recursive function to solve Knight's Tour 
      static   bool   knightTourUtil ( int   x ,   int   y ,   int   step , 
                                 int   n , 
                                 List < List < int >   >   board ) 
      { 
          // If all squares are visited 
          if   ( step   ==   n   *   n )   { 
              return   true ; 
          } 

          // Try all 8 possible knight moves 
          for   ( int   i   =   0 ;   i   <   8 ;   i ++ )   { 
              int   nx   =   x   +   dx [ i ]; 
              int   ny   =   y   +   dy [ i ]; 

              if   ( isSafe ( nx ,   ny ,   n ,   board ))   { 
                  board [ nx ][ ny ]   =   step ; 

                  if   ( knightTourUtil ( nx ,   ny ,   step   +   1 ,   n , 
                                     board ))   { 
                      return   true ; 
                  } 

                  // Backtrack 
                  board [ nx ][ ny ]   =   - 1 ; 
              } 
          } 

          return   false ; 
      } 

      // Function to start Knight's Tour 
      static   List < List < int >   >   knightTour ( int   n ) 
      { 
          List < List < int >   >   board   =   new   List < List < int >   > (); 

          for   ( int   i   =   0 ;   i   <   n ;   i ++ )   { 
              List < int >   row   =   new   List < int > (); 

              for   ( int   j   =   0 ;   j   <   n ;   j ++ )   { 
                  row . Add ( - 1 ); 
              } 

              board . Add ( row ); 
          } 

          // Start from top-left corner 
          board [ 0 ][ 0 ]   =   0 ; 

          if   ( knightTourUtil ( 0 ,   0 ,   1 ,   n ,   board ))   { 
              return   board ; 
          } 

          return   new   List < List < int >   > (); 
      } 

      static   void   Main () 
      { 
          int   n   =   5 ; 
          List < List < int >   >   res   =   knightTour ( n ); 

          foreach ( List < int >   row   in   res ) 
          { 
              foreach ( int   val   in   row ) 
              { 
                  Console . Write ( val   +   " " ); 
              } 
              Console . WriteLine (); 
          } 
      } 
 }
```

## Tests

- [`Solution1714_TheKnightsTourProblemBacktracking1_Approach1Test.java`](../../../../../../test/java/gfg/backtracking/gfg_1714_the_knights_tour_problem_backtracking_1/java/Solution1714_TheKnightsTourProblemBacktracking1_Approach1Test.java)
- [`Solution1714_TheKnightsTourProblemBacktracking1_Approach2Test.java`](../../../../../../test/java/gfg/backtracking/gfg_1714_the_knights_tour_problem_backtracking_1/java/Solution1714_TheKnightsTourProblemBacktracking1_Approach2Test.java)
- [`Solution1714_TheKnightsTourProblemBacktracking1_Approach3Test.java`](../../../../../../test/java/gfg/backtracking/gfg_1714_the_knights_tour_problem_backtracking_1/java/Solution1714_TheKnightsTourProblemBacktracking1_Approach3Test.java)
