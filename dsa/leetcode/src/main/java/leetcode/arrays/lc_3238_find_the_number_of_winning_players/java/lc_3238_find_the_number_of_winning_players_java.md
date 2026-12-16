<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3238 — Find the Number of Winning Players

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3238** | 🟢 Easy | Array, Hash Table, Counting | [`Solution3238_FindTheNumberOfWinningPlayers_Approach1.java`](./Solution3238_FindTheNumberOfWinningPlayers_Approach1.java) · [`Solution3238_FindTheNumberOfWinningPlayers_Approach2.java`](./Solution3238_FindTheNumberOfWinningPlayers_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-number-of-winning-players/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` representing the number of players in a game and a 2D array `pick` where `pick[i] = [x_i, y_i]` represents that the player `x_i` picked a ball of color `y_i`.

Player `i` **wins** the game if they pick **strictly more** than `i` balls of the **same** color. In other words,

  * Player 0 wins if they pick any ball.
  * Player 1 wins if they pick at least two balls of the _same_ color.
  * ...
  * Player `i` wins if they pick at least `i + 1` balls of the _same_ color.



Return the number of players who **win** the game.

**Note** that _multiple_ players can win the game.

**Example 1:**

**Input:** n = 4, pick = [[0,0],[1,0],[1,0],[2,1],[2,1],[2,0]]

**Output:** 2

**Explanation:**

Player 0 and player 1 win the game, while players 2 and 3 do not win.

**Example 2:**

**Input:** n = 5, pick = [[1,1],[1,2],[1,3],[1,4]]

**Output:** 0

**Explanation:**

No player wins the game.

**Example 3:**

**Input:** n = 5, pick = [[1,1],[2,4],[2,4],[2,4]]

**Output:** 1

**Explanation:**

Player 2 wins the game by picking 3 balls with color 4.

**Constraints:**

  * `2 <= n <= 10`
  * `1 <= pick.length <= 100`
  * `pick[i].length == 2`
  * `0 <= x_i <= n - 1 `
  * `0 <= y_i <= 10`

---

## ☕ Java Solutions

### 💡 Approach 1: 100% Beats || Easy to Understand || Simple — [`Solution3238_FindTheNumberOfWinningPlayers_Approach1.java`](./Solution3238_FindTheNumberOfWinningPlayers_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-winning-players/solutions/6657012/)_

```java
import java.util.*;

public class Solution3238_FindTheNumberOfWinningPlayers_Approach1 {
    public int winningPlayerCount(int n, int[][] pick) {
        int[][] ans = new int[n][11];
        int count = 0;
        int[] players = new int[n];

        for(int[] p : pick) {
            int player = p[0];
            int color = p[1];

            ans[player][color]++;

            if(ans[player][color] > player && players[player] == 0) {
                count++;
                players[player] = 1;
            }
        }
        return count;
    }
}
```

### 💡 Approach 2: Easy | Beats 100% | Java — [`Solution3238_FindTheNumberOfWinningPlayers_Approach2.java`](./Solution3238_FindTheNumberOfWinningPlayers_Approach2.java)

#### 📝 Explanation

**Approach**

- Initialize `count` to track the number of winning players
- Iterate through each `player` from `0` to `n - 1`
	- Create a `colors` array of size 11 to track pick counts for each color for the current player
	- Iterate through each pick `p` in `pick`
		- If `p[0]` matches the current `player`
			- Increment `colors[p[1]]` and check if it exceeds `player`
			- If it `true` increment `count` and break out of the inner loop
- Return `count` as the final result

**Complexity**

- Time complexity:
O(n * m) - We iterate through all `n` players, and for each player we scan all `m` records in `pick`

- Space complexity:
O(1) - The `colors` array has a fixed size of 11 regardless of input size

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-winning-players/solutions/8407309/)_

```java
import java.util.*;

public class Solution3238_FindTheNumberOfWinningPlayers_Approach2 {
    public int winningPlayerCount(int n, int[][] pick) {

        int count = 0;

        for (int player = 0; player < n; player++) {

            int[] colors = new int[11];

            for (int[] p : pick) {

                if (player == p[0]) {

                    if (++colors[p[1]] > player) {
                        count++;
                        break;
                    }
                }
            }
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3238_FindTheNumberOfWinningPlayers_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3238_find_the_number_of_winning_players/java/Solution3238_FindTheNumberOfWinningPlayers_Approach1Test.java)
- [`Solution3238_FindTheNumberOfWinningPlayers_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3238_find_the_number_of_winning_players/java/Solution3238_FindTheNumberOfWinningPlayers_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
