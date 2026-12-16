<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #1603 — Design Parking System

### *Design & Data Structures · Design, Simulation, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1603** | 🟢 Easy | Design, Simulation, Counting | [`Solution1603_DesignParkingSystem_Approach1.java`](./Solution1603_DesignParkingSystem_Approach1.java) · [`Solution1603_DesignParkingSystem_Approach2.java`](./Solution1603_DesignParkingSystem_Approach2.java) · [`Solution1603_DesignParkingSystem_Approach3.java`](./Solution1603_DesignParkingSystem_Approach3.java) | [Open Problem](https://leetcode.com/problems/design-parking-system/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a parking system for a parking lot. The parking lot has three kinds of parking spaces: big, medium, and small, with a fixed number of slots for each size.

Implement the `ParkingSystem` class:

  * `ParkingSystem(int big, int medium, int small)` Initializes object of the `ParkingSystem` class. The number of slots for each parking space are given as part of the constructor.
  * `bool addCar(int carType)` Checks whether there is a parking space of `carType` for the car that wants to get into the parking lot. `carType` can be of three kinds: big, medium, or small, which are represented by `1`, `2`, and `3` respectively. **A car can only park in a parking space of its**`carType`. If there is no space available, return `false`, else park the car in that size space and return `true`.



**Example 1:**
    
    
    **Input**
    ["ParkingSystem", "addCar", "addCar", "addCar", "addCar"]
    [[1, 1, 0], [1], [2], [3], [1]]
    **Output**
    [null, true, true, false, false]
    
    **Explanation**
    ParkingSystem parkingSystem = new ParkingSystem(1, 1, 0);
    parkingSystem.addCar(1); // return true because there is 1 available slot for a big car
    parkingSystem.addCar(2); // return true because there is 1 available slot for a medium car
    parkingSystem.addCar(3); // return false because there is no available slot for a small car
    parkingSystem.addCar(1); // return false because there is no available slot for a big car. It is already occupied.
    

**Constraints:**

  * `0 <= big, medium, small <= 1000`
  * `carType` is `1`, `2`, or `3`
  * At most `1000` calls will be made to `addCar`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1603_DesignParkingSystem_Approach1.java`](./Solution1603_DesignParkingSystem_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. we can take 3 variables to hold count of big,med,small counts. here i have taken array of size 3 instead.
2. now just use carType-1 as index of the array and check if value present at that index > 0. if yes return true else false.
3. apart from that keep on decrementing value present on carType-1 index. since not more than 1000 calls cannot be made value decremented cannot go out of range.

_Explanation source: [original post](https://leetcode.com/problems/design-parking-system/solutions/910746/)_

```java
import java.util.*;

public class Solution1603_DesignParkingSystem_Approach1 {
    class ParkingSystem {
    
        // Number of empty slots for each type of car
        int[] empty;
    
        public ParkingSystem(int big, int medium, int small) {
            this.empty = new int[]{big, medium, small};
        }
    
        public boolean addCar(int carType) {
    
            // If space is available, allocate and return True
            if (this.empty[carType - 1] > 0) {
                this.empty[carType - 1]--;
                return true;
            }
    
            // Else, return False
            return false;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1603_DesignParkingSystem_Approach2.java`](./Solution1603_DesignParkingSystem_Approach2.java)

```java
import java.util.*;

public class Solution1603_DesignParkingSystem_Approach2 {
    public boolean addCar(int carType) {
        return empty[carType - 1]-- > 0;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1603_DesignParkingSystem_Approach3.java`](./Solution1603_DesignParkingSystem_Approach3.java)

```java
import java.util.*;

public class Solution1603_DesignParkingSystem_Approach3 {
    public boolean addCar(int carType) {
        return empty[carType - 1] > 0 && --empty[carType - 1] >= 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1603_DesignParkingSystem_Approach1Test.java`](../../../../../../test/java/leetcode/design/lc_1603_design_parking_system/java/Solution1603_DesignParkingSystem_Approach1Test.java)
- [`Solution1603_DesignParkingSystem_Approach2Test.java`](../../../../../../test/java/leetcode/design/lc_1603_design_parking_system/java/Solution1603_DesignParkingSystem_Approach2Test.java)
- [`Solution1603_DesignParkingSystem_Approach3Test.java`](../../../../../../test/java/leetcode/design/lc_1603_design_parking_system/java/Solution1603_DesignParkingSystem_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
