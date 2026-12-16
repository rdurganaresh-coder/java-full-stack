<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1776 — Car Fleet II

### *Heaps & Priority Queues · Array, Math, Stack, Heap (Priority Queue), Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1776** | 🔴 Hard | Array, Math, Stack, Heap (Priority Queue), Monotonic Stack | [`Solution1776_CarFleetIi.java`](./Solution1776_CarFleetIi.java) | [Open Problem](https://leetcode.com/problems/car-fleet-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` cars traveling at different speeds in the same direction along a one-lane road. You are given an array `cars` of length `n`, where `cars[i] = [position_i, speed_i]` represents:

  * `position_i` is the distance between the `i^th` car and the beginning of the road in meters. It is guaranteed that `position_i < position_i+1`.
  * `speed_i` is the initial speed of the `i^th` car in meters per second.



For simplicity, cars can be considered as points moving along the number line. Two cars collide when they occupy the same position. Once a car collides with another car, they unite and form a single car fleet. The cars in the formed fleet will have the same position and the same speed, which is the initial speed of the **slowest** car in the fleet.

Return an array `answer`, where `answer[i]` is the time, in seconds, at which the `i^th` car collides with the next car, or `-1` if the car does not collide with the next car. Answers within `10^-5` of the actual answers are accepted.

**Example 1:**
    
    
    **Input:** cars = [[1,2],[2,1],[4,3],[7,2]]
    **Output:** [1.00000,-1.00000,3.00000,-1.00000]
    **Explanation:** After exactly one second, the first car will collide with the second car, and form a car fleet with speed 1 m/s. After exactly 3 seconds, the third car will collide with the fourth car, and form a car fleet with speed 2 m/s.
    

**Example 2:**
    
    
    **Input:** cars = [[3,4],[5,4],[6,3],[9,1]]
    **Output:** [2.00000,1.00000,1.50000,-1.00000]
    

**Constraints:**

  * `1 <= cars.length <= 10^5`
  * `1 <= position_i, speed_i <= 10^6`
  * `position_i < position_i+1`

---

## ☕ Java Solutions

### 💡 Approach 1: Another one :) — [`Solution1776_CarFleetIi.java`](./Solution1776_CarFleetIi.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/car-fleet-ii/solutions/7886522/)_

```java
import java.util.*;

public class Solution1776_CarFleetIi {
    public double[] getCollisionTimes(int[][] cars) {
        int n = cars.length;
        double[][] stack = new double[n][3];
        int top = -1;

        double[] ans = new double[n];

        for (int i = n - 1; i >= 0; i--) {
            double pos = cars[i][0];
            double speed = cars[i][1];
            double time = -1;

            while (top != -1) {
                double topPos = stack[top][0];
                double topSpeed = stack[top][1];
                double topTime = stack[top][2];

                if (speed <= topSpeed) {
                    top--;
                    continue;
                }

                double currTime = (topPos - pos) / (speed - topSpeed);

                if (topTime > 0 && topTime < currTime) {
                    top--;
                } else {
                    time = currTime;
                    break;
                }
            }

            ans[i] = time;

            stack[++top][0] = pos;
            stack[top][1] = speed;
            stack[top][2] = time;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1776_CarFleetIiTest.java`](../../../../../../test/java/leetcode/heaps/lc_1776_car_fleet_ii/java/Solution1776_CarFleetIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
