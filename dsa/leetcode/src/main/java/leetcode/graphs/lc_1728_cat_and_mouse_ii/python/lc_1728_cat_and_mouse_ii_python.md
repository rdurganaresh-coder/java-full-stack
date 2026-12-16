[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #1728 — Cat and Mouse II (Python)

## 📖 Problem Statement

A game is played by a cat and a mouse named Cat and Mouse.

The environment is represented by a `grid` of size `rows x cols`, where each element is a wall, floor, player (Cat, Mouse), or food.

  * Players are represented by the characters `'C'`(Cat)`,'M'`(Mouse).
  * Floors are represented by the character `'.'` and can be walked on.
  * Walls are represented by the character `'#'` and cannot be walked on.
  * Food is represented by the character `'F'` and can be walked on.
  * There is only one of each character `'C'`, `'M'`, and `'F'` in `grid`.



Mouse and Cat play according to the following rules:

  * Mouse **moves first** , then they take turns to move.
  * During each turn, Cat and Mouse can jump in one of the four directions (left, right, up, down). They cannot jump over the wall nor outside of the `grid`.
  * `catJump, mouseJump` are the maximum lengths Cat and Mouse can jump at a time, respectively. Cat and Mouse can jump less than the maximum length.
  * Staying in the same position is allowed.
  * Mouse can jump over Cat.



The game can end in 4 ways:

  * If Cat occupies the same position as Mouse, Cat wins.
  * If Cat reaches the food first, Cat wins.
  * If Mouse reaches the food first, Mouse wins.
  * If Mouse cannot get to the food within 1000 turns, Cat wins.



Given a `rows x cols` matrix `grid` and two integers `catJump` and `mouseJump`, return `true` _if Mouse can win the game if both Cat and Mouse play optimally, otherwise return_`false`.

**Example 1:**

![](../java/images/lc_1728_cat_and_mouse_ii_img1.png)
    
    
    **Input:** grid = ["####F","#C...","M...."], catJump = 1, mouseJump = 2
    **Output:** true
    **Explanation:** Cat cannot catch Mouse on its turn nor can it get the food before Mouse.
    

**Example 2:**

![](../java/images/lc_1728_cat_and_mouse_ii_img2.png)
    
    
    **Input:** grid = ["M.C...F"], catJump = 1, mouseJump = 4
    **Output:** true
    

**Example 3:**
    
    
    **Input:** grid = ["M.C...F"], catJump = 1, mouseJump = 3
    **Output:** false
    

**Constraints:**

  * `rows == grid.length`
  * `cols = grid[i].length`
  * `1 <= rows, cols <= 8`
  * `grid[i][j]` consist only of characters `'C'`, `'M'`, `'F'`, `'.'`, and `'#'`.
  * There is only one of each character `'C'`, `'M'`, and `'F'` in `grid`.
  * `1 <= catJump, mouseJump <= 8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1728_CatAndMouseIi_Approach1_test.py`](../../../../../../test/python/graphs/lc_1728_cat_and_mouse_ii/Solution1728_CatAndMouseIi_Approach1_test.py) · [`Solution1728_CatAndMouseIi_Approach2_test.py`](../../../../../../test/python/graphs/lc_1728_cat_and_mouse_ii/Solution1728_CatAndMouseIi_Approach2_test.py) · [`Solution1728_CatAndMouseIi_Approach3_test.py`](../../../../../../test/python/graphs/lc_1728_cat_and_mouse_ii/Solution1728_CatAndMouseIi_Approach3_test.py)

### 🐍 Python 1: Cat and Mouse II — Game Theory & BFS/DP on Grid State Space. — [`Solution1728_CatAndMouseIi_Approach1.py`](./Solution1728_CatAndMouseIi_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/cat-and-mouse-ii/solutions/8128073/)_

```python
class Solution1728_CatAndMouseIi_Approach1:
    def canMouseWin(self, grid: List[str], catJump: int, mouseJump: int) -> bool:
        m, n = len(grid), len(grid[0]) # dimensions 
        walls = set()
        for i in range(m):
            for j in range(n):
                if grid[i][j] == "F": food = (i, j)
                elif grid[i][j] == "C": cat = (i, j)
                elif grid[i][j] == "M": mouse = (i, j)
                elif grid[i][j] == "#": walls.add((i, j))

        @lru_cache(None)
        def fn(cat, mouse, turn): 
            """Return True if mouse wins."""
            if cat == food or cat == mouse or turn >= m*n*2: return False 
            if mouse == food: return True  # mouse reaching food

            if not turn & 1: # mouse moving 
                x, y = mouse
                for dx, dy in (-1, 0), (0, 1), (1, 0), (0, -1): 
                    for jump in range(0, mouseJump+1):
                        xx, yy = x+jump*dx, y+jump*dy
                        if not (0 <= xx < m and 0 <= yy < n) or (xx, yy) in walls: break 
                        if fn(cat, (xx, yy), turn+1): return True 
                return False 
            else: # cat moving
                x, y = cat
                for dx, dy in (-1, 0), (0, 1), (1, 0), (0, -1): 
                    for jump in range(0, catJump+1):
                        xx, yy = x+jump*dx, y+jump*dy
                        if not (0 <= xx < m and 0 <= yy < n) or (xx, yy) in walls: break 
                        if not fn((xx, yy), mouse, turn+1): return False
                return True

        return fn(cat, mouse, 0)
```

### 🐍 Python 2: 1728. Cat and Mouse II — [`Solution1728_CatAndMouseIi_Approach2.py`](./Solution1728_CatAndMouseIi_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem is a **two-player game** where both players play optimally:

* Mouse wants to reach `F`.
* Cat wants to catch Mouse or reach `F` first.
* Mouse moves first.
* Each state depends on:

  * Mouse position
  * Cat position
  * Whose turn it is

A straightforward DFS can work conceptually, but there is a problem: **cycles**.

For example, Mouse and Cat can repeatedly stay in place or move back and forth. Therefore, simply doing recursive minimax with memoization can leave many states unresolved.

The key idea is to solve the game **backwards** using **retrograde BFS**.

We classify every state as:

Then we start from states whose result is already obvious:

* Mouse is on food → Mouse wins.
* Cat is on food → Cat wins.
* Cat and Mouse occupy the same cell → Cat wins.

From those known states, we work backwards and determine the result of previous states.

---

**Approach**

**1. Represent every cell by one integer**

For a cell `(r, c)`:

Since the grid is at most `8 × 8`, there are at most:

So a game state can be represented as:

There are at most:

states.

---

**2. Precompute all possible moves**

For every non-wall cell, calculate where Mouse and Cat can move.

For example, if:

from a cell, Mouse can:

But movement stops when:

* we leave the grid, or
* we encounter a wall.

The important part is:

because **staying in the same position is allowed**.

We calculate these moves separately for Mouse and Cat because their jump lengths can be different.

---

**3. Build reverse moves**

Suppose:

is a possible move.

We also store:

in a reverse list.

Why?

Because our BFS starts from known winning states and asks:

> "Which previous states could have moved into this state?"

For example:

If `(Mouse, B, MouseTurn)` is known to be a Cat-winning state, then a previous state `(Mouse, A, CatTurn)` may also be Cat-winning because Cat can deliberately move from `A` to `B`.

That's exactly why we need:

---

**4. `degree` tells us how many moves remain**

For every state we store the number of possible moves.

For Mouse's turn:

For Cat's turn:

Think of `degree` as:

> "How many possible moves have not yet been proven bad?"

This is the most important idea in the retrograde BFS.

---

**5. Initialize terminal states**

**Mouse reaches food**

Mouse has already won:

---

**Cat reaches food**

Cat wins:

---

**Cat catches Mouse**

Cat wins:

All these states are inserted into the queue.

---

**6. Retrograde BFS**

Now we repeatedly remove a known state from the queue.

Suppose we have:

We want to find states that could have existed **one move before** it.

---

**Case 1: `turn == 0`**

This means the current state is **Mouse's turn**.

Therefore, the previous state must have been **Cat's turn**.

The Cat could have moved from:

So we examine:

Now suppose the current state is Cat-winning:

Then Cat could intentionally make that move.

Therefore:

So:

This follows the game principle:

> If a player has **at least one move** that guarantees their victory, they choose it.

---

**Otherwise**

If the current state is Mouse-winning:

then this particular Cat move is bad for Cat.

We remove one possible move:

If **all** Cat's moves lead to Mouse-winning states:

then Cat has no way to win.

Therefore:

So the previous state is Mouse-winning.

---

**Case 2: `turn == 1`**

Now it is **Cat's turn**.

Therefore, the previous state was **Mouse's turn**.

Mouse could have moved:

So:

If the current state is Mouse-winning:

then Mouse has a move that leads to victory.

Therefore the previous state is also Mouse-winning:

---

**Otherwise**

If the current state is Cat-winning:

then this particular Mouse move is bad.

Decrease:

If **all** Mouse moves lead to Cat-winning states:

then Mouse cannot escape.

Therefore:

---

**Why this works**

The logic can be summarized as:

**Mouse's turn**

Mouse needs **ONE winning move**.

If **every** Mouse move loses:

---

**Cat's turn**

Cat needs **ONE winning move**.

If **every** Cat move loses:

This is essentially **game-theoretic minimax**, but performed backwards instead of recursively.

---

**Important correction to your previous DFS solution**

Your earlier solution used:

inside recursive DFS.

That approach can consume a huge amount of memory because the `turn` value becomes part of the cached state:

So you can potentially have thousands of copies of the same `(mouse, cat)` configuration.

That's why you encountered:

The retrograde solution avoids storing `turn = 0...1000` as part of the state.

It only stores:

where `turn` is simply:

---

**Complexity**

Let:

Since:

we have:

There are:

game states, because each state has a Mouse position and Cat position.

There are two turns:

states.

Each state can have up to `O(N)` moves.

Therefore the retrograde BFS takes approximately:

**Time**

plus move preprocessing.

With `N <= 64`, this is easily manageable.

**Space**

We store:

* game states
* degrees
* move lists
* reverse move lists
* BFS queue

So:

for the game-state portion, with additional move-storage of roughly `O(N × jump)`.

Overall:

where `J <= 8`.

Because the grid has at most 64 cells, this is small.

---

**One-line interview explanation**

> **“I model each `(mouse position, cat position, turn)` as a game state, mark terminal winning states, and use reverse BFS with a degree count to propagate wins: a player wins if they have at least one winning move, while they lose if all their possible moves lead to the opponent's win.”**

_Explanation source: [original post](https://leetcode.com/problems/cat-and-mouse-ii/solutions/8492014/)_

```python
from collections import deque

class Solution1728_CatAndMouseIi_Approach2:
    def canMouseWin(self, grid: list[str], catJump: int, mouseJump: int) -> bool:

        R = len(grid)
        C = len(grid[0])
        N = R * C

        mouse = cat = food = 0

        # Find Mouse, Cat and Food
        for r in range(R):
            for c in range(C):
                if grid[r][c] == 'M':
                    mouse = r * C + c
                elif grid[r][c] == 'C':
                    cat = r * C + c
                elif grid[r][c] == 'F':
                    food = r * C + c

        # All non-wall cells
        cells = []

        for r in range(R):
            for c in range(C):
                if grid[r][c] != '#':
                    cells.append(r * C + c)

        # Generate possible moves
        def get_moves(pos, jump):

            r = pos // C
            c = pos % C

            # Staying is allowed
            moves = [pos]

            directions = [
                (1, 0),
                (-1, 0),
                (0, 1),
                (0, -1)
            ]

            for dr, dc in directions:

                for step in range(1, jump + 1):

                    nr = r + dr * step
                    nc = c + dc * step

                    # Outside grid
                    if nr < 0 or nr >= R or nc < 0 or nc >= C:
                        break

                    # Cannot cross a wall
                    if grid[nr][nc] == '#':
                        break

                    moves.append(nr * C + nc)

            return moves

        # Precompute moves
        mouse_moves = [[] for _ in range(N)]
        cat_moves = [[] for _ in range(N)]

        for p in cells:
            mouse_moves[p] = get_moves(p, mouseJump)
            cat_moves[p] = get_moves(p, catJump)

        # Reverse moves
        mouse_prev = [[] for _ in range(N)]
        cat_prev = [[] for _ in range(N)]

        for p in cells:

            for nxt in mouse_moves[p]:
                mouse_prev[nxt].append(p)

            for nxt in cat_moves[p]:
                cat_prev[nxt].append(p)

        # 0 = unknown
        # 1 = Mouse wins
        # 2 = Cat wins

        size = N * N * 2
        result = bytearray(size)

        # Number of unexplored moves
        degree = [0] * size

        def state_id(m, c, turn):
            return ((m * N) + c) * 2 + turn

        # Initialize degrees
        for m in cells:
            for c in cells:

                degree[state_id(m, c, 0)] = len(mouse_moves[m])
                degree[state_id(m, c, 1)] = len(cat_moves[c])

        q = deque()

        # Mouse reaches food
        for c in cells:

            if c != food:

                idx = state_id(food, c, 0)
                result[idx] = 1
                q.append((food, c, 0))

                idx = state_id(food, c, 1)
                result[idx] = 1
                q.append((food, c, 1))

        # Cat catches Mouse
        for m in cells:

            idx = state_id(m, m, 0)
            result[idx] = 2
            q.append((m, m, 0))

            idx = state_id(m, m, 1)
            result[idx] = 2
            q.append((m, m, 1))

        # Cat reaches food
        for m in cells:

            if m != food:

                idx = state_id(m, food, 0)
                result[idx] = 2
                q.append((m, food, 0))

                idx = state_id(m, food, 1)
                result[idx] = 2
                q.append((m, food, 1))

        # Retrograde BFS
        while q:

            m, c, turn = q.popleft()

            current = result[state_id(m, c, turn)]

            # Current state is Mouse's turn.
            # Previous state was Cat's turn.
            if turn == 0:

                for prev_c in cat_prev[c]:

                    idx = state_id(m, prev_c, 1)

                    if result[idx] != 0:
                        continue

                    # Cat can choose this winning move.
                    if current == 2:

                        result[idx] = 2
                        q.append((m, prev_c, 1))

                    else:

                        # This Cat move loses.
                        degree[idx] -= 1

                        # Every Cat move loses.
                        if degree[idx] == 0:

                            result[idx] = 1
                            q.append((m, prev_c, 1))

            # Current state is Cat's turn.
            # Previous state was Mouse's turn.
            else:

                for prev_m in mouse_prev[m]:

                    idx = state_id(prev_m, c, 0)

                    if result[idx] != 0:
                        continue

                    # Mouse can choose this winning move.
                    if current == 1:

                        result[idx] = 1
                        q.append((prev_m, c, 0))

                    else:

                        # This Mouse move loses.
                        degree[idx] -= 1

                        # Every Mouse move loses.
                        if degree[idx] == 0:

                            result[idx] = 2
                            q.append((prev_m, c, 0))

        # Mouse moves first
        return result[state_id(mouse, cat, 0)] == 1
```

### 🐍 Python 3: Solution Easy Cat and Mouse II with Python3 and Python — [`Solution1728_CatAndMouseIi_Approach3.py`](./Solution1728_CatAndMouseIi_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem involves a game between a mouse and a cat on a grid. The goal is to determine whether the mouse can win the game, assuming both players play optimally. The mouse wins by reaching the food first, while the cat wins if it catches the mouse, gets the food first, or if the mouse cannot get to the food within 1000 turns.

We can think of this as a game theory problem where we explore all possible positions the cat and mouse can take, and label the states (positions) as winning or losing positions. We can then use a depth-first search (DFS) approach to determine whether there is a path where the mouse can reach the food before the cat, given that both players are playing optimally.

**Approach**

1. **Game Representation:**
   The game is represented by a grid with 'C' for cat, 'M' for mouse, 'F' for food, '.' for floor, and '#' for walls. The grid has a fixed size of `rows x cols`, and both the cat and the mouse can jump in four directions (up, down, left, right) with a maximum jump length for each player.

2. **State Exploration:**
   We'll use a recursive DFS approach to explore the game state. At each state, it's either the mouse's turn or the cat's turn. We'll check the valid moves and recursively check the outcome of each move, considering:
   - If the mouse reaches the food, it wins.
   - If the cat reaches the mouse or the food, the cat wins.
   - If the mouse cannot reach the food within 1000 turns, the cat wins.

3. **Memoization:**
   Since there are overlapping subproblems (multiple ways to reach the same state), we can optimize using memoization (with `lru_cache`) to store the results of previously computed states.

4. **Edge Cases:**
   - If the mouse is already on the food, it wins.
   - If the cat starts on the mouse or the food, the cat wins immediately.

**Complexity**

- **Time complexity:** The time complexity is primarily determined by the number of recursive calls. In the worst case, there are 8 possible directions (4 for each player) and 64 possible grid positions (for a grid of size 8x8). Therefore, the time complexity is roughly \(O(64 \times 64 \times 4 \times 1000)\), which is manageable for a grid of this size.

- **Space complexity:** The space complexity is dominated by the memoization cache, which stores the results for each state of the game. This is also roughly \(O(64 \times 64)\) since we store results for each unique position of the cat, mouse, and turn.

**Explanation of the Code**

1. **Grid Setup:**
   We extract the positions of the Cat ('C'), Mouse ('M'), and Food ('F') from the grid.

2. **DFS Function:**
   - The `dfs` function is called recursively to explore possible moves.
   - The function checks if the game reaches a terminal state (e.g., the cat catches the mouse, or the mouse reaches the food).
   - The base case conditions handle the termination of the game based on the positions of the players.

3. **Memoization:**
   We use the `@lru_cache` decorator to memoize the results of the DFS calls, reducing redundant calculations for the same state.

4. **Turn-based Simulation:**
   - The mouse moves first (even turns) and tries to find a valid move to the food.
   - The cat moves second (odd turns) and tries to prevent the mouse from reaching the food.

**Example Walkthrough**

**Example 1**

Input: `grid = ["####F", "#C...", "M...."], catJump = 1, mouseJump = 2`

- The mouse can move up to 2 steps at a time, and the cat can move up to 1 step.
- The mouse will avoid the cat and reach the food first.

Output: `true` (Mouse wins).

**Example 2**

Input: `grid = ["M.C...F"], catJump = 1, mouseJump = 4`

- The mouse can jump 4 steps, while the cat can only jump 1.
- The mouse can move to the food without getting caught.

Output: `true` (Mouse wins).

**Example 3**

Input: `grid = ["M.C...F"], catJump = 1, mouseJump = 3`

- The mouse cannot avoid the cat in this case, and the cat will catch the mouse or reach the food first.

Output: `false` (Cat wins).

_Explanation source: [original post](https://leetcode.com/problems/cat-and-mouse-ii/solutions/6683197/)_

```python
from functools import lru_cache
from typing import List

class Solution1728_CatAndMouseIi_Approach3:
    def canMouseWin(self, grid: List[str], catJump: int, mouseJump: int) -> bool:
        rows = len(grid)
        cols = len(grid[0]) if rows > 0 else 0

        # Find initial positions of Cat, Mouse, and Food
        cat_pos = mouse_pos = food_pos = None
        for i in range(rows):
            for j in range(cols):
                if grid[i][j] == 'C':
                    cat_pos = (i, j)
                elif grid[i][j] == 'M':
                    mouse_pos = (i, j)
                elif grid[i][j] == 'F':
                    food_pos = (i, j)

        # Directions: up, down, left, right
        directions = [(-1, 0), (1, 0), (0, -1), (0, 1)]

        @lru_cache(maxsize=None)
        def dfs(turn, cat_i, cat_j, mouse_i, mouse_j):
            # Terminating conditions
            if turn > 1000:  # Mouse can't reach food within 1000 turns
                return False
            if (cat_i, cat_j) == (mouse_i, mouse_j):  # Cat catches Mouse
                return False
            if (cat_i, cat_j) == food_pos:  # Cat reaches Food first
                return False
            if (mouse_i, mouse_j) == food_pos:  # Mouse reaches Food first
                return True

            # If it's the mouse's turn
            if turn % 2 == 0:  
                for di, dj in directions:
                    for step in range(1, mouseJump + 1):
                        ni, nj = mouse_i + di * step, mouse_j + dj * step
                        if 0 <= ni < rows and 0 <= nj < cols:
                            if grid[ni][nj] == '#':  # Wall
                                break
                            if dfs(turn + 1, cat_i, cat_j, ni, nj):
                                return True
                        else:
                            break  # Out of bounds
                # Mouse can also choose to stay in place
                if dfs(turn + 1, cat_i, cat_j, mouse_i, mouse_j):
                    return True
                return False
            else:  # Cat's turn
                for di, dj in directions:
                    for step in range(1, catJump + 1):
                        ni, nj = cat_i + di * step, cat_j + dj * step
                        if 0 <= ni < rows and 0 <= nj < cols:
                            if grid[ni][nj] == '#':  # Wall
                                break
                            if not dfs(turn + 1, ni, nj, mouse_i, mouse_j):
                                return False
                        else:
                            break  # Out of bounds
                # Cat can also choose to stay in place
                if not dfs(turn + 1, cat_i, cat_j, mouse_i, mouse_j):
                    return False
                return True

        return dfs(0, cat_pos[0], cat_pos[1], mouse_pos[0], mouse_pos[1])
```
