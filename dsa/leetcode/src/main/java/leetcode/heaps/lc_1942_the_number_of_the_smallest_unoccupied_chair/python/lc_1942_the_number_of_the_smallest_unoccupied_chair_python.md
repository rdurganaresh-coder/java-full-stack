[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1942 — The Number of the Smallest Unoccupied Chair (Python)

## 📖 Problem Statement

There is a party where `n` friends numbered from `0` to `n - 1` are attending. There is an **infinite** number of chairs in this party that are numbered from `0` to `infinity`. When a friend arrives at the party, they sit on the unoccupied chair with the **smallest number**.

  * For example, if chairs `0`, `1`, and `5` are occupied when a friend comes, they will sit on chair number `2`.



When a friend leaves the party, their chair becomes unoccupied at the moment they leave. If another friend arrives at that same moment, they can sit in that chair.

You are given a **0-indexed** 2D integer array `times` where `times[i] = [arrival_i, leaving_i]`, indicating the arrival and leaving times of the `i^th` friend respectively, and an integer `targetFriend`. All arrival times are **distinct**.

Return _the**chair number** that the friend numbered _`targetFriend` _will sit on_.

**Example 1:**
    
    
    **Input:** times = [[1,4],[2,3],[4,6]], targetFriend = 1
    **Output:** 1
    **Explanation:** 
    - Friend 0 arrives at time 1 and sits on chair 0.
    - Friend 1 arrives at time 2 and sits on chair 1.
    - Friend 1 leaves at time 3 and chair 1 becomes empty.
    - Friend 0 leaves at time 4 and chair 0 becomes empty.
    - Friend 2 arrives at time 4 and sits on chair 0.
    Since friend 1 sat on chair 1, we return 1.
    

**Example 2:**
    
    
    **Input:** times = [[3,10],[1,5],[2,6]], targetFriend = 0
    **Output:** 2
    **Explanation:** 
    - Friend 1 arrives at time 1 and sits on chair 0.
    - Friend 2 arrives at time 2 and sits on chair 1.
    - Friend 0 arrives at time 3 and sits on chair 2.
    - Friend 1 leaves at time 5 and chair 0 becomes empty.
    - Friend 2 leaves at time 6 and chair 1 becomes empty.
    - Friend 0 leaves at time 10 and chair 2 becomes empty.
    Since friend 0 sat on chair 2, we return 2.
    

**Constraints:**

  * `n == times.length`
  * `2 <= n <= 10^4`
  * `times[i].length == 2`
  * `1 <= arrival_i < leaving_i <= 10^5`
  * `0 <= targetFriend <= n - 1`
  * Each `arrival_i` time is **distinct**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1_test.py`](../../../../../../test/python/heaps/lc_1942_the_number_of_the_smallest_unoccupied_chair/Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1_test.py) · [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2_test.py`](../../../../../../test/python/heaps/lc_1942_the_number_of_the_smallest_unoccupied_chair/Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2_test.py) · [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach3_test.py`](../../../../../../test/python/heaps/lc_1942_the_number_of_the_smallest_unoccupied_chair/Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1.py`](./Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1.py)

```python
class Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1:
    def smallestChair(self, times: List[List[int]], targetFriend: int) -> int:
        target_time = times[targetFriend]
        times.sort()

        n = len(times)
        chair_time = [0] * n

        for time in times:
            for i in range(n):
                if chair_time[i] <= time[0]:
                    chair_time[i] = time[1]
                    if time == target_time:
                        return i
                    break
        return 0
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2.py`](./Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2.py)

```python
class Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2:
    def smallestChair(self, times, targetFriend):
        events = []  # to store both arrival and leave events

        # populate events with arrival and leave times
        for i in range(len(times)):
            events.append([times[i][0], i])  # Arrival
            events.append([times[i][1], ~i])  # Leave

        events.sort()  # Sort events by time

        available_chairs = list(
            range(len(times))
        )  # Tracking chairs that are free

        occupied_chairs = []  # When each chair will be free

        for event in events:
            time, friend = event

            # free up chairs if friends leave
            while occupied_chairs and occupied_chairs[0][0] <= time:
                _, chair = heapq.heappop(
                    occupied_chairs
                )  # Pop chair that becomes empty
                heapq.heappush(available_chairs, chair)  # available chairs

            # If friend arrives
            if friend >= 0:
                chair = heapq.heappop(available_chairs)
                if friend == targetFriend:
                    return chair
                heapq.heappush(
                    occupied_chairs, [times[friend][1], chair]
                )  # chair will be occupied till this time

        return -1  # should not come to this point
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach3.py`](./Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach3.py)

```python
class Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach3:
    def smallestChair(self, times: List[List[int]], targetFriend: int) -> int:
        target_arrival = times[targetFriend][0]
        times = sorted(
            [
                (arrival, leave, index)
                for index, (arrival, leave) in enumerate(times)
            ]
        )

        next_chair = 0
        available_chairs = []
        leaving_queue = []

        for time in times:
            arrival, leave, index = time

            # Free up chairs based on current time
            while leaving_queue and leaving_queue[0][0] <= arrival:
                _, chair = heapq.heappop(leaving_queue)
                heapq.heappush(available_chairs, chair)

            if available_chairs:
                current_chair = heapq.heappop(available_chairs)
            else:
                current_chair = next_chair
                next_chair += 1

            # Push current leave time and chair
            heapq.heappush(leaving_queue, (leave, current_chair))

            # Check if it's the target friend
            if index == targetFriend:
                return current_chair

        return 0
```
