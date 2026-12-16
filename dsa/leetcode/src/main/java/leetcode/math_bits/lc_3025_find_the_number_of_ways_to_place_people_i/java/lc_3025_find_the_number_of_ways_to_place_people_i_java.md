<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3025 — Find the Number of Ways to Place People I

### *Bit Manipulation & Math · Array, Math, Geometry, Sorting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3025** | 🟡 Medium | Array, Math, Geometry, Sorting, Enumeration | [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach1.java`](./Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach1.java) · [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach2.java`](./Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach2.java) · [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3.java`](./Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-number-of-ways-to-place-people-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D array `points` of size `n x 2` representing integer coordinates of some points on a 2D plane, where `points[i] = [x_i, y_i]`.

Count the number of pairs of points `(A, B)`, where

  * `A` is on the **upper left** side of `B`, and
  * there are no other points in the rectangle (or line) they make (**including the border**), except for the points `A` and `B`.



Return the count.

**Example 1:**

**Input:** points = [[1,1],[2,2],[3,3]]

**Output:** 0

**Explanation:**

![](./images/lc_3025_find_the_number_of_ways_to_place_people_i_img1.png)

There is no way to choose `A` and `B` such that `A` is on the upper left side of `B`.

**Example 2:**

**Input:** points = [[6,2],[4,4],[2,6]]

**Output:** 2

**Explanation:**

![](./images/lc_3025_find_the_number_of_ways_to_place_people_i_img2.jpg)

  * The left one is the pair `(points[1], points[0])`, where `points[1]` is on the upper left side of `points[0]` and the rectangle is empty.
  * The middle one is the pair `(points[2], points[1])`, same as the left one it is a valid pair.
  * The right one is the pair `(points[2], points[0])`, where `points[2]` is on the upper left side of `points[0]`, but `points[1]` is inside the rectangle so it's not a valid pair.



**Example 3:**

**Input:** points = [[3,1],[1,3],[1,1]]

**Output:** 2

**Explanation:**

![](./images/lc_3025_find_the_number_of_ways_to_place_people_i_img3.jpg)

  * The left one is the pair `(points[2], points[0])`, where `points[2]` is on the upper left side of `points[0]` and there are no other points on the line they form. Note that it is a valid state when the two points form a line.
  * The middle one is the pair `(points[1], points[2])`, it is a valid pair same as the left one.
  * The right one is the pair `(points[1], points[0])`, it is not a valid pair as `points[2]` is on the border of the rectangle.



**Constraints:**

  * `2 <= n <= 50`
  * `points[i].length == 2`
  * `0 <= points[i][0], points[i][1] <= 50`
  * All `points[i]` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach1.java`](./Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach1.java)

```java
import java.util.*;

public class Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach1 {

    public int numberOfPairs(int[][] points) {
        int ans = 0;
        int n = points.length;

        for (int i = 0; i < n; i++) {
            int[] pointA = points[i];
            for (int j = 0; j < n; j++) {
                int[] pointB = points[j];
                if (
                    i == j ||
                    !(pointA[0] <= pointB[0] && pointA[1] >= pointB[1])
                ) {
                    continue;
                }
                if (n == 2) {
                    ans++;
                    continue;
                }

                boolean illegal = false;
                for (int k = 0; k < n; k++) {
                    if (k == i || k == j) {
                        continue;
                    }

                    int[] pointTmp = points[k];
                    boolean isXContained =
                        pointTmp[0] >= pointA[0] && pointTmp[0] <= pointB[0];
                    boolean isYContained =
                        pointTmp[1] <= pointA[1] && pointTmp[1] >= pointB[1];
                    if (isXContained && isYContained) {
                        illegal = true;
                        break;
                    }
                }
                if (!illegal) {
                    ans++;
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach2.java`](./Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach2.java)

```java
import java.util.*;

public class Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach2 {
    public int numberOfPairs(int[][] points) {
        // Sort by x ascending, and y descending
        Arrays.sort(points, (a, b) -> {
            if (a[0] == b[0]) return b[1] - a[1];
            return a[0] - b[0];
        });

        int n = points.length;
        int ans = 0;

        for (int i = 0; i < n - 1; i++) {
            int pi2 = points[i][1];
            int minh = Integer.MIN_VALUE;

            for (int j = i + 1; j < n; j++) {
                if (points[j][1] > minh && points[j][1] <= pi2) {
                    ans++;
                    minh = points[j][1];
                }
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3.java`](./Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3.java)

#### 📝 Explanation

----

---

**Intuition**

We want to count the number of valid pairs `(i, j)` where point `i` can serve as the **upper-left** point and point `j` as the **bottom-right** point.
To make this easier, we sort the points by `x` ascending (to ensure left-to-right order), and by `y` descending (to handle overlapping cases correctly). After sorting, we can scan and count valid bottom-right points in order.

---

**Approach**

1. **Sort points**:

   * By `x` ascending (so that any point `j` comes after point `i` in the x-axis).
   * If two points have the same `x`, sort by `y` descending (so the taller one comes first).

2. **Iterate through each point as an upper-left candidate**:

   * For each point `i`, keep track of a running `lowerYLimit`, initialized to negative infinity.
   * Iterate over points `j > i`:

     * If `points[j][1]` (the y of the candidate bottom-right point) is **≤ upperY** and **> lowerYLimit**, then this forms a valid pair.
     * Update `lowerYLimit = points[j][1]` to avoid counting nested points that don’t form distinct rectangles.
     * If we encounter the same y as `upperY`, we can stop, since no further valid bottom-right points will appear.

3. **Count pairs**:

   * Increment the counter whenever a valid pair is found.

---

**Complexity**

* **Time Complexity**:
  Sorting takes $O(n \log n)$.
  The nested iteration in the worst case goes through all pairs → $O(n^2)$.
  **Overall**: $O(n^2)$.

* **Space Complexity**:
  Aside from variables and sorting in-place, we only use $O(1)$ extra space.

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-ways-to-place-people-i/solutions/7146723/)_

```java
import java.util.*;

public class Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3 {
  int numberOfPairs(List<List<int>> points) {
    // Step 1: Sort points by x ascending, then by y descending
    points.sort((a, b) {
      if (a[0] == b[0]) return b[1].compareTo(a[1]);
      return a[0].compareTo(b[0]);
    });

    int pairCount = 0;
    int n = points.length;

    // Step 2: Iterate through all points as potential "upper-left" points
    for (int i = 0; i < n; i++) {
      int upperY = points[i][1];  // y-coordinate of upper-left point
      int lowerYLimit = -1 << 31; // Dart's equivalent of int.MinValue

      // Step 3: Check subsequent points as potential "bottom-right" points
      for (int j = i + 1; j < n; j++) {
        int currentY = points[j][1];

        // Valid pair if currentY is below upperY and above previous lowerYLimit
        if (currentY <= upperY && currentY > lowerYLimit) {
          pairCount++;
          lowerYLimit = currentY;

          // Once we reach the same y as upperY, no more valid points possible
          if (currentY == upperY) break;
        }
      }
    }

    return pairCount;
  }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3025_find_the_number_of_ways_to_place_people_i/java/Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach1Test.java)
- [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3025_find_the_number_of_ways_to_place_people_i/java/Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach2Test.java)
- [`Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3025_find_the_number_of_ways_to_place_people_i/java/Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
