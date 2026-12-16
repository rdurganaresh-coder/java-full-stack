[← Back to Stacks & Queues](../../README.md)

# 🧩 #2528 — Maximize the Minimum Powered City (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `stations` of length `n`, where `stations[i]` represents the number of power stations in the `i^th` city.

Each power station can provide power to every city in a fixed **range**. In other words, if the range is denoted by `r`, then a power station at city `i` can provide power to all cities `j` such that `|i - j| <= r` and `0 <= i, j <= n - 1`.

  * Note that `|x|` denotes **absolute** value. For example, `|7 - 5| = 2` and `|3 - 10| = 7`.



The **power** of a city is the total number of power stations it is being provided power from.

The government has sanctioned building `k` more power stations, each of which can be built in any city, and have the same range as the pre-existing ones.

Given the two integers `r` and `k`, return _the**maximum possible minimum power** of a city, if the additional power stations are built optimally._

**Note** that you can build the `k` power stations in multiple cities.

**Example 1:**
    
    
    **Input:** stations = [1,2,4,5,0], r = 1, k = 2
    **Output:** 5
    **Explanation:** 
    One of the optimal ways is to install both the power stations at city 1. 
    So stations will become [1,4,4,5,0].
    - City 0 is provided by 1 + 4 = 5 power stations.
    - City 1 is provided by 1 + 4 + 4 = 9 power stations.
    - City 2 is provided by 4 + 4 + 5 = 13 power stations.
    - City 3 is provided by 5 + 4 = 9 power stations.
    - City 4 is provided by 5 + 0 = 5 power stations.
    So the minimum power of a city is 5.
    Since it is not possible to obtain a larger power, we return 5.
    

**Example 2:**
    
    
    **Input:** stations = [4,4,4,4], r = 0, k = 3
    **Output:** 4
    **Explanation:** 
    It can be proved that we cannot make the minimum power of a city greater than 4.
    

**Constraints:**

  * `n == stations.length`
  * `1 <= n <= 10^5`
  * `0 <= stations[i] <= 10^5`
  * `0 <= r <= n - 1`
  * `0 <= k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2528_MaximizeTheMinimumPoweredCity_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2528_maximize_the_minimum_powered_city/Solution2528_MaximizeTheMinimumPoweredCity_Approach1_test.py) · [`Solution2528_MaximizeTheMinimumPoweredCity_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2528_maximize_the_minimum_powered_city/Solution2528_MaximizeTheMinimumPoweredCity_Approach2_test.py) · [`Solution2528_MaximizeTheMinimumPoweredCity_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_2528_maximize_the_minimum_powered_city/Solution2528_MaximizeTheMinimumPoweredCity_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2528_MaximizeTheMinimumPoweredCity_Approach1.py`](./Solution2528_MaximizeTheMinimumPoweredCity_Approach1.py)

```python
class Solution2528_MaximizeTheMinimumPoweredCity_Approach1:
    def maxPower(self, stations: List[int], r: int, k: int) -> int:
        n = len(stations)
        cnt = [0] * (n + 1)

        for i in range(n):
            left = max(0, i - r)
            right = min(n, i + r + 1)
            cnt[left] += stations[i]
            cnt[right] -= stations[i]

        def check(val: int) -> bool:
            diff = cnt.copy()
            total = 0
            remaining = k

            for i in range(n):
                total += diff[i]
                if total < val:
                    add = val - total
                    if remaining < add:
                        return False
                    remaining -= add
                    end = min(n, i + 2 * r + 1)
                    diff[end] -= add
                    total += add
            return True

        lo, hi = min(stations), sum(stations) + k
        res = 0
        while lo <= hi:
            mid = (lo + hi) // 2
            if check(mid):
                res = mid
                lo = mid + 1
            else:
                hi = mid - 1
        return res
```

### 🐍 Python 2: ||💯ALL LANGUAGE SOLUTIONS💯||⚡️0MS⚡️||🚀BEAT 100%🚀||💯ALL IN ONE💯|| — [`Solution2528_MaximizeTheMinimumPoweredCity_Approach2.py`](./Solution2528_MaximizeTheMinimumPoweredCity_Approach2.py)

```python
class Solution2528_MaximizeTheMinimumPoweredCity_Approach2(object):
    def maxPower(self, stations, r, k):
        """
        :type stations: List[int]
        :type r: int
        :type k: int
        :rtype: int
        """
        prefix = [0]
        size = len(stations)
        for i in stations:
            prefix.append(prefix[-1] + i)
        for i in range(size):
            stations[i] = prefix[min(i+r+1, size)] - prefix[max(0, i-r)]

        def check(min_power):
            diff = [0] * size
            cur_diff = 0
            cnt_station = 0
            for i, power in enumerate(stations):
                cur_diff += diff[i]
                power_diff = min_power - power - cur_diff

                if power_diff > 0: 
                    cnt_station += power_diff
                    if cnt_station > k:
                        return False
                    cur_diff += power_diff
                    if i + 2 * r + 1 < size: diff[i + 2 * r + 1] -= power_diff

            return True
        left = min(stations)
        right = left + k
        while left <= right:
            mid = left + (right - left) // 2
            if check(mid): left = mid + 1
            else: right = mid - 1

        return right
```

### 🐍 Python 3: Binary Search + Difference Array | [Python / C++] — [`Solution2528_MaximizeTheMinimumPoweredCity_Approach3.py`](./Solution2528_MaximizeTheMinimumPoweredCity_Approach3.py)

#### 📝 Explanation

**Problem Recap**

You’re given:

* An integer array `stations` of length `n`,
  where `stations[i]` = number of power stations in city `i`.
* Each station has a **range `r`**, meaning a station in city `i` powers every city `j` where `|i - j| <= r`.
* You can build **up to `k` new stations**, anywhere you want.

Your goal is to find the **maximum possible minimum power** across all cities after placing these new stations optimally.

**Example**

**Input:**

`stations = [1, 2, 4, 5, 0]
r = 1
k = 2`

**Output:**

`
5
`

**Explanation:**

If we build both new stations in city `1`:

* Final stations = `[1, 4, 4, 5, 0]`
* Power of each city (sum of stations within range 1):

  | City | Powered by | Power |
  | ---- | ---------- | ----- |
  | 0    | [1, 4]     | 5     |
  | 1    | [1, 4, 4]  | 9     |
  | 2    | [4, 4, 5]  | 13    |
  | 3    | [4, 5]     | 9     |
  | 4    | [5, 0]     | 5     |

So the **minimum power** = 5,
and it’s not possible to make it higher.

**Naive Approach (Conceptual Brute Force)**

Let’s imagine the straightforward way:

1. For every possible placement of the `k` new stations (can be in any of the `n` cities).
2. Compute the total power for each city:

   * Each station affects all cities within `r` distance.
3. Find the minimum power across all cities.
4. Return the **maximum** among all such placements.

**Why It Fails**

Even for moderate sizes:

* `n = 10⁵`, `k = 10⁹`
* The combinations = astronomically huge (`n^k` possibilities).

That’s **impossible** to simulate, and recomputing power from scratch each time makes it **O(n²)** even for small `n`.

We need something smarter reasoning mathematically rather than trying every placement.

---
**Optimized Approach**

> ### **Binary Search on the Answer + Greedy Range Updates (Difference Array)**

**Intuition**

We don’t care *where* to place stations directly.
We only care about **what’s the highest possible minimum power** we can achieve.

So, we **binary search** that value.

For a given guess `X` (target minimum power):

* Can we make every city have at least power `X` by adding ≤ `k` new stations?

If yes → try a higher `X`.
If no → lower `X`.

This “can we achieve X?” is checked greedily, using **prefix sums** and a **difference array** to handle range updates efficiently.

**Feasibility Check Logic**

1. Compute the initial power of every city using the existing stations.
2. Move left → right:

   * If a city’s current power < `X`, we must **add more**.
   * Add enough stations (at the farthest possible city within range) to reach `X`.
   * Update the effect using a difference array.
3. Track how many new stations were added (`cnt`).
4. If `cnt > k` → impossible.

**Algorithm Steps**

1. Precompute the total power each city currently has (difference array + prefix sum).
2. Use binary search to guess `X` (minimum possible power).
3. For each `X`, greedily check feasibility.
4. Return the largest `X` that works.

---

**Dry Run (Example 1)**

Input:
`stations = [1, 2, 4, 5, 0], r = 1, k = 2`

1. Initial power = `[3, 7, 11, 9, 5]`
2. Binary search tries:

   * `mid = 8` → needs more than 2 new stations → not possible
   * `mid = 5` → achievable within 2 → works
3. Answer = **5**

**Complexity Analysis**

| Step                            | Time                    | Space |
| ------------------------------- | ----------------------- | ----- |
| Building diff array             | O(n)                    | O(n)  |
| Each feasibility check          | O(n)                    | O(n)  |
| Binary search (≈ log(maxPower)) | O(log(sum(stations)+k)) | —     |

 **Overall:**
 > ## `O(n log M)`

where `M` ≈ `sum(stations) + k`

Handles up to `n = 10⁵` easily.

**Takeaways**

* Binary search on the answer shines when:

  * You can check “is this possible?” in O(n)
* The **difference array trick** makes range updates instant.
* Greedy placement of new stations (left to right) ensures optimal use of additions.
* This is a perfect blend of **math reasoning** + **implementation precision**.
---

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-minimum-powered-city/solutions/7331648/)_

```python
class Solution2528_MaximizeTheMinimumPoweredCity_Approach3:
    def maxPower(self, stations, r, k):
        n = len(stations)
        df = [0] * (n + 5)

        # Build initial power difference array
        for i, j in enumerate(stations):
            df[max(0, i - r)] += j
            df[min(n - 1, i + r) + 1] -= j

        # Minimum current power; large upper bound for binary search
        lo, hi = min(accumulate(df[:n])), 2 * 10**10

        def check(mid):
            diff = df[:]
            cur, cnt = 0, 0
            for i in range(n):
                cur += diff[i]
                if cur < mid:
                    need = mid - cur
                    cnt += need
                    if cnt > k:
                        return False
                    cur = mid
                    # Reduce effect after range ends
                    diff[min(n - 1, i + 2 * r) + 1] -= need
            return True

        # Binary search for max feasible min power
        while lo < hi:
            mid = (lo + hi + 1) >> 1
            if check(mid):
                lo = mid
            else:
                hi = mid - 1

        return lo
```
