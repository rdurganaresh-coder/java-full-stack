[← Back to Dynamic Programming](../../README.md)

# 🧩 #3259 — Maximum Energy Boost From Two Drinks (Python)

## 📖 Problem Statement

You are given two integer arrays `energyDrinkA` and `energyDrinkB` of the same length `n` by a futuristic sports scientist. These arrays represent the energy boosts per hour provided by two different energy drinks, A and B, respectively.

You want to _maximize_ your total energy boost by drinking one energy drink _per hour_. However, if you want to switch from consuming one energy drink to the other, you need to wait for _one hour_ to cleanse your system (meaning you won't get any energy boost in that hour).

Return the **maximum** total energy boost you can gain in the next `n` hours.

**Note** that you can start consuming _either_ of the two energy drinks.

**Example 1:**

**Input:** energyDrinkA = [1,3,1], energyDrinkB = [3,1,1]

**Output:** 5

**Explanation:**

To gain an energy boost of 5, drink only the energy drink A (or only B).

**Example 2:**

**Input:** energyDrinkA = [4,1,1], energyDrinkB = [1,1,3]

**Output:** 7

**Explanation:**

To gain an energy boost of 7:

  * Drink the energy drink A for the first hour.
  * Switch to the energy drink B and we lose the energy boost of the second hour.
  * Gain the energy boost of the drink B in the third hour.



**Constraints:**

  * `n == energyDrinkA.length == energyDrinkB.length`
  * `3 <= n <= 10^5`
  * `1 <= energyDrinkA[i], energyDrinkB[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3259_MaximumEnergyBoostFromTwoDrinks_test.py`](../../../../../../test/python/dp/lc_3259_maximum_energy_boost_from_two_drinks/Solution3259_MaximumEnergyBoostFromTwoDrinks_test.py)

### 🐍 Python 1: DP || O(1) space — [`Solution3259_MaximumEnergyBoostFromTwoDrinks.py`](./Solution3259_MaximumEnergyBoostFromTwoDrinks.py)

#### 📝 Explanation

**Approach**

1. **State Definition:** Define the state of DP with two parameters:

    - **Current Index:** represents the position in the arrays where the decision is being made.
    - **Last Choice:** indicates whether the last chosen energy boost was from array A or array B.

2. **State Representation:** Use a DP table where `dp[i][curr]` represents the maximum energy boost achievable starting from index **i** with **curr** indicating the last choice:
    - `curr = 1:` The last boost was chosen from array A.
    - `curr = 0:` The last boost was chosen from array B.

3. **Transition:** At each index:
    - If curr is 1 (last choice was A): Compute the maximum boost by either:
        - Continuing with array A (adding the current element from A).
        - Switching to array B.
    - If curr is 0 (last choice was B): Compute the maximum boost by either:
        - Continuing with array B (adding the current element from B).
        - Switching to array A.

4. Finally compute the result by starting from index 0 and considering both possibilities (starting with A or B).

**Top Down**

**Bottom Up**

**Space Optimised**

_Explanation source: [original post](https://leetcode.com/problems/maximum-energy-boost-from-two-drinks/solutions/5653184/)_

```python
class Solution3259_MaximumEnergyBoostFromTwoDrinks:
    def __init__(self):
        self.dp = []

    def f(self, A: List[int], B: List[int], i: int, curr: int) -> int:
        if i >= len(A):
            return 0
        if self.dp[i][curr] != -1:
            return self.dp[i][curr]

        ans = 0
        if curr == 1:
            ans = max(A[i] + self.f(A, B, i + 1, curr), self.f(A, B, i + 1, 1 - curr))
        else:
            ans = max(B[i] + self.f(A, B, i + 1, curr), self.f(A, B, i + 1, 1 - curr))

        self.dp[i][curr] = ans
        return ans

    def maxEnergyBoost(self, energyDrinkA: List[int], energyDrinkB: List[int]) -> int:
        n = len(energyDrinkA)
        self.dp = [[-1] * 2 for _ in range(n)]
        return max(self.f(energyDrinkA, energyDrinkB, 0, 1), self.f(energyDrinkA, energyDrinkB, 0, 0))
```
