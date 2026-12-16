<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1872 — Stone Game VIII

### *Dynamic Programming · Array, Math, Dynamic Programming, Minimax, Prefix Sum, Game Theory, Zero-Sum Game*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1872** | 🔴 Hard | Array, Math, Dynamic Programming, Minimax, Prefix Sum, Game Theory, Zero-Sum Game | [`Solution1872_StoneGameViii_Approach1.java`](./Solution1872_StoneGameViii_Approach1.java) · [`Solution1872_StoneGameViii_Approach2.java`](./Solution1872_StoneGameViii_Approach2.java) · [`Solution1872_StoneGameViii_Approach3.java`](./Solution1872_StoneGameViii_Approach3.java) | [Open Problem](https://leetcode.com/problems/stone-game-viii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1872_StoneGameViii_Approach1.java`](./Solution1872_StoneGameViii_Approach1.java)

```java
import java.util.*;

public class Solution1872_StoneGameViii_Approach1 {

    public int stoneGameVIII(int[] stones) {
        int n = stones.length;
        int[] pre = new int[n];
        pre[0] = stones[0];
        for (int i = 1; i < n; i++) {
            pre[i] = pre[i - 1] + stones[i];
        }

        int[] f = new int[n];
        f[n - 1] = pre[n - 1];
        for (int i = n - 2; i >= 1; i--) {
            f[i] = Math.max(f[i + 1], pre[i] - f[i + 1]);
        }
        return f[1];
    }
}
```

### 💡 Approach 2: 🧩 Simple Approach, No Unnecessary Drama! | Just Prefix Sum + DP — [`Solution1872_StoneGameViii_Approach2.java`](./Solution1872_StoneGameViii_Approach2.java)

#### 📝 Explanation

---

**Problem in Simple Words**

Alice and Bob play a game on an array of stones.

On each turn:

- They must remove **at least 2 stones** from the left.
- The removed stones are replaced by **one new stone** whose value is their sum.
- The player adds that sum to their score.
- Alice wants to **maximize** `(Alice − Bob)`.
- Bob wants to **minimize** `(Alice − Bob)`.

> **Goal:** Find the final score difference when both players play optimally.

---

**Intuition**

At first, the game looks complicated because the array keeps changing.

**Example:**

Alice can choose how many stones to merge:

And after merging, the array becomes smaller.

The key observation is:

> **We don't actually need to simulate the new array.**

**Why?**

Suppose Alice removes the first `k` stones. Their sum is:

$$\text{stones}[0] + \text{stones}[1] + \dots + \text{stones}[k-1]$$

That is simply the prefix sum:

$$\text{prefix}[k-1]$$

After the operation, those first `k` stones are replaced by one stone having exactly that value.

So from the next player's perspective, the only thing that matters is:

$$\text{prefix}[k-1]$$

The whole original array reduces to a **prefix-sum decision**.

> This transforms the game into: *choose a prefix sum, gain it, and let the opponent continue from there.*

---

**Key Observation**

Let:

$$\text{prefix}[i] = \text{stones}[0] + \text{stones}[1] + \dots + \text{stones}[i]$$

Because we must remove **at least 2 stones**, the smallest useful prefix is `prefix[1]`.

So the game considers:

> Once we choose a prefix ending at `i`, everything before `i` has effectively been merged into one stone. The remaining game only depends on the best result we can get from later prefix choices.

---

**Turning the Game Into Score Difference**

This is the standard trick for two-player zero-sum games.

Instead of separately storing **Alice's score** and **Bob's score**, we store the **best score difference** from the current state.

Suppose the current player chooses a prefix sum `prefix[i]`.

- The current player gets `prefix[i]`.
- The opponent then plays afterward.
- If the opponent can achieve a difference of `next` from their perspective, then **our** difference becomes:

$$\text{prefix}[i] - \text{next}$$

**Why subtraction?** Because:

$$\text{Our gain} - \text{Opponent's advantage}$$

So the core game-DP idea is:

$$\text{current difference} = \text{current gain} - \text{opponent's best difference}$$

---

**🧩 A Better Way to Think About the State**

Instead of simulating the changing array, imagine we are choosing **where the first merge ends**.

For every possible prefix — `prefix[1], prefix[2], ..., prefix[n-1]` — we ask:

> "What is the best score difference I can guarantee from here?"

The final state is especially simple. If we merge **all** stones:

$$\text{prefix}[n-1]$$

then the game ends immediately, and the score difference is simply `prefix[n-1]`.

That gives us the starting value for our **backward DP**.

---

**Why Do We Process From Right to Left?**

The final possible move is `prefix[n-1]`, because all stones are merged and only one stone remains. Before that, we could choose `prefix[n-2]`, or earlier.

So it's natural to calculate the answer **backwards**:

At every point, we decide:

---

**The DP Transition**

Suppose `best` represents the best score difference we can get from a later position.

For the current prefix `prefix[i]`, we have two choices.

**Choice 1 — Take This Prefix**

If we take `prefix[i]`, we gain `prefix[i]`. Then the opponent gets the next turn.

If the opponent can achieve `best`, our final difference becomes:

$$\text{take} = \text{prefix}[i] - \text{best}$$

**Choice 2 — Skip This Prefix**

We can also choose not to stop at `prefix[i]`, keeping the previously calculated answer:

$$\text{skip} = \text{best}$$

Since Alice wants the **maximum** difference:

$$\boxed{\text{best} = \max(\text{best},\ \text{prefix}[i] - \text{best})}$$

> This one recurrence is the heart of the solution.

---

**Why Is There No Separate Alice/Bob Case?**

This is another elegant part of the problem. We don't need:

because we always store **the score difference from the current player's point of view**.

When the current player takes a prefix:

and then the opponent gets the turn, so:

$$\text{current advantage} = \text{prefix}[i] - \text{opponent advantage}$$

This automatically handles both players — that's why the recurrence stays so small.

---

**Example 1**

**Prefix sums:**

Because we must take at least 2 stones, our useful prefix sums are `1, -2, 2`.

**Step 1 — Merge Everything**

If Alice chooses all 4 stones, their sum is `2`. Alice gets `2`, Bob gets `0`.

**Step 2 — Consider `prefix[2] = -2`**

**Step 3 — Consider `prefix[1] = 1`**

**✅ Final Answer**

---

**Example 2 — Why the Choice Matters**

**Prefix sums:**

We start:

**Process backwards:**

| Step | `prefix[i]` | `take = prefix[i] - best` | `best = max(best, take)` |
|------|-------------|---------------------------|---------------------------|
| Start | — | — | `-3` |
| `i = 3` | `2` | `2 - (-3) = 5` | `max(-3, 5) = 5` |
| `i = 2` | `-2` | `-2 - 5 = -7` | `max(5, -7) = 5` |
| `i = 1` | `1` | `1 - 5 = -4` | `max(5, -4) = 5` |

**Final Answer = `5`**

**✅ Final Answer**

which matches the expected result.

---

**Why Prefix Sum Is So Important**

Without prefix sums, every move would require repeatedly calculating:

$$\text{stones}[0] + \text{stones}[1] + \dots + \text{stones}[k]$$

That would make the solution unnecessarily expensive.

With prefix sums, `prefix[k]` already contains the sum:

$$\text{sum of first } k+1 \text{ stones} = \text{prefix}[k]$$

This gives us **O(1)** time for every prefix-sum lookup.

---

**The Whole Algorithm**

> We start from `i = n - 2` and stop at `i = 1` because we must remove **at least 2 stones**.

---

**Simple & CLean Code**

---

**Why This Is Better Than the Given Recursive DP**

The recursive solution stores `diff[i][player]`, giving roughly `2 × n` states.

That is already efficient — `O(n)` time and `O(n)` space.

But we can notice something stronger:

> **We don't actually need to remember the player separately**, because `best` always represents the score difference from the perspective of the player whose turn it is.

So we can compress the entire DP into **one variable**. The result becomes:

| Metric | Cost |
|--------|------|
| Time | `O(n)` |
| Extra space (beyond prefix array) | `O(1)` |

---

**Why `prefix[i] - best`?**

This is the line that usually looks mysterious:

Think of it as:

So:

$$\text{Take} = \text{prefix}[i] - \text{opponent's best}$$

And if we don't take it:

$$\text{Skip} = \text{current best}$$

Therefore:

$$\text{best} = \max(\text{best},\ \text{prefix}[i] - \text{best})$$

---

**🧩 Why Does This Automatically Handle Bob?**

Suppose Alice takes a prefix worth `10`. Then Bob wants to **minimize** Alice's final advantage.

From Bob's point of view, if Bob can get a difference of `7`, then Alice's difference from the same state is `-7`.

> That's why switching the perspective naturally creates subtraction.

This is the common trick in zero-sum games:

> Instead of tracking two scores separately, track the **current player's advantage**.

Then:

becomes simply:

$$X - \text{opponentBest}$$

---

**⏱️ Complexity**

Let `n = stones.size()`.

**Time Complexity**

| Step | Cost |
|------|------|
| Building the prefix array | `O(n)` |
| Scanning the prefix array (right to left) | `O(n)` |
| **Total** | **`O(n)`** |

**Space Complexity**

| Component | Cost |
|-----------|------|
| Prefix sum array | `O(n)` |
| `best` variable (game DP) | `O(1)` |

> If modifying `stones` in place is allowed, the total auxiliary space can be reduced to `O(1)`.

---

**UpVote!**

_Explanation source: [original post](https://leetcode.com/problems/stone-game-viii/solutions/8479124/)_

```java
import java.util.*;

public class Solution1872_StoneGameViii_Approach2 {
    public int stoneGameVIII(int[] stones) {
        int n = stones.length;

        int[] prefix = stones.clone();

        // Build prefix sums
        for (int i = 1; i < n; i++) {
            prefix[i] += prefix[i - 1];
        }

        // If Alice takes all stones,
        // the game ends immediately.
        int best = prefix[n - 1];

        // Try every earlier valid prefix
        for (int i = n - 2; i >= 1; i--) {
            best = Math.max(best, prefix[i] - best);
        }

        return best;
    }
}
```

### 💡 Approach 3: 100% - [Hard Problem with Easy Approach] 6 Languages | C++ | C | Python3 | Java | JS | TS  — [`Solution1872_StoneGameViii_Approach3.java`](./Solution1872_StoneGameViii_Approach3.java)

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

```java
import java.util.*;

public class Solution1872_StoneGameViii_Approach3 {
    public int stoneGameVIII(int[] stones) {
        int n = stones.length;

        for (int i = 1; i < n; i++) {
            stones[i] += stones[i - 1];
        }

        int best = stones[n - 1];

        for (int i = n - 2; i >= 1; i--) {
            best = Math.max(
                best,
                stones[i] - best
            );
        }

        return best;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1872_StoneGameViii_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1872_stone_game_viii/java/Solution1872_StoneGameViii_Approach1Test.java)
- [`Solution1872_StoneGameViii_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1872_stone_game_viii/java/Solution1872_StoneGameViii_Approach2Test.java)
- [`Solution1872_StoneGameViii_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1872_stone_game_viii/java/Solution1872_StoneGameViii_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
