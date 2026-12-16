[← Back to Dynamic Programming](../../README.md)

# 🧩 #1223 — Dice Roll Simulation (Python)

## 📖 Problem Statement

A die simulator generates a random number from `1` to `6` for each roll. You introduced a constraint to the generator such that it cannot roll the number `i` more than `rollMax[i]` (**1-indexed**) consecutive times.

Given an array of integers `rollMax` and an integer `n`, return _the number of distinct sequences that can be obtained with exact_`n` _rolls_. Since the answer may be too large, return it **modulo** `10^9 + 7`.

Two sequences are considered different if at least one element differs from each other.

**Example 1:**
    
    
    **Input:** n = 2, rollMax = [1,1,2,2,2,3]
    **Output:** 34
    **Explanation:** There will be 2 rolls of die, if there are no constraints on the die, there are 6 * 6 = 36 possible combinations. In this case, looking at rollMax array, the numbers 1 and 2 appear at most once consecutively, therefore sequences (1,1) and (2,2) cannot occur, so the final answer is 36-2 = 34.
    

**Example 2:**
    
    
    **Input:** n = 2, rollMax = [1,1,1,1,1,1]
    **Output:** 30
    

**Example 3:**
    
    
    **Input:** n = 3, rollMax = [1,1,1,2,2,3]
    **Output:** 181
    

**Constraints:**

  * `1 <= n <= 5000`
  * `rollMax.length == 6`
  * `1 <= rollMax[i] <= 15`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1223_DiceRollSimulation_test.py`](../../../../../../test/python/dp/lc_1223_dice_roll_simulation/Solution1223_DiceRollSimulation_test.py)

### 🐍 Python 1: Dice Roll Simulation — DP & State Tracking with Constraint Optimization. — [`Solution1223_DiceRollSimulation.py`](./Solution1223_DiceRollSimulation.py)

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

_Explanation source: [original post](https://leetcode.com/problems/dice-roll-simulation/solutions/7836539/)_

```python
from typing import List

class Solution1223_DiceRollSimulation:
    def dieSimulator(self, n: int, rollMax: List[int]) -> int:
        MOD = 10**9 + 7
        faces = 6

        # f[i][j] = number of valid sequences of length i+1 ending with face j
        f = [[0] * faces for _ in range(n)]
        s = [0] * n  # s[i] = total number of valid sequences of length i+1

        # Base case: 1 roll → one way for each face
        for j in range(faces):
            f[0][j] = 1
        s[0] = faces

        for i in range(1, n):
            for j in range(faces):  # current face
                max_repeat = rollMax[j]

                res = s[i - 1]  # total ways to extend sequences of length i

                if i > max_repeat:
                    # Remove sequences where appending j would cause j to appear more than allowed
                    # s[i - max_repeat - 1] = total sequences of length i - max_repeat
                    # f[i - max_repeat - 1][j] = those that already ended in j
                    res -= s[i - max_repeat - 1] - f[i - max_repeat - 1][j]
                elif i == max_repeat:
                    # Prevent the one sequence where all i+1 rolls are j
                    res -= 1

                f[i][j] = res % MOD

            s[i] = sum(f[i]) % MOD

        return s[n - 1]
```
