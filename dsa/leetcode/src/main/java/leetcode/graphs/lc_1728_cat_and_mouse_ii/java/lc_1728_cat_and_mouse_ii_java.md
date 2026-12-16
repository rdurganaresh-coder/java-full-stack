<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1728 — Cat and Mouse II

### *Graphs & Shortest Path · Array, Math, Dynamic Programming, Graph Theory, Topological Sort, Memoization, Minimax, Matrix, Game Theory, Zero-Sum Game*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1728** | 🔴 Hard | Array, Math, Dynamic Programming, Graph Theory, Topological Sort, Memoization, Minimax, Matrix, Game Theory, Zero-Sum Game | [`Solution1728_CatAndMouseIi_Approach1.java`](./Solution1728_CatAndMouseIi_Approach1.java) · [`Solution1728_CatAndMouseIi_Approach2.java`](./Solution1728_CatAndMouseIi_Approach2.java) · [`Solution1728_CatAndMouseIi_Approach3.java`](./Solution1728_CatAndMouseIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/cat-and-mouse-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

![](./images/lc_1728_cat_and_mouse_ii_img1.png)
    
    
    **Input:** grid = ["####F","#C...","M...."], catJump = 1, mouseJump = 2
    **Output:** true
    **Explanation:** Cat cannot catch Mouse on its turn nor can it get the food before Mouse.
    

**Example 2:**

![](./images/lc_1728_cat_and_mouse_ii_img2.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: 1728. Cat and Mouse II — [`Solution1728_CatAndMouseIi_Approach1.java`](./Solution1728_CatAndMouseIi_Approach1.java)

#### 📝 Explanation

**Solution**

**Thoughts and Algorithm**

This problem is a follow-up version of [913. Cat and Mouse](https://leetcode.com/problems/cat-and-mouse). The rules of this problem are as follows.

- Cat and Mouse play the game in a grid, where Mouse moves first.

- Each player can jump in one of the four directions, or stay in the same position. The player to jump cannot jump over the wall nor outside of the grid.

- If Cat and Mouse are at the same position, Cat wins. The player that reaches the food first wins. To make sure at most one player wins, assume that when Cat and Mouse are at the same position, they cannot be at the position of the food.

- If Mouse cannot get to the food within $1000$ turns, Cat wins.

Although this problem restricts the maximum number of turns to $1000$, the time complexity of using dynamic programming with the maximum number of turns to be $1000$ is still quite high, so this problem should be solved using topological sort.

When using topological sort, the grid can be considered as a graph, and the solution to [913. Cat and Mouse](https://leetcode.com/problems/cat-and-mouse) can be reused to solve this problem. Since this problem restricts the maximum number of turns to $1000$, for each state, we need to store the result and the number of turns to reach the end of game of the state, where the draw states have the number of turns $0$.

Traverse the grid to find Cat's initial position, Mouse's initial position and the position of food, and determine all edge states. Edge states include the states where Cat and Mouse are at the same position (not at the position of the food) or one of the players is at the same position as the food. The results of edge states can be directly obtained according to the rules, and the number of turns of edge states are $0$.

According to the rules, the edge states where the results can be determined directly are as follows.

- When Cat and Mouse are at the same position that is not the position of the food, the Cat wins. Such a state is the Cat's win state and the Mouse's lose state.

- When one of the players is at the same position as the food (but not both players), the player at the same position as the food wins. Such a state is the win state of the player that reaches the food, and the lose state of the other player.

After all edge states are determined, traverse all possible states starting from edge states. Each state contains Mouse's position, Cat's position and the player to move. The previous turn's all possible states can be obtained from the current state, where the previous turn's player to move is opposite to the current state's player to move, and the previous turn's player to move has a different position as the current position. Use $(\textit{mouse}, \textit{cat}, \textit{turn})$ to represent the current state and use $(\textit{prevMouse}, \textit{prevCat}, \textit{prevTurn})$ to represent a possible state of the previous turn. The possible states of the previous turn are as follows.

- If $\textit{turn}$ is Mouse, then $\textit{prevTurn}$ is Cat, $\textit{prevMouse} = \textit{mouse}$, and $\textit{prevCat}$ can be $\textit{cat}$ or any position that can be reached from $\textit{cat}$ (no more than $\textit{catJump}$ and not over the wall or outside of the grid).

- If $\textit{turn}$ is Cat, then $\textit{prevTurn}$ is Mouse, $\textit{prevMouse}$ can be $\textit{mouse}$ or any position that can be reached from $\textit{mouse}$ (no more than $\textit{mouseJump}$ and not over the wall or outside of the grid), and $\textit{prevCat} = \textit{cat}$.

Initially, only the edge states' results are known, and all other states' results are unknown. Start from edge states to explore the results of the unknown states. For each current state that the result is known, get all possible states of the previous turn and update the results. Use $\textit{state}$ and $\textit{prevState}$ to represent the current state and the state in the previous turn respectively. If the result of $\textit{prevState}$ is known, then the result of $\textit{prevState}$ is updated as follows.

1. If the player to move of $\textit{prevState}$ is the same as the winner of $\textit{state}$, then the player to move of $\textit{prevState}$ can move to $\textit{state}$ and win the game, so $\textit{prevState}$ is the win state of the player to move of $\textit{prevState}$. Update the result of $\textit{prevState}$ to be the winner of $\textit{state}$, and update the number of turns of $\textit{prevState}$ to be the number of turns of $\textit{state}$ plus $1$.

2. If the player to move of $\textit{prevState}$ is different from the winner of $\textit{state}$ and all the states that can be reached from $\textit{prevState}$ are the lose state of the player to move of $\textit{prevState}$, then $\textit{prevState}$ is the lose state of the player to move of $\textit{prevState}$. Update the result of $\textit{prevState}$ to be the winner of $\textit{state}$, and update the number of turns of $\textit{prevState}$ to be the number of turns of $\textit{state}$ plus $1$.

For the second situation, we need to record the degrees of each state. Initially, each state's degree equals the number of positions that the player to move of the state can reach.

During the traversal, when the second situation is met, decrease the degree of $\textit{prevState}$ by 1. If the degree of $\textit{prevState}$ is decreased to 0, then the player to move of $\textit{prevState}$ can only move to one of the lose states, so $\textit{prevState}$ is the lose state of the player to move of $\textit{prevState}$.

Once the result of $\textit{prevState}$ is known, we can continue exploring other states from $\textit{prevState}$. When no more states' results can be determined, the traversal ends, and the result of the initial state can be obtained.

According to the result and the number of turns of the initial state, the result of the game is as follows.

- If the result of the initial state is that Mouse wins and the number of turns does not exceed $1000$, return $\text{true}$.

- If the result of the initial state is that Mouse wins but the number of turns exceeds $1000$, return $\text{false}$.

- If the result of the initial state is that Cat wins, return $\text{false}$.

- If the result of the initial state is unknown, then Mouse cannot get to the food within $1000$ turns, so Cat wins and return $\text{false}$.

For implementation, use $\textit{rows}$ and $\textit{cols}$ to represent the number of rows and the number of columns of $\textit{grid}$, respectively. For $0 \le \textit{row} < \textit{rows}$ and $0 \le \textit{col} < \textit{cols}$, the $\textit{row}$-th row and the $\textit{col}$-th column can be encrypted by $\textit{row} \times \textit{cols} + \textit{col}$, and each encrypted value can uniquely represent a position in the grid. The row index and the column index can be obtained by decrypting the encrypted value.

**Proof of the Optimal Strategy**

To prove the correctness of the optimal strategy, the correctness of the results and the correctness of the numbers of turns need to be proven.

**Proof of Correctness of Results**

When the traversal ends, all the states that the results are known are the win states or the lose states of one of the players, according to the optimal strategy. For any state that the result is unknown, the player to move cannot move to a win state but can move to another unknown state, or the result is contradictary to the updates in traversal. Therefore, any state that the result is unknown cannot be any player's win state or lose state.

**Proof of Correctness of Numbers of Turns**

Under the optimal strategy, each state that the result is known is the win state of one of the players and the lose state of the other player. The two players have opposite strategies. The player at the win state aims to minimize the number of turns, and the player at the lose state aims to maximize the number of turns.

Since topological sort is implemented using breadth-first search, topological sort traverses the states in the order of ascending number of turns.

Use $\textit{state}$ ane $\textit{prevState}$ to represent the current state and the state in the previous turn respectively. When the result of $\textit{prevState}$ is updated, there are two possible cases. The first case is that $\textit{state}$ is the win state of the player to move of $\textit{prevState}$. The second case is that $\textit{state}$ is the lose state of the player to move of $\textit{prevState}$.

For the first case, the player to move of $\textit{prevState}$ can move to $\textit{state}$. Moving from $\textit{prevState}$ to $\textit{state}$ corresponds to the minimum number of turns of $\textit{prevState}$ (otherwise the result of $\textit{prevState}$ should have been updated before visiting $\textit{state}$).

For the second case, the player to move of $\textit{prevState}$ will always move to a lose state, and all adjacent states of $\textit{prevState}$ are already visited before visiting $\textit{state}$, so $\textit{state}$ has the maximum number of turns among all adjacent states of $\textit{prevState}$. Moving from $\textit{prevState}$ to $\textit{state}$ corresponds to the maximum number of turns of $\textit{prevState}$.

The two cases correspond to the strategy of the player at the win state and the strategy of the player at the lose state, respectively.

**Complexity Analysis**

- Time Complexity: $O(\textit{rows}^2 \times \textit{cols}^2 \times (\textit{rows} + \textit{cols}))$, where $\textit{rows}$ and $\textit{cols}$ are the number of rows and the number of columns of $\textit{grid}$ respectively. The number of states is $O(\textit{rows}^2 \times \textit{cols}^2)$ and it takes $O(\textit{rows} + \textit{cols})$ time to calculate the result of each state, so the time complexity is $O(\textit{rows}^2 \times \textit{cols}^2 \times (\textit{rows} + \textit{cols}))$.

- Space Complexity: $O(\textit{rows}^2 \times \textit{cols}^2)$, where $\textit{rows}$ and $\textit{cols}$ are the number of rows and the number of columns of $\textit{grid}$ respectively. We need to store all states' degrees and results, and the number of states is $O(\textit{rows}^2 \times \textit{cols}^2)$.

_Explanation source: [original post](https://leetcode.com/problems/cat-and-mouse-ii/solutions/3108403/)_

```java
import java.util.*;

public class Solution1728_CatAndMouseIi_Approach1 {
    public static final int MOUSE_TURN = 0, CAT_TURN = 1;
    public static final int UNKNOWN = 0, MOUSE_WIN = 1, CAT_WIN = 2;
    public static final int MAX_MOVES = 1000;
    public static final char WALL = '#';
    public static final char CAT = 'C', MOUSE = 'M', FOOD = 'F';
    private static int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    private int rows, cols;
    private String[] grid;
    private int catJump, mouseJump;
    private int food;
    private int[][][] degrees;
    private int[][][][] results;

    public boolean canMouseWin(String[] grid, int catJump, int mouseJump) {
        this.rows = grid.length;
        this.cols = grid[0].length();
        this.grid = grid;
        this.catJump = catJump;
        this.mouseJump = mouseJump;
        int mouseStart = -1, catStart = -1;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                char c = grid[i].charAt(j);
                if (c == CAT) {
                    catStart = getPos(i, j);
                } else if (c == MOUSE) {
                    mouseStart = getPos(i, j);
                } else if (c == FOOD) {
                    food = getPos(i, j);
                }
            }
        }
        int total = rows * cols;
        this.degrees = new int[total][total][2];
        this.results = new int[total][total][2][2];
        Queue<int[]> queue = new ArrayDeque<int[]>();
        for (int mouse = 0; mouse < total; mouse++) {
            int mouseRow = mouse / cols, mouseCol = mouse % cols;
            if (grid[mouseRow].charAt(mouseCol) == WALL) {
                continue;
            }
            for (int cat = 0; cat < total; cat++) {
                int catRow = cat / cols, catCol = cat % cols;
                if (grid[catRow].charAt(catCol) == WALL) {
                    continue;
                }
                degrees[mouse][cat][MOUSE_TURN]++;
                degrees[mouse][cat][CAT_TURN]++;
                for (int[] dir : dirs) {
                    for (int row = mouseRow + dir[0], col = mouseCol + dir[1], jump = 1; row >= 0 && row < rows && col >= 0 && col < cols && grid[row].charAt(col) != WALL && jump <= mouseJump; row += dir[0], col += dir[1], jump++) {
                        int nextMouse = getPos(row, col), nextCat = getPos(catRow, catCol);
                        degrees[nextMouse][nextCat][MOUSE_TURN]++;
                    }
                    for (int row = catRow + dir[0], col = catCol + dir[1], jump = 1; row >= 0 && row < rows && col >= 0 && col < cols && grid[row].charAt(col) != WALL && jump <= catJump; row += dir[0], col += dir[1], jump++) {
                        int nextMouse = getPos(mouseRow, mouseCol), nextCat = getPos(row, col);
                        degrees[nextMouse][nextCat][CAT_TURN]++;
                    }
                }
            }
        }
        for (int pos = 0; pos < total; pos++) {
            if (pos == food) {
                continue;
            }
            int row = pos / cols, col = pos % cols;
            if (grid[row].charAt(col) == WALL) {
                continue;
            }
            results[pos][pos][MOUSE_TURN][0] = CAT_WIN;
            results[pos][pos][MOUSE_TURN][1] = 0;
            results[pos][pos][CAT_TURN][0] = CAT_WIN;
            results[pos][pos][CAT_TURN][1] = 0;
            queue.offer(new int[]{pos, pos, MOUSE_TURN});
            queue.offer(new int[]{pos, pos, CAT_TURN});
        }
        for (int mouse = 0; mouse < total; mouse++) {
            int mouseRow = mouse / cols, mouseCol = mouse % cols;
            if (grid[mouseRow].charAt(mouseCol) == WALL || mouse == food) {
                continue;
            }
            results[mouse][food][MOUSE_TURN][0] = CAT_WIN;
            results[mouse][food][MOUSE_TURN][1] = 0;
            results[mouse][food][CAT_TURN][0] = CAT_WIN;
            results[mouse][food][CAT_TURN][1] = 0;
            queue.offer(new int[]{mouse, food, MOUSE_TURN});
            queue.offer(new int[]{mouse, food, CAT_TURN});
        }
        for (int cat = 0; cat < total; cat++) {
            int catRow = cat / cols, catCol = cat % cols;
            if (grid[catRow].charAt(catCol) == WALL || cat == food) {
                continue;
            }
            results[food][cat][MOUSE_TURN][0] = MOUSE_WIN;
            results[food][cat][MOUSE_TURN][1] = 0;
            results[food][cat][CAT_TURN][0] = MOUSE_WIN;
            results[food][cat][CAT_TURN][1] = 0;
            queue.offer(new int[]{food, cat, MOUSE_TURN});
            queue.offer(new int[]{food, cat, CAT_TURN});
        }
        while (!queue.isEmpty()) {
            int[] state = queue.poll();
            int mouse = state[0], cat = state[1], turn = state[2];
            int result = results[mouse][cat][turn][0];
            int steps = results[mouse][cat][turn][1];
            List<int[]> prevStates = getPrevStates(mouse, cat, turn);
            for (int[] prevState : prevStates) {
                int prevMouse = prevState[0], prevCat = prevState[1], prevTurn = prevState[2];
                if (results[prevMouse][prevCat][prevTurn][0] == UNKNOWN) {
                    boolean winState = (result == MOUSE_WIN && prevTurn == MOUSE_TURN) || (result == CAT_WIN && prevTurn == CAT_TURN);
                    if (winState) {
                        results[prevMouse][prevCat][prevTurn][0] = result;
                        results[prevMouse][prevCat][prevTurn][1] = steps + 1;
                        queue.offer(new int[]{prevMouse, prevCat, prevTurn});
                    } else {
                        degrees[prevMouse][prevCat][prevTurn]--;
                        if (degrees[prevMouse][prevCat][prevTurn] == 0) {
                            results[prevMouse][prevCat][prevTurn][0] = result;
                            results[prevMouse][prevCat][prevTurn][1] = steps + 1;
                            queue.offer(new int[]{prevMouse, prevCat, prevTurn});
                        }
                    }
                }
            }
        }
        return results[mouseStart][catStart][MOUSE_TURN][0] == MOUSE_WIN && results[mouseStart][catStart][MOUSE_TURN][1] <= MAX_MOVES;
    }

    private List<int[]> getPrevStates(int mouse, int cat, int turn) {
        List<int[]> prevStates = new ArrayList<int[]>();
        int mouseRow = mouse / cols, mouseCol = mouse % cols;
        int catRow = cat / cols, catCol = cat % cols;
        int prevTurn = turn == MOUSE_TURN ? CAT_TURN : MOUSE_TURN;
        int maximumJump = prevTurn == MOUSE_TURN ? mouseJump : catJump;
        int startRow = prevTurn == MOUSE_TURN ? mouseRow : catRow;
        int startCol = prevTurn == MOUSE_TURN ? mouseCol : catCol;
        prevStates.add(new int[]{mouse, cat, prevTurn});
        for (int[] dir : dirs) {
            for (int i = startRow + dir[0], j = startCol + dir[1], jump = 1; i >= 0 && i < rows && j >= 0 && j < cols && grid[i].charAt(j) != WALL && jump <= maximumJump; i += dir[0], j += dir[1], jump++) {
                int prevMouseRow = prevTurn == MOUSE_TURN ? i : mouseRow;
                int prevMouseCol = prevTurn == MOUSE_TURN ? j : mouseCol;
                int prevCatRow = prevTurn == MOUSE_TURN ? catRow : i;
                int prevCatCol = prevTurn == MOUSE_TURN ? catCol : j;
                int prevMouse = getPos(prevMouseRow, prevMouseCol);
                int prevCat = getPos(prevCatRow, prevCatCol);
                prevStates.add(new int[]{prevMouse, prevCat, prevTurn});
            }
        }
        return prevStates;
    }

    private int getPos(int row, int col) {
        return row * cols + col;
    }
}
```

### 💡 Approach 2: Java - 7ms - Beat 100% - Build (or not build) reused Graph - Topological Sort - Path Compression — [`Solution1728_CatAndMouseIi_Approach2.java`](./Solution1728_CatAndMouseIi_Approach2.java)

#### 📝 Explanation

**Intuition**

It has been a long road that I finally reach this solution.

I firstly solve this problem by DP merely passed.

Then because I have solved the 913. Cat and Mouse, I know that we can use Topological Sort.

Then I try some many times and finally realized that I just stupidly built a redundant graph.

So the final trick is to build reused Graph, just need to be very careful when map the node with graph.

I try Path compression during my journey. Might be a little bit faster thanks to it.

I didn't take into account the contraints of 1000 turns, as like in many other solution explained, there won't be a mouse win can reach that many turns.

But If you want the solution air-tight, or like I was asked by the Analysis, what if the turn limit is dyniamic instead of fixed at 1000, just simply add also a counter as input when dfs, and increase it when call dfs inside. And `if (cnt == limit) return;`

This solution takes 9ms with Java.

**Enjoy coding while we still can!**

**Approach**

- Locate Mouse, Cat and Food's position.
- Build the adjencent graph with the problem's contraints.
- For every known state Node that mouse can win - mouse has the food - do a dfs way topological sort. That is :
  * If current state node is mouse's turn, and we find a move that Cat will be lost in it next turn, we know mouse can win and continue to explore current node's parent.
  * If current state node is cat's turn, and we find that EVERY move of the cat will turn out to be a mouse win, we know mouse can win at this state node and continue to dfs.
- Once we idenfity all the state nodes who can be won be mouse, the rest nodes then will all be cat's win.
- Return the target state node's (actual Mouse and Cat position and it's mouse turn) status as answer.

**Complexity**

- Time complexity: $$O(rows^3  cols^3)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Status space is $$rows^2  cols^2$$ large for Mouse * Cat, Than for each status node we have at most $$rows * cols$$ moves, so it's $$O(rows^3  cols^3)$$

- Space complexity: $$O(rows^2cols^2)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Determined by the biggest Array who store which status nodes can be win by mouse, and we have $$rows^2  cols^2$$ large status space.
The adjencent graph also has a maximum $$rows^2  cols^2$$ size.

_Explanation source: [original post](https://leetcode.com/problems/cat-and-mouse-ii/solutions/7775805/)_

```java
import java.util.*;

public class Solution1728_CatAndMouseIi_Approach2 {
    private static final int[] X = new int[] {1, 0, -1, 0};
    private static final int[] Y = new int[] {0, -1, 0, 1};
    private static final int MOUSE = -1;
    private int m, n, len, size, foodIdx;
    private int[] color, children;
    private List<Integer>[] parents;
    public boolean canMouseWin(String[] grid, int catJump, int mouseJump) {
        m = grid.length; n = grid[0].length(); len = m * n; size = len * len;
        int mRow = 0, mCol = 0, cRow = 0, cCol = 0, fRow = 0, fCol = 0;
        color = new int[size << 1];
        char[][] gr = new char[m][n];
        for (int i = 0; i < m; ++i) {
            var g = grid[i].toCharArray();
            gr[i] = g;
            for(int j = 0; j < n; ++j) {
                char val = g[j];
                if (val == 'M') {
                    mRow = i;
                    mCol = j;
                } else if (val == 'C') {
                    cRow = i;
                    cCol = j;
                } else if (val == 'F') {
                    fRow = i;
                    fCol = j;
                }
            }
        }
        parents = new List[len << 1];
        children = new int[len << 1];
        for (int r = 0; r < m; ++r) { // initialization of graph
            for (int c = 0; c < n; ++c) {
                if (gr[r][c] == '#') continue;
                int idx = r * n + c;
                for (int t = 0; t < 2; ++t) { // type - 0 : mouse, 1 : cat
                    int id = idx + t * len;
                    parents[id] = new ArrayList<Integer>();
                    int jump = t == 0 ? mouseJump : catJump;
                    for (int i = 0; i < 4; ++i) {
                        int x = X[i], y = Y[i];
                        for (int j = 1; j <= jump ; ++j) {
                            int nr = r + x * j, nc = c + y * j;
                            if (!valid(nr, nc, gr)) break;
                            int base = nr * n + nc;
                            ++children[base + t * len]; // mouse's child is mouse, cat's child is cat
                            parents[id].add(base);
                        }
                    }
                    ++children[id];
                    parents[id].add(idx);
                }
            }
        }
        foodIdx = fRow * n + fCol;
        for (int r = 0; r < m; ++r) { // dfs all known-state nodes
            for (int c = 0; c < n; ++c) {
                char ch = gr[r][c];
                if (ch == '#' || ch == 'F') continue; // mouse and cat can not both have food
                dfs(foodIdx, r * n + c, 1);
            }
        }
        return color[(mRow * n + mCol) * len + cRow * n + cCol] == MOUSE;
    }
    private void dfs(int mIdx, int cIdx, int k) { // find all nodes that can be won by mouse, then the rest are cat's win.
        int i = mIdx * len + cIdx + k * size;
        if (color[i] == MOUSE || mIdx == cIdx || cIdx == foodIdx) return; // state-known node, mouse get caught or cat has the food
        color[i] = MOUSE;
        int k2 = 1 - k, target = k2 == 0 ? mIdx : cIdx + len;
        for (var parentIdx : parents[target]) {
            if (k2 == 0) dfs(parentIdx, cIdx, k2);
            else if (++color[mIdx * len + parentIdx + size] == children[parentIdx + len]) dfs(mIdx, parentIdx, 1);
        }
    }
    private boolean valid(int r, int c, char[][] grid) { 
        return r > -1 && r < m && c > -1 && c < n && grid[r][c] != '#';  // should not outside or hit wall
    }
}
```

### 💡 Approach 3: Runtime 11 ms | Beats 100.00% — [`Solution1728_CatAndMouseIi_Approach3.java`](./Solution1728_CatAndMouseIi_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/cat-and-mouse-ii/solutions/7446416/)_

```java
import java.util.*;

public class Solution1728_CatAndMouseIi_Approach3 {
    // Constants to indicate whose turn it is
    private final int MOUSE_TURN = 0, CAT_TURN = 1;
    
    // Arrays to store the positions of mouse, food, and cat
    int mouse[] = new int[2], food[] = new int[2], cat[] = new int[2];
    int rows, cols; // Variables to store the number of rows and columns in the grid
    char grid[][]; // 2D array to store the grid
    
    // Graph representation for the moves of mouse and cat
    List<Integer[]> graph[][][];
    // DP array to store the results of subproblems
    int dp[][][][][];

    // Main method to determine if the mouse can win
    public boolean canMouseWin(String[] grid0, int catJump, int mouseJump) {
        rows = grid0.length; // Get the number of rows in the grid
        cols = grid0[0].length(); // Get the number of columns in the grid
        grid = new char[rows][cols]; // Initialize the grid
        
        // Populate the grid and find the initial positions of cat, mouse, and food
        for (int i = 0; i < rows; i++) {
            grid[i] = grid0[i].toCharArray(); // Convert each row from String to char array
        }

        // Find positions of cat, mouse, and food in the grid
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 'C') {
                    cat = new int[] { i, j }; // Store the position of the cat
                }
                if (grid[i][j] == 'M') {
                    mouse = new int[] { i, j }; // Store the position of the mouse
                }
                if (grid[i][j] == 'F') {
                    food = new int[] { i, j }; // Store the position of the food
                }
            }
        }

        // Build the graph for mouse and cat moves
        graph = new List[2][rows][cols]; // Initialize the graph array
        graph[0] = buildGraph(mouseJump); // Build the graph for mouse moves
        graph[1] = buildGraph(catJump); // Build the graph for cat moves

        // Initialize the DP array
        dp = new int[2][rows][cols][rows][cols];
        // Run DFS for each cell in the grid to populate the DP array
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                char c = grid[i][j];
                if (c == '#' || c == 'F') // Skip walls and food cells
                    continue;
                dfs(new int[] { i, j }, food, CAT_TURN); // Run DFS for each cell
            }
        }

        // Check the initial state to see if the mouse can win
        return dp[MOUSE_TURN][mouse[0]][mouse[1]][cat[0]][cat[1]] < 0;
    }

    // DFS method to explore the game state and determine the outcome
    void dfs(int[] p1, int[] p2, int turn) {
        // Base case: If p1 and p2 are the same position, return
        if (p1[0] == p2[0] && p1[1] == p2[1])
            return;
        // Determine whose turn it is
        int p[] = turn == MOUSE_TURN ? p2 : p1;
        // Base case: If p reaches the food, return
        if (p[0] == food[0] && p[1] == food[1])
            return;
        // Check if the result is already computed
        if (dp[turn][p1[0]][p1[1]][p2[0]][p2[1]] < 0)
            return;
        // Mark the current state as visited
        dp[turn][p1[0]][p1[1]][p2[0]][p2[1]] = -1;
        // Toggle the turn
        turn ^= 1; // Toggle between mouse turn and cat turn
        // Explore all possible moves for the current player
        for (Integer[] u : graph[turn][p2[0]][p2[1]]) {
            if (turn == MOUSE_TURN) {
                dfs(new int[] { u[0], u[1] }, p1, turn); // Move mouse
            } else if (++dp[turn][u[0]][u[1]][p1[0]][p1[1]] == graph[turn][u[0]][u[1]].size()) {
                dfs(new int[] { u[0], u[1] }, p1, turn); // Move cat
            }
        }
    }

    // Build the graph for the moves of mouse and cat
    List<Integer[]>[][] buildGraph(int jump) {
        // Define the four possible directions for movement
        int[][] dirs = { { -1, 0 }, { 1, 0 }, { 0, 1 }, { 0, -1 } };
        // Initialize the graph
        List<Integer[]>[][] g = new List[rows][cols];
        // Populate the graph with possible moves
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                List<Integer[]> adj = new ArrayList<>(); // List of adjacent positions
                g[i][j] = adj;
                if (grid[i][j] == '#')
                    continue; // Skip walls
                adj.add(new Integer[] { i, j }); // Add the current position
                // Explore all possible moves based on the jump distance
                for (int[] direction : dirs) {
                    for (int step = 1; step <= jump; step++) {
                        int x = i + direction[0] * step, y = j + direction[1] * step;
                        if (x < 0 || x >= rows || y < 0 || y >= cols || grid[x][y] == '#')
                            break; // Stop if out of bounds or hitting a wall
                        adj.add(new Integer[] { x, y }); // Add the new position
                    }
                }
            }
        }
        return g; // Return the built graph
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1728_CatAndMouseIi_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_1728_cat_and_mouse_ii/java/Solution1728_CatAndMouseIi_Approach1Test.java)
- [`Solution1728_CatAndMouseIi_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_1728_cat_and_mouse_ii/java/Solution1728_CatAndMouseIi_Approach2Test.java)
- [`Solution1728_CatAndMouseIi_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_1728_cat_and_mouse_ii/java/Solution1728_CatAndMouseIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
