<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #850 — Rectangle Area II

### *Trees & Tries · Array, Segment Tree, Sweep Line, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#850** | 🔴 Hard | Array, Segment Tree, Sweep Line, Ordered Set | [`Solution0850_RectangleAreaIi_Approach1.java`](./Solution0850_RectangleAreaIi_Approach1.java) · [`Solution0850_RectangleAreaIi_Approach2.java`](./Solution0850_RectangleAreaIi_Approach2.java) · [`Solution0850_RectangleAreaIi_Approach3.java`](./Solution0850_RectangleAreaIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/rectangle-area-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D array of axis-aligned `rectangles`. Each `rectangle[i] = [x_i1, y_i1, x_i2, y_i2]` denotes the `i^th` rectangle where `(x_i1, y_i1)` are the coordinates of the **bottom-left corner** , and `(x_i2, y_i2)` are the coordinates of the **top-right corner**.

Calculate the **total area** covered by all `rectangles` in the plane. Any area covered by two or more rectangles should only be counted **once**.

Return _the**total area**_. Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](./images/lc_0850_rectangle_area_ii_img1.png)
    
    
    **Input:** rectangles = [[0,0,2,2],[1,0,2,3],[1,0,3,1]]
    **Output:** 6
    **Explanation:** A total area of 6 is covered by all three rectangles, as illustrated in the picture.
    From (1,1) to (2,2), the green and red rectangles overlap.
    From (1,0) to (2,3), all three rectangles overlap.
    

**Example 2:**
    
    
    **Input:** rectangles = [[0,0,1000000000,1000000000]]
    **Output:** 49
    **Explanation:** The answer is 10^18 modulo (10^9 + 7), which is 49.
    

**Constraints:**

  * `1 <= rectangles.length <= 200`
  * `rectanges[i].length == 4`
  * `0 <= x_i1, y_i1, x_i2, y_i2 <= 10^9`
  * `x_i1 <= x_i2`
  * `y_i1 <= y_i2`
  * All rectangles have non zero area.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0850_RectangleAreaIi_Approach1.java`](./Solution0850_RectangleAreaIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks for the total area covered by multiple rectangles.
A naive approach would sum all areas and subtract pairwise overlaps, but this fails when 3 or more rectangles overlap (overcounting and undercounting happen).
To handle this, we use an inclusion–exclusion principle:

Add the new rectangle’s area.

Subtract the part already covered by earlier rectangles.

If that overlapping part itself overlaps with even earlier rectangles, subtract again recursively.

This way, every region is counted exactly once.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Maintain a list hs of all previously processed rectangles.
2. For each new rectangle rect:
    - Compute its raw area.
    - Call helper(rect, len(hs)) to calculate the area of rect that is already covered by previous rectangles.
    - Subtract that commonArea from the raw area.
    - Add the result to the final answer and store the rectangle in hs.
3. The helper function works recursively:
    - For each previous rectangle, compute the intersection with rect.
    - If an intersection exists, subtract the overlap that was already accounted for with even earlier rectangles.
    - This ensures proper inclusion–exclusion.
4. Use @lru_cache to memoize (rect, idx) subproblems to avoid recomputation.
5. Return the accumulated area modulo 1e9+7

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
1. In the worst case, every rectangle intersects with many others, and recursion explores multiple subsets.
2. The optimized solution with memoization runs in about
O(n^2) on average for n rectangles.
3. Worst case can blow up to exponential, but constraints like (n <= 200>) make it feasible

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
1. Storing all rectangles in hs: O(n)
2. Recursion depth upto O(n)
3. Cache storage for Intersections upto O(n^2)
4. Overall: O(n^2)

_Explanation source: [original post](https://leetcode.com/problems/rectangle-area-ii/solutions/7153730/)_

```java
import java.util.*;

public class Solution0850_RectangleAreaIi_Approach1 {
    public int rectangleArea(int[][] rectangles) {
        int N = rectangles.length;
        Set<Integer> Xvals = new HashSet();
        Set<Integer> Yvals = new HashSet();

        for (int[] rec: rectangles) {
            Xvals.add(rec[0]);
            Xvals.add(rec[2]);
            Yvals.add(rec[1]);
            Yvals.add(rec[3]);
        }

        Integer[] imapx = Xvals.toArray(new Integer[0]);
        Arrays.sort(imapx);
        Integer[] imapy = Yvals.toArray(new Integer[0]);
        Arrays.sort(imapy);

        Map<Integer, Integer> mapx = new HashMap();
        Map<Integer, Integer> mapy = new HashMap();
        for (int i = 0; i < imapx.length; ++i)
            mapx.put(imapx[i], i);
        for (int i = 0; i < imapy.length; ++i)
            mapy.put(imapy[i], i);

        boolean[][] grid = new boolean[imapx.length][imapy.length];
        for (int[] rec: rectangles)
            for (int x = mapx.get(rec[0]); x < mapx.get(rec[2]); ++x)
                for (int y = mapy.get(rec[1]); y < mapy.get(rec[3]); ++y)
                    grid[x][y] = true;

        long ans = 0;
        for (int x = 0; x < grid.length; ++x)
            for (int y = 0; y < grid[0].length; ++y)
                if (grid[x][y])
                    ans += (long) (imapx[x+1] - imapx[x]) * (imapy[y+1] - imapy[y]);

        ans %= 1_000_000_007;
        return (int) ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0850_RectangleAreaIi_Approach2.java`](./Solution0850_RectangleAreaIi_Approach2.java)

```java
import java.util.*;

public class Solution0850_RectangleAreaIi_Approach2 {
    public int rectangleArea(int[][] rectangles) {
        int OPEN = 0, CLOSE = 1;
        int[][] events = new int[rectangles.length * 2][];
        int t = 0;
        for (int[] rec: rectangles) {
            events[t++] = new int[]{rec[1], OPEN, rec[0], rec[2]};
            events[t++] = new int[]{rec[3], CLOSE, rec[0], rec[2]};
        }

        Arrays.sort(events, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> active = new ArrayList();
        int cur_y = events[0][0];
        long ans = 0;
        for (int[] event: events) {
            int y = event[0], typ = event[1], x1 = event[2], x2 = event[3];

            // Calculate query
            long query = 0;
            int cur = -1;
            for (int[] xs: active) {
                cur = Math.max(cur, xs[0]);
                query += Math.max(xs[1] - cur, 0);
                cur = Math.max(cur, xs[1]);
            }

            ans += query * (y - cur_y);

            if (typ == OPEN) {
                active.add(new int[]{x1, x2});
                Collections.sort(active, (a, b) -> Integer.compare(a[0], b[0]));
            } else {
                for (int i = 0; i < active.size(); ++i)
                    if (active.get(i)[0] == x1 && active.get(i)[1] == x2) {
                        active.remove(i);
                        break;
                    }
            }

            cur_y = y;
        }

        ans %= 1_000_000_007;
        return (int) ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0850_RectangleAreaIi_Approach3.java`](./Solution0850_RectangleAreaIi_Approach3.java)

```java
import java.util.*;

public class Solution0850_RectangleAreaIi_Approach3 {
    public int rectangleArea(int[][] rectangles) {
        int OPEN = 1, CLOSE = -1;
        int[][] events = new int[rectangles.length * 2][];
        Set<Integer> Xvals = new HashSet();
        int t = 0;
        
        for (int[] rec: rectangles) {
            if ((rec[0] < rec[2]) && (rec[1] < rec[3])) {
                events[t++] = new int[]{rec[1], OPEN, rec[0], rec[2]};
                events[t++] = new int[]{rec[3], CLOSE, rec[0], rec[2]};
                Xvals.add(rec[0]);
                Xvals.add(rec[2]);
            }
        }

        Arrays.sort(events, 0, t, (a, b) -> Integer.compare(a[0], b[0]));

        Integer[] X = Xvals.toArray(new Integer[0]);
        Arrays.sort(X);
        Map<Integer, Integer> Xi = new HashMap();
        for (int i = 0; i < X.length; ++i)
            Xi.put(X[i], i);

        Node active = new Node(0, X.length - 1, X);
        long ans = 0;
        long cur_x_sum = 0;
        int cur_y = events[0][0];
        
        for (int[] event: events) {
            if (event == null) break;
            int y = event[0], typ = event[1], x1 = event[2], x2 = event[3];
            ans += cur_x_sum * (y - cur_y);
            cur_x_sum = active.update(Xi.get(x1), Xi.get(x2), typ);
            cur_y = y;
        }

        ans %= 1_000_000_007;
        return (int) ans;
    }
}

class Node {
    int start, end;
    Integer[] X;
    Node left, right;
    int count;
    long total;

    public Node(int start, int end, Integer[] X) {
        this.start = start;
        this.end = end;
        this.X = X;
        left = null;
        right = null;
        count = 0;
        total = 0;
    }

    public int getRangeMid() {
        return start + (end - start) / 2;
    }

    public Node getLeft() {
        if (left == null) left = new Node(start, getRangeMid(), X);
        return left;
    }

    public Node getRight() {
        if (right == null) right = new Node(getRangeMid(), end, X);
        return right;
    }

    public long update(int i, int j, int val) {
        if (i >= j) return 0;
        if (start == i && end == j) {
            count += val;
        } else {
            getLeft().update(i, Math.min(getRangeMid(), j), val);
            getRight().update(Math.max(getRangeMid(), i), j, val);
        }

        if (count > 0) total = X[end] - X[start];
        else total = getLeft().total + getRight().total;

        return total;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0850_RectangleAreaIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0850_rectangle_area_ii/java/Solution0850_RectangleAreaIi_Approach1Test.java)
- [`Solution0850_RectangleAreaIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0850_rectangle_area_ii/java/Solution0850_RectangleAreaIi_Approach2Test.java)
- [`Solution0850_RectangleAreaIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0850_rectangle_area_ii/java/Solution0850_RectangleAreaIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
