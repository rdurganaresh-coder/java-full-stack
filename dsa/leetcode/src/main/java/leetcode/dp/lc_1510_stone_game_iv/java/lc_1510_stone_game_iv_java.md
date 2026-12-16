<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1510 — Stone Game IV

### *Dynamic Programming · Math, Dynamic Programming, Minimax, Game Theory, Nim Game, Sprague–Grundy Theorem, Zero-Sum Game*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1510** | 🔴 Hard | Math, Dynamic Programming, Minimax, Game Theory, Nim Game, Sprague–Grundy Theorem, Zero-Sum Game | [`Solution1510_StoneGameIv_Approach1.java`](./Solution1510_StoneGameIv_Approach1.java) · [`Solution1510_StoneGameIv_Approach2.java`](./Solution1510_StoneGameIv_Approach2.java) · [`Solution1510_StoneGameIv_Approach3.java`](./Solution1510_StoneGameIv_Approach3.java) | [Open Problem](https://leetcode.com/problems/stone-game-iv/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: beats 100% | dynamic programming | all languages available | you won't regret babygirl! — [`Solution1510_StoneGameIv_Approach1.java`](./Solution1510_StoneGameIv_Approach1.java)

#### 📝 Explanation

This is a **Dynamic Programming + Game Theory** problem.

At first glance, the problem looks like we simply need to check whether `n` is a perfect square. But that is not enough.

The important part is that **both players play optimally**.

So instead of asking:

> Can I make a move?

we need to ask:

> Can I make a move that puts my opponent into a losing position?

That is the main idea behind this solution.

---

**1. Understanding the Game**

We start with `n` stones.

On each turn, a player can remove:

stones, as long as the chosen square is not greater than the number of remaining stones.

The player who **cannot make a move loses**.

For example:

The first player can remove:

So the first player wins.

---

For:

The only possible move is to remove `1`.

That leaves:

Now the opponent has one stone and can remove it.

Therefore, the first player loses.

So:

This immediately tells us that we need to keep track of whether each position is winning or losing.

---

**2. The Most Important DP Idea**

We define:

as:

> `true` if the player whose turn it is can force a win when there are `i` stones remaining.

And:

means:

> The current player is guaranteed to lose if both players play optimally.

This gives us two types of states:

---

**3. The Most Important Game Theory Rule**

Suppose we are currently at position `i`.

We can remove some square number:

and move to:

if we think about the game **forward**.

Now comes the key observation:

**If we start from a losing position...**

Suppose:

That means the player at `i` is going to lose.

If another player can make a move that takes the game from `i` to some position `i + j²`, then that next position is winning for the player who made the move.

Therefore:

This is exactly what the code is doing.

---

**4. Why `dp[0]` Is False**

We start with:

Java initializes every value to:

So initially:

This is correct.

Why?

Because with `0` stones remaining, there is no move available.

Therefore, the player whose turn it is loses.

So:

is our base case.

---

**5. Building Winning States**

Now look at this part:

We iterate through every position.

If:

then:

which means `i` is a losing position.

From this losing position, every valid square move leads to a position that is winning for the previous player.

So we mark:

---

**6. Let's Understand This With a Small Example**

Take:

Initially:

Position `0` is losing.

From `0`, we can move by:

So:

Now we have:

---

**Position 2**

`dp[2]` is still false.

So `2` is a losing position.

From `2`, we can remove:

and reach:

Therefore:

---

**Position 5**

Depending on the states already discovered, a losing position can generate additional winning positions.

The important pattern is:

This is exactly the transition used by the solution.

---

**7. Why This Works**

The logic can be summarized with one simple rule:

**A position is winning if the player can move to a losing position.**

And equivalently:

**A position is losing if every possible move leads to a winning position.**

This is the standard principle behind many two-player DP/game problems.

For example:

If the next position is losing for the opponent:

Therefore, my current position is winning.

---

**8. Why This Code Uses Forward DP**

Most people are more familiar with writing the transition like this:

That is the traditional backward formulation.

Your solution does the opposite.

Instead of asking:

> Can I reach a losing position?

it starts from every known losing position and says:

> Every position reachable from here is winning.

So this:

is simply a **forward version of the same DP idea**.

That distinction is important because otherwise the assignment:

can look strange at first.

---

**9. Complete Code**

---

**10. Let's Understand the Important Loop**

This:

tries every possible square:

until the square would take us beyond `n`.

For example, if:

we can try:

but:

is greater than `15`, so we stop.

---

**11. Why Do We Return `true` When `dp[n]` Becomes True?**

Look at:

If `dp[n]` becomes true, it means that `n` is reachable from a losing position through a valid square move.

In other words:

Therefore, the player making that move can force a win.

So we can immediately return:

---

**12. A More Traditional Example**

Let's consider:

Initially:

From `0`:

Therefore:

Now:

There is no losing position that can reach `2`.

So the answer is:

Which is correct.

---

**13. Another Example: n = 4**

Initially:

From `0`:

Therefore:

Since:

we can immediately return:

And that makes sense because the first player can simply remove:

stones and win immediately.

---

**14. Why We Don't Need to Simulate Both Players**

A common beginner mistake is to think:

> I need to simulate every possible move of Player 1 and then every possible move of Player 2.

That becomes extremely expensive.

Instead, DP compresses the entire game into one piece of information:

Once we know whether a state is winning or losing, we don't need to simulate the entire future game again.

That is the power of dynamic programming here.

---

**15. Important Insight About Perfect Squares**

The available moves are:

These are all perfect squares.

The inner loop generates them naturally:

So:

No separate list of squares is required.

---

**16. Edge Cases**

**Case 1: `n = 1`**

The first player wins.

---

**Case 2: `n = 2`**

Only possible move:

The opponent then takes the final stone.

---

**Case 3: `n = 4`**

The first player can take:

and win immediately.

---

**Case 4: Larger values**

The algorithm doesn't need to manually analyze every game.

It builds the winning/losing states using DP.

---

**17. Time Complexity**

There are `n + 1` DP states.

For each losing state, we try possible square numbers:

The number of possible squares up to `n` is approximately:

Therefore, the worst-case time complexity is:

---

**18. Space Complexity**

We create:

which requires `n + 1` boolean values.

Therefore:

---

**19. Why This Solution Is Good**

The strength of this solution isn't that the code is long. In fact, the code is quite short.

The important part is the **state definition and transition**:

and:

Once those two ideas are understood, the implementation becomes straightforward.

---

**20. The One Thing to Remember**

If you forget everything else, remember this:

That is the fundamental idea behind **Stone Game IV**.

_Explanation source: [original post](https://leetcode.com/problems/stone-game-iv/solutions/8451674/)_

```java
import java.util.*;

public class Solution1510_StoneGameIv_Approach1 {
    public boolean winnerSquareGame(int n) {

        boolean[] dp = new boolean[n + 1];

        for (int i = 0; i <= n; i++) {

            // If i is a losing position,
            // every valid square move from i
            // creates a winning position.
            if (!dp[i]) {

                for (int j = 1; i + j * j <= n; j++) {
                    dp[i + j * j] = true;
                }

                // Once n becomes reachable from a losing position,
                // the first player can force a win.
                if (dp[n]) {
                    return true;
                }
            }
        }

        return false;
    }
}
```

### 💡 Approach 2: 😼 Game Theory DP; Step by Step from Brute Force; Minimax, DFS Memo, Tabulation; — [`Solution1510_StoneGameIv_Approach2.java`](./Solution1510_StoneGameIv_Approach2.java)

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

```java
import java.util.*;

public class Solution1510_StoneGameIv_Approach2 {
    public boolean winnerSquareGame(int n) {
        // Intuition: plain recursive minimax, Alice maximizes, Bob minimizes, no caching
        return game(n, true);
    }

    private boolean game(int n, boolean isAlice) {
        if (n == 0) return !isAlice;
        for (int i = 1; i * i <= n; i++) {
            if (isAlice) {
                if (game(n - i * i, false)) return true;
            } else {
                if (!game(n - i * i, true)) return false;
            }
        }
        return !isAlice;
    }
}
```

### 💡 Approach 3: 26ms | Beats 86.89% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1510_StoneGameIv_Approach3.java`](./Solution1510_StoneGameIv_Approach3.java)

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

```java
import java.util.*;

public class Solution1510_StoneGameIv_Approach3 {
    public boolean winnerSquareGame(int n) {
        boolean[] dp = new boolean[n + 1];

        dp[0] = false;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j * j <= i; j++) {
                if (!dp[i - j * j]) {
                    dp[i] = true;

                    break;
                }
            }
        }

        return dp[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1510_StoneGameIv_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1510_stone_game_iv/java/Solution1510_StoneGameIv_Approach1Test.java)
- [`Solution1510_StoneGameIv_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1510_stone_game_iv/java/Solution1510_StoneGameIv_Approach2Test.java)
- [`Solution1510_StoneGameIv_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1510_stone_game_iv/java/Solution1510_StoneGameIv_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
