<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3454 — Separate Squares II

### *Trees & Tries · Array, Binary Search, Segment Tree, Sweep Line*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3454** | 🔴 Hard | Array, Binary Search, Segment Tree, Sweep Line | [`Solution3454_SeparateSquaresIi_Approach1.java`](./Solution3454_SeparateSquaresIi_Approach1.java) · [`Solution3454_SeparateSquaresIi_Approach2.java`](./Solution3454_SeparateSquaresIi_Approach2.java) · [`Solution3454_SeparateSquaresIi_Approach3.java`](./Solution3454_SeparateSquaresIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/separate-squares-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `squares`. Each `squares[i] = [x_i, y_i, l_i]` represents the coordinates of the bottom-left point and the side length of a square parallel to the x-axis.

Find the **minimum** y-coordinate value of a horizontal line such that the total area covered by squares above the line _equals_ the total area covered by squares below the line.

Answers within `10^-5` of the actual answer will be accepted.

**Note** : Squares **may** overlap. Overlapping areas should be counted **only once** in this version.

**Example 1:**

**Input:** squares = [[0,0,1],[2,2,1]]

**Output:** 1.00000

**Explanation:**

![](./images/lc_3454_separate_squares_ii_img1.png)

Any horizontal line between `y = 1` and `y = 2` results in an equal split, with 1 square unit above and 1 square unit below. The minimum y-value is 1.

**Example 2:**

**Input:** squares = [[0,0,2],[1,1,1]]

**Output:** 1.00000

**Explanation:**

![](./images/lc_3454_separate_squares_ii_img2.png)

Since the blue square overlaps with the red square, it will not be counted again. Thus, the line `y = 1` splits the squares into two equal parts.

**Constraints:**

  * `1 <= squares.length <= 5 * 10^4`
  * `squares[i] = [x_i, y_i, l_i]`
  * `squares[i].length == 3`
  * `0 <= x_i, y_i <= 10^9`
  * `1 <= l_i <= 10^9`
  * The total area of all the squares will not exceed `10^15`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3454_SeparateSquaresIi_Approach1.java`](./Solution3454_SeparateSquaresIi_Approach1.java)

```java
import java.util.*;

class SegmentTree {

    private int[] count;
    private int[] covered;
    private int[] xs;
    private int n;

    public SegmentTree(int[] xs_) {
        xs = xs_;
        n = xs.length - 1;
        count = new int[4 * n];
        covered = new int[4 * n];
    }

    private void modify(
        int qleft,
        int qright,
        int qval,
        int left,
        int right,
        int pos
    ) {
        if (xs[right + 1] <= qleft || xs[left] >= qright) {
            return;
        }
        if (qleft <= xs[left] && xs[right + 1] <= qright) {
            count[pos] += qval;
        } else {
            int mid = (left + right) / 2;
            modify(qleft, qright, qval, left, mid, pos * 2 + 1);
            modify(qleft, qright, qval, mid + 1, right, pos * 2 + 2);
        }

        if (count[pos] > 0) {
            covered[pos] = xs[right + 1] - xs[left];
        } else {
            if (left == right) {
                covered[pos] = 0;
            } else {
                covered[pos] = covered[pos * 2 + 1] + covered[pos * 2 + 2];
            }
        }
    }

    public void update(int qleft, int qright, int qval) {
        modify(qleft, qright, qval, 0, n - 1, 0);
    }

    public int query() {
        return covered[0];
    }
}

public class Solution3454_SeparateSquaresIi_Approach1 {

    public double separateSquares(int[][] squares) {
        // save events: (y-coordinate, type, left boundary, right boundary)
        List<int[]> events = new ArrayList<>();
        Set<Integer> xsSet = new TreeSet<>();

        for (int[] sq : squares) {
            int x = sq[0];
            int y = sq[1];
            int l = sq[2];
            int xr = x + l;
            events.add(new int[] { y, 1, x, xr });
            events.add(new int[] { y + l, -1, x, xr });
            xsSet.add(x);
            xsSet.add(xr);
        }

        // sort events by y-coordinate
        events.sort((a, b) -> Integer.compare(a[0], b[0]));
        // discrete coordinates
        int[] xs = xsSet.stream().mapToInt(i -> i).toArray();
        // initialize the segment tree
        SegmentTree segTree = new SegmentTree(xs);

        List<Long> psum = new ArrayList<>();
        List<Integer> widths = new ArrayList<>();
        Long totalArea = 0L;
        int prev = events.get(0)[0];

        // scan: calculate total area and record intermediate states
        for (int[] event : events) {
            int y = event[0];
            int delta = event[1];
            int xl = event[2];
            int xr = event[3];
            int len = segTree.query();
            totalArea += (long) len * (y - prev);
            segTree.update(xl, xr, delta);
            // record prefix sums and widths
            psum.add(totalArea);
            widths.add(segTree.query());
            prev = y;
        }

        // calculate the target area (half rounded up)
        long target = (long) (totalArea + 1) / 2;
        // binary search
        int i = binarySearch(psum, target);
        double area = psum.get(i);
        // get the corresponding area, width, and height
        int width = widths.get(i);
        int height = events.get(i)[0];

        return height + (totalArea - area * 2) / (width * 2.0);
    }

    private int binarySearch(List<Long> list, long target) {
        int left = 0;
        int right = list.size() - 1;
        int result = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) < target) {
                result = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }
}
```

### 💡 Approach 2: ✅Simplified solution with explanation || C++ , Java — [`Solution3454_SeparateSquaresIi_Approach2.java`](./Solution3454_SeparateSquaresIi_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- Imagine a horizontal line moving upward along the `y-axis`, like a scanner.
- The shape of the `"union of squares"` only changes when we hit a specific event: either the bottom edge of a new square appears, or the top edge of an existing square ends.
- Between two consecutive events `(say y1 and y2)`, the cross-section of the squares on the `x-axis` is constant. This creates a uniform horizontal "`strip`."
- If we calculate the area of these strips one by one, we can accumulate the total area. Once we know the total, we can find exactly where the "Half Area" point lies.
**Approach**

<!-- Describe your approach to solving the problem. -->
- We use a **Sweep Line Algorithm **along the y-axis combined with Interval Union on the x-axis.
- **Events Creation:** For every square `[x, y, l]`, we create two events:
    - `OPEN` at y: Add the x-interval `[x, x + l]` to our active list.
    - `CLOSE` at y + l: Remove the x-interval `[x, x + l]` from our active list.
- **Sorting**: Sort all events by their y-coordinate. This dictates the order our "scanner" moves.
- **The Sweep (Bottom to Top):**
    - Maintain a list of active_intervals.
    - Move from `prev_y to current_y`.
    - **Calculate Strip Area**: The width of the strip is the Union Length of all currently active x-intervals. The height is current_y - prev_y.
    - Store this strip's data: `(start_y, height, union_width)`.
    - Update active_intervals (add or remove intervals) for the next step.
- Find the Split:
    - **Calculate Half Area** = `Total Area / 2`.
    - Iterate through our stored strips. Keep adding strip areas to a running total.
    - When adding a strip causes us to cross the Half Area threshold, the answer is inside that strip.
- **Interpolate**: `Answer = strip_start_y + (Missing Area / strip_width)`.

**Sweep Line Algorithm**

https://share.google/aimode/IppHq53HxpfgS5DW6
**Time complexity**

- **Sorting events**: O(n log n)
    - For each event, computing union of active intervals: O(n log n) in worst case
    - **Overall**: O(n² log n) in the worst case
- **Space complexity**: O(n)

_Explanation source: [original post](https://leetcode.com/problems/separate-squares-ii/solutions/7493033/)_

```java
import java.util.*;

public class Solution3454_SeparateSquaresIi_Approach2 {
    // Helper class to represent active X-intervals
    private static class Interval implements Comparable<Interval> {
        int start, end;
        
        Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }
        
        // Needed for sort
        public int compareTo(Interval other) {
            if (this.start != other.start) return Integer.compare(this.start, other.start);
            return Integer.compare(this.end, other.end);
        }

        // Needed for removing specific objects from ArrayList
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Interval interval = (Interval) o;
            return start == interval.start && end == interval.end;
        }
    }

    // Helper class for Sweep Line events
    private static class Event implements Comparable<Event> {
        int y;
        int type; // 1 for start, -1 for end
        int xStart, xEnd;

        Event(int y, int type, int xStart, int xEnd) {
            this.y = y;
            this.type = type;
            this.xStart = xStart;
            this.xEnd = xEnd;
        }

        public int compareTo(Event other) {
            return Integer.compare(this.y, other.y);
        }
    }

    public double separateSquares(int[][] squares) {
        List<Event> sweepEvents = new ArrayList<>();
        for (int[] sq : squares) {
            int x = sq[0];
            int y = sq[1];
            int l = sq[2];
            sweepEvents.add(new Event(y, 1, x, x + l));
            sweepEvents.add(new Event(y + l, -1, x, x + l));
        }

        Collections.sort(sweepEvents);

        List<Interval> activeIntervals = new ArrayList<>();
        // Store strips as: [y_bottom, height, union_width]
        List<double[]> processedStrips = new ArrayList<>();
        
        double totalArea = 0;
        int prevY = sweepEvents.get(0).y;

        for (Event event : sweepEvents) {
            // Process the gap (strip) between the previous event and this one
            if (event.y > prevY) {
                double unionWidth = getUnionWidth(activeIntervals);
                double height = (double) event.y - prevY;
                
                if (unionWidth > 0) {
                    processedStrips.add(new double[]{prevY, height, unionWidth});
                    totalArea += height * unionWidth;
                }
            }

            // Update active intervals list
            Interval currentInterval = new Interval(event.xStart, event.xEnd);
            if (event.type == 1) {
                activeIntervals.add(currentInterval);
            } else {
                activeIntervals.remove(currentInterval);
            }
            
            prevY = event.y;
        }

        // Second Pass: Find the split point
        double targetArea = totalArea / 2.0;
        double accumulatedArea = 0;

        for (double[] strip : processedStrips) {
            double bottomY = strip[0];
            double height = strip[1];
            double width = strip[2];
            double stripArea = height * width;

            if (accumulatedArea + stripArea >= targetArea) {
                double missingArea = targetArea - accumulatedArea;
                return bottomY + (missingArea / width);
            }
            accumulatedArea += stripArea;
        }

        return 0.0;
    }

    // Brute force union width calculation: O(K log K) where K is active squares
    private double getUnionWidth(List<Interval> intervals) {
        if (intervals.isEmpty()) return 0;

        // Create a copy to sort, so we don't mess up the main list order unnecessarily
        List<Interval> sorted = new ArrayList<>(intervals);
        Collections.sort(sorted);

        double unionLength = 0;
        double currentEnd = -1e18; // Negative infinity

        for (Interval iv : sorted) {
            if (iv.start >= currentEnd) {
                // Disjoint interval
                unionLength += (iv.end - iv.start);
                currentEnd = iv.end;
            } else if (iv.end > currentEnd) {
                // Overlapping interval
                unionLength += (iv.end - currentEnd);
                currentEnd = iv.end;
            }
        }
        return unionLength;
    }
}
```

### 💡 Approach 3: 🌟218ms | Beats 95.68% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3454_SeparateSquaresIi_Approach3.java`](./Solution3454_SeparateSquaresIi_Approach3.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. Convert each square into two y-events:

   * start event at `y`
   * end event at `y + l`
2. Compress x-coordinates
3. Sweep from bottom to top
4. Maintain active x-intervals using a segment tree
5. Calculate area strip by strip
6. Store all strips
7. Find where cumulative area reaches half
8. Interpolate to get the exact y-value

---

_Explanation source: [original post](https://leetcode.com/problems/separate-squares-ii/solutions/7493197/)_

```java
import java.util.*;

public class Solution3454_SeparateSquaresIi_Approach3 {
    static class Event {
        double y, x1, x2;
        int type;
        Event(double y, double x1, double x2, int type) {
            this.y = y; this.x1 = x1; this.x2 = x2; this.type = type;
        }
    }

    double[] xs, seg;
    int[] cnt;

    void update(int node, int l, int r, int ql, int qr, int val) {
        if (qr <= l || r <= ql) return;
        if (ql <= l && r <= qr) cnt[node] += val;
        else {
            int m = (l + r) / 2;
            update(node*2, l, m, ql, qr, val);
            update(node*2+1, m, r, ql, qr, val);
        }

        if (cnt[node] > 0) seg[node] = xs[r] - xs[l];
        else if (r - l == 1) seg[node] = 0;
        else seg[node] = seg[node*2] + seg[node*2+1];
    }

    public double separateSquares(int[][] squares) {
        ArrayList<Double> list = new ArrayList<>();
        for (int[] s : squares) {
            list.add((double)s[0]);
            list.add(s[0] + s[2] * 1.0);
        }
        xs = list.stream().distinct().sorted().mapToDouble(d -> d).toArray();

        ArrayList<Event> events = new ArrayList<>();
        for (int[] s : squares) {
            events.add(new Event(s[1], s[0], s[0]+s[2], 1));
            events.add(new Event(s[1]+s[2], s[0], s[0]+s[2], -1));
        }
        events.sort((a,b) -> Double.compare(a.y, b.y));

        int n = xs.length;
        cnt = new int[4*n];
        seg = new double[4*n];

        double total = 0, prevY = events.get(0).y;
        ArrayList<double[]> strips = new ArrayList<>();

        for (Event e : events) {
            if (e.y > prevY) {
                double h = e.y - prevY;
                double w = seg[1];
                total += w * h;
                strips.add(new double[]{prevY, h, w});
                prevY = e.y;
            }
            int l = Arrays.binarySearch(xs, e.x1);
            int r = Arrays.binarySearch(xs, e.x2);
            update(1, 0, n-1, l, r, e.type);
        }

        double half = total / 2, acc = 0;
        for (double[] s : strips) {
            if (acc + s[1]*s[2] >= half)
                return s[0] + (half - acc) / s[2];
            acc += s[1] * s[2];
        }
        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3454_SeparateSquaresIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3454_separate_squares_ii/java/Solution3454_SeparateSquaresIi_Approach1Test.java)
- [`Solution3454_SeparateSquaresIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3454_separate_squares_ii/java/Solution3454_SeparateSquaresIi_Approach2Test.java)
- [`Solution3454_SeparateSquaresIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3454_separate_squares_ii/java/Solution3454_SeparateSquaresIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
