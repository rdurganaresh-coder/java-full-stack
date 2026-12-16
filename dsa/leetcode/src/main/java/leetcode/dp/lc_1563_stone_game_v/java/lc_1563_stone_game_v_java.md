<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1563 — Stone Game V

### *Dynamic Programming · Array, Math, Dynamic Programming, Game Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1563** | 🔴 Hard | Array, Math, Dynamic Programming, Game Theory | [`Solution1563_StoneGameV_Approach1.java`](./Solution1563_StoneGameV_Approach1.java) · [`Solution1563_StoneGameV_Approach2.java`](./Solution1563_StoneGameV_Approach2.java) · [`Solution1563_StoneGameV_Approach3.java`](./Solution1563_StoneGameV_Approach3.java) | [Open Problem](https://leetcode.com/problems/stone-game-v/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are several stones **arranged in a row** , and each stone has an associated value which is an integer given in the array `stoneValue`.

In each round of the game, Alice divides the row into **two non-empty rows** (i.e. left row and right row), then Bob calculates the value of each row which is the sum of the values of all the stones in this row. Bob throws away the row which has the maximum value, and Alice's score increases by the value of the remaining row. If the value of the two rows are equal, Bob lets Alice decide which row will be thrown away. The next round starts with the remaining row.

The game ends when there is only **one stone remaining**. Alice's score is initially **zero**.

Return _the maximum score that Alice can obtain_.

**Example 1:**
    
    
    **Input:** stoneValue = [6,2,3,4,5,5]
    **Output:** 18
    **Explanation:** In the first round, Alice divides the row to [6,2,3], [4,5,5]. The left row has the value 11 and the right row has value 14. Bob throws away the right row and Alice's score is now 11.
    In the second round Alice divides the row to [6], [2,3]. This time Bob throws away the left row and Alice's score becomes 16 (11 + 5).
    The last round Alice has only one choice to divide the row which is [2], [3]. Bob throws away the right row and Alice's score is now 18 (16 + 2). The game ends because only one stone is remaining in the row.
    

**Example 2:**
    
    
    **Input:** stoneValue = [7,7,7,7,7,7,7]
    **Output:** 28
    

**Example 3:**
    
    
    **Input:** stoneValue = [4]
    **Output:** 0
    

**Constraints:**

  * `1 <= stoneValue.length <= 500`
  * `1 <= stoneValue[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1563_StoneGameV_Approach1.java`](./Solution1563_StoneGameV_Approach1.java)

```java
import java.util.*;

public class Solution1563_StoneGameV_Approach1 {

    int[][] f;

    public int stoneGameV(int[] stoneValue) {
        int n = stoneValue.length;
        f = new int[n][n];
        return dfs(stoneValue, 0, n - 1);
    }

    public int dfs(int[] stoneValue, int left, int right) {
        if (left == right) {
            return 0;
        }
        if (f[left][right] != 0) {
            return f[left][right];
        }

        int sum = 0;
        for (int i = left; i <= right; ++i) {
            sum += stoneValue[i];
        }
        int suml = 0;
        for (int i = left; i < right; ++i) {
            suml += stoneValue[i];
            int sumr = sum - suml;
            if (suml < sumr) {
                f[left][right] = Math.max(
                    f[left][right],
                    dfs(stoneValue, left, i) + suml
                );
            } else if (suml > sumr) {
                f[left][right] = Math.max(
                    f[left][right],
                    dfs(stoneValue, i + 1, right) + sumr
                );
            } else {
                f[left][right] = Math.max(
                    f[left][right],
                    Math.max(
                        dfs(stoneValue, left, i),
                        dfs(stoneValue, i + 1, right)
                    ) + suml
                );
            }
        }
        return f[left][right];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1563_StoneGameV_Approach2.java`](./Solution1563_StoneGameV_Approach2.java)

```java
import java.util.*;

public class Solution1563_StoneGameV_Approach2 {

    int[][] f;
    int[][] maxl;
    int[][] maxr;

    public int stoneGameV(int[] stoneValue) {
        int n = stoneValue.length;
        f = new int[n][n];
        maxl = new int[n][n];
        maxr = new int[n][n];
        for (int left = n - 1; left >= 0; --left) {
            maxl[left][left] = maxr[left][left] = stoneValue[left];
            int sum = stoneValue[left],
                suml = 0;
            for (int right = left + 1, i = left - 1; right < n; ++right) {
                sum += stoneValue[right];
                while (i + 1 < right && (suml + stoneValue[i + 1]) * 2 <= sum) {
                    suml += stoneValue[i + 1];
                    ++i;
                }
                if (left <= i) {
                    f[left][right] = Math.max(f[left][right], maxl[left][i]);
                }
                if (i + 1 < right) {
                    f[left][right] = Math.max(
                        f[left][right],
                        maxr[i + 2][right]
                    );
                }
                if (suml * 2 == sum) {
                    f[left][right] = Math.max(
                        f[left][right],
                        maxr[i + 1][right]
                    );
                }
                maxl[left][right] = Math.max(
                    maxl[left][right - 1],
                    sum + f[left][right]
                );
                maxr[left][right] = Math.max(
                    maxr[left + 1][right],
                    sum + f[left][right]
                );
            }
        }
        return f[0][n - 1];
    }
}
```

### 💡 Approach 3: 58ms | Beats 95.90% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1563_StoneGameV_Approach3.java`](./Solution1563_StoneGameV_Approach3.java)

#### 📝 Explanation

---

**Approach**

I use four main pieces of information.

First, I build a prefix sum array. This lets me calculate the sum of any interval in `O(1)`.

For an interval `[l, r]`:

`sum = prefix[r + 1] - prefix[l]`

Second, I use `dp[l][r]` to store the maximum score Alice can get from the stones between `l` and `r`.

Third, I use `leftBest[l][r]` to store the best value of:

`dp[l][k] + sum(l, k)`

for every possible `k` from `l` to `r`.

This is useful when the left side is the smaller side.

Similarly, `rightBest[l][r]` stores the best value of:

`dp[k][r] + sum(k, r)`

for every possible `k` from `l` to `r`.

For every interval, I maintain two split boundaries.

The first boundary is the last split where:

`2 * leftSum <= totalSum`

So the left side is smaller or equal there.

The second boundary is the first split where:

`2 * leftSum >= totalSum`

So the left side is larger or equal there.

Because every `stoneValue[i]` is positive, both boundaries can only move forward as `r` increases. I therefore keep one pointer for each starting position instead of doing a fresh binary search for every interval.

If the left side is smaller or equal, I use `leftBest`.

If the left side is larger or equal, I use `rightBest`.

When the two sums are equal, both choices are considered automatically.

I process intervals by increasing length, so every smaller interval needed by the current state has already been calculated.

---

_Explanation source: [original post](https://leetcode.com/problems/stone-game-v/solutions/8465664/)_

```java
import java.util.*;

public class Solution1563_StoneGameV_Approach3 {
    public int stoneGameV(int[] stoneValue) {
        int n = stoneValue.length;

        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stoneValue[i];
        }

        int[][] dp = new int[n][n];

        int[][] leftBest = new int[n][n];

        int[][] rightBest = new int[n][n];

        int[] leftPtr = new int[n];

        int[] rightPtr = new int[n];

        for (int i = 0; i < n; i++) {
            leftBest[i][i] = stoneValue[i];
            rightBest[i][i] = stoneValue[i];

            leftPtr[i] = i - 1;

            rightPtr[i] = i;
        }

        for (int len = 2; len <= n; len++) {
            for (int l = 0; l + len <= n; l++) {
                int r = l + len - 1;

                long total = prefix[r + 1] - prefix[l];

                while (leftPtr[l] + 1 <= r - 1) {
                    int k = leftPtr[l] + 1;
                    long leftSum = prefix[k + 1] - prefix[l];

                    if (2 * leftSum > total) {
                        break;
                    }

                    leftPtr[l]++;
                }

                while (rightPtr[l] <= r - 1) {
                    int k = rightPtr[l];
                    long leftSum = prefix[k + 1] - prefix[l];

                    if (2 * leftSum >= total) {
                        break;
                    }

                    rightPtr[l]++;
                }

                int best = 0;

                if (leftPtr[l] >= l) {
                    best = leftBest[l][leftPtr[l]];
                }

                if (rightPtr[l] <= r - 1) {
                    best = Math.max(best, rightBest[rightPtr[l] + 1][r]);
                }

                dp[l][r] = best;

                leftBest[l][r] = Math.max(
                    leftBest[l][r - 1],
                    dp[l][r] + (int) total
                );

                rightBest[l][r] = Math.max(
                    rightBest[l + 1][r],
                    dp[l][r] + (int) total
                );
            }
        }

        return dp[0][n - 1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1563_StoneGameV_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1563_stone_game_v/java/Solution1563_StoneGameV_Approach1Test.java)
- [`Solution1563_StoneGameV_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1563_stone_game_v/java/Solution1563_StoneGameV_Approach2Test.java)
- [`Solution1563_StoneGameV_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1563_stone_game_v/java/Solution1563_StoneGameV_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
