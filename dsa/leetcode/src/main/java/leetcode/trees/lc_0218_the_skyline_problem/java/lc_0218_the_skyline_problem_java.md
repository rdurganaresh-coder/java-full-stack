<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #218 — The Skyline Problem

### *Trees & Tries · Array, Divide and Conquer, Binary Indexed Tree, Segment Tree, Sweep Line, Sorting, Heap (Priority Queue), Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#218** | 🔴 Hard | Array, Divide and Conquer, Binary Indexed Tree, Segment Tree, Sweep Line, Sorting, Heap (Priority Queue), Ordered Set | [`Solution0218_TheSkylineProblem.java`](./Solution0218_TheSkylineProblem.java) | [Open Problem](https://leetcode.com/problems/the-skyline-problem/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A city's **skyline** is the outer contour of the silhouette formed by all the buildings in that city when viewed from a distance. Given the locations and heights of all the buildings, return _the**skyline** formed by these buildings collectively_.

The geometric information of each building is given in the array `buildings` where `buildings[i] = [left_i, right_i, height_i]`:

  * `left_i` is the x coordinate of the left edge of the `i^th` building.
  * `right_i` is the x coordinate of the right edge of the `i^th` building.
  * `height_i` is the height of the `i^th` building.



You may assume all buildings are perfect rectangles grounded on an absolutely flat surface at height `0`.

The **skyline** should be represented as a list of "key points" **sorted by their x-coordinate** in the form `[[x_1,y_1],[x_2,y_2],...]`. Each key point is the left endpoint of some horizontal segment in the skyline except the last point in the list, which always has a y-coordinate `0` and is used to mark the skyline's termination where the rightmost building ends. Any ground between the leftmost and rightmost buildings should be part of the skyline's contour.

**Note:** There must be no consecutive horizontal lines of equal height in the output skyline. For instance, `[...,[2 3],[4 5],[7 5],[11 5],[12 7],...]` is not acceptable; the three lines of height 5 should be merged into one in the final output as such: `[...,[2 3],[4 5],[12 7],...]`

**Example 1:**

![](./images/lc_0218_the_skyline_problem_img1.jpg)
    
    
    **Input:** buildings = [[2,9,10],[3,7,15],[5,12,12],[15,20,10],[19,24,8]]
    **Output:** [[2,10],[3,15],[7,12],[12,0],[15,10],[20,8],[24,0]]
    **Explanation:**
    Figure A shows the buildings of the input.
    Figure B shows the skyline formed by those buildings. The red points in figure B represent the key points in the output list.
    

**Example 2:**
    
    
    **Input:** buildings = [[0,2,3],[2,5,3]]
    **Output:** [[0,3],[5,0]]
    

**Constraints:**

  * `1 <= buildings.length <= 10^4`
  * `0 <= left_i < right_i <= 2^31 - 1`
  * `1 <= height_i <= 2^31 - 1`
  * `buildings` is sorted by `left_i` in non-decreasing order.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0218_TheSkylineProblem.java`](./Solution0218_TheSkylineProblem.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

\tpublic List<int[]> getSkyline(int[][] buildings) {
\t    List<int[]> result = new ArrayList<>();
\t    List<int[]> height = new ArrayList<>();
\t    for(int[] b:buildings) {
\t        height.add(new int[]{b[0], -b[2]});
\t        height.add(new int[]{b[1], b[2]});
\t    }
\t    Collections.sort(height, (a, b) -> {
\t            if(a[0] != b[0])
\t                return a[0] - b[0];
\t            return a[1] - b[1];
\t    });
\t    Queue<Integer> pq = new PriorityQueue<>((a, b) -> (b - a));
\t    pq.offer(0);
\t    int prev = 0;
\t    for(int[] h:height) {
\t        if(h[1] < 0) {
\t            pq.offer(-h[1]);
\t        } else {
\t            pq.remove(h[1]);
\t        }
\t        int cur = pq.peek();
\t        if(prev != cur) {
\t            result.add(new int[]{h[0], cur});
\t            prev = cur;
\t        }
\t    }
\t    return result;
\t}

_Explanation source: [original post](https://leetcode.com/problems/the-skyline-problem/solutions/61193/)_

```java
import java.util.*;

public class Solution0218_TheSkylineProblem {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0218_TheSkylineProblemTest.java`](../../../../../../test/java/leetcode/trees/lc_0218_the_skyline_problem/java/Solution0218_TheSkylineProblemTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
