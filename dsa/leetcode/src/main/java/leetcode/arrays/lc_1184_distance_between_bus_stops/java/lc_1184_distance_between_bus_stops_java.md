<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1184 — Distance Between Bus Stops

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1184** | 🟢 Easy | Array | [`Solution1184_DistanceBetweenBusStops.java`](./Solution1184_DistanceBetweenBusStops.java) | [Open Problem](https://leetcode.com/problems/distance-between-bus-stops/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A bus has `n` stops numbered from `0` to `n - 1` that form a circle. We know the distance between all pairs of neighboring stops where `distance[i]` is the distance between the stops number `i` and `(i + 1) % n`.

The bus goes along both directions i.e. clockwise and counterclockwise.

Return the shortest distance between the given `start` and `destination` stops.

**Example 1:**

![](./images/lc_1184_distance_between_bus_stops_img1.jpg)
    
    
    **Input:** distance = [1,2,3,4], start = 0, destination = 1
    **Output:** 1
    **Explanation:** Distance between 0 and 1 is 1 or 9, minimum is 1.

**Example 2:**

![](./images/lc_1184_distance_between_bus_stops_img2.jpg)
    
    
    **Input:** distance = [1,2,3,4], start = 0, destination = 2
    **Output:** 3
    **Explanation:** Distance between 0 and 2 is 3 or 7, minimum is 3.
    

**Example 3:**

![](./images/lc_1184_distance_between_bus_stops_img3.jpg)
    
    
    **Input:** distance = [1,2,3,4], start = 0, destination = 3
    **Output:** 4
    **Explanation:** Distance between 0 and 3 is 6 or 4, minimum is 4.
    

**Constraints:**

  * `1 <= n <= 10^4`
  * `distance.length == n`
  * `0 <= start, destination < n`
  * `0 <= distance[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Solution | O(N) Time | Beats 100% — [`Solution1184_DistanceBetweenBusStops.java`](./Solution1184_DistanceBetweenBusStops.java)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/distance-between-bus-stops/solutions/8452013/)_

```java
import java.util.*;

public class Solution1184_DistanceBetweenBusStops {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        if (start > destination) {
            int t = start;
            start = destination;
            destination = t;
        }

        int res = 0, total = 0;
        for (int i = 0; i < distance.length; i++) {
            if (i >= start && i < destination) {
                res += distance[i]; // distance b/w start & destination
            }
            total += distance[i]; // total distance
        }

        return Math.min(res, total - res);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1184_DistanceBetweenBusStopsTest.java`](../../../../../../test/java/leetcode/arrays/lc_1184_distance_between_bus_stops/java/Solution1184_DistanceBetweenBusStopsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
