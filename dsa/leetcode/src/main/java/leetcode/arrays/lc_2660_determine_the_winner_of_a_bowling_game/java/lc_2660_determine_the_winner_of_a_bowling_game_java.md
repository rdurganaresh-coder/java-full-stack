<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2660 — Determine the Winner of a Bowling Game

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2660** | 🟢 Easy | Array, Simulation | [`Solution2660_DetermineTheWinnerOfABowlingGame.java`](./Solution2660_DetermineTheWinnerOfABowlingGame.java) | [Open Problem](https://leetcode.com/problems/determine-the-winner-of-a-bowling-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `player1` and `player2`, representing the number of pins that player 1 and player 2 hit in a bowling game, respectively.

The bowling game consists of `n` turns, and the number of pins in each turn is exactly 10.

Assume a player hits `x_i` pins in the i^th turn. The value of the i^th turn for the player is:

  * `2x_i` if the player hits 10 pins **in either (i - 1)^th or (i - 2)^th turn**.
  * Otherwise, it is `x_i`.



The **score** of the player is the sum of the values of their `n` turns.

Return

  * 1 if the score of player 1 is more than the score of player 2,
  * 2 if the score of player 2 is more than the score of player 1, and
  * 0 in case of a draw.



**Example 1:**

**Input:** player1 = [5,10,3,2], player2 = [6,5,7,3]

**Output:** 1

**Explanation:**

The score of player 1 is 5 + 10 + 2*3 + 2*2 = 25.

The score of player 2 is 6 + 5 + 7 + 3 = 21.

**Example 2:**

**Input:** player1 = [3,5,7,6], player2 = [8,10,10,2]

**Output:** 2

**Explanation:**

The score of player 1 is 3 + 5 + 7 + 6 = 21.

The score of player 2 is 8 + 10 + 2*10 + 2*2 = 42.

**Example 3:**

**Input:** player1 = [2,3], player2 = [4,1]

**Output:** 0

**Explanation:**

The score of player1 is 2 + 3 = 5.

The score of player2 is 4 + 1 = 5.

**Example 4:**

**Input:** player1 = [1,1,1,10,10,10,10], player2 = [10,10,10,10,1,1,1]

**Output:** 2

**Explanation:**

The score of player1 is 1 + 1 + 1 + 10 + 2*10 + 2*10 + 2*10 = 73.

The score of player2 is 10 + 2*10 + 2*10 + 2*10 + 2*1 + 2*1 + 1 = 75.

**Constraints:**

  * `n == player1.length == player2.length`
  * `1 <= n <= 1000`
  * `0 <= player1[i], player2[i] <= 10`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2660_DetermineTheWinnerOfABowlingGame.java`](./Solution2660_DetermineTheWinnerOfABowlingGame.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please Upvote as it really motivates me \uD83C\uDD99\uD83C\uDD99\uD83C\uDD99**

**Intuition & Approach**

<!-- Describe your approach to solving the problem. -->
**\u2022\tWe first initialize ans, s1, and  s2 to 0.  Ans will store the winner of the game, and  s1 and  s2 will store the total scores of players 1 and 2, respectively.**

**\u2022\tWe compute the total scores of players 1 and 2 by iterating over the elements of  p1 and  p2 and adding them to  s1 and  s2 , respectively.**

**\u2022\tIf the length of  p1   is greater than 1, we iterate over the elements of p1 and  p2 again, starting from the second element. For each element, we check if the previous element was a strike (score of 10) or a spare (sum of the previous two scores is 10). If either of these conditions is true, we add the current score to the total score of the corresponding player.**

**\u2022\tWe then compare the total scores of players 1 and 2. If they are equal, we set  ans  to 0, indicating a tie. If the total score of player 1 is greater than that of player 2, we set ans to 1, indicating that player 1 is the winner. Otherwise, we set  ans to 2, indicating that player 2 is the winner.**

**\u2022\tWe return  ans.**

**\u2022\tThe intuition behind this approach is that we can compute the total scores of players 1 and 2 by simply adding up the scores in their respective arrays. However, in the case of strikes and spares, the score of the current frame depends on the scores of the previous frames. Therefore, we need to iterate over the arrays again and adjust the scores accordingly. Once we have the total scores of both players, we can compare them to determine the winner of the game.**

**Complexity**

- Time complexity:o(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:o(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Please Upvote as it really motivates me \uD83C\uDD99\uD83C\uDD99\uD83C\uDD99**

**Please Upvote\uD83D\uDC4D\uD83D\uDC4D**

Thanks for visiting my solution.\uD83D\uDE0A Keep Learning
It\'s a simple way to show your appreciation and
keep me motivated. Thank you! \uD83D\uDE0A

_Explanation source: [original post](https://leetcode.com/problems/determine-the-winner-of-a-bowling-game/solutions/3468269/)_

```java
import java.util.*;

public class Solution2660_DetermineTheWinnerOfABowlingGame {
    public int isWinner(int[] player1, int[] player2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2660_DetermineTheWinnerOfABowlingGameTest.java`](../../../../../../test/java/leetcode/arrays/lc_2660_determine_the_winner_of_a_bowling_game/java/Solution2660_DetermineTheWinnerOfABowlingGameTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
