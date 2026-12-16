<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1465 — Maximum Area of a Piece of Cake After Horizontal and Vertical Cuts

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1465** | 🟡 Medium | Array, Greedy, Sorting | [`Solution1465_MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCuts.java`](./Solution1465_MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCuts.java) | [Open Problem](https://leetcode.com/problems/maximum-area-of-a-piece-of-cake-after-horizontal-and-vertical-cuts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a rectangular cake of size `h x w` and two arrays of integers `horizontalCuts` and `verticalCuts` where:

  * `horizontalCuts[i]` is the distance from the top of the rectangular cake to the `i^th` horizontal cut and similarly, and
  * `verticalCuts[j]` is the distance from the left of the rectangular cake to the `j^th` vertical cut.



Return _the maximum area of a piece of cake after you cut at each horizontal and vertical position provided in the arrays_ `horizontalCuts` _and_ `verticalCuts`. Since the answer can be a large number, return this **modulo** `10^9 + 7`.

**Example 1:**

![](./images/lc_1465_maximum_area_of_a_piece_of_cake_after_horizontal_and_vertical_img1.png)
    
    
    **Input:** h = 5, w = 4, horizontalCuts = [1,2,4], verticalCuts = [1,3]
    **Output:** 4 
    **Explanation:** The figure above represents the given rectangular cake. Red lines are the horizontal and vertical cuts. After you cut the cake, the green piece of cake has the maximum area.
    

**Example 2:**

![](./images/lc_1465_maximum_area_of_a_piece_of_cake_after_horizontal_and_vertical_img2.png)
    
    
    **Input:** h = 5, w = 4, horizontalCuts = [3,1], verticalCuts = [1]
    **Output:** 6
    **Explanation:** The figure above represents the given rectangular cake. Red lines are the horizontal and vertical cuts. After you cut the cake, the green and yellow pieces of cake have the maximum area.
    

**Example 3:**
    
    
    **Input:** h = 5, w = 4, horizontalCuts = [3], verticalCuts = [3]
    **Output:** 9
    

**Constraints:**

  * `2 <= h, w <= 10^9`
  * `1 <= horizontalCuts.length <= min(h - 1, 10^5)`
  * `1 <= verticalCuts.length <= min(w - 1, 10^5)`
  * `1 <= horizontalCuts[i] < h`
  * `1 <= verticalCuts[i] < w`
  * All the elements in `horizontalCuts` are distinct.
  * All the elements in `verticalCuts` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1465_MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCuts.java`](./Solution1465_MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCuts.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

The trick to this problem is realizing that if the horizontal slices and vertical slices are perpendicular, then all vertical slices cross all horizontal slices. This means that we just need to find the largest of each, and the cross-section should be the largest slice.

To find the largest slice of each, we need to first **sort** the horizontal cuts (**hc**) and vertical cuts (**vc**), then iterate through both sets and keep track of the maximum difference found between two consecutive cuts (**maxh**, **maxv**). We need to not forget to include the two end cuts, which are found using **0** and **h**/**w**, as well.

Once we have the largest difference for both, we can just **return** the product of these two numbers, **modulo 1e9+7**.

 - _**Time Complexity: O(N * log(N) + M * log(M))**  where **N** is the length of **hc** and **M** is the length of **vc**_
 - _**Space Complexity: O(1)**_

---

**Javascript Code**

---

**Python Code**

---

**Java Code**

---

**C++ Code**

_Explanation source: [original post](https://leetcode.com/problems/maximum-area-of-a-piece-of-cake-after-horizontal-and-vertical-cuts/solutions/1248591/)_

```java
import java.util.*;

public class Solution1465_MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCuts {
    public int maxArea(int h, int w, int[] horizontalCuts, int[] verticalCuts) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1465_MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCutsTest.java`](../../../../../../test/java/leetcode/arrays/lc_1465_maximum_area_of_a_piece_of_cake_after_horizontal_and_vertical/java/Solution1465_MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCutsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
