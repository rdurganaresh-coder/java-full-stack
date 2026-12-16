<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2594 — Minimum Time to Repair Cars

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2594** | 🟡 Medium | Array, Binary Search | [`Solution2594_MinimumTimeToRepairCars_Approach1.java`](./Solution2594_MinimumTimeToRepairCars_Approach1.java) · [`Solution2594_MinimumTimeToRepairCars_Approach2.java`](./Solution2594_MinimumTimeToRepairCars_Approach2.java) · [`Solution2594_MinimumTimeToRepairCars_Approach3.java`](./Solution2594_MinimumTimeToRepairCars_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-repair-cars/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `ranks` representing the **ranks** of some mechanics. ranks_i is the rank of the i^th mechanic. A mechanic with a rank `r` can repair n cars in `r * n^2` minutes.

You are also given an integer `cars` representing the total number of cars waiting in the garage to be repaired.

Return _the**minimum** time taken to repair all the cars._

**Note:** All the mechanics can repair the cars simultaneously.

**Example 1:**
    
    
    **Input:** ranks = [4,2,3,1], cars = 10
    **Output:** 16
    **Explanation:** 
    - The first mechanic will repair two cars. The time required is 4 * 2 * 2 = 16 minutes.
    - The second mechanic will repair two cars. The time required is 2 * 2 * 2 = 8 minutes.
    - The third mechanic will repair two cars. The time required is 3 * 2 * 2 = 12 minutes.
    - The fourth mechanic will repair four cars. The time required is 1 * 4 * 4 = 16 minutes.
    It can be proved that the cars cannot be repaired in less than 16 minutes.​​​​​
    

**Example 2:**
    
    
    **Input:** ranks = [5,1,8], cars = 6
    **Output:** 16
    **Explanation:** 
    - The first mechanic will repair one car. The time required is 5 * 1 * 1 = 5 minutes.
    - The second mechanic will repair four cars. The time required is 1 * 4 * 4 = 16 minutes.
    - The third mechanic will repair one car. The time required is 8 * 1 * 1 = 8 minutes.
    It can be proved that the cars cannot be repaired in less than 16 minutes.​​​​​
    

**Constraints:**

  * `1 <= ranks.length <= 10^5`
  * `1 <= ranks[i] <= 100`
  * `1 <= cars <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2594_MinimumTimeToRepairCars_Approach1.java`](./Solution2594_MinimumTimeToRepairCars_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Support By Upvoting the Post ⬆️**

**Intuition**

The problem asks for the minimum time to repair all cars using mechanics with different ranks, where a mechanic with rank `r` takes `r * n²` minutes to repair `n` cars. The key insight is that we can use `binary search` to find this minimum time efficiently.
If we have a specific time `t`, we can determine how many cars each mechanic can repair within that time. Then we can check if all cars can be repaired within time `t`. This allows us to perform a `binary search` on the possible time values.

**Approach**

1. Define a search range:
    - Minimum time: 1
    - Maximum time: The time it would take if the fastest mechanic repairs all cars alone

2. For each potential time `t` in our binary search:

    - Calculate how many cars each mechanic can repair in time `t`
    - If a mechanic with rank `r` can repair `n` cars in time `t`, then: `r * n² ≤ t`, so `n = floor(sqrt(t/r))`
    - Sum up the total number of cars all mechanics can repair
    - If this sum is at least equal to the required number of cars, time `t` is feasible

3. Use binary search to find the minimum feasible time

**Complexity**

- Time complexity: `O(m * log(r * n * n))`, where `m` is the number of mechanics (length of ranks), `n` is the number of cars, and `r` is the minimum rank.

- Space complexity: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-repair-cars/solutions/6541270/)_

```java
import java.util.*;

public class Solution2594_MinimumTimeToRepairCars_Approach1 {

    public long repairCars(int[] ranks, int cars) {
        int minRank = ranks[0], maxRank = ranks[0];

        // Find min and max rank dynamically
        for (int rank : ranks) {
            minRank = Math.min(minRank, rank);
            maxRank = Math.max(maxRank, rank);
        }
        // Frequency array to count mechanics with each rank
        int[] freq = new int[maxRank + 1];
        for (int rank : ranks) {
            minRank = Math.min(minRank, rank);
            freq[rank]++;
        }

        // Minimum possible time, Maximum possible time
        long low = 1, high = 1L * minRank * cars * cars;

        // Perform binary search to find the minimum time required
        while (low < high) {
            long mid = (low + high) / 2;
            long carsRepaired = 0;

            // Calculate the total number of cars that can be repaired in 'mid' time
            for (int rank = 1; rank <= maxRank; rank++) {
                carsRepaired +=
                    freq[rank] * (long) Math.sqrt(mid / (long) rank);
            }

            // Adjust the search boundaries based on the number of cars repaired
            if (carsRepaired >= cars) {
                high = mid; // Try to find a smaller time
            } else {
                low = mid + 1; // Need more time
            }
        }

        return low;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2594_MinimumTimeToRepairCars_Approach2.java`](./Solution2594_MinimumTimeToRepairCars_Approach2.java)

```java
import java.util.*;

public class Solution2594_MinimumTimeToRepairCars_Approach2 {

    public long repairCars(int[] ranks, int cars) {
        // The minimum possible time is 1,
        // and the maximum possible time is when the slowest mechanic (highest rank) repairs all cars.
        long low = 1, high = 1L * ranks[0] * cars * cars;

        // Perform binary search to find the minimum time required.
        while (low < high) {
            long mid = (low + high) / 2, carsRepaired = 0;

            // Calculate the number of cars that can be repaired in 'mid' time by all mechanics.
            for (int rank : ranks) carsRepaired += (long) (Math.sqrt(
                    (1.0 * mid) / rank
                ));

            // If the total cars repaired is less than required, increase the time.
            if (carsRepaired < cars) low = mid + 1;
            else high = mid; // Otherwise, try a smaller time.
        }

        return low;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2594_MinimumTimeToRepairCars_Approach3.java`](./Solution2594_MinimumTimeToRepairCars_Approach3.java)

```java
import java.util.*;

public class Solution2594_MinimumTimeToRepairCars_Approach3 {

    public long repairCars(int[] ranks, int cars) {
        // Count the frequency of each rank
        Map<Integer, Integer> count = new HashMap<>();
        for (int rank : ranks) {
            count.put(rank, count.getOrDefault(rank, 0) + 1);
        }

        // Create a Min-heap storing [time, rank, n, count]
        // - time: time for the next repair
        // - rank: mechanic's rank
        // - n: cars repaired by this mechanic
        // - count: number of mechanics with this rank
        // Initial time = rank (as rank * 1^2 = rank)
        PriorityQueue<long[]> minHeap = new PriorityQueue<>((a, b) ->
            Long.compare(a[0], b[0])
        );

        // Add initial entries to the heap
        for (int rank : count.keySet()) {
            // Elements: [time, rank, cars_repaired, mechanic_count]
            minHeap.offer(new long[] { rank, rank, 1, count.get(rank) });
        }

        long time = 0;
        // Process until all cars are repaired
        while (cars > 0) {
            // Pop the mechanic with the smallest current repair time
            long[] current = minHeap.poll();
            time = current[0];
            int rank = (int) current[1];
            long n = current[2];
            int mechCount = (int) current[3];

            // Deduct the number of cars repaired by this mechanic group
            cars -= mechCount;

            // Increment the number of cars repaired by this mechanic
            n += 1;

            // Push the updated repair time back into the heap
            // The new repair time is rank * n^2 (time increases quadratically with n)
            minHeap.offer(new long[] { rank * n * n, rank, n, mechCount });
        }

        return time;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2594_MinimumTimeToRepairCars_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2594_minimum_time_to_repair_cars/java/Solution2594_MinimumTimeToRepairCars_Approach1Test.java)
- [`Solution2594_MinimumTimeToRepairCars_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2594_minimum_time_to_repair_cars/java/Solution2594_MinimumTimeToRepairCars_Approach2Test.java)
- [`Solution2594_MinimumTimeToRepairCars_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2594_minimum_time_to_repair_cars/java/Solution2594_MinimumTimeToRepairCars_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
