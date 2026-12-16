[← Back to Matrices & Grids](../../README.md)

# 🧩 #909 — Snakes and Ladders (Python)

## 📖 Problem Statement

You are given an `n x n` integer matrix `board` where the cells are labeled from `1` to `n^2` in a [**Boustrophedon style**](https://en.wikipedia.org/wiki/Boustrophedon) starting from the bottom left of the board (i.e. `board[n - 1][0]`) and alternating direction each row.

You start on square `1` of the board. In each move, starting from square `curr`, do the following:

  * Choose a destination square `next` with a label in the range `[curr + 1, min(curr + 6, n^2)]`. 
    * This choice simulates the result of a standard **6-sided die roll** : i.e., there are always at most 6 destinations, regardless of the size of the board.
  * If `next` has a snake or ladder, you **must** move to the destination of that snake or ladder. Otherwise, you move to `next`.
  * The game ends when you reach the square `n^2`.



A board square on row `r` and column `c` has a snake or ladder if `board[r][c] != -1`. The destination of that snake or ladder is `board[r][c]`. Squares `1` and `n^2` are not the starting points of any snake or ladder.

Note that you only take a snake or ladder at most once per dice roll. If the destination to a snake or ladder is the start of another snake or ladder, you do **not** follow the subsequent snake or ladder.

  * For example, suppose the board is `[[-1,4],[-1,3]]`, and on the first move, your destination square is `2`. You follow the ladder to square `3`, but do **not** follow the subsequent ladder to `4`.



Return _the least number of dice rolls required to reach the square_`n^2` _. If it is not possible to reach the square, return_`-1`.

**Example 1:**

![](../java/images/lc_0909_snakes_and_ladders_img1.png)
    
    
    **Input:** board = [[-1,-1,-1,-1,-1,-1],[-1,-1,-1,-1,-1,-1],[-1,-1,-1,-1,-1,-1],[-1,35,-1,-1,13,-1],[-1,-1,-1,-1,-1,-1],[-1,15,-1,-1,-1,-1]]
    **Output:** 4
    **Explanation:** 
    In the beginning, you start at square 1 (at row 5, column 0).
    You decide to move to square 2 and must take the ladder to square 15.
    You then decide to move to square 17 and must take the snake to square 13.
    You then decide to move to square 14 and must take the ladder to square 35.
    You then decide to move to square 36, ending the game.
    This is the lowest possible number of moves to reach the last square, so return 4.
    

**Example 2:**
    
    
    **Input:** board = [[-1,-1],[-1,3]]
    **Output:** 1
    

**Constraints:**

  * `n == board.length == board[i].length`
  * `2 <= n <= 20`
  * `board[i][j]` is either `-1` or in the range `[1, n^2]`.
  * The squares labeled `1` and `n^2` are not the starting points of any snake or ladder.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0909_SnakesAndLadders_Approach1_test.py`](../../../../../../test/python/matrix/lc_0909_snakes_and_ladders/Solution0909_SnakesAndLadders_Approach1_test.py) · [`Solution0909_SnakesAndLadders_Approach2_test.py`](../../../../../../test/python/matrix/lc_0909_snakes_and_ladders/Solution0909_SnakesAndLadders_Approach2_test.py) · [`Solution0909_SnakesAndLadders_Approach3_test.py`](../../../../../../test/python/matrix/lc_0909_snakes_and_ladders/Solution0909_SnakesAndLadders_Approach3_test.py)

### 🐍 Python 1: Step-by-step > Interview Simulation > Beginner Friendly  > Video Solution > C++|Python3|Java — [`Solution0909_SnakesAndLadders_Approach1.py`](./Solution0909_SnakesAndLadders_Approach1.py)

#### 📝 Explanation

---

**🎤 **Interviewer**

Let's discuss **Leetcode 909. Snakes and Ladders**. Can you walk me through how you'd approach solving it?

---

**👨‍💻 **Candidate (Initial Approach - Brute Force DFS)**

Sure! The goal is to reach the last square on a board from square 1, using a die (1–6 steps), while handling snakes and ladders.

**📌 Naive idea**

I can use **DFS**, trying every possible path and backtracking. But this will **TLE** because the same positions will be visited multiple times with worse path lengths.

Let’s skip DFS since it’s exponential and instead move to **BFS**, which is optimal for shortest path problems on unweighted graphs.

---

**👨‍💻 **Candidate (Optimized BFS Approach)**

Think of the board as a **graph**, where each square is a node. From each node, I can move up to 6 nodes ahead. If I land on a snake or ladder (board value != -1), I teleport to the destination.

**🎯 Goal**

Use **BFS** starting from square 1 to reach square n² with the **minimum number of dice rolls**.

---

**🔍 Key Challenges**

* The board is a **2D array**, but we need to treat it as **1D** with **Boustrophedon numbering** (zig-zag). So we need a function to **map position → (row, col)**.

---

---

**🧠 **Interviewer**

Great! What’s the time and space complexity?

---

**👨‍💻 **Candidate**

* **Time Complexity:** O(N²), since at most we explore each cell once (total N² cells).
* **Space Complexity:** O(N²) for the visited set and BFS queue.

---

**🧠 **Interviewer (Follow-up 1)**

Can you handle boards with multiple snakes and ladders forming loops?

---

**👨‍💻 **Candidate**

Yes! Since we’re using a **visited set**, we avoid revisiting positions — even if snakes and ladders loop back. BFS ensures we always take the **shortest path**, and loops won't cause infinite recursion or reprocessing.

---

**🧠 **Interviewer (Follow-up 2)**

What if the board has portals like bi-directional ladders? How would that change your logic?

---

**👨‍💻 **Candidate**

If ladders or portals become **bi-directional**, then the graph becomes **undirected**, and BFS might re-enter previously visited nodes with fewer moves. So we'd need to:

* Track the **shortest distance** to each cell (`dist` map).
* Only update and enqueue a node if a **shorter path** is found.

Here’s a quick adaptation:

---

**🧠 **Interviewer (Follow-up 3)**

Suppose the board is huge, like 10⁶ x 10⁶. How would you optimize memory?

---

**👨‍💻 **Candidate**

If the board is **sparse**, with very few snakes/ladders, we can:

* Avoid storing the whole 2D board.
* Store only the snake/ladder mappings in a `dict`.

This reduces memory from O(N²) to O(K) where K is the number of snakes/ladders.

---

**✅ Summary**

* Used **BFS** for shortest path.
* Handled Boustrophedon mapping cleanly.
* Made the solution scalable with follow-up optimizations.

---

**Please upvote , it will motivate me to bring out such interview simulation solutions daily**

_Explanation source: [original post](https://leetcode.com/problems/snakes-and-ladders/solutions/6797282/)_

```python
from collections import deque

class Solution0909_SnakesAndLadders_Approach1:
    def snakesAndLadders(self, board: list[list[int]]) -> int:
        n = len(board)

        def get_coordinates(pos: int) -> tuple[int, int]:
            """Convert 1-based position to (row, col) with zig-zag handling."""
            r, c = divmod(pos - 1, n)
            row = n - 1 - r
            col = c if r % 2 == 0 else n - 1 - c
            return row, col

        visited = set()
        queue = deque([(1, 0)])  # (square number, moves)

        while queue:
            pos, moves = queue.popleft()
            for i in range(1, 7):
                next_pos = pos + i
                if next_pos > n * n:
                    continue
                r, c = get_coordinates(next_pos)
                if board[r][c] != -1:
                    next_pos = board[r][c]
                if next_pos == n * n:
                    return moves + 1
                if next_pos not in visited:
                    visited.add(next_pos)
                    queue.append((next_pos, moves + 1))
        return -1
```

### 🐍 Python 2: 🎲 Snakes and Ladders: Minimum Moves to Reach the End — [`Solution0909_SnakesAndLadders_Approach2.py`](./Solution0909_SnakesAndLadders_Approach2.py)

#### 📝 Explanation

**💭 Intuition**

Imagine the board as a flattened 1D array where each move takes you forward 1 to 6 steps like in a real dice roll. Snakes and ladders act as teleporters to new positions. This naturally leads to a shortest path problem.

**🛠️ Approach**

We simulate the board as a linear structure and use **Breadth-First Search (BFS)** to find the minimum number of moves needed to reach the last cell.

* First, flatten the board into a 1D array while accounting for the alternating direction in each row.
* Use a queue to perform BFS from the first cell.
* For each move (1 to 6 steps ahead), if the next cell has a snake or ladder, jump to the destination.
* Track the minimum moves required to reach each cell using a distance array.

**⏱️ Complexity**

* **Time complexity:** $O(n^2)$ – Each cell is visited once, and each can look ahead up to 6 cells.
* **Space complexity:** $O(n^2)$ – For storing positions and visited distances.

**✅ Code**

[]()

_Explanation source: [original post](https://leetcode.com/problems/snakes-and-ladders/solutions/6797417/)_

```python
from collections import deque

class Solution0909_SnakesAndLadders_Approach2:
    def snakesAndLadders(self, board):
        n = len(board)

        def get_pos(num):
            r, c = divmod(num - 1, n)
            if r % 2 == 0:
                return (n - 1 - r, c)
            return (n - 1 - r, n - 1 - c)

        visited = [False] * (n * n + 1)
        q = deque([1])
        visited[1] = True
        moves = 0

        while q:
            for _ in range(len(q)):
                curr = q.popleft()
                if curr == n * n:
                    return moves
                for i in range(1, 7):
                    nxt = curr + i
                    if nxt > n * n:
                        continue
                    r, c = get_pos(nxt)
                    if board[r][c] != -1:
                        nxt = board[r][c]
                    if not visited[nxt]:
                        visited[nxt] = True
                        q.append(nxt)
            moves += 1

        return -1
```

### 🐍 Python 3: Python 3   ||   16 lines,  w/ brief comments   ||   T/S: 97% / 98% — [`Solution0909_SnakesAndLadders_Approach3.py`](./Solution0909_SnakesAndLadders_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/snakes-and-ladders/submissions/1649314994/](https://leetcode.com/problems/snakes-and-ladders/submissions/1649314994/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ the number of cells in `board`.

_Explanation source: [original post](https://leetcode.com/problems/snakes-and-ladders/solutions/3092588/)_

```python
class Solution0909_SnakesAndLadders_Approach3:
    def snakesAndLadders(self, board: List[List[int]]) -> int:

        board.reverse()                                     #  <–– convert the board to 1D list
        for i in range(1,len(board),2): board[i].reverse()
        arr = [None]+list(chain(*board))                    #  <–– add an initial element (None) 
                                                            #      to make indexing simpler

        n, queue, seen, ct = len(arr)-1, deque([1]), {1}, 0               

        while queue:                                        #  <–– BFS search for arr[n]
            lenQ = len(queue)

            for _ in range(lenQ):                           #  <–– one level of BFS

                cur = queue.popleft()
                if cur == n: return ct

                for i in range(cur+1, min(cur+7,n+1)):      #  <–– iterate through the possible next moves
                    nxt = arr[i] if arr[i]+1 else i         #  <–– determine whether snake or ladder

                    if nxt in seen: continue                #  <–– avoid revisiting positions        
                    seen.add(nxt)
                    queue.append(nxt)                       #  <–– build queue for next level

            ct += 1                    

        return -1
```
