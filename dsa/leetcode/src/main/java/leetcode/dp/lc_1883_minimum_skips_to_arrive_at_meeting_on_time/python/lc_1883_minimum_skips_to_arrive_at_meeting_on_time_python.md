[← Back to Dynamic Programming](../../README.md)

# 🧩 #1883 — Minimum Skips to Arrive at Meeting On Time (Python)

## 📖 Problem Statement

You are given an integer `hoursBefore`, the number of hours you have to travel to your meeting. To arrive at your meeting, you have to travel through `n` roads. The road lengths are given as an integer array `dist` of length `n`, where `dist[i]` describes the length of the `i^th` road in **kilometers**. In addition, you are given an integer `speed`, which is the speed (in **km/h**) you will travel at.

After you travel road `i`, you must rest and wait for the **next integer hour** before you can begin traveling on the next road. Note that you do not have to rest after traveling the last road because you are already at the meeting.

  * For example, if traveling a road takes `1.4` hours, you must wait until the `2` hour mark before traveling the next road. If traveling a road takes exactly `2` hours, you do not need to wait.



However, you are allowed to **skip** some rests to be able to arrive on time, meaning you do not need to wait for the next integer hour. Note that this means you may finish traveling future roads at different hour marks.

  * For example, suppose traveling the first road takes `1.4` hours and traveling the second road takes `0.6` hours. Skipping the rest after the first road will mean you finish traveling the second road right at the `2` hour mark, letting you start traveling the third road immediately.



Return _the**minimum number of skips required** to arrive at the meeting on time, or_ `-1` _if it is**impossible**_.

**Example 1:**
    
    
    **Input:** dist = [1,3,2], speed = 4, hoursBefore = 2
    **Output:** 1
    **Explanation:**
    Without skipping any rests, you will arrive in (1/4 + 3/4) + (3/4 + 1/4) + (2/4) = 2.5 hours.
    You can skip the first rest to arrive in ((1/4 + _0_) + (3/4 + 0)) + (2/4) = 1.5 hours.
    Note that the second rest is shortened because you finish traveling the second road at an integer hour due to skipping the first rest.
    

**Example 2:**
    
    
    **Input:** dist = [7,3,5,5], speed = 2, hoursBefore = 10
    **Output:** 2
    **Explanation:**
    Without skipping any rests, you will arrive in (7/2 + 1/2) + (3/2 + 1/2) + (5/2 + 1/2) + (5/2) = 11.5 hours.
    You can skip the first and third rest to arrive in ((7/2 + _0_) + (3/2 + 0)) + ((5/2 + _0_) + (5/2)) = 10 hours.
    

**Example 3:**
    
    
    **Input:** dist = [7,3,5,5], speed = 1, hoursBefore = 10
    **Output:** -1
    **Explanation:** It is impossible to arrive at the meeting on time even if you skip all the rests.
    

**Constraints:**

  * `n == dist.length`
  * `1 <= n <= 1000`
  * `1 <= dist[i] <= 10^5`
  * `1 <= speed <= 10^6`
  * `1 <= hoursBefore <= 10^7`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach1_test.py`](../../../../../../test/python/dp/lc_1883_minimum_skips_to_arrive_at_meeting_on_time/Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach1_test.py) · [`Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach2_test.py`](../../../../../../test/python/dp/lc_1883_minimum_skips_to_arrive_at_meeting_on_time/Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach2_test.py) · [`Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach3_test.py`](../../../../../../test/python/dp/lc_1883_minimum_skips_to_arrive_at_meeting_on_time/Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach3_test.py)

### 🐍 Python 1: Making the DP work on floating point numbers — [`Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach1.py`](./Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach1.py)

#### 📝 Explanation

**Approach**

This is a classic Dynamic Programming problem.

For each road, we need to decide whether the **previous rest stop is skipped or not**. That naturally leads to a DP state where we track:

* `i` = current road
* `k` = number of skips used so far

Let `DP(i, k)` be the minimum time needed to finish roads `0..i` while using exactly `k` skips.

For road `i`, there are only two possibilities:

**1. Use a skip**

If we skip the rest after the previous road, we can immediately start road `i`.

**2. Do not use a skip**

If we do not skip, we must wait until the next integer hour before starting road `i`.

Therefore:

The base case is:

since no roads have been traveled yet.

---

**Floating Point Precision**

A subtle issue is floating point error accumulation.

Since up to 1000 roads can be processed, values that should mathematically be integers may become slightly larger due to precision errors:

Applying `ceil()` directly would incorrectly produce:

instead of:

To avoid this, subtract a tiny epsilon before calling `ceil()`:

This safely corrects small floating-point inaccuracies while preserving the intended rounding behavior.

**Complexity Analysis**

* **Time Complexity:** `O(n²)`
* **Space Complexity:** `O(n²)`

_Explanation source: [original post](https://leetcode.com/problems/minimum-skips-to-arrive-at-meeting-on-time/solutions/8353523/)_

```python
class Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach1:
    def minSkips(self, dist: List[int], speed: int, hoursBefore: int) -> int:
        eps = 1e-9
        n = len(dist)

        @cache
        def DP(i, skips_used):
            if i < 0:
                return 0

            if skips_used < 0:
                return inf

            travel_time = dist[i] / speed

            use_skip = DP(i - 1, skips_used - 1)
            no_skip = ceil(DP(i - 1, skips_used) - eps)

            return min(use_skip, no_skip) + travel_time

        for skips_used in range(n + 1):
            if DP(n - 1, skips_used) <= hoursBefore + eps:
                return skips_used

        return -1
```

### 🐍 Python 2: Python (Simple DP) — [`Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach2.py`](./Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-skips-to-arrive-at-meeting-on-time/solutions/7526816/)_

```python
class Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach2:
    def minSkips(self, dist, speed, hoursBefore):
        n = len(dist)

        if sum(dist)/speed > hoursBefore:
            return -1 

        @lru_cache(None)
        def function(i,k):
            if i >= n:
                return 0 

            min_val = float("inf")

            if k-1 >= 0:
                min_val = min(min_val,dist[i] + function(i+1,k-1))

            min_val = min(min_val,ceil((function(i+1,k)+dist[i])/speed)*speed)

            return min_val


        for k in range(n+1):
            if function(0,k) <= hoursBefore*speed: return k
```

### 🐍 Python 3: Python3. using DP.  — [`Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach3.py`](./Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-skips-to-arrive-at-meeting-on-time/solutions/7239688/)_

```python
from heapq import heappush as push, heappop as pop
class Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach3:
    def minSkips(self, x: List[int], speed: int, hoursBefore: int) -> int:

        @lru_cache(None)
        def f(i, skips):
            if skips < 0: return inf 
            if i==0:
                return x[i]
            next_time = f(i-1,skips)
            return min(f(i-1,skips-1) + x[i], x[i] + next_time + (-next_time%speed))

        n = len(x)
        hoursBefore *= speed

        for skips in range(0, n+1):
            ans = f(n-1,skips)

            if ans <= hoursBefore:
                return skips

        return -1
```
