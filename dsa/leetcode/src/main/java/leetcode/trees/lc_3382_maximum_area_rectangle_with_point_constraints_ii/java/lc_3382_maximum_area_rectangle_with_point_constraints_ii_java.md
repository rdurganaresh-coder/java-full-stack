<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3382 — Maximum Area Rectangle With Point Constraints II

### *Trees & Tries · Array, Math, Binary Indexed Tree, Segment Tree, Geometry, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3382** | 🔴 Hard | Array, Math, Binary Indexed Tree, Segment Tree, Geometry, Sorting | [`Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1.java`](./Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1.java) · [`Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2.java`](./Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2.java) · [`Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach3.java`](./Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are n points on an infinite plane. You are given two integer arrays `xCoord` and `yCoord` where `(xCoord[i], yCoord[i])` represents the coordinates of the `i^th` point.

Your task is to find the **maximum** area of a rectangle that:

  * Can be formed using **four** of these points as its corners.
  * Does **not** contain any other point inside or on its border.
  * Has its edges **parallel** to the axes.



Return the **maximum area** that you can obtain or -1 if no such rectangle is possible.

**Example 1:**

**Input:** xCoord = [1,1,3,3], yCoord = [1,3,1,3]

**Output:** 4

**Explanation:**

**![Example 1 diagram](./images/lc_3382_maximum_area_rectangle_with_point_constraints_ii_img1.png)**

We can make a rectangle with these 4 points as corners and there is no other point that lies inside or on the border. Hence, the maximum possible area would be 4.

**Example 2:**

**Input:** xCoord = [1,1,3,3,2], yCoord = [1,3,1,3,2]

**Output:** -1

**Explanation:**

**![Example 2 diagram](./images/lc_3382_maximum_area_rectangle_with_point_constraints_ii_img2.png)**

There is only one rectangle possible is with points `[1,1], [1,3], [3,1]` and `[3,3]` but `[2,2]` will always lie inside it. Hence, returning -1.

**Example 3:**

**Input:** xCoord = [1,1,3,3,1,3], yCoord = [1,3,1,3,2,2]

**Output:** 2

**Explanation:**

**![Example 3 diagram](./images/lc_3382_maximum_area_rectangle_with_point_constraints_ii_img3.png)**

The maximum area rectangle is formed by the points `[1,3], [1,2], [3,2], [3,3]`, which has an area of 2. Additionally, the points `[1,1], [1,2], [3,1], [3,2]` also form a valid rectangle with the same area.

**Constraints:**

  * `1 <= xCoord.length == yCoord.length <= 2 * 10^5`
  * `0 <= xCoord[i], yCoord[i] <= 8 * 10^7`
  * All the given points are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution — [`Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1.java`](./Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1.java)

#### 📝 Explanation

**Intuition**

Sweep the columns from left to right. A valid rectangle with left edge at column `x0` and right edge at column `x` must satisfy:

1. **Its vertical edges are empty.** The corners `y1 < y2` must be next to each other in column `x0` and also in column `x`, with no points between them in either column.
2. **Its horizontal edges are empty.** In rows `y1` and `y2`, the most recent point before column `x` must be the one at column `x0`.
3. **Its interior is empty.** No point with `y1 < y < y2` may lie at a column strictly between `x0` and `x`.

So for every pair of adjacent points in the current column, we check whether an earlier column with the same adjacent pair can close a valid rectangle.

**Approach**

Sort the points by `x`, then by `y`, and compress the `y` values. Keep:
- `lastX[y]`: the most recent column that has a point in row `y`.
- `pairLast`: a map from an adjacent pair `(y1, y2)` to the most recent column where those two values were adjacent.
- A segment tree over `y` holding `lastX`, so we can query the largest `x` among rows strictly between `y1` and `y2`. Because we sweep `x` in increasing order, "most recent" is the same as "largest".

For each column `x`, and each pair of adjacent points `(y1, y2)` in it:
- Let `x0 = pairLast[(y1, y2)]` if it exists. The rectangle is valid when
  - `lastX[y1] == x0` and `lastX[y2] == x0` (condition 2), and
  - the largest `lastX` over rows `(y1, y2)` is `< x0` (condition 3).

  Condition 1 holds by construction, because the pair is adjacent in both columns. If all checks pass, update the answer with `(x - x0) * (y2 - y1)`.
- Set `pairLast[(y1, y2)] = x`.

After handling every pair in the column, set `lastX` and the segment tree for each of the column's points. Doing the updates afterwards means the checks only ever see earlier columns.

**Complexity**

- Time complexity:
$$O(n \log n)$$ for sorting, compression, and one segment tree query and update per point.

- Space complexity:
$$O(n)$$.

_Explanation source: [original post](https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-ii/solutions/8606787/)_

```java
import java.util.*;

public class Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1 {
    private int size;
    private int[] tree;

    private void update(int pos, int val) {
        pos += size;
        tree[pos] = val;
        for (pos >>= 1; pos >= 1; pos >>= 1) {
            tree[pos] = Math.max(tree[2 * pos], tree[2 * pos + 1]);
        }
    }

    // Max over [l, r], inclusive; returns -1 for an empty range
    private int query(int l, int r) {
        int res = -1;
        if (l > r) return res;
        for (l += size, r += size + 1; l < r; l >>= 1, r >>= 1) {
            if ((l & 1) == 1) res = Math.max(res, tree[l++]);
            if ((r & 1) == 1) res = Math.max(res, tree[--r]);
        }
        return res;
    }

    public long maxRectangleArea(int[] xCoord, int[] yCoord) {
        int n = xCoord.length;

        // Compress y
        int[] ys = yCoord.clone();
        Arrays.sort(ys);
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || ys[i] != ys[i - 1]) ys[m++] = ys[i];
        }

        // Sort points by x, then y
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> xCoord[a] != xCoord[b]
                ? Integer.compare(xCoord[a], xCoord[b])
                : Integer.compare(yCoord[a], yCoord[b]));

        size = 1;
        while (size < m) size <<= 1;
        tree = new int[2 * size];
        Arrays.fill(tree, -1);

        int[] lastX = new int[m];
        Arrays.fill(lastX, -1);
        HashMap<Long, Integer> pairLast = new HashMap<>();

        long best = -1;
        int i = 0;
        while (i < n) {
            int j = i;
            int x = xCoord[order[i]];
            while (j < n && xCoord[order[j]] == x) j++;

            // Check every adjacent pair in this column
            for (int k = i; k + 1 < j; k++) {
                int y1 = Arrays.binarySearch(ys, 0, m, yCoord[order[k]]);
                int y2 = Arrays.binarySearch(ys, 0, m, yCoord[order[k + 1]]);
                long key = (long) y1 * m + y2;

                Integer x0 = pairLast.get(key);
                if (x0 != null
                        && lastX[y1] == x0 && lastX[y2] == x0
                        && query(y1 + 1, y2 - 1) < x0) {
                    long area = (long) (x - x0) * (ys[y2] - ys[y1]);
                    best = Math.max(best, area);
                }
                pairLast.put(key, x);
            }

            // Record this column's points
            for (int k = i; k < j; k++) {
                int y = Arrays.binarySearch(ys, 0, m, yCoord[order[k]]);
                lastX[y] = x;
                update(y, x);
            }
            i = j;
        }
        return best;
    }
}
```

### 💡 Approach 2: Java | 107 ms | Beats 100% | O(n log n) | Sweep Line + Fenwick Tree    — [`Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2.java`](./Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2.java)

#### 📝 Explanation

**Intuition**

Sort the points by `x`, then by `y`, and sweep from left to right.

A valid vertical side must consist of two consecutive points in the same column. Otherwise, another point would lie on that side. This leaves only O(n) candidate sides to examine.

For each candidate right side, we need to find a matching left side and verify that no other point lies inside or on the rectangle.

A Fenwick tree lets us count processed points within an inclusive y-interval. Save this count when processing a potential left side, then compare it with the count at a matching right side.

The key observation is:

> The count must increase by exactly two: the two corners of the right side.

The implementation also avoids hash tables and point objects by using primitive arrays, packs pairs into `long` values for sorting, and computes Fenwick range sums without traversing the shared portion of two prefix paths.

**Approach**

**1. Compress y-coordinates.**

The Fenwick tree needs the relative order of y-coordinates, while the area calculation needs their original values.

First, pack each y-coordinate together with its original index:

The upper 32 bits contain `y`; the lower 32 bits contain the original index. Sorting this primitive `long[]` orders the entries by `y`, while preserving enough information to assign ranks back to the input points.

A single scan builds two arrays:

`yRankByIndex[i]` - Compressed y-rank of the i-th input point.
`yByRank[r]` - Original y-coordinate corresponding to rank r.

Ranks start at one because Fenwick updates require positive indices. `Integer.MIN_VALUE` is a safe initial sentinel because the problem’s coordinates are nonnegative.

**2. Sort points using packed longs.**

After compression, pack each point as `(x, yRank)`:

Under the problem’s constraints, these packed values are nonnegative. Sorting them produces increasing `x`, then increasing `yRank`.

Since compression preserves order, this is equivalent to sorting by `(x, y)`.

Compression preserves order, but not distance. Rectangle heights must therefore use original values from `yByRank`.

**3. Maintain cumulative counts with a Fenwick tree.**

Insert every point as it is processed:

The tree stores frequencies, so multiple points at the same y-coordinate are counted separately.

A range query returns the number of processed points within an inclusive y-interval. Points from earlier columns remain in the tree; comparing two snapshots eliminates their contribution.

**4. Validate rectangles using the difference between snapshots.**

Suppose a vertical segment at `x = L` has endpoints at `bottomY` and `topY`. Immediately after inserting its upper endpoint, save the count of insertions for that interval.

Later, process a matching segment at `x = R`.

Because each column is processed in increasing y-order, both snapshots include every point in their respective columns within `[bottomY, topY]`. Their difference therefore counts exactly the points satisfying:

$$
L < x \le R,\qquad bottomY \le y \le topY
$$

The two left corners were already included in the earlier snapshot. The only new points allowed are the two right corners:

Any additional point inside the rectangle or on its horizontal borders would increase the difference beyond two.

The vertical sides are clear because their endpoints are consecutive points in their columns.

The current point is inserted before the query so that both right corners contribute to the expected `+ 2`.

**5. Store previous segments using arrays.**

For each upper y-rank, maintain:

`maxX[r]` - Latest processed x-coordinate at rank r.
`prevYRank[r]` - Lower rank of the latest vertical segment ending at rank r.
`prevInsertions[r]` - Saved interval count for that segment.

The lower endpoints must match, and the count must increase by two:

Only the latest vertical segment for a given upper y-coordinate can be relevant. If a newer segment shares that upper endpoint, its upper point blocks any rectangle using an older segment: it would lie on the top border.

An intervening point at the upper y-coordinate might also appear without forming a vertical segment. It still contributes an extra insertion, causing the `+ 2` check to fail.

Therefore, whenever the check succeeds, `maxX[yRank]` is the x-coordinate of the saved left side, and the width is:

The saved lower endpoint and insertion count are updated together, only when a vertical segment exists. This keeps both values associated with the same interval and snapshot.

**6. Compute range sums without traversing the common prefix-path suffix.**

A conventional Fenwick range query calculates:

Both prefix traversals may eventually reach the same node. From that point onward, their contributions are identical and cancel.

Instead, traverse the two paths together, always advancing the larger index:

Throughout the loop, the following invariant holds:

$$
\text{range sum}
=
sum + prefixSum(right) - prefixSum(left)
$$

When `left == right`, the remaining prefix difference is zero, so the accumulated sum is the answer.

For example, querying `[13, 15]` normally follows these paths:

- Right prefix: `15 → 14 → 12 → 8 → 0`.
- Left prefix: `12 → 8 → 0`.

The contributions from nodes `12` and `8` cancel. The combined traversal reads only:

This avoids shared node reads and loop iterations while keeping the same logarithmic worst-case complexity.

**Why every valid rectangle is found.**

Every valid rectangle has consecutive endpoints on both vertical sides. Its left side is saved when encountered, and its right side is eventually examined.

No intervening point can share the upper endpoint’s y-coordinate, since that would place a point on the top border. Thus, the relevant saved segment remains available.

Exactly the two right corners are added within the interval, so the endpoint check and the `+ 2` check both succeed.

**Complexity**

Let n be the number of points and m be the number of distinct y-coordinates.

- **Time complexity:** $$O(n \log n)$$

  Two primitive-array sorts take O(n log n). The sweep performs one Fenwick update per point and at most one range query per consecutive pair, taking O(n log m). Since m ≤ n, the total is O(n log n).

- **Space complexity:** $$O(n)$$

  The packed arrays, coordinate-compression arrays, per-rank state, and Fenwick tree all use linear auxiliary space.

_Explanation source: [original post](https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-ii/solutions/8591058/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2 {
    public long maxRectangleArea(int[] xCoord, int[] yCoord) {
        int[] yRankByIndex = new int[yCoord.length];
        int[] yByRank = new int[yCoord.length + 1];
        int maxYRank = this.calculateYRanks(yCoord, yRankByIndex, yByRank);

        long[] points = this.getSortedPoints(xCoord, yRankByIndex);

        FenwickTree fenwickTree = new FenwickTree(maxYRank);
        int[] maxX = new int[maxYRank + 1];
        int[] prevYRank = new int[maxYRank + 1];
        int[] prevInsertions = new int[maxYRank + 1];

        long maxArea = -1;
        long prevPoint = points[0];
        int prevPointYRank = (int) prevPoint;

        fenwickTree.increment(prevPointYRank);
        maxX[prevPointYRank] = (int) (prevPoint >> 32);

        for (int i = 1; i < points.length; i++) {
            int prevPointX = (int) (prevPoint >> 32);
            int prevPointY = yByRank[prevPointYRank];

            int x = (int) (points[i] >> 32);
            int yRank = (int) points[i];

            fenwickTree.increment(yRank);

            if (prevPointX == x) {
                int currentInsertions = fenwickTree.rangeSum(prevPointYRank, yRank);

                if (prevYRank[yRank] == prevPointYRank && currentInsertions == prevInsertions[yRank] + 2) {
                    long area = (long) (yByRank[yRank] - prevPointY) * (x - maxX[yRank]);
                    maxArea = Math.max(area, maxArea);
                }

                prevYRank[yRank] = prevPointYRank;
                prevInsertions[yRank] = currentInsertions;
            }

            maxX[yRank] = x;
            prevPointYRank = yRank;
            prevPoint = points[i];
        }

        return maxArea;
    }

    private int calculateYRanks(int[] yCoord, int[] yRankByIndex, int[] yByRank) {
        long[] sortedYs = new long[yCoord.length];

        for (int i = 0; i < yCoord.length; i++) {
            sortedYs[i] = ((long) yCoord[i] << 32) | i;
        }
        Arrays.sort(sortedYs);

        int yRank = 0;
        yByRank[0] = Integer.MIN_VALUE;

        for (long sortedY : sortedYs) {
            int y = (int) (sortedY >> 32);

            if (y != yByRank[yRank]) {
                yByRank[++yRank] = y;
            }

            yRankByIndex[(int) sortedY] = yRank;
        }

        return yRank;
    }

    private long[] getSortedPoints(int[] xCoord, int[] yRankByIndex) {
        long[] points = new long[xCoord.length];

        for (int i = 0; i < xCoord.length; i++) {
            points[i] = ((long) xCoord[i] << 32) | yRankByIndex[i];
        }
        Arrays.sort(points);

        return points;
    }

    private static class FenwickTree {
        private final int[] tree;

        public FenwickTree(int n) {
            tree = new int[n + 1];
        }

        public void increment(int i) {
            while (i < tree.length) {
                tree[i]++;
                i += i & -i;
            }
        }

        public int rangeSum(int from, int to) {
            int left = from - 1;
            int right = to;
            int sum = 0;

            while (left != right) {
                if (right > left) {
                    sum += tree[right];
                    right -= right & -right;
                } else {
                    sum -= tree[left];
                    left -= left & -left;
                }
            }

            return sum;
        }
    }
}
```

### 💡 Approach 3: 3382. Maximum Area Rectangle With Point Constraints II — [`Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach3.java`](./Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-ii/solutions/6197822/)_

```java
import java.util.*;

public class Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach3 {
    public long maxRectangleArea(int[] xCoord, int[] yCoord) {
        int n = xCoord.length;

        TreeMap<Integer, List<Integer>> xMap = new TreeMap<>();
        for (int i = 0; i < n; i++) {
            xMap.putIfAbsent(xCoord[i], new ArrayList<>());
            xMap.get(xCoord[i]).add(yCoord[i]);
        }

        Map<String, int[]> coordinatePairMap = new HashMap<>();
        for (Map.Entry<Integer, List<Integer>> entry : xMap.entrySet()) {
            int x = entry.getKey();
            List<Integer> yList = entry.getValue();
            Collections.sort(yList);
            for (int i = 0; i < yList.size() - 1; i++) {
                coordinatePairMap.put(x + "_" + yList.get(i), new int[]{x, yList.get(i + 1)});
            }
        }

        Map<Integer, Integer> yxMap = new HashMap<>();
        TreeSet<Integer> sortedY = new TreeSet<>();
        long result = -1;
        for (Map.Entry<Integer, List<Integer>> entry : xMap.entrySet()) {
            int x = entry.getKey();
            List<Integer> yList = entry.getValue();
            for (int i = 0; i < yList.size() - 1; i++) {
                int y1 = yList.get(i);
                int y2 = yList.get(i + 1);
                if (sortedY.contains(y1)) {
                    int prevX = yxMap.get(y1);
                    String key = prevX + "_" + y1;
                    if (coordinatePairMap.containsKey(key) && coordinatePairMap.get(key)[1] == y2) {
                        result = Math.max(result, (long) (y2 - y1) * (x - prevX));
                    }
                }
            }

            for (int y : yList) {
                while (!sortedY.isEmpty()) {
                    Integer remY = sortedY.floor(y);
                    if (remY == null) {
                        break;
                    }
                    int remX = yxMap.get(remY);
                    String key = remX + "_" + remY;
                    if (coordinatePairMap.containsKey(key) && coordinatePairMap.get(key)[1] >= y) {
                        sortedY.remove(remY);
                    } else {
                        break;
                    }
                }
            }
            for (int i = 0; i < yList.size() - 1; i++) {
                sortedY.add(yList.get(i));
                yxMap.put(yList.get(i), x);
            }
        }
        return result;

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3382_maximum_area_rectangle_with_point_constraints_ii/java/Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1Test.java)
- [`Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3382_maximum_area_rectangle_with_point_constraints_ii/java/Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2Test.java)
- [`Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3382_maximum_area_rectangle_with_point_constraints_ii/java/Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
