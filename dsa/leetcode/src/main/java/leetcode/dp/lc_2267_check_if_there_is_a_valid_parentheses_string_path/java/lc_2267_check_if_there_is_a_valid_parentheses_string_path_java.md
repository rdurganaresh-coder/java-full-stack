<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2267 — Check if There Is a Valid Parentheses String Path

### *Dynamic Programming · Array, Dynamic Programming, Matrix, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2267** | 🔴 Hard | Array, Dynamic Programming, Matrix, Bracket Sequences | [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1.java`](./Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1.java) · [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2.java`](./Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2.java) · [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach3.java`](./Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-there-is-a-valid-parentheses-string-path/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A parentheses string is a **non-empty** string consisting only of `'('` and `')'`. It is **valid** if **any** of the following conditions is **true** :

  * It is `()`.
  * It can be written as `AB` (`A` concatenated with `B`), where `A` and `B` are valid parentheses strings.
  * It can be written as `(A)`, where `A` is a valid parentheses string.



You are given an `m x n` matrix of parentheses `grid`. A **valid parentheses string path** in the grid is a path satisfying **all** of the following conditions:

  * The path starts from the upper left cell `(0, 0)`.
  * The path ends at the bottom-right cell `(m - 1, n - 1)`.
  * The path only ever moves **down** or **right**.
  * The resulting parentheses string formed by the path is **valid**.



Return `true` _if there exists a**valid parentheses string path** in the grid._ Otherwise, return `false`.

**Example 1:**

![](./images/lc_2267_check_if_there_is_a_valid_parentheses_string_path_img1.png)
    
    
    **Input:** grid = [["(","(","("],[")","(",")"],["(","(",")"],["(","(",")"]]
    **Output:** true
    **Explanation:** The above diagram shows two possible paths that form valid parentheses strings.
    The first path shown results in the valid parentheses string "()(())".
    The second path shown results in the valid parentheses string "((()))".
    Note that there may be other valid parentheses string paths.
    

**Example 2:**

![](./images/lc_2267_check_if_there_is_a_valid_parentheses_string_path_img2.png)
    
    
    **Input:** grid = [[")",")"],["(","("]]
    **Output:** false
    **Explanation:** The two possible paths form the parentheses strings "))(" and ")((". Since neither of them are valid parentheses strings, we return false.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 100`
  * `grid[i][j]` is either `'('` or `')'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1.java`](./Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1.java)

```java
import java.util.*;

public class Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1 {

    public boolean hasValidPath(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int pathLen = n + m - 1;

        if (pathLen % 2 == 1) {
            return false;
        }
        if (grid[0][0] != '(' || grid[n - 1][m - 1] != ')') {
            return false;
        }

        boolean[][][] dp = new boolean[n][m][pathLen + 1];

        dp[0][0][1] = true;

        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < m; ++j) {
                int change = grid[i][j] == '(' ? 1 : -1;

                if (i > 0) {
                    for (int balance = 0; balance <= pathLen; ++balance) {
                        if (!dp[i - 1][j][balance]) {
                            continue;
                        }

                        int next = balance + change;

                        if (next >= 0) {
                            dp[i][j][next] = true;
                        }
                    }
                }

                if (j > 0) {
                    for (int balance = 0; balance <= pathLen; ++balance) {
                        if (!dp[i][j - 1][balance]) {
                            continue;
                        }

                        int next = balance + change;

                        if (next >= 0) {
                            dp[i][j][next] = true;
                        }
                    }
                }
            }
        }

        return dp[n - 1][m - 1][0];
    }
}
```

### 💡 Approach 2: 🚀 Brute Force → Optimal Approach | Easy solution | Beginner Friendly | 0ms Beats 100% | TCZON 🔥 — [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2.java`](./Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2.java)

#### 📝 Explanation

Given a grid of `(` and `)`, find whether **any** path from the top-left cell to the bottom-right cell forms a valid parentheses string. A path may move only right or down.

In Example 1, moving across the top row and then down the last column produces `"((()))"`, so the answer is `true`.

**Concepts used**

**1. Parenthesis balance**

Keep a `balance` while reading a path:

- `(` increases it by `1`.
- `)` decreases it by `1`.

A parentheses string is valid exactly when its balance **never becomes negative** and is **zero at the end**. Once a prefix becomes negative, no later character can fix that prefix.

**2. Fixed path length and early checks**

Every path visits exactly `L = m + n - 1` cells. A valid parentheses string has even length, starts with `(`, and ends with `)`. We can immediately return `false` if any of these requirements fails.

If the current balance exceeds the number of cells still to visit, the path cannot close all its open parentheses. Each remaining cell can reduce the balance by at most one.

**3. Paths can share the same state**

Different paths may reach the same cell with the same balance. From that point onward, they have exactly the same possible continuations. Caching `(row, column, balance)` prevents the search from solving that state repeatedly.

For the faster approach, we can store **all reachable balances at a cell** as bits. Bit `b` is set when some valid prefix reaches that cell with balance `b`. Moving through `(` shifts the bits left; moving through `)` shifts them right.

---

**Approach 1: Brute force**

**Intuition**

Try both possible next moves from every cell. Stop exploring a path as soon as its balance becomes negative or too large to close with the cells remaining.

Plain DFS can revisit the same `(row, column, balance)` through many paths. Memoization keeps this exhaustive search practical: each distinct state is evaluated only once.

**Algorithm**

1. Reject the grid if its path length is odd, its first cell is `)`, or its last cell is `(`.
2. Start DFS at `(0, 0)` with balance `0`, before reading that cell.
3. Apply the current cell’s parenthesis to the balance.
4. Reject the state if the balance is negative or greater than the number of remaining cells.
5. At the destination, succeed exactly when the balance is `0`.
6. Otherwise, try moving down and right. Cache the result for the current cell and balance.

**Why it works:** DFS considers every possible right/down path. It discards a path only when its prefix is already invalid or cannot possibly return to balance zero. Memoization changes how often a state is evaluated, not its answer.

**Code Implementation**

**Complexity**

Let `L = m + n - 1`.

- **Time:** `O(m × n × L)`. There are at most `m × n × (L + 1)` distinct cell-and-balance states, and each tries at most two moves once.
- **Space:** `O(m × n × L)` for the cache, plus `O(L)` recursion depth; overall `O(m × n × L)`. This excludes the input grid and the constant-size Boolean output.

For Detailed Analysis - **TCZON**.

---

**Approach 2: Optimal**

**Intuition**

The DFS cache stores a separate result for each balance at each cell. Instead, represent every reachable balance for one cell in a single bitset:

- Bit `b = 1` means some path reaches this cell with balance `b`.
- To enter a cell, combine the bitsets from **above** and **left**.
- For `(`, shift left by one.
- For `)`, shift right by one. A balance of zero falls off, correctly discarding an invalid prefix.

A row can be processed left to right. Before updating `dp[col]`, it represents the cell above; `dp[col - 1]` already represents the cell to the left. Thus, only one row of bitsets is needed.

**Algorithm**

1. Apply the same length and endpoint checks as Approach 1.
2. Create one bitset per column, initially empty.
3. Visit cells row by row. Combine the reachable balances from above and left. At `(0, 0)`, start with bit `0` set.
4. Shift the combined bits left for `(` or right for `)`, then store the result in the current column.
5. Return whether bit `0` is set at the bottom-right cell.

**Why it works:** After processing a cell, its bitset contains exactly the nonnegative balances reachable by paths ending there. Its only possible predecessors are above and left, so their union contains every balance that can enter the cell. The shift applies that cell’s parenthesis. Induction over row-major order proves the invariant, and balance zero at the destination is precisely the required answer.

This removes repeated per-state DFS work and reduces storage from all grid cells to one row. Bit operations update many balances together. With `m, n ≤ 100`, a path has at most `199` cells, so a balance bitset needs at most four 64-bit words. The algorithm processes every cell, matching the `Ω(mn)` cost of reading the grid up to a small constant factor under these constraints.

**Code Implementation**

**Complexity**

Let `L = m + n - 1` and let `w` be the number of balance bits handled by one machine word.

- **Time:** `O(m × n × ⌈(L + 1) / w⌉)`. Each cell combines and shifts a bitset of at most `L + 1` bits. Under the given constraints, this is `O(m × n)` with a bounded number of words per cell.
- **Space:** `O(n × ⌈(L + 1) / w⌉)` for one row of bitsets, excluding the input grid and the constant-size Boolean output.

For Detailed Analysis - **TCZON**.

The key insight is that paths reaching the same cell matter only through their **current balance**. Tracking reachable balances - and updating them together as bits - turns a path search into an efficient row-by-row computation.

_Explanation source: [original post](https://leetcode.com/problems/check-if-there-is-a-valid-parentheses-string-path/solutions/8545822/)_

```java
import java.util.*;

public class Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2 {
    private char[][] grid;
    private byte[][][] memo;
    private int m, n;

    public boolean hasValidPath(char[][] grid) {
        this.grid = grid;
        m = grid.length;
        n = grid[0].length;
        int length = m + n - 1;

        if (length % 2 != 0 || grid[0][0] != '(' ||
            grid[m - 1][n - 1] != ')') {
            return false;
        }

        // 0: unknown, 1: false, 2: true
        memo = new byte[m][n][length + 1];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int row, int col, int balance) {
        balance += grid[row][col] == '(' ? 1 : -1;
        int remaining = (m - 1 - row) + (n - 1 - col);

        if (balance < 0 || balance > remaining) return false;
        if (row == m - 1 && col == n - 1) return balance == 0;

        if (memo[row][col][balance] != 0) {
            return memo[row][col][balance] == 2;
        }

        boolean possible =
            (row + 1 < m && dfs(row + 1, col, balance)) ||
            (col + 1 < n && dfs(row, col + 1, balance));

        memo[row][col][balance] = (byte) (possible ? 2 : 1);
        return possible;
    }
}
```

### 💡 Approach 3: Beats 100 % ✅ | No BS + Easy explanation With Breakdown💯 |DFS + Top Down DP — [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach3.java`](./Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Imagine the path as building a parentheses string one cell at a time.

We don't actually need to store the complete string. We only need to track its balance:

- When we see '`(`', balance increases by `1`.
- When we see '`)`', balance decreases by `1`.

For a parentheses string to be valid, the balance can never become negative. For example, if the balance becomes `-1`, it means we have used a closing bracket without having enough opening brackets before it, so that path can never become valid.

Now, from every cell, there are at most two choices: down or right. This creates many different paths, and the same cell can be reached with the same balance through different paths.

So instead of solving the same situation again and again, store the answer for each:

`row + column + current balance`

If we already solved that state, directly reuse its result.

Finally, when we reach the bottom-right cell, the path is valid only if the balance is exactly 0. That means every opening bracket has been matched with a closing bracket.
**Approach**

<!-- Describe your approach to solving the problem. -->
Start from the top-left cell with balance = 0.

At every cell, first update the balance according to the bracket present there.

If the balance becomes negative, stop exploring that path because it can never produce a valid parentheses string.

Otherwise, try moving:

- Down, if possible.
- Right, if possible.

If either direction eventually reaches the bottom-right cell with balance 0, return true.

To avoid recalculating the same state, use a 3D DP array:

`dp[row][column][balance]`

This stores whether a valid path is possible from that particular cell with that particular balance.

There are also two simple checks before starting:

The first cell cannot be `')'`.
The last cell cannot be `'('`.

And the total path length must be even, because a valid parentheses string always contains an equal number of opening and closing brackets.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
`O(m × n × (m + n))`
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
`O(m × n × (m + n))`

_Explanation source: [original post](https://leetcode.com/problems/check-if-there-is-a-valid-parentheses-string-path/solutions/8545886/)_

```java
import java.util.*;

public class Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach3 {
    static Boolean[][][] memo;

    public boolean hasValidPath(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        if (grid[0][0] == ')' || grid[rows - 1][cols - 1] == '(') {
            return false;
        }

        if ((rows + cols - 1) % 2 != 0) {
            return false;
        }

        memo = new Boolean[101][101][201];

        return search(grid, 0, 0, 0);
    }

    private boolean search(char[][] grid, int row, int col, int balance) {
        if (grid[row][col] == '(') {
            balance++;
        } else {
            balance--;
        }

        if (balance < 0) {
            return false;
        }

        if (row == grid.length - 1 && col == grid[0].length - 1) {
            return balance == 0;
        }

        if (memo[row][col][balance] != null) {
            return memo[row][col][balance];
        }

        boolean canFormValidPath = false;

        if (row + 1 < grid.length) {
            canFormValidPath = search(grid, row + 1, col, balance);
        }

        if (!canFormValidPath && col + 1 < grid[0].length) {
            canFormValidPath = search(grid, row, col + 1, balance);
        }

        return memo[row][col][balance] = canFormValidPath;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2267_check_if_there_is_a_valid_parentheses_string_path/java/Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1Test.java)
- [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2267_check_if_there_is_a_valid_parentheses_string_path/java/Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2Test.java)
- [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2267_check_if_there_is_a_valid_parentheses_string_path/java/Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
