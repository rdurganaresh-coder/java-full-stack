<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #223 — Rectangle Area

### *Bit Manipulation & Math · Math, Geometry*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#223** | 🟡 Medium | Math, Geometry | [`Solution0223_RectangleArea.java`](./Solution0223_RectangleArea.java) | [Open Problem](https://leetcode.com/problems/rectangle-area/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the coordinates of two **rectilinear** rectangles in a 2D plane, return _the total area covered by the two rectangles_.

The first rectangle is defined by its **bottom-left** corner `(ax1, ay1)` and its **top-right** corner `(ax2, ay2)`.

The second rectangle is defined by its **bottom-left** corner `(bx1, by1)` and its **top-right** corner `(bx2, by2)`.

**Example 1:**

![Rectangle Area](./images/lc_0223_rectangle_area_img1.png)
    
    
    **Input:** ax1 = -3, ay1 = 0, ax2 = 3, ay2 = 4, bx1 = 0, by1 = -1, bx2 = 9, by2 = 2
    **Output:** 45
    

**Example 2:**
    
    
    **Input:** ax1 = -2, ay1 = -2, ax2 = 2, ay2 = 2, bx1 = -2, by1 = -2, bx2 = 2, by2 = 2
    **Output:** 16
    

**Constraints:**

  * `-10^4 <= ax1 <= ax2 <= 10^4`
  * `-10^4 <= ay1 <= ay2 <= 10^4`
  * `-10^4 <= bx1 <= bx2 <= 10^4`
  * `-10^4 <= by1 <= by2 <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: CPP/ JAVA ||🫅Geometry ||👍100% beats ||😊easy to understand — [`Solution0223_RectangleArea.java`](./Solution0223_RectangleArea.java)

#### 📝 Explanation

**Intuition**

The problem asks us to find the **total area covered** by two rectangles on a 2D plane. A key observation is that if the rectangles **overlap**, their intersection area should only be **counted once** in the total area. Thus, we need to:
1. Compute the area of both rectangles separately.
2. Subtract the **overlapping area** if there is any.

---
**Approach**

1. **Area of Rectangles**: Use the standard formula:
   `Area = (right - left) * (top - bottom)`
2. **Intersection Area**:
   - Compute the **width** of the overlapping region: `max(0, min(ax2, bx2) - max(ax1, bx1))`
   - Compute the **height** of the overlapping region: `max(0, min(ay2, by2) - max(ay1, by1))`
   - Multiply width and height to get the overlapping area.
3. Subtract the overlapping area from the sum of the two individual areas.

---
**Complexity**

- **Time complexity**: $$O(1)$$
  All operations are done in constant time.

- **Space complexity**: $$O(1)$$
  No extra space used apart from a few variables.

---

---

_Explanation source: [original post](https://leetcode.com/problems/rectangle-area/solutions/6761793/)_

```java
import java.util.*;

public class Solution0223_RectangleArea {
    public int computeArea(int ax1, int ay1, int ax2, int ay2,
                           int bx1, int by1, int bx2, int by2) {
        int area1 = (ax2 - ax1) * (ay2 - ay1);
        int area2 = (bx2 - bx1) * (by2 - by1);

        int widthOverlap = Math.max(0, Math.min(ax2, bx2) - Math.max(ax1, bx1));
        int heightOverlap = Math.max(0, Math.min(ay2, by2) - Math.max(ay1, by1));
        int overlapArea = widthOverlap * heightOverlap;

        return area1 + area2 - overlapArea;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0223_RectangleAreaTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0223_rectangle_area/java/Solution0223_RectangleAreaTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
