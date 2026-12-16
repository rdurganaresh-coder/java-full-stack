<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #773 — Sliding Puzzle

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Breadth-First Search, Memoization, Matrix, Heuristic Search, Bidirectional Search, A* Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#773** | 🔴 Hard | Array, Dynamic Programming, Backtracking, Breadth-First Search, Memoization, Matrix, Heuristic Search, Bidirectional Search, A* Search | [`Solution0773_SlidingPuzzle_Approach1.java`](./Solution0773_SlidingPuzzle_Approach1.java) · [`Solution0773_SlidingPuzzle_Approach2.java`](./Solution0773_SlidingPuzzle_Approach2.java) · [`Solution0773_SlidingPuzzle_Approach3.java`](./Solution0773_SlidingPuzzle_Approach3.java) | [Open Problem](https://leetcode.com/problems/sliding-puzzle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

On an `2 x 3` board, there are five tiles labeled from `1` to `5`, and an empty square represented by `0`. A **move** consists of choosing `0` and a 4-directionally adjacent number and swapping it.

The state of the board is solved if and only if the board is `[[1,2,3],[4,5,0]]`.

Given the puzzle board `board`, return _the least number of moves required so that the state of the board is solved_. If it is impossible for the state of the board to be solved, return `-1`.

**Example 1:**

![](./images/lc_0773_sliding_puzzle_img1.jpg)
    
    
    **Input:** board = [[1,2,3],[4,0,5]]
    **Output:** 1
    **Explanation:** Swap the 0 and the 5 in one move.
    

**Example 2:**

![](./images/lc_0773_sliding_puzzle_img2.jpg)
    
    
    **Input:** board = [[1,2,3],[5,4,0]]
    **Output:** -1
    **Explanation:** No number of moves will make the board solved.
    

**Example 3:**

![](./images/lc_0773_sliding_puzzle_img3.jpg)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0773_SlidingPuzzle_Approach1.java`](./Solution0773_SlidingPuzzle_Approach1.java)

```java
import java.util.*;

public class Solution0773_SlidingPuzzle_Approach1 {

    // Direction map for zero's possible moves in a flattened 1D array (2x3 board)
    private final int[][] directions = {
        { 1, 3 },
        { 0, 2, 4 },
        { 1, 5 },
        { 0, 4 },
        { 3, 5, 1 },
        { 4, 2 },
    };

    public int slidingPuzzle(int[][] board) {
        // Convert the 2D board into a string representation to use as state
        StringBuilder startState = new StringBuilder();
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                startState.append(board[i][j]);
            }
        }

        // Map to store the minimum moves for each visited state
        Map<String, Integer> visited = new HashMap<>();

        // Start DFS traversal from initial board state
        dfs(startState.toString(), visited, startState.indexOf("0"), 0);

        // Return the minimum moves required to reach the target state, or -1 if unreachable
        return visited.getOrDefault("123450", -1);
    }

    private void dfs(
        String state,
        Map<String, Integer> visited,
        int zeroPos,
        int moves
    ) {
        // Skip if this state has been visited with fewer or equal moves
        if (visited.containsKey(state) && visited.get(state) <= moves) {
            return;
        }
        visited.put(state, moves);

        // Try moving zero to each possible adjacent position
        for (int nextPos : directions[zeroPos]) {
            String newState = swap(state, zeroPos, nextPos); // Swap to generate new state
            dfs(newState, visited, nextPos, moves + 1); // Recursive DFS with updated state and move count
        }
    }

    // Helper method to swap characters at indices i and j in the string
    private String swap(String str, int i, int j) {
        StringBuilder sb = new StringBuilder(str);
        sb.setCharAt(i, str.charAt(j));
        sb.setCharAt(j, str.charAt(i));
        return sb.toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0773_SlidingPuzzle_Approach2.java`](./Solution0773_SlidingPuzzle_Approach2.java)

```java
import java.util.*;

public class Solution0773_SlidingPuzzle_Approach2 {

    public int slidingPuzzle(int[][] board) {
        // Direction map for zero's possible moves in a 1D representation of the 2x3 board
        int[][] directions = new int[][] {
            { 1, 3 },
            { 0, 2, 4 },
            { 1, 5 },
            { 0, 4 },
            { 1, 3, 5 },
            { 2, 4 },
        };

        String target = "123450";
        StringBuilder startState = new StringBuilder();

        // Convert the 2D board into a string representation
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                startState.append(board[i][j]);
            }
        }

        Set<String> visited = new HashSet<>(); // To store visited states
        Queue<String> queue = new LinkedList<>();
        queue.add(startState.toString());
        visited.add(startState.toString());

        int moves = 0;

        // BFS to find the minimum number of moves
        while (!queue.isEmpty()) {
            int size = queue.size();
            while (size-- > 0) {
                String currentState = queue.poll();

                // Check if we reached the target solved state
                if (currentState.equals(target)) {
                    return moves;
                }

                int zeroPos = currentState.indexOf('0');
                for (int newPos : directions[zeroPos]) {
                    String nextState = swap(currentState, zeroPos, newPos);

                    // Skip if this state has been visited
                    if (visited.contains(nextState)) continue;

                    // Mark the new state as visited and add it to the queue
                    visited.add(nextState);
                    queue.add(nextState);
                }
            }
            moves++;
        }
        return -1;
    }

    // Helper method to swap characters at indices i and j in the string
    private String swap(String str, int i, int j) {
        StringBuilder sb = new StringBuilder(str);
        sb.setCharAt(i, str.charAt(j));
        sb.setCharAt(j, str.charAt(i));
        return sb.toString();
    }
}
```

### 💡 Approach 3: BFS over Compressed States | Precomputation | O(1) Look-up | Beats 100% — [`Solution0773_SlidingPuzzle_Approach3.java`](./Solution0773_SlidingPuzzle_Approach3.java)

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

```java
import java.util.*;

public class Solution0773_SlidingPuzzle_Approach3 {
    static final Map<String, Integer> moves = new HashMap<>();
    static final int[][] adj = {
        {1, 3}, {0, 2, 4}, {1, 5}, {0, 4}, {1, 3, 5}, {2, 4}
    };

    static {
        moves.put("123450", 0);
        
        List<String> state = new ArrayList<>();        
        state.add("123450");

        for (int i = 0; i < state.size(); i++) {
            String s = state.get(i);            
            int z = s.indexOf('0');

            for (int a : adj[z]) {
                char[] S = s.toCharArray(); 
                char t = S[z]; S[z] = S[a]; S[a] = t; //swap

                String n = new String(S);                
                if (moves.containsKey(n)) continue;

                moves.put(n, moves.get(s) + 1);                
                state.add(n);
            }
        }
    }

    public int slidingPuzzle(int[][] b) {        
        return moves
            .getOrDefault(""+b[0][0]+b[0][1]+b[0][2]
                            +b[1][0]+b[1][1]+b[1][2], -1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0773_SlidingPuzzle_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0773_sliding_puzzle/java/Solution0773_SlidingPuzzle_Approach1Test.java)
- [`Solution0773_SlidingPuzzle_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0773_sliding_puzzle/java/Solution0773_SlidingPuzzle_Approach2Test.java)
- [`Solution0773_SlidingPuzzle_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0773_sliding_puzzle/java/Solution0773_SlidingPuzzle_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
