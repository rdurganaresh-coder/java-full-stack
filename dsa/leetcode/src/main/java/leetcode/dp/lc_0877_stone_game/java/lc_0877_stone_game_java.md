<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #877 — Stone Game

### *Dynamic Programming · Array, Math, Dynamic Programming, Minimax, Game Theory, Zero-Sum Game*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#877** | 🟡 Medium | Array, Math, Dynamic Programming, Minimax, Game Theory, Zero-Sum Game | [`Solution0877_StoneGame_Approach1.java`](./Solution0877_StoneGame_Approach1.java) · [`Solution0877_StoneGame_Approach2.java`](./Solution0877_StoneGame_Approach2.java) · [`Solution0877_StoneGame_Approach3.java`](./Solution0877_StoneGame_Approach3.java) | [Open Problem](https://leetcode.com/problems/stone-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob play a game with piles of stones. There are an **even** number of piles arranged in a row, and each pile has a **positive** integer number of stones `piles[i]`.

The objective of the game is to end with the most stones. The **total** number of stones across all the piles is **odd** , so there are no ties.

Alice and Bob take turns, with **Alice starting first**. Each turn, a player takes the entire pile of stones either from the **beginning** or from the **end** of the row. This continues until there are no more piles left, at which point the person with the **most stones wins**.

Assuming Alice and Bob play optimally, return `true` _if Alice wins the game, or_`false` _if Bob wins_.

**Example 1:**
    
    
    **Input:** piles = [5,3,4,5]
    **Output:** true
    **Explanation:** 
    Alice starts first, and can only take the first 5 or the last 5.
    Say she takes the first 5, so that the row becomes [3, 4, 5].
    If Bob takes 3, then the board is [4, 5], and Alice takes 5 to win with 10 points.
    If Bob takes the last 5, then the board is [3, 4], and Alice takes 4 to win with 9 points.
    This demonstrated that taking the first 5 was a winning move for Alice, so we return true.
    

**Example 2:**
    
    
    **Input:** piles = [3,7,2,3]
    **Output:** true
    

**Constraints:**

  * `2 <= piles.length <= 500`
  * `piles.length` is **even**.
  * `1 <= piles[i] <= 500`
  * `sum(piles[i])` is **odd**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0877_StoneGame_Approach1.java`](./Solution0877_StoneGame_Approach1.java)

```java
import java.util.*;

public class Solution0877_StoneGame_Approach1 {
    public boolean stoneGame(int[] piles) {
        int N = piles.length;

        // dp[i+1][j+1] = the value of the game [piles[i], ..., piles[j]].
        int[][] dp = new int[N+2][N+2];
        for (int size = 1; size <= N; ++size)
            for (int i = 0; i + size <= N; ++i) {
                int j = i + size - 1;
                int parity = (j + i + N) % 2;  // j - i - N; but +x = -x (mod 2)
                if (parity == 1)
                    dp[i+1][j+1] = Math.max(piles[i] + dp[i+2][j+1], piles[j] + dp[i+1][j]);
                else
                    dp[i+1][j+1] = Math.min(-piles[i] + dp[i+2][j+1], -piles[j] + dp[i+1][j]);
            }

        return dp[1][N] > 0;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0877_StoneGame_Approach2.java`](./Solution0877_StoneGame_Approach2.java)

```java
import java.util.*;

public class Solution0877_StoneGame_Approach2 {
    public boolean stoneGame(int[] piles) {
        return true;
    }
}
```

### 💡 Approach 3: Beats 100% | Two Approaches | DP | Score Difference Approach | O(n²) Time & Space  — [`Solution0877_StoneGame_Approach3.java`](./Solution0877_StoneGame_Approach3.java)

#### 📝 Explanation

**Intuition**

There are **two approaches** possible for this problem:

1. **Mathematical / Greedy Observation — `O(1)`**
   - Because of the special constraints of this problem, Alice is always guaranteed to win.
   - Therefore, we can simply `return true`.

2. **Dynamic Programming — `O(n^2)`**
   - A more general approach is to use Interval DP and calculate the maximum score difference between the two players.
   - This approach is more useful for understanding and solving other variants of Stone Game where Alice is not always guaranteed to win.

Let's understand both approaches.

---

**Approach 1: Mathematical Observation**

There is a very simple solution to this particular problem.

We know that:

- The number of piles is always **even**.
- Alice always plays first.
- The total number of stones is **odd**, so a tie is impossible.
- On every turn, a player can only take a pile from the beginning or the end.

Now divide the piles based on their original indices:

- Even indexed piles: `0, 2, 4, ...`
- Odd indexed piles: `1, 3, 5, ...`

Because the number of piles is even, Alice can force herself to take either all the even-indexed piles or all the odd-indexed piles.

She can decide which group she wants based on her first move.

Since the total number of stones is odd:

`sum(even indexed piles) != sum(odd indexed piles)`

Therefore, one of these two groups must have a larger sum.

Alice can choose the group with the larger sum and force herself to keep taking piles belonging to that group.

Hence, Alice is **always guaranteed to win**.

So the entire solution can simply be:

**Complexity**

- Time complexity:
$$O(1)$$

- Space complexity:
$$O(1)$$

---

**Approach**

**Approach 2: Dynamic Programming**

Although `return true` is enough for this problem, we can solve it using **Interval Dynamic Programming**.

This is a more general approach and is useful for similar game problems where the first player is not always guaranteed to win.

Instead of calculating Alice's and Bob's scores separately, we calculate:

> The maximum score difference the current player can achieve over the opponent.

Let:

`dp[i][j]`

represent the **maximum score difference** the current player can achieve when only piles from index `i` to `j` are available.

---

**Base Case**

If there is only one pile:

`i == j`

the current player simply takes that pile.

Therefore:

`dp[i][i] = piles[i]`

For example, if:

`piles = [5,3,4,5]`

then:

`dp[0][0] = 5`

`dp[1][1] = 3`

`dp[2][2] = 4`

`dp[3][3] = 5`

---

**Choice 1: Take the Left Pile**

Suppose we are considering the range:

`[i ... j]`

If the current player takes:

`piles[i]`

the remaining range becomes:

`[i+1 ... j]`

Now it is the opponent's turn.

`dp[i+1][j]` represents the maximum score advantage the opponent can obtain from those remaining piles.

Therefore, our advantage becomes:

`piles[i] - dp[i+1][j]`

So:

`takeLeft = piles[i] - dp[i+1][j]`

---

**Choice 2: Take the Right Pile**

Similarly, if the current player takes:

`piles[j]`

the remaining range becomes:

`[i ... j-1]`

The opponent can obtain an advantage of:

`dp[i][j-1]`

Therefore:

`takeRight = piles[j] - dp[i][j-1]`

---

**DP Transition**

Since both players play optimally, the current player will choose the move that gives the maximum possible advantage.

Therefore:

`dp[i][j] = max(takeLeft, takeRight)`

Substituting the values:

`dp[i][j] = max(piles[i] - dp[i+1][j], piles[j] - dp[i][j-1])`

---

**Why Do We Subtract?**

This is the most important part of the DP solution.

Suppose we take the left pile:

`piles[i]`

After our move, the opponent plays on:

`[i+1, j]`

The value:

`dp[i+1][j]`

represents the opponent's maximum advantage.

Since we want to calculate **our advantage over the opponent**, we subtract their advantage:

`piles[i] - dp[i+1][j]`

The same logic applies when taking the right pile.

This allows us to use the same DP state for both Alice and Bob without explicitly keeping track of whose turn it is.

---

**Why Do We Process Intervals by Length?**

To calculate:

`dp[i][j]`

we need:

`dp[i+1][j]`

and

`dp[i][j-1]`

Both of these intervals are smaller than `[i, j]`.

Therefore, smaller intervals must be calculated before larger intervals.

We start with intervals of length `1`.

Then calculate:

`len = 2`

then:

`len = 3`

and continue until:

`len = n`

For an interval starting at `i` with length `len`, the ending index is:

`j = i + len - 1`

---

**Final Answer**

The state:

`dp[0][n-1]`

represents the maximum score difference Alice can achieve over Bob when all piles are available.

Therefore:

- `dp[0][n-1] > 0` → Alice wins
- `dp[0][n-1] < 0` → Bob wins

Since the total number of stones is odd, a tie cannot occur.

So we return:

`dp[0][n-1] > 0`

---

**Complexity**

- Time complexity:
$$O(n^2)$$

There are `O(n^2)` possible intervals `[i, j]`.

For every interval, we only perform constant work by checking two choices:

- Take left
- Take right

Therefore, the total time complexity is:

$$O(n^2)$$

- Space complexity:
$$O(n^2)$$

We use a 2D DP table of size:

`n x n`

Therefore, the space complexity is:

$$O(n^2)$$

**Don't copy paste the solution...learn from it...and write your own.**

_Explanation source: [original post](https://leetcode.com/problems/stone-game/solutions/8435640/)_

```java
import java.util.*;

//translated by AI
public class Solution0877_StoneGame_Approach3 {
    public boolean stoneGame(int[] piles) {
        int n = piles.length;
        int[][] dp = new int[n][n];

        for (int i = 0; i < n; i++) {
            dp[i][i] = piles[i];
        }

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;

                int takeLeft = piles[i] - dp[i + 1][j];
                int takeRight = piles[j] - dp[i][j - 1];

                dp[i][j] = Math.max(takeLeft, takeRight);
            }
        }

        return dp[0][n - 1] > 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0877_StoneGame_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0877_stone_game/java/Solution0877_StoneGame_Approach1Test.java)
- [`Solution0877_StoneGame_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0877_stone_game/java/Solution0877_StoneGame_Approach2Test.java)
- [`Solution0877_StoneGame_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0877_stone_game/java/Solution0877_StoneGame_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
