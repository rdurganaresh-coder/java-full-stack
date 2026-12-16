[← Back to topic](../../branch_and_bound_README.md)

# 8 Puzzle Problem Using Branch And Bound (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/8-puzzle-problem-using-branch-and-bound/](https://www.geeksforgeeks.org/8-puzzle-problem-using-branch-and-bound/)

---

Given a 3×3 board with 8 tiles (each numbered from 1 to 8) and one empty space, the objective is to place the numbers to match the final configuration using the empty space. We can slide four adjacent tiles (left, right, above, and below) into the empty space.

![8-puzzle-Problem](../java/images/gfg_2150_8_puzzle_problem_using_branch_and_bound_diagram_1.webp)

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

![image\(6\)](../java/images/gfg_2150_8_puzzle_problem_using_branch_and_bound_diagram_2.jpg)

  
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

## Python Solutions

### Approach 1 — [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach1.py`](./Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach1.py)

```python
# Given a 3x3 board with 8 tiles (each numbered from 1 to 8) and one empty space, the objective is to
# place the numbers to match the final configuration using the empty space. We can slide four adjacent
# tiles (left, right, above, and below) into the empty space.
# Table of Content
# [Naive Approach] Using DFS - O(n!) Time and O(n!) Space
# [Naive Approach] Using BFS - O(n!) Time and O(n!) Space
# [Expected Approach] Using Branch and Bound -  O(n^2 * n!) Time and O(n^2) Space

# Import necessary libraries
from collections import deque

# Define the dimensions of the puzzle
N = 3

# Structure to store a state of the puzzle
class PuzzleState:
    def __init__(self, board, x, y, depth):
        self.board = board
        self.x = x
        self.y = y
        self.depth = depth

# Possible moves: Left, Right, Up, Down
row = [0, 0, -1, 1]
col = [-1, 1, 0, 0]

# Function to check if a given state is the goal state
def is_goal_state(board):
    goal = [[1, 2, 3], [4, 5, 6], [7, 8, 0]]
    return board == goal

# Function to check if a move is valid
def is_valid(x, y):
    return 0 <= x < N and 0 <= y < N

# Function to print the board
def print_board(board):
    for row in board:
        print(' '.join(map(str, row)))
    print("--------")

# Depth-First Search to solve the 8-puzzle problem
def solve_puzzle_dfs(start, x, y):
    stack = []
    visited = set()

    stack.append(PuzzleState(start, x, y, 0))
    visited.add(tuple(map(tuple, start)))

    while stack:
        curr = stack.pop()

        # Print the current board
        print(f'Depth: {curr.depth}')
        print_board(curr.board)

        # Check if goal state is reached
        if is_goal_state(curr.board):
            print(f'Goal state reached at depth {curr.depth}')
            return

        # Explore possible moves
        for i in range(4):
            new_x = curr.x + row[i]
            new_y = curr.y + col[i]

            if is_valid(new_x, new_y):
                new_board = [row[:] for row in curr.board]
                # Swap the tiles
                new_board[curr.x][curr.y], new_board[new_x][new_y] = new_board[new_x][new_y], new_board[curr.x][curr.y]

                # If this state has not been visited before, push to stack
                board_tuple = tuple(map(tuple, new_board))
                if board_tuple not in visited:
                    visited.add(board_tuple)
                    stack.append(PuzzleState(new_board, new_x, new_y, curr.depth + 1))

    print('No solution found (DFS Brute Force reached depth limit)')

# Driver Code
if __name__ == '__main__':
    start = [[1, 2, 3], [4, 0, 5], [6, 7, 8]]
    x, y = 1, 1

    print('Initial State:')
    print_board(start)

    solve_puzzle_dfs(start, x, y)
```

### Approach 2 — [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach2.py`](./Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach2.py)

```python
# Given a 3x3 board with 8 tiles (each numbered from 1 to 8) and one empty space, the objective is to
# place the numbers to match the final configuration using the empty space. We can slide four adjacent
# tiles (left, right, above, and below) into the empty space.
# Table of Content
# [Naive Approach] Using DFS - O(n!) Time and O(n!) Space
# [Naive Approach] Using BFS - O(n!) Time and O(n!) Space
# [Expected Approach] Using Branch and Bound -  O(n^2 * n!) Time and O(n^2) Space

# Import necessary libraries
from collections import deque

# Define the dimensions of the puzzle
N = 3

# Class to represent the state of the puzzle
class PuzzleState:
    def __init__(self, board, x, y, depth):
        self.board = board
        self.x = x
        self.y = y
        self.depth = depth

# Possible moves: Left, Right, Up, Down
row = [0, 0, -1, 1]
col = [-1, 1, 0, 0]

# Function to check if the current state is the goal state
def is_goal_state(board):
    goal = [[1, 2, 3], [4, 5, 6], [7, 8, 0]]
    return board == goal

# Function to check if a move is valid
def is_valid(x, y):
    return 0 <= x < N and 0 <= y < N

# Function to print the puzzle board
def print_board(board):
    for row in board:
        print(' '.join(map(str, row)))
    print('--------')

# BFS function to solve the 8-puzzle problem
def solve_puzzle_bfs(start, x, y):
    q = deque()
    visited = set()

    # Enqueue initial state
    q.append(PuzzleState(start, x, y, 0))
    visited.add(tuple(map(tuple, start)))

    while q:
        curr = q.popleft()

        # Print the current board state
        print(f'Depth: {curr.depth}')
        print_board(curr.board)

        # Check if goal state is reached
        if is_goal_state(curr.board):
            print(f'Goal state reached at depth {curr.depth}')
            return

        # Explore all possible moves
        for i in range(4):
            new_x = curr.x + row[i]
            new_y = curr.y + col[i]

            if is_valid(new_x, new_y):
                new_board = [row[:] for row in curr.board]
                new_board[curr.x][curr.y], new_board[new_x][new_y] = new_board[new_x][new_y], new_board[curr.x][curr.y]

                # If this state has not been visited before, push to queue
                if tuple(map(tuple, new_board)) not in visited:
                    visited.add(tuple(map(tuple, new_board)))
                    q.append(PuzzleState(new_board, new_x, new_y, curr.depth + 1))

    print('No solution found (BFS Brute Force reached depth limit)')

# Driver Code
if __name__ == '__main__':
    start = [[1, 2, 3], [4, 0, 5], [6, 7, 8]]  # Initial state
    x, y = 1, 1

    print('Initial State:')
    print_board(start)

    solve_puzzle_bfs(start, x, y)
```

### Approach 3 — [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach3.py`](./Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach3.py)

```python
# Given a 3x3 board with 8 tiles (each numbered from 1 to 8) and one empty space, the objective is to
# place the numbers to match the final configuration using the empty space. We can slide four adjacent
# tiles (left, right, above, and below) into the empty space.
# Table of Content
# [Naive Approach] Using DFS - O(n!) Time and O(n!) Space
# [Naive Approach] Using BFS - O(n!) Time and O(n!) Space
# [Expected Approach] Using Branch and Bound -  O(n^2 * n!) Time and O(n^2) Space

# State space tree node
class Node:
    def __init__(self, mat, x, y, level, parent):
        self.parent = parent
        self.mat = mat
        self.x = x
        self.y = y
        self.cost = float('inf')
        self.level = level

# Function to print N x N matrix
def print_matrix(mat):
    for row in mat:
        print(' '.join(map(str, row)))

# Bottom, left, top, right movement
row = [1, 0, -1, 0]
col = [0, -1, 0, 1]

# Function to calculate misplaced tiles
def calculate_cost(initial, final):
    count = 0
    for i in range(3):
        for j in range(3):
            if initial[i][j] != 0 and initial[i][j] != final[i][j]:
                count += 1
    return count

# Function to check if coordinates are valid
def is_safe(x, y):
    return 0 <= x < 3 and 0 <= y < 3

# Print path from root node to destination node
def print_path(root):
    if root is None:
        return
    print_path(root.parent)
    print_matrix(root.mat)
    print()

# Function to solve the 8-puzzle using Branch and Bound
def solve(initial, x, y, final):
    pq = []
    root = Node(initial, x, y, 0, None)
    root.cost = calculate_cost(initial, final)
    pq.append(root)

    while pq:
        min_node = min(pq, key=lambda n: n.cost + n.level)
        pq.remove(min_node)

        # If final state is reached, print the solution path
        if min_node.cost == 0:
            print_path(min_node)
            return

        # Generate all possible child nodes
        for i in range(4):
            new_x, new_y = min_node.x + row[i], min_node.y + col[i]
            if is_safe(new_x, new_y):
                new_mat = [row[:] for row in min_node.mat]
                new_mat[min_node.x][min_node.y], new_mat[new_x][new_y] = new_mat[new_x][new_y], new_mat[min_node.x][min_node.y]
                child = Node(new_mat, new_x, new_y, min_node.level + 1, min_node)
                child.cost = calculate_cost(child.mat, final)
                pq.append(child)

# Driver Code
if __name__ == '__main__':
    # Initial configuration
    initial = [
        [1, 0, 2],
        [3, 4, 5],
        [6, 7, 8]
    ]

    # Solvable Final configuration
    final = [
        [0, 1, 2],
        [3, 4, 5],
        [6, 7, 8]
    ]

    # Blank tile coordinates in initial configuration
    x, y = 0, 1

    solve(initial, x, y, final)
```

## Tests

- [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach1_test.py`](../../../../../../test/python/branch_and_bound/gfg_2150_8_puzzle_problem_using_branch_and_bound/Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach1_test.py)
- [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach2_test.py`](../../../../../../test/python/branch_and_bound/gfg_2150_8_puzzle_problem_using_branch_and_bound/Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach2_test.py)
- [`Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach3_test.py`](../../../../../../test/python/branch_and_bound/gfg_2150_8_puzzle_problem_using_branch_and_bound/Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach3_test.py)
