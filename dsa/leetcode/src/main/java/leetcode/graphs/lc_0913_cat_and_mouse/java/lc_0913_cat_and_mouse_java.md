<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #913 — Cat and Mouse

### *Graphs & Shortest Path · Math, Dynamic Programming, Graph Theory, Topological Sort, Memoization, Minimax, Game Theory, Zero-Sum Game*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#913** | 🔴 Hard | Math, Dynamic Programming, Graph Theory, Topological Sort, Memoization, Minimax, Game Theory, Zero-Sum Game | [`Solution0913_CatAndMouse_Approach1.java`](./Solution0913_CatAndMouse_Approach1.java) · [`Solution0913_CatAndMouse_Approach2.java`](./Solution0913_CatAndMouse_Approach2.java) · [`Solution0913_CatAndMouse_Approach3.java`](./Solution0913_CatAndMouse_Approach3.java) | [Open Problem](https://leetcode.com/problems/cat-and-mouse/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

![](./images/lc_0913_cat_and_mouse_img1.jpg)
    
    
    **Input:** graph = [[2,5],[3],[0,4,5],[1,4,5],[2,3],[0,2,3]]
    **Output:** 0
    

**Example 2:**

![](./images/lc_0913_cat_and_mouse_img2.jpg)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0913_CatAndMouse_Approach1.java`](./Solution0913_CatAndMouse_Approach1.java)

```java
import java.util.*;

public class Solution0913_CatAndMouse_Approach1 {
    public int catMouseGame(int[][] graph) {
        int N = graph.length;
        final int DRAW = 0, MOUSE = 1, CAT = 2;

        int[][][] color = new int[50][50][3];
        int[][][] degree = new int[50][50][3];

        // degree[node] : the number of neutral children of this node
        for (int m = 0; m < N; ++m)
            for (int c = 0; c < N; ++c) {
                degree[m][c][1] = graph[m].length;
                degree[m][c][2] = graph[c].length;
                for (int x: graph[c]) if (x == 0) {
                    degree[m][c][2]--;
                    break;
                }
            }

        // enqueued : all nodes that are colored
        Queue<int[]> queue = new LinkedList();
        for (int i = 0; i < N; ++i)
            for (int t = 1; t <= 2; ++t) {
                color[0][i][t] = MOUSE;
                queue.add(new int[]{0, i, t, MOUSE});
                if (i > 0) {
                    color[i][i][t] = CAT;
                    queue.add(new int[]{i, i, t, CAT});
                }
            }

        // percolate
        while (!queue.isEmpty()) {
            // for nodes that are colored :
            int[] node = queue.remove();
            int i = node[0], j = node[1], t = node[2], c = node[3];
            // for every parent of this node i, j, t :
            for (int[] parent: parents(graph, i, j, t)) {
                int i2 = parent[0], j2 = parent[1], t2 = parent[2];
                // if this parent is not colored :
                if (color[i2][j2][t2] == DRAW) {
                    // if the parent can make a winning move (ie. mouse to MOUSE), do so
                    if (t2 == c) {
                        color[i2][j2][t2] = c;
                        queue.add(new int[]{i2, j2, t2, c});
                    } else {
                        // else, this parent has degree[parent]--, and enqueue
                        // if all children of this parent are colored as losing moves
                        degree[i2][j2][t2]--;
                        if (degree[i2][j2][t2] == 0) {
                            color[i2][j2][t2] = 3 - t2;
                            queue.add(new int[]{i2, j2, t2, 3 - t2});
                        }
                    }
                }
            }
        }

        return color[1][2][1];
    }

    // What nodes could play their turn to
    // arrive at node (m, c, t) ?
    public List<int[]> parents(int[][] graph, int m, int c, int t) {
        List<int[]> ans = new ArrayList();
        if (t == 2) {
            for (int m2: graph[m])
                ans.add(new int[]{m2, c, 3-t});
        } else {
            for (int c2: graph[c]) if (c2 > 0)
                ans.add(new int[]{m, c2, 3-t});
        }
        return ans;
    }
}
```

### 💡 Approach 2: 913. Cat and Mouse — [`Solution0913_CatAndMouse_Approach2.java`](./Solution0913_CatAndMouse_Approach2.java)

#### 📝 Explanation

**Solution**

**Thoughts and Algorithm**

In the Cat and Mouse game, each state is determined by three factors, which are the Mouse's position, the Cat's position and the player to move. According to the rules of the game, the results of the edge states can be determined are as follows.

- When the Cat and the Mouse are at the same position, the Cat wins. Such a state is the Cat's win state and the Mouse's lose state.

- When the Mouse is at the hole, the Mouse wins. Such a state is the Mouse's win state and the Cat's lose state.

Since the Cat is not allowed to travel to the hole, it is impossible that both players win simultaneously.

To get the result of the initial state, we need to traversal all possible states starting from edge states. Each state contains the Mouse's position, the Cat's position and the player to move. The previous turn's all possible states can be obtained from the current state, where the previous turn's player to move is opposite to the current state's player to move, and the previous turn's player to move has a different position as the current position. Use $(\textit{mouse}, \textit{cat}, \textit{turn})$ to represent the current state and use $(\textit{prevMouse}, \textit{prevCat}, \textit{prevTurn})$ to represent a possible state of the previous turn. The possible states of the previous turn are as follows.

- If $\textit{turn}$ is Mouse, then $\textit{prevTurn}$ is Cat, $\textit{prevMouse} = \textit{mouse}$, and $\textit{prevCat}$ can be any node in $\textit{graph}[\textit{cat}]$ except node $0$.

- If $\textit{turn}$ is Cat, then $\textit{prevTurn}$ is Mouse, $\textit{prevMouse}$ can be any node in $\textit{graph}[\textit{mouse}]$, and $\textit{prevCat} = \textit{cat}$.

Initially, only the edge states' results are known, and all other states' results are unknown. Start from edge states to explore the results of the unknown states. For each current state that the result is known, get all possible states of the previous turn and update the results. Use $\textit{state}$ and $\textit{prevState}$ to represent the current state and the state in the previous turn respectively. If the result of $\textit{prevState}$ is known, then the result of $\textit{prevState}$ is updated as follows.

1. If the player to move of $\textit{prevState}$ is the same as the winner of $\textit{state}$, then the player to move of $\textit{prevState}$ can move to $\textit{state}$ and win the game, so $\textit{prevState}$ is the win state of the player to move of $\textit{prevState}$. Update the result of $\textit{prevState}$ to be the winner of $\textit{state}$.

2. If the player to move of $\textit{prevState}$ is different from the winner of $\textit{state}$ and all the states that can be reached from $\textit{prevState}$ are the lose state of the player to move of $\textit{prevState}$, then $\textit{prevState}$ is the lose state of the player to move of $\textit{prevState}$. Update the result of $\textit{prevState}$ to be the winner of $\textit{state}$.

For the second situation, we need to record the degrees of each state. Initially, each state's degree equals the number of nodes that the player to move of the state can reach.

During the traversal, when the second situation is met, decrease the degree of $\textit{prevState}$ by $1$. If the degree of $\textit{prevState}$ is decreased to $0$, then the player to move of $\textit{prevState}$ can only move to one of the lose states, so $\textit{prevState}$ is the lose state of the player to move of $\textit{prevState}$.

Once the result of $\textit{prevState}$ is known, we can continue exploring other states from $\textit{prevState}$. When no more states' results can be determined, the traversal ends, and the result of the initial state can be obtained.

The traversal process is topological sort.

When the traversal ends, all the states that the results are known are the win states or the lose states of one of the players, according to the optimal strategy. For any state that the result is unknown, the player to move can't move to a win state but can move to another unknown state, or the result is contradictary to the updates in traversal. Therefore, any state that the result is unknown corresponds to a result of draw.

**Complexity Analysis**

- Time Complexity: $O(n^3)$, where $n$ is the number of nodes in the graph. The number of states is $O(n^2)$ and it takes $O(n)$ time to calculate the result of each state, so the time complexity is $O(n^3)$.

- Space Complexity: $O(n^2)$, where $n$ is the number of nodes in the graph. We need to store all states' degrees and results, and the number of states is $O(n^2)$.

_Explanation source: [original post](https://leetcode.com/problems/cat-and-mouse/solutions/3108176/)_

```java
import java.util.*;

public class Solution0913_CatAndMouse_Approach2 {
    public static final int HOLE = 0, MOUSE_START = 1, CAT_START = 2;
    public static final int MOUSE_TURN = 0, CAT_TURN = 1;
    public static final int UNKNOWN = 0, MOUSE_WIN = 1, CAT_WIN = 2;
    private int n;
    private int[][] graph;
    private int[][][] degrees;
    private int[][][] results;

    public int catMouseGame(int[][] graph) {
        this.n = graph.length;
        this.graph = graph;
        this.degrees = new int[n][n][2];
        this.results = new int[n][n][2];
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < n; j++) {
                degrees[i][j][MOUSE_TURN] = graph[i].length;
                degrees[i][j][CAT_TURN] = graph[j].length;
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j : graph[HOLE]) {
                degrees[i][j][CAT_TURN]--;
            }
        }
        Queue<int[]> queue = new ArrayDeque<int[]>();
        for (int i = 1; i < n; i++) {
            results[i][i][MOUSE_TURN] = CAT_WIN;
            results[i][i][CAT_TURN] = CAT_WIN;
            queue.offer(new int[]{i, i, MOUSE_TURN});
            queue.offer(new int[]{i, i, CAT_TURN});
        }
        for (int j = 1; j < n; j++) {
            results[HOLE][j][MOUSE_TURN] = MOUSE_WIN;
            results[HOLE][j][CAT_TURN] = MOUSE_WIN;
            queue.offer(new int[]{HOLE, j, MOUSE_TURN});
            queue.offer(new int[]{HOLE, j, CAT_TURN});
        }
        while (!queue.isEmpty()) {
            int[] state = queue.poll();
            int mouse = state[0], cat = state[1], turn = state[2];
            int result = results[mouse][cat][turn];
            List<int[]> prevStates = getPrevStates(mouse, cat, turn);
            for (int[] prevState : prevStates) {
                int prevMouse = prevState[0], prevCat = prevState[1], prevTurn = prevState[2];
                if (results[prevMouse][prevCat][prevTurn] == UNKNOWN) {
                    boolean winState = (result == MOUSE_WIN && prevTurn == MOUSE_TURN) || (result == CAT_WIN && prevTurn == CAT_TURN);
                    if (winState) {
                        results[prevMouse][prevCat][prevTurn] = result;
                        queue.offer(new int[]{prevMouse, prevCat, prevTurn});
                    } else {
                        degrees[prevMouse][prevCat][prevTurn]--;
                        if (degrees[prevMouse][prevCat][prevTurn] == 0) {
                            results[prevMouse][prevCat][prevTurn] = result;
                            queue.offer(new int[]{prevMouse, prevCat, prevTurn});
                        }
                    }
                }
            }
        }
        return results[MOUSE_START][CAT_START][MOUSE_TURN];
    }

    private List<int[]> getPrevStates(int mouse, int cat, int turn) {
        List<int[]> prevStates = new ArrayList<int[]>();
        int prevTurn = turn == MOUSE_TURN ? CAT_TURN : MOUSE_TURN;
        if (prevTurn == CAT_TURN) {
            for (int prevCat : graph[cat]) {
                if (prevCat != HOLE) {
                    prevStates.add(new int[]{mouse, prevCat, prevTurn});
                }
            }
        } else {
            for (int prevMouse : graph[mouse]) {
                prevStates.add(new int[]{prevMouse, cat, prevTurn});
            }
        }
        return prevStates;
    }
}
```

### 💡 Approach 3: Cat and Mouse — [`Solution0913_CatAndMouse_Approach3.java`](./Solution0913_CatAndMouse_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/cat-and-mouse/solutions/8486103/)_

```java
import java.util.*;

public class Solution0913_CatAndMouse_Approach3 {
    public int catMouseGame(int[][] graph) {
        int n = graph.length;

        // color[mouse][cat][turn]
        // 0 = Draw, 1 = Mouse wins, 2 = Cat wins
        int[][][] color = new int[n][n][2];

        // Number of possible moves from each state
        int[][][] degree = new int[n][n][2];

        for (int mouse = 0; mouse < n; mouse++) {
            for (int cat = 0; cat < n; cat++) {
                degree[mouse][cat][0] = graph[mouse].length;

                int catMoves = 0;
                for (int next : graph[cat]) {
                    if (next != 0) catMoves++;
                }
                degree[mouse][cat][1] = catMoves;
            }
        }

        Queue<int[]> queue = new LinkedList<>();

        // Mouse reaches hole -> Mouse wins
        for (int cat = 1; cat < n; cat++) {
            color[0][cat][0] = 1;
            color[0][cat][1] = 1;

            queue.offer(new int[]{0, cat, 0, 1});
            queue.offer(new int[]{0, cat, 1, 1});
        }

        // Cat catches mouse -> Cat wins
        for (int pos = 1; pos < n; pos++) {
            color[pos][pos][0] = 2;
            color[pos][pos][1] = 2;

            queue.offer(new int[]{pos, pos, 0, 2});
            queue.offer(new int[]{pos, pos, 1, 2});
        }

        while (!queue.isEmpty()) {
            int[] state = queue.poll();

            int mouse = state[0];
            int cat = state[1];
            int turn = state[2];
            int result = state[3];

            // Find all states that could lead to the current state
            if (turn == 0) {
                // Previous turn was Cat's
                for (int prevCat : graph[cat]) {
                    if (prevCat == 0) continue;

                    process(
                        mouse, prevCat, 1,
                        mouse, cat, result,
                        color, degree, queue
                    );
                }
            } else {
                // Previous turn was Mouse's
                for (int prevMouse : graph[mouse]) {
                    process(
                        prevMouse, cat, 0,
                        mouse, cat, result,
                        color, degree, queue
                    );
                }
            }
        }

        return color[1][2][0];
    }

    private void process(
        int prevMouse, int prevCat, int prevTurn,
        int mouse, int cat, int result,
        int[][][] color,
        int[][][] degree,
        Queue<int[]> queue
    ) {
        // Already determined
        if (color[prevMouse][prevCat][prevTurn] != 0) {
            return;
        }

        // If the player whose turn it is can move to their winning state
        if ((prevTurn == 0 && result == 1) ||
            (prevTurn == 1 && result == 2)) {

            color[prevMouse][prevCat][prevTurn] = result;

            queue.offer(
                new int[]{prevMouse, prevCat, prevTurn, result}
            );
        } else {
            // This move leads to opponent's winning state
            degree[prevMouse][prevCat][prevTurn]--;

            // All possible moves lead to opponent winning
            if (degree[prevMouse][prevCat][prevTurn] == 0) {
                int loseResult = (prevTurn == 0) ? 2 : 1;

                color[prevMouse][prevCat][prevTurn] = loseResult;

                queue.offer(
                    new int[]{
                        prevMouse,
                        prevCat,
                        prevTurn,
                        loseResult
                    }
                );
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0913_CatAndMouse_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_0913_cat_and_mouse/java/Solution0913_CatAndMouse_Approach1Test.java)
- [`Solution0913_CatAndMouse_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_0913_cat_and_mouse/java/Solution0913_CatAndMouse_Approach2Test.java)
- [`Solution0913_CatAndMouse_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_0913_cat_and_mouse/java/Solution0913_CatAndMouse_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
