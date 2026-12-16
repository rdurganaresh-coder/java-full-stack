[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1094 — Car Pooling (Python)

## 📖 Problem Statement

There is a car with `capacity` empty seats. The vehicle only drives east (i.e., it cannot turn around and drive west).

You are given the integer `capacity` and an array `trips` where `trips[i] = [numPassengers_i, from_i, to_i]` indicates that the `i^th` trip has `numPassengers_i` passengers and the locations to pick them up and drop them off are `from_i` and `to_i` respectively. The locations are given as the number of kilometers due east from the car's initial location.

Passengers are dropped off before new passengers are picked up at the same location. At every point along the route, the total number of passengers in the car must not exceed `capacity`.

Return `true` if it is possible to pick up and drop off all passengers for all the given trips, or `false` otherwise.

**Example 1:**
    
    
    **Input:** trips = [[2,1,5],[3,3,7]], capacity = 4
    **Output:** false
    **Explanation:**
    At kilometer 1, 2 passengers are picked up, so the car holds 2.
    At kilometer 3, 3 more are picked up, so the car holds 5.
    Since 5 > capacity = 4, the trips cannot all be completed.
    

**Example 2:**
    
    
    **Input:** trips = [[2,1,5],[3,3,7]], capacity = 5
    **Output:** true
    **Explanation:**
    At kilometer 1, the car holds 2 passengers.
    At kilometer 3, the car holds 5 passengers.
    At kilometer 5, the first 2 are dropped off, so the car holds 3.
    At kilometer 7, the last 3 are dropped off, so the car holds 0.
    The maximum occupancy is 5, which never exceeds capacity = 5.
    

**Constraints:**

  * `1 <= trips.length <= 1000`
  * `trips[i].length == 3`
  * `1 <= numPassengers_i <= 100`
  * `0 <= from_i < to_i <= 1000`
  * `1 <= capacity <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1094_CarPooling_test.py`](../../../../../../test/python/heaps/lc_1094_car_pooling/Solution1094_CarPooling_test.py)

### 🐍 Python 1: 🎯 The MAANG Interview Approach: Prefix Sum | Sorting & Simulation — [`Solution1094_CarPooling.py`](./Solution1094_CarPooling.py)

#### 📝 Explanation

**🧠 Intuition**

Strip away the "car" flavor text and this is a scheduling problem. You have a set of intervals, each carrying a weight (passenger count), and you need to know if the sum of active weights at any point on the number line ever exceeds a threshold.

The moment you see "does the load ever cross a limit while things start and stop at different times," think interval scheduling with a running counter. The question is just how cheaply you can track that counter as trips begin and end.

---

**🐢 Brute Force Approach**

The most direct idea: simulate every kilometer of the route directly. Since `to` is bounded at 1000, create an array `road[1001]` initialized to zero. For every trip, walk from `from` to `to` and add `numPassengers` at every single position along the way. Then scan the array once and check if any position exceeds `capacity`.

This works, but it's clearly wasteful: for every trip, you're re-touching every single kilometer it covers, not just the two points where its passenger count actually changes. In the worst case, that's O(n * 1000), a single trip could span the entire range and you'd redundantly update the same array a thousand times. That's the first thing an interviewer will flag: "you're doing repeated work over a range that doesn't need to be touched point by point."

---

**🚀 General Approach (Sorting & Min Heap)**

Okay, so instead of touching every point a trip covers, what if I only cared about the two moments things change: when a trip picks up passengers and when it drops them off? Every trip is really just two events, a pickup event at `from` and a dropoff event at `to`. If I process events in time order, I don't need an array indexed by location at all, I just need to know, at each pickup, which of my currently active trips have already ended.

So what if I sort trips by their start point? Then I walk through them one at a time, and before adding a new trip's passengers, I first remove any previously active trip whose `to` is less than or equal to my current trip's `from`.

The only remaining question is how I efficiently find "which active trips have already ended." If I just loop over all active trips every time, that's back to O(n^2) in the worst case. What I actually want is the trip among my active set with the smallest `to`, since that's the one most likely to have ended. That's a textbook min heap use case: push each trip's end time when it starts, and pop from the heap whenever the smallest end time is less than or equal to the current trip's start.

That's the whole idea. Sort by start, sweep left to right, use a min heap keyed by end time to know when to release capacity.

**📋 Algorithm**

1. Sort `trips` by starting point. If two trips start at the same location, break ties by putting the trip with the larger end point first. This ordering detail matters less for correctness here since the heap handles overlap comparisons anyway, but it keeps the sweep deterministic.
2. Maintain a running passenger count `curr`.
3. Maintain a min heap of `(end, numPassengers)` pairs, ordered by `end`.
4. For each trip in sorted order:
   - While the heap is not empty and the smallest `end` in the heap is less than or equal to the current trip's `from`, pop it and subtract its passenger count from `curr`. Those passengers have already gotten off before this trip begins.
   - Add the current trip's passengers to `curr`.
   - If `curr` exceeds `capacity`, return false immediately.
   - Push the current trip's `(to, numPassengers)` onto the heap.
5. If no trip ever pushes `curr` past `capacity`, return true.

The key invariant: at any point during the sweep, `curr` represents exactly the number of passengers on board right after picking up the current trip's passengers, having already dropped off everyone whose trip ended at or before this pickup point.

---

**⏱️ Complexity (Min Heap)**

- Time complexity:
$$O(n \log n)$$
Sorting costs O(n log n), and each trip is pushed and popped from the heap at most once, contributing another O(n log n).

- Space complexity:
$$O(n)$$
For the heap, which in the worst case holds every trip simultaneously.

This is a solid, general-purpose answer, and it works regardless of how large or unbounded the coordinate range is. But it doesn't come for free, sorting and heap operations both carry real constant-factor cost, and O(n log n) is worse than linear.

---

**🔁 Now let's optimize this further**

At this point, it's worth pausing and asking the interviewer a clarifying question: "are the pickup/dropoff locations bounded, or could they be arbitrarily large?" If they confirm what the actual constraints say, that `to <= 1000`, that's a huge hint. A small, fixed coordinate range means I don't need to sort events at all, I can use their positions directly as array indices and get the ordering for free.

This is where we can trade the O(n log n) sort-and-heap machinery for a much cheaper **prefix sum (difference array)** trick: instead of tracking passenger count directly, track the *change* in passenger count at each position, `+numPassengers` at `from`, `-numPassengers` at `to`, and recover the actual running count with a single accumulating pass. No sorting, no heap, just two array writes per trip and one linear scan at the end.

**🧮 Prefix Sum (Difference Array) Approach**

Since `diff` is indexed directly by position, walking it from index 0 to 1000 automatically visits events in ascending order, exactly what sorting was doing manually in the heap approach, except here it's free, baked into array indexing itself. That's the optimization: we're replacing O(n log n) sorting with O(1) direct indexing, at the cost of only working when the coordinate range is small enough to allocate.

---

**⏱️ Complexity (Prefix Sum)**

- Time complexity:
$$O(n + 1000)$$
Linear in the number of trips, plus a fixed pass over the bounded coordinate range.

- Space complexity:
$$O(1000)$$
A fixed-size array, independent of `n`.

This is strictly faster than the min heap approach for this problem's actual constraints, at the cost of only working because the range is small and known ahead of time. If a follow-up ever removes that bound, you fall back to the min heap version above.

---
**⭐ Found this helpful? Don't forget to upvote!**

---

**💻 Code**

**Min Heap Approach**

**Prefix Sum (Difference Array) Approach**

---

_Explanation source: [original post](https://leetcode.com/problems/car-pooling/solutions/8380971/)_

```python
import heapq

class Solution1094_CarPooling:
    def carPooling(self, trips: List[List[int]], capacity: int) -> bool:
        trips.sort(key=lambda t: (t[1], -t[2]))

        curr = 0
        heap = []

        for numPassengers, start, end in trips:
            while heap and heap[0][0] <= start:
                endTime, count = heapq.heappop(heap)
                curr -= count

            curr += numPassengers
            if curr > capacity:
                return False
            heapq.heappush(heap, (end, numPassengers))

        return True
```
