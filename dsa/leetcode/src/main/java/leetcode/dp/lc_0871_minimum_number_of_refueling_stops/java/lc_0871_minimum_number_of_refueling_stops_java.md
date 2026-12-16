<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #871 — Minimum Number of Refueling Stops

### *Dynamic Programming · Array, Dynamic Programming, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#871** | 🔴 Hard | Array, Dynamic Programming, Greedy, Heap (Priority Queue) | [`Solution0871_MinimumNumberOfRefuelingStops_Approach1.java`](./Solution0871_MinimumNumberOfRefuelingStops_Approach1.java) · [`Solution0871_MinimumNumberOfRefuelingStops_Approach2.java`](./Solution0871_MinimumNumberOfRefuelingStops_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-refueling-stops/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0871_MinimumNumberOfRefuelingStops_Approach1.java`](./Solution0871_MinimumNumberOfRefuelingStops_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

https://t.me/dsacoder  \u2B05\u2B05 **Telegram link** to discuss leetcode daily questions and other dsa problems
**Watch this video \uD83E\uDC83 for the better explanation of the code.**
APPROACH- 1 Video Explanation \uD83E\uDC83\uD83E\uDC83

**C++ Approach-1**

**C++ Approach-2**

**PYTHON**(copied)-https://leetcode.com/problems/minimum-number-of-refueling-stops/discuss/2451158/Java-Python-or-Heap-or-4ms-185ms

**JAVA**(copied)-https://leetcode.com/problems/minimum-number-of-refueling-stops/discuss/2451158/Java-Python-or-Heap-or-4ms-185ms

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-refueling-stops/solutions/2452689/)_

```java
import java.util.*;

public class Solution0871_MinimumNumberOfRefuelingStops_Approach1 {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        int N = stations.length;
        long[] dp = new long[N + 1];
        dp[0] = startFuel;
        for (int i = 0; i < N; ++i)
            for (int t = i; t >= 0; --t)
                if (dp[t] >= stations[i][0])
                    dp[t+1] = Math.max(dp[t+1], dp[t] + (long) stations[i][1]);

        for (int i = 0; i <= N; ++i)
            if (dp[i] >= target) return i;
        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0871_MinimumNumberOfRefuelingStops_Approach2.java`](./Solution0871_MinimumNumberOfRefuelingStops_Approach2.java)

```java
import java.util.*;

public class Solution0871_MinimumNumberOfRefuelingStops_Approach2 {
    public int minRefuelStops(int target, int tank, int[][] stations) {
        // pq is a maxheap of gas station capacities
        PriorityQueue<Integer> pq = new PriorityQueue(Collections.reverseOrder());
        int ans = 0, prev = 0;
        for (int[] station: stations) {
            int location = station[0];
            int capacity = station[1];
            tank -= location - prev;
            while (!pq.isEmpty() && tank < 0) {  // must refuel in past
                tank += pq.poll();
                ans++;
            }

            if (tank < 0) return -1;
            pq.offer(capacity);
            prev = location;
        }

        // Repeat body for station = (target, inf)
        {
            tank -= target - prev;
            while (!pq.isEmpty() && tank < 0) {
                tank += pq.poll();
                ans++;
            }
            if (tank < 0) return -1;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0871_MinimumNumberOfRefuelingStops_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0871_minimum_number_of_refueling_stops/java/Solution0871_MinimumNumberOfRefuelingStops_Approach1Test.java)
- [`Solution0871_MinimumNumberOfRefuelingStops_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0871_minimum_number_of_refueling_stops/java/Solution0871_MinimumNumberOfRefuelingStops_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
