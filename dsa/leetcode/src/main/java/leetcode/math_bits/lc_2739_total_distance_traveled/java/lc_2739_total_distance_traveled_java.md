<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2739 — Total Distance Traveled

### *Bit Manipulation & Math · Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2739** | 🟢 Easy | Math, Simulation | [`Solution2739_TotalDistanceTraveled.java`](./Solution2739_TotalDistanceTraveled.java) | [Open Problem](https://leetcode.com/problems/total-distance-traveled/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A truck has two fuel tanks. You are given two integers, `mainTank` representing the fuel present in the main tank in liters and `additionalTank` representing the fuel present in the additional tank in liters.

The truck has a mileage of `10` km per liter. Whenever `5` liters of fuel get used up in the main tank, if the additional tank has at least `1` liters of fuel, `1` liters of fuel will be transferred from the additional tank to the main tank.

Return _the maximum distance which can be traveled._

**Note:** Injection from the additional tank is not continuous. It happens suddenly and immediately for every 5 liters consumed.

**Example 1:**
    
    
    **Input:** mainTank = 5, additionalTank = 10
    **Output:** 60
    **Explanation:** 
    After spending 5 litre of fuel, fuel remaining is (5 - 5 + 1) = 1 litre and distance traveled is 50km.
    After spending another 1 litre of fuel, no fuel gets injected in the main tank and the main tank becomes empty.
    Total distance traveled is 60km.
    

**Example 2:**
    
    
    **Input:** mainTank = 1, additionalTank = 2
    **Output:** 10
    **Explanation:** 
    After spending 1 litre of fuel, the main tank becomes empty.
    Total distance traveled is 10km.
    
    

**Constraints:**

  * `1 <= mainTank, additionalTank <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: C++|| Java || Python || Easy solution ✅ || O(min(mainTank,additionalTank)) || O(1) || — [`Solution2739_TotalDistanceTraveled.java`](./Solution2739_TotalDistanceTraveled.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To find the maximum distance that can be travelled, we need to consider the fuel in both the main tank and the additional tank. We know that for every 5 liters consumed from the main tank, 1 liter can be transferred from the additional tank. So, we'll iterate through the process of consuming fuel until either the main tank is empty or there is no fuel left in both tanks.
**Approach**

<!-- Describe your approach to solving the problem. -->
-   Initiate a variable to keep track of the distance travelled
-   The truck can continue traveling if the mainTank has at least 5 liters and the additionalTank has at least 1 liter.
    -   In each iteration of the loop we add 50 km to the distance (because 5 liters of fuel equals 50 km).
    -   Decrease the mainTank by 4 liters (because 5 liters are used, but 1 liter is added from the additionalTank).
    -   Decrease the additionalTank by 1 liter (since 1 liter is transferred to the mainTank).
-   If the loop terminates, there might still be some fuel left in the mainTank. Each remaining liter of fuel in the mainTank will allow the truck to travel 10 km.
-   Add the remaining distance by multiplying the remaining mainTank fuel by 10 and return the total distance travelled.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(min(mainTank, additionalTank))

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(1)
**Upvote please🌞⬆️**

_Explanation source: [original post](https://leetcode.com/problems/total-distance-traveled/solutions/6551493/)_

```java
import java.util.*;

public class Solution2739_TotalDistanceTraveled {
    public int distanceTraveled(int mainTank, int additionalTank) {
        int distance = 0;
        //There must be atleast 5l in mainTank and 1l in additionalTank
        while( mainTank >= 5 && additionalTank >= 1){
            //Increment the distance
            distance += 10*5;
            //After travelling 50km, 5l of fuel in mainTank empties, so we add one from additionalTank
            mainTank-=4;
            //Decrementing additionalTank by 1 since we added 1l to main tank
            additionalTank-=1;
        }
        // Add remaining distance traveled using the remaining fuel in the main tank.
        // Every 1 liter in the main tank allows us to travel 10km.
        return distance + (mainTank*10);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2739_TotalDistanceTraveledTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2739_total_distance_traveled/java/Solution2739_TotalDistanceTraveledTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
