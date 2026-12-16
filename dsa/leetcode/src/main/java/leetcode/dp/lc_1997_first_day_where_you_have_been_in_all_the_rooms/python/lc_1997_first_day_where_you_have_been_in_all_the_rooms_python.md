[← Back to Dynamic Programming](../../README.md)

# 🧩 #1997 — First Day Where You Have Been in All the Rooms (Python)

## 📖 Problem Statement

There are `n` rooms you need to visit, labeled from `0` to `n - 1`. Each day is labeled, starting from `0`. You will go in and visit one room a day.

Initially on day `0`, you visit room `0`. The **order** you visit the rooms for the coming days is determined by the following **rules** and a given **0-indexed** array `nextVisit` of length `n`:

  * Assuming that on a day, you visit room `i`,
  * if you have been in room `i` an **odd** number of times (**including** the current visit), on the **next** day you will visit a room with a **lower or equal room number** specified by `nextVisit[i]` where `0 <= nextVisit[i] <= i`;
  * if you have been in room `i` an **even** number of times (**including** the current visit), on the **next** day you will visit room `(i + 1) mod n`.



Return _the label of the**first** day where you have been in **all** the rooms_. It can be shown that such a day exists. Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nextVisit = [0,0]
    **Output:** 2
    **Explanation:**
    - On day 0, you visit room 0. The total times you have been in room 0 is 1, which is odd.
      On the next day you will visit room nextVisit[0] = 0
    - On day 1, you visit room 0, The total times you have been in room 0 is 2, which is even.
      On the next day you will visit room (0 + 1) mod 2 = 1
    - On day 2, you visit room 1. This is the first day where you have been in all the rooms.
    

**Example 2:**
    
    
    **Input:** nextVisit = [0,0,2]
    **Output:** 6
    **Explanation:**
    Your room visiting order for each day is: [0,0,1,0,0,1,2,...].
    Day 6 is the first day where you have been in all the rooms.
    

**Example 3:**
    
    
    **Input:** nextVisit = [0,1,2,0]
    **Output:** 6
    **Explanation:**
    Your room visiting order for each day is: [0,0,1,1,2,2,3,...].
    Day 6 is the first day where you have been in all the rooms.
    

**Constraints:**

  * `n == nextVisit.length`
  * `2 <= n <= 10^5`
  * `0 <= nextVisit[i] <= i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach1_test.py`](../../../../../../test/python/dp/lc_1997_first_day_where_you_have_been_in_all_the_rooms/Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach1_test.py) · [`Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach2_test.py`](../../../../../../test/python/dp/lc_1997_first_day_where_you_have_been_in_all_the_rooms/Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach2_test.py)

### 🐍 Python 1: an actual clear dp solution — [`Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach1.py`](./Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach1.py)

```python
class Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach1:
    def firstDayBeenInAllRooms(self, nextVisit: List[int]) -> int:
        M = 10**9 + 7
        n = len(nextVisit)
        @cache
        def dp(i, odd):
            if i == 0:
                return 0 if odd else 1

            # to get here an odd amount of times we go to the previous room an even amount of times
            if odd:
                return (1 + dp(i - 1, 0)) % M
            # to get here an even amount of times we have to reach this room an odd amount of times
            getHereOnce = dp(i, 1)
            # then we spend one to go to nextVisit[i]
            prevBounce = nextVisit[i]
            toGoPrevBounce = 1
            # now we have to go from prevBounce -> i
            # which is going from 0->i minus 0->prevBounce
            prevToI = (dp(i, 1) - dp(prevBounce, 1)) % M

            return (getHereOnce + toGoPrevBounce + prevToI) % M

        return dp(n - 1, 1)
```

### 🐍 Python 2: Python Medium — [`Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach2.py`](./Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach2.py)

```python
class Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach2:
    def firstDayBeenInAllRooms(self, A: List[int]) -> int:
        N = len(A)
        MOD = 10 ** 9 + 7

        dp = [0] * N

        for i in range(1, N):
            dp[i] = dp[i-1] # prev room total to get to room i-1 first time
            dp[i] += 1 # now we are in A[i-1]
            dp[i] += dp[i-1] - dp[A[i-1]] # get back to room i-1 second time
            dp[i] += 1 # now we are in room i
            dp[i] %= MOD


        return dp[-1]
```
