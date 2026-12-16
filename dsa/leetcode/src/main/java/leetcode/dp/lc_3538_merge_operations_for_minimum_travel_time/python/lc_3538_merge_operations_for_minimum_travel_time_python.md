[← Back to Dynamic Programming](../../README.md)

# 🧩 #3538 — Merge Operations for Minimum Travel Time (Python)

## 📖 Problem Statement

You are given a straight road of length `l` km, an integer `n`, an integer `k`**,** and **two** integer arrays, `position` and `time`, each of length `n`.

The array `position` lists the positions (in km) of signs in **strictly** increasing order (with `position[0] = 0` and `position[n - 1] = l`).

Each `time[i]` represents the time (in minutes) required to travel 1 km between `position[i]` and `position[i + 1]`.

You **must** perform **exactly** `k` merge operations. In one merge, you can choose any **two** adjacent signs at indices `i` and `i + 1` (with `i > 0` and `i + 1 < n`) and:

  * Update the sign at index `i + 1` so that its time becomes `time[i] + time[i + 1]`.
  * Remove the sign at index `i`.



Return the **minimum** **total** **travel time** (in minutes) to travel from 0 to `l` after **exactly** `k` merges.

**Example 1:**

**Input:** l = 10, n = 4, k = 1, position = [0,3,8,10], time = [5,8,3,6]

**Output:** 62

**Explanation:**

  * Merge the signs at indices 1 and 2. Remove the sign at index 1, and change the time at index 2 to `8 + 3 = 11`.

  * After the merge: 
    * `position` array: `[0, 8, 10]`
    * `time` array: `[5, 11, 6]`
    *   * Segment | Distance (km) | Time per km (min) | Segment Travel Time (min)  
---|---|---|---  
0 → 8 | 8 | 5 | 8 × 5 = 40  
8 → 10 | 2 | 11 | 2 × 11 = 22  
  * Total Travel Time: `40 + 22 = 62`, which is the minimum possible time after exactly 1 merge.



**Example 2:**

**Input:** l = 5, n = 5, k = 1, position = [0,1,2,3,5], time = [8,3,9,3,3]

**Output:** 34

**Explanation:**

  * Merge the signs at indices 1 and 2. Remove the sign at index 1, and change the time at index 2 to `3 + 9 = 12`.
  * After the merge: 
    * `position` array: `[0, 2, 3, 5]`
    * `time` array: `[8, 12, 3, 3]`
    *   * Segment | Distance (km) | Time per km (min) | Segment Travel Time (min)  
---|---|---|---  
0 → 2 | 2 | 8 | 2 × 8 = 16  
2 → 3 | 1 | 12 | 1 × 12 = 12  
3 → 5 | 2 | 3 | 2 × 3 = 6  
  * Total Travel Time: `16 + 12 + 6 = 34`**,** which is the minimum possible time after exactly 1 merge.



**Constraints:**

  * `1 <= l <= 10^5`
  * `2 <= n <= min(l + 1, 50)`
  * `0 <= k <= min(n - 2, 10)`
  * `position.length == n`
  * `position[0] = 0` and `position[n - 1] = l`
  * `position` is sorted in strictly increasing order.
  * `time.length == n`
  * `1 <= time[i] <= 100​`
  * `1 <= sum(time) <= 100`​​​​​​

---

## 🐍 Python Solutions

**Python tests:** [`Solution3538_MergeOperationsForMinimumTravelTime_Approach1_test.py`](../../../../../../test/python/dp/lc_3538_merge_operations_for_minimum_travel_time/Solution3538_MergeOperationsForMinimumTravelTime_Approach1_test.py) · [`Solution3538_MergeOperationsForMinimumTravelTime_Approach2_test.py`](../../../../../../test/python/dp/lc_3538_merge_operations_for_minimum_travel_time/Solution3538_MergeOperationsForMinimumTravelTime_Approach2_test.py) · [`Solution3538_MergeOperationsForMinimumTravelTime_Approach3_test.py`](../../../../../../test/python/dp/lc_3538_merge_operations_for_minimum_travel_time/Solution3538_MergeOperationsForMinimumTravelTime_Approach3_test.py)

### 🐍 Python 1: Confusing DP, but surprisingly intuitive — [`Solution3538_MergeOperationsForMinimumTravelTime_Approach1.py`](./Solution3538_MergeOperationsForMinimumTravelTime_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

This problem is relatively intuitive but a very tricky dp variant.

The difficulty lies in the mismatch of carrying forward speed during merge operations but storing the previous speed and distance for when you travel.

When you use a merge operation, your current position and speed lags behind, but you need to carry forward the speed at that index. This is the difficult part of the problem.

Once you get over the lagging values, its a simple take not take DP and check at the end whether you've merged the correct amount of times.

**Approach**

<!-- Describe your approach to solving the problem. -->

Variables in dp:
- **cidx:** Current index in dp
- **speed:** this is the speed if we are to jump from the previous position to the current
- **extra_speed:** this is the speed we are "carrying forward" if we decide to collapse (merge) the index at this point
- **previous_hop:** this is the previous location we will jump from to get to the current point
- **used:** how many of our K collapses did we use

_Explanation source: [original post](https://leetcode.com/problems/merge-operations-for-minimum-travel-time/solutions/6712475/)_

```python
class Solution3538_MergeOperationsForMinimumTravelTime_Approach1:
    def minTravelTime(self, l: int, n: int, k: int, position: List[int], time: List[int]) -> int:
        @cache
        def recourse(cidx, speed, extra_speed, previous_hop, used):
            if (cidx == n - 1):
                if used == 0:
                    return (l - previous_hop) * (speed)
                return 10**20

            if (used > 0):

                cost = (speed) * (position[cidx] - previous_hop)
                take = cost + recourse(cidx + 1, time[cidx] + extra_speed, 0, position[cidx], used)
                not_take = recourse(cidx + 1, speed, extra_speed + time[cidx], previous_hop, used - 1)


                return min(take, not_take)
            cost = (speed) * (position[cidx] - previous_hop)
            take = cost + recourse(cidx + 1, time[cidx] + extra_speed, 0, position[cidx], used)
            return take

        return recourse(1, time[0], 0, 0, k)
```

### 🐍 Python 2: 2D DP - Detailed Explanation - Python/Java/C++ — [`Solution3538_MergeOperationsForMinimumTravelTime_Approach2.py`](./Solution3538_MergeOperationsForMinimumTravelTime_Approach2.py)

#### 📝 Explanation

**Intuition**

The key idea is that each merge operation allows combining adjacent segments to potentially reduce the travel time. Since merging can change the cost structure between positions, we need a dynamic programming (DP) approach to explore all possible merges and transitions efficiently. By considering how many merges have been used and the current state of the road, we can find the minimum travel time after exactly k merges.

**Approach**

1. **Precompute** the prefix sum of time, called $pref\_t$, to quickly calculate the total time between two positions
2. **Define** a DP table $dp[i][m]$ where:
- $i$ is the current position index
- $m$ is the number of merges used so far
- $dp[i][m]$ is a dictionary mapping accumulated time per km to the minimum total travel time to reach position i using m merges
3. **Start** from position $1$:
- For each position $i$, number of merges $m$, and accumulated time $accum$, we try moving to every next position $j > i$
- The number of merges used to go from $i$ to $j$ is $j - i - 1$ (we merge the signs between $i$ and $j$).
If the total merges $m + (j - i - 1)$ do not exceed $k$, update the DP state for position $j$
4. **Finally**, among all DP states at position $n - 1$ with exactly $k$ merges, choose the minimum total travel time

**Complexity**

- **Time complexity**: $O(n^2 \times k)$
- **Space complexity**: $O(n^2 \times k)$

_Explanation source: [original post](https://leetcode.com/problems/merge-operations-for-minimum-travel-time/solutions/6712454/)_

```python
class Solution3538_MergeOperationsForMinimumTravelTime_Approach2:
    def minTravelTime(self, l: int, n: int, k: int, position: List[int], time: List[int]) -> int:
        pref_t = [0 for _ in range(n)]
        pref_t[0] = time[0]

        for i in range(1, n):
            pref_t[i] = pref_t[i - 1] + time[i]

        dp = [[dict() for _ in range(k + 1)] for _ in range(n)]
        dp[0][0][time[0]] = 0

        for i in range(n):
            for m in range(k + 1):
                for accum, time_t in list(dp[i][m].items()):
                    for j in range(i + 1, n):
                        rem = j - i - 1
                        if m + rem > k:
                            continue
                        seg_time = (position[j] - position[i]) * accum
                        new_time = time_t + seg_time
                        new_acc = pref_t[j] - pref_t[i]
                        rd = m + rem
                        curr = dp[j][rd].get(new_acc)
                        if curr is None or new_time < curr:
                            dp[j][rd][new_acc] = new_time

        res = float("inf")
        for time_t in dp[n - 1][k].values():
            res = min(res, time_t)
        return res
```

### 🐍 Python 3: Intuitive -  Top Down DP with Gain O(n*k) (Non AI Slop) — [`Solution3538_MergeOperationsForMinimumTravelTime_Approach3.py`](./Solution3538_MergeOperationsForMinimumTravelTime_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Think of merging an index i like skipping it but picking up gain.

If we are at an index i and we have gain, it means the previous element was skipped.

If the index we start gaining at is **j**, when we are done gaining at index **i** we need to know what the **speed** and **position** was right **before** we start gaining at **j**.

Think of it like passing this **cost** on to a future element. While we gain, we are accumulating speed but some element is going to have to pay for that old speed.

Hence when we are done gaining the **cost** is:

**old_speed * (position[i] - old_position)**

We have two choices at an element if we are not gaining.

1) Start gaining (if i > 0 and m > 0) m tracks the merges left
2) Don't gain

If we are gaining we also have two choices:
1) Keep gaining, increase our gain and pass on that old_position/old_speed to be paid for later
2) Stop gaining, pay the cost that we accumulated, and now our **old_speed** is the **gain** we accumulated, the old_position is now this current **index**

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n*k)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n*k)$$

_Explanation source: [original post](https://leetcode.com/problems/merge-operations-for-minimum-travel-time/solutions/7293697/)_

```python
from functools import cache
class Solution3538_MergeOperationsForMinimumTravelTime_Approach3:
    def minTravelTime(self, l: int, n: int, k: int, position: List[int], time: List[int]) -> int:
        if k >= n - 2:
            return time[0] * l

        @cache
        def dp(i, m, gain, old_speed, old_pos):
            if i == n:
                if m > 0: return inf
                else: return 0

            if gain != 0:
                gain += time[i]
                return min(
                    old_speed * (position[i] - old_pos) + dp(i+1, m-1, 0, gain, position[i]), # cash out
                    dp(i+1, m-1, gain, old_speed, old_pos) if m - 1 > 0 else inf # continue gain
                )
            else: 
                return min(
                    dp(i+1, m, time[i], old_speed, old_pos) if i > 0 and m > 0 else inf, # start gain (only if we can merge and not at i = 0)
                    old_speed * (position[i] - old_pos) + dp(i+1, m, 0, time[i], position[i]) # don't start gain
                )

        return dp(0, k, 0, time[0], position[0])
```
