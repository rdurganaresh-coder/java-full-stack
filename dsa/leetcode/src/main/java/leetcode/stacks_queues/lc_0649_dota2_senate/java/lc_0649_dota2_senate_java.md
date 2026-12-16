<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #649 — Dota2 Senate

### *Stacks & Queues · String, Greedy, Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#649** | 🟡 Medium | String, Greedy, Queue | [`Solution0649_Dota2Senate.java`](./Solution0649_Dota2Senate.java) | [Open Problem](https://leetcode.com/problems/dota2-senate/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In the world of Dota2, there are two parties: the Radiant and the Dire.

The Dota2 senate consists of senators coming from two parties. Now the Senate wants to decide on a change in the Dota2 game. The voting for this change is a round-based procedure. In each round, each senator can exercise **one** of the two rights:

  * **Ban one senator's right:** A senator can make another senator lose all his rights in this and all the following rounds.
  * **Announce the victory:** If this senator found the senators who still have rights to vote are all from the same party, he can announce the victory and decide on the change in the game.



Given a string `senate` representing each senator's party belonging. The character `'R'` and `'D'` represent the Radiant party and the Dire party. Then if there are `n` senators, the size of the given string will be `n`.

The round-based procedure starts from the first senator to the last senator in the given order. This procedure will last until the end of voting. All the senators who have lost their rights will be skipped during the procedure.

Suppose every senator is smart enough and will play the best strategy for his own party. Predict which party will finally announce the victory and change the Dota2 game. The output should be `"Radiant"` or `"Dire"`.

**Example 1:**
    
    
    **Input:** senate = "RD"
    **Output:** "Radiant"
    **Explanation:** 
    The first senator comes from Radiant and he can just ban the next senator's right in round 1. 
    And the second senator can't exercise any rights anymore since his right has been banned. 
    And in round 2, the first senator can just announce the victory since he is the only guy in the senate who can vote.
    

**Example 2:**
    
    
    **Input:** senate = "RDD"
    **Output:** "Dire"
    **Explanation:** 
    The first senator comes from Radiant and he can just ban the next senator's right in round 1. 
    And the second senator can't exercise any rights anymore since his right has been banned. 
    And the third senator comes from Dire and he can ban the first senator's right in round 1. 
    And in round 2, the third senator can just announce the victory since he is the only guy in the senate who can vote.
    

**Constraints:**

  * `n == senate.length`
  * `1 <= n <= 10^4`
  * `senate[i]` is either `'R'` or `'D'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0649_Dota2Senate.java`](./Solution0649_Dota2Senate.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Idea**

- **We will use a two queue approach.**
- Recall, each senator has a position to exercise their right.
- The ones to the left have an earlier turn than the ones to the right.
- `rad` is queue that holds all positions of **active** senators in "Radiant"
- `dir` is queue that holds all positions of **active** senators in "Dire".
- **Active** being that they still have the right to vote.
- Our queue will be ordered so that the senators with earlier voting power come first (to the left of the queue).
- To goal is to have the earliest senator of each queue *fight* each other to see who gets to eliminate the other depending on their position.
- Obviously, the one with the earlier position will win.
- The loser is removed from the queue since they are no longer **active.**
- The winner will go to the end of the queue for the next round.
- We keep doing this until one queue is empty which means there are no more senators on the team.

**Everything is easier with an example**

- `senate = "RDDDRDRRDR"`

**Why does the winner go to the end of the queue?**

- Since the voting is done such that both sides perform the most optimal strategy, the senators who have already voted will not be a problem to the other team for that round.
- So, instead of eliminating a senator who has already moved, the best move for each team is to eliminate the next senator who has the power to vote.
- This works perfectly with the queue approach since we can just place the senators who have voted at the end.
**If this helped, please leave an upvote! Much appreciated!**

**edit: Thanks all for the kind comments; it definitely motivates me to make more of these diagram solutions!**

_Explanation source: [original post](https://leetcode.com/problems/dota2-senate/solutions/3483399/)_

```java
import java.util.*;

public class Solution0649_Dota2Senate {
    public String predictPartyVictory(String senate) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0649_Dota2SenateTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0649_dota2_senate/java/Solution0649_Dota2SenateTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
