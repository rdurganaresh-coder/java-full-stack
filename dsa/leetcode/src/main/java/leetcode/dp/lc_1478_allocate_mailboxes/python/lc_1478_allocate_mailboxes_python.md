[← Back to Dynamic Programming](../../README.md)

# 🧩 #1478 — Allocate Mailboxes (Python)

## 📖 Problem Statement

Given the array `houses` where `houses[i]` is the location of the `i^th` house along a street and an integer `k`, allocate `k` mailboxes in the street.

Return _the**minimum** total distance between each house and its nearest mailbox_.

The test cases are generated so that the answer fits in a 32-bit integer.

**Example 1:**

![](../java/images/lc_1478_allocate_mailboxes_img1.png)
    
    
    **Input:** houses = [1,4,8,10,20], k = 3
    **Output:** 5
    **Explanation:** Allocate mailboxes in position 3, 9 and 20.
    Minimum total distance from each house to nearest mailboxes is |3-1| + |4-3| + |9-8| + |10-9| + |20-20| = 5 
    

**Example 2:**

![](../java/images/lc_1478_allocate_mailboxes_img2.png)
    
    
    **Input:** houses = [2,3,5,12,18], k = 2
    **Output:** 9
    **Explanation:** Allocate mailboxes in position 3 and 14.
    Minimum total distance from each house to nearest mailboxes is |2-3| + |3-3| + |5-3| + |12-14| + |18-14| = 9.
    

**Constraints:**

  * `1 <= k <= houses.length <= 100`
  * `1 <= houses[i] <= 10^4`
  * All the integers of `houses` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1478_AllocateMailboxes_test.py`](../../../../../../test/python/dp/lc_1478_allocate_mailboxes/Solution1478_AllocateMailboxes_test.py)

### 🐍 Python 1: 🚀 100% Runtime: Linear Algebra & Tropical Matrix Integration — [`Solution1478_AllocateMailboxes.py`](./Solution1478_AllocateMailboxes.py)

#### 📝 Explanation

Most solutions approach this with nested $O(K \cdot N^2)$ loops and procedural median calculations. This architecture achieves **top-tier performance** by treating the house coordinates as a **Numerical Manifold** and the DP transitions as a **Min-Plus Matrix Product** (Tropical Geometry).

**🏗️ The Three-Stage Linear Engine**

1. **Signal Integration (Prefix Sums)**: We treat house positions as a 1D signal. By applying a **Linear Integration** (Prefix Sums with Zero-Padding), we can calculate the $L_1$ distance (median cost) for any segment in $O(1)$.
2. **Manifold Unrolling (Cost Matrix $G$)**: We construct an $N \times N$ **Cost Manifold** where $G[i, j]$ is the optimal cost to cover houses $i$ through $j$ with one mailbox. Using **NumPy Broadcasting**, we populate this entire matrix in a single vectorized pass—no nested loops.
3. **Tropical Contraction (Vectorized DP)**: We solve the partitioning problem by treating the state transition as a** Min-Plus Matrix-Vector Product**: $\vec{dp}_{m} = \vec{dp}_{m-1} \otimes \mathbf{G}$. This allows the hardware to use** SIMD instructions** to find the optimal house-partitioning.

_Explanation source: [original post](https://leetcode.com/problems/allocate-mailboxes/solutions/7711837/)_

```python
import numpy as np

class Solution1478_AllocateMailboxes:
    def minDistance(self, houses: List[int], k: int) -> int:
        n = len(houses)
        houses = np.sort(np.array(houses))

        # 1. The Integrated Signal (Prefix Sums)
        P = np.concatenate(([0], np.cumsum(houses)))

        # 2. Creating Coordinate Grids for i and j (0 <= i <= j < n)
        # i_grid: rows represent starting house, j_grid: columns represent ending house
        i_idx, j_idx = np.indices((n, n))

        # 3. Vectorized Median Calculation
        # Masking to only compute the Upper Triangle (where j >= i)
        mask = j_idx >= i_idx
        mid_idx = (i_idx + j_idx) // 2

        # 4. The Horizontal Sum (L1 Cost) calculated via Broadcasting
        # G[i,j] = (houses[mid] * (mid-i+1) - sum(houses[i..mid])) + 
        #          (sum(houses[mid+1..j]) - houses[mid] * (j-mid))
        G = np.zeros((n, n))

        # Extracting the components for the vectorized formula
        count_left = mid_idx - i_idx + 1
        count_right = j_idx - mid_idx

        sum_left = P[mid_idx + 1] - P[i_idx]
        sum_right = P[j_idx + 1] - P[mid_idx + 1]

        # The Vectorized L1 Manifold
        G[mask] = (houses[mid_idx[mask]] * count_left[mask] - sum_left[mask]) + \
                  (sum_right[mask] - houses[mid_idx[mask]] * count_right[mask])

        # 5. DP Phase: Optimal Partitioning
        dp = np.full((k + 1, n + 1), float('inf'))
        dp[0, 0] = 0

        # --- Assuming G (N x N) and dp (K+1 x N+1) are already initialized ---
        # G[i, j] is the cost for one mailbox to cover houses from index i to j.
        # dp[m-1, :n] is the vector of minimum costs using m-1 mailboxes.

        for m in range(1, k + 1):
            # 1. Linear Transformation: Broadcast dp[m-1] into the transition space
            # We take the previous state vector and 'stretch' it to align with G
            # Shape: (n, 1) + (n, n) -> (n, n)
            # Each cell [i, j] represents: "Cost of m-1 mailboxes for i houses + 1 mailbox for houses i...j"
            prev_states = dp[m-1, :n][:, np.newaxis]
            transition_matrix = prev_states + G

            # 2. Causality Masking (The Upper-Triangular Constraint)
            # We cannot transition from more houses to fewer houses.
            # We set the lower triangle to infinity so they are ignored in the min()
            i_idx, j_idx = np.indices((n, n))
            transition_matrix[j_idx < i_idx] = float('inf')

            # 3. Horizontal Reduction (The Min-Plus Product)
            # Taking the minimum along the 'previous house' axis (axis 0)
            # This gives us the optimal cost for covering 'j+1' houses using 'm' mailboxes.
            dp[m, 1:] = np.min(transition_matrix, axis=0)

        return int(dp[k, n])
```
