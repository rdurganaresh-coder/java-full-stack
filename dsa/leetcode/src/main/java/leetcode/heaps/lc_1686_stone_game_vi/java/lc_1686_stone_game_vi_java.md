<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1686 — Stone Game VI

### *Heaps & Priority Queues · Array, Math, Greedy, Minimax, Sorting, Heap (Priority Queue), Game Theory, Zero-Sum Game*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1686** | 🟡 Medium | Array, Math, Greedy, Minimax, Sorting, Heap (Priority Queue), Game Theory, Zero-Sum Game | [`Solution1686_StoneGameVi.java`](./Solution1686_StoneGameVi.java) | [Open Problem](https://leetcode.com/problems/stone-game-vi/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob take turns playing a game, with Alice starting first.

There are `n` stones in a pile. On each player's turn, they can **remove** a stone from the pile and receive points based on the stone's value. Alice and Bob may **value the stones differently**.

You are given two integer arrays of length `n`, `aliceValues` and `bobValues`. Each `aliceValues[i]` and `bobValues[i]` represents how Alice and Bob, respectively, value the `i^th` stone.

The winner is the person with the most points after all the stones are chosen. If both players have the same amount of points, the game results in a draw. Both players will play **optimally**. Both players know the other's values.

Determine the result of the game, and:

  * If Alice wins, return `1`.
  * If Bob wins, return `-1`.
  * If the game results in a draw, return `0`.



**Example 1:**
    
    
    **Input:** aliceValues = [1,3], bobValues = [2,1]
    **Output:** 1
    **Explanation:**
    If Alice takes stone 1 (0-indexed) first, Alice will receive 3 points.
    Bob can only choose stone 0, and will only receive 2 points.
    Alice wins.
    

**Example 2:**
    
    
    **Input:** aliceValues = [1,2], bobValues = [3,1]
    **Output:** 0
    **Explanation:**
    If Alice takes stone 0, and Bob takes stone 1, they will both have 1 point.
    Draw.
    

**Example 3:**
    
    
    **Input:** aliceValues = [2,4,3], bobValues = [1,6,7]
    **Output:** -1
    **Explanation:**
    Regardless of how Alice plays, Bob will be able to have more points than Alice.
    For example, if Alice takes stone 1, Bob can take stone 2, and Alice takes stone 0, Alice will have 6 points to Bob's 7.
    Bob wins.
    

**Constraints:**

  * `n == aliceValues.length == bobValues.length`
  * `1 <= n <= 10^5`
  * `1 <= aliceValues[i], bobValues[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy & Simple JAVA Solution — [`Solution1686_StoneGameVi.java`](./Solution1686_StoneGameVi.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(nlogn)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/stone-game-vi/solutions/8559962/)_

```java
import java.util.*;

public class Solution1686_StoneGameVi {
    public int stoneGameVI(int[] aliceValues, int[] bobValues) {
        PriorityQueue<Integer>pq = new PriorityQueue<>((a,b)->{
            return aliceValues[b]+bobValues[b]-aliceValues[a]-bobValues[a];
        });

        int n = aliceValues.length;
        for(int i=0;i<n;i++){
            pq.add(i);
        }


        int alice=0;
        int bob=0;
        
        for(int i=0;i<n;i++){
            if(i%2==0){ // alice turn
                int idx = pq.poll();
                alice+=aliceValues[idx];
            }
            else{ // bob turn
                int idx = pq.poll();
                bob+=bobValues[idx];
            }
        }

        if(bob>alice){
            return -1;
        }
        else if(bob<alice){
            return 1;
        }
        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1686_StoneGameViTest.java`](../../../../../../test/java/leetcode/heaps/lc_1686_stone_game_vi/java/Solution1686_StoneGameViTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
