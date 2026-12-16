[← Back to Dynamic Programming](../../README.md)

# 🧩 #773 — Sliding Puzzle (Python)

## 📖 Problem Statement

On an `2 x 3` board, there are five tiles labeled from `1` to `5`, and an empty square represented by `0`. A **move** consists of choosing `0` and a 4-directionally adjacent number and swapping it.

The state of the board is solved if and only if the board is `[[1,2,3],[4,5,0]]`.

Given the puzzle board `board`, return _the least number of moves required so that the state of the board is solved_. If it is impossible for the state of the board to be solved, return `-1`.

**Example 1:**

![](../java/images/lc_0773_sliding_puzzle_img1.jpg)
    
    
    **Input:** board = [[1,2,3],[4,0,5]]
    **Output:** 1
    **Explanation:** Swap the 0 and the 5 in one move.
    

**Example 2:**

![](../java/images/lc_0773_sliding_puzzle_img2.jpg)
    
    
    **Input:** board = [[1,2,3],[5,4,0]]
    **Output:** -1
    **Explanation:** No number of moves will make the board solved.
    

**Example 3:**

![](../java/images/lc_0773_sliding_puzzle_img3.jpg)
    
    
    **Input:** board = [[4,1,2],[5,0,3]]
    **Output:** 5
    **Explanation:** 5 is the smallest number of moves that solves the board.
    An example path:
    After move 0: [[4,1,2],[5,0,3]]
    After move 1: [[4,1,2],[0,5,3]]
    After move 2: [[0,1,2],[4,5,3]]
    After move 3: [[1,0,2],[4,5,3]]
    After move 4: [[1,2,0],[4,5,3]]
    After move 5: [[1,2,3],[4,5,0]]
    

**Constraints:**

  * `board.length == 2`
  * `board[i].length == 3`
  * `0 <= board[i][j] <= 5`
  * Each value `board[i][j]` is **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0773_SlidingPuzzle_Approach1_test.py`](../../../../../../test/python/dp/lc_0773_sliding_puzzle/Solution0773_SlidingPuzzle_Approach1_test.py) · [`Solution0773_SlidingPuzzle_Approach2_test.py`](../../../../../../test/python/dp/lc_0773_sliding_puzzle/Solution0773_SlidingPuzzle_Approach2_test.py) · [`Solution0773_SlidingPuzzle_Approach3_test.py`](../../../../../../test/python/dp/lc_0773_sliding_puzzle/Solution0773_SlidingPuzzle_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0773_SlidingPuzzle_Approach1.py`](./Solution0773_SlidingPuzzle_Approach1.py)

```python
class Solution0773_SlidingPuzzle_Approach1:
    # Direction map for zero's possible moves in a flattened 1D array (2x3 board)
    directions = [
        [1, 3],
        [0, 2, 4],
        [1, 5],
        [0, 4],
        [3, 5, 1],
        [4, 2],
    ]

    def slidingPuzzle(self, board: List[List[int]]) -> int:
        # Helper method to swap characters at indices i and j in the string
        def _swap(s, i, j):
            s = list(s)
            s[i], s[j] = s[j], s[i]
            return "".join(s)

        # Convert the 2D board into a string representation to use as state
        start_state = "".join(str(num) for row in board for num in row)

        # Dictionary to store the minimum moves for each visited state
        visited = {}

        def _dfs(state, zero_pos, moves):
            # Skip if this state has been visited with fewer or equal moves
            if state in visited and visited[state] <= moves:
                return
            visited[state] = moves

            # Try moving zero to each possible adjacent position
            for next_pos in self.directions[zero_pos]:
                new_state = _swap(
                    state, zero_pos, next_pos
                )  # Swap to generate new state
                _dfs(
                    new_state, next_pos, moves + 1
                )  # Recursive DFS with updated state and move count

        # Start DFS traversal from initial board state
        _dfs(start_state, start_state.index("0"), 0)

        # Return the minimum moves required to reach the target state, or -1 if unreachable
        return visited.get("123450", -1)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0773_SlidingPuzzle_Approach2.py`](./Solution0773_SlidingPuzzle_Approach2.py)

```python
class Solution0773_SlidingPuzzle_Approach2:
    def slidingPuzzle(self, board):
        # Direction map for zero's possible moves in a 1D representation of the 2x3 board
        directions = [
            [1, 3],
            [0, 2, 4],
            [1, 5],
            [0, 4],
            [1, 3, 5],
            [2, 4],
        ]

        # Helper method to swap characters at indices i and j in the string
        def _swap(state, i, j):
            state_list = list(state)
            state_list[i], state_list[j] = state_list[j], state_list[i]
            return "".join(state_list)

        target = "123450"
        start_state = "".join(str(num) for row in board for num in row)

        visited = set()  # To store visited states
        queue = deque([start_state])
        visited.add(start_state)

        moves = 0

        # BFS to find the minimum number of moves
        while queue:
            for _ in range(len(queue)):
                current_state = queue.popleft()

                # Check if we reached the target solved state
                if current_state == target:
                    return moves

                zero_pos = current_state.index("0")
                for new_pos in directions[zero_pos]:
                    next_state = _swap(current_state, zero_pos, new_pos)

                    # Skip if this state has been visited
                    if next_state in visited:
                        continue

                    # Mark the new state as visited and add it to the queue
                    visited.add(next_state)
                    queue.append(next_state)
            moves += 1

        return -1
```

### 🐍 Python 3: BFS over Compressed States | Precomputation | O(1) Look-up | Beats 100% — [`Solution0773_SlidingPuzzle_Approach3.py`](./Solution0773_SlidingPuzzle_Approach3.py)

#### 📝 Explanation

**Concept**

We begin with the following base configuration:

<div align="center">

</div>

Since this is already the solved configuration, it requires $0~moves$ to solve.

---

First locate the position of the empty tile $“0”$.

 - Then, we swap $“0”$ with each of its neighboring tiles.
- Since $“0”$ has two valid neighbors in this configuration:
  - This produces two new states, each requiring $1~move$ to reach.

<div align="center">

</div>

---

We repeat the same process for every newly generated $state$:

- For every state, we locate the position of $“0”$ and swap it with each of its $neighboring$ tiles to generate the next states.

- Each newly generated $state$ has a move count that is $+1~greater$ than its $parent$ state.

- If a generated state has already been $seen$, we skip it.

> This is done iteratively until all valid $puzzle~configurations$ have been generated.

---

**Implementation**

Since there are only $6!$ total configuration, we can $precompute$ the minimum number of moves from the solved configuration to every reachable state.

- We can use a $Hash~Table$ or (similar structure).
- Initialize with the $base$ pattern:

$$
\begin{aligned}
moves = \{~“123450": 0~\}
\end{aligned}
$$

- This stores the $minimum~number$ of moves required to reach each state.

- It also serves as the $visited$ or $seen$ Hash Set, since any state already in the $table$ has already been processed.

>We essentially implement a $\textbf{BFS}$ over all compressed states.

---

**BFS over Compressed States**

- Each $board$ is $compressed$ into a $string$, allowing every configuration to be uniquely identified and stored in constant time.

<div align=center>

</div>

- Valid moves for each position of the empty tile are precomputed using an $adj$ matrix:
  - where $adj[i]$ contains all indices that can be swapped with position $i$.

<div align=center>

</div>

- This reduces the generation of $neighboring~states$ to simple index swaps.

**Look-up Query**

To find the $min~moves$ of a specific given pattern, simply look-up the answer in the Hash Table $moves$.

---

**Time Complexity:**
-  $Precomputation :O(6!)$
-  $Look~up ~~O(6!)$

---

**Follow-up**

> Instead of using strings, we can simply use a $6$-digit integer as keys, which means we can downgrade the memory into fixed-size arrays.

> Since we are now dealing with raw numbers, we can utilize Bit Manipulation for the precomputation.

<div align=center>

</div>

_Explanation source: [original post](https://leetcode.com/problems/sliding-puzzle/solutions/8363207/)_

```python
class Solution0773_SlidingPuzzle_Approach3:
    moves = {"123450": 0}
    adj = [[1, 3], [0, 2, 4], [1, 5], [0, 4], [1, 3, 5], [2, 4]]
    states = ["123450"]

    for s in states:
        z = s.find("0")

        for a in adj[z]:
            S = list(s)
            S[z], S[a] = S[a], S[z]

            n = "".join(S)
            if n in moves: continue
            moves[n] = moves[s] + 1

            states.append(n)

    def slidingPuzzle(self, board: list[list[int]]) -> int:
        return self.moves.get("".join(map(str, chain(*board))), -1)
```
