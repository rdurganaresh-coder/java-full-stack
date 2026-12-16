[← Back to topic](../../branch_and_bound_README.md)

# 8 Puzzle Problem Using Branch And Bound (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/8-puzzle-problem-using-branch-and-bound/](https://www.geeksforgeeks.org/8-puzzle-problem-using-branch-and-bound/)

---

Given a 3×3 board with 8 tiles (each numbered from 1 to 8) and one empty space, the objective is to place the numbers to match the final configuration using the empty space. We can slide four adjacent tiles (left, right, above, and below) into the empty space.

![8-puzzle-Problem](./images/gfg_2150_8_puzzle_problem_using_branch_and_bound_diagram_1.webp)

Table of Content

  * [Naive Approach] Using DFS - O(n!) Time and O(n!) Space
  * [Naive Approach] Using BFS - O(n!) Time and O(n!) Space
  * [Expected Approach] Using Branch and Bound - O(n^2 * n!) Time and O(n^2) Space

### ****[Naive Approach] Using DFS - O(n!) Time and O(n!) Space****

> We can perform a depth-first search on state-space (Set of all configurations of a given problem i.e. all states that can be reached from the initial state) tree. 
> 
>   * Depth-first search on state-space tree.
>   * Successive moves may take us away from the goal.
>   * Inefficient as it explores all paths equally.
> 

****Step by step approach:****

  * Start from the root node.
  * Explore the leftmost child node recursively until you reach a leaf node or a goal state.
  * If a goal state is reached, return the solution.
  * If a leaf node is reached without finding a solution, backtrack to explore other branches.

![image\(6\)](./images/gfg_2150_8_puzzle_problem_using_branch_and_bound_diagram_2.jpg)

  
**Output**

### ****[Naive Approach] Using BFS - O(n!) Time and O(n!) Space****

> We can perform a Breadth-first search on the state space tree. This always finds a goal state nearest to the root. But no matter what the initial state is, the algorithm attempts the same sequence of moves like DFS.
> 
>   * Breadth-first search on the state-space tree.
>   * Always finds the nearest goal state.
>   * Same sequence of moves irrespective of initial state.
> 

****Step by step approach:****

  * Start from the root node.
  * Explore all neighboring nodes at the present depth.
  * Move to the next depth level and repeat the process.
  * If a goal state is reached, return the solution.

  
**Output**

### ****[Expected Approach] Using Branch and Bound -**** ****O(n^2 * n!)**** Time and O(n^2) Space

> ### ****Limitations of DFS and BFS in the 8-Puzzle Problem****
> 
>   * ****DFS**** : Can get stuck in deep, unproductive paths, leading to excessive memory usage and slow performance.
>   * ****BFS**** : Explores all nodes at the current depth level, making it inefficient as it does not prioritize promising paths.
> 

> 
> ### ****Optimizing with Branch and Bound (B &B)****
> 
> Branch and Bound enhances search efficiency by using a ****cost function**** to guide exploration.
> 
>   1. ****Intelligent Node Selection**** : Prioritizes nodes ****closer to the goal**** , unlike DFS (blind) or BFS (equal priority).
>   2. ****Pruning**** : Eliminates unpromising paths to save time and memory.
> 

### ****Approach:****

  * Use a ****priority queue**** to store live nodes.
  * Initialize the ****cost function**** for the root node.
  * Expand the ****least-cost**** node first.
  * Stop when a goal state is reached or when the queue is empty.

### ****Types of Nodes in B &B:****

  * ****Live Node**** : Generated but not yet explored.
  * ****E-node (Expanding Node)**** : Currently being expanded.
  * ****Dead Node**** : No longer considered (either solution found or cost too high).

### ****Cost Function for 8-Puzzle****

> C(X) = g(X) + h(X)C(X) = g(X) + h(X)
> 
> Where:
> 
>   * ****g(X)**** = Moves taken to reach the current state.
>   * ****h(X)**** = Number of misplaced tiles.
> 

> 
> Only nodes with the ****lowest cost function value**** are expanded, ensuring an ****optimal path****.

  

  
**Output**

---

## Java Solutions

### Approach 1 — [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach1.java`](./Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach1.java)

```java
import java.util.*;

public class Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach1 {
    static final int N = 3;

    static int[] row = {0, 0, -1, 1};
    static int[] col = {-1, 1, 0, 0};

    static class PuzzleState {
        int[][] board;
        int x, y;
        int depth;
        int hash; 

        PuzzleState(int[][] b, int i, int j, int d) {
            board = new int[N][N];
            for (int k = 0; k < N; k++)
                board[k] = Arrays.copyOf(b[k], N);
            x = i;
            y = j;
            depth = d;
            hash = Arrays.deepHashCode(board); 
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            PuzzleState that = (PuzzleState) obj;
            return hash == that.hash; 
        }


        @Override
        public int hashCode() {
            return hash; 
        }
    }

    static boolean isGoalState(int[][] board) {
        int[][] goal = {{1, 2, 3}, {4, 5, 6}, {7, 8, 0}};
        return Arrays.deepEquals(board, goal);
    }

    static boolean isValid(int x, int y) {
        return (x >= 0 && x < N && y >= 0 && y < N);
    }

    static void printBoard(int[][] board) {
        for (int[] row : board) {
            for (int num : row)
                System.out.print(num + " ");
            System.out.println();
        }
        System.out.println("--------");
    }

    static void solvePuzzleBFS(int[][] start, int x, int y) {
        Queue<PuzzleState> queue = new LinkedList<>();
        Set<PuzzleState> visited = new HashSet<>(); 

        queue.add(new PuzzleState(start, x, y, 0));
        visited.add(new PuzzleState(start, x, y, 0));

        while (!queue.isEmpty()) {
            PuzzleState curr = queue.poll();

            System.out.println("Depth: " + curr.depth);
            printBoard(curr.board);

            if (isGoalState(curr.board)) {
                System.out.println("Goal state reached at depth " + curr.depth);
                return;
            }

            for (int i = 0; i < 4; i++) {
                int newX = curr.x + row[i];
                int newY = curr.y + col[i];

                if (isValid(newX, newY)) {
                    int[][] newBoard = new int[N][N];
                    for (int j = 0; j < N; j++)
                        newBoard[j] = Arrays.copyOf(curr.board[j], N);

                    int temp = newBoard[curr.x][curr.y];
                    newBoard[curr.x][curr.y] = newBoard[newX][newY];
                    newBoard[newX][newY] = temp;

                    PuzzleState newState = new PuzzleState(newBoard, newX, newY, curr.depth + 1);

                    if (!visited.contains(newState)) {
                        visited.add(newState);
                        queue.add(newState);
                    }
                }
            }
        }

        System.out.println("No solution found (Unsolvable Puzzle)");
    }

    public static void main(String[] args) {
        int[][] start = {{1, 2, 3}, {4, 0, 5}, {6, 7, 8}};
        int x = 1, y = 1;

        System.out.println("Initial State: ");
        printBoard(start);

        solvePuzzleBFS(start, x, y);
    }
}
```

### Approach 2 — [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach2.java`](./Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach2.java)

```java
import java.util.*;

class PuzzleState implements Comparable<PuzzleState> {
    long board;
    int x, y;
    int depth;
    int f;

    PuzzleState(long b, int i, int j, int d, int h) {
        this.board = b;
        this.x = i;
        this.y = j;
        this.depth = d;
        this.f = d + h; 
    }

    @Override
    public int compareTo(PuzzleState other) {
        return Integer.compare(this.f, other.f); 
    }
}

public class Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach2 {
    static final int N = 3;
    static int[] row = {0, 0, -1, 1};
    static int[] col = {-1, 1, 0, 0};
    static final long GOAL_STATE = 123456780L;

    static long boardToLong(int[][] board) {
        long result = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                result = result * 10 + board[i][j];
            }
        }
        return result;
    }

    static String boardToString(long board) {
        String s = String.valueOf(board);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 9 - s.length(); i++) { 
            sb.append('0');
        }
        sb.append(s);
        return sb.toString();
    }

    static boolean isGoalState(long board) {
        return board == GOAL_STATE;
    }

    static void printBoard(long board) {
        String s = boardToString(board); 
        for (int i = 0; i < 9; i++) {
            System.out.print(s.charAt(i) + " ");
            if ((i + 1) % 3 == 0) {
                System.out.println();
            }
        }
        System.out.println("--------");
    }

    static int calculateHeuristic(long board) { 
        String s = boardToString(board);
        int h = 0;
        for (int i = 0; i < 9; i++) {
            int num = s.charAt(i) - '0';
            if (num != 0) {
                int goalX = (num - 1) % 3;
                int goalY = (num - 1) / 3;
                int currentX = i % 3;
                int currentY = i / 3;
                h += Math.abs(goalX - currentX) + Math.abs(goalY - currentY);
            }
        }
        return h;
    }

    static void solvePuzzleAStar(int[][] start, int x, int y) {
        PriorityQueue<PuzzleState> queue = new PriorityQueue<>(); 
        Set<Long> visited = new HashSet<>();

        long startBoard = boardToLong(start);
        int h = calculateHeuristic(startBoard); // Calculate initial heuristic
        queue.add(new PuzzleState(startBoard, x, y, 0, h));
        visited.add(startBoard);

        while (!queue.isEmpty()) {
            PuzzleState curr = queue.poll();

            System.out.println("Depth: " + curr.depth);
            printBoard(curr.board);

            if (isGoalState(curr.board)) {
                System.out.println("Goal state reached at depth " + curr.depth);
                return;
            }

            String s = boardToString(curr.board);  
            char[] boardArray = s.toCharArray();

            for (int i = 0; i < 4; i++) {
                int newX = curr.x + row[i];
                int newY = curr.y + col[i];

                if (newX >= 0 && newX < N && newY >= 0 && newY < N) {
                    int zeroPos = curr.x * N + curr.y;
                    int swapPos = newX * N + newY;

                    char temp = boardArray[zeroPos];
                    boardArray[zeroPos] = boardArray[swapPos];
                    boardArray[swapPos] = temp;

                    long newBoardLong = Long.parseLong(new String(boardArray));

                    if (!visited.contains(newBoardLong)) {
                        int newH = calculateHeuristic(newBoardLong); 
                        visited.add(newBoardLong);
                        queue.add(new PuzzleState(newBoardLong, newX, newY, curr.depth + 1, newH)); 
                    }

                    // Restore board for next iteration (important!)
                    boardArray[swapPos] = boardArray[zeroPos];
                    boardArray[zeroPos] = temp;

                }
            }
        }

        System.out.println("No solution found");
    }

    public static void main(String[] args) {
        int[][] start = {{1, 2, 3}, {4, 0, 5}, {6, 7, 8}};
        int x = 1, y = 1;

        System.out.println("Initial State:");
        printBoard(boardToLong(start));

        solvePuzzleAStar(start, x, y); 
    }
}
```

### Approach 3 — [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach3.java`](./Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach3.java)

```java
// Import necessary libraries
import java.util.*;

public class Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach3 {
    // State space tree node
    static class Node {
        Node parent;
        int[][] mat;
        int x, y;
        int cost;
        int level;

        Node(int[][] mat, int x, int y, int level, Node parent) {
            this.mat = new int[3][3];
            for (int i = 0; i < 3; i++)
                System.arraycopy(mat[i], 0, this.mat[i], 0, 3);

            this.x = x;
            this.y = y;
            this.level = level;
            this.parent = parent;
            this.cost = Integer.MAX_VALUE;
        }
    }

    // Function to print N x N matrix
    static void printMatrix(int[][] mat) {
        for (int[] row : mat) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    // Bottom, left, top, right movement
    static int[] row = {1, 0, -1, 0};
    static int[] col = {0, -1, 0, 1};

    // Function to calculate misplaced tiles
    static int calculateCost(int[][] initial, int[][] goal) {
        int count = 0;
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (initial[i][j] != 0 && initial[i][j] != goal[i][j])
                    count++;
        return count;
    }

    // Function to check if coordinates are valid
    static boolean isSafe(int x, int y) {
        return (x >= 0 && x < 3 && y >= 0 && y < 3);
    }

    // Print path from root node to destination node
    static void printPath(Node root) {
        if (root == null)
            return;
        printPath(root.parent);
        printMatrix(root.mat);
        System.out.println();
    }

    // Custom comparator for priority queue
    static class Comp implements Comparator<Node> {
        public int compare(Node lhs, Node rhs) {
            return (lhs.cost + lhs.level) - (rhs.cost + rhs.level);
        }
    }

    // Function to solve the 8-puzzle using Branch and Bound
    static void solve(int[][] initial, int x, int y, int[][] goal) {
        PriorityQueue<Node> pq = new PriorityQueue<>(new Comp());
        Node root = new Node(initial, x, y, 0, null);
        root.cost = calculateCost(initial, goal);
        pq.add(root);

        while (!pq.isEmpty()) {
            Node min = pq.poll();

            // If final state is reached, print the solution path
            if (min.cost == 0) {
                printPath(min);
                return;
            }

            // Generate all possible child nodes
            for (int i = 0; i < 4; i++) {
                int newX = min.x + row[i], newY = min.y + col[i];
                if (isSafe(newX, newY)) {
                    int[][] newMat = new int[3][3];
                    for (int j = 0; j < 3; j++)
                        System.arraycopy(min.mat[j], 0, newMat[j], 0, 3);

                    // Swap blank tile
                    newMat[min.x][min.y] = newMat[newX][newY];
                    newMat[newX][newY] = 0;

                    Node child = new Node(newMat, newX, newY, min.level + 1, min);
                    child.cost = calculateCost(child.mat, goal);
                    pq.add(child);
                }
            }
        }
    }

    // Driver Code
    public static void main(String[] args) {
        // Initial configuration
        int[][] initial = {
            {1, 0, 2},
            {3, 4, 5},
            {6, 7, 8}
        };

        // Solvable Final configuration
        int[][] goal = {
            {0, 1, 2},
            {3, 4, 5},
            {6, 7, 8}
        };

        // Blank tile coordinates in initial configuration
        int x = 0, y = 1;

        solve(initial, x, y, goal);
    }
}
```

### Approach 4 — [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach4.java`](./Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach4.java)

```java
import java.util.*;
public class Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach4   { 
          int [][]   board ; 
          int   x ,   y ; 
          int   depth ; 
          int   hash ;   

          Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach4 ( int [][]   b ,   int   i ,   int   j ,   int   d )   { 
              board   =   new   int [ N ][ N ] ; 
              for   ( int   k   =   0 ;   k   <   N ;   k ++ ) 
                  board [ k ]   =   Arrays . copyOf ( b [ k ] ,   N ); 
              x   =   i ; 
              y   =   j ; 
              depth   =   d ; 
              hash   =   Arrays . deepHashCode ( board );   
          } 

          @Override 
          public   boolean   equals ( Object   obj )   { 
              if   ( this   ==   obj )   return   true ; 
              if   ( obj   ==   null   ||   getClass ()   !=   obj . getClass ())   return   false ; 
              Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach4   that   =   ( Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach4 )   obj ; 
              return   hash   ==   that . hash ;   
          } 


          @Override 
          public   int   hashCode ()   { 
              return   hash ;   
          } 
      }
```

### Approach 5 — [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach5.java`](./Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach5.java)

```java
import java.util.*;
public   class   Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach5   { 
      static   final   int   N   =   3 ; 
      static   int []   row   =   { 0 ,   0 ,   - 1 ,   1 }; 
      static   int []   col   =   { - 1 ,   1 ,   0 ,   0 }; 
      static   final   long   GOAL_STATE   =   123456780L ; 

      static   long   boardToLong ( int [][]   board )   { 
          long   result   =   0 ; 
          for   ( int   i   =   0 ;   i   <   N ;   i ++ )   { 
              for   ( int   j   =   0 ;   j   <   N ;   j ++ )   { 
                  result   =   result   *   10   +   board [ i ][ j ] ; 
              } 
          } 
          return   result ; 
      } 

      static   String   boardToString ( long   board )   { 
          String   s   =   String . valueOf ( board ); 
          StringBuilder   sb   =   new   StringBuilder (); 
          for   ( int   i   =   0 ;   i   <   9   -   s . length ();   i ++ )   {   
              sb . append ( '0' ); 
          } 
          sb . append ( s ); 
          return   sb . toString (); 
      } 

      static   boolean   isGoalState ( long   board )   { 
          return   board   ==   GOAL_STATE ; 
      } 

      static   void   printBoard ( long   board )   { 
          String   s   =   boardToString ( board );   
          for   ( int   i   =   0 ;   i   <   9 ;   i ++ )   { 
              System . out . print ( s . charAt ( i )   +   " " ); 
              if   (( i   +   1 )   %   3   ==   0 )   { 
                  System . out . println (); 
              } 
          } 
          System . out . println ( "--------" ); 
      } 

      static   int   calculateHeuristic ( long   board )   {   
          String   s   =   boardToString ( board ); 
          int   h   =   0 ; 
          for   ( int   i   =   0 ;   i   <   9 ;   i ++ )   { 
              int   num   =   s . charAt ( i )   -   '0' ; 
              if   ( num   !=   0 )   { 
                  int   goalX   =   ( num   -   1 )   %   3 ; 
                  int   goalY   =   ( num   -   1 )   /   3 ; 
                  int   currentX   =   i   %   3 ; 
                  int   currentY   =   i   /   3 ; 
                  h   +=   Math . abs ( goalX   -   currentX )   +   Math . abs ( goalY   -   currentY ); 
              } 
          } 
          return   h ; 
      } 

      static   void   solvePuzzleAStar ( int [][]   start ,   int   x ,   int   y )   { 
          PriorityQueue < PuzzleState >   queue   =   new   PriorityQueue <> ();   
          Set < Long >   visited   =   new   HashSet <> (); 

          long   startBoard   =   boardToLong ( start ); 
          int   h   =   calculateHeuristic ( startBoard );   // Calculate initial heuristic 
          queue . add ( new   PuzzleState ( startBoard ,   x ,   y ,   0 ,   h )); 
          visited . add ( startBoard ); 

          while   ( ! queue . isEmpty ())   { 
              PuzzleState   curr   =   queue . poll (); 

              System . out . println ( "Depth: "   +   curr . depth ); 
              printBoard ( curr . board ); 

              if   ( isGoalState ( curr . board ))   { 
                  System . out . println ( "Goal state reached at depth "   +   curr . depth ); 
                  return ; 
              } 

              String   s   =   boardToString ( curr . board );    
              char []   boardArray   =   s . toCharArray (); 

              for   ( int   i   =   0 ;   i   <   4 ;   i ++ )   { 
                  int   newX   =   curr . x   +   row [ i ] ; 
                  int   newY   =   curr . y   +   col [ i ] ; 

                  if   ( newX   >=   0   &&   newX   <   N   &&   newY   >=   0   &&   newY   <   N )   { 
                      int   zeroPos   =   curr . x   *   N   +   curr . y ; 
                      int   swapPos   =   newX   *   N   +   newY ; 

                      char   temp   =   boardArray [ zeroPos ] ; 
                      boardArray [ zeroPos ]   =   boardArray [ swapPos ] ; 
                      boardArray [ swapPos ]   =   temp ; 

                      long   newBoardLong   =   Long . parseLong ( new   String ( boardArray )); 

                      if   ( ! visited . contains ( newBoardLong ))   { 
                          int   newH   =   calculateHeuristic ( newBoardLong );   
                          visited . add ( newBoardLong ); 
                          queue . add ( new   PuzzleState ( newBoardLong ,   newX ,   newY ,   curr . depth   +   1 ,   newH ));   
                      } 

                      // Restore board for next iteration (important!) 
                      boardArray [ swapPos ]   =   boardArray [ zeroPos ] ; 
                      boardArray [ zeroPos ]   =   temp ; 

                  } 
              } 
          } 

          System . out . println ( "No solution found" ); 
      } 

      public   static   void   main ( String []   args )   { 
          int [][]   start   =   {{ 1 ,   2 ,   3 },   { 4 ,   0 ,   5 },   { 6 ,   7 ,   8 }}; 
          int   x   =   1 ,   y   =   1 ; 

          System . out . println ( "Initial State:" ); 
          printBoard ( boardToLong ( start )); 

          solvePuzzleAStar ( start ,   x ,   y );   
      } 
 }
```

### Approach 6 — [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach6.java`](./Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach6.java)

```java
import java.util.*;
public class Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach6 
 { 
      public   string   Board ;    // Board stored as a string (e.g., "123456780") 
      public   int   X ,   Y ;    // Position of '0' 
      public   int   Depth ;   // BFS depth level 

      public   Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach6 ( string   board ,   int   x ,   int   y ,   int   depth ) 
      { 
          Board   =   board ; 
          X   =   x ; 
          Y   =   y ; 
          Depth   =   depth ; 
      } 
 }
```

### Approach 7 — [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach7.java`](./Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach7.java)

```java
import java.util.*;
public class Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach7   { 
          Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach7   parent ; 
          int [][]   mat ; 
          int   x ,   y ; 
          int   cost ; 
          int   level ; 

          Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach7 ( int [][]   mat ,   int   x ,   int   y ,   int   level ,   Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach7   parent )   { 
              this . mat   =   new   int [ 3 ][ 3 ] ; 
              for   ( int   i   =   0 ;   i   <   3 ;   i ++ ) 
                  System . arraycopy ( mat [ i ] ,   0 ,   this . mat [ i ] ,   0 ,   3 ); 

              this . x   =   x ; 
              this . y   =   y ; 
              this . level   =   level ; 
              this . parent   =   parent ; 
              this . cost   =   Integer . MAX_VALUE ; 
          } 
      }
```

### Approach 8 — [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach8.java`](./Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach8.java)

```java
import java.util.*;
public class Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach8   { 
      // State space tree node 
      class   Node   { 
          public   Node   parent ; 
          public   int [,]   mat ; 
          public   int   x ,   y ; 
          public   int   cost ; 
          public   int   level ; 

          public   Node ( int [,]   mat ,   int   x ,   int   y ,   int   level ,   Node   parent )   { 
              this . mat   =   new   int [ 3 ,   3 ]; 
              Array . Copy ( mat ,   this . mat ,   mat . Length ); 

              this . x   =   x ; 
              this . y   =   y ; 
              this . level   =   level ; 
              this . parent   =   parent ; 
              this . cost   =   int . MaxValue ; 
          } 
      } 

      // Function to print N x N matrix 
      static   void   PrintMatrix ( int [,]   mat )   { 
          for   ( int   i   =   0 ;   i   <   3 ;   i ++ )   { 
              for   ( int   j   =   0 ;   j   <   3 ;   j ++ )   { 
                  Console . Write ( mat [ i ,   j ]   +   " " ); 
              } 
              Console . WriteLine (); 
          } 
      } 

      // Bottom, left, top, right movement 
      static   readonly   int []   row   =   { 1 ,   0 ,   - 1 ,   0 }; 
      static   readonly   int []   col   =   { 0 ,   - 1 ,   0 ,   1 }; 

      // Function to calculate misplaced tiles 
      static   int   CalculateCost ( int [,]   initial ,   int [,]   goal )   { 
          int   count   =   0 ; 
          for   ( int   i   =   0 ;   i   <   3 ;   i ++ ) 
              for   ( int   j   =   0 ;   j   <   3 ;   j ++ ) 
                  if   ( initial [ i ,   j ]   !=   0   &&   initial [ i ,   j ]   !=   goal [ i ,   j ]) 
                      count ++ ; 
          return   count ; 
      } 

      // Function to check if coordinates are valid 
      static   bool   IsSafe ( int   x ,   int   y )   { 
          return   ( x   >=   0   &&   x   <   3   &&   y   >=   0   &&   y   <   3 ); 
      } 

      // Print path from root node to destination node 
      static   void   PrintPath ( Node   root )   { 
          if   ( root   ==   null ) 
              return ; 
          PrintPath ( root . parent ); 
          PrintMatrix ( root . mat ); 
          Console . WriteLine (); 
      } 

      // Custom comparator for priority queue simulation using SortedSet 
      class   Comp   :   IComparer < Node >   { 
          public   int   Compare ( Node   lhs ,   Node   rhs )   { 
              int   costCompare   =   ( lhs . cost   +   lhs . level ). CompareTo ( rhs . cost   +   rhs . level ); 
              return   costCompare   !=   0   ?   costCompare   :   lhs . GetHashCode (). CompareTo ( rhs . GetHashCode ()); 
          } 
      } 

      // Function to solve the 8-puzzle using Branch and Bound 
      static   void   Solve ( int [,]   initial ,   int   x ,   int   y ,   int [,]   goal )   { 
          SortedSet < Node >   pq   =   new   SortedSet < Node > ( new   Comp ());   // Simulating a priority queue 
          Node   root   =   new   Node ( initial ,   x ,   y ,   0 ,   null ); 
          root . cost   =   CalculateCost ( initial ,   goal ); 
          pq . Add ( root ); 

          while   ( pq . Count   >   0 )   { 
              Node   min   =   null ; 
              foreach   ( var   node   in   pq )   {   
                  min   =   node ;   break ;   // Get the node with the smallest cost 
              } 
              pq . Remove ( min ); 

              // If final state is reached, print the solution path 
              if   ( min . cost   ==   0 )   { 
                  PrintPath ( min ); 
                  return ; 
              } 

              // Generate all possible child nodes 
              for   ( int   i   =   0 ;   i   <   4 ;   i ++ )   { 
                  int   newX   =   min . x   +   row [ i ],   newY   =   min . y   +   col [ i ]; 
                  if   ( IsSafe ( newX ,   newY ))   { 
                      int [,]   newMat   =   new   int [ 3 ,   3 ]; 
                      Array . Copy ( min . mat ,   newMat ,   min . mat . Length ); 

                      // Swap blank tile 
                      newMat [ min . x ,   min . y ]   =   newMat [ newX ,   newY ]; 
                      newMat [ newX ,   newY ]   =   0 ; 

                      Node   child   =   new   Node ( newMat ,   newX ,   newY ,   min . level   +   1 ,   min ); 
                      child . cost   =   CalculateCost ( child . mat ,   goal ); 
                      pq . Add ( child ); 
                  } 
              } 
          } 
      } 

      // Driver Code 
      public   static   void   Main ( string []   args )   { 
          // Initial configuration 
          int [,]   initial   =   { 
              { 1 ,   0 ,   2 }, 
              { 3 ,   4 ,   5 }, 
              { 6 ,   7 ,   8 } 
          }; 

          // Solvable Final configuration 
          int [,]   goal   =   { 
              { 0 ,   1 ,   2 }, 
              { 3 ,   4 ,   5 }, 
              { 6 ,   7 ,   8 } 
          }; 

          // Blank tile coordinates in initial configuration 
          int   x   =   0 ,   y   =   1 ; 

          Solve ( initial ,   x ,   y ,   goal ); 
      } 
 }
```

### Approach 9 — [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach9.java`](./Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach9.java)

```java
import java.util.*;
public class Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach9   { 
          public   Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach9   parent ; 
          public   int [,]   mat ; 
          public   int   x ,   y ; 
          public   int   cost ; 
          public   int   level ; 

          public   Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach9 ( int [,]   mat ,   int   x ,   int   y ,   int   level ,   Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach9   parent )   { 
              this . mat   =   new   int [ 3 ,   3 ]; 
              Array . Copy ( mat ,   this . mat ,   mat . Length ); 

              this . x   =   x ; 
              this . y   =   y ; 
              this . level   =   level ; 
              this . parent   =   parent ; 
              this . cost   =   int . MaxValue ; 
          } 
      }
```

## Tests

- [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach1Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2150_8_puzzle_problem_using_branch_and_bound/java/Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach1Test.java)
- [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach2Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2150_8_puzzle_problem_using_branch_and_bound/java/Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach2Test.java)
- [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach3Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2150_8_puzzle_problem_using_branch_and_bound/java/Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach3Test.java)
- [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach4Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2150_8_puzzle_problem_using_branch_and_bound/java/Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach4Test.java)
- [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach5Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2150_8_puzzle_problem_using_branch_and_bound/java/Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach5Test.java)
- [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach6Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2150_8_puzzle_problem_using_branch_and_bound/java/Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach6Test.java)
- [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach7Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2150_8_puzzle_problem_using_branch_and_bound/java/Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach7Test.java)
- [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach8Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2150_8_puzzle_problem_using_branch_and_bound/java/Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach8Test.java)
- [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach9Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2150_8_puzzle_problem_using_branch_and_bound/java/Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach9Test.java)
