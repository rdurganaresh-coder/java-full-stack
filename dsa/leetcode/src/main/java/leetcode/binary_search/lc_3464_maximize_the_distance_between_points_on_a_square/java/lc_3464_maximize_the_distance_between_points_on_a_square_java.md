<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3464 — Maximize the Distance Between Points on a Square

### *Binary Search · Array, Math, Binary Search, Geometry, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3464** | 🔴 Hard | Array, Math, Binary Search, Geometry, Sorting | [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1.java`](./Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1.java) · [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach2.java`](./Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach2.java) · [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3.java`](./Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-the-distance-between-points-on-a-square/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `side`, representing the edge length of a square with corners at `(0, 0)`, `(0, side)`, `(side, 0)`, and `(side, side)` on a Cartesian plane.

You are also given a **positive** integer `k` and a 2D integer array `points`, where `points[i] = [x_i, y_i]` represents the coordinate of a point lying on the **boundary** of the square.

You need to select `k` elements among `points` such that the **minimum** Manhattan distance between any two points is **maximized**.

Return the **maximum** possible **minimum** Manhattan distance between the selected `k` points.

The Manhattan Distance between two cells `(x_i, y_i)` and `(x_j, y_j)` is `|x_i - x_j| + |y_i - y_j|`.

**Example 1:**

**Input:** side = 2, points = [[0,2],[2,0],[2,2],[0,0]], k = 4

**Output:** 2

**Explanation:**

![](./images/lc_3464_maximize_the_distance_between_points_on_a_square_img1.png)

Select all four points.

**Example 2:**

**Input:** side = 2, points = [[0,0],[1,2],[2,0],[2,2],[2,1]], k = 4

**Output:** 1

**Explanation:**

![](./images/lc_3464_maximize_the_distance_between_points_on_a_square_img2.png)

Select the points `(0, 0)`, `(2, 0)`, `(2, 2)`, and `(2, 1)`.

**Example 3:**

**Input:** side = 2, points = [[0,0],[0,1],[0,2],[1,2],[2,0],[2,2],[2,1]], k = 5

**Output:** 1

**Explanation:**

![](./images/lc_3464_maximize_the_distance_between_points_on_a_square_img3.png)

Select the points `(0, 0)`, `(0, 1)`, `(0, 2)`, `(1, 2)`, and `(2, 2)`.

**Constraints:**

  * `1 <= side <= 10^9`
  * `4 <= points.length <= min(4 * side, 15 * 10^3)`
  * `points[i] == [x_i, y_i]`
  * The input is generated such that: 
    * `points[i]` lies on the boundary of the square.
    * All `points[i]` are **unique**.
  * `4 <= k <= min(25, points.length)`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1.java`](./Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1.java)

```java
import java.util.*;

public class Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1 {

    public int maxDistance(int side, int[][] points, int k) {
        List<Long> arr = new ArrayList<>();

        for (int[] p : points) {
            int x = p[0];
            int y = p[1];
            if (x == 0) {
                arr.add((long) y);
            } else if (y == side) {
                arr.add((long) side + x);
            } else if (x == side) {
                arr.add(side * 3L - y);
            } else {
                arr.add(side * 4L - x);
            }
        }
        Collections.sort(arr);

        long lo = 1;
        long hi = side;
        int ans = 0;

        while (lo <= hi) {
            long mid = (lo + hi) / 2;
            if (check(arr, side, k, mid)) {
                lo = mid + 1;
                ans = (int) mid;
            } else {
                hi = mid - 1;
            }
        }
        return ans;
    }

    private boolean check(List<Long> arr, int side, int k, long limit) {
        long perimeter = side * 4L;

        for (long start : arr) {
            long end = start + perimeter - limit;
            long cur = start;

            for (int i = 0; i < k - 1; i++) {
                int idx = lowerBound(arr, cur + limit);
                if (idx == arr.size() || arr.get(idx) > end) {
                    cur = -1;
                    break;
                }
                cur = arr.get(idx);
            }

            if (cur >= 0) {
                return true;
            }
        }
        return false;
    }

    private int lowerBound(List<Long> arr, long target) {
        int left = 0;
        int right = arr.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
```

### 💡 Approach 2: 100% - [Hard Problem with Easy Approach] 6 Languages | C++ | C | Python3 | Java | JS | TS  — [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach2.java`](./Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem involves determining the maximum possible distance between points, ensuring that a certain number of moves (k) is achieved. The main challenge is to ensure that the points are processed in such a way that the distance between them is maximized under the given constraints.

**Approach**

1. **Point Classification**: We first classify the points into four categories based on their positions relative to the four sides of a square (Left, Top, Right, and Bottom).

2. **Sorting Points**: The points are then sorted in a clockwise direction to allow for easier traversal and calculation of distances.

3. **Binary Search**: We use binary search to find the largest possible distance that allows at least `k` valid moves (determined by a check function).

4. **Checking Validity**: The check function validates if it's possible to achieve `k` valid moves with a given distance `m` by comparing the distance between points and checking if we can make enough moves to satisfy the condition.

5. **Updating Result**: During the binary search, the best result (maximum distance) is updated.

**Complexity**

- **Time complexity**:

    - Sorting the points takes \(O(n \log n)\), where \(n\) is the number of points.

    - The binary search takes \(O(\log(\text{side}))\), and for each binary search step, the check function processes all points, making the overall time complexity \(O(n \log n \log(\text{side}))\).

- **Space complexity**:

    - The space complexity is \(O(n)\) due to the storage of points and the deque for processing.

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-distance-between-points-on-a-square/solutions/8096047/)_

```java
import java.util.*;

public class Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach2 {
    public int maxDistance(int side, int[][] points, int k) {
        long[] res = new long[points.length];
        long lSide = (long) side;

        for (int i = 0; i < points.length; i++) {
            long x = points[i][0];
            long y = points[i][1];
            if (x == 0) res[i] = y;
            else if (y == lSide) 
                res[i] = lSide + x;
            else if (x == lSide) 
                res[i] = lSide * 3 - y;
            else res[i] = lSide * 4 - x;
        }
        Arrays.sort(res);

        int left = 1;
        int right = (int) ((lSide * 4) / k) + 1;
        
        while (left + 1 < right) {
            int mid = left + (right - left) / 2;
            if (check(mid, res, lSide, k)) 
                left = mid;
            else right = mid;
        }
        return left;
    }

    private boolean check(int n, long[] res, long lSide, int k) {
        int m = res.length;
        int[] idx = new int[k];
        long perimeter = lSide * 4;
        
        idx[0] = 0;
        long curr = res[0];
        for (int i = 1; i < k; i++) {
            int pos = Arrays.binarySearch(res, curr + n);
            if (pos < 0) 
                pos = -(pos + 1);
            if (pos == m) 
                return false;
            idx[i] = pos;
            curr = res[pos];
        }
        
        if (res[idx[k - 1]] - res[0] <= perimeter - n) 
            return true;

        for (idx[0] = 1; idx[0] < idx[1]; idx[0]++) {
            for (int j = 1; j < k; j++) {
                while (idx[j] < m && res[idx[j]] < res[idx[j - 1]] + n) {
                    idx[j]++;
                }
                if (idx[j] == m) 
                    return false;
            }
            if (res[idx[k - 1]] - res[idx[0]] <= perimeter - n) 
                return true;
        }
        return false;
    }
}
```

### 💡 Approach 3: Hard Made Easy | Flatten the Square | Binary Search + Greedy | C++ | Java | Python — [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3.java`](./Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3.java)

#### 📝 Explanation

**🌙 Intuition**

All given points lie on the **boundary of a square**.
Instead of handling 2D Manhattan distances directly, we observe:

👉 The boundary of a square can be treated as a **circular perimeter**.

So, we convert the problem:

**2D geometry → 1D circular spacing problem**

Now the task becomes:

> Pick `k` points on a circle such that the minimum distance between any two is maximized.

This is a classic **Binary Search on Answer** problem.

---

**🌙 Flattening (2D → 1D)**

We map each boundary point `(x, y)` to a **distance along the square perimeter**.

Assume we start from `(0,0)` and move **clockwise**:

**Edges and formulas**

1. **Bottom edge** `(y == 0)`
   Move from `(0,0)` → `(side,0)`

2. **Right edge** `(x == side)`
   Move from `(side,0)` → `(side,side)`

3. **Top edge** `(y == side)`
   Move from `(side,side)` → `(0,side)`

4. **Left edge** `(x == 0)`
   Move from `(0,side)` → `(0,0)`

👉 Total perimeter = `4 * side`

---

**🌙 Why this works**

- Every boundary point gets a **unique position**
- Order is preserved along perimeter
- Manhattan distance behaves consistently along this path

So we can safely reduce the problem to:

👉 **points on a circular number line**

---

**🌙 Approach**

1. Convert all points → 1D using above formulas
2. Sort the array
3. Apply **binary search on minimum distance `d`**

---

**Checking feasibility (`notValid`)**

For a given distance `d`:

- Try starting from each point
- Greedily pick next point using:

- Continue until:
  - Either we pick `k` points → success
  - Or fail

---

**🌙 Circular condition (IMPORTANT)**

Since it's a circle:

👉 Last selected point must also be far from the first

Condition:

If this fails → configuration is invalid

---

**🌙 Binary Search**

We search for maximum `d`:

- If valid → try bigger
- If invalid → reduce

---

**🌙 Complexity**

- Time complexity:

- Space complexity:

---

**🌙 Code**

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-distance-between-points-on-a-square/solutions/8095980/)_

```java
import java.util.*;

public class Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3 {
    public int maxDistance(int side, int[][] points, int k) {

        List<Long> arr = new ArrayList<>();

        for (int[] p : points) {
            long x = p[0], y = p[1];

            if (y == 0) arr.add(x);
            else if (x == side) arr.add((long)side + y);
            else if (y == side) arr.add(3L * side - x);
            else arr.add(4L * side - y);
        }

        Collections.sort(arr);
        int n = arr.size();

        long low = 0, high = side, ans = 0;

        while (low <= high) {
            long mid = (low + high) / 2;

            if (!notValid(arr, n, k, mid, side)) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return (int) ans;
    }

    private boolean notValid(List<Long> arr, int n, int k, long d, int side) {
        for (int i = 0; i < n; i++) {
            int ptr = i, cnt = 1;

            while (cnt < k) {
                long target = arr.get(ptr) + d;

                int j = lowerBound(arr, target);

                if (j == n) break;

                ptr = j;
                cnt++;

                if (d + arr.get(ptr) > arr.get(i) + 4L * side) {
                    cnt = 0;
                    break;
                }
            }

            if (cnt == k) return false;
        }

        return true;
    }

    private int lowerBound(List<Long> arr, long target) {
        int l = 0, r = arr.size();
        while (l < r) {
            int mid = (l + r) / 2;
            if (arr.get(mid) < target) l = mid + 1;
            else r = mid;
        }
        return l;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3464_maximize_the_distance_between_points_on_a_square/java/Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1Test.java)
- [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3464_maximize_the_distance_between_points_on_a_square/java/Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach2Test.java)
- [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3464_maximize_the_distance_between_points_on_a_square/java/Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
