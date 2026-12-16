<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #657 — Robot Return to Origin

### *Strings · String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#657** | 🟢 Easy | String, Simulation | [`Solution0657_RobotReturnToOrigin_Approach1.java`](./Solution0657_RobotReturnToOrigin_Approach1.java) · [`Solution0657_RobotReturnToOrigin_Approach2.java`](./Solution0657_RobotReturnToOrigin_Approach2.java) · [`Solution0657_RobotReturnToOrigin_Approach3.java`](./Solution0657_RobotReturnToOrigin_Approach3.java) | [Open Problem](https://leetcode.com/problems/robot-return-to-origin/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a robot starting at the position `(0, 0)`, the origin, on a 2D plane. Given a sequence of its moves, judge if this robot **ends up at**`(0, 0)` after it completes its moves.

You are given a string `moves` that represents the move sequence of the robot where `moves[i]` represents its `i^th` move. Valid moves are `'R'` (right), `'L'` (left), `'U'` (up), and `'D'` (down).

Return `true` _if the robot returns to the origin after it finishes all of its moves, or_`false` _otherwise_.

**Note** : The way that the robot is "facing" is irrelevant. `'R'` will always make the robot move to the right once, `'L'` will always make it move left, etc. Also, assume that the magnitude of the robot's movement is the same for each move.

**Example 1:**
    
    
    **Input:** moves = "UD"
    **Output:** true
    **Explanation** : The robot moves up once, and then down once. All moves have the same magnitude, so it ended up at the origin where it started. Therefore, we return true.
    

**Example 2:**
    
    
    **Input:** moves = "LL"
    **Output:** false
    **Explanation** : The robot moves left twice. It ends up two "moves" to the left of the origin. We return false because it is not at the origin at the end of its moves.
    

**Constraints:**

  * `1 <= moves.length <= 2 * 10^4`
  * `moves` only contains the characters `'U'`, `'D'`, `'L'` and `'R'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0657_RobotReturnToOrigin_Approach1.java`](./Solution0657_RobotReturnToOrigin_Approach1.java)

```java
import java.util.*;

public class Solution0657_RobotReturnToOrigin_Approach1 {
    public boolean judgeCircle(String moves) {
        int x = 0, y = 0;
        for (char move: moves.toCharArray()) {
            if (move == 'U') y--;
            else if (move == 'D') y++;
            else if (move == 'L') x--;
            else if (move == 'R') x++;
        }
        return x == 0 && y == 0;
    }
}
```

### 💡 Approach 2: 🔥 AOT Beats 100% VIDEO SEE IT IN ACTION 🔥 — [`Solution0657_RobotReturnToOrigin_Approach2.java`](./Solution0657_RobotReturnToOrigin_Approach2.java)

#### 📝 Explanation

<!-- Site -->

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/657-robot-return-to-origin) 👇🔗**

> [Tap the title to understand quickly](https://code-crusaders-leetcode.vercel.app/potd/657-robot-return-to-origin)🔗

[](https://code-crusaders-leetcode.vercel.app/potd/657-robot-return-to-origin)

| [**Hope this helped you out a bit!**](https://code-crusaders-leetcode.vercel.app/potd/657-robot-return-to-origin) 😊                                                                                       |
| ------------------------------------------------------------------------------------------------------------------ |
[](https://code-crusaders-leetcode.vercel.app/potd/657-robot-return-to-origin)

---
---

**⚔️ [Attack on Titan Analogy]()**

> Skip if not interested!

**Scout Patrol Loop 🔄**

<details>
<summary> 👈 Tap to open </summary>

<br>

Commander **Erwin** sends a scout team outside the walls.

Their movement log looks like:

---

At first glance, it’s just random movement.

But **Levi** focuses on one thing:

> "Did they return… or are they still out there?"

---

Each move means:

---

Now instead of tracking the whole path, Levi simplifies it:

---

So he checks:

---

If both are balanced:

Otherwise:

---

For this path:

Counts:

---

Everything cancels perfectly.

So Levi concludes:

---

Key realization:

We don’t simulate every step…

</details>

---

**[What Are We Actually Doing?](https://code-crusaders-leetcode.vercel.app/potd/657-robot-return-to-origin)**

We are given:

We:

Goal:

---

**[Key Insight](https://code-crusaders-leetcode.vercel.app/potd/657-robot-return-to-origin)**

Instead of simulating:

Condition:

---

**[Pattern](https://code-crusaders-leetcode.vercel.app/potd/657-robot-return-to-origin)**

| Signal            | Technique      |
| ----------------- | -------------- |
| movement tracking | simulation     |
| opposite actions  | cancellation   |
| return to origin  | net zero       |
| no obstacles      | simple counter |

Pattern → **Simulation / Counter**

---

**[Example + Idea](https://code-crusaders-leetcode.vercel.app/potd/657-robot-return-to-origin)**

Input:

---

**Count**

---

**Check**

---

**Result**

---

**Why This Works**

Movement cancels:

So final position depends only on:

---

**[Code](https://code-crusaders-leetcode.vercel.app/potd/657-robot-return-to-origin)**

---

**[Complexity](https://code-crusaders-leetcode.vercel.app/potd/657-robot-return-to-origin)**

| Metric | Value    |
| ------ | -------- |
| Time   | **O(n)** |
| Space  | **O(1)** |

---

**[Recap](https://code-crusaders-leetcode.vercel.app/potd/657-robot-return-to-origin)**

Core idea:

Pattern:

---

| ------------------------------------------------------------------------------------------------------------------ |

_Explanation source: [original post](https://leetcode.com/problems/robot-return-to-origin/solutions/7782069/)_

```java
import java.util.*;

public class Solution0657_RobotReturnToOrigin_Approach2 {
    public boolean judgeCircle(String moves) {
        int x = 0, y = 0;
        for (char m : moves.toCharArray()) {
            if (m == 'R') x++;
            else if (m == 'L') x--;
            else if (m == 'U') y++;
            else if (m == 'D') y--;
        }
        return x == 0 && y == 0;
    }
}
```

### 💡 Approach 3: ✔️ You don't understand? You'll understand NOW! ✔️ — [`Solution0657_RobotReturnToOrigin_Approach3.java`](./Solution0657_RobotReturnToOrigin_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**THE ESSENCE OF THE PROBLEM**

We have a robot starting at `(0, 0)`. It receives a string of moves: `'U'` (up, +1 on Y), `'D'` (down, –1 on Y), `'L'` (left, –1 on X), `'R'` (right, +1 on X). Each move is exactly one unit. After all moves, we need to answer: is the robot back at the origin?

**Key Insight:** The X and Y axes are completely independent. A move up changes only Y; a move right changes only X. They never interfere. So the robot returns to `(0, 0)` **if and only if** the total horizontal displacement is zero **and** the total vertical displacement is zero.

A common mistake — and you’ve seen it — is using a **single variable** that adds +1 for `R` and `D`, and –1 for `L` and `U`. That code fails because, for example, `"U"` and `"L"` both decrease the sum, even though they move along different axes. The sum can accidentally become zero while the robot is far from the origin.

Think of it like two separate piggy banks: one for east‑west coins, one for north‑south coins. Each move puts a coin into exactly one bank. At the end, you check: are **both** banks empty? That’s the only way to be back where you started.

So the solution is simple: keep two counters — `x` for horizontal, `y` for vertical. Process every move, update the corresponding counter. After the loop, return `true` if `x == 0 && y == 0`, otherwise `false`.

---

**Examples of Work**

**◼️ Example 1**

- Start: x=0, y=0
- `'U'` → y = 1
- `'D'` → y = 0
- Final: x=0, y=0 → **true**

**◼️ Example 2**

- `'L'` → x = –1
- `'L'` → x = –2
- Final: x=–2, y=0 → **false** (not at origin)

**◼️ Example 3 (the failing test case)**

Let’s simulate quickly:
- L: x=-1
- D: y=-1
- R: x=0
- R: x=1
- L: x=0
- R: x=1
- U: y=0
- U: y=1
- L: x=0
- R: x=1
Final: x=1, y=1 → not zero → **false**.
With a single‑sum approach, the sum might have been 0 (because some horizontal moves cancelled with vertical ones), giving a wrong `true`.

---

**Line‑by‑Line Explanation of the Code**

**Step 1: Initialize two counters**

- `x` tracks net horizontal movement: positive = right, negative = left.
- `y` tracks net vertical movement: positive = up, negative = down.
- Starting at zero means we begin at the origin.

> **Why two variables?** Because horizontal and vertical axes are independent. A single variable cannot distinguish between a step up and a step left — both would change it by –1, but they affect different coordinates.

---

**Step 2: Loop through each move**

- Convert the string into an array of characters and iterate over each move.

- For `'U'` (up) → increase Y by 1.
- For `'D'` (down) → decrease Y by 1.
- For `'L'` (left) → decrease X by 1.
- For `'R'` (right) → increase X by 1.
- The `break` prevents fall‑through to the next case.

> **Notice:** Each move updates exactly one coordinate. This keeps the two axes completely separate — no accidental cancellation between `'U'` and `'R'`.

---

**Step 3: Check if both coordinates are zero**

- After processing all moves, `x` and `y` hold the final position relative to the origin.
- If **both** are zero → robot returned home → `true`.
- Otherwise → `false`.

> **Simpler alternative:** `return x == 0 && y == 0;` — but the explicit `if` is fine for clarity.

---

---

_Explanation source: [original post](https://leetcode.com/problems/robot-return-to-origin/solutions/7785517/)_

```java
import java.util.*;

public class Solution0657_RobotReturnToOrigin_Approach3 {
    public boolean judgeCircle(String moves) {
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0657_RobotReturnToOrigin_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0657_robot_return_to_origin/java/Solution0657_RobotReturnToOrigin_Approach1Test.java)
- [`Solution0657_RobotReturnToOrigin_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0657_robot_return_to_origin/java/Solution0657_RobotReturnToOrigin_Approach2Test.java)
- [`Solution0657_RobotReturnToOrigin_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0657_robot_return_to_origin/java/Solution0657_RobotReturnToOrigin_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
