[← Back to Dynamic Programming](../../README.md)

# 🧩 #1000 — Minimum Cost to Merge Stones (Python)

## 📖 Problem Statement

There are `n` piles of `stones` arranged in a row. The `i^th` pile has `stones[i]` stones.

A move consists of merging exactly `k` **consecutive** piles into one pile, and the cost of this move is equal to the total number of stones in these `k` piles.

Return _the minimum cost to merge all piles of stones into one pile_. If it is impossible, return `-1`.

**Example 1:**
    
    
    **Input:** stones = [3,2,4,1], k = 2
    **Output:** 20
    **Explanation:** We start with [3, 2, 4, 1].
    We merge [3, 2] for a cost of 5, and we are left with [5, 4, 1].
    We merge [4, 1] for a cost of 5, and we are left with [5, 5].
    We merge [5, 5] for a cost of 10, and we are left with [10].
    The total cost was 20, and this is the minimum possible.
    

**Example 2:**
    
    
    **Input:** stones = [3,2,4,1], k = 3
    **Output:** -1
    **Explanation:** After any merge operation, there are 2 piles left, and we can't merge anymore.  So the task is impossible.
    

**Example 3:**
    
    
    **Input:** stones = [3,5,1,2,6], k = 3
    **Output:** 25
    **Explanation:** We start with [3, 5, 1, 2, 6].
    We merge [5, 1, 2] for a cost of 8, and we are left with [3, 8, 6].
    We merge [3, 8, 6] for a cost of 17, and we are left with [17].
    The total cost was 25, and this is the minimum possible.
    

**Constraints:**

  * `n == stones.length`
  * `1 <= n <= 30`
  * `1 <= stones[i] <= 100`
  * `2 <= k <= 30`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1000_MinimumCostToMergeStones_Approach1_test.py`](../../../../../../test/python/dp/lc_1000_minimum_cost_to_merge_stones/Solution1000_MinimumCostToMergeStones_Approach1_test.py) · [`Solution1000_MinimumCostToMergeStones_Approach2_test.py`](../../../../../../test/python/dp/lc_1000_minimum_cost_to_merge_stones/Solution1000_MinimumCostToMergeStones_Approach2_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution1000_MinimumCostToMergeStones_Approach1.py`](./Solution1000_MinimumCostToMergeStones_Approach1.py)

```python
class Solution1000_MinimumCostToMergeStones_Approach1:
    def mergeStones(self, stones: list[int], k: int) -> int:
        n = len(stones)
        if (n - 1) % (k - 1) != 0:
            return -1
        prefix = [0]*(n+1)
        for i in range(n):
            prefix[i+1] = prefix[i] + stones[i]
        dp = [[0]*n for _ in range(n)]
        for length in range(2, n+1):
            for i in range(0, n-length+1):
                j = i + length - 1
                best = float('inf')
                idx = i
                while idx < j:
                    best = min(best, dp[i][idx] + dp[idx+1][j])
                    idx += k - 1
                if (length - 1) % (k - 1) == 0:
                    best += prefix[j+1] - prefix[i]
                dp[i][j] = best
        return dp[0][n-1]
```

### 🐍 Python 2: 🚀 K-way Partitioning: Vectorized Interval Optimization 💰 — [`Solution1000_MinimumCostToMergeStones_Approach2.py`](./Solution1000_MinimumCostToMergeStones_Approach2.py)

#### 📝 Explanation

**Intuition**

In high-performance algorithm design, the goal is often to move away from generic templates and toward a solution that mirrors the physical constraints of the problem. For the **Minimum Cost to Merge Stones**, we treat the piles as a discrete signal that must be collapsed through a specific parity.

**Approach**

**1. The Physical Constraint: Parity Check ⛓️**

The first step in any optimization is defining the feasibility boundary. To merge $n$ piles into 1 using $k$-sized steps, the system must satisfy the following parity:
$$(n - 1) \pmod{k - 1} == 0$$
If this condition isn't met, the state space cannot converge to a single pile, and the cost is infinite.

**2. The Strategy: Signal Integration & State Pruning 🔨**

We solve this by mapping the problem to a **K-way Partitioning Manifold**:
- **Vectorized Signal Integration**: We treat the stones as a field and use `np.cumsum` to create an **Integral Image**. This allows us to calculate the merge cost for any window $[i, j]$ in $O(1)$ time, eliminating manual accumulation loops.
- **Active Set Pruning (3D Memoization)**: By introducing a third parameter ($p$) representing the target number of piles, we prune the search space. The solver only evaluates paths that are mathematically capable of reaching the $K$-merge target.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**The Strengths of this Architecture 🏆**

- **Theoretical Soundness**: The logic is a direct reflection of the $K$-way split requirement, ensuring we only compute valid states.
- **Vectorized Efficiency**: By using NumPy for signal integration, we leverage optimized C-level operations for the cost basis.
- **Professional Clarity**: This approach replaces obscure branching with a clear, recursive manifold mapping that is easy to audit and maintain.

**Stop building tables; start optimizing manifolds. 💥💰🚀**

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-merge-stones/solutions/7898406/)_

```python
import numpy as np
from functools import lru_cache

class Solution1000_MinimumCostToMergeStones_Approach2:
    def mergeStones(self, stones: List[int], k: int) -> int:
        n = len(stones)
        if (n - 1) % (k - 1) != 0:
            return -1

        # Vectorized Signal Integration
        prefix_sums = np.zeros(n + 1, dtype=int)
        prefix_sums[1:] = np.cumsum(stones)

        @lru_cache(None)
        def optimize(i, j, p):
            """
            i, j: Interval bounds
            p: Target number of piles to reduce to
            """
            # Base Case: Single element can only be 1 pile
            if i == j:
                return 0 if p == 1 else float('inf')

            # Target = 1: Collapse the K-way partition into one
            if p == 1:
                return optimize(i, j, k) + int(prefix_sums[j+1] - prefix_sums[i])

            # Target > 1: Split the interval into (1) pile and (p-1) piles
            # We step by (k-1) to ensure the first split is always "mergeable"
            res = float('inf')
            for m in range(i, j, k - 1):
                res = min(res, optimize(i, m, 1) + optimize(m + 1, j, p - 1))
            return res

        result = optimize(0, n - 1, 1)
        return int(result) if result != float('inf') else -1
```
