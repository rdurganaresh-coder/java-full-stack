[← Back to Dynamic Programming](../../README.md)

# 🧩 #486 — Predict the Winner (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0486_PredictTheWinner_Approach1_test.py`](../../../../../../test/python/dp/lc_0486_predict_the_winner/Solution0486_PredictTheWinner_Approach1_test.py) · [`Solution0486_PredictTheWinner_Approach2_test.py`](../../../../../../test/python/dp/lc_0486_predict_the_winner/Solution0486_PredictTheWinner_Approach2_test.py)

### 🐍 Python 1: Full Explanation | Recursion | DFS | Memoization || Bottom-UP DP || Beats 100% — [`Solution0486_PredictTheWinner_Approach1.py`](./Solution0486_PredictTheWinner_Approach1.py)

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

```python
class Solution0486_PredictTheWinner_Approach1:
    def predictTheWinner(self, A: List[int]) -> bool:
        n = len(A)
        if ~n & 1: return True

        @cache
        def maxDiff(i: int, j: int) -> int:
            if i == j: return A[i]
            return max(A[i] - maxDiff(i + 1, j),
                       A[j] - maxDiff(i, j - 1))

        return maxDiff(0, n - 1) >= 0
```

### 🐍 Python 2: Beats 100% | Simple 1D DP | C++ Java Python  — [`Solution0486_PredictTheWinner_Approach2.py`](./Solution0486_PredictTheWinner_Approach2.py)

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

```python
class Solution0486_PredictTheWinner_Approach2:
    def predictTheWinner(self, nums: List[int]) -> bool:
        n = len(nums)
        if n % 2 == 0: 
            return True

        dp = list(nums)
        for i in range(n - 2, -1, -1):
            for j in range(i + 1, n):
                dp[j] = max(nums[i] - dp[j], nums[j] - dp[j - 1])
        return dp[-1] >= 0
```
