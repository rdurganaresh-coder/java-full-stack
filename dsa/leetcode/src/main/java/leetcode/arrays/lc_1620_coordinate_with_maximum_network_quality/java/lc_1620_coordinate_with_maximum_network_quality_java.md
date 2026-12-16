<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1620 — Coordinate With Maximum Network Quality

### *Arrays, Hashing & Greedy · Array, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1620** | 🟡 Medium | Array, Enumeration | [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach1.java`](./Solution1620_CoordinateWithMaximumNetworkQuality_Approach1.java) · [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach2.java`](./Solution1620_CoordinateWithMaximumNetworkQuality_Approach2.java) · [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach3.java`](./Solution1620_CoordinateWithMaximumNetworkQuality_Approach3.java) | [Open Problem](https://leetcode.com/problems/coordinate-with-maximum-network-quality/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of network towers `towers`, where `towers[i] = [x_i, y_i, q_i]` denotes the `i^th` network tower with location `(x_i, y_i)` and quality factor `q_i`. All the coordinates are **integral coordinates** on the X-Y plane, and the distance between the two coordinates is the **Euclidean distance**.

You are also given an integer `radius` where a tower is **reachable** if the distance is **less than or equal to** `radius`. Outside that distance, the signal becomes garbled, and the tower is **not reachable**.

The signal quality of the `i^th` tower at a coordinate `(x, y)` is calculated with the formula `⌊q_i / (1 + d)⌋`, where `d` is the distance between the tower and the coordinate. The **network quality** at a coordinate is the sum of the signal qualities from all the **reachable** towers.

Return _the array_`[c_x, c_y]`_representing the**integral** coordinate _`(c_x, c_y)`_where the**network quality** is maximum. If there are multiple coordinates with the same **network quality** , return the lexicographically minimum **non-negative** coordinate._

**Note:**

  * A coordinate `(x1, y1)` is lexicographically smaller than `(x2, y2)` if either: 
    * `x1 < x2`, or
    * `x1 == x2` and `y1 < y2`.
  * `⌊val⌋` is the greatest integer less than or equal to `val` (the floor function).



**Example 1:**

![](./images/lc_1620_coordinate_with_maximum_network_quality_img1.png)
    
    
    **Input:** towers = [[1,2,5],[2,1,7],[3,1,9]], radius = 2
    **Output:** [2,1]
    **Explanation:** At coordinate (2, 1) the total quality is 13.
    - Quality of 7 from (2, 1) results in ⌊7 / (1 + sqrt(0)⌋ = ⌊7⌋ = 7
    - Quality of 5 from (1, 2) results in ⌊5 / (1 + sqrt(2)⌋ = ⌊2.07⌋ = 2
    - Quality of 9 from (3, 1) results in ⌊9 / (1 + sqrt(1)⌋ = ⌊4.5⌋ = 4
    No other coordinate has a higher network quality.

**Example 2:**
    
    
    **Input:** towers = [[23,11,21]], radius = 9
    **Output:** [23,11]
    **Explanation:** Since there is only one tower, the network quality is highest right at the tower's location.
    

**Example 3:**
    
    
    **Input:** towers = [[1,2,13],[2,1,7],[0,1,9]], radius = 2
    **Output:** [1,2]
    **Explanation:** Coordinate (1, 2) has the highest network quality.
    

**Constraints:**

  * `1 <= towers.length <= 50`
  * `towers[i].length == 3`
  * `0 <= x_i, y_i, q_i <= 50`
  * `1 <= radius <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: [Java] ✅ 13MS ✅ 100% ✅ FASTEST ✅ BEST ✅ OPTIMIZED TRAVERSAL — [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach1.java`](./Solution1620_CoordinateWithMaximumNetworkQuality_Approach1.java)

#### 📝 Explanation

**Approach**

1. The coordinate is one inside a square given by minX/minY and maxX/maxY of the towers
2. For each point in this square
    - traverse all the towers and calculate the distance. Do not use square root of formula, but just multiply to radius.
    - add the quality of all towers for a given point (INT not DOUBLE)
    - if the quality of this point > best quality, set new x/y

**Complexity**

- Time complexity:$$O(n * x * y)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/coordinate-with-maximum-network-quality/solutions/6243297/)_

```java
import java.util.*;

public class Solution1620_CoordinateWithMaximumNetworkQuality_Approach1 {
    public int[] bestCoordinate(int[][] towers, int radius) {
        int[] minXY = {51, 51};
        int[] maxXY = {0,0};
        int bestQuality = 0, qualityCandidate = 0;
        int[] bestPoint = {0, 0};
        int squareRadius = radius * radius;
        setMinAndMax(towers, minXY, maxXY);
        for (int x = minXY[0]; x <= maxXY[0]; x++) {
            for (int y = minXY[1]; y <= maxXY[1]; y++) {
                qualityCandidate = calculateNetworkQuality(x, y, towers, squareRadius);
                if (qualityCandidate > bestQuality) {
                    bestQuality = qualityCandidate;
                    bestPoint[0] = x;
                    bestPoint[1] = y;
                }
            }
        }
        return bestPoint;
    }

    private int calculateNetworkQuality(int x, int y, int[][] towers, int squareRadius) {
        int quality = 0;
        double distance;
        for (int[] tower : towers) {
            distance = (x - tower[0]) * (x - tower[0]) + (y - tower[1]) * (y - tower[1]);
            if (distance <= squareRadius) {
                quality += (tower[2] / (1 + Math.sqrt(distance)));
            }
        }
        return quality;
    }

    private void setMinAndMax(int[][] towers, int[] minXY, int[] maxXY) {
        for (int[] tower : towers) {
            minXY[0] = Math.min(minXY[0], tower[0]);
            minXY[1] = Math.min(minXY[1], tower[1]);
            maxXY[0] = Math.max(maxXY[0], tower[0]);
            maxXY[1] = Math.max(maxXY[1], tower[1]);
        }
    }
}
```

### 💡 Approach 2: My java dfs 29ms solution — [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach2.java`](./Solution1620_CoordinateWithMaximumNetworkQuality_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/coordinate-with-maximum-network-quality/solutions/7870552/)_

```java
import java.util.*;

public class Solution1620_CoordinateWithMaximumNetworkQuality_Approach2 {
    int max = -1;
    int[] res = new int[2];
    int mx = 0, my = 0;
    public int[] bestCoordinate(int[][] towers, int radius) {
        for(int i = 0; i < towers.length; i++){
            mx = Math.max(mx, towers[i][0]);
            my = Math.max(my, towers[i][1]);
        }
        mx += radius;
        my += radius;
        dfs(0, 0, towers, radius, new boolean[mx + 1][my + 1]);
        return res;
    }
    public void dfs(int x, int y, int[][] towers, int radius, boolean[][] cache){
        if(x > mx || y > my){
            return;
        }
        if(cache[x][y]){
            return;
        }
        int curr = 0;
        for(int j = 0; j < towers.length; j++){
            int cx = towers[j][0] - x;
            int cy = towers[j][1] - y;
            int d = (cx * cx) + (cy * cy);
            if(d <= radius * radius){
                int q = (int)(towers[j][2] / (1 + Math.sqrt(d)));
                curr += q;
            }
        }
        if(curr > max){
            max = curr;
            res = new int[]{x, y};
        }else if(curr == max && ((res[0] > x || (res[0] == x && res[1] > y)))){
            res = new int[]{x, y};
        }
        cache[x][y] = true;
        dfs(x, y + 1, towers, radius, cache);
        dfs(x + 1, y, towers, radius, cache);
    }
}
```

### 💡 Approach 3: 1620. Coordinate With Maximum Network Quality  — [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach3.java`](./Solution1620_CoordinateWithMaximumNetworkQuality_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/coordinate-with-maximum-network-quality/solutions/6279155/)_

```java
import java.util.*;

public class Solution1620_CoordinateWithMaximumNetworkQuality_Approach3 {
    public int[] bestCoordinate(int[][] towers, int radius) {
        int maxQuality = 0;
        int[] bestCoordinate = new int[2];
        
        for (int x = 0; x <= 50; x++) {
            for (int y = 0; y <= 50; y++) {
                int totalQuality = 0;
                for (int[] tower : towers) {
                    int dx = x - tower[0], dy = y - tower[1];
                    double distance = Math.sqrt(dx * dx + dy * dy);
                    if (distance <= radius) {
                        totalQuality += Math.floor(tower[2] / (1 + distance));
                    }
                }
                if (totalQuality > maxQuality || (totalQuality == maxQuality && x < bestCoordinate[0]) || (totalQuality == maxQuality && x == bestCoordinate[0] && y < bestCoordinate[1])) {
                    maxQuality = totalQuality;
                    bestCoordinate[0] = x;
                    bestCoordinate[1] = y;
                }
            }
        }
        return bestCoordinate;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1620_coordinate_with_maximum_network_quality/java/Solution1620_CoordinateWithMaximumNetworkQuality_Approach1Test.java)
- [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1620_coordinate_with_maximum_network_quality/java/Solution1620_CoordinateWithMaximumNetworkQuality_Approach2Test.java)
- [`Solution1620_CoordinateWithMaximumNetworkQuality_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1620_coordinate_with_maximum_network_quality/java/Solution1620_CoordinateWithMaximumNetworkQuality_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
