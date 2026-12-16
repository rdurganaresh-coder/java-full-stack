<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3360 — Stone Removal Game

### *Bit Manipulation & Math · Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3360** | 🟢 Easy | Math, Simulation | [`Solution3360_StoneRemovalGame_Approach1.java`](./Solution3360_StoneRemovalGame_Approach1.java) · [`Solution3360_StoneRemovalGame_Approach2.java`](./Solution3360_StoneRemovalGame_Approach2.java) · [`Solution3360_StoneRemovalGame_Approach3.java`](./Solution3360_StoneRemovalGame_Approach3.java) | [Open Problem](https://leetcode.com/problems/stone-removal-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob are playing a game where they take turns removing stones from a pile, with _Alice going first_.

  * Alice starts by removing **exactly** 10 stones on her first turn.
  * For each subsequent turn, each player removes **exactly 1 fewer** stone than the previous opponent.



The player who cannot make a move loses the game.

Given a positive integer `n`, representing the initial total number of stones in the pile, return `true` if Alice wins the game and `false` otherwise.

**Example 1:**

**Input:** n = 12

**Output:** true

**Explanation:**

  * Alice removes 10 stones on her first turn, leaving 2 stones for Bob.
  * Bob cannot remove 9 stones, so Alice wins.



**Example 2:**

**Input:** n = 1

**Output:** false

**Explanation:**

  * Alice cannot remove 10 stones, so Alice loses.



**Constraints:**

  * `1 <= n <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3360_StoneRemovalGame_Approach1.java`](./Solution3360_StoneRemovalGame_Approach1.java)

```java
import java.util.*;

public class Solution3360_StoneRemovalGame_Approach1 {

    public boolean canAliceWin(int n) {
        int take = 10,
            k = 0;
        while (n >= take) {
            n -= take;
            take--;
            k++;
        }
        return k % 2 == 1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3360_StoneRemovalGame_Approach2.java`](./Solution3360_StoneRemovalGame_Approach2.java)

```java
import java.util.*;

public class Solution3360_StoneRemovalGame_Approach2 {

    public boolean canAliceWin(int n) {
        int k = (int) ((21 - Math.sqrt(441 - 8 * n)) / 2);
        return k % 2 == 1;
    }
}
```

### 💡 Approach 3: Bitmasking | Simulation | Mathematics | Bit Optimization | Beats 100% — [`Solution3360_StoneRemovalGame_Approach3.java`](./Solution3360_StoneRemovalGame_Approach3.java)

#### 📝 Explanation

**Intuition**

We remove the required number of $stones$ on each turn, decreasing it by one after every successful move.

- $Alice$ starts by removing $10$ stones, and each subsequent turn removes one less stone than the previous.

- Thus, the $cumulative$ sums for each turn $t$ are:

$$
\begin{aligned}
S_1 &= 10 \\
S_2 &= 10+9 \\
S_3 &= 10+9+8 \\
&~\text{or}\\
S_{t-1} &\leq n \leq S_{t_{}}-1
\end{aligned}
$$

Applying this $range$ to each turn gives us the following table:

{:align=center}

---

As we can observe from the table, the $range$ containing the initial number of stones $n$ determines the first unsuccessful turn $t$.

Since $Alice$ starts first, and players alternate turns:

- If $t$ is odd, it is $Alice$'s turn, so she cannot complete the required removal and loses.
- Otherwise, If $t$ is even, it is $Bob$'s turn, and $Alice$ wins.

Hence, $Alice$ wins when $t$ is even; otherwise, she loses.

---

**Using Bit Masking**

We can encode the win/loss pattern for all possible values of $n$ in a single integer.

From the ranges we derived, $Alice$'s win/loss pattern for $n$ from $0$ to $50$ is:

We can store this pattern in the bits of a $single~integer$, where bit $n$ stores the answer for an initial pile of $n$ stones:

- A bit of $0$ means $Alice$ loses.
- A bit of $1$ means $Alice$ wins.

---
This gives us the bitmask:

$$
\begin{aligned}
M & = \texttt{110000111110000001111111000000001111111110000000000}_2\\
M &= \texttt{61F03F807FC00}_{16}
\end{aligned}
$$

To retrieve the solution for a given $n$, we shift the bitmask right by $n$ positions, moving bit $n$ to the least significant position.

- Applying $\&~1$ extracts the $parity~bit$.
- Thus, we can answer the problem with a single bitwise expression:

---

**Using Ordered Conditions**

{:align=center}

---

**General Solution**

We start with $pile = 10$ and turn $t = false$, since $Alice$ moves first.

- If $n \geq pile$, we subtract $pile$ from $n$, decrease $pile$ by one, and toggle $t$.
- Once $n < pile$, the current player loses.
  - If it is $Bob$'s turn, $Alice$ wins, otherwise, she loses.

We return $t$, which is only $true$ if $Alice$ wins.

---

**Mathematical Approach**

From $Approach~1$, we know that Alice wins exactly when the first unsuccessful turn $t$ is even. Here, we derive an expression to determine $t$ directly from the initial number of stones $n$.

We can express $S_t$ using the arithmetic series formula:

$$
\begin{aligned}
S_t &= 10+9+\cdots+(11-t)\\
&= \frac{t(10+11-t)}{2}\\
&= \frac{t(21-t)}{2}
\end{aligned}
$$

---

The first unsuccessful turn $t$ is the smallest turn for which we do not have enough stones to complete the required removal:

$$
\begin{aligned}
n \leq S_t-1
\end{aligned}
$$

Substituting the expression for $S_t$ and rearranging, we get:

$$
\begin{aligned}
n &\leq \frac{t(21-t)}{2}-1\\
2n &\leq 21t-t^2-2\\
t^2-21t+2n+2 &\leq 0
\end{aligned}
$$

We now have a quadratic inequality in terms of $t$.

---

**Solving the Quadratic**

Let:

$$
\begin{aligned}
z = t^2-21t+2n+2
\end{aligned}
$$

{:align=center}

We treat $n$ as a constant, and set the inequality to zero:

$$
\begin{aligned}
t^2-21t+(2n+2)=0
\end{aligned}
$$

Applying the quadratic formula, we get:

$$
\begin{aligned}
t &= \frac{21\pm\sqrt{21^2-4(2n+2)}}{2}\\
&= \frac{21\pm\sqrt{433-8n}}{2}
\end{aligned}
$$

{:align=center}

Let $q=\sqrt{433-8n}$. The two roots are:

$$
\begin{aligned}
t_1&=\frac{21-q}{2}&&&
t_2&=\frac{21+q}{2}
\end{aligned}
$$

---
Since the parabola opens upward, the quadratic inequality holds between the two roots.

We need the smallest integer $t$ that satisfies the inequality, so we use the lower root:

$$
\begin{aligned}
t\geq\frac{21-q}{2}
\end{aligned}
$$

> Since $n\leq50$, we have $q\geq\sqrt{33}>5$, making the upper root greater than $13$.

{:align=center}

Thus, we only need the lower root to determine corresponding number of $turns$.

---
**Deriving the Integer Expression**

Since $t$ is the smallest integer satisfying the inequality, the previous integer $t-1$ must be smaller than the lower root:

$$
\begin{aligned}
t-1 < \frac{21-q}{2} \leq t
\end{aligned}
$$

- Rearranging both sides gives:

$$
\begin{aligned}
21-2t \leq q < 23-2t
\end{aligned}
$$

- Subtracting $1$ to each sides, we obtain:

$$
\begin{aligned}
20-2t \leq q-1 < 22-2t
\end{aligned}
$$

---
To express this as an integer, we take floor of the result:

- Since both bounds are integers, taking the floor gives:

$$
\begin{aligned}
20-2t
\leq \lfloor q-1\rfloor
\leq 21-2t
\end{aligned}
$$

- Substituting $q=\sqrt{433-8n}$, we obtain:

$$
\begin{aligned}
20-2t
\leq
\left\lfloor\sqrt{433-8n}-1\right\rfloor
\leq 21-2t
\end{aligned}
$$
---

**Finding the First Unsuccessful Turn**

Let

$$
\begin{aligned}
m=\left\lfloor\sqrt{433-8n}-1\right\rfloor
\end{aligned}
$$

From our derived bounds, we have:

$$
\begin{aligned}
20-2t &\leq m \leq 21-2t\\
20-m &\leq 2t \leq 21-m
\end{aligned}
$$

Dividing by $2$ and taking the integer part, we obtain the first unsuccessful turn:

$$
\begin{aligned}
t=\left\lfloor\frac{21-m}{2}\right\rfloor
\end{aligned}
$$

---

**Bitwise Optimization**

We only need to know whether $t$ is odd or even to determine the winner. From our bounds, $m$ can only have one of two values.

**When $t$ is even**

- Let $t=2k$. Then:

$$
\begin{aligned}
m &= 20-4k = 4(5-k)\\
&\text{or}\\
m &= 19-4k = 4(4-k)+3
\end{aligned}
$$

Thus, the remainder of $m$ modulo $4$ is $2$ or $3$.

---
We can distinguish these two groups using a bitwise $\texttt{AND}$ with $2$:

- For remainders $0$ and $1$, $m~\&~2$ gives $0$.
- For remainders $2$ and $3$, $m~\&~2$ gives $2$.

Therefore, $m~\&~2$ is zero exactly when $t$ is even. Since Alice wins when $t$ is even, our final condition is:

$$
\begin{aligned}
\boxed{(m\ \&\ 2)=0}
\end{aligned}
$$

_Explanation source: [original post](https://leetcode.com/problems/stone-removal-game/solutions/8624848/)_

```java
import java.util.*;

public class Solution3360_StoneRemovalGame_Approach3 {
    public boolean canAliceWin(int n) {
        return (0x61F03F807FC00L >> n & 1) == 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3360_StoneRemovalGame_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3360_stone_removal_game/java/Solution3360_StoneRemovalGame_Approach1Test.java)
- [`Solution3360_StoneRemovalGame_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3360_stone_removal_game/java/Solution3360_StoneRemovalGame_Approach2Test.java)
- [`Solution3360_StoneRemovalGame_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3360_stone_removal_game/java/Solution3360_StoneRemovalGame_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
