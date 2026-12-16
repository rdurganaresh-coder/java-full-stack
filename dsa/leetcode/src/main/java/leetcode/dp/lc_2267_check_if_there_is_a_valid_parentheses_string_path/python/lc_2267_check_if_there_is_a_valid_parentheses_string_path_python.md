[← Back to Dynamic Programming](../../README.md)

# 🧩 #2267 — Check if There Is a Valid Parentheses String Path (Python)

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

![](../java/images/lc_2267_check_if_there_is_a_valid_parentheses_string_path_img1.png)
    
    
    **Input:** grid = [["(","(","("],[")","(",")"],["(","(",")"],["(","(",")"]]
    **Output:** true
    **Explanation:** The above diagram shows two possible paths that form valid parentheses strings.
    The first path shown results in the valid parentheses string "()(())".
    The second path shown results in the valid parentheses string "((()))".
    Note that there may be other valid parentheses string paths.
    

**Example 2:**

![](../java/images/lc_2267_check_if_there_is_a_valid_parentheses_string_path_img2.png)
    
    
    **Input:** grid = [[")",")"],["(","("]]
    **Output:** false
    **Explanation:** The two possible paths form the parentheses strings "))(" and ")((". Since neither of them are valid parentheses strings, we return false.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 100`
  * `grid[i][j]` is either `'('` or `')'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1_test.py`](../../../../../../test/python/dp/lc_2267_check_if_there_is_a_valid_parentheses_string_path/Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1_test.py) · [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2_test.py`](../../../../../../test/python/dp/lc_2267_check_if_there_is_a_valid_parentheses_string_path/Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2_test.py) · [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach3_test.py`](../../../../../../test/python/dp/lc_2267_check_if_there_is_a_valid_parentheses_string_path/Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1.py`](./Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1.py)

```python
class Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach1:
    def hasValidPath(self, grid: list[list[str]]) -> bool:
        n = len(grid)
        m = len(grid[0])
        path_len = n + m - 1

        if path_len % 2 == 1:
            return False
        if grid[0][0] != "(" or grid[n - 1][m - 1] != ")":
            return False

        dp = [[0] * m for _ in range(n)]

        dp[0][0] = 1 << 1

        for i in range(n):
            for j in range(m):
                change = 1 if grid[i][j] == "(" else -1

                if i > 0:
                    if change == 1:
                        dp[i][j] |= dp[i - 1][j] << 1
                    else:
                        dp[i][j] |= dp[i - 1][j] >> 1

                if j > 0:
                    if change == 1:
                        dp[i][j] |= dp[i][j - 1] << 1
                    else:
                        dp[i][j] |= dp[i][j - 1] >> 1

        return bool(dp[n - 1][m - 1] & 1)
```

### 🐍 Python 2: DFS + Memoization | Grid Path Validation | Iterative DP | Space Optimization | Beats 100% — [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2.py`](./Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2.py)

#### 📝 Explanation

**Approach 1 : DFS**

The $current~balance$ of parenthesis string path can be tracked similar to [Maximum Nesting Depth of the Parentheses](https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/description/?envType=daily-question&envId=2026-09-28).

From the previous problem, we recall that a $valid~parenthsis~string$:

* Must never have $negative$ balance, and
* Always ends with balance of $0$.

We can use this property to determine whether each path can still form a $\textbf{VPS}$, without reconstructing the entire string.

---

**Early Checks**

A $\textbf{VPS}$ path must have:
- an $even$ length, and
- always starts with $“(”$, and ends with $“)”$.

If any condition fails, we early return  $false$.

---

**Algorithm**

Let $x$ be the current $balance$.
- We explore all possible paths, and update $x$ as we traverse through the grid.
- Where the $balance~update$ is:
  * $“(” \longrightarrow$ increases $~x$ by $^+1$.
  * $“)” \longrightarrow$ decreases $x$ by $^-1$.

---

**Invalid paths**

**Case 1: $x<0$**

- The path already has more $“)”$ than $“(”$, thus it cannot form a $VPS$.

{:align=center}

**Case 2: $x>\text{remaining}$**

- There are $not~enough$ cells remaining to decrease the balance back to $0$.

{:align=center}

Otherwise, we the search continue $down$ or $right$.

---
Finally, at the last cell, we can determine if the path is $valid$ when:

$$
\begin{aligned}
\boxed{x=0}
\end{aligned}
$$

> We memoize the result of each $(row,col,bal)$ state, so the same state is not solved repeatedly.

---

**Approach 2 : Iterative DP**

Here, we take a different approach:
- Instead of following individual paths, we record all possible $balance$ values that can reach each cell.

- Let $dp[i][j]$ be the $hash~set$ of $balance$ values that can reach $(i,j)$.

For every $balance$ values, we $propagate$ it to the cell below and the cell to the right.

{:align=center}

A $negative$ balance is discarded.

> We pad the matrix to avoid out-of-bounds, and use $(m,n-1)$ as the $\text{EXIT}$ cell.

At the $\text{EXIT}$ cell, the path is valid if its $hash~set$ of reachable balances contains $0$.

**Time Complexity:** $O(mn(m+n))$
**Space Complexity:** $O(mn(m+n))$

---

**Space Optimization**

$\textbf{Note:}$ The space can be optimized to a $single$ row because each state $dp[i][j]$ only depends on:

$$
\begin{aligned}
dp[i-1][j]
\quad\text{and}\quad
dp[i][j-1]
\end{aligned}
$$

Thus, we only need the $previous~row$ and the $current~row$ instead of the entire $2D$ DP table.

---

Furthermore, we can represent each $hash~set$ of reachable balances as a sequence of bits, where bit $x$ indicates whether balance $x$ is reachable.

* Combine the balances from the top and left:

$$
\begin{aligned}
reachable = top \;|\; left
\end{aligned}
$$

* Shift left for $“(”$, and shift right for $“)”$:

$$
\begin{aligned}
dp[j+1]=
\begin{cases}
(dp[j+1]\;|\;dp[j]) \ll 1, & A[i][j]=“(” \\\\
(dp[j+1]\;|\;dp[j]) \gg 1, & A[i][j]=“)”
\end{cases}
\end{aligned}
$$

This allows the entire set transition to be performed in $single~operation$ instead of updating each balance $individually$.

---

**Time Complexity:** $O(mn(m+n))$
**Space Complexity:** $O(n(m+n))$

_Explanation source: [original post](https://leetcode.com/problems/check-if-there-is-a-valid-parentheses-string-path/solutions/8545631/)_

```python
class Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2:

    def hasValidPath(self, A: list[list[str]]) -> bool:

        m, n = len(A), len(A[0])


        if ~(m + n) & 1 or A[0][0] == ")" or A[-1][-1] == "(":

            return False


        @cache

        def dfs(i, j, x):

            x += 1 - ((ord(A[i][j]) & 1) << 1)


            if x < 0 or x > (m + n - 1) - (i + j):

                return False


            if i == m - 1 and j == n - 1:

                return x == 0


            return (i < m - 1 and dfs(i + 1, j, x)) or \

                   (j < n - 1 and dfs(i, j + 1, x))


        return dfs(0, 0, 0)
```

### 🐍 Python 3: God is Great 478 — [`Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach3.py`](./Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach3.py)

#### 📝 Explanation

**Intuition**

When I first looked at this problem, my instinct was to generate every possible path and check whether the resulting string forms a valid parentheses sequence. But that quickly becomes expensive because the number of paths grows exponentially.

Then comes the key observation:

For a valid parentheses string, we don't actually care about the entire sequence built so far. We only care about the **current balance**.

- `(` increases the balance by 1.
- `)` decreases the balance by 1.

If the balance ever becomes negative, it means we've seen more closing brackets than opening brackets, so that path can never become valid.

So instead of storing the whole string, we simply track:

and use DFS + Memoization to avoid solving the same state multiple times.

---

**Approach**

1. Start DFS from the top-left cell with balance = 0.
2. Update the balance based on the current character.
3. If balance becomes negative, immediately return `False`.
4. If we reach the bottom-right cell:
   - Return `True` only if balance is exactly `0`.
5. Otherwise:
   - Move Down
   - Move Right
6. Cache the result of each state `(row, col, balance)` using `lru_cache`.

This prevents repeated work and makes the solution efficient enough to pass all test cases.

---

**Complexity Analysis**

Let:

- `m` = number of rows
- `n` = number of columns

Each unique state is represented by:

where:

- `row` has `m` possibilities
- `col` has `n` possibilities
- `balance` can range from `0` to roughly `m + n`

Therefore, the total number of states is:

**Time Complexity**

Each state is computed only once because of memoization.

**Space Complexity**

Used by:
- Memoization cache
- Recursion stack

---

**Key Insight**

The breakthrough is realizing that we never need to store the entire parentheses string.

We only need the **current balance**.

Balance < 0 → Path is invalid immediately

Balance = 0 at the destination → Valid path found

This small observation transforms an exponential path-generation problem into a manageable DFS + Memoization solution.

Think of the balance as a running score:

- Every `(` gives you +1 point
- Every `)` takes away 1 point

You are never allowed to go below 0, and you must finish with exactly 0 points at the destination.

That's the entire problem in one line. 🚀

_Explanation source: [original post](https://leetcode.com/problems/check-if-there-is-a-valid-parentheses-string-path/solutions/8545872/)_

```python
class Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach3:
    def hasValidPath(self, grid: List[List[str]]) -> bool:
        m, n = len(grid), len(grid[0])

        @lru_cache(None)
        def dfs(row, col, balance):

            if row >= m or col >= n:
                return False

            balance += 1 if grid[row][col] == '(' else -1

            if balance < 0:
                return False

            if row == m - 1 and col == n - 1:
                return balance == 0

            return (
                dfs(row + 1, col, balance) or
                dfs(row, col + 1, balance)
            )

        return dfs(0, 0, 0)
```
