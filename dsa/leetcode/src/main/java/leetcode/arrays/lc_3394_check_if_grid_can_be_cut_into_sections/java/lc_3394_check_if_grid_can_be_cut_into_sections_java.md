<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3394 — Check if Grid can be Cut into Sections

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3394** | 🟡 Medium | Array, Sorting | [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach1.java`](./Solution3394_CheckIfGridCanBeCutIntoSections_Approach1.java) · [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach2.java`](./Solution3394_CheckIfGridCanBeCutIntoSections_Approach2.java) · [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach3.java`](./Solution3394_CheckIfGridCanBeCutIntoSections_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-grid-can-be-cut-into-sections/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` representing the dimensions of an `n x n` grid, with the origin at the bottom-left corner of the grid. You are also given a 2D array of coordinates `rectangles`, where `rectangles[i]` is in the form `[start_x, start_y, end_x, end_y]`, representing a rectangle on the grid. Each rectangle is defined as follows:

  * `(start_x, start_y)`: The bottom-left corner of the rectangle.
  * `(end_x, end_y)`: The top-right corner of the rectangle.



**Note** that the rectangles do not overlap. Your task is to determine if it is possible to make **either two horizontal or two vertical cuts** on the grid such that:

  * Each of the three resulting sections formed by the cuts contains **at least** one rectangle.
  * Every rectangle belongs to **exactly** one section.



Return `true` if such cuts can be made; otherwise, return `false`.

**Example 1:**

**Input:** n = 5, rectangles = [[1,0,5,2],[0,2,2,4],[3,2,5,3],[0,4,4,5]]

**Output:** true

**Explanation:**

![](./images/lc_3394_check_if_grid_can_be_cut_into_sections_img1.png)

The grid is shown in the diagram. We can make horizontal cuts at `y = 2` and `y = 4`. Hence, output is true.

**Example 2:**

**Input:** n = 4, rectangles = [[0,0,1,1],[2,0,3,4],[0,2,2,3],[3,0,4,3]]

**Output:** true

**Explanation:**

![](./images/lc_3394_check_if_grid_can_be_cut_into_sections_img2.png)

We can make vertical cuts at `x = 2` and `x = 3`. Hence, output is true.

**Example 3:**

**Input:** n = 4, rectangles = [[0,2,2,4],[1,0,3,2],[2,2,3,4],[3,0,4,2],[3,2,4,4]]

**Output:** false

**Explanation:**

We cannot make two horizontal or two vertical cuts that satisfy the conditions. Hence, output is false.

**Constraints:**

  * `3 <= n <= 10^9`
  * `3 <= rectangles.length <= 10^5`
  * `0 <= rectangles[i][0] < rectangles[i][2] <= n`
  * `0 <= rectangles[i][1] < rectangles[i][3] <= n`
  * No two rectangles overlap.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach1.java`](./Solution3394_CheckIfGridCanBeCutIntoSections_Approach1.java)

```java
import java.util.*;

public class Solution3394_CheckIfGridCanBeCutIntoSections_Approach1 {

    public boolean checkValidCuts(int n, int[][] rectangles) {
        // Try both horizontal and vertical cuts
        return checkCuts(rectangles, 0) || checkCuts(rectangles, 1);
    }

    // Check if valid cuts can be made in a specific dimension
    private boolean checkCuts(int[][] rectangles, int dim) {
        int gapCount = 0;

        // Sort rectangles by their starting coordinate in the given dimension
        Arrays.sort(rectangles, (a, b) -> Integer.compare(a[dim], b[dim]));

        // Track the furthest ending coordinate seen so far
        int furthestEnd = rectangles[0][dim + 2];

        for (int i = 1; i < rectangles.length; i++) {
            int[] rect = rectangles[i];

            // If current rectangle starts after the furthest end we've seen,
            // we found a gap where a cut can be made
            if (furthestEnd <= rect[dim]) {
                gapCount++;
            }

            // Update the furthest ending coordinate
            furthestEnd = Math.max(furthestEnd, rect[dim + 2]);
        }

        // We need at least 2 gaps to create 3 sections
        return gapCount >= 2;
    }
}
```

### 💡 Approach 2: ✔️ Sorting | Python | C++ | Java | JS | C# | Go | Rust | Kotlin | Swift — [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach2.java`](./Solution3394_CheckIfGridCanBeCutIntoSections_Approach2.java)

#### 📝 Explanation

**SUPPORT BY UPVOTING THE POST ⬆️**

**Intuition**

We need to check if we can split the grid into at least two separate sections using either a vertical or horizontal cut. A valid cut means no rectangle connects both sections.

**Approach**

1. **Extract intervals** from rectangles:
    - **X-intervals** for vertical cuts `[x1, x2]`.
    - **Y-intervals** for horizontal cuts `[y1, y2]`.
2. **Sort the intervals** by their start points.
3. **Merge overlapping intervals** while tracking the farthest endpoint `max_end`.
    - If a new interval starts after `max_end`, increment `sections` (indicating separation).
4. If `sections ≥ 2`, return `True`.
5. Apply this check to both **X and Y intervals** and return `True` if either succeeds.

**Complexity**

- Time complexity: `O(n log n)`

- Space complexity: `O(n)`

_Explanation source: [original post](https://leetcode.com/problems/check-if-grid-can-be-cut-into-sections/solutions/6575954/)_

```java
import java.util.*;

public class Solution3394_CheckIfGridCanBeCutIntoSections_Approach2 {
    public boolean checkValidCuts(int n, int[][] rectangles) {
        int[][] xIntervals = new int[rectangles.length][2];
        int[][] yIntervals = new int[rectangles.length][2];

        for (int i = 0; i < rectangles.length; i++) {
            xIntervals[i][0] = rectangles[i][0];
            xIntervals[i][1] = rectangles[i][2];
            yIntervals[i][0] = rectangles[i][1];
            yIntervals[i][1] = rectangles[i][3];
        }

        return check(xIntervals) || check(yIntervals);
    }

    private boolean check(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        
        int sections = 0;
        int maxEnd = intervals[0][1];

        for (int[] interval : intervals) {
            if (maxEnd <= interval[0]) {
                sections++;
            }
            maxEnd = Math.max(maxEnd, interval[1]);
        }

        return sections >= 2;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach3.java`](./Solution3394_CheckIfGridCanBeCutIntoSections_Approach3.java)

#### 📝 Explanation

-----

------

**Intuition**

- We need to determine whether the given rectangles can be divided into at least three separate sections along either the x-axis or y-axis.
- A valid cut exists if we can find at least three **non-overlapping** sections when sorting the rectangles by their **x-coordinates** or **y-coordinates**.
- Sorting helps process the intervals in an ordered manner.

---

**Approach**

1. **Sort the rectangles** by the chosen axis (`x` or `y`).
2. **Iterate through the rectangles** while keeping track of the maximum `end` point.
3. Count how many **non-overlapping** sections exist.
4. If we find at least **three** sections, return `true`.
5. Try both **x-axis** (`axis=0`) and **y-axis** (`axis=1`).
6. Return `true` if at least one of the two axes allows for a valid cut.

---

**Complexity**

- **Time Complexity:** \( O(N \log N) \) due to sorting.
- **Space Complexity:** \( O(1) \), since we only use a few extra variables.

---

---

**Summary**

- **Sorting** is the key to efficiently processing intervals.
- **Time Complexity:** \(O(N \log N)\) due to sorting.
- **Space Complexity:** \(O(1)\), as only a few variables are used.
- Works efficiently for both **x-axis** and **y-axis**.

------

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/check-if-grid-can-be-cut-into-sections/solutions/6576526/)_

```java
import java.util.*;

public class Solution3394_CheckIfGridCanBeCutIntoSections_Approach3 {
    public boolean checkValidCuts(int n, int[][] rectangles) {
        return canCut(rectangles, 0) || canCut(rectangles, 1);
    }

    private boolean canCut(int[][] rectangles, int axis) {
        Arrays.sort(rectangles, Comparator.comparingInt(a -> a[axis]));
        int cuts = 0, previousEnd = -1;

        for (int[] rect : rectangles) {
            int start = rect[axis], end = rect[axis + 2];

            if (start >= previousEnd) cuts++;
            previousEnd = Math.max(previousEnd, end);
            if (cuts >= 3) return true;
        }

        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3394_check_if_grid_can_be_cut_into_sections/java/Solution3394_CheckIfGridCanBeCutIntoSections_Approach1Test.java)
- [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3394_check_if_grid_can_be_cut_into_sections/java/Solution3394_CheckIfGridCanBeCutIntoSections_Approach2Test.java)
- [`Solution3394_CheckIfGridCanBeCutIntoSections_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3394_check_if_grid_can_be_cut_into_sections/java/Solution3394_CheckIfGridCanBeCutIntoSections_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
