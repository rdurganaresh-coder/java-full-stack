<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3588 — Find Maximum Area of a Triangle

### *Bit Manipulation & Math · Array, Hash Table, Math, Greedy, Geometry, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3588** | 🟡 Medium | Array, Hash Table, Math, Greedy, Geometry, Enumeration | [`Solution3588_FindMaximumAreaOfATriangle_Approach1.java`](./Solution3588_FindMaximumAreaOfATriangle_Approach1.java) · [`Solution3588_FindMaximumAreaOfATriangle_Approach2.java`](./Solution3588_FindMaximumAreaOfATriangle_Approach2.java) · [`Solution3588_FindMaximumAreaOfATriangle_Approach3.java`](./Solution3588_FindMaximumAreaOfATriangle_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-maximum-area-of-a-triangle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D array `coords` of size `n x 2`, representing the coordinates of `n` points in an infinite Cartesian plane.

Find **twice** the **maximum** area of a triangle with its corners at _any_ three elements from `coords`, such that at least one side of this triangle is **parallel** to the x-axis or y-axis. Formally, if the maximum area of such a triangle is `A`, return `2 * A`.

If no such triangle exists, return -1.

**Note** that a triangle _cannot_ have zero area.

**Example 1:**

**Input:** coords = [[1,1],[1,2],[3,2],[3,3]]

**Output:** 2

**Explanation:**

![](./images/lc_3588_find_maximum_area_of_a_triangle_img1.png)

The triangle shown in the image has a base 1 and height 2. Hence its area is `1/2 * base * height = 1`.

**Example 2:**

**Input:** coords = [[1,1],[2,2],[3,3]]

**Output:** -1

**Explanation:**

The only possible triangle has corners `(1, 1)`, `(2, 2)`, and `(3, 3)`. None of its sides are parallel to the x-axis or the y-axis.

**Constraints:**

  * `1 <= n == coords.length <= 10^5`
  * `1 <= coords[i][0], coords[i][1] <= 10^6`
  * All `coords[i]` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: C++ | Very Easy To Understand | Beginner Friendly | Clean & Intuitive Solution 🚀 — [`Solution3588_FindMaximumAreaOfATriangle_Approach1.java`](./Solution3588_FindMaximumAreaOfATriangle_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To find the largest triangle with one side parallel to either the X-axis or Y-axis, we realize that such triangles must have at least two points with the same X or Y coordinate. Therefore, we can group points by their X or Y coordinates and look for such combinations.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Group points by X and Y coordinates** using two hash maps (`xMap` and `yMap`).
2. **Collect all unique X and Y values** in separate sets (`allX`, `allY`).
3. For each X-group:
   - If there are at least two Y-values, compute the vertical distance (height of triangle).
   - Combine it with horizontal distances to leftmost and rightmost X to calculate areas.
4. Do the same for each Y-group to consider triangles with horizontal bases.
5. Track the maximum area found.
6. If no valid triangle is found (i.e., no side parallel to X or Y), return `-1`.

**Complexity**

- Time complexity:
$$O(n \log n)$$ due to set operations while grouping coordinates and finding min/max.

- Space complexity:
$$O(n)$$ for storing points in hash maps and sets.

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-area-of-a-triangle/solutions/6869458/)_

```java
import java.util.*;

public class Solution3588_FindMaximumAreaOfATriangle_Approach1 {
    public long maxArea(int[][] coords) {
        int n = coords.length;

        Map<Integer, TreeSet<Integer>> xMap = new HashMap<>();
        Map<Integer, TreeSet<Integer>> yMap = new HashMap<>();
        TreeSet<Integer> allX = new TreeSet<>();
        TreeSet<Integer> allY = new TreeSet<>();

        for (int[] coord : coords) {
            int x = coord[0], y = coord[1];
            xMap.computeIfAbsent(x, k -> new TreeSet<>()).add(y);
            yMap.computeIfAbsent(y, k -> new TreeSet<>()).add(x);
            allX.add(x);
            allY.add(y);
        }

        long ans = Long.MIN_VALUE;

        for (Map.Entry<Integer, TreeSet<Integer>> entry : xMap.entrySet()) {
            int x = entry.getKey();
            TreeSet<Integer> ySet = entry.getValue();
            if (ySet.size() < 2) continue;

            int minY = ySet.first();
            int maxY = ySet.last();
            int base = maxY - minY;

            int minX = allX.first();
            int maxX = allX.last();

            if (minX != x) ans = Math.max(ans, 1L * Math.abs(x - minX) * base);
            if (maxX != x) ans = Math.max(ans, 1L * Math.abs(x - maxX) * base);
        }

        for (Map.Entry<Integer, TreeSet<Integer>> entry : yMap.entrySet()) {
            int y = entry.getKey();
            TreeSet<Integer> xSet = entry.getValue();
            if (xSet.size() < 2) continue;

            int minX = xSet.first();
            int maxX = xSet.last();
            int base = maxX - minX;

            int minY = allY.first();
            int maxY = allY.last();

            if (minY != y) ans = Math.max(ans, 1L * Math.abs(y - minY) * base);
            if (maxY != y) ans = Math.max(ans, 1L * Math.abs(y - maxY) * base);
        }

        return ans == Long.MIN_VALUE ? -1 : ans;
    }
}
```

### 💡 Approach 2: Sorting + Greedy  : O(N*LogN),O(1) — [`Solution3588_FindMaximumAreaOfATriangle_Approach2.java`](./Solution3588_FindMaximumAreaOfATriangle_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(N * LogN)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-area-of-a-triangle/solutions/6873929/)_

```java
import java.util.*;

public class Solution3588_FindMaximumAreaOfATriangle_Approach2 {
   
    long solve(int[][] points,int x){
        Arrays.sort(points,(a,b)->a[x]-b[x]);
        int n = points.length;
        long ans = 0;
        for(int i = 0;i<n;i++){
            long min = points[i][1-x],max= points[i][1-x];
            int j = i+1;
            //greedily select the min and max points such that base is maximized
            while(j<n && points[j][x]==points[i][x]){
                min = Math.min(min,points[j][1-x]);
                max = Math.max(max,points[j][1-x]);
                j++;
            }

            long base = max-min;
            //select the third point as far as possible to increase the area
            //select left far point
            long leftArea = base * Math.abs(points[i][x]-points[0][x]);
            //select the right far point
            long rightArea = base * Math.abs(points[n-1][x]-points[i][x]);
            //update answer with max
            ans = Math.max(ans,Math.max(leftArea,rightArea));
            i = j-1;
        }
        return ans;
    }

    public long maxArea(int[][] coords) {
        //get maxArea base  parallel to Y-axis
        long ans1 = solve(coords,0);
        //get maxArea base parallel to X-axis
        long ans2 = solve(coords,1);
        long maxArea = Math.max(ans1,ans2);
        //return -1 if triangle cannot be formed
        return maxArea==0?-1:maxArea;
    }
}
```

### 💡 Approach 3: JAVA || Using <Integer, TreeSet<Integer>  — [`Solution3588_FindMaximumAreaOfATriangle_Approach3.java`](./Solution3588_FindMaximumAreaOfATriangle_Approach3.java)

```java
import java.util.*;

public class Solution3588_FindMaximumAreaOfATriangle_Approach3 {
    public long maxArea(int[][] coords) {
        HashMap<Integer, TreeSet<Integer>> mapX = new HashMap<>();
        HashMap<Integer, TreeSet<Integer>> mapY = new HashMap<>();

        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
        for (int[] coord : coords) {
            int x = coord[0], y = coord[1];
            mapX.computeIfAbsent(x, set -> new TreeSet<>()).add(y);
            mapY.computeIfAbsent(y, set -> new TreeSet<>()).add(x);

            minX = Math.min(minX, x);
            minY = Math.min(minY, y);
            maxX = Math.max(maxX, x);
            maxY = Math.max(maxY, y);
        }

        long ans = Long.MIN_VALUE;
        // now lest calculate all those whose base is parallel to y Axis
        for (var item : mapX.entrySet()) {
            int key = item.getKey();
            TreeSet<Integer> values = item.getValue();
            if (values.size() <= 1) continue;

            int base = values.getLast() - values.getFirst();
            ans = Math.max(ans, (long) base * Math.abs(key - minX));
            ans = Math.max(ans, (long) base * Math.abs(key - maxX));
        }
        // now for base parallel to x Axis
        for (var item : mapY.entrySet()) {
            int key = item.getKey();
            TreeSet<Integer> values = item.getValue();
            if (values.size() <= 1) continue;

            int base = values.getLast() - values.getFirst();
            ans = Math.max(ans, (long) base * Math.abs(key - minY));
            ans = Math.max(ans, (long) base * Math.abs(key - maxY));
        }

        if (ans == Long.MIN_VALUE || ans == 0) {
            return -1;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3588_FindMaximumAreaOfATriangle_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3588_find_maximum_area_of_a_triangle/java/Solution3588_FindMaximumAreaOfATriangle_Approach1Test.java)
- [`Solution3588_FindMaximumAreaOfATriangle_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3588_find_maximum_area_of_a_triangle/java/Solution3588_FindMaximumAreaOfATriangle_Approach2Test.java)
- [`Solution3588_FindMaximumAreaOfATriangle_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3588_find_maximum_area_of_a_triangle/java/Solution3588_FindMaximumAreaOfATriangle_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
