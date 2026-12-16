<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2410 — Maximum Matching of Players With Trainers

### *Sliding Window & Two Pointers · Array, Two Pointers, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2410** | 🟡 Medium | Array, Two Pointers, Greedy, Sorting | [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1.java`](./Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1.java) · [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2.java`](./Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2.java) · [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach3.java`](./Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-matching-of-players-with-trainers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `players`, where `players[i]` represents the **ability** of the `i^th` player. You are also given a **0-indexed** integer array `trainers`, where `trainers[j]` represents the **training capacity** of the `j^th` trainer.

The `i^th` player can **match** with the `j^th` trainer if the player's ability is **less than or equal to** the trainer's training capacity. Additionally, the `i^th` player can be matched with at most one trainer, and the `j^th` trainer can be matched with at most one player.

Return _the**maximum** number of matchings between _`players` _and_`trainers` _that satisfy these conditions._

**Example 1:**
    
    
    **Input:** players = [4,7,9], trainers = [8,2,5,8]
    **Output:** 2
    **Explanation:**
    One of the ways we can form two matchings is as follows:
    - players[0] can be matched with trainers[0] since 4 <= 8.
    - players[1] can be matched with trainers[3] since 7 <= 8.
    It can be proven that 2 is the maximum number of matchings that can be formed.
    

**Example 2:**
    
    
    **Input:** players = [1,1,1], trainers = [10]
    **Output:** 1
    **Explanation:**
    The trainer can be matched with any of the 3 players.
    Each player can only be matched with one trainer, so the maximum answer is 1.
    

**Constraints:**

  * `1 <= players.length, trainers.length <= 10^5`
  * `1 <= players[i], trainers[j] <= 10^9`



**Note:** This question is the same as [ 445: Assign Cookies.](https://leetcode.com/problems/assign-cookies/description/)

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1.java`](./Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1.java)

```java
import java.util.*;

public class Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1 {

    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers);

        int m = players.length;
        int n = trainers.length;
        int count = 0;

        int i = 0;
        int j = 0;

        while (i < m && j < n) {
            if (players[i] <= trainers[j]) {
                count++;
                i++;
                j++;
            } else {
                j++;
            }
        }

        return count;
    }
}
```

### 💡 Approach 2: 🔥BEATS 💯%🎯 | Space: O(1) |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART — [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2.java`](./Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2.java)

#### 📝 Explanation

----
----

**🧠 Intuition**

A player *`p`* can train with a trainer *`t`* only if `p ≤ t` (the trainer’s capacity is at least the player’s ability).
To maximise the number of pairings we should always give the **weakest still‑unmatched player** to the **weakest still‑available trainer who can handle them**.
Greedy sorting plus two pointers achieves exactly that and is the approach recommended in most editorial write‑ups for LeetCode 2410 “Maximum Matching of Players With Trainers”. ([leetcode.com][1], [AlgoMonster][2])

---

**✅ Approach**

1. **Sort** `players` and `trainers` in non‑decreasing order.
2. Maintain two indices `i` (players) and `j` (trainers).
3. While both arrays have elements left

   * If `players[i] ≤ trainers[j]`, we have a match → increment answer and move to next player (`i++`).
   * Whether matched or not, always move to next trainer (`j++`) because a trainer has now been considered.
4. The loop finishes when either all players are matched/checked or all trainers are used.

This “two‑pointer after sort” pattern is the standard greedy solution. ([GitHub][3], [Leetcode][4])

---

**📊 Complexity**

| Metric | Value                  | Reason                                                                                                 |
| ------ | ---------------------- | ------------------------------------------------------------------------------------------------------ |
| Time   | $O(P\log P + T\log T)$ | Sorting `players` of size *P* and `trainers` of size *T*. The subsequent scan is linear. ([GitHub][5]) |
| Space  | $O(1)$                 | Sorting can be done in‑place; only a few integers are stored.                                          |

---

**💻 Code Implementations**

----
----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/maximum-matching-of-players-with-trainers/solutions/6952473/)_

```java
import java.util.*;

public class Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2 {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers);
        int i = 0, j = 0, ans = 0;
        while (i < players.length && j < trainers.length) {
            if (players[i] <= trainers[j]) {  // can pair
                ++ans;
                ++i;
            }
            ++j;   // trainer consumed
        }
        return ans;
    }
}
```

### 💡 Approach 3:  Greedy + Two Pointer Approach || Stack Approach || Threads Hack || Beats 100%  — [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach3.java`](./Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach3.java)

#### 📝 Explanation

---
You are given two 0-indexed integer arrays:

- $players[i]$ representing the ability of the *i-th* player
- $trainers[j]$ representing the training capacity of the *j-th* trainer

Each player can be matched with at most one trainer, and each trainer with at most one player.

A valid match satisfies:

$$
\begin{aligned}
\text{players}[i] ≤ \text{trainers}[j]
\end{aligned}
$$
Return the maximum number of valid matchings.

---

$\textbf{APPROACH 1: GREEDY || TWO-POINTER}$
1. Sort both arrays in ascending order:
   - sorting ensures minimal player abilities are compared with minimal adequate trainer capacities, optimizing match usage.

2. Initialize:
   - $i = 0 →$ index for players
   - $j = 0 →$ index for trainers
   - $count = 0 →$ counter for valid matches

3. Traverse using two pointers:
   - If $players[i] ≤ trainers[j]$: valid match found
     - Increment all: $i$, $j$, and $count$
   - Else:
     - Trainer cannot match this player → move to next: incremaent $j$

4. Terminate loop when either pointer reaches the end of its respective array.

5. Return the counter $count$.

---
Time Complexity $O((n + m) \log(n + m))$

Space Complexity $$O(1)$$

---

$\textbf{SAMPLE RUN:}$

$\text{Input:}$

$\text{Sorting:}$

$\text{Matching:}$

| Player | Trainer | Match? | Explanation     |
|--------|---------|--------|-----------------|
|   4    |    2    |   ❌    | 4 > 2           |
|   4    |    5    |   ✅    | 4 ≤ 5           |
|   7    |    8    |   ✅    | 7 ≤ 8           |
|   9    |    8    |   ❌    | 9 > 8           |

$\text{Total:}$ `2`

---

**BONUS: TO ACHIEVE 100%, HERE IS THE THREADED VERSION**

> I saw this in the submissions. You can do this trick for Java and CPP

---

$\textbf{APPROACH 2: BUILT-IN STACK (INPUT DESTRUCTION)}$

> Only Efficient for languages with builtin stack:

POINTERS CAN BE CONFUSING... SO WHY NOT USE STACKS?

---
Time Complexity $O((n + m) \log(n + m))$

Space Complexity $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-matching-of-players-with-trainers/solutions/6950902/)_

```java
import java.util.*;

public class Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach3 {
    public int matchPlayersAndTrainers(int[] player, int[] trainers) {
        Arrays.sort(player);
        Arrays.sort(trainers);
        int i = 0, j = 0, count = 0;
        while (i < player.length && j < trainers.length) {
            if (player[i] <= trainers[j]) {
                i++; count++;
            }
            j++;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2410_maximum_matching_of_players_with_trainers/java/Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1Test.java)
- [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2410_maximum_matching_of_players_with_trainers/java/Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2Test.java)
- [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2410_maximum_matching_of_players_with_trainers/java/Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
