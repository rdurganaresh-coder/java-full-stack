[← Back to Dynamic Programming](../../README.md)

# 🧩 #1510 — Stone Game IV (Python)

## 📖 Problem Statement

Alice and Bob take turns playing a game, with Alice starting first.

Initially, there are `n` stones in a pile. On each player's turn, that player makes a _move_ consisting of removing **any** non-zero **square number** of stones in the pile.

Also, if a player cannot make a move, he/she loses the game.

Given a positive integer `n`, return `true` if and only if Alice wins the game otherwise return `false`, assuming both players play optimally.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** true
    **Explanation:** Alice can remove 1 stone winning the game because Bob doesn't have any moves.

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** false
    **Explanation:** Alice can only remove 1 stone, after that Bob removes the last one winning the game (2 -> 1 -> 0).
    

**Example 3:**
    
    
    **Input:** n = 4
    **Output:** true
    **Explanation:** n is already a perfect square, Alice can win with one move, removing 4 stones (4 -> 0).
    

**Constraints:**

  * `1 <= n <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1510_StoneGameIv_Approach1_test.py`](../../../../../../test/python/dp/lc_1510_stone_game_iv/Solution1510_StoneGameIv_Approach1_test.py) · [`Solution1510_StoneGameIv_Approach2_test.py`](../../../../../../test/python/dp/lc_1510_stone_game_iv/Solution1510_StoneGameIv_Approach2_test.py) · [`Solution1510_StoneGameIv_Approach3_test.py`](../../../../../../test/python/dp/lc_1510_stone_game_iv/Solution1510_StoneGameIv_Approach3_test.py)

### 🐍 Python 1: Recursion → Tabulation | Global Precomputation | 0 ms | Beats 100% — [`Solution1510_StoneGameIv_Approach1.py`](./Solution1510_StoneGameIv_Approach1.py)

#### 📝 Explanation

**Intuition**

Since both players play optimally, $\underline{\text{Zermelo's~theorem}}$ guarantees that every state is either $winning$ or $losing$ for the $current~player$.

- The current player $wins$ if at least a $single~move$ leaves the opponent in a $losing$ position.

---

Alice is the $starting~player$, beginning the game with $n$ stones.

She can remove any $square~number$ of stones:

$$
\begin{aligned}
1,\ 4,\ 9,\ 16,\ \dots
\end{aligned}
$$

---

> To simulate the game, we can think of it recursively:

After Alice removes either $1$, or $4$, or $9\dots$ stones, the game moves to a $smaller~number$ of remaining stones:

* $\textbf{Case 1:}$ If any of the choices $recursively$ leaves Bob in a $losing$ position, Alice can select this move and $win$.

{:align = center}

---
* $\textbf{Case 2:}$ Otherwise, if $every$ possible  choice $recursively$ leaves Bob in a $winning$ position, Alice is guaranteed to $lose$.

{:align = center}

>Some states may be reached $recursively$ multiple times.
We $cache$ each computed state so that once its result is known, we can reuse it instead of recomputing it.
---

---

> The recursion is easy to understand, but DP tabulation is a lot more straightforward:

Since every state is determined only by the states reached after removing a square number, we can simply compute the $states$ from left to right.

We mark every state as $winning$, if $at~least~one$ reachable state is $losing$:

$$
\begin{aligned}
dp[i]=true
\quad\text{IF~~}\quad
dp[i-1^2]=false,\\
\text{or~~}dp[i-2^2]=false,\\

\dots~~~~~\\
\text{or~~}dp[i-j^2]=false
~\end{aligned}
$$

>where: $j\le \sqrt{i}$.

Otherwise, the state is $losing$, $dp[i]=false$.

---
For example, we want to find the solution for $n=9$:

When we reach $dp[9]$:
- The state $dp[5]$ is already known to be losing.
- Therefore, $dp[9]$ is $winning$, and the answer for $n=9$ is $true$.

---

**Global DP**

Since each test case only depends on the value of $n$, all test cases can share the same $dp$ array.

Therefore, we can $precompute$ the $dp$ array once up to the $maximum~constraint$ and reuse it for every test case.

> We use $forward~dp$ to propagate $winning$ states from each $losing$ state, avoiding the extra branching needed to check every previous state.

**Time Complexity:** $O(10^5\times317)\longrightarrow O(1)$ look up
**Space Complexity:** $O(10^5)$

---

_Explanation source: [original post](https://leetcode.com/problems/stone-game-iv/solutions/8451687/)_

```python
class Solution1510_StoneGameIv_Approach1:
    def winnerSquareGame(self, n: int) -> bool:
        @cache
        def dfs(i):
            if i == 0: return False

            for j in range(1, isqrt(i) + 1):
                if not dfs(i - j ** 2): return True

            return False

        return dfs(n)
```

### 🐍 Python 2: 😼 Game Theory DP; Step by Step from Brute Force; Minimax, DFS Memo, Tabulation; — [`Solution1510_StoneGameIv_Approach2.py`](./Solution1510_StoneGameIv_Approach2.py)

#### 📝 Explanation

**Contents**

- [Problem Rehearsal](#problem-rehearsal)
    - [Idea 1](#idea-1)
- [#1 Brute Force](#1-brute-force)
    - [Idea 2](#idea-2)
- [#2 DFS Memoization](#2-dfs-memoization)
    - [Idea 3](#idea-3)
- [#3 Optimized DFS + Memoization (Top-Down)](#3-optimized-dfs--memoization-top-down)
    - [Idea 4](#idea-4)
- [#4 DP Tabulation (Bottom-Up)](#4-dp-tabulation-bottom-up)
    - [Idea 5](#idea-5)
- [#5 Push-Based Solution](#5-push-based-solution)

Keywords: Game Theory, Impartial Games, Memoization, Dynamic Programming, Minimax, Recursion, Beginner Friendly
Algorithms: DFS, Top-Down DP, Bottom-Up DP, Minimax
Languages: Java | Python | JavaScript | C++

**Problem Rehearsal**

Both Alice and Bob can remove the exact same set of moves from a pile of `n` stones: any perfect square `k*k <= n`. The only thing that changes from turn to turn is how many stones remain, not who happens to be moving. Games where both players share an identical move set at every position are called impartial games.

**Idea 1**

Since the available moves only depend on `n`, define a single function:

$$
canWin(n) = \begin{cases} false & n = 0 \\ \exists\, k \ge 1,\ k^2 \le n : canWin(n - k^2) = false & n > 0 \end{cases}
$$

`canWin(n)` answers: can the player about to move, facing a pile of `n` stones, force a win. It does not matter if that player is named Alice or Bob, only `n` matters. Alice wins the overall game exactly when `canWin(n)` is true, since she moves first.

A short dry run confirms this against the given examples:

`n = 1`: remove 1, opponent faces 0, loses. `n = 2`: only move is to 1, which is a win for the opponent, so 2 is a loss. `n = 4`: remove 4 directly, opponent faces 0.

For `n` up to $10^5$, there are at most 316 perfect squares to check per state, since $316^2 = 99856$ and $317^2 = 100489$.

**1 Brute Force**

Recurse directly on the two-player structure, no caching. Every call re-explores the full subtree beneath it.

- **Time Complexity:** Exponential, subproblems overlap and are recomputed on every path that reaches them.
- **Space Complexity:** $O(n)$ recursion stack.

**Idea 2**

`game(n, isAlice)` is called with the same arguments many times across different branches. For example `game(3, false)` is reached both from `game(4, true)` removing 1 stone, and from `game(7, true)` removing 4 stones, and both calls redo the same work from scratch.

There are only `n+1` possible values of `n` and 2 possible values of `isAlice`, so caching every computed result in a `memo[n][isAlice]` table bounds the distinct subproblems to $O(n)$, each solved once.

**2 DFS Memoization**

- **Time Complexity:** $O(n\sqrt{n})$, up to $2(n+1)$ states, each solved once with up to $O(\sqrt{n})$ transitions.
- **Space Complexity:** $O(n)$ for the memo table, plus $O(n)$ recursion stack.

**Idea 3**

`game(n, isAlice)` and `canWin(n)` from the Problem Rehearsal are directly related:

$$
game(n, isAlice) = \begin{cases} canWin(n) & isAlice = true \\ \lnot\, canWin(n) & isAlice = false \end{cases}
$$

If it is Alice's turn, Alice wins the whole game exactly when the current mover wins. If it is Bob's turn, Alice wins exactly when the current mover, Bob, loses.

The `isAlice` dimension of the memo table never adds new information, it only flips the interpretation of the same underlying value. Dropping it collapses `memo[n][2]` into `memo[n]`, and removes the `isAlice` / `!isAlice` branching from the recursion entirely, since both branches of the original code compute the same thing: does any move exist to a losing state for the opponent.

**3 Optimized DFS + Memoization (Top-Down)**

- **Time Complexity:** $O(n\sqrt{n})$, $n+1$ states, each solved once with up to $O(\sqrt{n})$ transitions.
- **Space Complexity:** $O(n)$ for the memo array, plus $O(n)$ recursion stack.

**Idea 4**

Top-down recursion still pays call-stack overhead per call, and for `n` up to $10^5$ the recursion can go as deep as `n` itself, since the smallest square is 1 and a call can keep subtracting just 1 stone at a time.

`canWin(i)` only depends on smaller values `canWin(i - j*j)`. Filling an array from `i = 1` up to `n` in increasing order guarantees every dependency is already computed before it is needed, which removes recursion entirely.

**4 DP Tabulation (Bottom-Up)**

- **Time Complexity:** $O(n\sqrt{n})$, $n$ entries, each filled with up to $O(\sqrt{n})$ checks.
- **Space Complexity:** $O(n)$ for the `dp` array, no recursion stack.

**Idea 5**

**4 pulls: every index `i` scans forward through `j = 1, 2, ...` looking for a losing predecessor `i - j*j`. Winning states pay a variable-length scan, and losing states pay the full $O(\sqrt{i})$ scan since no early break is possible there.**

Flip the direction and push instead. Process `i` in increasing order, and whenever `i` is confirmed losing (`!dp[i]`), mark every reachable `i + j*j` as winning. Winning states now cost $O(1)$, just the `!dp[i]` check, only losing states pay for the forward marking. This is safe because `dp[i]` is fully decided by the time index `i` is reached: increasing order guarantees every predecessor that could mark it `true` has already run, and a `false` entry is never later overwritten by anything but a forward push.

A second gain comes for free: once `dp[n]` becomes `true`, the answer is already decided and the loop returns immediately, even while `i` is still far below `n`.

**5 Push-Based Solution**

- **Time Complexity:** $O(n\sqrt{n})$ worst case, but winning states cost $O(1)$ and only losing states pay the forward scan, giving a smaller constant factor than #4 in practice.
- **Space Complexity:** $O(n)$ for the `dp` array, no recursion stack.

**IF YOU'VE READ SO FAR PLEASE UPVOTE**

_Please I need a job_

_Explanation source: [original post](https://leetcode.com/problems/stone-game-iv/solutions/8451727/)_

```python
class Solution1510_StoneGameIv_Approach2:
    def winnerSquareGame(self, n):
        # Intuition: plain recursive minimax, Alice maximizes, Bob minimizes, no caching
        return self.game(n, True)

    def game(self, n, isAlice):
        if n == 0:
            return not isAlice
        i = 1
        while i * i <= n:
            if isAlice:
                if self.game(n - i * i, False):
                    return True
            else:
                if not self.game(n - i * i, True):
                    return False
            i += 1
        return not isAlice
```

### 🐍 Python 3: 26ms | Beats 86.89% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1510_StoneGameIv_Approach3.py`](./Solution1510_StoneGameIv_Approach3.py)

#### 📝 Explanation

---

**Approach**

I create a DP array of size `n + 1`.

I set:

`dp[0] = false`

because there are no valid moves when there are zero stones.

Then I process every number from `1` to `n`.

For each `i`, I try every perfect square:

`1, 4, 9, 16, ...`

as long as the square is not greater than `i`.

For every square `j * j`, I check:

`dp[i - j * j]`

If this value is `false`, it means after I remove `j * j` stones, my opponent is placed in a losing position.

Therefore, I can win from `i`, so I set:

`dp[i] = true`

and stop checking more squares for this `i`.

If every possible square leaves the opponent in a winning position, then `dp[i]` remains `false`.

Finally, I return `dp[n]`.

---

_Explanation source: [original post](https://leetcode.com/problems/stone-game-iv/solutions/8451913/)_

```python
class Solution1510_StoneGameIv_Approach3:
    def winnerSquareGame(self, n: int) -> bool:
        dp = [False] * (n + 1)

        dp[0] = False

        for i in range(1, n + 1):
            j = 1
            while j * j <= i:
                if not dp[i - j * j]:
                    dp[i] = True

                    break

                j += 1

        return dp[n]
```
