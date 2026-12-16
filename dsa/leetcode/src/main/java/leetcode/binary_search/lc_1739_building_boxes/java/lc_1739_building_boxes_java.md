<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1739 — Building Boxes

### *Binary Search · Math, Binary Search, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1739** | 🔴 Hard | Math, Binary Search, Greedy | [`Solution1739_BuildingBoxes_Approach1.java`](./Solution1739_BuildingBoxes_Approach1.java) · [`Solution1739_BuildingBoxes_Approach2.java`](./Solution1739_BuildingBoxes_Approach2.java) | [Open Problem](https://leetcode.com/problems/building-boxes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a cubic storeroom where the width, length, and height of the room are all equal to `n` units. You are asked to place `n` boxes in this room where each box is a cube of unit side length. There are however some rules to placing the boxes:

  * You can place the boxes anywhere on the floor.
  * If box `x` is placed on top of the box `y`, then each side of the four vertical sides of the box `y` **must** either be adjacent to another box or to a wall.



Given an integer `n`, return _the**minimum** possible number of boxes touching the floor._

**Example 1:**

![](./images/lc_1739_building_boxes_img1.png)
    
    
    **Input:** n = 3
    **Output:** 3
    **Explanation:** The figure above is for the placement of the three boxes.
    These boxes are placed in the corner of the room, where the corner is on the left side.
    

**Example 2:**

![](./images/lc_1739_building_boxes_img2.png)
    
    
    **Input:** n = 4
    **Output:** 3
    **Explanation:** The figure above is for the placement of the four boxes.
    These boxes are placed in the corner of the room, where the corner is on the left side.
    

**Example 3:**

![](./images/lc_1739_building_boxes_img3.png)
    
    
    **Input:** n = 10
    **Output:** 6
    **Explanation:** The figure above is for the placement of the ten boxes.
    These boxes are placed in the corner of the room, where the corner is on the back side.

**Constraints:**

  * `1 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 📦 Beats 100% || Building Boxes Efficiently | C++ • Java • Python — [`Solution1739_BuildingBoxes_Approach1.java`](./Solution1739_BuildingBoxes_Approach1.java)

#### 📝 Explanation

**Intuition**

The boxes are arranged in layers like a pyramid. Each new level adds one more row than the previous level.

The pattern is:

* **1st level:** `1` box
* **2nd level:** `1 + (1 + 2)` boxes
* **3rd level:** `1 + (1 + 2) + (1 + 2 + 3)` boxes
* **4th level:** `1 + (1 + 2) + (1 + 2 + 3) + (1 + 2 + 3 + 4)` boxes
* **...**
* **kth level:** `1 + (1 + 2) + (1 + 2 + 3) + ... + (1 + 2 + 3 + ... + k)` boxes

The sum of the first `k` natural numbers is:

$$
1 + 2 + 3 + \dots + k = \frac{k(k+1)}{2}
$$

Therefore, the total number of boxes in `k` complete levels is:

$$
\frac{1(1+1)}{2} + \frac{2(2+1)}{2} + \dots + \frac{k(k+1)}{2}
$$

which can be simplified to:

$$
\frac{k(k+1)(k+2)}{6}
$$

We first build complete levels until the total number of boxes becomes greater than or equal to `n`. If we have used more boxes than needed, we remove boxes from the last level until we get as close to `n` as possible.

The variable `base` represents the number of boxes touching the floor, which is the answer we are looking for.

**Approach**

1. Start with one box:

   * `sum = 1` → total boxes used.
   * `base = 1` → boxes touching the floor.
   * `row = 1` → current row.

2. Keep adding complete levels while `sum < n`.

   * Increase `row`.
   * Add the new row size to `base`.
   * Add `base` to `sum`.

3. If `sum > n`, remove boxes from the last level.

   * Subtract the current `row` from `sum`.
   * Decrease `row` and `base`.

4. Finally, if `sum < n`, we still need one more box on the floor, so we add `1` to `base`.

**Complexity**

* Time complexity: $$O(\sqrt[3]{n})$$
* Space complexity: $$O(1)$$

**C++**

**Java**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/building-boxes/solutions/8471488/)_

```java
import java.util.*;

public class Solution1739_BuildingBoxes_Approach1 {
    public int minimumBoxes(int n) {
        int sum = 1;
        int base = 1;
        int row = 1;

        while (sum < n) {
            row++;
            base += row;
            sum += base;
        }

        while (sum > n) {
            sum -= row;
            row--;
            base--;
        }

        return base + (sum < n ? 1 : 0);
    }
}
```

### 💡 Approach 2: Do You see the Pattern? (4 lines of code) — [`Solution1739_BuildingBoxes_Approach2.java`](./Solution1739_BuildingBoxes_Approach2.java)

#### 📝 Explanation

**Intuition**

Here is the pattern for the first 21 numbers.
        1  - 1
        2  - 2
        3  - 3
        4  - 3
        5  - 4
        6  - 5
        7  - 5
        8  - 6
        9  - 6
        10 - 6
        11 - 7
        12 - 8
        13 - 8
        14 - 9
        15 - 9
        16 - 9
        17 - 10
        18 - 10
        19 - 10
        20 - 10
        21 - 11
        ...

_Explanation source: [original post](https://leetcode.com/problems/building-boxes/solutions/6270968/)_

```java
import java.util.*;

public class Solution1739_BuildingBoxes_Approach2 {
    public int minimumBoxes(int n) {
        int floor = 0;
        for (int i = 1, k = 0; i <= n; k++) {
            for (int j = 1; j <= k && i <= n; j++, floor++, i+=j-1) {
            }
        }
        return floor;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1739_BuildingBoxes_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1739_building_boxes/java/Solution1739_BuildingBoxes_Approach1Test.java)
- [`Solution1739_BuildingBoxes_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1739_building_boxes/java/Solution1739_BuildingBoxes_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
