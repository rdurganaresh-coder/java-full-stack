[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #798 — Smallest Rotation with Highest Score (Python)

## 📖 Problem Statement

You are given an array `nums`. You can rotate it by a non-negative integer `k` so that the array becomes `[nums[k], nums[k + 1], ... nums[nums.length - 1], nums[0], nums[1], ..., nums[k-1]]`. Afterward, any entries that are less than or equal to their index are worth one point.

  * For example, if we have `nums = [2,4,1,3,0]`, and we rotate by `k = 2`, it becomes `[1,3,0,2,4]`. This is worth `3` points because `1 > 0` [no points], `3 > 1` [no points], `0 <= 2` [one point], `2 <= 3` [one point], `4 <= 4` [one point].



Return _the rotation index_`k` _that corresponds to the highest score we can achieve if we rotated_`nums` _by it_. If there are multiple answers, return the smallest such index `k`.

**Example 1:**
    
    
    **Input:** nums = [2,3,1,4,0]
    **Output:** 3
    **Explanation:** Scores for each k are listed below: 
    k = 0,  nums = [2,3,1,4,0],    score 2
    k = 1,  nums = [3,1,4,0,2],    score 3
    k = 2,  nums = [1,4,0,2,3],    score 3
    k = 3,  nums = [4,0,2,3,1],    score 4
    k = 4,  nums = [0,2,3,1,4],    score 3
    So we should choose k = 3, which has the highest score.
    

**Example 2:**
    
    
    **Input:** nums = [1,3,0,2,4]
    **Output:** 0
    **Explanation:** nums will always have 3 points no matter how it shifts.
    So we will choose the smallest k, which is 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] < nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0798_SmallestRotationWithHighestScore_Approach1_test.py`](../../../../../../test/python/arrays/lc_0798_smallest_rotation_with_highest_score/Solution0798_SmallestRotationWithHighestScore_Approach1_test.py) · [`Solution0798_SmallestRotationWithHighestScore_Approach2_test.py`](../../../../../../test/python/arrays/lc_0798_smallest_rotation_with_highest_score/Solution0798_SmallestRotationWithHighestScore_Approach2_test.py)

### 🐍 Python 1: Numerical Calculus: Discrete Integration on a Toroidal Manifold — [`Solution0798_SmallestRotationWithHighestScore_Approach1.py`](./Solution0798_SmallestRotationWithHighestScore_Approach1.py)

#### 📝 Explanation

**The Mathematical Framework**

In this problem, we are looking for the rotation $k$ that maximizes a score. Instead of simulating every rotation (an $O(N^2)$ operation), we treat the score as a **discrete signal $S(k)$**.

We solve this by:
- **Differentiating the Signal**: Identifying the precise points (indices) where an element enters or exits its "scoring zone."
- **Mapping the Manifold**: Since the array is cyclic, these zones are projected onto a circle (torus).
- **Integrating (Abel Accumulation):** Using the discrete analog of an integral—the **Prefix Sum**—to reconstruct the total score signal from its derivatives.

**Approach**

An element $nums[i]$ is "worthless" (scores 0) when its rotated index $i' < nums[i]$. This occurs during a specific interval of rotations $k$.
- **Point Loss Boundary**: $k_{left} = (i - nums[i] + 1) \pmod n$
- **Point Gain Boundary**: $k_{right} = (i + 1) \pmod n$

By marking these boundaries in a **Difference Array**, we can calculate the global maximum in a single linear pass.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/smallest-rotation-with-highest-score/solutions/8131555/)_

```python
import numpy as np

class Solution0798_SmallestRotationWithHighestScore_Approach1:
    def bestRotation(self, nums: List[int]) -> int:
        n = len(nums)
        nums = np.array(nums, dtype=np.int32)
        indices = np.arange(n, dtype=np.int32)

        # 1. Calculate the 'Boundaries' for the 'Point Loss' intervals
        # Left boundary: where the element starts to be worth 0 points
        # Right boundary: where the element becomes worth 1 point again
        left = (indices - nums + 1) % n
        right = (indices + 1) % n

        # 2. Construct the Derivative Array (Difference Array)
        # Instead of a loop, we use np.add.at for vectorized accumulation
        # at specific boundary indices.
        diffs = np.zeros(n + 1, dtype=np.int32)

        # Subtract at point-loss start, add at point-loss end
        np.add.at(diffs, left, -1)
        np.add.at(diffs, right, 1)

        # 3. Handle the Toroidal Wrap-around
        # If left > right, the 'bad' interval crosses the k=0 boundary.
        # We find these cases via vector comparison and apply the correction.
        wraps = left > right
        # For every wrapped interval, the score at k=0 is decreased
        diffs[0] -= np.sum(wraps)

        # 4. Discrete Integration (Abel Accumulation)
        # Integrating the deltas and adding the base constant 'n'
        scores = np.cumsum(diffs[:-1]) + n

        # 5. Peak Detection on the Manifold
        return int(np.argmax(scores))
```

### 🐍 Python 2: Smallest Rotation with Highest Score-Difference Array & Prefix Sum Optimization for Rotation Scoring — [`Solution0798_SmallestRotationWithHighestScore_Approach2.py`](./Solution0798_SmallestRotationWithHighestScore_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/smallest-rotation-with-highest-score/solutions/7719459/)_

```python
class Solution0798_SmallestRotationWithHighestScore_Approach2:
    def bestRotation(self, nums: List[int]) -> int:
        n = len(nums)
        change = [0] * n

        score = 0

        for i, val in enumerate(nums):
            if val <= i:
                score += 1

            low = (i + 1) % n
            high = (i - val + 1) % n

            change[low] += 1
            change[high] -= 1

            if low >= high:
                change[0] += 1

        max_score = score
        best_k = 0

        for k in range(1, n):
            score += change[k]
            if score > max_score:
                max_score = score
                best_k = k

        return best_k
```
