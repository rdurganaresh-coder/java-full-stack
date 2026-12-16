<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1710 — Maximum Units on a Truck

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1710** | 🟢 Easy | Array, Greedy, Sorting | [`Solution1710_MaximumUnitsOnATruck.java`](./Solution1710_MaximumUnitsOnATruck.java) | [Open Problem](https://leetcode.com/problems/maximum-units-on-a-truck/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are assigned to put some amount of boxes onto **one truck**. You are given a 2D array `boxTypes`, where `boxTypes[i] = [numberOfBoxes_i, numberOfUnitsPerBox_i]`:

  * `numberOfBoxes_i` is the number of boxes of type `i`.
  * `numberOfUnitsPerBox_i`_ is the number of units in each box of the type `i`.



You are also given an integer `truckSize`, which is the **maximum** number of **boxes** that can be put on the truck. You can choose any boxes to put on the truck as long as the number of boxes does not exceed `truckSize`.

Return _the**maximum** total number of **units** that can be put on the truck._

**Example 1:**
    
    
    **Input:** boxTypes = [[1,3],[2,2],[3,1]], truckSize = 4
    **Output:** 8
    **Explanation:** There are:
    - 1 box of the first type that contains 3 units.
    - 2 boxes of the second type that contain 2 units each.
    - 3 boxes of the third type that contain 1 unit each.
    You can take all the boxes of the first and second types, and one box of the third type.
    The total number of units will be = (1 * 3) + (2 * 2) + (1 * 1) = 8.
    

**Example 2:**
    
    
    **Input:** boxTypes = [[5,10],[2,5],[4,7],[3,9]], truckSize = 10
    **Output:** 91
    

**Constraints:**

  * `1 <= boxTypes.length <= 1000`
  * `1 <= numberOfBoxes_i, numberOfUnitsPerBox_i <= 1000`
  * `1 <= truckSize <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1710_MaximumUnitsOnATruck.java`](./Solution1710_MaximumUnitsOnATruck.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

For this problem, we simply need to prioritize the more valuable boxes first. To do this, we should **sort** the boxtypes array (**B**) in descending order by the number of units per box (**B[i][1]**).

Then we can iterate through **B** and at each step, we should add as many of the **boxes** as we can, until we reach the truck size (**T**). We should add the number of **boxes** added multiplied by the units per box to our answer (**ans**), and decrease **T** by the same number of **boxes**.

Once the truck is full (**T == 0**), or once the iteration is done, we should **return ans**.

 - _**Time Complexity: O(N log N)** where **N** is the length of **B**, for the sort_
 - _**Space Complexity: O(1)** to **O(N)** depending on the sort algorithm used_

---

**Javascript Code**

---

**Python Code**

---

**Java Code**

---

**C++ Code**

_Explanation source: [original post](https://leetcode.com/problems/maximum-units-on-a-truck/solutions/1271374/)_

```java
import java.util.*;

public class Solution1710_MaximumUnitsOnATruck {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1710_MaximumUnitsOnATruckTest.java`](../../../../../../test/java/leetcode/arrays/lc_1710_maximum_units_on_a_truck/java/Solution1710_MaximumUnitsOnATruckTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
