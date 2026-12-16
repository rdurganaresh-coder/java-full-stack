<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1900 — The Earliest and Latest Rounds Where Players Compete

### *Dynamic Programming · Dynamic Programming, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1900** | 🔴 Hard | Dynamic Programming, Memoization | [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1.java`](./Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1.java) · [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach2.java`](./Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach2.java) · [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach3.java`](./Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach3.java) | [Open Problem](https://leetcode.com/problems/the-earliest-and-latest-rounds-where-players-compete/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a tournament where `n` players are participating. The players are standing in a single row and are numbered from `1` to `n` based on their **initial** standing position (player `1` is the first player in the row, player `2` is the second player in the row, etc.).

The tournament consists of multiple rounds (starting from round number `1`). In each round, the `i^th` player from the front of the row competes against the `i^th` player from the end of the row, and the winner advances to the next round. When the number of players is odd for the current round, the player in the middle automatically advances to the next round.

  * For example, if the row consists of players `1, 2, 4, 6, 7`
    * Player `1` competes against player `7`.
    * Player `2` competes against player `6`.
    * Player `4` automatically advances to the next round.



After each round is over, the winners are lined back up in the row based on the **original ordering** assigned to them initially (ascending order).

The players numbered `firstPlayer` and `secondPlayer` are the best in the tournament. They can win against any other player before they compete against each other. If any two other players compete against each other, either of them might win, and thus you may **choose** the outcome of this round.

Given the integers `n`, `firstPlayer`, and `secondPlayer`, return _an integer array containing two values, the**earliest** possible round number and the **latest** possible round number in which these two players will compete against each other, respectively_.

**Example 1:**
    
    
    **Input:** n = 11, firstPlayer = 2, secondPlayer = 4
    **Output:** [3,4]
    **Explanation:**
    One possible scenario which leads to the earliest round number:
    First round: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11
    Second round: 2, 3, 4, 5, 6, 11
    Third round: 2, 3, 4
    One possible scenario which leads to the latest round number:
    First round: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11
    Second round: 1, 2, 3, 4, 5, 6
    Third round: 1, 2, 4
    Fourth round: 2, 4
    

**Example 2:**
    
    
    **Input:** n = 5, firstPlayer = 1, secondPlayer = 5
    **Output:** [1,1]
    **Explanation:** The players numbered 1 and 5 compete in the first round.
    There is no way to make them compete in any other round.
    

**Constraints:**

  * `2 <= n <= 28`
  * `1 <= firstPlayer < secondPlayer <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1.java`](./Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1.java)

```java
import java.util.*;

public class Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1 {

    private int[][][] F = new int[30][30][30];
    private int[][][] G = new int[30][30][30];

    private int[] dp(int n, int f, int s) {
        if (F[n][f][s] != 0) {
            return new int[] { F[n][f][s], G[n][f][s] };
        }
        if (f + s == n + 1) {
            return new int[] { 1, 1 };
        }
        // F(n,f,s) = F(n, n + 1 - s, n + 1 - f)
        if (f + s > n + 1) {
            int[] res = dp(n, n + 1 - s, n + 1 - f);
            F[n][f][s] = res[0];
            G[n][f][s] = res[1];
            return new int[] { F[n][f][s], G[n][f][s] };
        }

        int earliest = Integer.MAX_VALUE;
        int latest = Integer.MIN_VALUE;
        int n_half = (n + 1) / 2;
        if (s <= n_half) {
            // On the left or in the middle
            for (int i = 0; i < f; ++i) {
                for (int j = 0; j < s - f; ++j) {
                    int[] res = dp(n_half, i + 1, i + j + 2);
                    earliest = Math.min(earliest, res[0]);
                    latest = Math.max(latest, res[1]);
                }
            }
        } else {
            // s on the right
            int s_prime = n + 1 - s;
            int mid = (n - 2 * s_prime + 1) / 2;
            for (int i = 0; i < f; ++i) {
                for (int j = 0; j < s_prime - f; ++j) {
                    int[] res = dp(n_half, i + 1, i + j + mid + 2);
                    earliest = Math.min(earliest, res[0]);
                    latest = Math.max(latest, res[1]);
                }
            }
        }

        F[n][f][s] = earliest + 1;
        G[n][f][s] = latest + 1;
        return new int[] { F[n][f][s], G[n][f][s] };
    }

    public int[] earliestAndLatest(int n, int firstPlayer, int secondPlayer) {
        // F(n,f,s) = F(n,s,f)
        if (firstPlayer > secondPlayer) {
            int temp = firstPlayer;
            firstPlayer = secondPlayer;
            secondPlayer = temp;
        }

        int[] res = dp(n, firstPlayer, secondPlayer);
        return new int[] { res[0], res[1] };
    }
}
```

### 💡 Approach 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥Beats 100% + 0 MS 🔥 | 🌟 O(1) 🌟 | 🔥 DP + Math 🔥 — [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach2.java`](./Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach2.java)

#### 📝 Explanation

---

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

Imagine there's a **single-elimination tournament where players face off in pairs from opposite ends**: `first` vs `last`, `second` vs `second-last`, etc. The **winners move to the next round**, and this continues until **there's one winner**. Among all these players, `firstPlayer` and `secondPlayer` are the strongest — they **can beat everyone else**. The only uncertainty in **this setup comes from how other weaker players play — since they can win or lose arbitrarily, we must consider all possible match outcomes for them**. Our goal is to find out the `earliest` and `latest` round where `firstPlayer` and `secondPlayer` can potentially face each other. To solve this, we use recursive simulation: **we simulate all the ways the two players can progress through rounds** **given they never lose**, and for each configuration, we update the `earliest` and `latest` possible round when **they might meet. We reduce the problem to smaller tournaments each time by calculating new positions in the next round, depending on how many matches happened before**. This continues until the two players are scheduled to meet, at which point we **return that round**. We also exploit **symmetry to reduce unnecessary work — always keeping the smaller-numbered player on the** `left` side.

**📜🔢 Approach**

`Step 1` **Understand the Game Format**

- This is a **single-elimination tournament**.
- In **each round**
    -  The `first` **player competes** with `last`, `second` with `second-last`
- If there's an **odd number of players**
    -  The `middle` **player automatically advances**.
- The players `firstPlayer` and `secondPlayer` are the **strongest**
    - They never **lose unless they face each other**.

`Step 2` **Handle Base Case — Do They Meet in This Round?**

- In **every round**
    -  check if `firstPlayer` and `secondPlayer` are **facing each other**.
- They face each other if `firstPlayer + secondPlayer == n + 1`
- They're **paired from opposite ends**.
- If yes:
    - return `{1, 1}`
    - They meet in **round 1** — both `earliest` and `latest`.

`Step 3` **Normalize the Players’ Position**

- To **make things easier**, always keep **smaller-numbered player** on `left`.
- So set
    - `p1 = min(firstPlayer, secondPlayer)`
    - `p2 = max(firstPlayer, secondPlayer)`.

`Step 4` **Divide Players into Zones**

- Now, **imagine the current lineup of players**:
   -  `a` = **number of players before** `p1`
   -  `b` = **number of players between** `p1 & p2`
   -  `c` = **number of players after** `p2`

`Step 5` **Simulate All Valid Matchups**

- Since all players,
    - except `p1` and `p2` can `win` or `lose` arbitrarily, you simulate **all combinations of players who can advance from zones** `a, b, c`.
- For each **configuration of survivors from current, recursively calculate**:
    -  What round `p1` and `p2` will **meet in the next reduced round**
    - tournament size becomes `(n + 1) / 2`.
- You map `p1` and `p2`'s new **positions in the next round based on how many other matches happen before them**.

`Step 6` **Track the Minimum and Maximum Rounds**

- In **each recursive simulation**:
   -  Keep track of the **minimum round**, `earliest` time they **could meet**.
   -  Also track **maximum round**, `latest` time they could **possibly meet**.
 - Add `+1` to each recursive `result`, since you **move one round deeper**.

`Step 7` **Return the Final Answer**

- After **exploring all combinations**
    - Return `{minRound, maxRound}`
    - the `earliest` & `latest` round **two strong players could face off**.

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

Socho ek **single-elimination tournament hai jahan players pair bana ke khelte hain opposite ends se**: `first` vs `last`, `second` vs `second-last`, etc. **Jo jeetta hai, wo next round mein chala jaata hai**, aur yeh tab tak chalta hai jab tak **sirf ek winner nahi bachta**. In sab players mein `firstPlayer` aur `secondPlayer` sabse strong hain — ye **har kisi ko hara sakte hain**. Jo bhi uncertainty hai **wo bas un weak players ki wajah se hai — kyunki wo jeet bhi sakte hain ya haar bhi, humein unke saare possible outcomes consider karne padte hain**. Hamara goal hai ki pata karein `earliest` aur `latest` round kaun sa ho sakta hai jisme `firstPlayer` aur `secondPlayer` aamne-saamne aayenge. Is problem ko solve karne ke liye hum recursive simulation use karte hain: **hum simulate karte hain ki kaise yeh dono players rounds ke through aage badh sakte hain**, **maan ke chalte hain ki yeh kabhi nahi haarte**, aur har configuration ke liye hum update karte hain `earliest` aur `latest` possible round jab **yeh mil sakte hain**. Hum problem ko har baar **chhoti tournaments mein tod dete hain by calculating ki agle round mein unki nayi position kya hogi, yeh depend karta hai ki us round mein kitne matches unse pehle ho chuke**. Yeh tab tak chalta hai jab tak yeh dono players finally aamne-saamne aa jaate hain, tab hum **us round ko return kar dete hain**. Hum yeh bhi exploit karte hain ki **problem symmetric hai — to hum unnecessary kaam avoid karne ke liye hamesha chhoti number wale player ko** `left` side pe rakhte hain.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Game Format Samjho**

- Yeh ek **single-elimination tournament** hai.
- Har **round mein**:
    - `first` player ka match `last` se hota hai, `second` ka `second-last` se.
- Agar players ka count **odd** ho:
    - To beech waala **player directly next round mein chala jaata hai**.
- `firstPlayer` aur `secondPlayer` sabse **strong** hain:
    - Yeh **kabhi nahi haarten** jab tak yeh ek dusre se nahi takraate.

`Step 2` **Base Case Check Karo — Kya Woh Iss Round Mein Mil Rahe Hain?**

- Har **round mein** yeh check karo:
    - Kya `firstPlayer` aur `secondPlayer` **ek dusre ke opposite hain**?
- Agar `firstPlayer + secondPlayer == n + 1` ho:
    - To iska matlab hai woh **aapas mein takra rahe hain**.
    - Return karo `{1, 1}` — iska matlab **pehle round mein hi mil jaayenge**.

`Step 3` **Player Positions Normalize Karo**

- Comparison ko **simple banane ke liye**:
    - Hamesha chhoti value waale player ko `left` pe rakho.
    - Set karo:
        - `p1 = min(firstPlayer, secondPlayer)`
        - `p2 = max(firstPlayer, secondPlayer)`

`Step 4` **Players Ko Zones Mein Divide Karo**

- Lineup ko imagine karo:
    - `a` = **p1 ke pehle kitne players hain**
    - `b` = **p1 aur p2 ke beech ke players**
    - `c` = **p2 ke baad ke players**

`Step 5` **Har Valid Matchup Simulate Karo**

- Sirf `p1` aur `p2` fixed hain, baaki sab **jeet ya haar sakte hain**.
- Har **possible combination of survivors ke liye**:
    - Recursive call karo to find:
        - `next round` mein `p1` aur `p2` ka position kya hoga
    - **Tournament ka size** ab `(n + 1) / 2` hoga
    - Dekho `p1` aur `p2` kaunse position **pe jaayenge based on unse pehle kitne players jeete**.

`Step 6` **Minimum aur Maximum Round Track Karo**

- Har recursive simulation mein:
    - `earliest` round **track karo jab woh mil sakte hain**.
    - `latest` round **bhi note karo**.
- Har bar result mein `+1` add karo kyunki **ek level deep ja rahe ho**.

`Step 7` **Final Answer Return Karo**

- **Jab sab combinations try ho jaayein**:
    - Return `{minRound, maxRound}`
    - Yeh batata hai ki `firstPlayer` aur `secondPlayer` **sabse jaldi aur sabse der se** kab takra sakte hain.

**⏳📊 Complexity**

- **Time Complexity** : $$O(1)$$
- **Space Complexity** : $$O(Log N)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/the-earliest-and-latest-rounds-where-players-compete/solutions/6948274/)_

```java
import java.util.*;

public class Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach2 
{
    public int[] earliestAndLatest(int n, int firstPlayer, int secondPlayer) 
    {
        // Step 1: Normalize players (ensure firstPlayer is smaller)
        int p1 = Math.min(firstPlayer, secondPlayer);
        int p2 = Math.max(firstPlayer, secondPlayer);

        // Step 2: Check base case — do they meet this round?
        if (p1 + p2 == n + 1) 
        {
            return new int[]{1, 1};
        }

        // Step 3: Small size base case
        if (n <= 4) 
        {
            return new int[]{2, 2};
        }

        int m = (n + 1) / 2;
        int minRound = Integer.MAX_VALUE;
        int maxRound = Integer.MIN_VALUE;

        // Step 4: Use symmetry to simplify
        if (p1 - 1 > n - p2) 
        {
            int t = n + 1 - p1;
            p1 = n + 1 - p2;
            p2 = t;
        }

        // Step 5: Simulate all possible outcomes
        if (p2 * 2 <= n + 1) 
        {
            int a = p1 - 1;
            int b = p2 - p1 - 1;

            for (int i = 0; i <= a; i++) {

                for (int j = 0; j <= b; j++) 
                {
                    int[] next = earliestAndLatest(m, i + 1, i + j + 2);
                    minRound = Math.min(minRound, next[0] + 1);
                    maxRound = Math.max(maxRound, next[1] + 1);
                }
            }
        } 
        else 
        {
            int p4 = n + 1 - p2;
            int a = p1 - 1;
            int b = p4 - p1 - 1;
            int c = p2 - p4 - 1;

            for (int i = 0; i <= a; i++) 
            {
                for (int j = 0; j <= b; j++) 
                {
                    int offset = i + j + 1 + (c + 1) / 2 + 1;
                    int[] next = earliestAndLatest(m, i + 1, offset);
                    minRound = Math.min(minRound, next[0] + 1);
                    maxRound = Math.max(maxRound, next[1] + 1);
                }
            }
        }

        // Step 6: Return final earliest and latest round
        return new int[]{minRound, maxRound};
    }
}
```

### 💡 Approach 3: Earliest and Latest Rounds Where Players Compete || DP || Beats 100%  — [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach3.java`](./Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach3.java)

#### 📝 Explanation

This solution performs exhaustive simulation under the following rules:

1. The two best players always win until they face each other.
2. Other matches can be controlled to *delay* or *hasten* their meeting.
3. The recursive structure explores *all valid meeting timelines*.
4. Tracks minimum and maximum round across all possibilities.

This provides the guaranteed earliest and latest round the two specified players can meet.

---

$\large\textbf{Algorithmic Explanation}$

$\textbf{1. Symmetry Reduction:}$
Because matchups are symmetric (front vs. back), we can simplify:

$$
\begin{aligned}
\text{left} &= \min \text{(firstPlayer},\ \text{secondPlayer}) \\
\text{right} &= \max \text{(firstPlayer},\ \text{secondPlayer})
\end{aligned}
$$

Then flip both if the left side is larger than the right side's mirror:

$$
\begin{aligned}
\text{IF:}  && (\text{left} - 1) > (n - \text{right}) &\Rightarrow \text{mirror both}
\end{aligned}
$$

This reduces unnecessary branches.

---

$\textbf{2. Recursive Simulation:}$

define:
- $\text{nextRound} = \left\lfloor \dfrac{n + 1}{2} \right\rfloor $: number of players in the next round

- $\text{minRound} = \infty $
- $\text{maxRound} = -\infty $

We now simulate pairings of non-important players. Two cases arise:

---

$\large\textbf{CASE A: Both Players on Same Half}$

$\text{IF:}$
$$
\begin{aligned}
&&&2\cdot\text{right}\leq n + 1
\end{aligned}
$$

$\text{THEN:}$ both are on the *left half*:

- Let:
  - $\text{preLeft} = \text{left} - 1 $: number of players before $left$
  - $\text{midGap} = \text{right} - \text{left} - 1 $: players between $left$ and $right$

We try all possible placements of opponents in front:

- For each $ i = 0 $ to $\text{preLeft} $:
  - For each $ j = 0 $ to $\text{midGap} $:
    - Simulate recursively:

    $$
    \text{res} = \text{earliestAndLatest}\left(
      \left\lfloor \dfrac{n + 1}{2} \right\rfloor,\ i + 1,\ i + j + 2
    \right)
    $$

---

$\large\textbf{CASE B: Players on Opposite Sides}$

Otherwise:

- Define:

  $$
  \text{mirrored} = n + 1 - \text{right}
  $$

- Now:

  - $\text{preLeft} = \text{left} - 1 $
  - $\text{midGap} = \text{mirrored} - \text{left} - 1 $
  - $\text{innerGap} = \text{right} - \text{mirrored} - 1 $

Loop over placements:

- For each $ i = 0 $ to $\text{preLeft} $:
  - For each $ j = 0 $ to $\text{midGap} $:

$$
\begin{aligned}
\text{res} = \text{earliestAndLatest}\left(\left\lfloor \dfrac{n + 1}{2} \right\rfloor,\ i + 1,\ i + j + 1 + \left\lfloor \dfrac{\text{innerGap} + 1}{2} \right\rfloor + 1\right)
\end{aligned}
$$

---

$\textbf{3. FINALLY:}$

After every simulation branch:

$$
\begin{aligned}
\text{minRound} &= \min(\text{minRound},\ 1 + \text{res}[0]) && \color{gray}\text{Track minimum round}\\
\text{maxRound} &= \max(\text{maxRound},\ 1 + \text{res}[1]) &&  \color{gray}\text{Track maximum round}
\end{aligned}
$$

$$
\begin{aligned}
\text{result: }\boxed{[\text{minRound},\ \text{maxRound}]}
\end{aligned}
$$

---

$\textbf{Base cases:}$
- If $\text{firstPlayer} + \text{secondPlayer} = n + 1 $, they face each other *immediately*:

$$
\begin{aligned}
\text{return } [1, 1]
\end{aligned}
$$

- If $ n \in \{3, 4\} $, the bracket is too small to allow variation:

$$
\begin{aligned}
\text{return } [2, 2]
\end{aligned}
$$
---

- *Time Complexity:*  $$
  \mathcal{O}(n^3) (average)~or~\mathcal{O}(2^n) (worst)
  $$
- *Space Complexity:*  $$
  \mathcal{O}(n)
  $$

----

$\textbf{Rigorous explanation}$

Let us define:

- $ n \in \mathbb{N} $: number of players arranged linearly and indexed $ 1 $ to $ n $
- Each round consists of matches between:
  $$
  \text{player } i \text{ vs. player } (n - i + 1),\quad i = 1 \dots \left\lfloor \frac{n}{2} \right\rfloor
  $$
- If $ n $ is odd, one middle player advances unopposed.

and two special players:

- $ a = \min(\text{firstPlayer}, \text{secondPlayer}) $
- $ b = \max(\text{firstPlayer}, \text{secondPlayer}) $

they defeat all others and will face each other once matched in a round.

the goal is to compute the minimum and maximum round $ r \in \mathbb{N} $ such that players $ a $ and $ b $ are matched according to the round matching rules.

---
$SOLUTION:$

$$\text{Round Dynamics}$$

Let $ P_r \subset \{1, 2, \dots, n\} $ be the set of player indices entering round $ r $, sorted by original index.

Then:

- In round $ r $, player $ P_r[i] $ plays against $ P_r[m - i + 1] $, where $ m = |P_r| $
- Post-match, only winners advance, sorted by original index

Let $ d_r = |P_r| $ denote number of players in round $ r $

then:

$$
\begin{aligned}
d_{r+1} = \left\lfloor \frac{d_r + 1}{2} \right\rfloor
\end{aligned}
$$
Recursively:
  $$
\begin{aligned}
  d_{r} = \left\lfloor \frac{n + 2^{r-1} - 1}{2^{r-1}} \right\rfloor
\end{aligned}
$$

---

$$\text{Conceptualization:}$$

let's assume two players $ x < y \in P_r $

In round $ r $, they face each other if and only $\textbf{IF}$:

$$
\begin{aligned}
x + y = d_r + 1
\end{aligned}
$$

That is, they are symmetric with respect to the current list of players.

---

$$\textbf{In the earliest roun d:}$$

To find the earliest possible round where players $ a $ and $ b $ meet:

We must find the minimum $ r $ such that:

$$
\begin{aligned}
a_r + b_r = d_r + 1
\end{aligned}
$$

Where $ a_r $ and $ b_r $ denote the positions (indices) of players $ a $ and $ b $ in list $ P_r $.

Since only the two special players win deterministically, all others can be arranged freely.

Thus, the adversary (us) may arrange all match outcomes to bring $ a $ and $ b $ closer by pairing them symmetrically as soon as possible.

The lower bound for the round in which they must meet is obtained when they are always placed symmetrically until:

$$
\begin{aligned}
|a_r - b_r| = 0 \text{ or } 1
\end{aligned}
$$

Depending on parity, the match is forced.

Let $ r_{min} $ be the smallest integer such that:

$$
\begin{aligned}
\left\lceil \frac{b - a - 1}{2^{r_{min} - 1}} \right\rceil = 0
\Rightarrow r_{min} = 1 + \left\lceil \log_2(b - a) \right\rceil
\end{aligned}
$$

Hence:

$$
\begin{aligned}
\boxed{
r_{min} = 1 + \left\lfloor \log_2(b - a) \right\rfloor
}
\end{aligned}
$$

or more precisely, since players are reordered each round, $ a $ and $ b $ will be matched when:

$$
\begin{aligned}
\exists r: a_r + b_r = d_r + 1
\end{aligned}
$$

And under minimum entropy configuration, this happens earliest.

---

$$\textbf{In the latest round:}$$

Now, to determine the latest round:

We want to maximize the number of rounds before $ a $ and $ b $ meet.

We observe:

- $ a $ and $ b $ cannot be made to face each other after they become adjacent or symmetric.
- To delay meeting, we must place them on opposite ends in each round.
- This ensures they never match until they are the last two players.

In each round, if the number of players is $ d $, then maximum separation is:

$$
\begin{aligned}
\text{distance}_{\max} = d - 1
\end{aligned}
$$

So the maximum number of rounds until meeting corresponds to the number of times we can halve the population while keeping both players alive.

Let:

$$
\begin{aligned}
r_{max} = \min \left\{
r \in \mathbb{N} : \text{number of players in round } r \leq 2
\right\}
\end{aligned}
$$

Given:

$$
\begin{aligned}
d_r = \left\lfloor \frac{n + 2^{r-1} - 1}{2^{r-1}} \right\rfloor
\end{aligned}
$$

Then solve:

$$
\begin{aligned}
d_r \leq 2
\Rightarrow r_{max} = \left\lceil \log_2(n) \right\rceil
\end{aligned}
$$

This is the absolute upper bound.

But if $ a $ and $ b $ meet earlier due to bracket structure, the actual maximum is smaller.

Thus, more precisely:

Define $ r $ such that:

$$
\begin{aligned}
\text{minimum separation} = \text{player positions converge under reordering}
\end{aligned}
$$

This happens when:

$$
\begin{aligned}
|a_r - b_r| \leq 1
\end{aligned}
$$

Therefore:

$$
\begin{aligned}
\boxed{
r_{max} = 1 + \left\lfloor \log_2 \left( \frac{n - 1}{2} \right) \right\rfloor
}
\end{aligned}
$$

In practice, since arbitrary match results are allowed (except those involving $ a $ and $ b $), we explore all combinations recursively to find the longest path avoiding a match.

---

$$\textbf{Conclusion}$$

Let $ a = \min(\text{firstPlayer}, \text{secondPlayer}) $ and $ b = \max(\text{firstPlayer}, \text{secondPlayer}) $. Then:

$\text{- Earliest possible round they can meet is:}$

$$
\begin{aligned}
\boxed{r_{\min} = \min \left\{ r \;\middle|\; \exists\, P_r\ \text{ such that } a_r + b_r = |P_r| + 1 \right\}}
\end{aligned}
$$

$\text{- Latest possible round they can meet is:}$

$$
\begin{aligned}
\boxed{r_{\max} = \max \left\{ r \;\middle|\; \forall\, P_1,\dots,P_{r-1},\ a,\ b\ \text{ do not match} \right\}}
\end{aligned}
$$

Where $ P_r $ is the ordered list of players in round $ r $, and positions of $ a $ and $ b $ evolve through survivor-based reduction.

This combinatorial structure justifies the recursive simulation in the algorithmic solution.

---

_Explanation source: [original post](https://leetcode.com/problems/the-earliest-and-latest-rounds-where-players-compete/solutions/6947996/)_

```java
import java.util.*;

public class Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach3 {
    public int[] earliestAndLatest(int n, int firstPlayer, int secondPlayer) {
        int left = Math.min(firstPlayer, secondPlayer);
        int right = Math.max(firstPlayer, secondPlayer);

        if (left + right == n + 1) {
            return new int[] { 1, 1 };
        }

        if (n == 3 || n == 4) {
            return new int[] { 2, 2 };
        }

        if (left - 1 > n - right) {
            int temp = n + 1 - left;
            left = n + 1 - right;
            right = temp;
        }

        int nextRound = (n + 1) / 2;
        int minRound = n;
        int maxRound = 1;

        if (right * 2 <= n + 1) {
            int preLeft = left - 1;
            int midGap = right - left - 1;
            for (int i = 0; i <= preLeft; i++) {
                for (int j = 0; j <= midGap; j++) {
                    int[] res = earliestAndLatest(nextRound, i + 1, i + j + 2);
                    minRound = Math.min(minRound, 1 + res[0]);
                    maxRound = Math.max(maxRound, 1 + res[1]);
                }
            }
        } else {
            int mirrored = n + 1 - right;
            int preLeft = left - 1;
            int midGap = mirrored - left - 1;
            int innerGap = right - mirrored - 1;
            for (int i = 0; i <= preLeft; i++) {
                for (int j = 0; j <= midGap; j++) {
                    int[] res = earliestAndLatest(nextRound, i + 1, i + j + 1 + (innerGap + 1) / 2 + 1);
                    minRound = Math.min(minRound, 1 + res[0]);
                    maxRound = Math.max(maxRound, 1 + res[1]);
                }
            }
        }
        return new int[] { minRound, maxRound };
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1900_the_earliest_and_latest_rounds_where_players_compete/java/Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1Test.java)
- [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1900_the_earliest_and_latest_rounds_where_players_compete/java/Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach2Test.java)
- [`Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1900_the_earliest_and_latest_rounds_where_players_compete/java/Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
