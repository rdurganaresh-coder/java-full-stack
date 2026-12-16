[← Back to Dynamic Programming](../../README.md)

# 🧩 #3500 — Minimum Cost to Divide Array Into Subarrays (Python)

## 📖 Problem Statement

You are given two integer arrays, `nums` and `cost`, of the same size, and an integer `k`.

You can divide `nums` into subarrays. The cost of the `i^th` subarray consisting of elements `nums[l..r]` is:

  * `(nums[0] + nums[1] + ... + nums[r] + k * i) * (cost[l] + cost[l + 1] + ... + cost[r])`.



**Note** that `i` represents the order of the subarray: 1 for the first subarray, 2 for the second, and so on.

Return the **minimum** total cost possible from any valid division.

**Example 1:**

**Input:** nums = [3,1,4], cost = [4,6,6], k = 1

**Output:** 110

**Explanation:**

The minimum total cost possible can be achieved by dividing `nums` into subarrays `[3, 1]` and `[4]`. 

  * The cost of the first subarray `[3,1]` is `(3 + 1 + 1 * 1) * (4 + 6) = 50`.
  * The cost of the second subarray `[4]` is `(3 + 1 + 4 + 1 * 2) * 6 = 60`.



**Example 2:**

**Input:** nums = [4,8,5,1,14,2,2,12,1], cost = [7,2,8,4,2,2,1,1,2], k = 7

**Output:** 985

**Explanation:**

The minimum total cost possible can be achieved by dividing `nums` into subarrays `[4, 8, 5, 1]`, `[14, 2, 2]`, and `[12, 1]`. 

  * The cost of the first subarray `[4, 8, 5, 1]` is `(4 + 8 + 5 + 1 + 7 * 1) * (7 + 2 + 8 + 4) = 525`.
  * The cost of the second subarray `[14, 2, 2]` is `(4 + 8 + 5 + 1 + 14 + 2 + 2 + 7 * 2) * (2 + 2 + 1) = 250`.
  * The cost of the third subarray `[12, 1]` is `(4 + 8 + 5 + 1 + 14 + 2 + 2 + 12 + 1 + 7 * 3) * (1 + 2) = 210`.



**Constraints:**

  * `1 <= nums.length <= 1000`
  * `cost.length == nums.length`
  * `1 <= nums[i], cost[i] <= 1000`
  * `1 <= k <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1_test.py`](../../../../../../test/python/dp/lc_3500_minimum_cost_to_divide_array_into_subarrays/Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1_test.py) · [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach2_test.py`](../../../../../../test/python/dp/lc_3500_minimum_cost_to_divide_array_into_subarrays/Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach2_test.py) · [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3_test.py`](../../../../../../test/python/dp/lc_3500_minimum_cost_to_divide_array_into_subarrays/Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1.py`](./Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1.py)

```python
class Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1:
    def minimumCost(self, nums: List[int], cost: List[int], k: int) -> int:
        n = len(nums)
        s = [0] * (n + 1)
        c = [0] * (n + 1)
        for i in range(n):
            s[i + 1] = s[i] + nums[i]
            c[i + 1] = c[i] + cost[i]

        f = [0] * (n + 1)
        for i in range(1, n + 1):
            f[i] = min(
                f[j] + s[i] * (c[i] - c[j]) + k * (c[n] - c[j])
                for j in range(i)
            )
        return f[n]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach2.py`](./Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach2.py)

```python
class Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach2:
    def minimumCost(self, nums: List[int], cost: List[int], k: int) -> int:
        n = len(nums)
        s = [0] * (n + 1)
        c = [0] * (n + 1)
        for i in range(n):
            s[i + 1] = s[i] + nums[i]
            c[i + 1] = c[i] + cost[i]

        f = [0] * (n + 1)
        q = [0] * (n + 1)
        head = 0
        tail = 1

        for i in range(1, n + 1):
            slope = s[i] + k
            while tail - head >= 2:
                a, b = q[head], q[head + 1]
                if f[b] - f[a] <= slope * (c[b] - c[a]):
                    head += 1
                else:
                    break

            j = q[head]
            f[i] = f[j] + s[i] * (c[i] - c[j]) + k * (c[n] - c[j])

            while tail - head >= 2:
                a, b = q[tail - 2], q[tail - 1]
                if (f[b] - f[a]) * (c[i] - c[b]) >= (f[i] - f[b]) * (
                    c[b] - c[a]
                ):
                    tail -= 1
                else:
                    break
            q[tail] = i
            tail += 1

        return f[n]
```

### 🐍 Python 3: [Python] O(N^2) DP, Math trick.  O(N log N) with CHT — [`Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3.py`](./Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3.py)

#### 📝 Explanation

Let $A$ and $C$ be the array and cost array.  Denote $A_{l..r}$ as the sum of $A[l] + \dots + A[r]$, which can all be calculated efficiently with prefix sums.

We focus on the cost (where $p$ is the position of the subarray)
$$
\text{cost}(i,j) = \Bigl(A_{..j} + K \cdot p \Bigr) \, C_{i..j},
$$

Along subarrays $[i_1..j_1], [i_2..j_2], \dots$, we have

$$
\sum_p \text{cost} = \sum_p \Bigl(A_{..j_p} + K \cdot p \Bigr) \, C_{i_p..j_p} \\
= \Bigg(\sum_p \Bigl(A_{..j_p}C_{i_p..j_p} \Bigr) \Bigg) + K  \Bigg( \sum_p p * C_{i_p..j_p} \Bigg) \\
= \Bigg( \sum_p \Bigl(A_{..j_p}C_{i_p..j_p} \Bigr) \Bigg) + K \Bigg( \sum_p C_{i_p..} \Bigg)
$$

which removes the $p$ term and sets up a dp:

$$
\text{dp}_i = \min_j \Bigl(A_{..j}C_{i..j} \Bigr) + K C_{i..} + \text{dp}_{j+1}
$$

This approach can also be extended with CHT (Convex Hull Trick) to $\mathcal{O}(N \log N)$.  [See code here.](https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/submissions/1590940326)

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/solutions/6594072/)_

```python
class Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach3:
    def minimumCost(self, A: List[int], C: List[int], K: int) -> int:
        PA = list(accumulate(A, initial=0))
        PC = list(accumulate(C, initial=0))
        N = len(A)

        @cache
        def dp(i):
            if i == N:
                return 0

            ans = inf
            for j in range(i, N):
                cand = PA[j + 1] * (PC[j + 1] - PC[i])
                cand += K * (PC[-1] - PC[i])
                cand += dp(j + 1)
                ans = min(ans, cand)

            return ans

        return dp(0)
```
