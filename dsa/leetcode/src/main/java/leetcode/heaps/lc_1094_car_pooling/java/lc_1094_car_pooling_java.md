<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1094 — Car Pooling

### *Heaps & Priority Queues · Array, Sorting, Heap (Priority Queue), Simulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1094** | 🟡 Medium | Array, Sorting, Heap (Priority Queue), Simulation, Prefix Sum | [`Solution1094_CarPooling_Approach1.java`](./Solution1094_CarPooling_Approach1.java) · [`Solution1094_CarPooling_Approach2.java`](./Solution1094_CarPooling_Approach2.java) | [Open Problem](https://leetcode.com/problems/car-pooling/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a car with `capacity` empty seats. The vehicle only drives east (i.e., it cannot turn around and drive west).

You are given the integer `capacity` and an array `trips` where `trips[i] = [numPassengers_i, from_i, to_i]` indicates that the `i^th` trip has `numPassengers_i` passengers and the locations to pick them up and drop them off are `from_i` and `to_i` respectively. The locations are given as the number of kilometers due east from the car's initial location.

Passengers are dropped off before new passengers are picked up at the same location. At every point along the route, the total number of passengers in the car must not exceed `capacity`.

Return `true` if it is possible to pick up and drop off all passengers for all the given trips, or `false` otherwise.

**Example 1:**
    
    
    **Input:** trips = [[2,1,5],[3,3,7]], capacity = 4
    **Output:** false
    **Explanation:**
    At kilometer 1, 2 passengers are picked up, so the car holds 2.
    At kilometer 3, 3 more are picked up, so the car holds 5.
    Since 5 > capacity = 4, the trips cannot all be completed.
    

**Example 2:**
    
    
    **Input:** trips = [[2,1,5],[3,3,7]], capacity = 5
    **Output:** true
    **Explanation:**
    At kilometer 1, the car holds 2 passengers.
    At kilometer 3, the car holds 5 passengers.
    At kilometer 5, the first 2 are dropped off, so the car holds 3.
    At kilometer 7, the last 3 are dropped off, so the car holds 0.
    The maximum occupancy is 5, which never exceeds capacity = 5.
    

**Constraints:**

  * `1 <= trips.length <= 1000`
  * `trips[i].length == 3`
  * `1 <= numPassengers_i <= 100`
  * `0 <= from_i < to_i <= 1000`
  * `1 <= capacity <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚗 Car Pooling – Smart Capacity Check! 🔥 — [`Solution1094_CarPooling_Approach1.java`](./Solution1094_CarPooling_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

We need to determine whether it's possible to pick up and drop off passengers without exceeding the given capacity at any point.

Instead of keeping track of individual trips, we can efficiently track the net change in passengers at each location.

---

**🚀 Approach – Difference Array (Sweep Line Algorithm)**

We'll use a difference array to mark:
✅ Pickup: Increase passenger count at the start location.
✅ Drop-off: Decrease passenger count at the end location.

Then, we'll traverse this array to check if the number of passengers ever exceeds capacity.

---

**🔢 Steps**

1️⃣ Create a fixed-size array dist[1002] as at max distance is 1000 to store passenger changes at different locations.
2️⃣ Iterate through trips and update dist[start] (pickup) and dist[end] (drop-off).
3️⃣ Compute a running sum of passengers while iterating through dist[].
4️⃣ If at any point currPassengers > capacity, return false.
5️⃣ If we pass through all locations safely, return true.

---

**⏱ Complexity Analysis**

Time Complexity: 𝑂(𝑛 + 1000) → approx 𝑂(𝑛) 🚀 (Processing trips + iterating over dist)

Space Complexity: 𝑂(1) 📦 (Fixed-size dist[] array)

**✅ Why This Approach?**

🚀 No Sorting Needed → We only process the trips once.
🚀 Only Two Passes → One for input, one for validation.
🚀 Fixed Memory → Uses a constant-sized array instead of a map.

**💬 What do you think? If this approach helped, don’t forget to UPVOTE ⬆️ and share your thoughts below! 😃 🚀**

_Explanation source: [original post](https://leetcode.com/problems/car-pooling/solutions/6585572/)_

```java
import java.util.*;

public class Solution1094_CarPooling_Approach1 {
    public boolean carPooling(int[][] trips, int capacity) {
        int n = trips.length;
        int[] dist = new int[1002];
        for(int i = 0; i<n; i++){
            dist[trips[i][1]] += trips[i][0];
            dist[trips[i][2]] -= trips[i][0];
        }
        int currPassengers = 0;
        for(int i = 0; i<1002; i++){
            currPassengers += dist[i];
            if(currPassengers>capacity) return false;
        }
        return true;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1094_CarPooling_Approach2.java`](./Solution1094_CarPooling_Approach2.java)

```java
import java.util.*;

public class Solution1094_CarPooling_Approach2 {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] passChange = new int[1001];
        for (int[] t : trips) {
            passChange[t[1]] += t[0];
            passChange[t[2]] -= t[0];
        }
        int curPass = 0;
        for (int i = 0; i < 1001; i++) {
            curPass += passChange[i];
            if (curPass > capacity) {
                return false;
            }
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1094_CarPooling_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1094_car_pooling/java/Solution1094_CarPooling_Approach1Test.java)
- [`Solution1094_CarPooling_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1094_car_pooling/java/Solution1094_CarPooling_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
