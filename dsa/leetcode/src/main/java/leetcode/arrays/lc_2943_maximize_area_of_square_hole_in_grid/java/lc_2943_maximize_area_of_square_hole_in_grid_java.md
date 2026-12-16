<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2943 — Maximize Area of Square Hole in Grid

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2943** | 🟡 Medium | Array, Sorting | [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1.java`](./Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1.java) · [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2.java`](./Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2.java) · [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach3.java`](./Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-area-of-square-hole-in-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the two integers, `n` and `m` and two integer arrays, `hBars` and `vBars`. The grid has `n + 2` horizontal and `m + 2` vertical bars, creating 1 x 1 unit cells. The bars are indexed starting from `1`.

You can **remove** some of the bars in `hBars` from horizontal bars and some of the bars in `vBars` from vertical bars. Note that other bars are fixed and cannot be removed.

Return an integer denoting the **maximum area** of a _square-shaped_ hole in the grid, after removing some bars (possibly none).

**Example 1:**

![](./images/lc_2943_maximize_area_of_square_hole_in_grid_img1.png)

**Input:** n = 2, m = 1, hBars = [2,3], vBars = [2]

**Output:** 4

**Explanation:**

The left image shows the initial grid formed by the bars. The horizontal bars are `[1,2,3,4]`, and the vertical bars are `[1,2,3]`.

One way to get the maximum square-shaped hole is by removing horizontal bar 2 and vertical bar 2.

**Example 2:**

![](./images/lc_2943_maximize_area_of_square_hole_in_grid_img2.png)

**Input:** n = 1, m = 1, hBars = [2], vBars = [2]

**Output:** 4

**Explanation:**

To get the maximum square-shaped hole, we remove horizontal bar 2 and vertical bar 2.

**Example 3:**

![](./images/lc_2943_maximize_area_of_square_hole_in_grid_img3.png)

**Input:** n = 2, m = 3, hBars = [2,3], vBars = [2,4]

**Output:** 4

**Explanation:**

One way to get the maximum square-shaped hole is by removing horizontal bar 3, and vertical bar 4.

**Constraints:**

  * `1 <= n <= 10^9`
  * `1 <= m <= 10^9`
  * `1 <= hBars.length <= 100`
  * `2 <= hBars[i] <= n + 1`
  * `1 <= vBars.length <= 100`
  * `2 <= vBars[i] <= m + 1`
  * All values in `hBars` are distinct.
  * All values in `vBars` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1.java`](./Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1.java)

```java
import java.util.*;

public class Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1 {

    public int maximizeSquareHoleArea(int n, int m, int[] hBars, int[] vBars) {
        Arrays.sort(hBars);
        Arrays.sort(vBars);
        int hmax = 1;
        int vmax = 1;
        int hcur = 1;
        int vcur = 1;
        for (int i = 1; i < hBars.length; i++) {
            if (hBars[i] == hBars[i - 1] + 1) {
                hcur++;
            } else {
                hcur = 1;
            }
            hmax = Math.max(hmax, hcur);
        }
        for (int i = 1; i < vBars.length; i++) {
            if (vBars[i] == vBars[i - 1] + 1) {
                vcur++;
            } else {
                vcur = 1;
            }
            vmax = Math.max(vmax, vcur);
        }
        int side = Math.min(hmax, vmax) + 1;
        return side * side;
    }
}
```

### 💡 Approach 2: B K's Solution (Happy Pongal Tamil Nanbargale❤️) — [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2.java`](./Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2.java)

#### 📝 Explanation

**Intuition**

Remove continuous bars to get maximum area.

**Approach**

1. Sort the arrays
2. See the maximum count of continuous numbers in both horizontal and vertical bars
3. Take the minimum count from both
4. We know that removing one bar make the size by 2 units
5. To get area square the count [Area of a square = side * side]

**Complexity**

- Time complexity:
**O(nlogn + mlogm)**

- Space complexity:
**O(1)**

_Explanation source: [original post](https://leetcode.com/problems/maximize-area-of-square-hole-in-grid/solutions/7495860/)_

```java
import java.util.*;

public class Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2 {
    private int maxLen(int[] Bars) {
        int count = 2, length = 2;
        for(int i = 1; i < Bars.length; i++) {
            if(Bars[i] - Bars[i-1] == 1) count++;
            else count = 2;
            length = Math.max(length, count);
        }
        return length;
    }
    public int maximizeSquareHoleArea(int n, int m, int[] hBars, int[] vBars) {
        Arrays.sort(hBars);
        Arrays.sort(vBars);
        int side = Math.min(maxLen(hBars), maxLen(vBars));
        return side * side; 
    }
}
```

### 💡 Approach 3: ✅Beats 100% || Easiest Explanation to logic with Visualisation || C++ , Java — [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach3.java`](./Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- First thought is to try remove a bar or two and find what does it change, so if you remove `hBar 2`, we notice that there would be `4` cells with area of `2` each. for example `hbar = 2,3,4 and vBar = 2,3`.

-   But what we need is a square and not a rectangle, the only way to make these rectangles into a square is by removing a vertical bar.
- So now if we remove any of the vertical bar, we'll get a `2 x 2` i.e a cell of area 4.
- Similarly, consider removing `hBars 2 and 3` like below

- We'll now have 4 cells of area 3 each, but if need to make a square out of this, we need to remove atleast `2 vBars` so that we can make a square of `3 x 3`.
- But we have to remove consecutive `vBars` since removing 2 and 4 won't work as that would give us two cells of `3 x 2` area.
- Through this we can infer that `we need to find length of longest consecutive sequence of bars that can be removed from both arrays`.
- So lets say we have this length of longest consecutive sequence as `3 and 2`, we can then have the largest square of `3 x 3`. So we'll take minimum of both lengths i.e 2 and add one to it to get the length of side of square.
- **Why did we add 1?** because if we remove 1 bar we give rise to 2 area cells, if we remove 2 bars we give rise to 3 area cells and so on, so removing n bars would give us a cell of area n + 1.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Initialise the variables.
- Sort the `hBars` and `vBars` array so we can find longest consecutive sequence.
- Iterate over both the arrays and find the `length of current sequence`.
- If its greater than `previous max`, update `max`, else make `temp = 1`.
- Lastly find the length of minimum longest consecutive sequence of both arrays and `add one`.
- Our square area is **`squareLen * squareLen`**
**Complexity**

- Time complexity: **O(H log H + V log V)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Space complexity: **O(1)**

_Explanation source: [original post](https://leetcode.com/problems/maximize-area-of-square-hole-in-grid/solutions/7495429/)_

```java
import java.util.*;

public class Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach3 {
    public int maximizeSquareHoleArea(int n, int m, int[] hBars, int[] vBars) {
        int maxConsecutiveHBars = 1;
        int maxConsecutiveVBars = 1;

        Arrays.sort(hBars);
        Arrays.sort(vBars);

        int hLength = hBars.length;
        int vLength = vBars.length;

        int tempH = 1;
        int tempV = 1;

        for (int i = 1; i < Math.max(hLength, vLength); i++) {

            if (i < hLength && hBars[i] - hBars[i - 1] == 1) {
                tempH++;
            } else if (i < hLength) {
                maxConsecutiveHBars = Math.max(maxConsecutiveHBars, tempH);
                tempH = 1;
            }

            if (i < vLength && vBars[i] - vBars[i - 1] == 1) {
                tempV++;
            } else if (i < vLength) {
                maxConsecutiveVBars = Math.max(maxConsecutiveVBars, tempV);
                tempV = 1;
            }
        }

        maxConsecutiveHBars = Math.max(maxConsecutiveHBars, tempH);
        maxConsecutiveVBars = Math.max(maxConsecutiveVBars, tempV);

        int squareLen = Math.min(maxConsecutiveHBars, maxConsecutiveVBars) + 1;

        return squareLen * squareLen;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2943_maximize_area_of_square_hole_in_grid/java/Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1Test.java)
- [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2943_maximize_area_of_square_hole_in_grid/java/Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2Test.java)
- [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2943_maximize_area_of_square_hole_in_grid/java/Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
