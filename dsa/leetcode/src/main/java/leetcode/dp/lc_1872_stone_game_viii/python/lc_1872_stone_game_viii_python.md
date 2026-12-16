[← Back to Dynamic Programming](../../README.md)

# 🧩 #1872 — Stone Game VIII (Python)

## 📖 Problem Statement

Alice and Bob take turns playing a game, with **Alice starting first**.

There are `n` stones arranged in a row. On each player's turn, while the number of stones is **more than one** , they will do the following:

  1. Choose an integer `x > 1`, and **remove** the leftmost `x` stones from the row.
  2. Add the **sum** of the **removed** stones' values to the player's score.
  3. Place a **new stone** , whose value is equal to that sum, on the left side of the row.



The game stops when **only** **one** stone is left in the row.

The **score difference** between Alice and Bob is `(Alice's score - Bob's score)`. Alice's goal is to **maximize** the score difference, and Bob's goal is the **minimize** the score difference.

Given an integer array `stones` of length `n` where `stones[i]` represents the value of the `i^th` stone **from the left** , return _the**score difference** between Alice and Bob if they both play **optimally**._

**Example 1:**
    
    
    **Input:** stones = [-1,2,-3,4,-5]
    **Output:** 5
    **Explanation:**
    - Alice removes the first 4 stones, adds (-1) + 2 + (-3) + 4 = 2 to her score, and places a stone of
      value 2 on the left. stones = [2,-5].
    - Bob removes the first 2 stones, adds 2 + (-5) = -3 to his score, and places a stone of value -3 on
      the left. stones = [-3].
    The difference between their scores is 2 - (-3) = 5.
    

**Example 2:**
    
    
    **Input:** stones = [7,-6,5,10,5,-2,-6]
    **Output:** 13
    **Explanation:**
    - Alice removes all stones, adds 7 + (-6) + 5 + 10 + 5 + (-2) + (-6) = 13 to her score, and places a
      stone of value 13 on the left. stones = [13].
    The difference between their scores is 13 - 0 = 13.
    

**Example 3:**
    
    
    **Input:** stones = [-10,-12]
    **Output:** -22
    **Explanation:**
    - Alice can only make one move, which is to remove both stones. She adds (-10) + (-12) = -22 to her
      score and places a stone of value -22 on the left. stones = [-22].
    The difference between their scores is (-22) - 0 = -22.
    

**Constraints:**

  * `n == stones.length`
  * `2 <= n <= 10^5`
  * `-10^4 <= stones[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1872_StoneGameViii_Approach1_test.py`](../../../../../../test/python/dp/lc_1872_stone_game_viii/Solution1872_StoneGameViii_Approach1_test.py) · [`Solution1872_StoneGameViii_Approach2_test.py`](../../../../../../test/python/dp/lc_1872_stone_game_viii/Solution1872_StoneGameViii_Approach2_test.py) · [`Solution1872_StoneGameViii_Approach3_test.py`](../../../../../../test/python/dp/lc_1872_stone_game_viii/Solution1872_StoneGameViii_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1872_StoneGameViii_Approach1.py`](./Solution1872_StoneGameViii_Approach1.py)

```python
class Solution1872_StoneGameViii_Approach1:
    def stoneGameVIII(self, stones: List[int]) -> int:
        n = len(stones)
        pre = list(accumulate(stones))
        f = [0] * n
        f[n - 1] = pre[n - 1]
        for i in range(n - 2, 0, -1):
            f[i] = max(f[i + 1], pre[i] - f[i + 1])
        return f[1]
```

### 🐍 Python 2: Full Explanation | Top Down → Bottom-UP | Dynamic Programming || Beats 100% — [`Solution1872_StoneGameViii_Approach2.py`](./Solution1872_StoneGameViii_Approach2.py)

#### 📝 Explanation

**Intuition**

Each $move$ always replaces the first $x$ stones with a single stone whose value equals their sum.

{:align=center}

- Therefore, every new stone corresponds to a $prefix~sum$ of the original array.

- So, instead of simulating the changing row, we can work directly with the $prefix~sums$.

---

**Top-Down Dynamic Programming**

To get a better intuition, we can $simulate$ the game and think about each decision $recursively$.

Let $s[i]$ be the $prefix~sum$ ending at index $i$.

- We only need to choose which index gives $Alice$ the $maximum$ score difference recursively at each state.

---
Let's define a recursive function $maxDiff(i)$ that returns the $maximum~score$ difference Alice can achieve starting from the current prefix $s[i]$:

**Alice's choices**

- Alice can skip $s[i]$ and continue with $\underline{maxDiff(i+1)}$.
- Or, Alice can choose $\underline{s[i]}$ and gain $s[i]$.
  * If Alice chooses $s[i]$, it becomes Bob's turn.
  * Bob can then achieve a score difference of $maxDiff(i+1)$ from his perspective.

> Since this is a $zero~sum~game$, so the oppenent's gain is exactly current player's loss.

From Alice's perspective, the resulting $score~difference$ is:

$$
\begin{aligned}
s[i]-maxDiff(i+1)
\end{aligned}
$$
---

So, Alice takes the $better$ choice that gives the maximum:

$$
\begin{aligned}
\boxed{maxDiff(i)
=

\max\Big(
maxDiff(i+1),~s[i]-maxDiff(i+1)
\Big)}.
\end{aligned}
$$

{:align=center}

The recursion continues until $i=n-1$, where only one stone remains.

- Alice must take it, so the base case is:

$$
\begin{aligned}
maxDiff(n-1)=s[n-1].
\end{aligned}
$$

---

**Final Answer**

Since a $valid~move$ must take at least $2$ stones, the first valid prefix sum is $s[1]$.

- Therefore, Alice's $maximum~score~difference$ is found at:

$$
\begin{aligned}
ans=maxDiff(1).
\end{aligned}
$$

> To avoid recomputing the same $subproblem$, we can $cache$ or memoize each state.

---

**Implementation**

---

**Bottom-Up Dynamic Programming**

From the recursive function, we only need $maxDiff(i+1)$ to calculate $maxDiff(i)$:

$$
\begin{aligned}
maxDiff(i)=
\max\Big(
maxDiff(i+1),
s[i]-maxDiff(i+1)
\Big)
\end{aligned}
$$

Instead of computing the states recursively, we can start from the $base~case$ and work $backwards$.

---

Let's start from the base case:

$$
\begin{aligned}
maxDiff(n-1)=s[n-1]
\end{aligned}
$$

Then:

$$
\begin{aligned}
maxDiff(n-2)&=
\max\Big(
maxDiff(n-1),
s[n-2]-maxDiff(n-1)
\Big)\\

maxDiff(n-3)&=
\max\Big(
maxDiff(n-2),
s[n-3]-maxDiff(n-2)
\Big)\\

&\dots
\end{aligned}
$$

---

Now, let $dp[i]$ represent the $maximum~score~difference$ starting from index $i$.

Initially:

$$
\begin{aligned}
dp[n-1]=s[n-1]
\end{aligned}
$$

- Then for each $i$ from $n-2$ down to $1$:

$$
\begin{aligned}
dp[i] = \max(dp[i+1], s[i] - dp[i+1])
\end{aligned}
$$

{:align=center}

---

**Space-Optimization**

Note that $dp[i]$ only depends on $dp[i+1]$:
- The $dp$ array container can be dropped, since we only need to keep the $current~result$ as we move from right to left.
  - Thus, the entire $dp$ array can be reduced to a single variable.
  - We can also compute the $prefix~sums$ in-place , so no extra array is required.

- The final $ans$ directly corresponds to $maxDiff(1)$ from the recursive solution, hence we $return$ this value.

---

**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/stone-game-viii/solutions/8479069/)_

```python
class Solution1872_StoneGameViii_Approach2:

    def stoneGameVIII(self, A: List[int]) -> int:

        n = len(A)

        s = list(accumulate(A))


        @cache

        def maxDiff(i):

            if i == n - 1: return s[n - 1]

            return max(maxDiff(i + 1), s[i] - maxDiff(i + 1))


        return maxDiff(1)
```

### 🐍 Python 3: 100% - [Hard Problem with Easy Approach] 6 Languages | C++ | C | Python3 | Java | JS | TS  — [`Solution1872_StoneGameViii_Approach3.py`](./Solution1872_StoneGameViii_Approach3.py)

#### 📝 Explanation

**Intuition**

The operation always replaces a prefix of the array with its sum.

This means prefix sums naturally describe every possible game state.

Instead of simulating both players, we track the maximum score difference the current player can force from each prefix position.

Let `best` represent the best score difference achievable from the current state.

When considering prefix sum `stones[i]`, the current player has two choices:

- Keep the previous best result.
- Take the current prefix and obtain `stones[i] - best`, because the opponent will then play optimally and achieve `best`.

So the transition is:

**Approach**

1. Convert `stones` into prefix sums in place.

   After this:

2. Initialize:

   Taking the entire array is always a valid final move.

3. Traverse from `n - 2` down to `1`.

4. At each position, compare:

   with:

5. Update:

6. Return `best`.

**Complexity**

- **Time complexity:** `O(n)`

  We traverse the array once to build prefix sums and once more for the DP transition.

- **Space complexity:** `O(1)`

  The prefix sums are stored directly inside the input array, and only one extra variable `best` is used.

_Explanation source: [original post](https://leetcode.com/problems/stone-game-viii/solutions/8479087/)_

```python
class Solution1872_StoneGameViii_Approach3:
    def stoneGameVIII(self, stones: List[int]) -> int:
        n = len(stones)
        for i in range(1, n):
            stones[i] += stones[i - 1]
        best = stones[-1]
        for i in range(n - 2, 0, -1):
            best = max(best, stones[i] - best)
        return best
```
