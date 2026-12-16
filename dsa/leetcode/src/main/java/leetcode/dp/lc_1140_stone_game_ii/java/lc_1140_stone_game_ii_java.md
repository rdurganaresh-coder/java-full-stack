<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1140 — Stone Game II

### *Dynamic Programming · Array, Math, Dynamic Programming, Minimax, Prefix Sum, Game Theory, Zero-Sum Game*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1140** | 🟡 Medium | Array, Math, Dynamic Programming, Minimax, Prefix Sum, Game Theory, Zero-Sum Game | [`Solution1140_StoneGameIi_Approach1.java`](./Solution1140_StoneGameIi_Approach1.java) · [`Solution1140_StoneGameIi_Approach2.java`](./Solution1140_StoneGameIi_Approach2.java) · [`Solution1140_StoneGameIi_Approach3.java`](./Solution1140_StoneGameIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/stone-game-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob continue their games with piles of stones. There are a number of piles **arranged in a row** , and each pile has a positive integer number of stones `piles[i]`. The objective of the game is to end with the most stones.

Alice and Bob take turns, with Alice starting first.

On each player's turn, that player can take **all the stones** in the **first** `X` remaining piles, where `1 <= X <= 2M`. Then, we set `M = max(M, X)`. Initially, M = 1.

The game continues until all the stones have been taken.

Assuming Alice and Bob play optimally, return the maximum number of stones Alice can get.

**Example 1:**

**Input:** piles = [2,7,9,4,4]

**Output:** 10

**Explanation:**

  * If Alice takes one pile at the beginning, Bob takes two piles, then Alice takes 2 piles again. Alice can get `2 + 4 + 4 = 10` stones in total.
  * If Alice takes two piles at the beginning, then Bob can take all three piles left. In this case, Alice get `2 + 7 = 9` stones in total.



So we return 10 since it's larger.

**Example 2:**

**Input:** piles = [1,2,3,4,5,100]

**Output:** 104

**Constraints:**

  * `1 <= piles.length <= 100`
  * `1 <= piles[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1140_StoneGameIi_Approach1.java`](./Solution1140_StoneGameIi_Approach1.java)

```java
import java.util.*;

public class Solution1140_StoneGameIi_Approach1 {

    public int stoneGameII(int[] piles) {
        // Store the suffix sum of all array elements.
        int[] suffixSum = Arrays.copyOf(piles, piles.length);

        for (int i = suffixSum.length - 2; i >= 0; i--) {
            suffixSum[i] += suffixSum[i + 1];
        }
        return maxStones(suffixSum, 1, 0, new int[piles.length][piles.length]);
    }

    private int maxStones(
        int[] suffixSum,
        int maxTillNow,
        int currIndex,
        int[][] memo
    ) {
        // If currIndex + 2*maxTillNow lies outside the array, pick all remaining stones.
        if (currIndex + 2 * maxTillNow >= suffixSum.length) {
            return suffixSum[currIndex];
        }
        if (memo[currIndex][maxTillNow] > 0) return memo[currIndex][maxTillNow];
        int res = Integer.MAX_VALUE;
        // Find the minimum value res for the next move possible.
        for (int i = 1; i <= 2 * maxTillNow; i++) {
            res = Math.min(
                res,
                maxStones(
                    suffixSum,
                    Math.max(i, maxTillNow),
                    currIndex + i,
                    memo
                )
            );
        }
        // Memoize the difference of suffixSum[p] and res. This denotes the maximum
        // stones that can be picked.
        memo[currIndex][maxTillNow] = suffixSum[currIndex] - res;
        return memo[currIndex][maxTillNow];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1140_StoneGameIi_Approach2.java`](./Solution1140_StoneGameIi_Approach2.java)

```java
import java.util.*;

public class Solution1140_StoneGameIi_Approach2 {

    public int stoneGameII(int[] piles) {
        int length = piles.length;
        int[][] dp = new int[length + 1][length + 1];

        // Store suffix sum for all possible suffix
        int[] suffixSum = new int[length + 1];
        for (int i = length - 1; i >= 0; i--) {
            suffixSum[i] = suffixSum[i + 1] + piles[i];
        }

        // Initialize the dp array.
        for (int i = 0; i <= length; i++) {
            dp[i][length] = suffixSum[i];
        }

        // Start from the last index to store the future state first.
        for (int index = length - 1; index >= 0; index--) {
            for (int maxTillNow = length - 1; maxTillNow >= 1; maxTillNow--) {
                for (
                    int X = 1;
                    X <= 2 * maxTillNow && index + X <= length;
                    X++
                ) {
                    dp[index][maxTillNow] = Math.max(
                        dp[index][maxTillNow],
                        suffixSum[index] -
                        dp[index + X][Math.max(maxTillNow, X)]
                    );
                }
            }
        }
        return dp[0][1];
    }
}
```

### 💡 Approach 3: Beginner-Friendly + Top Down DP solution — [`Solution1140_StoneGameIi_Approach3.java`](./Solution1140_StoneGameIi_Approach3.java)

#### 📝 Explanation

**Top Down DP**

Stones are taken starting from the left. Since the remaining stones always form a continuous suffix, we can use $i$ to represent the starting index of the remaining stones.

Besides $i$, the number of piles the current player can take is constrained by $M$. Therefore, the current state can be represented by the pair $(i,M)$.

Because both Alice and Bob play optimally, the same state definition can be used for either player.

---

Since the total number of stones is fixed, maximizing the current player's stones is equivalent to minimizing the stones the opponent can obtain.

Define $dfs(i, M)$ as the maximum number of stones the current player can obtain when the game is at index $i$ with the current limit $M$.

If the current player takes $X$ piles, where $1\le X\le2M$, the opponent starts from $i+X$ with

- $$
M'=\max(M,X)
$$

The opponent can then obtain $dfs(i+X,\max(M,X))$ stones.

Therefore, the current player's score for this move is:

- $$
piles[i]-dfs(i+X,\max(M,X))
$$

To maximize the current player's score, we choose the move that minimizes the opponent's maximum score:

$$
\begin{aligned}
dfs(i,M)=piles[i]-\min_{1\le X\le2M}dfs(i+X,\max(M,X))
\end{aligned}
$$

---

{:align=center}

---

To calculate the number of remaining stones in $O(1)$, we first convert `piles` into suffix sums.

After preprocessing,

- $$
piles[i]=\sum_{k=i}^{n-1}piles[k]
$$

Thus, `piles[i]` directly gives the total number of remaining stones.

If:

- $$
i+2M\ge n
$$

the current player can take all remaining stones, so

- $$
dfs(i,M)=piles[i]
$$

Initially, all stones remain and $M=1$, so we call

- $$
dfs(0,1)
$$

---

The same state $(i,M)$ can be reached through different sequences of moves. To avoid recomputing the same state, we cache each result of $dfs(i,M)$.

{:style='width:200px'}

TC: $O(n^3)$ | SC: $O(n^2)$

_Explanation source: [original post](https://leetcode.com/problems/stone-game-ii/solutions/8449845/)_

```java
import java.util.*;

public class Solution1140_StoneGameIi_Approach3 {
    private int dfs(int i, int m, int[] piles, Map<Integer, Integer> memo) {
        int n = piles.length;

        if (i + m * 2 >= n)
            return piles[i];

        int key = (i << 8) | m;

        if (memo.containsKey(key))
            return memo.get(key);

        int res = Integer.MAX_VALUE;

        for (int k = 1; k <= m * 2; k++)
            res = Math.min(res, dfs(i + k, Math.max(m, k), piles, memo));

        int val = piles[i] - res;
        
        memo.put(key, val);

        return val;
    }

    public int stoneGameII(int[] piles) {
        int n = piles.length;

        for (int i = n - 2; i >= 0; i--)
            piles[i] += piles[i + 1];

        Map<Integer, Integer> memo = new HashMap<>();

        return dfs(0, 1, piles, memo);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1140_StoneGameIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1140_stone_game_ii/java/Solution1140_StoneGameIi_Approach1Test.java)
- [`Solution1140_StoneGameIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1140_stone_game_ii/java/Solution1140_StoneGameIi_Approach2Test.java)
- [`Solution1140_StoneGameIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1140_stone_game_ii/java/Solution1140_StoneGameIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
