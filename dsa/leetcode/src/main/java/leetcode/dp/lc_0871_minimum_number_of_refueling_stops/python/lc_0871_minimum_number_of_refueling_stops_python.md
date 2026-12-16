[← Back to Dynamic Programming](../../README.md)

# 🧩 #871 — Minimum Number of Refueling Stops (Python)

## 📖 Problem Statement

A car travels from a starting position to a destination which is `target` miles east of the starting position.

There are gas stations along the way. The gas stations are represented as an array `stations` where `stations[i] = [position_i, fuel_i]` indicates that the `i^th` gas station is `position_i` miles east of the starting position and has `fuel_i` liters of gas.

The car starts with an infinite tank of gas, which initially has `startFuel` liters of fuel in it. It uses one liter of gas per one mile that it drives. When the car reaches a gas station, it may stop and refuel, transferring all the gas from the station into the car.

Return _the minimum number of refueling stops the car must make in order to reach its destination_. If it cannot reach the destination, return `-1`.

Note that if the car reaches a gas station with `0` fuel left, the car can still refuel there. If the car reaches the destination with `0` fuel left, it is still considered to have arrived.

**Example 1:**
    
    
    **Input:** target = 1, startFuel = 1, stations = []
    **Output:** 0
    **Explanation:** We can reach the target without refueling.
    

**Example 2:**
    
    
    **Input:** target = 100, startFuel = 1, stations = [[10,100]]
    **Output:** -1
    **Explanation:** We can not reach the target (or even the first gas station).
    

**Example 3:**
    
    
    **Input:** target = 100, startFuel = 10, stations = [[10,60],[20,30],[30,30],[60,40]]
    **Output:** 2
    **Explanation:** We start with 10 liters of fuel.
    We drive to position 10, expending 10 liters of fuel.  We refuel from 0 liters to 60 liters of gas.
    Then, we drive from position 10 to position 60 (expending 50 liters of fuel),
    and refuel from 10 liters to 50 liters of gas.  We then drive to and reach the target.
    We made 2 refueling stops along the way, so we return 2.
    

**Constraints:**

  * `1 <= target, startFuel <= 10^9`
  * `0 <= stations.length <= 500`
  * `1 <= position_i < position_i+1 < target`
  * `1 <= fuel_i < 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0871_MinimumNumberOfRefuelingStops_Approach1_test.py`](../../../../../../test/python/dp/lc_0871_minimum_number_of_refueling_stops/Solution0871_MinimumNumberOfRefuelingStops_Approach1_test.py) · [`Solution0871_MinimumNumberOfRefuelingStops_Approach2_test.py`](../../../../../../test/python/dp/lc_0871_minimum_number_of_refueling_stops/Solution0871_MinimumNumberOfRefuelingStops_Approach2_test.py) · [`Solution0871_MinimumNumberOfRefuelingStops_Approach3_test.py`](../../../../../../test/python/dp/lc_0871_minimum_number_of_refueling_stops/Solution0871_MinimumNumberOfRefuelingStops_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0871_MinimumNumberOfRefuelingStops_Approach1.py`](./Solution0871_MinimumNumberOfRefuelingStops_Approach1.py)

```python
class Solution0871_MinimumNumberOfRefuelingStops_Approach1(object):
    def minRefuelStops(self, target, startFuel, stations):
        dp = [startFuel] + [0] * len(stations)
        for i, (location, capacity) in enumerate(stations):
            for t in xrange(i, -1, -1):
                if dp[t] >= location:
                    dp[t+1] = max(dp[t+1], dp[t] + capacity)

        for i, d in enumerate(dp):
            if d >= target: return i
        return -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0871_MinimumNumberOfRefuelingStops_Approach2.py`](./Solution0871_MinimumNumberOfRefuelingStops_Approach2.py)

```python
class Solution0871_MinimumNumberOfRefuelingStops_Approach2(object):
    def minRefuelStops(self, target, tank, stations):
        pq = []  # A maxheap is simulated using negative values
        stations.append((target, float('inf')))

        ans = prev = 0
        for location, capacity in stations:
            tank -= location - prev
            while pq and tank < 0:  # must refuel in past
                tank += -heapq.heappop(pq)
                ans += 1
            if tank < 0: return -1
            heapq.heappush(pq, -capacity)
            prev = location

        return ans
```

### 🐍 Python 3: Simple Solution with Diagrams in Video - JavaScript, C++, Java, Python — [`Solution0871_MinimumNumberOfRefuelingStops_Approach3.py`](./Solution0871_MinimumNumberOfRefuelingStops_Approach3.py)

```python
class Solution0871_MinimumNumberOfRefuelingStops_Approach3:
    def minRefuelStops(
        self, target: int, startFuel: int, stations: List[List[int]]
    ) -> int:
        # If starting fuel is already greater or equal to target, no need to 
        # refuel
        if startFuel >= target:
            return 0

        # Create a max heap to store the fuel capacities of stations
        max_heap = []
        i, n = 0, len(stations)
        stops = 0
        max_distance = startFuel

        # Loop until the car reaches the target or is out of fuel
        while max_distance < target:
            # Add fuel to the heap for stations within the current range
            while i < n and stations[i][0] <= max_distance:
                heapq.heappush(max_heap, -stations[i][1])
                i += 1

            # If there are no more stations in range and we can't reach the 
            # target, return -1
            if not max_heap:
                return -1

            # Refuel with the largest amount available and increment stops
            max_distance += -heapq.heappop(max_heap)
            stops += 1

        # Return the number of stops taken
        return stops
```
