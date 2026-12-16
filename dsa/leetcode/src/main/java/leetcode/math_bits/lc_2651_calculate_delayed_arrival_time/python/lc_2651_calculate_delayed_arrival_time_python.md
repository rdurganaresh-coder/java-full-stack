[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2651 — Calculate Delayed Arrival Time (Python)

## 📖 Problem Statement

You are given a positive integer `arrivalTime` denoting the arrival time of a train in hours, and another positive integer `delayedTime` denoting the amount of delay in hours.

Return _the time when the train will arrive at the station._

Note that the time in this problem is in 24-hours format.

**Example 1:**
    
    
    **Input:** arrivalTime = 15, delayedTime = 5 
    **Output:** 20 
    **Explanation:** Arrival time of the train was 15:00 hours. It is delayed by 5 hours. Now it will reach at 15+5 = 20 (20:00 hours).
    

**Example 2:**
    
    
    **Input:** arrivalTime = 13, delayedTime = 11
    **Output:** 0
    **Explanation:** Arrival time of the train was 13:00 hours. It is delayed by 11 hours. Now it will reach at 13+11=24 (Which is denoted by 00:00 in 24 hours format so return 0).
    

**Constraints:**

  * `1 <= arrivaltime < 24`
  * `1 <= delayedTime <= 24`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2651_CalculateDelayedArrivalTime_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2651_calculate_delayed_arrival_time/Solution2651_CalculateDelayedArrivalTime_Approach1_test.py) · [`Solution2651_CalculateDelayedArrivalTime_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2651_calculate_delayed_arrival_time/Solution2651_CalculateDelayedArrivalTime_Approach2_test.py) · [`Solution2651_CalculateDelayedArrivalTime_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2651_calculate_delayed_arrival_time/Solution2651_CalculateDelayedArrivalTime_Approach3_test.py)

### 🐍 Python 1: Modulo 24 Clock Wrap | C++ Java Python JS — [`Solution2651_CalculateDelayedArrivalTime_Approach1.py`](./Solution2651_CalculateDelayedArrivalTime_Approach1.py)

#### 📝 Explanation

**Intuition**

**A 24-hour clock is arithmetic mod 24.** Adding hours is plain addition, and hour 24 is hour 0 of the next day, hour 25 is 1:00, and so on. So the arrival time is `(arrivalTime + delayedTime) % 24`.

**Approach**

The whole solution is one line: `return (arrivalTime+delayedTime)%24;`.

For `arrivalTime = 13` and `delayedTime = 11`, ten hours of delay bring the train to 23:00, and the eleventh hour reaches 24, which wraps to midnight. The answer is `24 % 24 =` **0**.

For `arrivalTime = 15` and `delayedTime = 5`, the sum is 20, below 24, so `% 24` leaves it alone and the answer is 20.

*Can the sum wrap more than once?* No. `arrivalTime < 24` and `delayedTime <= 24`, so the sum is at most 47 and lands at most one day later. The `% 24` would handle any number of wraps anyway, so no special case is needed.

*Why not subtract 24 when the sum reaches 24?* That works for these constraints too, but `% 24` says exactly what the clock does and has no branch to get wrong.

**Complexity**

- Time complexity: $O(1)$
- Space complexity: $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/calculate-delayed-arrival-time/solutions/8639711/)_

```python
class Solution2651_CalculateDelayedArrivalTime_Approach1:
    def findDelayedArrivalTime(self, arrivalTime: int, delayedTime: int) -> int:
        return (arrivalTime + delayedTime) % 24
```

### 🐍 Python 2: 2651. Calculate Delayed Arrival Time, Time complexity: O(1), Space complexity: O(1) — [`Solution2651_CalculateDelayedArrivalTime_Approach2.py`](./Solution2651_CalculateDelayedArrivalTime_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/calculate-delayed-arrival-time/solutions/6176889/)_

```python
class Solution2651_CalculateDelayedArrivalTime_Approach2:
    def findDelayedArrivalTime(self, arrival_time, delayed_time):
        return (arrival_time + delayed_time) % 24
```

### 🐍 Python 3: 2651.Calculate Delayed Arrival Time, Time complexity: O(1), Space complexity: O(1) — [`Solution2651_CalculateDelayedArrivalTime_Approach3.py`](./Solution2651_CalculateDelayedArrivalTime_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem involves calculating the final arrival time of a train, considering a potential delay. Since time works cyclically over a 24-hour period, the result should always remain within this range. The solution leverages modular arithmetic to ensure that the computed time wraps around correctly once it reaches 24 hours.

**Approach**

**1.Input Parameters:**

**arrivalTime:** The initial arrival time of the train, given in hours (0 to 23).

**delayedTime:** The delay added to the arrival time, also in hours.

**2.Sum the Times:**
The sum of arrivalTime and delayedTime is calculated to get the total time the train will arrive after accounting for the delay.

**3.Modular Arithmetic:**
The sum may exceed 24 hours, which would take it out of the 24-hour clock range. To handle this, the result is taken modulo 24. This operation ensures that if the total time goes beyond 23 (the last hour in a day), it wraps around to start from 0 again.

**4.Return the Result:**
The final result, which is within the 0 to 23 range, is returned as the correct arrival time considering the delay.

**Detailed Example**
Suppose arrivalTime = 22 (10 PM) and delayedTime = 5.
The sum is 22 + 5 = 27.
Since 27 exceeds 24, we apply 27 % 24 = 3.
Therefore, the train arrives at 3 AM the next day.

**Complexity**

- Time complexity:
O(1), because the operation involves only basic arithmetic and a single modulo operation, regardless of the input size.

- Space complexity:
O(1), as the method uses a constant amount of space, with no extra data structures.

_Explanation source: [original post](https://leetcode.com/problems/calculate-delayed-arrival-time/solutions/6285023/)_

```python
class Solution2651_CalculateDelayedArrivalTime_Approach3:
    def findDelayedArrivalTime(self, arrivalTime: int, delayedTime: int) -> int:
        return(arrivalTime+delayedTime)%24;
```
