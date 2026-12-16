<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3222 — Find the Winning Player in Coin Game

### *Bit Manipulation & Math · Math, Simulation, Game Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3222** | 🟢 Easy | Math, Simulation, Game Theory | [`Solution3222_FindTheWinningPlayerInCoinGame_Approach1.java`](./Solution3222_FindTheWinningPlayerInCoinGame_Approach1.java) · [`Solution3222_FindTheWinningPlayerInCoinGame_Approach2.java`](./Solution3222_FindTheWinningPlayerInCoinGame_Approach2.java) · [`Solution3222_FindTheWinningPlayerInCoinGame_Approach3.java`](./Solution3222_FindTheWinningPlayerInCoinGame_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-winning-player-in-coin-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **positive** integers `x` and `y`, denoting the number of coins with values 75 and 10 _respectively_.

Alice and Bob are playing a game. Each turn, starting with **Alice** , the player must pick up coins with a **total** value 115. If the player is unable to do so, they **lose** the game.

Return the _name_ of the player who wins the game if both players play **optimally**.

**Example 1:**

**Input:** x = 2, y = 7

**Output:** "Alice"

**Explanation:**

The game ends in a single turn:

  * Alice picks 1 coin with a value of 75 and 4 coins with a value of 10.



**Example 2:**

**Input:** x = 4, y = 11

**Output:** "Bob"

**Explanation:**

The game ends in 2 turns:

  * Alice picks 1 coin with a value of 75 and 4 coins with a value of 10.
  * Bob picks 1 coin with a value of 75 and 4 coins with a value of 10.



**Constraints:**

  * `1 <= x, y <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: JAVA || SIMPLE APPROACH 🚀|| EASY TO UNDERSTAND✅ || 0MS || BEATS 100 %💯 — [`Solution3222_FindTheWinningPlayerInCoinGame_Approach1.java`](./Solution3222_FindTheWinningPlayerInCoinGame_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->O(1)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->O(1)

_Explanation source: [original post](https://leetcode.com/problems/find-the-winning-player-in-coin-game/solutions/6449271/)_

```java
import java.util.*;

public class Solution3222_FindTheWinningPlayerInCoinGame_Approach1 {
    public String winningPlayer(int x, int y) {
        int player = 1;
        while(x >= 1 && y >= 4)
        {
            player = player == 1 ? 2 : 1;
            x -= 1;
            y-=4;
        }
        return player == 1 ? "Bob" : "Alice";
    }
}
```

### 💡 Approach 2: ✅ One Line | Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution3222_FindTheWinningPlayerInCoinGame_Approach2.java`](./Solution3222_FindTheWinningPlayerInCoinGame_Approach2.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**1. The Gist of the Code**

Imagine you and your friend are playing a game with two kinds of coins: fancy ones (let's say they're gold) and regular ones (let's say they're silver). You want to know who will win if you and your friend take turns grabbing the coins. This code figures out who gets the last grab, which determines the winner!

**2. The Code**

**3. Breaking Down the Magic Formula**

Let's understand that line of code and the thought process to arrive to it:
* It's beneficial for a player to select "7 gold" coins over many "1 gold" coin scenarios. Thus, it makes sense to reduce this to taking as many gold coins, and then, when gold coins are limited, make a tradeoff with silver ones. That is the essence of Math.min(x, y / 4).

* It's not always easy to find a pattern, and given all of the scenarios it's hard to reason about the optimal selection. If there are less than 4 silvers, taking silver is never a win! It's about determining *when* should a player consider *taking silver* over the *gold* coins. The ratio to get silver coins and be equal to a gold coin, is 4 to 1. (Gold coins are valued "higher", while it takes 4 silver coins to add up to the *same price* as one gold). This is what makes this "a valid" and fast implementation of the game

* Then, if Math.min(x, y / 4) % 2 == 1, then it's Alice, because the player took the coin on odd intervals. If it returns 0, it's Bob.

**4. Iteration Table (x = 5, y = 17)**

Let's see what happens with `x = 5` gold coins and `y = 17` silver coins:

| Step                          | Variable   | Value  | Explanation                                                                  |
| ----------------------------- | ---------- | ------ | ---------------------------------------------------------------------------- |
| Input                         | x          | 5      | Alice starts with 5 gold coins.                                             |
| Input                         | y          | 17     | Alice starts with 17 silver coins.                                          |
| `Math.min(x, y / 4)`           | `x, y / 4` | 5, 4   |  Value is 4 because there is not enough silver to go for the last 5/5 =4/4 tradeoff.               |
| `% 2`                          | 4  | 4%2=0                                  | Take the remainder of 4 divided by 2, it's equal to 0                             |
|  % 2 == 1           | 0 == 1  | false                                |                                |
| Output  | Result   | "Bob" | Bob Wins!     |

_Explanation source: [original post](https://leetcode.com/problems/find-the-winning-player-in-coin-game/solutions/6853902/)_

```java
import java.util.*;

public class Solution3222_FindTheWinningPlayerInCoinGame_Approach2 {
    public String winningPlayer(int x, int y) {
        // x: The number of fancy (gold) coins.
        // y: The number of regular (silver) coins.

        return Math.min(x, y / 4) % 2 == 1 ? "Alice" : "Bob";
    }
}
```

### 💡 Approach 3:  Java🍵|Beats 100%✅|Easy🔥 — [`Solution3222_FindTheWinningPlayerInCoinGame_Approach3.java`](./Solution3222_FindTheWinningPlayerInCoinGame_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity: **O(1)**

- Space complexity: **O(1)**

_Explanation source: [original post](https://leetcode.com/problems/find-the-winning-player-in-coin-game/solutions/6331796/)_

```java
import java.util.*;

public class Solution3222_FindTheWinningPlayerInCoinGame_Approach3 {
    public String winningPlayer(int x, int y) {
        return (Math.min(x,y/4)%2==1)?"Alice":"Bob";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3222_FindTheWinningPlayerInCoinGame_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3222_find_the_winning_player_in_coin_game/java/Solution3222_FindTheWinningPlayerInCoinGame_Approach1Test.java)
- [`Solution3222_FindTheWinningPlayerInCoinGame_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3222_find_the_winning_player_in_coin_game/java/Solution3222_FindTheWinningPlayerInCoinGame_Approach2Test.java)
- [`Solution3222_FindTheWinningPlayerInCoinGame_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3222_find_the_winning_player_in_coin_game/java/Solution3222_FindTheWinningPlayerInCoinGame_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
