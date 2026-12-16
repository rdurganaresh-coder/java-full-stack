<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #486 — Predict the Winner

### *Dynamic Programming · Array, Math, Dynamic Programming, Recursion, Minimax, Game Theory, Zero-Sum Game*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#486** | 🟡 Medium | Array, Math, Dynamic Programming, Recursion, Minimax, Game Theory, Zero-Sum Game | [`Solution0486_PredictTheWinner_Approach1.java`](./Solution0486_PredictTheWinner_Approach1.java) · [`Solution0486_PredictTheWinner_Approach2.java`](./Solution0486_PredictTheWinner_Approach2.java) · [`Solution0486_PredictTheWinner_Approach3.java`](./Solution0486_PredictTheWinner_Approach3.java) | [Open Problem](https://leetcode.com/problems/predict-the-winner/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

Two players are playing a game with this array: Player 1 and Player 2.

Player 1 and Player 2 take turns, with Player 1 starting first. Both players start the game with a score of 0.

At each turn, the current player takes the number at **either end** of the array (i.e., `nums[0]` or `nums[nums.length - 1]`), **removing** it from the array and adding it to their own score. The game ends when there are no more elements in the array.

Return `true` if Player 1's final score is **greater than or equal** to Player 2's final score, and `false` otherwise.

**Note** that a tie counts as a win for Player 1. You may assume that both players play optimally.

**Example 1:**

**Input:** nums = [1,5,2]

**Output:** false

**Explanation:**

  * Player 1 must open by taking either 1 or 2, and both choices lead to the same result.
  * If Player 1 takes 1, the array becomes `[5,2]`. Player 2 takes 5, leaving 2 for Player 1.
  * If Player 1 takes 2, the array becomes `[1,5]`. Player 2 takes 5, leaving 1 for Player 1.
  * Either way, Player 1 finishes with `1 + 2 = 3` and Player 2 finishes with `5`. Player 1 can never win, so return `false`.



**Example 2:**

**Input:** nums = [1,5,233,7]

**Output:** true

**Explanation:**

  * Player 1 first takes 1, leaving `[5,233,7]`. Player 2 must then choose between 5 and 7, and no matter which number Player 2 chooses, Player 1 can take 233 on the next turn.
  * Player 1 finishes with a higher score (234) than Player 2 (12), so return `true`.



**Constraints:**

  * `1 <= nums.length <= 20`
  * `0 <= nums[i] <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Full Explanation | Recursion | DFS | Memoization || Bottom-UP DP || Beats 100% — [`Solution0486_PredictTheWinner_Approach1.java`](./Solution0486_PredictTheWinner_Approach1.java)

#### 📝 Explanation

[toc]

**Intuition**

The problem is not asking for the $final~scores$, but only whether Player $1$'s score is greater than or equal to Player $2$'s.

Therefore, instead of tracking both scores separately, we only need to track their $score~difference$.

$\textbf{For Example}$:

{: align = center}

Both outcomes are equivalent because the score difference is $0$, meaning $\text{Player 1}$ wins.

---
$\textbf{Likewise}$:

{: align = center}

These outcomes are also equivalent because the score difference is $5$.

- During $\text{Player 1}$'s turn, choosing a value $x$ $increases$ the score difference by $x$.
- Conversely, during $\text{Player 2}$'s turn, choosing a value $y$ $decreases$ the score difference by $y$.

---
Essentially, this is a $zero-sum~game$:

- Every point $gained$ by one player is effectively a $point~lost$ by the other.

- Therefore, instead of tracking both scores separately, we only need to track their $score~difference$.

---

**Approach 1: Recursion | Memoization**

Similar to <a href="https://leetcode.com/problems/stone-game/description/">877. Stone Game</a>

> If the $array$ has an $\underline{\textbf{even length}}$, $\textbf{P1}$ can always force taking either all even-indexed or all odd-indexed elements. By choosing the parity with the larger total sum, $\textbf{P1}$ is guaranteed at least a tie, so the answer is always $true$.

---

$\large\textbf{General Case}$:

Let's define a recursive function $maxDiff(i,j)$ using the starting index $i$ and ending index $j$.

This function returns the $maximum~score$ difference that $\textbf{P1}$ can achieve over $\textbf{P2}$.

- At each step, we simulate $\textbf{P1}$ selecting a number from either end of the current subarray.
- We then recursively evaluate $\textbf{P2}$'s optimal move on the remaining subarray.
- By considering $both$ choices, we return the $maximum~score$ difference that $\textbf{P1}$ can guarantee.

{: align = center}

> Since the players play optimally. Each player always chooses the move that maximizes their $own$ score difference over the opponent.

Suppose it is $\textbf{P1}$'s turn on the subarray $nums[i\dots j]$.
 - The maximum score difference is denoted by $maxDiff(i,j)$.
 - $\textbf{P1}$ has two choices: $nums[i]$ and $nums[j]$.

---

Suppose $\textbf{P1}$ chooses $nums[i]$:

- $\textbf{P1}$ immediately gains $nums[i]$.
- The remaining subarray $nums[i+1\dots j]$ is then played by $\textbf{P2}$,
  - where $maxDiff(i+1,j)$ represents the maximum score difference that $\textbf{P2}$ can achieve over $\textbf{P1}$.

---

However, $maxDiff(i+1,j)$ is computed from $\textbf{P2}$'s perspective.

Therefore, every point of advantage for $\textbf{P2}$ is an equal disadvantage for $\textbf{P1}$.

Consequently, $\textbf{P2}$'s future advantage must be subtracted from $\textbf{P1}$'s immediate gain.

{: align = center}

- Thus, if $\textbf{P1}$ picks the left value, the resulting score difference is:
$$
\begin{aligned}
nums[i]-maxDiff(i+1,j)
\end{aligned}
$$

- Likewise, if $\textbf{P1}$ picks the right value, the resulting score difference is:
$$
\begin{aligned}
nums[j]-maxDiff(i,j-1)
\end{aligned}
$$

---

Since $\textbf{P1}$ plays optimally, the larger of the two values is chosen:

$$
\begin{aligned}
maxDiff(i,j)
=

\max\Big(
&nums[i]-maxDiff(i+1,j), \\
&nums[j]-maxDiff(i,j-1)
\Big).
\end{aligned}
$$

The recursion continues until the base case $i=j$, where only one number remains. $\textbf{P1}$ simply takes it, so

$$
\begin{aligned}
maxDiff(i,i)=nums[i].
\end{aligned}
$$

---
$\large\textbf{Caching}$:

To avoid recomputing the same $subproblem$, we can $cache$ the results of previously computed states.

{: align = center}

---
**Time Complexity:** $O(n^2)$
**Space Complexity:** $O(n^2)$

---

**Approach 2: Bottom-Up DP | Space- Optimized**

In  recursive approach, each state $maxDiff(i,j)$ represents the best score difference $\textbf{P1}$ can achieve over $\textbf{P2}$ using the subarray $nums[i\dots j]$.

To compute a larger subarray, we only need the answers of its two smaller subarrays:

* If $\textbf{P1}$ chooses the left value, we need $maxDiff(i+1,j)$.
* If $\textbf{P1}$ chooses the right value, we need $maxDiff(i,j-1)$.

---

Since every $state$ depends only on smaller ranges, we can $reverse$ the process:
- Instead of starting from the full array and breaking it down $recursively$,
- We start from the $smallest$ subarrays and build up to the $full$ array.

The $DP$ state keeps the relation:

$$
\begin{aligned}
dp[i][j]=maxDiff(i,j).
\end{aligned}
$$

---

<div align=center>

{:style='width:400px'}

{:style='width:400px'}

---
{:style='width:400px'}

---

{:style='width:400px'}

---
{:style='width:400px'}

</div>

---

Therefore, the recurrence remains:

$$
\begin{aligned}
\boxed{dp[i][j] =

\max\Big(
nums[i]-dp[i+1][j],~
nums[j]-dp[i][j-1]
\Big)}.
\end{aligned}
$$

> The base case is when the subarray contains only one element.

**Time Complexity:** $O(n^2)$
**Space Complexity:** $O(n)$

_Explanation source: [original post](https://leetcode.com/problems/predict-the-winner/solutions/8433447/)_

```java
import java.util.*;

public class Solution0486_PredictTheWinner_Approach1 {
    public boolean predictTheWinner(int[] A) {
        int n = A.length;
        if ((n & 1) == 0) return true;

        int[][] dp = new int[n][n];
        for (int[] r : dp) 
            Arrays.fill(r, -1);
        
        return maxDiff(0, n - 1, A, dp) >= 0;
    }

    private int maxDiff(int i, int j, int[] A, int[][] dp) {
        if (dp[i][j] != -1) return dp[i][j];        
        if (i == j) return dp[i][j] = A[i];
        
        return dp[i][j] = Math.max(
            A[i] - maxDiff(i + 1, j, A, dp),
            A[j] - maxDiff(i, j - 1, A, dp)
        );
    }
}
```

### 💡 Approach 2: Beats 100% | Simple 1D DP | C++ Java Python  — [`Solution0486_PredictTheWinner_Approach2.java`](./Solution0486_PredictTheWinner_Approach2.java)

#### 📝 Explanation

**Intuition**

Imagine you and a friend are playing a game of tug-of-war with numbers. Instead of keeping two separate scoreboards, you can just keep track of the *difference* between your scores. If you are 5 points ahead, your friend is 5 points behind. In game theory, this is called a zero-sum game!

But here is the absolute mind-blowing trick: **If the array has an even number of elements, Player 1 can literally always win (or tie).**

Why?
Think of the array like a checkerboard of alternating black and white squares. Player 1 can look at all the numbers on the "black" squares and all the numbers on the "white" squares.
Whichever color has the bigger total sum, Player 1 just decides to only pick that color. Because Player 1 goes first, they can completely force Player 2 to *only* ever have access to the opposite color. Boom. Game over before it even starts!

---

**Approach**

* **The Instant Win:** First things first, check the length of the array. If it's even, don't even bother doing any heavy lifting. Player 1 is guaranteed to win, so just return `true`.

* **The Strategy for Odd Lengths:** If it's odd, we can use a super compact 1D array to track the game.
* We look at smaller chunks of the array and figure out the best move. If it's your turn, you pick either the left end or the right end. Your new advantage is the number you just picked, *minus* the best advantage your friend can get from whatever is left.
* We calculate this for every possible chunk, building up to the full array.
* In the end, if Player 1's final advantage is 0 or greater, they win!

---

**Complexity**

* **Time complexity:** $O(n^2)$
* **Space complexity:** $O(n)$

---

_Explanation source: [original post](https://leetcode.com/problems/predict-the-winner/solutions/8433633/)_

```java
import java.util.*;

public class Solution0486_PredictTheWinner_Approach2 {
    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        if (n % 2 == 0) return true;
        
        int[] dp = nums.clone();
        for (int i = n - 2; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                dp[j] = Math.max(nums[i] - dp[j], nums[j] - dp[j - 1]);
            }
        }
        return dp[n - 1] >= 0;
    }
}
```

### 💡 Approach 3:  Pure Backtracking  🔥| OR for P1, AND for P2 ✅ — [`Solution0486_PredictTheWinner_Approach3.java`](./Solution0486_PredictTheWinner_Approach3.java)

#### 📝 Explanation

**Intuition**

Both players play **optimally**.

- **Player 1** wants to maximize their final score so that

- **Player 2** wants to prevent this from happening.

At every turn, the current player has only **two choices**:

- Pick the leftmost number.
- Pick the rightmost number.

Since every choice changes the remaining game, we recursively explore **both possibilities**.

The difference is how each player evaluates these choices.

- Player 1 succeeds if **at least one** choice leads to victory.
- Player 2 succeeds only if **both** choices still allow Player 1 to win. If Player 2 has even one move that makes Player 1 lose, Player 2 will choose it.

This naturally forms a **Min-Max game**.

---

**Approach**

1. Maintain:
   - Current player's turn.
   - Player 1 score.
   - Player 2 score.
   - Left pointer.
   - Right pointer.
2. If no elements remain, compare both scores.
3. If it is Player 1's turn:
   - Try taking the left element.
   - Try taking the right element.
   - Return **true** if either choice wins.
4. If it is Player 2's turn:
   - Try both choices.
   - Return **true** only if both choices still let Player 1 win.
5. Continue recursively until every possibility is explored.

---

**Why OR for Player 1?**

Player 1 wants **at least one winning path**.

Since one move wins,

Hence,

---

**Why AND for Player 2?**

Player 2 plays optimally.

Suppose

Player 2 will choose

because it prevents Player 1 from winning.

Therefore Player 1 can guarantee victory **only if both choices still lead to victory**.

Hence,

---

**Dry Run**

**Input**

Initial call

---

**Player 1**

Choose

or

Explore both.

---

**First Branch**

Player 1 chooses

Remaining

Player 2 now chooses

or

Player 2 will always choose the move that minimizes Player 1's chance of winning.

Eventually,

Player 1 loses.

---

**Second Branch**

Player 1 chooses

Remaining

Again Player 2 plays optimally.

Eventually,

Player 1 loses.

---

Since neither branch wins,

---

**Complexity**

- **Time complexity:** `O(2^n)`
  - Every move branches into two recursive calls.

- **Space complexity:** `O(n)`
  - Due to recursion depth.

_Explanation source: [original post](https://leetcode.com/problems/predict-the-winner/solutions/8434348/)_

```java
import java.util.*;

public class Solution0486_PredictTheWinner_Approach3 {
    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        return bt(0, 0, 0, 0, n - 1, nums);
    }

    private boolean bt(int turn, int p1Score, int p2Score,
                       int left, int right, int[] nums) {

        if(left > right)
            return p1Score >= p2Score;

        if((turn & 1) == 0){
            return bt(turn ^ 1, p1Score + nums[left], p2Score,
                      left + 1, right, nums)
                || bt(turn ^ 1, p1Score + nums[right], p2Score,
                      left, right - 1, nums);
        }

        return bt(turn ^ 1, p1Score, p2Score + nums[left],
                  left + 1, right, nums)
            && bt(turn ^ 1, p1Score, p2Score + nums[right],
                  left, right - 1, nums);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0486_PredictTheWinner_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0486_predict_the_winner/java/Solution0486_PredictTheWinner_Approach1Test.java)
- [`Solution0486_PredictTheWinner_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0486_predict_the_winner/java/Solution0486_PredictTheWinner_Approach2Test.java)
- [`Solution0486_PredictTheWinner_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0486_predict_the_winner/java/Solution0486_PredictTheWinner_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
