<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3027 — Find the Number of Ways to Place People II

### *Bit Manipulation & Math · Array, Math, Geometry, Sorting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3027** | 🔴 Hard | Array, Math, Geometry, Sorting, Enumeration | [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach1.java`](./Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach1.java) · [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2.java`](./Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2.java) · [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach3.java`](./Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-number-of-ways-to-place-people-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D array `points` of size `n x 2` representing integer coordinates of some points on a 2D-plane, where `points[i] = [x_i, y_i]`.

We define the **right** direction as positive x-axis (**increasing x-coordinate**) and the **left** direction as negative x-axis (**decreasing x-coordinate**). Similarly, we define the **up** direction as positive y-axis (**increasing y-coordinate**) and the **down** direction as negative y-axis (**decreasing y-coordinate**)

You have to place `n` people, including Alice and Bob, at these points such that there is **exactly one** person at every point. Alice wants to be alone with Bob, so Alice will build a rectangular fence with Alice's position as the **upper left corner** and Bob's position as the **lower right corner** of the fence (**Note** that the fence **might not** enclose any area, i.e. it can be a line). If any person other than Alice and Bob is either **inside** the fence or **on** the fence, Alice will be sad.

Return _the number of**pairs of points** where you can place Alice and Bob, such that Alice **does not** become sad on building the fence_.

**Note** that Alice can only build a fence with Alice's position as the upper left corner, and Bob's position as the lower right corner. For example, Alice cannot build either of the fences in the picture below with four corners `(1, 1)`, `(1, 3)`, `(3, 1)`, and `(3, 3)`, because:

  * With Alice at `(3, 3)` and Bob at `(1, 1)`, Alice's position is not the upper left corner and Bob's position is not the lower right corner of the fence.
  * With Alice at `(1, 3)` and Bob at `(1, 1)` (as the rectangle shown in the image instead of a line), Bob's position is not the lower right corner of the fence.

![](./images/lc_3027_find_the_number_of_ways_to_place_people_ii_img1.png)

**Example 1:**

![](./images/lc_3027_find_the_number_of_ways_to_place_people_ii_img2.png)
    
    
    **Input:** points = [[1,1],[2,2],[3,3]]
    **Output:** 0
    **Explanation:** There is no way to place Alice and Bob such that Alice can build a fence with Alice's position as the upper left corner and Bob's position as the lower right corner. Hence we return 0. 
    

**Example 2:**

![](./images/lc_3027_find_the_number_of_ways_to_place_people_ii_img3.png)
    
    
    **Input:** points = [[6,2],[4,4],[2,6]]
    **Output:** 2
    **Explanation:** There are two ways to place Alice and Bob such that Alice will not be sad:
    - Place Alice at (4, 4) and Bob at (6, 2).
    - Place Alice at (2, 6) and Bob at (4, 4).
    You cannot place Alice at (2, 6) and Bob at (6, 2) because the person at (4, 4) will be inside the fence.
    

**Example 3:**

![](./images/lc_3027_find_the_number_of_ways_to_place_people_ii_img4.png)
    
    
    **Input:** points = [[3,1],[1,3],[1,1]]
    **Output:** 2
    **Explanation:** There are two ways to place Alice and Bob such that Alice will not be sad:
    - Place Alice at (1, 1) and Bob at (3, 1).
    - Place Alice at (1, 3) and Bob at (1, 1).
    You cannot place Alice at (1, 3) and Bob at (3, 1) because the person at (1, 1) will be on the fence.
    Note that it does not matter if the fence encloses any area, the first and second fences in the image are valid.
    

**Constraints:**

  * `2 <= n <= 1000`
  * `points[i].length == 2`
  * `-10^9 <= points[i][0], points[i][1] <= 10^9`
  * All `points[i]` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach1.java`](./Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach1.java)

```java
import java.util.*;

public class Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach1 {

    public int numberOfPairs(int[][] points) {
        int ans = 0;
        Arrays.sort(points, (a, b) -> a[0] != b[0] ? a[0] - b[0] : b[1] - a[1]);
        for (int i = 0; i < points.length - 1; i++) {
            int[] pointA = points[i];
            int xMin = pointA[0] - 1;
            int xMax = Integer.MAX_VALUE;
            int yMin = Integer.MIN_VALUE;
            int yMax = pointA[1] + 1;

            for (int j = i + 1; j < points.length; j++) {
                int[] pointB = points[j];
                if (
                    pointB[0] > xMin &&
                    pointB[0] < xMax &&
                    pointB[1] > yMin &&
                    pointB[1] < yMax
                ) {
                    ans++;
                    xMin = pointB[0];
                    yMin = pointB[1];
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2.java`](./Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2.java)

```java
import java.util.*;

public class Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2 {

    static class Point {

        int x;
        int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    public int numberOfPairs(int[][] points) {
        Map<Integer, Integer> col = new HashMap<>();
        Map<Integer, Integer> row = new HashMap<>();
        Map<Point, int[]> coordinatesMap = new HashMap<>();

        for (int[] point : points) {
            int x = point[0];
            int y = point[1];
            col.put(x, 0);
            row.put(y, 0);
        }
        List<Integer> colKeys = new ArrayList<>(col.keySet());
        Collections.sort(colKeys);
        for (int i = 0; i < colKeys.size(); i++) {
            col.put(colKeys.get(i), i + 1);
        }
        List<Integer> rowKeys = new ArrayList<>(row.keySet());
        Collections.sort(rowKeys);
        for (int i = 0; i < rowKeys.size(); i++) {
            row.put(rowKeys.get(i), i + 1);
        }

        int nc = col.size() + 1;
        int nr = row.size() + 1;
        int[][] m = new int[nc][nr];
        int[][] prefixSum = new int[nc][nr];

        for (int[] point : points) {
            int x = point[0];
            int y = point[1];
            int c = col.get(x);
            int r = row.get(y);
            Point key = new Point(x, y);
            coordinatesMap.put(key, new int[] { c, r });
            m[c][r] = 1;
        }
        for (int i = 1; i < nc; i++) {
            for (int j = 1; j < nr; j++) {
                prefixSum[i][j] =
                    prefixSum[i - 1][j] +
                    prefixSum[i][j - 1] -
                    prefixSum[i - 1][j - 1] +
                    m[i][j];
            }
        }

        int ans = 0;
        Arrays.sort(points, (a, b) -> {
            if (a[0] == b[0]) {
                return Integer.compare(b[1], a[1]);
            }
            return Integer.compare(a[0], b[0]);
        });

        int n = points.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (points[i][1] >= points[j][1]) {
                    Point key1 = new Point(points[i][0], points[i][1]);
                    Point key2 = new Point(points[j][0], points[j][1]);
                    int[] coord1 = coordinatesMap.get(key1);
                    int[] coord2 = coordinatesMap.get(key2);
                    int c1 = coord1[0];
                    int r1 = coord1[1];
                    int c2 = coord2[0];
                    int r2 = coord2[1];
                    int cnt =
                        prefixSum[c2][r1] -
                        prefixSum[c1 - 1][r1] -
                        prefixSum[c2][r2 - 1] +
                        prefixSum[c1 - 1][r2 - 1];
                    if (cnt == 2) {
                        ans++;
                    }
                }
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: Sort+Double loop|beats 100%|C|C++|Java|Py3|Rust — [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach3.java`](./Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To solve it in $O(n^2)$, first sort $(-x, y)$, then do a double loop, and look for valid pairs from the bottom right to the top left.
Since it's solved ([Solution for LC 3025](https://leetcode.com/problems/find-the-number-of-ways-to-place-people-i/solutions/7146299/same-as-the-hard-lc-3027beats-100-by-anw-8uxr/)); add more implementations in different languages, & rewrite it with a slight optimization.
[Solving LC 3027. Please turn on the English subtitles if necessary]
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Define the `bool cmp(vector<int>& p, vector<int>& q)` ordered by `(x, >)` , if p[0]==q[0], ordered by `(y, <)`
2. In `int numberOfPairs(vector<vector<int>>& P)` sort `P` according to `cmp`
3. let `n=|P|` `ans=0`
4. Proceed the double loop

5. Add C, Py3, Java, Rust codes. It's to mention with the early stop `if (yi==yj) break;` it makes all codes faster, for example the elapsed time for Python is from 1.4s reducing to 1s; the elapsed time for Rust is the smallest one which is from 40ms reducing to 36ms.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n^2)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(|sort|)$ for C++ it's $O(1)$ but for Python however different.

**Code|C++ 76ms, 80ms 100%|C 125ms 100%|Java 46ms 100%| Rust 36ms 100%**

**Some notes**

Although, in C++ `qsort` is applicable, but it is not to suggest to use, it's  much slower than `std::sort`.
In Java, instead of `Arrays.sort` the method `Arrays.parallelSort` is in use which will speed up if the multithread parallelization is allowed to use.

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-ways-to-place-people-ii/solutions/7149707/)_

```java
import java.util.*;

import java.util.Arrays;
public class Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach3 {
    public int numberOfPairs(int[][] P) {
        Arrays.parallelSort(P, (p, q) -> {
            return p[0]==q[0]?(p[1]-q[1]):(q[0]-p[0]);
        });
        final int n=P.length;
        int ans=0;
        for(int i=0; i<n-1; i++){
            int y=Integer.MAX_VALUE, yi=P[i][1];
            for(int j = i+1; j<n; j++){
                final int yj=P[j][1];
                if (yj>=yi && y>yj){//P[j] cannot be in between
                    ans++;
                    y=yj;
                    if (yi==yj) break;
                }
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3027_find_the_number_of_ways_to_place_people_ii/java/Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach1Test.java)
- [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3027_find_the_number_of_ways_to_place_people_ii/java/Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2Test.java)
- [`Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3027_find_the_number_of_ways_to_place_people_ii/java/Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
