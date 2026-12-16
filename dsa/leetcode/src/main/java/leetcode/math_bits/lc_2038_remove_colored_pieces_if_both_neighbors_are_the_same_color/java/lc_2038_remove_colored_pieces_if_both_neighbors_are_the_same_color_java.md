<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2038 — Remove Colored Pieces if Both Neighbors are the Same Color

### *Bit Manipulation & Math · Math, String, Greedy, Game Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2038** | 🟡 Medium | Math, String, Greedy, Game Theory | [`Solution2038_RemoveColoredPiecesIfBothNeighborsAreTheSameColor.java`](./Solution2038_RemoveColoredPiecesIfBothNeighborsAreTheSameColor.java) | [Open Problem](https://leetcode.com/problems/remove-colored-pieces-if-both-neighbors-are-the-same-color/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` pieces arranged in a line, and each piece is colored either by `'A'` or by `'B'`. You are given a string `colors` of length `n` where `colors[i]` is the color of the `i^th` piece.

Alice and Bob are playing a game where they take **alternating turns** removing pieces from the line. In this game, Alice moves**first**.

  * Alice is only allowed to remove a piece colored `'A'` if **both its neighbors** are also colored `'A'`. She is **not allowed** to remove pieces that are colored `'B'`.
  * Bob is only allowed to remove a piece colored `'B'` if **both its neighbors** are also colored `'B'`. He is **not allowed** to remove pieces that are colored `'A'`.
  * Alice and Bob **cannot** remove pieces from the edge of the line.
  * If a player cannot make a move on their turn, that player **loses** and the other player **wins**.



Assuming Alice and Bob play optimally, return `true` _if Alice wins, or return_`false` _if Bob wins_.

**Example 1:**
    
    
    **Input:** colors = "AAABABB"
    **Output:** true
    **Explanation:**
    A _A_ ABABB -> AABABB
    Alice moves first.
    She removes the second 'A' from the left since that is the only 'A' whose neighbors are both 'A'.
    
    Now it's Bob's turn.
    Bob cannot make a move on his turn since there are no 'B's whose neighbors are both 'B'.
    Thus, Alice wins, so return true.
    

**Example 2:**
    
    
    **Input:** colors = "AA"
    **Output:** false
    **Explanation:**
    Alice has her turn first.
    There are only two 'A's and both are on the edge of the line, so she cannot move on her turn.
    Thus, Bob wins, so return false.
    

**Example 3:**
    
    
    **Input:** colors = "ABBBBBBBAAA"
    **Output:** false
    **Explanation:**
    ABBBBBBBA _A_ A -> ABBBBBBBAA
    Alice moves first.
    Her only option is to remove the second to last 'A' from the right.
    
    ABBBB _B_ BBAA -> ABBBBBBAA
    Next is Bob's turn.
    He has many options for which 'B' piece to remove. He can pick any.
    
    On Alice's second turn, she has no more pieces that she can remove.
    Thus, Bob wins, so return false.
    

**Constraints:**

  * `1 <= colors.length <= 10^5`
  * `colors` consists of only the letters `'A'` and `'B'`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution2038_RemoveColoredPiecesIfBothNeighborsAreTheSameColor.java`](./Solution2038_RemoveColoredPiecesIfBothNeighborsAreTheSameColor.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Count "AAA" and "BBB" and compare them

You can only remove an A that is surrounded by two other A\'s.
So if you keep on removing valid A\'s, then the valid B\'s are not affected. Same goes for all valid B\'s.
You just count all the valid A\'s and valid B\'s. At each turn, Alice removes a valid A and the count of all valid A\'s (countA) decreases by one. Similarly after Bob\'s turn, countB decreases by one.
So if countA > countB, then a turn comes when Bob has no valid B\'s to remove. So he loses and Alice wins. You return TRUE.
Else if countA == countB, then at some point Alice has no valid A\'s to remove, So Bob wins and you return FALSE.
Else (countA < countB), then at some point Alice has no valid A\'s to remove. So Bob wins and you return FALSE.

In either case, if countA <= countB, then you return FALSE.
So just return countA > countB.

PS: There\'s no optimal play here. No matter what valid color a player removes at each turn, it has no effect on the outcome.
Explanation credits : @Zombiesalad

**Python:**

**C++:**

**Java:**

_Explanation source: [original post](https://leetcode.com/problems/remove-colored-pieces-if-both-neighbors-are-the-same-color/solutions/1524153/)_

```java
import java.util.*;

/*--------------------------
  Time Complexity : O(n)
  Space Complexity : O(1)
----------------------------*/  

public class Solution2038_RemoveColoredPiecesIfBothNeighborsAreTheSameColor {
    public boolean winnerOfGame(String colors) {
        int alice = 0, bob = 0;
        for(int i = 1; i < colors.length()-1; i++){
            if(colors.charAt(i) == 'A' && colors.charAt(i-1) == 'A' && colors.charAt(i+1) == 'A'){
                alice++;
            }
            else if(colors.charAt(i) == 'B' && colors.charAt(i-1) == 'B' && colors.charAt(i+1) == 'B'){
                bob++;
            }
        }
        return (alice > bob);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2038_RemoveColoredPiecesIfBothNeighborsAreTheSameColorTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2038_remove_colored_pieces_if_both_neighbors_are_the_same_color/java/Solution2038_RemoveColoredPiecesIfBothNeighborsAreTheSameColorTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
