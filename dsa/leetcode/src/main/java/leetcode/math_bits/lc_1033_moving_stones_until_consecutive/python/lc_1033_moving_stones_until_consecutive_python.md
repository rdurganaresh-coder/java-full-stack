[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1033 — Moving Stones Until Consecutive (Python)

## 📖 Problem Statement

There are three stones in different positions on the X-axis. You are given three integers `a`, `b`, and `c`, the positions of the stones.

In one move, you pick up a stone at an endpoint (i.e., either the lowest or highest position stone), and move it to an unoccupied position between those endpoints. Formally, let's say the stones are currently at positions `x`, `y`, and `z` with `x < y < z`. You pick up the stone at either position `x` or position `z`, and move that stone to an integer position `k`, with `x < k < z` and `k != y`.

The game ends when you cannot make any more moves (i.e., the stones are in three consecutive positions).

Return _an integer array_`answer` _of length_`2` _where_ :

  * `answer[0]` _is the minimum number of moves you can play, and_
  * `answer[1]` _is the maximum number of moves you can play_.



**Example 1:**
    
    
    **Input:** a = 1, b = 2, c = 5
    **Output:** [1,2]
    **Explanation:** Move the stone from 5 to 3, or move the stone from 5 to 4 to 3.
    

**Example 2:**
    
    
    **Input:** a = 4, b = 3, c = 2
    **Output:** [0,0]
    **Explanation:** We cannot make any moves.
    

**Example 3:**
    
    
    **Input:** a = 3, b = 5, c = 1
    **Output:** [1,2]
    **Explanation:** Move the stone from 1 to 4; or move the stone from 1 to 2 to 4.
    

**Constraints:**

  * `1 <= a, b, c <= 100`
  * `a`, `b`, and `c` have different values.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1033_MovingStonesUntilConsecutive_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1033_moving_stones_until_consecutive/Solution1033_MovingStonesUntilConsecutive_Approach1_test.py) · [`Solution1033_MovingStonesUntilConsecutive_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1033_moving_stones_until_consecutive/Solution1033_MovingStonesUntilConsecutive_Approach2_test.py)

### 🐍 Python 1: python3 — [`Solution1033_MovingStonesUntilConsecutive_Approach1.py`](./Solution1033_MovingStonesUntilConsecutive_Approach1.py)

```python
class Solution1033_MovingStonesUntilConsecutive_Approach1:
    def numMovesStones(self, a: int, b: int, c: int) -> List[int]:
        x, y, z = sorted([a, b, c])
        if x + 1 == y == z - 1:
            min_steps = 0
        elif y - x > 2 and z - y > 2:
            min_steps = 2
        else:
            min_steps = 1
        max_steps = z - x - 2
        return [min_steps, max_steps]
```

### 🐍 Python 2: Easy Python3 Solution | Brainteaser 💡 | O(1) Time & Space | Beats 100% 🚀 — [`Solution1033_MovingStonesUntilConsecutive_Approach2.py`](./Solution1033_MovingStonesUntilConsecutive_Approach2.py)

#### 📝 Explanation

**Intuition**

We are given three stones placed at positions `a`, `b`, and `c` on the number line.
The goal is to **rearrange them so they occupy three consecutive positions** (like `[5, 6, 7]`) using:

- **Minimum number of moves** to achieve consecutiveness.
- **Maximum number of moves** before they become consecutive.

**Allowed Move:**
In one move, you can only move an **endpoint stone** (either the smallest or the largest) and place it **between the other two stones** on an **empty position**.

---

**Approach**

**1. Sort the Positions**

We sort the three positions and label them as:
`

**2. Minimum Moves**

* If stones are already consecutive (i.e., `x + 1 == y` and `y + 1 == z`), return `0`.
* If any two are adjacent (e.g., `x + 1 == y` or `y + 1 == z`), return `1`.
* Otherwise, return `2`.

**3. Maximum Moves**

* Count the empty positions between:

---

**⏱️ Complexity**

* **Time:** $O(1)$ — Only simple operations.
* **Space:** $O(1)$ — Constant memory usage.

---

_Explanation source: [original post](https://leetcode.com/problems/moving-stones-until-consecutive/solutions/6774763/)_

```python
class Solution1033_MovingStonesUntilConsecutive_Approach2:
    def minMoves(self,a,b,c):
        x=min(a,b,c)
        z=max(a,b,c)
        y=(a+b+c)-(x+z)
        if x+1==y and y+1==z:
            return 0
        if x+1==y or y+1==z:
            return 1
        return min((z-y-1),(y-x-1),2)


    def maxMoves(self,a,b,c):
        x=min(a,b,c)
        z=max(a,b,c)
        y=(a+b+c)-(x+z)
        return (z-y-1)+(y-x-1)

    def numMovesStones(self, a: int, b: int, c: int) -> List[int]:
        return [self.minMoves(a,b,c),self.maxMoves(a,b,c)]
```
