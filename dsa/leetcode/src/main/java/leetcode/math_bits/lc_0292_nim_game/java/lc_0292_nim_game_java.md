<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #292 — Nim Game

### *Bit Manipulation & Math · Math, Brainteaser, Minimax, Game Theory, Nim Game, Impartial Game*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#292** | 🟢 Easy | Math, Brainteaser, Minimax, Game Theory, Nim Game, Impartial Game | [`Solution0292_NimGame_Approach1.java`](./Solution0292_NimGame_Approach1.java) · [`Solution0292_NimGame_Approach2.java`](./Solution0292_NimGame_Approach2.java) | [Open Problem](https://leetcode.com/problems/nim-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are playing the following Nim Game with your friend:

  * Initially, there is a heap of stones on the table.
  * You and your friend will alternate taking turns, and **you go first**.
  * On each turn, the person whose turn it is will remove 1 to 3 stones from the heap.
  * The one who removes the last stone is the winner.



Given `n`, the number of stones in the heap, return `true` _if you can win the game assuming both you and your friend play optimally, otherwise return_`false`.

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** false
    **Explanation:** These are the possible outcomes:
    1. You remove 1 stone. Your friend removes 3 stones, including the last stone. Your friend wins.
    2. You remove 2 stones. Your friend removes 2 stones, including the last stone. Your friend wins.
    3. You remove 3 stones. Your friend removes the last stone. Your friend wins.
    In all outcomes, your friend wins.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** true
    

**Example 3:**
    
    
    **Input:** n = 2
    **Output:** true
    

**Constraints:**

  * `1 <= n <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀🚀 || Simple Solution || C++ || Java || C  || ✨✨ — [`Solution0292_NimGame_Approach1.java`](./Solution0292_NimGame_Approach1.java)

#### 📝 Explanation

**🚀 Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This is a classic **game theory** problem.
You and your friend take 1 to 3 **stones** per turn, and whoever removes the last stone wins.
You're playing **optimally** and you go first.

The question becomes:

>###### For a given number `n` of stones, is there a **winning strategy**?
---
**🧩 Key Insight (Mathematical Pattern)**

| Stones (n) | Can Win? | Reason                                                            |
| ---------- | -------- | ----------------------------------------------------------------- |
| 1          | ✅ Yes    | Take 1 stone, win.                                                |
| 2          | ✅ Yes    | Take 2 stones, win.                                               |
| 3          | ✅ Yes    | Take 3 stones, win.                                               |
| 4          | ❌ No     | No matter what you take (1-3), opponent takes remaining and wins. |
| 5          | ✅ Yes    | Take 1 → leaves 4 → opponent loses.                               |
| 6          | ✅ Yes    | Take 2 → leaves 4 → opponent loses.                               |
| 7          | ✅ Yes    | Take 3 → leaves 4 → opponent loses.                               |
| 8          | ❌ No     | Any move leaves 5, 6, or 7 → opponent wins by pushing you to 4.   |

**You can see a pattern**

- If `n % 4 == 0`, you **lose**.
- Otherwise, you **can force the opponent into a losing position**.

---
**💡 Approach**

<!-- Describe your approach to solving the problem. -->
>- Check whether n is divisible by 4:
->If **not divisible**, you **can win**.
->If **divisible**, you **cannot win**.

>- This is because:
-> On your first move, you want to make sure the total remaining stones become a multiple of 4.
-> This ensures that **after every round**, you can mirror your opponent’s move to maintain the multiple of 4.
---
**⌚ Complexity**

- **Time complexity:** $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- **Space complexity:** $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
---
**💻 Code**

---

_Explanation source: [original post](https://leetcode.com/problems/nim-game/solutions/6777745/)_

```java
import java.util.*;

public class Solution0292_NimGame_Approach1 {
    public boolean canWinNim(int n) {
        
        if (n % 4 != 0)
            return true;
        else
            return false;
    }
}
```

### 💡 Approach 2: 🔥∆» Simple one line solution, 0 ms runtime with explanation for Python, Java, C++ and more «∆🔥 — [`Solution0292_NimGame_Approach2.java`](./Solution0292_NimGame_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity:
O(1)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/nim-game/solutions/6183647/)_

```java
import java.util.*;

public class Solution0292_NimGame_Approach2 {
    public boolean canWinNim(int n) {
        return n % 4 != 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0292_NimGame_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0292_nim_game/java/Solution0292_NimGame_Approach1Test.java)
- [`Solution0292_NimGame_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0292_nim_game/java/Solution0292_NimGame_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
