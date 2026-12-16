[← Back to Dynamic Programming](../../README.md)

# 🧩 #2188 — Minimum Time to Finish the Race (Python)

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `tires` where `tires[i] = [f_i, r_i]` indicates that the `i^th` tire can finish its `x^th` successive lap in `f_i * r_i^(x-1)` seconds.

  * For example, if `f_i = 3` and `r_i = 2`, then the tire would finish its `1^st` lap in `3` seconds, its `2^nd` lap in `3 * 2 = 6` seconds, its `3^rd` lap in `3 * 2^2 = 12` seconds, etc.



You are also given an integer `changeTime` and an integer `numLaps`.

The race consists of `numLaps` laps and you may start the race with **any** tire. You have an **unlimited** supply of each tire and after every lap, you may **change** to any given tire (including the current tire type) if you wait `changeTime` seconds.

Return _the**minimum** time to finish the race._

**Example 1:**
    
    
    **Input:** tires = [[2,3],[3,4]], changeTime = 5, numLaps = 4
    **Output:** 21
    **Explanation:** 
    Lap 1: Start with tire 0 and finish the lap in 2 seconds.
    Lap 2: Continue with tire 0 and finish the lap in 2 * 3 = 6 seconds.
    Lap 3: Change tires to a new tire 0 for 5 seconds and then finish the lap in another 2 seconds.
    Lap 4: Continue with tire 0 and finish the lap in 2 * 3 = 6 seconds.
    Total time = 2 + 6 + 5 + 2 + 6 = 21 seconds.
    The minimum time to complete the race is 21 seconds.
    

**Example 2:**
    
    
    **Input:** tires = [[1,10],[2,2],[3,4]], changeTime = 6, numLaps = 5
    **Output:** 25
    **Explanation:** 
    Lap 1: Start with tire 1 and finish the lap in 2 seconds.
    Lap 2: Continue with tire 1 and finish the lap in 2 * 2 = 4 seconds.
    Lap 3: Change tires to a new tire 1 for 6 seconds and then finish the lap in another 2 seconds.
    Lap 4: Continue with tire 1 and finish the lap in 2 * 2 = 4 seconds.
    Lap 5: Change tires to tire 0 for 6 seconds then finish the lap in another 1 second.
    Total time = 2 + 4 + 6 + 2 + 4 + 6 + 1 = 25 seconds.
    The minimum time to complete the race is 25 seconds. 
    

**Constraints:**

  * `1 <= tires.length <= 10^5`
  * `tires[i].length == 2`
  * `1 <= f_i, changeTime <= 10^5`
  * `2 <= r_i <= 10^5`
  * `1 <= numLaps <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2188_MinimumTimeToFinishTheRace_test.py`](../../../../../../test/python/dp/lc_2188_minimum_time_to_finish_the_race/Solution2188_MinimumTimeToFinishTheRace_test.py)

### 🐍 Python 1: [Python] Linear Bottom-Up DP,  Easy to understand(variable naming & comments) — [`Solution2188_MinimumTimeToFinishTheRace.py`](./Solution2188_MinimumTimeToFinishTheRace.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Use DP**

**Recursive case**

Where dp is minimum time taken to complete upto '**laps**' laps
$$dp[laps] = dp[lapsWithoutTireChange]+dp[laps-lapsWithoutTireChange] $$
where $$1<=lapsWithoutTireChange<=min(\log_{r_i}(min(f_i))$$ & $$1<=laps<=numLaps$$
**Base Cases**

1. $$dp[0] = 0$$ ,since completing 0 laps done 0 time take
2. $$dp[laps] = min(\sum_{i=1}^{i=laps} f_i * r^{i-1})$$ with early stopping for laps, when the sum goes beyond $$min(f_i)$$, for maximum laps possible without changing tires

**Complexity**

- Time complexity: $$O(T*numLaps*17 + numLaps*17)$$
                    17 comes from $$\log_2(10^5)$$
- Space complexity: $$O(numLaps)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-finish-the-race/solutions/6716936/)_

```python
class Solution2188_MinimumTimeToFinishTheRace:
    def minimumFinishTime(self, tires: List[List[int]], changeTime: int, numLaps: int) -> int:
        dp = [float('inf') for i in range(numLaps+1)] # best time taken to complete i laps
        # base case when 0 laps done 0 time taken
        dp[0]=0
        firstUncompletedLap = 1
        # base case precompuation, for laps without changing tires
        for f,r in tires:
            cumLapTime,ratio_term = 0,1
            for lap in range(1,numLaps+1):
                curLapTime = f*ratio_term
                if curLapTime > changeTime+dp[1]: # early break if continuing is worse than changing tires
                    firstUncompletedLap = max(firstUncompletedLap,lap)
                    break
                cumLapTime += curLapTime 
                dp[lap] = min(dp[lap],cumLapTime)
                ratio_term*=r

        for lapDone in range(firstUncompletedLap,numLaps+1):
            for lap in range(1,firstUncompletedLap): # iterate maximum without changing tires
                dp[lapDone] = min(dp[lapDone],changeTime+dp[lap]+dp[lapDone-lap])
        return dp[numLaps]
```
