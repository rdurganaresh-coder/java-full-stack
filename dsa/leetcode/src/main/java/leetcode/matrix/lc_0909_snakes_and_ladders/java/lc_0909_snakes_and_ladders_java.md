<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #909 — Snakes and Ladders

### *Matrices & Grids · Array, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#909** | 🟡 Medium | Array, Breadth-First Search, Matrix | [`Solution0909_SnakesAndLadders_Approach1.java`](./Solution0909_SnakesAndLadders_Approach1.java) · [`Solution0909_SnakesAndLadders_Approach2.java`](./Solution0909_SnakesAndLadders_Approach2.java) · [`Solution0909_SnakesAndLadders_Approach3.java`](./Solution0909_SnakesAndLadders_Approach3.java) | [Open Problem](https://leetcode.com/problems/snakes-and-ladders/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

![](./images/lc_0909_snakes_and_ladders_img1.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Using BFS |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution0909_SnakesAndLadders_Approach1.java`](./Solution0909_SnakesAndLadders_Approach1.java)

#### 📝 Explanation

**🚀 Using BFS**

- Let's break the down the approach into **3 simple steps**, kindly check out the **example walkthrough** for sure as it'll make the problem seem **much simpler**.
**1️⃣ Step 1 → Initialize Distances & Queue**

- We initialize array `min_rolls`, where `min_rolls[i]` is the minimum number of rolls required to reach cell `i`.
- We start with `min_rolls[1] = 0` as we're initially at cell `1`.
- A queue is also used to here which assists us in the **BFS**.

---
**2️⃣ Step 2 → BFS**

- While the queue isn't empty, we pop the front square of it and for each outcome after rolling the die (from 1 to 6), we use `t` to store the move.
- We then find the row and col of our position using `row` and `cols` which converts our location to 0 based indexing and computes then from bottom and left respectively.

---
**3️⃣ Step 3 → Reached the end**

- We use this condition to check that if we've reached the $$n^2$$ cell then we simply terminate our bfs and return `min_rolls[x] + 1`.
- Else we set `d[y] = d[x] + 1` and continue with our bfs.

---
**🚶‍♂️ Example Walkthrough**

- Let's take an example of `10 * 10 = 100` cells board.
- We have the board given as :

- The board for this looks like (drew by me) :

- So here the **best set of moves** are :
- **Move 1:** Roll a 1 and climb the ladder from the 2nd cell to the 38th cell.
- The moves are shown in **red arrows**.

- **Move 2:** We now roll a 6 and move to the 44th cell

- **Move 3:** We can move roll a 2 and move to the 46th cell and take the snake down to the 25th cell.

- **Move 4:** Roll a 3 and climb the ladder from the 28th cell to the 84th cell.

- Now we simply need to move from the cell 84 to 100 by rolling `[6, 6, 4]` i.e in **3 moves**.
- So the **total moves** taken were **7**.
- Now let's see how our code works this through,
- Initially **Queue: [1]**
- 1.) Dequeue `x = 1` (`min_rolls[1] = 0`).
   - Try `i = 1...6` → `t = 2...7` :
   - `t = 2` → `board[9][1] = 38` (ladder), so `y = 38`. Set `min_rolls[38] = 1`, enqueue 38.
   - `t = 3...7` have **no ladder / snake**, so `y = 3, 4, 5, 6, 7`
   - Set `min_rolls[3] = 1`, `4 = 1`, `5 = 1`, `6 = 1`, `7 = 1` and enqueue `3, 4, 5, 6, 7`
- **Queue: [38, 3, 4, 5, 6, 7]**
- 2) Dequeue `x = 38` (`min_rolls[38] = 1`).
    - `i = 1...6` → `t = 39...44` :
   - All `t = 39...44` map to board cells with `–1` (no snake / ladder), so `y = 39...44`.
   - Set `min_rolls[39..44] = 2` and enqueue 39, 40, 41, 42, 43, 44.
- **Queue: [3, 4, 5, 6, 7, 39, 40, 41, 42, 43, 44]**
- 3) Dequeue `x = 3` (`min_rolls[3] = 1`).
    - `i = 1...6` → `t = 4...9` :
   - `t = 4...7` already have min_rolls=1, skip.
   - `t = 8` → `board[9][7] = 31` (ladder), but `min_rolls[31]` was set earlier, so skip.
   - `t = 9` → no ladder, so `y = 9`. Set `min_rolls[9] = 2`, enqueue 9.
- **Queue: [4, 5, 6, 7, 39, 40, 41, 42, 43, 44, 9]**
- 4) Dequeue `x = 4` (`min_rolls[4] = 1`).
    - `i = 1...6` → `t = 5...10` :
   - `t = 5...9` already have `min_rolls = 1 or 2`, skip.
   - `t = 10` → `y = 10`. Set `min_rolls[10] = 2`, enqueue 10.
- **Queue: [5, 6, 7, 39, 40, 41, 42, 43, 44, 9, 10]**
- 5) Dequeue `x = 5, 6, 7` in turn (each has `min_rolls = 1`). Each gives us exactly one new square:
   - From `x = 5` : `t = 11` → `y = 11`, set `min_rolls[11] = 2`, enqueue 11.
   - From `x = 6` : `t = 12` → `y = 12`, set `min_rolls[12] = 2`, enqueue 12.
   - From `x = 7`: `t = 13` → `y = 13`, set `min_rolls[13] = 2`, enqueue 13.
- Queue after processing 5, 6, 7: `[39, 40, 41, 42, 43, 44, 9, 10, 11, 12, 13]`
- At this point we’ve discovered all squares reachable in 2 rolls:
  `{39, 40, 41, 42, 43, 44, 9, 10, 11, 12, 13}` each has `min_rolls = 2`.
- 6) Continue **BFS** in the same way. Each time you dequeue `x` (with `min_rolls[x] = R`), we try `t = x + 1…x + 6`, map `t` to (row, col), check `board[row][col]` for a snake / ladder → **final y**. If `y` unvisited, set `min_rolls[y] = R + 1` and enqueue `y`.
- 7) Eventually, at some `x` with `min_rolls[x] = 6`, we will find a die roll `i` so that `t = x + i = 100` (and board cell is –1), so `y = 100`. At that moment the code returns `min_rolls[x] + 1 = 7`.
- So **Final Answer** for this board is 7.
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/snakes-and-ladders/solutions/6797437/)_

```java
import java.util.*;

public class Solution0909_SnakesAndLadders_Approach1 {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        int[] min_rolls = new int[n * n + 1];
        Arrays.fill(min_rolls, -1);
        Queue<Integer> q = new LinkedList<>();
        min_rolls[1] = 0;
        q.offer(1);

        while (!q.isEmpty()) {
            int x = q.poll();
            for (int i = 1; i <= 6 && x + i <= n * n; i++) {
                int t = x + i;
                int row = (t - 1) / n;
                int col = (t - 1) % n;
                int v = board[n - 1 - row][(row % 2 == 1) ? (n - 1 - col) : col];
                int y = (v > 0 ? v : t);
                if (y == n * n) return min_rolls[x] + 1;
                if (min_rolls[y] == -1) {
                    min_rolls[y] = min_rolls[x] + 1;
                    q.offer(y);
                }
            }
        }
        return -1;
    }
}
```

### 💡 Approach 2: Step-by-step > Interview Simulation > Beginner Friendly  > Video Solution > C++|Python3|Java — [`Solution0909_SnakesAndLadders_Approach2.java`](./Solution0909_SnakesAndLadders_Approach2.java)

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

```java
import java.util.*;

public class Solution0909_SnakesAndLadders_Approach2 {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        Queue<int[]> q = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        q.offer(new int[]{1, 0});
        visited.add(1);

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int pos = curr[0], moves = curr[1];

            for (int i = 1; i <= 6 && pos + i <= n * n; ++i) {
                int next = pos + i;
                int[] coords = getCoordinates(next, n);
                int r = coords[0], c = coords[1];
                if (board[r][c] != -1) {
                    next = board[r][c];
                }
                if (next == n * n) return moves + 1;
                if (!visited.contains(next)) {
                    visited.add(next);
                    q.offer(new int[]{next, moves + 1});
                }
            }
        }
        return -1;
    }

    private int[] getCoordinates(int pos, int n) {
        int r = (pos - 1) / n, c = (pos - 1) % n;
        int row = n - 1 - r;
        int col = (r % 2 == 0) ? c : (n - 1 - c);
        return new int[]{row, col};
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0909_SnakesAndLadders_Approach3.java`](./Solution0909_SnakesAndLadders_Approach3.java)

```java
import java.util.*;

public class Solution0909_SnakesAndLadders_Approach3 {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;

        reverseBoard(board);

        boolean[] visited = new boolean[n*n+1];
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{1, 0});
        visited[1] = true;

        while(!q.isEmpty()) {
            int[] curr = q.poll();
            for(int j=1; j<=6; j++) {
                int next = curr[0] + j;
                int[] coor = squareToCoor(next, n);
                if(board[coor[0]][coor[1]] != -1) {
                    next = board[coor[0]][coor[1]];
                }
                if(next == n*n) {
                    return curr[1] + 1;
                }
                if(!visited[next]) {
                    visited[next] = true;
                    q.offer(new int[]{next, curr[1] + 1});
                }
            }
        }

        return -1;
    }

    public int[] squareToCoor(int square, int n) {
        int row = (square - 1) / n;
        int col = (square - 1) % n;
        if(row % 2 != 0) {
            col = n - 1 - col;
        }
        return new int[]{row, col};
    }

    public void reverseBoard(int[][] board) {
        int l = 0, r = board.length-1;
        while(l < r) {
            int[] temp = board[l];
            board[l] = board[r];
            board[r] = temp;
            l++;
            r--;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0909_SnakesAndLadders_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0909_snakes_and_ladders/java/Solution0909_SnakesAndLadders_Approach1Test.java)
- [`Solution0909_SnakesAndLadders_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0909_snakes_and_ladders/java/Solution0909_SnakesAndLadders_Approach2Test.java)
- [`Solution0909_SnakesAndLadders_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0909_snakes_and_ladders/java/Solution0909_SnakesAndLadders_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
