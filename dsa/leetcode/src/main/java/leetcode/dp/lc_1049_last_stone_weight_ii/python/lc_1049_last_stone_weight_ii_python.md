[← Back to Dynamic Programming](../../README.md)

# 🧩 #1049 — Last Stone Weight II (Python)

## 📖 Problem Statement

You are given an array of integers `stones` where `stones[i]` is the weight of the `i^th` stone.

We are playing a game with the stones. On each turn, we choose any two stones and smash them together. Suppose the stones have weights `x` and `y` with `x <= y`. The result of this smash is:

  * If `x == y`, both stones are destroyed, and
  * If `x != y`, the stone of weight `x` is destroyed, and the stone of weight `y` has new weight `y - x`.



At the end of the game, there is **at most one** stone left.

Return _the smallest possible weight of the left stone_. If there are no stones left, return `0`.

**Example 1:**
    
    
    **Input:** stones = [2,7,4,1,8,1]
    **Output:** 1
    **Explanation:**
    We can combine 2 and 4 to get 2, so the array converts to [2,7,1,8,1] then,
    we can combine 7 and 8 to get 1, so the array converts to [2,1,1,1] then,
    we can combine 2 and 1 to get 1, so the array converts to [1,1,1] then,
    we can combine 1 and 1 to get 0, so the array converts to [1], then that's the optimal value.
    

**Example 2:**
    
    
    **Input:** stones = [31,26,33,21,40]
    **Output:** 5
    

**Constraints:**

  * `1 <= stones.length <= 30`
  * `1 <= stones[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1049_LastStoneWeightIi_Approach1_test.py`](../../../../../../test/python/dp/lc_1049_last_stone_weight_ii/Solution1049_LastStoneWeightIi_Approach1_test.py) · [`Solution1049_LastStoneWeightIi_Approach2_test.py`](../../../../../../test/python/dp/lc_1049_last_stone_weight_ii/Solution1049_LastStoneWeightIi_Approach2_test.py)

### 🐍 Python 1: Python3 | Optimal Iterative Dynamic Programming Solution🔥🔥🔥 — [`Solution1049_LastStoneWeightIi_Approach1.py`](./Solution1049_LastStoneWeightIi_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
This is a transformed version of the classic "knapsack" problem, so I solved it with a DP approach.

We calculate the total sum and set `target` to half of the total sum. We use `target` to initialize the size of `dp` layers.

We iterate backwards from `n-1` to 0 with index `i`, and iterate for each possible sack size from 0 to `target` with `size`。

Since this is a knapsack problem, we have two options:
1. Skip: Copy over the previous result
2. Take: Take the stone if our sack can contain it.

The maximum of the two is the final result of `dp[i][size]`. The reason we want the max is because with the greater values, we can create the smaller difference.

We return `total - 2 * dp[0][target]` as our result.

The 1D solution uses the same exact logic but reduces the 2D array, into two 1D arrays. We can do this because we notice with knapsack, `i` always increases, so we don't really need it.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n*sum)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n*sum)$$  -- 2D Array solution
$$O(sum)$$  -- 1D Array solution
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/last-stone-weight-ii/solutions/7704980/)_

```python
class Solution1049_LastStoneWeightIi_Approach1:
    """Iterative 2D Solution"""
    def lastStoneWeightII(self, stones: list[int]) -> int:
        n = len(stones)
        total = sum(stones)
        target = total // 2
        dp = [[0] * (target+1) for _ in range(n+1)]
        for i in range(n-1, -1, -1):
            for size in range(target+1):
                skip = dp[i+1][size]
                take = dp[i+1][size - stones[i]] + stones[i] if size >= stones[i] else float('-inf')
                dp[i][size] = max(skip, take)
        return total - 2 * dp[0][target]
```

### 🐍 Python 2: NeetCode Python — [`Solution1049_LastStoneWeightIi_Approach2.py`](./Solution1049_LastStoneWeightIi_Approach2.py)

```python
class Solution1049_LastStoneWeightIi_Approach2:
    def lastStoneWeightII(self, stones: List[int]) -> int:
        # Memoization
        stoneSum = sum(stones)
        target = ceil(stoneSum / 2)

        def dfs(i, total):
            if total >= target or i == len(stones):
                return abs(total - (stoneSum - total))
            if (i, total) in dp:
                return dp[(i, total)]

            dp[(i, total)] = min(dfs(i + 1, total),
                                 dfs(i + 1, total + stones[i]))
            return dp[(i, total)]

        dp = {}
        return dfs(0, 0)
```
