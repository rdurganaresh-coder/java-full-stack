<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1753 — Maximum Score From Removing Stones

### *Heaps & Priority Queues · Math, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1753** | 🟡 Medium | Math, Greedy, Heap (Priority Queue) | [`Solution1753_MaximumScoreFromRemovingStones.java`](./Solution1753_MaximumScoreFromRemovingStones.java) | [Open Problem](https://leetcode.com/problems/maximum-score-from-removing-stones/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are playing a solitaire game with **three piles** of stones of sizes `a`​​​​​​, `b`,​​​​​​ and `c`​​​​​​ respectively. Each turn you choose two **different non-empty** piles, take one stone from each, and add `1` point to your score. The game stops when there are **fewer than two non-empty** piles (meaning there are no more available moves).

Given three integers `a`​​​​​, `b`,​​​​​ and `c`​​​​​, return _the_ **_maximum_ **_**score** you can get._

**Example 1:**
    
    
    **Input:** a = 2, b = 4, c = 6
    **Output:** 6
    **Explanation:** The starting state is (2, 4, 6). One optimal set of moves is:
    - Take from 1st and 3rd piles, state is now (1, 4, 5)
    - Take from 1st and 3rd piles, state is now (0, 4, 4)
    - Take from 2nd and 3rd piles, state is now (0, 3, 3)
    - Take from 2nd and 3rd piles, state is now (0, 2, 2)
    - Take from 2nd and 3rd piles, state is now (0, 1, 1)
    - Take from 2nd and 3rd piles, state is now (0, 0, 0)
    There are fewer than two non-empty piles, so the game ends. Total: 6 points.
    

**Example 2:**
    
    
    **Input:** a = 4, b = 4, c = 6
    **Output:** 7
    **Explanation:** The starting state is (4, 4, 6). One optimal set of moves is:
    - Take from 1st and 2nd piles, state is now (3, 3, 6)
    - Take from 1st and 3rd piles, state is now (2, 3, 5)
    - Take from 1st and 3rd piles, state is now (1, 3, 4)
    - Take from 1st and 3rd piles, state is now (0, 3, 3)
    - Take from 2nd and 3rd piles, state is now (0, 2, 2)
    - Take from 2nd and 3rd piles, state is now (0, 1, 1)
    - Take from 2nd and 3rd piles, state is now (0, 0, 0)
    There are fewer than two non-empty piles, so the game ends. Total: 7 points.
    

**Example 3:**
    
    
    **Input:** a = 1, b = 8, c = 8
    **Output:** 8
    **Explanation:** One optimal set of moves is to take from the 2nd and 3rd piles for 8 turns until they are empty.
    After that, there are fewer than two non-empty piles, so the game ends.
    

**Constraints:**

  * `1 <= a, b, c <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1753_MaximumScoreFromRemovingStones.java`](./Solution1753_MaximumScoreFromRemovingStones.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Points to remember:**
- Sort the numbers in ascending order for easy manipulation
- if sum of smallest numbers is less than the largest number, then we can make a+b pairs
\t- e.g., (a,b,c) -> 1 2 4
\t- here a+b <= c, therefore we can
\t\t- reduce (a,c) until a == 0
\t\t- reduce (b,c) until b == 0
- if sum of smallest numbers is greater than c, then we can (a+b)/2 pairs after making c empty
\t- E.g., (a,b,c) ->  2 2 2
\t- here a+b > c, therefore we can
\t\t- reduce(a,c) then reduce(b,c) until c == 0 [`c` number of stones is removed from `a` and `b` in such a way that at the end there are almost same number of stones in `a` & `b` (maxDiff 1)]
\t\t- using a & b we can make `(a+b)/2` extra pairs

**Time Complexity:** O(1)
**Space Complexity:** O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-score-from-removing-stones/solutions/1053861/)_

```java
import java.util.*;

public class Solution1753_MaximumScoreFromRemovingStones {
    public int maximumScore(int a, int b, int c) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1753_MaximumScoreFromRemovingStonesTest.java`](../../../../../../test/java/leetcode/heaps/lc_1753_maximum_score_from_removing_stones/java/Solution1753_MaximumScoreFromRemovingStonesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
