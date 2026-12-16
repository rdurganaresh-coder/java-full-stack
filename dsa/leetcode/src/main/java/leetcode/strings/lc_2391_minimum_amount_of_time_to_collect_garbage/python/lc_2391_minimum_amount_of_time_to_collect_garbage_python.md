[← Back to Strings](../../README.md)

# 🧩 #2391 — Minimum Amount of Time to Collect Garbage (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of strings `garbage` where `garbage[i]` represents the assortment of garbage at the `i^th` house. `garbage[i]` consists only of the characters `'M'`, `'P'` and `'G'` representing one unit of metal, paper and glass garbage respectively. Picking up **one** unit of any type of garbage takes `1` minute.

You are also given a **0-indexed** integer array `travel` where `travel[i]` is the number of minutes needed to go from house `i` to house `i + 1`.

There are three garbage trucks in the city, each responsible for picking up one type of garbage. Each garbage truck starts at house `0` and must visit each house **in order** ; however, they do **not** need to visit every house.

Only **one** garbage truck may be used at any given moment. While one truck is driving or picking up garbage, the other two trucks **cannot** do anything.

Return _the**minimum** number of minutes needed to pick up all the garbage._

**Example 1:**
    
    
    **Input:** garbage = ["G","P","GP","GG"], travel = [2,4,3]
    **Output:** 21
    **Explanation:**
    The paper garbage truck:
    1. Travels from house 0 to house 1
    2. Collects the paper garbage at house 1
    3. Travels from house 1 to house 2
    4. Collects the paper garbage at house 2
    Altogether, it takes 8 minutes to pick up all the paper garbage.
    The glass garbage truck:
    1. Collects the glass garbage at house 0
    2. Travels from house 0 to house 1
    3. Travels from house 1 to house 2
    4. Collects the glass garbage at house 2
    5. Travels from house 2 to house 3
    6. Collects the glass garbage at house 3
    Altogether, it takes 13 minutes to pick up all the glass garbage.
    Since there is no metal garbage, we do not need to consider the metal garbage truck.
    Therefore, it takes a total of 8 + 13 = 21 minutes to collect all the garbage.
    

**Example 2:**
    
    
    **Input:** garbage = ["MMM","PGM","GP"], travel = [3,10]
    **Output:** 37
    **Explanation:**
    The metal garbage truck takes 7 minutes to pick up all the metal garbage.
    The paper garbage truck takes 15 minutes to pick up all the paper garbage.
    The glass garbage truck takes 15 minutes to pick up all the glass garbage.
    It takes a total of 7 + 15 + 15 = 37 minutes to collect all the garbage.
    

**Constraints:**

  * `2 <= garbage.length <= 10^5`
  * `garbage[i]` consists of only the letters `'M'`, `'P'`, and `'G'`.
  * `1 <= garbage[i].length <= 10`
  * `travel.length == garbage.length - 1`
  * `1 <= travel[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1_test.py`](../../../../../../test/python/strings/lc_2391_minimum_amount_of_time_to_collect_garbage/Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1_test.py) · [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2_test.py`](../../../../../../test/python/strings/lc_2391_minimum_amount_of_time_to_collect_garbage/Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2_test.py) · [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach3_test.py`](../../../../../../test/python/strings/lc_2391_minimum_amount_of_time_to_collect_garbage/Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1.py`](./Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1.py)

```python
class Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1:
    def garbageCollection(self, garbage: List[str], travel: List[int]) -> int:
        # List to store the prefix sum in travel.
        prefix_sum = [0] * (len(travel) + 1)
        prefix_sum[1] = travel[0]
        for i in range(1, len(travel)):
            prefix_sum[i + 1] = prefix_sum[i] + travel[i]

        # Dictionary to store garbage type to the last house index.
        garbage_last_pos = {}

        # Dictionary to store the total count of each type of garbage in all houses.
        garbage_count = {}
        for i in range(len(garbage)):
            for c in garbage[i]:
                garbage_last_pos[c] = i
                garbage_count[c] = garbage_count.get(c, 0) + 1

        garbage_types = "MPG"
        ans = 0
        for c in garbage_types:
            # Add only if there is at least one unit of this garbage.
            if c in garbage_count:
                ans += prefix_sum[garbage_last_pos[c]] + garbage_count[c]

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2.py`](./Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2.py)

```python
class Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2:
    def garbageCollection(self, garbage, travel):
        # Store the prefix sum in travel itself.
        for i in range(1, len(travel)):
            travel[i] = travel[i - 1] + travel[i]

        # Dictionary to store garbage type to the last house index.
        garbageLastPos = {}
        ans = 0
        for i in range(len(garbage)):
            for c in garbage[i]:
                garbageLastPos[c] = i
            ans += len(garbage[i])

        garbageTypes = "MPG"
        for c in garbageTypes:
            # No travel time is required if the last house is at index 0.
            ans += (
                0
                if garbageLastPos.get(c, 0) == 0
                else travel[garbageLastPos.get(c) - 1]
            )

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach3.py`](./Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach3.py)

```python
class Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach3:
    def garbageCollection(self, garbage, travel):
        M, P, G = False, False, False
        ans = len(garbage[0])

        for i in range(len(garbage) - 1, 0, -1):
            M |= "M" in garbage[i]
            P |= "P" in garbage[i]
            G |= "G" in garbage[i]
            ans += travel[i - 1] * (int(M) + int(P) + int(G)) + len(garbage[i])

        return ans
```
