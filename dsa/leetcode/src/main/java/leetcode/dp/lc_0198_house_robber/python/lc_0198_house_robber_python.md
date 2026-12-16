[← Back to Dynamic Programming](../../README.md)

# 🧩 #198 — House Robber (Python)

## 📖 Problem Statement

You are a professional robber planning to rob houses along a street. Each house has a certain amount of money stashed, the only constraint stopping you from robbing each of them is that adjacent houses have security systems connected and **it will automatically contact the police if two adjacent houses were broken into on the same night**.

Given an integer array `nums` representing the amount of money of each house, return _the maximum amount of money you can rob tonight**without alerting the police**_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,1]
    **Output:** 4
    **Explanation:** Rob house 1 (money = 1) and then rob house 3 (money = 3).
    Total amount you can rob = 1 + 3 = 4.
    

**Example 2:**
    
    
    **Input:** nums = [2,7,9,3,1]
    **Output:** 12
    **Explanation:** Rob house 1 (money = 2), rob house 3 (money = 9) and rob house 5 (money = 1).
    Total amount you can rob = 2 + 9 + 1 = 12.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 400`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0198_HouseRobber_Approach1_test.py`](../../../../../../test/python/dp/lc_0198_house_robber/Solution0198_HouseRobber_Approach1_test.py) · [`Solution0198_HouseRobber_Approach2_test.py`](../../../../../../test/python/dp/lc_0198_house_robber/Solution0198_HouseRobber_Approach2_test.py)

### 🐍 Python 1: 🚀 STEP-WISE ANALYSIS ✅EXPLANATION💻| BEATS 100%🌀| EASY SOLUTION ⚡[C++/Java/python/Js]🍨💌 — [`Solution0198_HouseRobber_Approach1.py`](./Solution0198_HouseRobber_Approach1.py)

#### 📝 Explanation

**Intuition**

The problem follows a **dynamic programming** pattern where a robber needs to maximize the stolen amount while ensuring that no two adjacent houses are robbed. Since the problem exhibits **optimal substructure** and **overlapping subproblems**, it is best solved using **dynamic programming**.

At any house `i`, the robber has two choices:
1. **Rob house `i`** → The robber must skip house `i-1` and can take money from `i-2`.
2. **Skip house `i`** → The robber can take whatever amount was looted up to `i-1`.

This leads to the recurrence relation:

`
dp[i] = \max(dp[i-1], nums[i] + dp[i-2])
`

---

**Approach**

The problem is solved by progressively refining the solution through different stages:

1. **Recursive (Top-Down)**
2. **Recursive + Memoization (Top-Down)**
3. **Iterative DP (Bottom-Up)**
4. **Optimized Iterative DP (`O(1)` Space)**

---
**Step 1: Recursive Solution (Top-Down)**

1. Define the recurrence relation:
   `
   rob(i) = max(rob(i-1), nums[i] + rob(i-2))
   `
2. Implement a **recursive function** that follows the above formula.
3. The base case occurs when `i < 0`, returning `0` (no houses to rob).
4. This naive recursion has **exponential complexity** due to overlapping subproblems.

**Complexity**

- **Time Complexity:** `O(2^n)`, due to repeated calculations.
- **Space Complexity:** `O(n)`, due to recursion depth.

---

**Step 2: Recursive + Memoization (Top-Down)**

1. Use **memoization** to store intermediate results.
2. If a subproblem has already been computed, return the stored result.
3. This **reduces redundant calculations**, optimizing the recursion.

**Complexity**

- **Time Complexity:** `O(n)`, since each state is computed once.
- **Space Complexity:** `O(n)`, for recursion stack and memoization array.

---

**Step 3: Iterative DP (Bottom-Up)**

1. Convert the recursive approach into an **iterative dynamic programming** solution.
2. Use a `dp` array where `dp[i]` stores the maximum money robbed up to house `i`.
3. The transition formula remains the same:
`
   dp[i] = max(dp[i-1], nums[i] + dp[i-2])
`
4. Fill the `dp` table iteratively from `0` to `n-1`.

**Complexity**

- **Time Complexity:** `O(n)`, single iteration.
- **Space Complexity:** `O(n)`, for the `dp` array.

---

**Step 4: Optimized Iterative DP (`O(1)` Space)**

1. Observe that we only use **two previous values** (`dp[i-1]` and `dp[i-2]`).
2. Instead of maintaining an entire `dp` array, track only **two variables**.
3. Update these two variables iteratively as we progress through the list.

**Complexity**

- **Time Complexity:** `O(n)`, single pass.
- **Space Complexity:** `O(1)`, using two variables instead of a full `dp` array.

---

**Final COMPLEXITY**

 We **progressively optimized** from naive recursion to
- `O(n)` time,
-  `O(1)` space
---
**Code 💻**

_Explanation source: [original post](https://leetcode.com/problems/house-robber/solutions/6404415/)_

```python
from typing import List

class Solution0198_HouseRobber_Approach1:
    def rob(self, nums: List[int]) -> int:
        if len(nums) == 1:
            return nums[0]

        prev1, prev2 = 0, 0
        for num in nums:
            prev1, prev2 = max(prev2 + num, prev1), prev1

        return prev1
```

### 🐍 Python 2: NeetCode Python — [`Solution0198_HouseRobber_Approach2.py`](./Solution0198_HouseRobber_Approach2.py)

```python
class Solution0198_HouseRobber_Approach2:
    def rob(self, nums: List[int]) -> int:
        rob1, rob2 = 0, 0

        for n in nums:
            temp = max(n + rob1, rob2)
            rob1 = rob2
            rob2 = temp
        return rob2
```
