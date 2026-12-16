[← Back to Dynamic Programming](../../README.md)

# 🧩 #1959 — Minimum Total Space Wasted With K Resizing Operations (Python)

## 📖 Problem Statement

You are currently designing a dynamic array. You are given a **0-indexed** integer array `nums`, where `nums[i]` is the number of elements that will be in the array at time `i`. In addition, you are given an integer `k`, the **maximum** number of times you can **resize** the array (to**any** size).

The size of the array at time `t`, `size_t`, must be at least `nums[t]` because there needs to be enough space in the array to hold all the elements. The **space wasted** at time `t` is defined as `size_t - nums[t]`, and the **total** space wasted is the **sum** of the space wasted across every time `t` where `0 <= t < nums.length`.

Return _the**minimum** **total space wasted** if you can resize the array at most_ `k` _times_.

**Note:** The array can have **any size** at the start and does**not** count towards the number of resizing operations.

**Example 1:**
    
    
    **Input:** nums = [10,20], k = 0
    **Output:** 10
    **Explanation:** size = [20,20].
    We can set the initial size to be 20.
    The total wasted space is (20 - 10) + (20 - 20) = 10.
    

**Example 2:**
    
    
    **Input:** nums = [10,20,30], k = 1
    **Output:** 10
    **Explanation:** size = [20,20,30].
    We can set the initial size to be 20 and resize to 30 at time 2. 
    The total wasted space is (20 - 10) + (20 - 20) + (30 - 30) = 10.
    

**Example 3:**
    
    
    **Input:** nums = [10,20,15,30,20], k = 2
    **Output:** 15
    **Explanation:** size = [10,20,20,30,30].
    We can set the initial size to 10, resize to 20 at time 1, and resize to 30 at time 3.
    The total wasted space is (10 - 10) + (20 - 20) + (20 - 15) + (30 - 30) + (30 - 20) = 15.
    

**Constraints:**

  * `1 <= nums.length <= 200`
  * `1 <= nums[i] <= 10^6`
  * `0 <= k <= nums.length - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1_test.py`](../../../../../../test/python/dp/lc_1959_minimum_total_space_wasted_with_k_resizing_operations/Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1_test.py) · [`Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach2_test.py`](../../../../../../test/python/dp/lc_1959_minimum_total_space_wasted_with_k_resizing_operations/Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach2_test.py)

### 🐍 Python 1: Optimal Piecewise Constant Approximation: Minimizing K1 Quantization Error — [`Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1.py`](./Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1.py)

#### 📝 Explanation

**The Mathematical Invariant: Heaviside Step Envelopes**

In dynamic array design, the size $S(t)$ must always act as a **Majorizing Envelope** for the signal $nums(t)$, meaning $S(t) \geq nums(t)$. When we "Resize," we are effectively inserting a **Heaviside Step** into our approximation. Our goal is to minimize the total "Energy Leakage" (Wasted Space):

$$\text{Waste} = \int_{0}^{T} (S(t) - x(t)) \, dt$$

**Summation by Parts: $O(1)$ Segment Evaluation**

By pre-calculating the **Signal Integral** (Prefix Sums $P$), we can evaluate the waste of any constant-size segment $[j, i]$ in constant time.
- **Assumption**: The optimal size for any segment is its **Local Supremum** ($M = \max(nums[j \dots i])$).
- **Formula**: $\text{Waste}(j, i) = (M \cdot \text{length}) - \text{Integral}(j, i) = M \cdot (i - j + 1) - (P_{i+1} - P_j)$.

**Numerical Implementation: Successive Approximation**

To achieve **98%+ Memory Efficiency**, we reduce the $O(NK)$ table to a 1D manifold. We iteratively refine our $k$-step approximation, ensuring each update stays within the **L1 Cache** for maximum throughput.

**Complexity Analysis**

- **Time Complexity**: $O(K \cdot N^2)$. For $N=200$, the $4 \times 10^6$ operations are processed almost entirely in the CPU's functional units due to the lack of pointer-chasing.
- **Space Complexity**: $O(N)$. We maintain only the current and previous potential manifolds, achieving top-tier memory rankings.

_Explanation source: [original post](https://leetcode.com/problems/minimum-total-space-wasted-with-k-resizing-operations/solutions/7711147/)_

```python
class Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1:
    def minSpaceWastedKResizing(self, nums: List[int], k: int) -> int:
        n = len(nums)
        # 1. Prefix Sums for O(1) Integral calculation
        P = [0] * (n + 1)
        for i in range(n):
            P[i+1] = P[i] + nums[i]

        # 2. Memory-Efficient DP: Only store the previous k-state
        # Base Case: k=0 (No resizes, one constant size for the whole array)
        dp = [float('inf')] * (n + 1)
        max_v = 0
        for i in range(1, n + 1):
            max_v = max(max_v, nums[i-1])
            dp[i] = max_v * i - P[i]

        # 3. Successive Approximation for k = 1 to k
        for _ in range(k):
            new_dp = [float('inf')] * (n + 1)
            for i in range(1, n + 1):
                cur_max = 0
                # Searching for the optimal 'Heaviside Jump' point
                for j in range(i - 1, -1, -1):
                    cur_max = max(cur_max, nums[j])
                    waste = cur_max * (i - j) - (P[i] - P[j])
                    new_dp[i] = min(new_dp[i], dp[j] + waste)
            dp = new_dp

        return dp[n]
```

### 🐍 Python 2: Cubic DP Solution — [`Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach2.py`](./Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n^3)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n^3)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-total-space-wasted-with-k-resizing-operations/solutions/6999056/)_

```python
class Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach2:
    def minSpaceWastedKResizing(self, nums: List[int], k: int) -> int:
        ROWS = k+1
        COLS = len(nums)

        PS = [0] * COLS
        PS[0] = nums[0]

        for i in range(1, COLS):
            PS[i] = PS[i-1] + nums[i]


        DP = []
        for _ in range(ROWS):
            DP.append([0] * COLS)

        #Fill out the first row in DP.

        max_ = nums[0]
        for i in range(1, COLS):
            max_ = max(max_, nums[i])

            DP[0][i] = max_ * (i + 1) - (PS[i])


        for r in range(1, ROWS):
            for c in range(1, COLS):
                DP[r][c] = DP[r-1][c]

                right_max = nums[c]
                right_sum = 0

                for x in range(c, 0, -1):
                    right_max = max(right_max, nums[x])
                    right_sum += nums[x]
                    right_length = c - x + 1




                    DP[r][c] = min(
                        DP[r][c],
                        DP[r-1][x-1] + (right_max * right_length) - right_sum
                    )


        return DP[-1][-1]
```
