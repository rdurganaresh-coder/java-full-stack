<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1025 — Divisor Game

### *Dynamic Programming · Math, Dynamic Programming, Brainteaser, Game Theory, Impartial Game*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1025** | 🟢 Easy | Math, Dynamic Programming, Brainteaser, Game Theory, Impartial Game | [`Solution1025_DivisorGame_Approach1.java`](./Solution1025_DivisorGame_Approach1.java) · [`Solution1025_DivisorGame_Approach2.java`](./Solution1025_DivisorGame_Approach2.java) | [Open Problem](https://leetcode.com/problems/divisor-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob take turns playing a game, with Alice starting first.

Initially, there is a number `n` on the chalkboard. On each player's turn, that player makes a move consisting of:

  * Choosing any integer `x` with `0 < x < n` and `n % x == 0`.
  * Replacing the number `n` on the chalkboard with `n - x`.



Also, if a player cannot make a move, they lose the game.

Return `true` _if and only if Alice wins the game, assuming both players play optimally_.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** true
    **Explanation:** Alice chooses 1, and Bob has no more moves.
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** false
    **Explanation:** Alice chooses 1, Bob chooses 1, and Alice has no more moves.
    

**Constraints:**

  * `1 <= n <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple & Clean ✨ | Easy Explanation 📘 | One-Liner 💡 | Beats 100% 🔥 | Beginner-Friendly 👶✅ — [`Solution1025_DivisorGame_Approach1.java`](./Solution1025_DivisorGame_Approach1.java)

#### 📝 Explanation

**Intuition**

This is a two-player game where players take turns subtracting divisors from a number n. The key insight is that this game has a simple mathematical pattern based on whether n is even or odd. Alice (who goes first) wins if and only if n is even. This can be proven through game theory and optimal play analysis.

**Approach**

We'll use the mathematical property of optimal play:
1. **Even number advantage**: When n is even, Alice can always choose x=1 (which divides any number), leaving Bob with an odd number
2. **Odd number disadvantage**: When n is odd, all its divisors are odd, so Alice must subtract an odd number, leaving Bob with an even number
3. **Optimal strategy**: Alice wins when she can force Bob into losing positions (odd numbers)
4. **Pattern recognition**: Since the game follows optimal play, Alice wins if and only if she starts with an even number

This approach leverages the mathematical proof that even numbers are winning positions for the first player.

**Complexity**

- Time complexity: $$O(1)$$
  We only perform a single modulo operation to check parity.

- Space complexity: $$O(1)$$
  We use only a constant amount of extra space for the calculation.

**One Liner Solution**

_Explanation source: [original post](https://leetcode.com/problems/divisor-game/solutions/7143289/)_

```java
import java.util.*;

public class Solution1025_DivisorGame_Approach1 {
    public boolean divisorGame(int n) {
        if (n % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
}
```

### 💡 Approach 2: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution1025_DivisorGame_Approach2.java`](./Solution1025_DivisorGame_Approach2.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**1. Essence of the Task (Plain and Simple):**

Imagine Alice and Bob are playing a game with a certain number of candies. 🍬 Alice always goes first. The only rule? If the number of candies is even, Alice wins. If it's odd, Bob wins. This code is like a referee that checks if the initial number of candies is even or odd and declares the winner! 🏆

**2. Code:**

**3. Iteration Table (Let's see it in action with n = 4 and n = 5):**

*   **Example 1: n = 4 (Even)**

    | Step | n   | n % 2 | n % 2 == 0 | Return | Explanation                                                            |
    | ------ | --- | ----- | ---------- | ------ | ---------------------------------------------------------------------- |
    | 1    | 4   | 0     | true       | true   | n is divided by 2, remainder is 0. The condition is true, Alice wins! |

*   **Example 2: n = 5 (Odd)**

    | Step | n   | n % 2 | n % 2 == 0 | Return  | Explanation                                                              |
    | ------ | --- | ----- | ---------- | ------- | ------------------------------------------------------------------------ |
    | 1    | 5   | 1     | false      | false   | n is divided by 2, remainder is 1. The condition is false, Bob wins!    |

_Explanation source: [original post](https://leetcode.com/problems/divisor-game/solutions/6837326/)_

```java
import java.util.*;

public class Solution1025_DivisorGame_Approach2 {
    public boolean divisorGame(int n) {
        // We're checking if 'n' (the number of candies) is even.
        // '%' is the "modulus" operator. It gives us the remainder after division.
        // If the remainder when 'n' is divided by 2 is 0, it's even! 🍰
        return n % 2 == 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1025_DivisorGame_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1025_divisor_game/java/Solution1025_DivisorGame_Approach1Test.java)
- [`Solution1025_DivisorGame_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1025_divisor_game/java/Solution1025_DivisorGame_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
