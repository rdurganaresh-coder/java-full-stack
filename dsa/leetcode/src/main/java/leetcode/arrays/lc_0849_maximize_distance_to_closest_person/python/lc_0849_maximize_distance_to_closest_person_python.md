[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #849 — Maximize Distance to Closest Person (Python)

## 📖 Problem Statement

You are given an array representing a row of `seats` where `seats[i] = 1` represents a person sitting in the `i^th` seat, and `seats[i] = 0` represents that the `i^th` seat is empty **(0-indexed)**.

There is at least one empty seat, and at least one person sitting.

Alex wants to sit in the seat such that the distance between him and the closest person to him is maximized. 

Return _that maximum distance to the closest person_.

**Example 1:**

![](../java/images/lc_0849_maximize_distance_to_closest_person_img1.jpg)
    
    
    **Input:** seats = [1,0,0,0,1,0,1]
    **Output:** 2
    **Explanation:**
    If Alex sits in the second open seat (i.e. seats[2]), then the closest person has distance 2.
    If Alex sits in any other open seat, the closest person has distance 1.
    Thus, the maximum distance to the closest person is 2.
    

**Example 2:**
    
    
    **Input:** seats = [1,0,0,0]
    **Output:** 3
    **Explanation:**
    If Alex sits in the last seat (i.e. seats[3]), the closest person is 3 seats away.
    This is the maximum distance possible, so the answer is 3.
    

**Example 3:**
    
    
    **Input:** seats = [0,1]
    **Output:** 1
    

**Constraints:**

  * `2 <= seats.length <= 2 * 10^4`
  * `seats[i]` is `0` or `1`.
  * At least one seat is **empty**.
  * At least one seat is **occupied**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0849_MaximizeDistanceToClosestPerson_Approach1_test.py`](../../../../../../test/python/arrays/lc_0849_maximize_distance_to_closest_person/Solution0849_MaximizeDistanceToClosestPerson_Approach1_test.py) · [`Solution0849_MaximizeDistanceToClosestPerson_Approach2_test.py`](../../../../../../test/python/arrays/lc_0849_maximize_distance_to_closest_person/Solution0849_MaximizeDistanceToClosestPerson_Approach2_test.py) · [`Solution0849_MaximizeDistanceToClosestPerson_Approach3_test.py`](../../../../../../test/python/arrays/lc_0849_maximize_distance_to_closest_person/Solution0849_MaximizeDistanceToClosestPerson_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0849_MaximizeDistanceToClosestPerson_Approach1.py`](./Solution0849_MaximizeDistanceToClosestPerson_Approach1.py)

```python
class Solution0849_MaximizeDistanceToClosestPerson_Approach1(object):
    def maxDistToClosest(self, seats):
        N = len(seats)
        left, right = [N] * N, [N] * N

        for i in xrange(N):
            if seats[i] == 1: left[i] = 0
            elif i > 0: left[i] = left[i-1] + 1

        for i in xrange(N-1, -1, -1):
            if seats[i] == 1: right[i] = 0
            elif i < N-1: right[i] = right[i+1] + 1

        return max(min(left[i], right[i])
                   for i, seat in enumerate(seats) if not seat)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0849_MaximizeDistanceToClosestPerson_Approach2.py`](./Solution0849_MaximizeDistanceToClosestPerson_Approach2.py)

```python
class Solution0849_MaximizeDistanceToClosestPerson_Approach2(object):
    def maxDistToClosest(self, seats):
        people = (i for i, seat in enumerate(seats) if seat)
        prev, future = None, next(people)

        ans = 0
        for i, seat in enumerate(seats):
            if seat:
                prev = i
            else:
                while future is not None and future < i:
                    future = next(people, None)

                left = float('inf') if prev is None else i - prev
                right = float('inf') if future is None else future - i
                ans = max(ans, min(left, right))

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0849_MaximizeDistanceToClosestPerson_Approach3.py`](./Solution0849_MaximizeDistanceToClosestPerson_Approach3.py)

```python
class Solution0849_MaximizeDistanceToClosestPerson_Approach3(object):
    def maxDistToClosest(self, seats):
        ans = seats.index(1)
        seats.reverse()
        ans = max(ans,seats.index(1))
        for seat, group in itertools.groupby(seats):
            if not seat:
                K = len(list(group))
                ans = max(ans, (K+1)/2)

        return ans
```
