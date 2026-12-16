[← Back to Binary Search](../../README.md)

# 🧩 #2332 — The Latest Time to Catch a Bus (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `buses` of length `n`, where `buses[i]` represents the departure time of the `i^th` bus. You are also given a **0-indexed** integer array `passengers` of length `m`, where `passengers[j]` represents the arrival time of the `j^th` passenger. All bus departure times are unique. All passenger arrival times are unique.

You are given an integer `capacity`, which represents the **maximum** number of passengers that can get on each bus.

When a passenger arrives, they will wait in line for the next available bus. You can get on a bus that departs at `x` minutes if you arrive at `y` minutes where `y <= x`, and the bus is not full. Passengers with the **earliest** arrival times get on the bus first.

More formally when a bus arrives, either:

  * If `capacity` or fewer passengers are waiting for a bus, they will **all** get on the bus, or
  * The `capacity` passengers with the **earliest** arrival times will get on the bus.



Return _the latest time you may arrive at the bus station to catch a bus_. You **cannot** arrive at the same time as another passenger.

**Note:** The arrays `buses` and `passengers` are not necessarily sorted.

**Example 1:**
    
    
    **Input:** buses = [10,20], passengers = [2,17,18,19], capacity = 2
    **Output:** 16
    **Explanation:** Suppose you arrive at time 16.
    At time 10, the first bus departs with the 0^th passenger. 
    At time 20, the second bus departs with you and the 1^st passenger.
    Note that you may not arrive at the same time as another passenger, which is why you must arrive before the 1^st passenger to catch the bus.

**Example 2:**
    
    
    **Input:** buses = [20,30,10], passengers = [19,13,26,4,25,11,21], capacity = 2
    **Output:** 20
    **Explanation:** Suppose you arrive at time 20.
    At time 10, the first bus departs with the 3^rd passenger. 
    At time 20, the second bus departs with the 5^th and 1^st passengers.
    At time 30, the third bus departs with the 0^th passenger and you.
    Notice if you had arrived any later, then the 6^th passenger would have taken your seat on the third bus.

**Constraints:**

  * `n == buses.length`
  * `m == passengers.length`
  * `1 <= n, m, capacity <= 10^5`
  * `2 <= buses[i], passengers[i] <= 10^9`
  * Each element in `buses` is **unique**.
  * Each element in `passengers` is **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2332_TheLatestTimeToCatchABus_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2332_the_latest_time_to_catch_a_bus/Solution2332_TheLatestTimeToCatchABus_Approach1_test.py) · [`Solution2332_TheLatestTimeToCatchABus_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2332_the_latest_time_to_catch_a_bus/Solution2332_TheLatestTimeToCatchABus_Approach2_test.py)

### 🐍 Python 1: simple python code — [`Solution2332_TheLatestTimeToCatchABus_Approach1.py`](./Solution2332_TheLatestTimeToCatchABus_Approach1.py)

```python
class Solution2332_TheLatestTimeToCatchABus_Approach1:
    def latestTimeCatchTheBus(self, buses: List[int], passengers: List[int], capacity: int) -> int:
        buses.sort()
        passengers.sort()
        pass_index=0
        latest=0
        pass_set=set(passengers)
        for bus in buses:
            count=0
            while pass_index<len(passengers) and passengers[pass_index]<=bus and count<capacity:
                count+=1
                pass_index+=1

            if count<capacity:
                latest=bus
            else:
                latest=passengers[pass_index-1]-1
            while latest in pass_set:
                latest-=1

        return latest
```

### 🐍 Python 2: Easy to follow Solution!!! — [`Solution2332_TheLatestTimeToCatchABus_Approach2.py`](./Solution2332_TheLatestTimeToCatchABus_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We want to find the latest time a passenger can arrive such that they can still catch the last bus. A passenger can catch a bus if their arrival time is ≤ the bus's departure time, and the bus hasn't reached its capacity yet. The key insight is that if the last bus has capacity remaining, the passenger can arrive exactly at the bus's departure time. If the last bus is full, the passenger must arrive at the same time as the last passenger who caught it (or earlier). Finally, we ensure the answer is not already in the passengers' list (since we want a unique time).
**Approach**

<!-- Describe your approach to solving the problem. -->
* Sort inputs:

    * buses.sort() (buses in ascending order of departure time).

    * passengers.sort() (passengers in ascending order of arrival time).

* Assign passengers to buses:

    * Initialize ans = 0 (latest time to catch the bus).

    * Initialize i = 0 (pointer for passengers).

    * For each bus in buses:

        * Count how many passengers can catch this bus:

            * cnt = 0.

    * While i < len(passengers) and passengers[i] <= bus and cnt < capacity:

        * Increment i (move to next passenger).

        * Increment cnt (count this passenger).

    * Determine ans for this bus:

        * If cnt < capacity (bus has capacity remaining):

            * Passenger can arrive exactly at bus time → ans = bus.

    * Otherwise (cnt == capacity, bus is full):

* Passenger must arrive at the same time as the last passenger who caught it → ans = passengers[i-1].

* Ensure unique time:

* Create seen = set(passengers) (set of all passenger arrival times).

* While ans is in seen:

    * Decrement ans by 1 (find the next earliest unique time).

    * Return ans (latest time to catch the bus).

* This greedy approach processes buses in order and assigns passengers to the earliest possible bus, then determines the latest time for the last bus.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
* $O(nlogn+mlogm)$, where n=len(buses) and m=len(passengers).
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
* O(m).

_Explanation source: [original post](https://leetcode.com/problems/the-latest-time-to-catch-a-bus/solutions/8370387/)_

```python
class Solution2332_TheLatestTimeToCatchABus_Approach2:
    def latestTimeCatchTheBus(self, buses: List[int], passengers: List[int], capacity: int) -> int:
        buses.sort()
        passengers.sort()
        ans = 0
        i = 0
        for bus in buses:

            cnt = 0
            while i < len(passengers) and passengers[i] <= bus and cnt < capacity:
                i += 1
                cnt += 1

            if cnt < capacity:
                ans = bus
            else:
                ans = passengers[i-1]

        seen = set(passengers)
        while ans in seen:
            ans -= 1

        return ans
```
