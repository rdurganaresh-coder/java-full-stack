<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1301 — Number of Paths with Max Score

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1301** | 🔴 Hard | Array, Dynamic Programming, Matrix | [`Solution1301_NumberOfPathsWithMaxScore_Approach1.java`](./Solution1301_NumberOfPathsWithMaxScore_Approach1.java) · [`Solution1301_NumberOfPathsWithMaxScore_Approach2.java`](./Solution1301_NumberOfPathsWithMaxScore_Approach2.java) · [`Solution1301_NumberOfPathsWithMaxScore_Approach3.java`](./Solution1301_NumberOfPathsWithMaxScore_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-paths-with-max-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a square `board` of characters. You can move on the board starting at the bottom right square marked with the character `'S'`.

You need to reach the top left square marked with the character `'E'`. The rest of the squares are labeled either with a numeric character `1, 2, ..., 9` or with an obstacle `'X'`. In one move you can go up, left or up-left (diagonally) only if there is no obstacle there.

Return a list of two integers: the first integer is the maximum sum of numeric characters you can collect, and the second is the number of such paths that you can take to get that maximum sum, **taken modulo`10^9 + 7`**.

In case there is no path, return `[0, 0]`.

**Example 1:**
    
    
    **Input:** board = ["E23","2X2","12S"]
    **Output:** [7,1]
    

**Example 2:**
    
    
    **Input:** board = ["E12","1X1","21S"]
    **Output:** [4,2]
    

**Example 3:**
    
    
    **Input:** board = ["E11","XXX","11S"]
    **Output:** [0,0]
    

**Constraints:**

  * `2 <= board.length == board[i].length <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1301_NumberOfPathsWithMaxScore_Approach1.java`](./Solution1301_NumberOfPathsWithMaxScore_Approach1.java)

```java
import java.util.*;

public class Solution1301_NumberOfPathsWithMaxScore_Approach1 {

    private final int MOD = 1000000007;

    public int[] pathsWithMaxScore(List<String> board) {
        int n = board.size();
        int[][][] dp = new int[n][n][2];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j][0] = -1;
            }
        }
        dp[n - 1][n - 1][0] = 0;
        dp[n - 1][n - 1][1] = 1;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (
                    !(i == n - 1 && j == n - 1) && board.get(i).charAt(j) != 'X'
                ) {
                    update(dp, i, j, i + 1, j, n);
                    update(dp, i, j, i, j + 1, n);
                    update(dp, i, j, i + 1, j + 1, n);
                    if (dp[i][j][0] != -1) {
                        dp[i][j][0] +=
                            board.get(i).charAt(j) == 'E'
                                ? 0
                                : board.get(i).charAt(j) - '0';
                    }
                }
            }
        }
        if (dp[0][0][0] != -1) {
            return new int[] { dp[0][0][0], dp[0][0][1] % MOD };
        }
        return new int[] { 0, 0 };
    }

    private void update(int[][][] dp, int x, int y, int u, int v, int n) {
        if (u >= n || v >= n || dp[u][v][0] == -1) {
            return;
        }
        if (dp[u][v][0] > dp[x][y][0]) {
            dp[x][y][0] = dp[u][v][0];
            dp[x][y][1] = dp[u][v][1];
        } else if (dp[u][v][0] == dp[x][y][0]) {
            dp[x][y][1] = (dp[x][y][1] + dp[u][v][1]) % MOD;
        }
    }
}
```

### 💡 Approach 2: 3ms | Beats 97.91% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1301_NumberOfPathsWithMaxScore_Approach2.java`](./Solution1301_NumberOfPathsWithMaxScore_Approach2.java)

#### 📝 Explanation

---

**Approach**

I use dynamic programming with two arrays for scores and two arrays for path counts.

`nextScore[j]` stores the best score from the cell in the row below at column `j` to `S`.

`nextWays[j]` stores how many paths achieve that score.

For the current row, I build:

* `currScore`
* `currWays`

I process rows from bottom to top.

Inside each row, I process columns from right to left.

This order is important because when I am at `(i, j)`:

* the cell below is already stored in `nextScore[j]`
* the cell to the right is already stored in `currScore[j + 1]`
* the diagonal cell is already stored in `nextScore[j + 1]`

I use `-1` as the score for an unreachable cell. This works because every real path score is at least `0`.

For the `S` cell, I directly set:

* score = `0`
* ways = `1`

For an obstacle, I leave the cell unreachable.

For every other cell:

1. I check the three possible next cells.
2. I find the maximum reachable score.
3. I add the path counts of every next cell having that score.
4. I add the current digit to the score.
5. I take the path count modulo `10^9 + 7`.

After processing a row, I make it the new `next` row.

At the end, the answer is stored for cell `(0, 0)`.

If `(0, 0)` is unreachable, I return `[0, 0]`.

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-paths-with-max-score/solutions/8376648/)_

```java
import java.util.*;

public class Solution1301_NumberOfPathsWithMaxScore_Approach2 {
    public int[] pathsWithMaxScore(List<String> board) {
        final int MOD = 1_000_000_007;
        int n = board.size();

        int[] nextScore = new int[n + 1];
        int[] nextWays = new int[n + 1];

        Arrays.fill(nextScore, -1);

        for (int i = n - 1; i >= 0; i--) {
            int[] currScore = new int[n + 1];
            int[] currWays = new int[n + 1];

            Arrays.fill(currScore, -1);

            for (int j = n - 1; j >= 0; j--) {
                char cell = board.get(i).charAt(j);

                if (cell == 'X') {
                    continue;
                }

                if (cell == 'S') {
                    currScore[j] = 0;
                    currWays[j] = 1;
                    continue;
                }

                int best = Math.max(
                    nextScore[j],
                    Math.max(currScore[j + 1], nextScore[j + 1])
                );

                if (best == -1) {
                    continue;
                }

                long ways = 0;

                if (nextScore[j] == best) {
                    ways += nextWays[j];
                }
                if (currScore[j + 1] == best) {
                    ways += currWays[j + 1];
                }
                if (nextScore[j + 1] == best) {
                    ways += nextWays[j + 1];
                }

                int value = (cell == 'E') ? 0 : cell - '0';

                currScore[j] = best + value;
                currWays[j] = (int) (ways % MOD);
            }

            nextScore = currScore;
            nextWays = currWays;
        }

        if (nextScore[0] == -1) {
            return new int[]{0, 0};
        }

        return new int[]{nextScore[0], nextWays[0]};
    }
}
```

### 💡 Approach 3: Using Dynamic Programming — [`Solution1301_NumberOfPathsWithMaxScore_Approach3.java`](./Solution1301_NumberOfPathsWithMaxScore_Approach3.java)

#### 📝 Explanation

Need two things for every cell.

* Maximum score to reach `S`.
* Number of ways to get that maximum score.

Move only in three directions.

For every cell, check all reachable next cells.

Take the best score.

If multiple give same score, add their ways.

Done.

**Approach**

* Let `dp[i][j]` = maximum score from `(i,j)` to `S`.
* Let `ways[i][j]` = number of maximum-score paths.
* Initialize `S` with score `0` and ways `1`.
* Process from bottom-right to top-left.
* Skip obstacles.
* Check `(i+1,j)`, `(i,j+1)`, `(i+1,j+1)`.
* Take the maximum score.
* Sum ways for all states giving that score.
* Add current cell value if it's a digit.
* Return `{dp[0][0], ways[0][0]}`.

_Explanation source: [original post](https://leetcode.com/problems/number-of-paths-with-max-score/solutions/8376666/)_

```java
import java.util.*;

public class Solution1301_NumberOfPathsWithMaxScore_Approach3 {
    public int[] pathsWithMaxScore(List<String> board) {
        int MOD = 1_000_000_007;
        int n = board.size();

        int[][] dp = new int[n][n];
        int[][] ways = new int[n][n];

        for (int[] row : dp) Arrays.fill(row, -1);

        dp[n - 1][n - 1] = 0;
        ways[n - 1][n - 1] = 1;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                char c = board.get(i).charAt(j);

                if (c == 'X' || (i == n - 1 && j == n - 1))
                    continue;

                int best = -1;
                long cnt = 0;

                int[][] dir = {{1,0},{0,1},{1,1}};

                for (int[] d : dir) {
                    int x = i + d[0], y = j + d[1];

                    if (x >= n || y >= n || dp[x][y] == -1)
                        continue;

                    if (dp[x][y] > best) {
                        best = dp[x][y];
                        cnt = ways[x][y];
                    } else if (dp[x][y] == best) {
                        cnt = (cnt + ways[x][y]) % MOD;
                    }
                }

                if (best == -1) continue;

                int val = Character.isDigit(c) ? c - '0' : 0;

                dp[i][j] = best + val;
                ways[i][j] = (int)(cnt % MOD);
            }
        }

        if (dp[0][0] == -1) return new int[]{0,0};
        return new int[]{dp[0][0], ways[0][0]};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1301_NumberOfPathsWithMaxScore_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1301_number_of_paths_with_max_score/java/Solution1301_NumberOfPathsWithMaxScore_Approach1Test.java)
- [`Solution1301_NumberOfPathsWithMaxScore_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1301_number_of_paths_with_max_score/java/Solution1301_NumberOfPathsWithMaxScore_Approach2Test.java)
- [`Solution1301_NumberOfPathsWithMaxScore_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1301_number_of_paths_with_max_score/java/Solution1301_NumberOfPathsWithMaxScore_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
