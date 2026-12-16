[← Back to Strings](../../README.md)

# 🧩 #657 — Robot Return to Origin (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0657_RobotReturnToOrigin_Approach1_test.py`](../../../../../../test/python/strings/lc_0657_robot_return_to_origin/Solution0657_RobotReturnToOrigin_Approach1_test.py) · [`Solution0657_RobotReturnToOrigin_Approach2_test.py`](../../../../../../test/python/strings/lc_0657_robot_return_to_origin/Solution0657_RobotReturnToOrigin_Approach2_test.py) · [`Solution0657_RobotReturnToOrigin_Approach3_test.py`](../../../../../../test/python/strings/lc_0657_robot_return_to_origin/Solution0657_RobotReturnToOrigin_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0657_RobotReturnToOrigin_Approach1.py`](./Solution0657_RobotReturnToOrigin_Approach1.py)

```python
class Solution0657_RobotReturnToOrigin_Approach1(object):
    def judgeCircle(self, moves):
        x = y = 0
        for move in moves:
            if move == 'U': y -= 1
            elif move == 'D': y += 1
            elif move == 'L': x -= 1
            elif move == 'R': x += 1

        return x == y == 0
```

### 🐍 Python 2: 🔥 AOT Beats 100% VIDEO SEE IT IN ACTION 🔥 — [`Solution0657_RobotReturnToOrigin_Approach2.py`](./Solution0657_RobotReturnToOrigin_Approach2.py)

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

```python
class Solution0657_RobotReturnToOrigin_Approach2:
    def judgeCircle(self, moves: str) -> bool:
        return moves.count('L') == moves.count('R') and \
               moves.count('U') == moves.count('D')
```

### 🐍 Python 3: Branchless loop-> 1 liner||beats 100% — [`Solution0657_RobotReturnToOrigin_Approach3.py`](./Solution0657_RobotReturnToOrigin_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It took me longer time to read the description than to solve it.

Add some codes with using bitwise  shift trick.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use 2 variables `H` for 'R' & 'L'; `V` for 'U' & 'D'
2. Proceed the loop

3. `(H==0) & (V==0)` is the answer
4. Add a variant which uses a variable `balanced` instead of H & V; the part for the V is using `<<15` shift operation
5.  use the same logic to write a Python 1 liner.
6. C++ has also "1 liner"
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(|moves|)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ 0ms**

**C++ |0ms**

**python 1 liner**

**C++ 1 liner| 0ms**

_Explanation source: [original post](https://leetcode.com/problems/robot-return-to-origin/solutions/7782090/)_

```python
class Solution0657_RobotReturnToOrigin_Approach3:
    def judgeCircle(self, moves: str) -> bool:
        return sum((c=='L')-(c=='R')+(((c=='U')-(c=='D'))<<15) for c in moves)==0
```
