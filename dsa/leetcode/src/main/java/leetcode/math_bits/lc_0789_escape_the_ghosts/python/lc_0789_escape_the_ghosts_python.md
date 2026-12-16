[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #789 — Escape The Ghosts (Python)

## 📖 Problem Statement

You are playing a simplified PAC-MAN game on an infinite 2-D grid. You start at the point `[0, 0]`, and you are given a destination point `target = [x_target, y_target]` that you are trying to get to. There are several ghosts on the map with their starting positions given as a 2D array `ghosts`, where `ghosts[i] = [x_i, y_i]` represents the starting position of the `i^th` ghost. All inputs are **integral coordinates**.

Each turn, you and all the ghosts may independently choose to either **move 1 unit** in any of the four cardinal directions: north, east, south, or west, or **stay still**. All actions happen **simultaneously**.

You escape if and only if you can reach the target **before** any ghost reaches you. If you reach any square (including the target) at the **same time** as a ghost, it **does not** count as an escape.

Return `true` _if it is possible to escape regardless of how the ghosts move, otherwise return_`false` _._

**Example 1:**
    
    
    **Input:** ghosts = [[1,0],[0,3]], target = [0,1]
    **Output:** true
    **Explanation:** You can reach the destination (0, 1) after 1 turn, while the ghosts located at (1, 0) and (0, 3) cannot catch up with you.
    

**Example 2:**
    
    
    **Input:** ghosts = [[1,0]], target = [2,0]
    **Output:** false
    **Explanation:** You need to reach the destination (2, 0), but the ghost at (1, 0) lies between you and the destination.
    

**Example 3:**
    
    
    **Input:** ghosts = [[2,0]], target = [1,0]
    **Output:** false
    **Explanation:** The ghost can reach the target at the same time as you.
    

**Constraints:**

  * `1 <= ghosts.length <= 100`
  * `ghosts[i].length == 2`
  * `-10^4 <= x_i, y_i <= 10^4`
  * There can be **multiple ghosts** in the same location.
  * `target.length == 2`
  * `-10^4 <= x_target, y_target <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0789_EscapeTheGhosts_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0789_escape_the_ghosts/Solution0789_EscapeTheGhosts_Approach1_test.py) · [`Solution0789_EscapeTheGhosts_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0789_escape_the_ghosts/Solution0789_EscapeTheGhosts_Approach2_test.py) · [`Solution0789_EscapeTheGhosts_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0789_escape_the_ghosts/Solution0789_EscapeTheGhosts_Approach3_test.py)

### 🐍 Python 1: Easypython code with functions — [`Solution0789_EscapeTheGhosts_Approach1.py`](./Solution0789_EscapeTheGhosts_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/escape-the-ghosts/solutions/7459665/)_

```python
class Solution0789_EscapeTheGhosts_Approach1:
    def escapeGhosts(self, ghosts: List[List[int]], target: List[int]) -> bool:
        def moves(x , y):
            count = 0
            count += abs(x[0] - y[0])
            count += abs(x[1] - y[1])

            return count

        a = []
        for i in ghosts:
            a.append(moves(i,target))

        z = moves(target , [0,0])

        ans = True

        for i in a:
            if i <= z:
                ans = False

        return ans
```

### 🐍 Python 2: Python simple code — [`Solution0789_EscapeTheGhosts_Approach2.py`](./Solution0789_EscapeTheGhosts_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

The main idea that if ghost go faster to target you lose, another they have no chance to eat PUC-M because you will be faster.

_Explanation source: [original post](https://leetcode.com/problems/escape-the-ghosts/solutions/7584182/)_

```python
class Solution0789_EscapeTheGhosts_Approach2:
    def escapeGhosts(self, ghosts: List[List[int]], target: List[int]) -> bool:
        dist = abs(target[0]) + abs(target[1])
        for y, x in ghosts:
            if dist >= abs(target[0] - y) + abs(target[1] - x):
                return False

        return True
```

### 🐍 Python 3: 1 key insight needed turns this into an easy problem — [`Solution0789_EscapeTheGhosts_Approach3.py`](./Solution0789_EscapeTheGhosts_Approach3.py)

#### 📝 Explanation

**Intuition**

You only need to check if your shortest path to the exit is faster than any of the ghosts shortest paths to the exit

Two main points of confusion:
1) Why do we always consider the most direct path from the player to the exit? I.e. Why is taking a longer path never better?

Answer: The key insight is THE GHOSTS DO NOT NEED TO CHASE YOU TO BE OPTIMAL.

Since there is an option to stand still, the ghosts can simply ignore you and dash right to the target square, blocking it from you. Anytime you waste taking an indirect (and therefore slower) path, is time that the ghost can spend dashing to the exit.

2) Why do we not need to consider if the ghost can interrupt us in our path?

Answer: If the ghost can interrupt you in your path, then the ghost will also be able to catch you at the end. Therefore, there is no need to check if the ghosts interrupt your path.

Consider this: The ghost catches you on some arbitary square (x, y). Imagine the game did not end at this point. If you and the ghost were allowed to both continue to the exit, then you would both move one square at a time before both being at the final square at the same time. What this means is that If a ghost can intercept you mid-path, it implies their path to the target is shorter or equal, meaning they’ll reach the goal before or with you - which is not allowed.

**Approach**

The time it takes to move from the initial square to the target square is the manhattan distance between the initial square and the target square.

Manhattan distance is simply the name for the distance between two entities when you can only move in the 4 cardinal directions. (Hence abs(x1 - x2) + abs(y1 - y2))

You don't really need to have heard of manhattan distance before, as deriving the distance formula is kinda trivial.

But yeah since the player and ghost can move 1 space per time step, the manhattan distance == timesteps for the ghost and the player.

So if the ghosts have a manhattan distance <= to our manhattan distance, then they can reach the goal quicker than us (or equal to us, which is also not allowed as per constraints) and thus we return False

**Complexity**

- Time complexity:
O(n)
- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/escape-the-ghosts/solutions/6826279/)_

```python
class Solution0789_EscapeTheGhosts_Approach3:
    def escapeGhosts(self, ghosts: List[List[int]], target: List[int]) -> bool:
        def manhattan_distance(x, y):
            return abs(target[0] - x) + abs(target[1] - y)

        # can the ghosts reach the exit before (or at the same time) as us?
        my_distance = manhattan_distance(0, 0)
        for ghost_x, ghost_y in ghosts:
            if my_distance >= manhattan_distance(ghost_x, ghost_y):
                return False
        return True
```
