<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3175 — Find The First Player to win K Games in a Row

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3175** | 🟡 Medium | Array, Simulation | [`Solution3175_FindTheFirstPlayerToWinKGamesInARow.java`](./Solution3175_FindTheFirstPlayerToWinKGamesInARow.java) | [Open Problem](https://leetcode.com/problems/find-the-first-player-to-win-k-games-in-a-row/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A competition consists of `n` players numbered from `0` to `n - 1`.

You are given an integer array `skills` of size `n` and a **positive** integer `k`, where `skills[i]` is the skill level of player `i`. All integers in `skills` are **unique**.

All players are standing in a queue in order from player `0` to player `n - 1`.

The competition process is as follows:

  * The first two players in the queue play a game, and the player with the **higher** skill level wins.
  * After the game, the winner stays at the beginning of the queue, and the loser goes to the end of it.



The winner of the competition is the **first** player who wins `k` games **in a row**.

Return the initial index of the _winning_ player.

**Example 1:**

**Input:** skills = [4,2,6,3,9], k = 2

**Output:** 2

**Explanation:**

Initially, the queue of players is `[0,1,2,3,4]`. The following process happens:

  * Players 0 and 1 play a game, since the skill of player 0 is higher than that of player 1, player 0 wins. The resulting queue is `[0,2,3,4,1]`.
  * Players 0 and 2 play a game, since the skill of player 2 is higher than that of player 0, player 2 wins. The resulting queue is `[2,3,4,1,0]`.
  * Players 2 and 3 play a game, since the skill of player 2 is higher than that of player 3, player 2 wins. The resulting queue is `[2,4,1,0,3]`.



Player 2 won `k = 2` games in a row, so the winner is player 2.

**Example 2:**

**Input:** skills = [2,5,4], k = 3

**Output:** 1

**Explanation:**

Initially, the queue of players is `[0,1,2]`. The following process happens:

  * Players 0 and 1 play a game, since the skill of player 1 is higher than that of player 0, player 1 wins. The resulting queue is `[1,2,0]`.
  * Players 1 and 2 play a game, since the skill of player 1 is higher than that of player 2, player 1 wins. The resulting queue is `[1,0,2]`.
  * Players 1 and 0 play a game, since the skill of player 1 is higher than that of player 0, player 1 wins. The resulting queue is `[1,2,0]`.



Player 1 won `k = 3` games in a row, so the winner is player 1.

**Constraints:**

  * `n == skills.length`
  * `2 <= n <= 10^5`
  * `1 <= k <= 10^9`
  * `1 <= skills[i] <= 10^6`
  * All integers in `skills` are unique.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3175_FindTheFirstPlayerToWinKGamesInARow.java`](./Solution3175_FindTheFirstPlayerToWinKGamesInARow.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Note this problem is almost same as problem
[1535. Find the Winner of an Array Game](https://leetcode.com/problems/find-the-winner-of-an-array-game/discuss/768007/JavaC%2B%2BPython-One-Pass-O(1)-Space)
<br>

**Intuition**

If we iterate all `a` in `A`,
and no one win `k` rounds,
then the current winner must be `max(A)`,
and no one can best `max(A)`.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/find-the-first-player-to-win-k-games-in-a-row/solutions/5280219/)_

```java
import java.util.*;

public class Solution3175_FindTheFirstPlayerToWinKGamesInARow {
    public int findWinningPlayer(int[] skills, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3175_FindTheFirstPlayerToWinKGamesInARowTest.java`](../../../../../../test/java/leetcode/arrays/lc_3175_find_the_first_player_to_win_k_games_in_a_row/java/Solution3175_FindTheFirstPlayerToWinKGamesInARowTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
