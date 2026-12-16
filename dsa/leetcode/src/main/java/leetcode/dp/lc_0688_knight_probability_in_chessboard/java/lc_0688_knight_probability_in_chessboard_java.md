<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #688 — Knight Probability in Chessboard

### *Dynamic Programming · Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#688** | 🟡 Medium | Dynamic Programming | [`Solution0688_KnightProbabilityInChessboard_Approach1.java`](./Solution0688_KnightProbabilityInChessboard_Approach1.java) · [`Solution0688_KnightProbabilityInChessboard_Approach2.java`](./Solution0688_KnightProbabilityInChessboard_Approach2.java) · [`Solution0688_KnightProbabilityInChessboard_Approach3.java`](./Solution0688_KnightProbabilityInChessboard_Approach3.java) | [Open Problem](https://leetcode.com/problems/knight-probability-in-chessboard/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

On an `n x n` chessboard, a knight starts at the cell `(row, column)` and attempts to make exactly `k` moves. The rows and columns are **0-indexed** , so the top-left cell is `(0, 0)`, and the bottom-right cell is `(n - 1, n - 1)`.

A chess knight has eight possible moves it can make, as illustrated below. Each move is two cells in a cardinal direction, then one cell in an orthogonal direction.

![](./images/lc_0688_knight_probability_in_chessboard_img1.png)

Each time the knight is to move, it chooses one of eight possible moves uniformly at random (even if the piece would go off the chessboard) and moves there.

The knight continues moving until it has made exactly `k` moves or has moved off the chessboard.

Return _the probability that the knight remains on the board after it has stopped moving_.

**Example 1:**
    
    
    **Input:** n = 3, k = 2, row = 0, column = 0
    **Output:** 0.06250
    **Explanation:** There are two moves (to (1,2), (2,1)) that will keep the knight on the board.
    From each of those positions, there are also two moves that will keep the knight on the board.
    The total probability the knight stays on the board is 0.0625.
    

**Example 2:**
    
    
    **Input:** n = 1, k = 0, row = 0, column = 0
    **Output:** 1.00000
    

**Constraints:**

  * `1 <= n <= 25`
  * `0 <= k <= 100`
  * `0 <= row, column <= n - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0688_KnightProbabilityInChessboard_Approach1.java`](./Solution0688_KnightProbabilityInChessboard_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

- The code uses dynamic programming to solve the knight probability problem. The probability array is initialized to all zeros, and then the probability of the knight being on the board after each move is calculated. The base case is that the knight is already on the board, so the probability is 1. The recursive step is to iterate over all possible moves and update the probability of the knight being on the board after each move. The final probability is the probability that the knight is on the board after k moves.

**Approach**

<!-- Describe your approach to solving the problem. -->
- The code below uses the DP approach. This approach is more efficient than recursion because it stores the probabilities for moves that have already been made.
a step-by-step approach for the optimized code to find the probability that the knight remains on the board after making exactly k moves:

1. Initialize a 2D dp array of size n x n to store the probabilities of the knight being on the board from a specific cell.
2. Set the initial probability of the starting cell (row, column) to 1.0, as the knight starts from this cell.
3. For each move from 1 to k, do the following:
a. Create a new 2D newDp array to store the updated probabilities after one move.
b. Iterate through each cell (r, c) in the original dp array:
    - For each possible move of the knight, calculate the new position (nr, nc) after the move.
    - If the new position (nr, nc) is within the bounds of the n x n chessboard, update the probability in newDp[r][c] by adding the probability from the original dp[nr][nc] / 8.0. This is because the knight moves uniformly at random, so each move has a probability of 1/8 to be chosen.
    - Set dp to newDp to keep the updated probabilities for the next iteration.
4. After completing all k moves, calculate the total probability of the knight remaining on the board by summing up all the probabilities from the final dp array.
5. Return the total probability as the result.

- The isValid helper function is used to check whether a move is valid, i.e., whether the new position (r, c) after the move is within the bounds of the n x n chessboard. This function returns true if the move is valid, and false otherwise.

**Complexity**

- Time complexity: O(n^2 * k).
This is because the outer loop iterates over all possible values of k, and the inner loop iterates over all possible rows and columns.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n^2)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/knight-probability-in-chessboard/solutions/3800461/)_

```java
import java.util.*;

public class Solution0688_KnightProbabilityInChessboard_Approach1 {
    public double knightProbability(int n, int k, int row, int column) {
        // Define possible directions for the knight's moves
        int[][] directions = {{1, 2}, {1, -2}, {-1, 2}, {-1, -2},
                              {2, 1}, {2, -1}, {-2, 1}, {-2, -1}};

        // Initialize the dynamic programming table
        double[][][] dp = new double[k + 1][n][n];
        dp[0][row][column] = 1.0;

        // Iterate over the number of moves
        for (int moves = 1; moves <= k; moves++) {
            // Iterate over the cells on the chessboard
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    // Iterate over possible directions
                    for (int[] direction : directions) {
                        int prevI = i - direction[0];
                        int prevJ = j - direction[1];
                        // Check if the previous cell is within the chessboard
                        if (prevI >= 0 && prevI < n && prevJ >= 0 && prevJ < n) {
                            // Add the previous probability divided by 8
                            dp[moves][i][j] += dp[moves - 1][prevI][prevJ] / 8.0;
                        }
                    }
                }
            }
        }

        // Calculate total probability by summing probabilities for all cells
        double totalProbability = 0.0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                totalProbability += dp[k][i][j];
            }
        }
        return totalProbability;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0688_KnightProbabilityInChessboard_Approach2.java`](./Solution0688_KnightProbabilityInChessboard_Approach2.java)

```java
import java.util.*;

public class Solution0688_KnightProbabilityInChessboard_Approach2 {
    public double knightProbability(int n, int k, int row, int column) {
        // Define possible directions for the knight's moves
        int[][] directions = {
            {1, 2}, {1, -2}, {-1, 2}, {-1, -2},
            {2, 1}, {2, -1}, {-2, 1}, {-2, -1}
        };

        // Initialize the previous and current DP tables
        double[][] prevDp = new double[n][n];
        double[][] currDp = new double[n][n];

        // Set the probability of the starting cell to 1
        prevDp[row][column] = 1;

        // Iterate over the number of moves
        for (int moves = 1; moves <= k; moves++) {
            // Iterate over the cells on the chessboard
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    currDp[i][j] = 0;

                    // Iterate over possible directions
                    for (int[] direction : directions) {
                        int prevI = i - direction[0];
                        int prevJ = j - direction[1];

                        // Check if the previous cell is within the chessboard
                        if (prevI >= 0 && prevI < n && prevJ >= 0 && prevJ < n) {
                            // Update the probability by adding the previous probability divided by 8
                            currDp[i][j] += prevDp[prevI][prevJ] / 8;
                        }
                    }
                }
            }

            // Swap the previous and current DP tables
            double[][] temp = prevDp;
            prevDp = currDp;
            currDp = temp;
        }

        // Calculate the total probability by summing up the probabilities for all cells
        double totalProbability = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                totalProbability += prevDp[i][j];
            }
        }

        // Return the total probability
        return totalProbability;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0688_KnightProbabilityInChessboard_Approach3.java`](./Solution0688_KnightProbabilityInChessboard_Approach3.java)

```java
import java.util.*;

public class Solution0688_KnightProbabilityInChessboard_Approach3 {
    int[][] directions = {{1, 2}, {1, -2}, {-1, 2}, {-1, -2}, {2, 1}, {2, -1}, {-2, 1}, {-2, -1}};

    private double calculateDP(double[][][] dp, int moves, int i, int j, int n, int row, int column) {
        // Base case
        if (moves == 0) {
            if (i == row && j == column) {
                return 1;
            } else {
                return 0;
            }
        }

        // Check if the value has already been calculated
        if (dp[moves][i][j] != -1) {
            return dp[moves][i][j];
        }

        dp[moves][i][j] = 0;

        // Iterate over possible directions
        for (int[] direction : directions) {
            int prevI = i - direction[0];
            int prevJ = j - direction[1];

            // Boundary check
            if (prevI >= 0 && prevI < n && prevJ >= 0 && prevJ < n) {
                dp[moves][i][j] += calculateDP(dp, moves - 1, prevI, prevJ, n, row, column) / 8.0;
            }
        }

        return dp[moves][i][j];
    }

    public double knightProbability(int n, int k, int row, int column) {
        double[][][] dp = new double[k + 1][n][n];

        // Initialize dp with -1 values
        for (double[][] layer : dp) {
            for (double[] rowArray : layer) {
                Arrays.fill(rowArray, -1);
            }
        }

        // Calculate the total probability by summing up the probabilities for all cells
        double totalProbability = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                totalProbability += calculateDP(dp, k, i, j, n, row, column);
            }
        }

        return totalProbability;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0688_KnightProbabilityInChessboard_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0688_knight_probability_in_chessboard/java/Solution0688_KnightProbabilityInChessboard_Approach1Test.java)
- [`Solution0688_KnightProbabilityInChessboard_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0688_knight_probability_in_chessboard/java/Solution0688_KnightProbabilityInChessboard_Approach2Test.java)
- [`Solution0688_KnightProbabilityInChessboard_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0688_knight_probability_in_chessboard/java/Solution0688_KnightProbabilityInChessboard_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
