[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #913 — Cat and Mouse (Python)

## 📖 Problem Statement

A game on an **undirected** graph is played by two players, Mouse and Cat, who alternate turns.

The graph is given as follows: `graph[a]` is a list of all nodes `b` such that `ab` is an edge of the graph.

The mouse starts at node `1` and goes first, the cat starts at node `2` and goes second, and there is a hole at node `0`.

During each player's turn, they **must** travel along one edge of the graph that meets where they are. For example, if the Mouse is at node 1, it **must** travel to any node in `graph[1]`.

Additionally, it is not allowed for the Cat to travel to the Hole (node `0`).

Then, the game can end in three ways:

  * If ever the Cat occupies the same node as the Mouse, the Cat wins.
  * If ever the Mouse reaches the Hole, the Mouse wins.
  * If ever a position is repeated (i.e., the players are in the same position as a previous turn, and it is the same player's turn to move), the game is a draw.



Given a `graph`, and assuming both players play optimally, return

  * `1` if the mouse wins the game,
  * `2` if the cat wins the game, or
  * `0` if the game is a draw.



**Example 1:**

![](../java/images/lc_0913_cat_and_mouse_img1.jpg)
    
    
    **Input:** graph = [[2,5],[3],[0,4,5],[1,4,5],[2,3],[0,2,3]]
    **Output:** 0
    

**Example 2:**

![](../java/images/lc_0913_cat_and_mouse_img2.jpg)
    
    
    **Input:** graph = [[1,3],[0],[3],[0,2]]
    **Output:** 1
    

**Constraints:**

  * `3 <= graph.length <= 50`
  * `1 <= graph[i].length < graph.length`
  * `0 <= graph[i][j] < graph.length`
  * `graph[i][j] != i`
  * `graph[i]` is unique.
  * The mouse and the cat can always move.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0913_CatAndMouse_Approach1_test.py`](../../../../../../test/python/graphs/lc_0913_cat_and_mouse/Solution0913_CatAndMouse_Approach1_test.py) · [`Solution0913_CatAndMouse_Approach2_test.py`](../../../../../../test/python/graphs/lc_0913_cat_and_mouse/Solution0913_CatAndMouse_Approach2_test.py) · [`Solution0913_CatAndMouse_Approach3_test.py`](../../../../../../test/python/graphs/lc_0913_cat_and_mouse/Solution0913_CatAndMouse_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0913_CatAndMouse_Approach1.py`](./Solution0913_CatAndMouse_Approach1.py)

```python
class Solution0913_CatAndMouse_Approach1(object):
    def catMouseGame(self, graph):
        N = len(graph)

        # What nodes could play their turn to
        # arrive at node (m, c, t) ?
        def parents(m, c, t):
            if t == 2:
                for m2 in graph[m]:
                    yield m2, c, 3-t
            else:
                for c2 in graph[c]:
                    if c2:
                        yield m, c2, 3-t

        DRAW, MOUSE, CAT = 0, 1, 2
        color = collections.defaultdict(int)

        # degree[node] : the number of neutral children of this node
        degree = {}
        for m in xrange(N):
            for c in xrange(N):
                degree[m,c,1] = len(graph[m])
                degree[m,c,2] = len(graph[c]) - (0 in graph[c])

        # enqueued : all nodes that are colored
        queue = collections.deque([])
        for i in xrange(N):
            for t in xrange(1, 3):
                color[0, i, t] = MOUSE
                queue.append((0, i, t, MOUSE))
                if i > 0:
                    color[i, i, t] = CAT
                    queue.append((i, i, t, CAT))

        # percolate
        while queue:
            # for nodes that are colored :
            i, j, t, c = queue.popleft()
            # for every parent of this node i, j, t :
            for i2, j2, t2 in parents(i, j, t):
                # if this parent is not colored :
                if color[i2, j2, t2] is DRAW:
                    # if the parent can make a winning move (ie. mouse to MOUSE), do so
                    if t2 == c: # winning move
                        color[i2, j2, t2] = c
                        queue.append((i2, j2, t2, c))
                    # else, this parent has degree[parent]--, and enqueue if all children
                    # of this parent are colored as losing moves
                    else:
                        degree[i2, j2, t2] -= 1
                        if degree[i2, j2, t2] == 0:
                            color[i2, j2, t2] = 3 - t2
                            queue.append((i2, j2, t2, 3 - t2))

        return color[1, 2, 1]
```

### 🐍 Python 2: [Python] BFS solution with detailed explanation, TC: O(N^3), SC: O(N^2) — [`Solution0913_CatAndMouse_Approach2.py`](./Solution0913_CatAndMouse_Approach2.py)

#### 📝 Explanation

**Approach**

- In this problem, we are modeling the positions of a cat and a mouse on a graph and determining the outcome of their game given optimal play by both. The game's state can be represented as a tuple **`(mouse_position, cat_position, turn)`**, where turn indicates whose move it is.
- The initial state is **`(1, 2, MOUSE)`**, meaning the mouse starts at position 1, the cat starts at position 2, and it is the mouse's turn to move.
- Base cases:
   1. If **`mouse_position = 0`**, the mouse wins, i.e.
    **`result(mouse_position=0, cat_position=any, turn=any) = MOUSE_WIN`**
   2. If **`mouse_position = cat_position`**, the cat wins, i.e.
    **`result(mouse_position=i, cat_position=i, turn=any) = CAT_WIN`** (i >= 1)

**E.g.** Graph $$G$$
{:style='width:300px'}

Corresponding game-state graph of $$G$$
{:style='width:450px'}

- Our task is to find the result of the initial state **`(1, 2, MOUSE)`**. Given that both the cat and the mouse play optimally to minimize their chances of losing, we can use a brute-force approach to visualize their optimal strategy. The strategy involves exploring all possible moves and outcomes recursively. Here's a brute-force pseudo-code to illustrate the optimal strategy of both players:

- Obviously, the brute-force approach has exponential time complexity, we need a more optimal approach.
Since the state graph is a directed **cyclic** graph, DFS with memoization (DP top-down) is not suitable for finding the answer.
Instead, we'll use a **topology-like** algorithm based on **multi-source BFS** to find the shortest path from the **`CAT_WIN`** and **`MOUSE_WIN`** states to the initial state.

**Implementation**

**Explanation**

1. We initialize the results dictionary to store the outcome for each state. The base cases are set where the mouse wins if it reaches the hole (position 0) and the cat wins if it catches the mouse.
We also initialize the degree dictionary to store the number of possible moves from each state.
2. We use a deque to perform BFS. We start from all known winning states (**`MOUSE_WIN`** and **`CAT_WIN`**).
   - For each state, we determine the previous states that could lead to the current state.
   - We update the results for these previous states based on the current state's result.
   - If a previous state is determined to be a winning state for the current mover or has no more moves left, we update its result and add it to the queue.
3. After processing all states, we return the result for the initial state **`(1, 2, MOUSE)`**. If no result is found, it means there are no guaranteed winning paths for either the mouse or the cat from this state, we return **`DRAW`**.
By propagating results backward from known winning states, we ensure that the mouse and cat play optimally, minimizing their chances of losing.

**Complexity**

- Time complexity: $$O(n^3)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n^2)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/cat-and-mouse/solutions/5256599/)_

```python
#turns
MOUSE = 0
CAT = 1 
#states
MOUSE_WIN = 1 
CAT_WIN = 2
DRAW = 0
class Solution0913_CatAndMouse_Approach2:
    def catMouseGame(self, graph: List[List[int]]) -> int:
        n = len(graph)

        # Initialize result map with terminal states (MOUSE_WIN/CAT_WIN)
        results = {} #map (mouse_pos, cat_pos, turn) -> result
        for i in range(1, n):
            results[0, i, CAT] = results[0, i, MOUSE] = MOUSE_WIN
            results[i, i, CAT] = results[i, i, MOUSE] = CAT_WIN 

        #Compute outdegree for all possible states 
        degree = {} #map (mouse_pos, cat_pos, turn) -> number of next states
        for mouse in range(1, n):
            for cat in range(1, n):
                degree[mouse, cat, MOUSE] = len(graph[mouse]) 
                degree[mouse, cat, CAT] = len(graph[cat]) - int(0 in graph[cat])

        # Initialize the queue with terminal states
        q = deque([state for state in results.keys()])
        #BFS
        while q: 
            mouse, cat, turn = q.popleft()
            curResult = results[mouse, cat, turn]

            # Determine previous states based on the current turn
            prevStates = [] 
            if turn == MOUSE:
                prevStates = [(mouse, prevCat, CAT) for prevCat in graph[cat]]
            else:
                prevStates = [(prevMouse, cat, MOUSE) for prevMouse in graph[mouse]]

            # Update previous states based on the current state's result
            for prevState in prevStates:
                if prevState in results:
                    continue
                prevMouse, prevCat, prevTurn = prevState
                if prevCat == 0: #impossible state
                    continue 

                degree[prevState] -= 1
                isMoverWinner = ((curResult == MOUSE_WIN and prevTurn == MOUSE) or
                                 (curResult == CAT_WIN   and prevTurn == CAT))
                if isMoverWinner or degree[prevState] == 0:
                    results[prevState] = curResult 
                    q.append(prevState)

        return results.get((1, 2, MOUSE), DRAW)
```

### 🐍 Python 3: readable code — [`Solution0913_CatAndMouse_Approach3.py`](./Solution0913_CatAndMouse_Approach3.py)

```python
class Solution0913_CatAndMouse_Approach3:
    def catMouseGame(self, graph: List[List[int]]) -> int:

        n = len(graph)

        UNKNOWN, MOUSE_WIN, CAT_WIN = "unknown", "mouse_win", "cat_win"

        state_mouse_turn, state_cat_turn = [[UNKNOWN] * n for _ in range(n)], [[UNKNOWN] * n for _ in range(n)]
        degree_mouse_turn, degree_cat_turn = [[0] * n for _ in range(n)], [[0] * n for _ in range(n)]

        for mouse in range(n):
            for cat in range(n):
                degree_mouse_turn[mouse][cat] = len(graph[mouse])
                degree_cat_turn[mouse][cat] = sum(x != 0 for x in graph[cat])

        q = deque()

        for cat in range(1, n):
            state_mouse_turn[0][cat] = state_cat_turn[0][cat] = MOUSE_WIN
            q.extend([(0, cat, True), (0, cat, False)])

        for x in range(1, n):
            state_mouse_turn[x][x] = state_cat_turn[x][x] = CAT_WIN
            q.extend([(x, x, True), (x, x, False)])

        while q:
            mouse, cat, is_mouse_turn = q.popleft()

            if is_mouse_turn:
                result = state_mouse_turn[mouse][cat]
                for prev_cat in graph[cat]:
                    if prev_cat == 0 or state_cat_turn[mouse][prev_cat] != UNKNOWN:
                        continue
                    if result == CAT_WIN:
                        state_cat_turn[mouse][prev_cat] = CAT_WIN
                        q.append((mouse, prev_cat, False))
                    else:
                        degree_cat_turn[mouse][prev_cat] -= 1

                        if degree_cat_turn[mouse][prev_cat] == 0:
                            state_cat_turn[mouse][prev_cat] = MOUSE_WIN
                            q.append((mouse, prev_cat, False))

            else:
                result = state_cat_turn[mouse][cat]
                for prev_mouse in graph[mouse]:
                    if state_mouse_turn[prev_mouse][cat] != UNKNOWN:
                        continue
                    if result == MOUSE_WIN:
                        state_mouse_turn[prev_mouse][cat] = MOUSE_WIN
                        q.append((prev_mouse, cat, True))
                    else:
                        degree_mouse_turn[prev_mouse][cat] -= 1

                        if degree_mouse_turn[prev_mouse][cat] == 0:
                            state_mouse_turn[prev_mouse][cat] = CAT_WIN
                            q.append((prev_mouse, cat, True))

        result = state_mouse_turn[1][2]

        if result == MOUSE_WIN:
            return 1
        elif result == CAT_WIN:
            return 2
        else:
            return 0
```
