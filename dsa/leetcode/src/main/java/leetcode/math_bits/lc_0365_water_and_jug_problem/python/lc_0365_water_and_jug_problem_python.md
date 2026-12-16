[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #365 — Water and Jug Problem (Python)

## 📖 Problem Statement

You are given two jugs with capacities `x` liters and `y` liters. You have an infinite water supply. Return whether the total amount of water in both jugs may reach `target` using the following operations:

  * Fill either jug completely with water.
  * Completely empty either jug.
  * Pour water from one jug into another until the receiving jug is full, or the transferring jug is empty.



**Example 1:**

**Input:** x = 3, y = 5, target = 4 

**Output:** true 

**Explanation:**

Follow these steps to reach a total of 4 liters:

  1. Fill the 5-liter jug (0, 5).
  2. Pour from the 5-liter jug into the 3-liter jug, leaving 2 liters (3, 2).
  3. Empty the 3-liter jug (0, 2).
  4. Transfer the 2 liters from the 5-liter jug to the 3-liter jug (2, 0).
  5. Fill the 5-liter jug again (2, 5).
  6. Pour from the 5-liter jug into the 3-liter jug until the 3-liter jug is full. This leaves 4 liters in the 5-liter jug (3, 4).
  7. Empty the 3-liter jug. Now, you have exactly 4 liters in the 5-liter jug (0, 4).



Reference: The [Die Hard](https://www.youtube.com/watch?v=BVtQNK_ZUJg&ab_channel=notnek01) example.

**Example 2:**

**Input:** x = 2, y = 6, target = 5 

**Output:** false 

**Example 3:**

**Input:** x = 1, y = 2, target = 3 

**Output:** true 

**Explanation:** Fill both jugs. The total amount of water in both jugs is equal to 3 now.

**Constraints:**

  * `1 <= x, y, target <= 10^3`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0365_WaterAndJugProblem_test.py`](../../../../../../test/python/math_bits/lc_0365_water_and_jug_problem/Solution0365_WaterAndJugProblem_test.py)

### 🐍 Python 1: solution with BFS — [`Solution0365_WaterAndJugProblem.py`](./Solution0365_WaterAndJugProblem.py)

#### 📝 Explanation

**Intuition**

Let's use BFS to search through all the possible eventual states...
We so search in the search space of all possible steps which can be achived by any actions with the jugs.
I have attached an example below:

**Approach**

The initial state is where both the jugs are empty. We start with that state and explore every possible state and move forward. We explore the search space using BFS.

We keep a `visited` set to keep track of all the states which have been visited. We keep exploring the search space until we find a solution and return true if found. If we don't find a solution we respod with False.

**Complexity**

Since we are using BFS the worst case complexities are:
- Time complexity: O(x⋅y)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(x⋅y)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/water-and-jug-problem/solutions/6578114/)_

```python
from collections import deque
class Solution0365_WaterAndJugProblem:
    def canMeasureWater(self, x: int, y: int, target: int) -> bool:
        if target > x+y:
            return False
        visited = set()
        queue = deque()
        queue.append((0,0))
        visited.add((0,0))
        while queue:
            current = queue.popleft()
            a,b = current
            if a== target or b == target or a+b==target:
                return True
            next_states = [(0,b), (a,0), (x,b), (a,y),
                            (min(a+b, x), max(0, b-(x-a))),(max(0, a-(y-b)), min(a+b, y))]
            for state in next_states:
                if state not in visited:
                    queue.append(state)
                    visited.add(state)
        return False
```
