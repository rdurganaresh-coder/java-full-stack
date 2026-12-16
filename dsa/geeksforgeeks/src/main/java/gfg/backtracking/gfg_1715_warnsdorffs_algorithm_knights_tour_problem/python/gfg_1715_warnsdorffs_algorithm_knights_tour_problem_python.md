[← Back to topic](../../backtracking_README.md)

# Warnsdorffs Algorithm Knights Tour Problem (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/warnsdorffs-algorithm-knights-tour-problem/](https://www.geeksforgeeks.org/warnsdorffs-algorithm-knights-tour-problem/)

---

****Problem :**** A knight is placed on the first block of an empty board and, moving according to the rules of chess, must visit each square exactly once. 

Following is an example path followed by Knight to cover all the cells. The below grid represents a chessboard with 8 x 8 cells. Numbers in cells indicate move number of Knight.   

![knight-tour-problem](../java/images/gfg_1715_warnsdorffs_algorithm_knights_tour_problem_diagram_1.png)

  
We have discussed [Backtracking Algorithm for solution of Knight's tour](https://www.geeksforgeeks.org/dsa/the-knights-tour-problem/). In this post [Warnsdorff's heuristic](https://en.wikipedia.org/wiki/Knight%27s_tour#Warnsdorf.27s_rule) is discussed.   
****Warnsdorff’s Rule:****

  1. We can start from any initial position of the knight on the board.
  2. We always move to an adjacent, unvisited square with minimal degree (minimum number of unvisited adjacent).

This algorithm may also more generally be applied to any graph. 

****Some definitions:****

  * A position Q is accessible from a position P if P can move to Q by a single Knight's move, and Q has not yet been visited.
  * The accessibility of a position P is the number of positions accessible from P.

****Algorithm:****

  1. Set P to be a random initial position on the board
  2. Mark the board at P with the move number "1"
  3. Do following for each move number from 2 to the number of squares on the board:   

     * let S be the set of positions accessible from P.
     * Set P to be the position in S with minimum accessibility
     * Mark the board at P with the current move number
  4. Return the marked board — each square will be marked with the move number on which it is visited.

Below is implementation of above algorithm. 

****Output:****

****Time complexity:**** O(N^2)  
****Space complexity:**** O(N^2)

_****The Hamiltonian path problem is NP-hard in general. In practice, Warnsdorff's heuristic successfully finds a solution in linear time.****_

****Do you know?****   
"On an 8 × 8 board, there are exactly 26,534,728,821,064 directed closed tours (i.e. two tours along the same path that travel in opposite directions are counted separately, as are rotations and reflections). The number of undirected closed tours is half this number, since every tour can be traced in reverse!"

If you like GeeksforGeeks and would like to contribute, you can also write an article using [write.geeksforgeeks.org](https://write.geeksforgeeks.org/) or mail your article to review-team@geeksforgeeks.org. See your article appearing on the GeeksforGeeks main page and help other Geeks.

---

## Python Solutions

### Approach 1 — [`Solution1715_WarnsdorffsAlgorithmKnightsTourProblem.py`](./Solution1715_WarnsdorffsAlgorithmKnightsTourProblem.py)

```python
# Problem : A knight is placed on the first block of an empty board and, moving according to the rules
# of chess, must visit each square exactly once.
# Following is an example path followed by Knight to cover all the cells. The below grid represents a
# chessboard with 8 x 8 cells. Numbers in cells indicate move number of Knight.
# We have discussed Backtracking Algorithm for solution of Knight's tour. In this post Warnsdorff's
# heuristic is discussed. Warnsdorff's Rule:
# We can start from any initial position of the knight on the board.
# We always move to an adjacent, unvisited square with minimal degree (minimum number of unvisited
# adjacent).
# This algorithm may also more generally be applied to any graph.
# Some definitions:
# A position Q is accessible from a position P if P can move to Q by a single Knight's move, and Q has
# not yet been visited.
# The accessibility of a position P is the number of positions accessible from P.
# Algorithm:
# Set P to be a random initial position on the board
# Mark the board at P with the move number "1"
# Do following for each move number from 2 to the number of squares on the board: let S be the set of
# positions accessible from P.Set P to be the position in S with minimum accessibilityMark the board
# at P with the current move number
# Return the marked board - each square will be marked with the move number on which it is visited.
# Below is implementation of above algorithm.
# Output:
# Time complexity: O(N^2)Space complexity: O(N^2)
# The Hamiltonian path problem is NP-hard in general. In practice, Warnsdorff's heuristic successfully
# finds a solution in linear time.
# Do you know? "On an 8 x 8 board, there are exactly 26,534,728,821,064 directed closed tours (i.e.
# two tours along the same path that travel in opposite directions are counted separately, as are
# rotations and reflections). The number of undirected closed tours is half this number, since every
# tour can be traced in reverse!"
# If you like GeeksforGeeks and would like to contribute, you can also write an article using
# write.geeksforgeeks.org or mail your article to review-team@geeksforgeeks.org. See your article
# appearing on the GeeksforGeeks main page and help other Geeks.

# Python program to for Knight's tour problem using
# Warnsdorff's algorithm
import random

class Cell:
    def __init__(self, x, y):
        self.x = x
        self.y = y

N = 8

# Move pattern on basis of the change of
# x coordinates and y coordinates respectively
cx = [1, 1, 2, 2, -1, -1, -2, -2]
cy = [2, -2, 1, -1, 2, -2, 1, -1]

# function restricts the knight to remain within
# the 8x8 chessboard
def limits(x, y):
    return ((x >= 0 and y >= 0) and (x < N and y < N))

# Checks whether a square is valid and empty or not
def isempty(a, x, y):
    return (limits(x, y)) and (a[y * N + x] < 0)

# Returns the number of empty squares adjacent to (x, y)
def getDegree(a, x, y):
    count = 0
    for i in range(N):
        if isempty(a, (x + cx[i]), (y + cy[i])):
            count += 1
    return count

# Picks next point using Warnsdorff's heuristic.
# Returns false if it is not possible to pick
# next point.
def nextMove(a, cell):
    min_deg_idx = -1
    c = 0
    min_deg = (N + 1)
    nx = 0
    ny = 0

    # Try all N adjacent of (*x, *y) starting
    # from a random adjacent. Find the adjacent
    # with minimum degree.
    start = random.randint(0, 1000) % N
    for count in range(0, N):
        i = (start + count) % N
        nx = cell.x + cx[i]
        ny = cell.y + cy[i]
        c = getDegree(a, nx, ny)
        if ((isempty(a, nx, ny)) and c < min_deg):
            min_deg_idx = i
            min_deg = c

    # IF we could not find a next cell
    if (min_deg_idx == -1):
        return None

    # Store coordinates of next point
    nx = cell.x + cx[min_deg_idx]
    ny = cell.y + cy[min_deg_idx]

    # Mark next move
    a[ny * N + nx] = a[(cell.y) * N + (cell.x)] + 1

    # Update next point
    cell.x = nx
    cell.y = ny

    return cell

# displays the chessboard with all the legal knight's moves
def printA(a):
    for i in range(N):
        for j in range(N):
            print("%d\t" % a[j * N + i], end="")
        print()

# checks its neighbouring squares
# If the knight ends on a square that is one knight's move from the beginning square,then tour is closed
def neighbour(x, y, xx, yy):
    for i in range(N):
        if ((x + cx[i]) == xx) and ((y + cy[i]) == yy):
            return True
    return False

#  Generates the legal moves using warnsdorff's heuristics. Returns false if not possible
def findClosedTour():
    # Filling up the chessboard matrix with -1's
    a = [-1] * N * N

    # initial position
    sx = 3
    sy = 2

    # Current points are same as initial points
    cell = Cell(sx, sy)

    a[cell.y * N + cell.x] = 1  # Mark first move.

    # Keep picking next points using Warnsdorff's heuristic
    ret = None
    for i in range(N * N - 1):
        ret = nextMove(a, cell)
        if ret == None:
            return False

    # Check if tour is closed (Can end at starting point)
    if not neighbour(ret.x, ret.y, sx, sy):
        return False
    printA(a)
    return True


# Driver Code
if __name__ == '__main__':
    # While we don't get a solution
    while not findClosedTour():
        pass

# This code is contributed by Tapesh(tapeshdua420)
```

## Tests

- [`Solution1715_WarnsdorffsAlgorithmKnightsTourProblem_test.py`](../../../../../../test/python/backtracking/gfg_1715_warnsdorffs_algorithm_knights_tour_problem/Solution1715_WarnsdorffsAlgorithmKnightsTourProblem_test.py)
