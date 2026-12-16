<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2188 — Minimum Time to Finish the Race

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2188** | 🔴 Hard | Array, Dynamic Programming | [`Solution2188_MinimumTimeToFinishTheRace.java`](./Solution2188_MinimumTimeToFinishTheRace.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-finish-the-race/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2188_MinimumTimeToFinishTheRace.java`](./Solution2188_MinimumTimeToFinishTheRace.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Bottom up dp - for each lap i, see if we get optimal time by changing tires in lap j before it ie dp[i] = Math.min (dp[i], dp[j] + changeTime + dp[i - j])

```
    public int minimumFinishTime(int[][] tires, int changeTime, int numLaps) {

        //Min time to finish all laps without changing tires, compared across all tires
        int[] minTimes = new int[numLaps +1];
        Arrays.fill(minTimes, Integer.MAX_VALUE);
        for(int[] tire: tires ){
            populateMinTime(minTimes, tire , changeTime, numLaps);
        }

\t\t//For every lap i , see if you get better time by changing tires on all laps before i ie 1 to i using j loop
\t\t//eg : for lap 10, check if you get better time by changing tire at all laps before 10 ie 1.2.3....9
        for(int i=1; i<=numLaps; i++){
            for(int j=1; j<i; j++){
                minTimes[i] = Math.min( minTimes[i],  minTimes[j] + changeTime + minTimes[i-j]);
            }
        }
        return minTimes[numLaps];
    }

    void populateMinTime(int[] minTimes, int[] tire, int changeTime, int numLaps){

        int baseTime = tire[0];
        int expTime = tire[1];

        //To keep track of a lap time & entire race time using this tire
        int lapTime = baseTime;
        int totalTime = lapTime;

        //lap 1 will only have base time, calculate from lap 2
        minTimes[1] = Math.min(baseTime, minTimes[1]);
        for(int lap=2; lap<=numLaps; lap++){

            lapTime*=expTime; //time for current lap = prevLapTime*expTime instead of recalcuating entire value

            //***IMP change time is better, no point calculating further
            if(lapTime> changeTime+baseTime) break;

            totalTime+=lapTime;

            minTimes[lap] = Math.min(minTimes[lap], totalTime);
        }
    }

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-finish-the-race/solutions/2389898/)_

```java
import java.util.*;

public class Solution2188_MinimumTimeToFinishTheRace {
    public int minimumFinishTime(int[][] tires, int changeTime, int numLaps) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2188_MinimumTimeToFinishTheRaceTest.java`](../../../../../../test/java/leetcode/dp/lc_2188_minimum_time_to_finish_the_race/java/Solution2188_MinimumTimeToFinishTheRaceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
