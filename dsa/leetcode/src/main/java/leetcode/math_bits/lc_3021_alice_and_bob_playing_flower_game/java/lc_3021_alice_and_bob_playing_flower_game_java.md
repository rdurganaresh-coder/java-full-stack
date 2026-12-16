<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3021 — Alice and Bob Playing Flower Game

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3021** | 🟡 Medium | Math | [`Solution3021_AliceAndBobPlayingFlowerGame_Approach1.java`](./Solution3021_AliceAndBobPlayingFlowerGame_Approach1.java) · [`Solution3021_AliceAndBobPlayingFlowerGame_Approach2.java`](./Solution3021_AliceAndBobPlayingFlowerGame_Approach2.java) · [`Solution3021_AliceAndBobPlayingFlowerGame_Approach3.java`](./Solution3021_AliceAndBobPlayingFlowerGame_Approach3.java) | [Open Problem](https://leetcode.com/problems/alice-and-bob-playing-flower-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob are playing a turn-based game on a field, with two lanes of flowers between them. There are `x` flowers in the first lane between Alice and Bob, and `y` flowers in the second lane between them.

![](./images/lc_3021_alice_and_bob_playing_flower_game_img1.png)

The game proceeds as follows:

  1. Alice takes the first turn.
  2. In each turn, a player must choose either one of the lane and pick one flower from that side.
  3. At the end of the turn, if there are no flowers left at all in either lane, the **current** player captures their opponent and wins the game.



Given two integers, `n` and `m`, the task is to compute the number of possible pairs `(x, y)` that satisfy the conditions:

  * Alice must win the game according to the described rules.
  * The number of flowers `x` in the first lane must be in the range `[1,n]`.
  * The number of flowers `y` in the second lane must be in the range `[1,m]`.



Return _the number of possible pairs_ `(x, y)` _that satisfy the conditions mentioned in the statement_.

**Example 1:**
    
    
    **Input:** n = 3, m = 2
    **Output:** 3
    **Explanation:** The following pairs satisfy conditions described in the statement: (1,2), (3,2), (2,1).
    

**Example 2:**
    
    
    **Input:** n = 1, m = 1
    **Output:** 0
    **Explanation:** No pairs satisfy the conditions described in the statement.
    

**Constraints:**

  * `1 <= n, m <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3021_AliceAndBobPlayingFlowerGame_Approach1.java`](./Solution3021_AliceAndBobPlayingFlowerGame_Approach1.java)

```java
import java.util.*;

public class Solution3021_AliceAndBobPlayingFlowerGame_Approach1 {

    public long flowerGame(int n, int m) {
        return ((long) m * n) / 2;
    }
}
```

### 💡 Approach 2: Math | 100% Beat | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution3021_AliceAndBobPlayingFlowerGame_Approach2.java`](./Solution3021_AliceAndBobPlayingFlowerGame_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The outcome depends only on whether the numbers of flowers are odd or even. Alice wins if one lane has an odd number of flowers and the other lane has an even number.
**Approach**

<!-- Describe your approach to solving the problem. -->
- There are n * m total possible pairs. Exactly half of them will have different parity (one odd, one even). Therefore the answer is n * m / 2.
**Complexity**

- Time complexity:O (1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/alice-and-bob-playing-flower-game/solutions/7133038/)_

```java
import java.util.*;

public class Solution3021_AliceAndBobPlayingFlowerGame_Approach2 {
    public long flowerGame(int n, int m) {
        return 1L * n * m / 2;
    }
}
```

### 💡 Approach 3: number of x+y=odd||beats 100% — [`Solution3021_AliceAndBobPlayingFlowerGame_Approach3.java`](./Solution3021_AliceAndBobPlayingFlowerGame_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The answer is `(n*m)//2` Why? Consider the set
$U=\{ (x, y)|x\in [1, n]\cap Z, y\in[1, m]\cap Z\}$
The set Alice can win is in fact $A=\{ (x,y)\in U|x+y\equiv 1\pmod{2}\}$, the answer is the cardinality of $A.$ Think of the chessboard.

**Approach**

<!-- Describe your approach to solving the problem. -->
 `(n*m)//2` in different languages
Add Rust solution `(n as i64)*(m as i64)>>1 `
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(1)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|0ms**

_Explanation source: [original post](https://leetcode.com/problems/alice-and-bob-playing-flower-game/solutions/7132997/)_

```java
import java.util.*;

public class Solution3021_AliceAndBobPlayingFlowerGame_Approach3 {
    public long flowerGame(int n, int m) {
        return (long)n*m/2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3021_AliceAndBobPlayingFlowerGame_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3021_alice_and_bob_playing_flower_game/java/Solution3021_AliceAndBobPlayingFlowerGame_Approach1Test.java)
- [`Solution3021_AliceAndBobPlayingFlowerGame_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3021_alice_and_bob_playing_flower_game/java/Solution3021_AliceAndBobPlayingFlowerGame_Approach2Test.java)
- [`Solution3021_AliceAndBobPlayingFlowerGame_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3021_alice_and_bob_playing_flower_game/java/Solution3021_AliceAndBobPlayingFlowerGame_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
