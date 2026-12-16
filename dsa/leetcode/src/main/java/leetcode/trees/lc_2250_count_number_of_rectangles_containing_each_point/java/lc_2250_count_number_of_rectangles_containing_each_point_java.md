<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2250 — Count Number of Rectangles Containing Each Point

### *Trees & Tries · Array, Hash Table, Binary Search, Binary Indexed Tree, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2250** | 🟡 Medium | Array, Hash Table, Binary Search, Binary Indexed Tree, Sorting | [`Solution2250_CountNumberOfRectanglesContainingEachPoint.java`](./Solution2250_CountNumberOfRectanglesContainingEachPoint.java) | [Open Problem](https://leetcode.com/problems/count-number-of-rectangles-containing-each-point/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `rectangles` where `rectangles[i] = [l_i, h_i]` indicates that `i^th` rectangle has a length of `l_i` and a height of `h_i`. You are also given a 2D integer array `points` where `points[j] = [x_j, y_j]` is a point with coordinates `(x_j, y_j)`.

The `i^th` rectangle has its **bottom-left corner** point at the coordinates `(0, 0)` and its **top-right corner** point at `(l_i, h_i)`.

Return _an integer array_`count` _of length_`points.length` _where_`count[j]`_is the number of rectangles that**contain** the _`j^th` _point._

The `i^th` rectangle **contains** the `j^th` point if `0 <= x_j <= l_i` and `0 <= y_j <= h_i`. Note that points that lie on the **edges** of a rectangle are also considered to be contained by that rectangle.

**Example 1:**

![](./images/lc_2250_count_number_of_rectangles_containing_each_point_img1.png)
    
    
    **Input:** rectangles = [[1,2],[2,3],[2,5]], points = [[2,1],[1,4]]
    **Output:** [2,1]
    **Explanation:** 
    The first rectangle contains no points.
    The second rectangle contains only the point (2, 1).
    The third rectangle contains the points (2, 1) and (1, 4).
    The number of rectangles that contain the point (2, 1) is 2.
    The number of rectangles that contain the point (1, 4) is 1.
    Therefore, we return [2, 1].
    

**Example 2:**

![](./images/lc_2250_count_number_of_rectangles_containing_each_point_img2.png)
    
    
    **Input:** rectangles = [[1,1],[2,2],[3,3]], points = [[1,3],[1,1]]
    **Output:** [1,3]
    **Explanation:** The first rectangle contains only the point (1, 1).
    The second rectangle contains only the point (1, 1).
    The third rectangle contains the points (1, 3) and (1, 1).
    The number of rectangles that contain the point (1, 3) is 1.
    The number of rectangles that contain the point (1, 1) is 3.
    Therefore, we return [1, 3].
    

**Constraints:**

  * `1 <= rectangles.length, points.length <= 5 * 10^4`
  * `rectangles[i].length == points[j].length == 2`
  * `1 <= l_i, x_j <= 10^9`
  * `1 <= h_i, y_j <= 100`
  * All the `rectangles` are **unique**.
  * All the `points` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: 📦 Count Rectangles Containing Each Point – Smart Grouping + Binary Search — [`Solution2250_CountNumberOfRectanglesContainingEachPoint.java`](./Solution2250_CountNumberOfRectanglesContainingEachPoint.java)

#### 📝 Explanation

**💡 Key Observation**

*Instead of checking every rectangle for every point (which would be slow),
we can organize rectangles smartly.*

Notice:
1 <= hi, yj <= 100
And A rectangle can contain a point only if its height ≥ point’s y.
So we group rectangles by their height.

🧠 Step 1: Group Rectangles by Height
We create a map:
height → list of widths

Example:
height 3 → [2, 5, 7]
height 5 → [4, 6]

So for each height, we store all widths.
Then we sort each width list.

**Why sort?**
Because we will use binary search later.

🧠 Step 2: Process Each Point
For a point (x, y):
We only care about rectangles with height >= y
For each such height:
We find how many widths are >= x
Since widths are sorted, we use binary search to find the first width ≥ x.

Then:

count += total_widths - index_found

That gives the number of valid rectangles for that height.

**Complexity**

- Time complexity: O(n log n + m × 100 × log n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n + m)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-rectangles-containing-each-point/solutions/7532013/)_

```java
import java.util.*;

public class Solution2250_CountNumberOfRectanglesContainingEachPoint {
    public int[] countRectangles(int[][] rectangles, int[][] points) {
        int[] count = new int[points.length];
        HashMap<Integer, List<Integer>> map = new HashMap<>();

        // Group rectangles by height
        for (int[] rect : rectangles) {
            map.putIfAbsent(rect[1], new ArrayList<>());
            map.get(rect[1]).add(rect[0]);
        }

        // Sort widths for each height
        for (List<Integer> list : map.values()) {
            Collections.sort(list);
        }

        // Process each point
        for (int i = 0; i < points.length; i++) {
            int cur = 0;

            for (int h = points[i][1]; h <= 100; h++) {
                if (map.containsKey(h)) {
                    List<Integer> list = map.get(h);

                    int lo = 0, hi = list.size() - 1;
                    int idx = list.size();

                    // Binary search: first width >= x
                    while (lo <= hi) {
                        int mid = (lo + hi) / 2;
                        if (list.get(mid) >= points[i][0]) {
                            idx = mid;
                            hi = mid - 1;
                        } else {
                            lo = mid + 1;
                        }
                    }

                    cur += list.size() - idx;
                }
            }

            count[i] = cur;
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2250_CountNumberOfRectanglesContainingEachPointTest.java`](../../../../../../test/java/leetcode/trees/lc_2250_count_number_of_rectangles_containing_each_point/java/Solution2250_CountNumberOfRectanglesContainingEachPointTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
