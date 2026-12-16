<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1406 — Stone Game III

### *Dynamic Programming · Array, Math, Dynamic Programming, Minimax, Game Theory, Zero-Sum Game*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1406** | 🔴 Hard | Array, Math, Dynamic Programming, Minimax, Game Theory, Zero-Sum Game | [`Solution1406_StoneGameIii_Approach1.java`](./Solution1406_StoneGameIii_Approach1.java) · [`Solution1406_StoneGameIii_Approach2.java`](./Solution1406_StoneGameIii_Approach2.java) · [`Solution1406_StoneGameIii_Approach3.java`](./Solution1406_StoneGameIii_Approach3.java) | [Open Problem](https://leetcode.com/problems/stone-game-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob continue their games with piles of stones. There are several stones **arranged in a row** , and each stone has an associated value which is an integer given in the array `stoneValue`.

Alice and Bob take turns, with Alice starting first. On each player's turn, that player can take `1`, `2`, or `3` stones from the **first** remaining stones in the row.

The score of each player is the sum of the values of the stones taken. The score of each player is `0` initially.

The objective of the game is to end with the highest score, and the winner is the player with the highest score and there could be a tie. The game continues until all the stones have been taken.

Assume Alice and Bob **play optimally**.

Return `"Alice"`_if Alice will win,_`"Bob"`_if Bob will win, or_`"Tie"`_if they will end the game with the same score_.

**Example 1:**
    
    
    **Input:** stoneValue = [1,2,3,7]
    **Output:** "Bob"
    **Explanation:** Alice will always lose. Her best move will be to take three piles and the score become 6. Now the score of Bob is 7 and Bob wins.
    

**Example 2:**
    
    
    **Input:** stoneValue = [1,2,3,-9]
    **Output:** "Alice"
    **Explanation:** Alice must choose all the three piles at the first move to win and leave Bob with negative score.
    If Alice chooses one pile her score will be 1 and the next move Bob's score becomes 5. In the next move, Alice will take the pile with value = -9 and lose.
    If Alice chooses two piles her score will be 3 and the next move Bob's score becomes 3. In the next move, Alice will take the pile with value = -9 and also lose.
    Remember that both play optimally so here Alice will choose the scenario that makes her win.
    

**Example 3:**
    
    
    **Input:** stoneValue = [1,2,3,6]
    **Output:** "Tie"
    **Explanation:** Alice cannot win this game. She can end the game in a draw if she decided to choose all the first three piles, otherwise she will lose.
    

**Constraints:**

  * `1 <= stoneValue.length <= 5 * 10^4`
  * `-1000 <= stoneValue[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Full Explanation | Top-Down → Bottom-Up DP | O(1) Space || Beats 100% — [`Solution1406_StoneGameIii_Approach1.java`](./Solution1406_StoneGameIii_Approach1.java)

#### 📝 Explanation

**Intuition**

Similar to <a href="https://leetcode.com/problems/predict-the-winner/solutions/8433447/solution-by-la_castille-ia0j">486. Predict the Winner</a>. this is a $zero$-$sum~game$.

- Instead of computing the final scores of $Alice$ and $Bob$ separately, we solve the game from the perspective of the $current$ player.
- Every point $gained$ by the current player is effectively a point $lost$ by the opponent.

Therefore, we only need to track the $maximum~score$ difference that the current player can achieve over the other player.

---
**Approach 1: Recursion | Memoization**

---

Let's define a recursive function $maxDiff(i)$, where $i$ is the first remaining stone.

This function returns the $maximum~score$ difference that the $current$ player can achieve over the other player using the $suffix$

$$
\begin{aligned}
A[i\dots n-1].
\end{aligned}
$$

- At each step, we $simulate$ the current player taking the first $1$, $2$, or $3$ stones.
- We then $recursively$ evaluate the other player's optimal move on the remaining suffix.
- By considering all three choices, we return the $maximum~score$ difference that the current player can guarantee.

<div align=center>

{: align = center}

</div>

> Since both players play $optimally$, each player always chooses the move that maximizes their own score difference over the opponent.

---

Initially, it is $Alice$'s turn on the suffix:

$$
\begin{aligned}
A[i\dots n-1].
\end{aligned}
$$

The $maximum$ score difference is denoted by:

$$
\begin{aligned}
maxDiff(i).
\end{aligned}
$$

Alice has $three$ choices.

---

Suppose Alice takes the first stone.

- Alice immediately gains $A[i]$.
- The remaining suffix is then played by Bob, where $maxDiff(i+1)$ represents the maximum score difference that Bob can achieve over Alice.

---
However, $maxDiff(i+1)$ is computed from Bob's perspective.

Therefore, every point of $advantage$ for Bob is an equal $disadvantage$ for Alice.

Consequently, Bob's future advantage must be $subtracted$ from Alice's immediate gain.

{: align = center}

Thus, if Alice takes one stone, the resulting score difference is

$$
\begin{aligned}
A[i]-maxDiff(i+1).
\end{aligned}
$$

Likewise,

- taking $two$ stones gives

$$
\begin{aligned}
A[i]+A[i+1]-maxDiff(i+2),
\end{aligned}
$$

- taking $three$ stones gives

$$
\begin{aligned}
A[i]+A[i+1]+A[i+2]-maxDiff(i+3).
\end{aligned}
$$

---

Since Alice plays $optimally$, she chooses the $largest$ of the three values:

$$
\begin{aligned}
maxDiff(i)
=
\max\Big(
&A[i]-maxDiff(i+1),\\
&A[i]+A[i+1]-maxDiff(i+2),\\
&A[i]+A[i+1]+A[i+2]-maxDiff(i+3)
\Big).
\end{aligned}
$$

The $recursion$ continues until no stones remain.

Hence, the $base~case$ is:

$$
\begin{aligned}
maxDiff(n)=0.
\end{aligned}
$$

---

Finally,

- if $maxDiff(0)>0$, Alice wins,
- if $maxDiff(0)<0$, Bob wins,
- otherwise, the game ends in a $Tie$.

>To avoid recomputing the same $subproblem$, we cache the result of every state $maxDiff(i)$ after it is computed.

---

**Time Complexity:** $O(n)$
**Space Complexity:** $O(n)$

---
**Approach 2: Bottom-Up DP | Space Optimized**

In the recursive approach, each state $maxDiff(i)$ represents the maximum score difference that the $current$ player can achieve over the opponent using the suffix

$$
\begin{aligned}
A[i\dots n-1].
\end{aligned}
$$

To compute a larger suffix, we only need the answers of its $next~three$ suffixes:

If the $current~player$ takes:
- $1$ stone, we need $maxDiff(i+1)$.
- $2$ stones, we need $maxDiff(i+2)$.
- $3$ stones, we need $maxDiff(i+3)$.

---

Since every $state$ depends only on later suffixes, we can $reverse$ the process:

- Instead of starting from the first stone and breaking the problem down $recursively$,
- We start from the $empty$ suffix and build up to the $full$ array.

<div align=center>

Suppose we $find$ $dp[1]$:

$\therefore dp[1] = 14$

</div>

---
The $DP$ state keeps the relation:

$$
\begin{aligned}
dp[i]=maxDiff(i).
\end{aligned}
$$

Therefore, the $recurrence$ remains:

$$
\begin{aligned}
dp[i]
=
\max\Big(
&A[i]-dp[i+1],\\
&A[i]+A[i+1]-dp[i+2],\\
&A[i]+A[i+1]+A[i+2]-dp[i+3]
\Big).
\end{aligned}
$$

> The base case is when there are no stones remaining.

$$
\begin{aligned}
dp[n]=0.
\end{aligned}
$$

---

Notice that $every~state$ depends only on the $next~three$ states:

$$
\begin{aligned}
dp[i+1],\qquad
dp[i+2],\qquad
dp[i+3].
\end{aligned}
$$

Therefore, instead of storing all $n+1$ states, we only need to keep the $current$ state and the next $three$ states.

We can compress the $DP$ into a circular array of size $4$, where each state is stored at

$$
\begin{aligned}
dp[i\bmod4].
\end{aligned}
$$

When computing $dp[i\bmod4]$, we read

$$
\begin{aligned}
dp[(i+1)\operatorname{mod}4],\quad
dp[(i+2)\operatorname{mod}4],\quad
dp[(i+3)\operatorname{mod}4].
\end{aligned}
$$

---
Since these $4$ indices are always $distinct$, overwriting $dp[i\bmod4]$ never $destroys$ a value that is still needed.

> Note that: $(x~\&~3)$ is equivalent to $(x~\text{mod}~4)$.

Finally, we declare the $winner$ the same as $Approach~1.$

---

**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/stone-game-iii/solutions/8437608/)_

```java
import java.util.*;

public class Solution1406_StoneGameIii_Approach1 {
    static final String[] s = { "Bob", "Tie", "Alice" };

    public String stoneGameIII(int[] A) {
        int n = A.length;
        int[] dp = { 0, 0, 0, 0 };

        for (int i = n - 1; i >= 0; i--) {
            dp[i & 3] = Integer.MIN_VALUE;
            int sum = 0;

            for (int j = 1; j <= 3 && i + j <= n; j++) {
                sum += A[i + j - 1];
                dp[i & 3] = Math.max(dp[i & 3], sum - dp[(i + j) & 3]);
            }
        }

        return s[Integer.signum(dp[0]) + 1];
    }
}
```

### 💡 Approach 2: 0ms | Beats 100% | Simple O(n) DP — No 2D Table Needed! — [`Solution1406_StoneGameIii_Approach2.java`](./Solution1406_StoneGameIii_Approach2.java)

#### 📝 Explanation

This is a **one-directional variant** of the score-difference DP used in 877 and 1140 — but instead of picking from either end, players can only take from the **front**, and they can take **1, 2, or 3 stones** at once.

Define `dp[i]` as the **maximum score difference** (current player minus opponent) the current player can achieve using only `stoneValue[i:]`.

At index `i`, the current player has 3 choices — take 1, 2, or 3 stones — and after that, it becomes the opponent's turn on the remaining suffix:

Final answer based on `dp[0]`:
- `dp[0] > 0` → Alice wins
- `dp[0] < 0` → Bob wins
- `dp[0] == 0` → Tie

---

**🪜 Approach**

1. Let `n = len(stoneValue)`.
2. Build `dp` array of size `n + 1`, with `dp[n] = 0` (no stones left, no difference).
3. Fill `dp` **from right to left** (since `dp[i]` depends on `dp[i+1], dp[i+2], dp[i+3]`).
4. At each `i`, try taking 1, 2, or 3 stones (bounded by array length), accumulate the running sum, and subtract `dp[i+k]`.
5. Take the max of the 3 options as `dp[i]`.
6. Compare `dp[0]` to 0 to decide the winner.

---

**⏱️ Complexity**

- **Time Complexity:** `O(n)` — each `dp[i]` computed in `O(1)` (at most 3 choices).
- **Space Complexity:** `O(n)` for the DP array.

---

**✅ Java Solution**

---

**✅ Python Solution**

---

**🔍 Dry Run**

**Example:** `stoneValue = [1, 2, 3, 7]`, `n = 4`

- `dp[4] = 0`
- `i = 3`: only k=1 possible → `7 - dp[4] = 7` → `dp[3] = 7`
- `i = 2`:
  - k=1: `3 - dp[3] = 3 - 7 = -4`
  - k=2: `3+7 - dp[4] = 10 - 0 = 10`
  - `dp[2] = max(-4, 10) = 10`
- `i = 1`:
  - k=1: `2 - dp[2] = 2 - 10 = -8`
  - k=2: `2+3 - dp[3] = 5 - 7 = -2`
  - k=3: `2+3+7 - dp[4] = 12 - 0 = 12`
  - `dp[1] = max(-8, -2, 12) = 12`
- `i = 0`:
  - k=1: `1 - dp[1] = 1 - 12 = -11`
  - k=2: `1+2 - dp[2] = 3 - 10 = -7`
  - k=3: `1+2+3 - dp[3] = 6 - 7 = -1`
  - `dp[0] = max(-11, -7, -1) = -1`

Final: `dp[0] = -1 < 0` → **"Bob"** ✅ matches expected output.

---

**💡 Key Difference from 877 / 1140 / 1406**

| | 877 / 486 | 1140 | 1406 (this problem) |
|---|---|---|---|
| Take from | Either end | Only front | Only front |
| Stones per turn | 1 | 1 to `2M` (dynamic) | 1, 2, or 3 (fixed) |
| DP dimension | 2D interval `dp[i][j]` | 2D `dp[i][M]` | 1D suffix `dp[i]` |
| Values | Non-negative | Positive | Can be negative |
| Complexity | O(n²) | O(n³) worst case | O(n) |

Because taking is restricted to the front with a *fixed* range (1–3), the state collapses to a simple 1D suffix — no extra dimension like `M` is needed, which is what keeps this at `O(n)` despite being rated Hard.

---

**🔗 Related Solutions in This Series**

- [Stone Game (877) — Very Simple Mathematical Solution, O(1) Time](https://leetcode.com/problems/stone-game/solutions/8435809/very-simple-mathematical-solution-o1-tim-3mj5)
- [Stone Game II (1140) — 0ms, Beats 100%, Clean Top-Down DP](https://leetcode.com/problems/stone-game-ii/solutions/8437691/0ms-beats-100-clean-top-down-dp-with-mem-abda)

---

**Closing / Upvote line**

_Explanation source: [original post](https://leetcode.com/problems/stone-game-iii/solutions/8437697/)_

```java
import java.util.*;

public class Solution1406_StoneGameIii_Approach2 {
    public String stoneGameIII(int[] stoneValue) {
        int n = stoneValue.length;
        int[] dp = new int[n + 1];
        
        for (int i = n - 1; i >= 0; i--) {
            int best = Integer.MIN_VALUE;
            int runningSum = 0;
            for (int k = 1; k <= 3; k++) {
                if (i + k > n) break;
                runningSum += stoneValue[i + k - 1];
                best = Math.max(best, runningSum - dp[i + k]);
            }
            dp[i] = best;
        }
        
        if (dp[0] > 0) return "Alice";
        else if (dp[0] < 0) return "Bob";
        else return "Tie";
    }
}
```

### 💡 Approach 3: 12ms | Beats 86.94% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1406_StoneGameIii_Approach3.java`](./Solution1406_StoneGameIii_Approach3.java)

#### 📝 Explanation

---

**Approach**

I created a DP array where `dp[i]` represents the maximum score difference the current player can achieve starting from index `i`.

I filled this array from right to left because every state depends on future positions.

For every index:

* I tried taking 1 stone.
* I tried taking 2 stones.
* I tried taking 3 stones.

While trying each option, I kept adding the stone values.

If I take some stones now, the opponent will start from the next position. Since `dp[next]` already represents the opponent's best possible score difference, my final difference becomes:

`currentSum - dp[next]`

I selected the maximum among all three choices.

Finally:

* `dp[0] > 0` → Alice wins.
* `dp[0] < 0` → Bob wins.
* `dp[0] == 0` → Tie.

---

_Explanation source: [original post](https://leetcode.com/problems/stone-game-iii/solutions/8437757/)_

```java
import java.util.*;

public class Solution1406_StoneGameIii_Approach3 {
    public String stoneGameIII(int[] stoneValue) {

        int n = stoneValue.length;

        int[] dp = new int[n + 1];

        for (int i = n - 1; i >= 0; i--) {

            dp[i] = Integer.MIN_VALUE;
            int sum = 0;

            for (int j = i; j < Math.min(n, i + 3); j++) {

                sum += stoneValue[j];

                dp[i] = Math.max(dp[i], sum - dp[j + 1]);
            }
        }

        if (dp[0] > 0) return "Alice";
        if (dp[0] < 0) return "Bob";
        return "Tie";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1406_StoneGameIii_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1406_stone_game_iii/java/Solution1406_StoneGameIii_Approach1Test.java)
- [`Solution1406_StoneGameIii_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1406_stone_game_iii/java/Solution1406_StoneGameIii_Approach2Test.java)
- [`Solution1406_StoneGameIii_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1406_stone_game_iii/java/Solution1406_StoneGameIii_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
