[← Back to Dynamic Programming](../../README.md)

# 🧩 #1681 — Minimum Incompatibility (Python)

## 📖 Problem Statement

You are given an integer array `nums`​​​ and an integer `k`. You are asked to distribute this array into `k` subsets of **equal size** such that there are no two equal elements in the same subset.

A subset's **incompatibility** is the difference between the maximum and minimum elements in that array.

Return _the**minimum possible sum of incompatibilities** of the _`k` _subsets after distributing the array optimally, or return_`-1` _if it is not possible._

A subset is a group integers that appear in the array with no particular order.

**Example 1:**
    
    
    **Input:** nums = [1,2,1,4], k = 2
    **Output:** 4
    **Explanation:** The optimal distribution of subsets is [1,2] and [1,4].
    The incompatibility is (2-1) + (4-1) = 4.
    Note that [1,1] and [2,4] would result in a smaller sum, but the first subset contains 2 equal elements.

**Example 2:**
    
    
    **Input:** nums = [6,3,8,1,3,1,2,2], k = 4
    **Output:** 6
    **Explanation:** The optimal distribution of subsets is [1,2], [2,3], [6,8], and [1,3].
    The incompatibility is (2-1) + (3-2) + (8-6) + (3-1) = 6.
    

**Example 3:**
    
    
    **Input:** nums = [5,3,3,6,3,3], k = 3
    **Output:** -1
    **Explanation:** It is impossible to distribute nums into 3 subsets where no two elements are equal in the same subset.
    

**Constraints:**

  * `1 <= k <= nums.length <= 16`
  * `nums.length` is divisible by `k`
  * `1 <= nums[i] <= nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1681_MinimumIncompatibility_test.py`](../../../../../../test/python/dp/lc_1681_minimum_incompatibility/Solution1681_MinimumIncompatibility_test.py)

### 🐍 Python 1: Set Partitioning: Integer Linear Programming & Symmetry Breaking — [`Solution1681_MinimumIncompatibility.py`](./Solution1681_MinimumIncompatibility.py)

#### 📝 Explanation

**Intuition**

In 3102. Minimum Incompatibility, we aren't just grouping numbers; we are solving a Resource-Constrained Set Partitioning problem. To shatter the complexity 💥, we must treat the input as a constraint vector and select the optimal "columns" (valid subsets) to cover the manifold.

**Approach**

**1. The Strategy: Column Generation & Feasibility ⛓️**

In a true ILP framework, we don't build subsets on the fly. Instead:
- **Candidate Generation**: We pre-calculate every feasible "column"—a subset of size $N/K$ containing only unique elements. Each column is assigned a cost equal to its range ($\max - \min$).
- **Pigeonhole Pruning**: If any integer's frequency exceeds $K$, the system is infeasible, and we terminate immediately.

**2. The Logic: Symmetry-Breaking Pruning 🔨**

A common pitfall in set partitioning is the **Permutation Explosion** (evaluating $\{A, B\}$ and $\{B, A\}$ as different). We apply a **Symmetry-Breaking Constraint**: in every recursive step, we must include the first available element of the remaining set. This forces a canonical order on the partitioning and collapses the search space by an exponential factor.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Why this is a great architecture**

- **Integer Linear Programming Framework**: By separating candidate generation from the selection logic, the code mirrors the structure of a professional-grade solver.
- **Symmetry-Breaking Integrity**: Forcing a canonical order is a "Staff-level" optimization that prevents the redundant exploration of identical state-spaces.
- **Vectorized Thinking**: The bitmask serves as a high-speed "Resource Vector," allowing for $O(1)$ intersection checks during the partitioning phase.

_Explanation source: [original post](https://leetcode.com/problems/minimum-incompatibility/solutions/7932332/)_

```python
from functools import lru_cache

class Solution1681_MinimumIncompatibility:
    def minimumIncompatibility(self, nums: List[int], k: int) -> int:
        n = len(nums)
        sz = n // k

        # 1. Feasibility Constraint: Pigeonhole Principle
        # If any element appears more than k times, partitioning is impossible
        from collections import Counter
        counts = Counter(nums)
        if any(v > k for v in counts.values()):
            return -1

        nums.sort()

        # 2. Candidate Generation (Pre-calculating valid subset costs)
        # We only care about subsets of size 'sz' with unique elements
        valid_subsets = {}
        for mask in range(1 << n):
            if bin(mask).count('1') == sz:
                subset = [nums[i] for i in range(n) if (mask >> i) & 1]
                if len(set(subset)) == sz:
                    valid_subsets[mask] = max(subset) - min(subset)

        # 3. Recursive Set Partitioning (The Optimization Manifold)
        @lru_cache(None)
        def solve(remaining_mask):
            if remaining_mask == 0:
                return 0

            res = float('inf')
            # To avoid redundant permutations, always include the first available element
            first_element = (remaining_mask & -remaining_mask).bit_length() - 1

            # Search for candidates that contain the 'first_element'
            for mask, cost in valid_subsets.items():
                if (mask & remaining_mask) == mask and (mask >> first_element) & 1:
                    res = min(res, cost + solve(remaining_mask ^ mask))

            return res

        ans = solve((1 << n) - 1)
        return int(ans) if ans != float('inf') else -1
```
