<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3531 — Count Covered Buildings

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3531** | 🟡 Medium | Array, Hash Table, Sorting | [`Solution3531_CountCoveredBuildings_Approach1.java`](./Solution3531_CountCoveredBuildings_Approach1.java) · [`Solution3531_CountCoveredBuildings_Approach2.java`](./Solution3531_CountCoveredBuildings_Approach2.java) · [`Solution3531_CountCoveredBuildings_Approach3.java`](./Solution3531_CountCoveredBuildings_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-covered-buildings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `n`, representing an `n x n` city. You are also given a 2D grid `buildings`, where `buildings[i] = [x, y]` denotes a **unique** building located at coordinates `[x, y]`.

A building is **covered** if there is at least one building in all **four** directions: left, right, above, and below.

Return the number of **covered** buildings.

**Example 1:**

![](./images/lc_3531_count_covered_buildings_img1.jpg)

**Input:** n = 3, buildings = [[1,2],[2,2],[3,2],[2,1],[2,3]]

**Output:** 1

**Explanation:**

  * Only building `[2,2]` is covered as it has at least one building: 
    * above (`[1,2]`)
    * below (`[3,2]`)
    * left (`[2,1]`)
    * right (`[2,3]`)
  * Thus, the count of covered buildings is 1.



**Example 2:**

![](./images/lc_3531_count_covered_buildings_img2.jpg)

**Input:** n = 3, buildings = [[1,1],[1,2],[2,1],[2,2]]

**Output:** 0

**Explanation:**

  * No building has at least one building in all four directions.



**Example 3:**

![](./images/lc_3531_count_covered_buildings_img3.jpg)

**Input:** n = 5, buildings = [[1,3],[3,2],[3,3],[3,5],[5,3]]

**Output:** 1

**Explanation:**

  * Only building `[3,3]` is covered as it has at least one building: 
    * above (`[1,3]`)
    * below (`[5,3]`)
    * left (`[3,2]`)
    * right (`[3,5]`)
  * Thus, the count of covered buildings is 1.



**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= buildings.length <= 10^5 `
  * `buildings[i] = [x, y]`
  * `1 <= x, y <= n`
  * All coordinates of `buildings` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3531_CountCoveredBuildings_Approach1.java`](./Solution3531_CountCoveredBuildings_Approach1.java)

```java
import java.util.*;

public class Solution3531_CountCoveredBuildings_Approach1 {

    public int countCoveredBuildings(int n, int[][] buildings) {
        int[] maxRow = new int[n + 1];
        int[] minRow = new int[n + 1];
        int[] maxCol = new int[n + 1];
        int[] minCol = new int[n + 1];

        Arrays.fill(minRow, n + 1);
        Arrays.fill(minCol, n + 1);

        for (int[] p : buildings) {
            int x = p[0];
            int y = p[1];
            maxRow[y] = Math.max(maxRow[y], x);
            minRow[y] = Math.min(minRow[y], x);
            maxCol[x] = Math.max(maxCol[x], y);
            minCol[x] = Math.min(minCol[x], y);
        }

        int res = 0;
        for (int[] p : buildings) {
            int x = p[0];
            int y = p[1];
            if (
                x > minRow[y] && x < maxRow[y] && y > minCol[x] && y < maxCol[x]
            ) {
                res++;
            }
        }

        return res;
    }
}
```

### 💡 Approach 2: Clean O(N) Solution | No Sort or TreeSet | Java | Python — [`Solution3531_CountCoveredBuildings_Approach2.java`](./Solution3531_CountCoveredBuildings_Approach2.java)

#### 📝 Explanation

**Intuition**

At first glance, this problem might seem to require checking each building's neighboring positions one by one.
However, upon closer reading, we realize the building is covered if there is at least one building somewhere to its left, right, above, and below, not necessarily adjacent.
Thus, we can precompute the minimum and maximum coordinates for each row and each column to answer these checks in constant time.

**Approach**

First pass: for each building (x, y),
- Precompute for each x the minimum and maximum y → stored in yRangeGivenX.
- Precompute for each y the minimum and maximum x → stored in xRangeGivenY.

Second pass: for each building (x, y),
- If x is strictly between the minimum and maximum x in column y (i.e., there are buildings above and below),
- and y is strictly between the minimum and maximum y in row x (i.e., there are buildings left and right),
- then it is a covered building.

Count all such covered buildings.

Note: using array than dict is much faster for Python

**Complexity**

- Time complexity: O(N), where N is the number of buildings.
One pass to build the min/max maps.
One pass to check each building.

- Space complexity: O(N) to store the min/max for each unique x and y.

_Explanation source: [original post](https://leetcode.com/problems/count-covered-buildings/solutions/6690710/)_

```java
import java.util.*;

public class Solution3531_CountCoveredBuildings_Approach2 {
    public int countCoveredBuildings(int n, int[][] buildings) {
        Map<Integer, int[]> yRangeGivenX = new HashMap<>();
        Map<Integer, int[]> xRangeGivenY = new HashMap<>();
        
        for (int[] b : buildings) {
            int x = b[0], y = b[1];
            yRangeGivenX.putIfAbsent(x, new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE});
            yRangeGivenX.get(x)[0] = Math.min(yRangeGivenX.get(x)[0], y);
            yRangeGivenX.get(x)[1] = Math.max(yRangeGivenX.get(x)[1], y);

            xRangeGivenY.putIfAbsent(y, new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE});
            xRangeGivenY.get(y)[0] = Math.min(xRangeGivenY.get(y)[0], x);
            xRangeGivenY.get(y)[1] = Math.max(xRangeGivenY.get(y)[1], x);
        }
        
        int count = 0;
        for (int[] b : buildings) {
            int x = b[0], y = b[1];
            if (xRangeGivenY.get(y)[0] < x && x < xRangeGivenY.get(y)[1] &&
                yRangeGivenX.get(x)[0] < y && y < yRangeGivenX.get(x)[1]) {
                count++;
            }
        }
        
        return count;
    }
}
```

### 💡 Approach 3: Simple Intuitive Solution | Intuition -> Approach Tutorial  — [`Solution3531_CountCoveredBuildings_Approach3.java`](./Solution3531_CountCoveredBuildings_Approach3.java)

#### 📝 Explanation

**Intuition**

**Approach**

**Complexity**

- Time complexity:
O(nlogn)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/count-covered-buildings/solutions/7405807/)_

```java
import java.util.*;

public class Solution3531_CountCoveredBuildings_Approach3 {
    public int countCoveredBuildings(int n, int[][] buildings) {

        Map<Integer, TreeSet<Integer>> rowToCol = new HashMap<>();
        Map<Integer, TreeSet<Integer>> colToRow = new HashMap<>();
        for (int building[] : buildings) {
            int x = building[0], y = building[1];
            rowToCol.computeIfAbsent(x, k -> new TreeSet<>()).add(y);
            colToRow.computeIfAbsent(y, k -> new TreeSet<>()).add(x);
        }
        int cnt = 0;
        for (int building[] : buildings) {
            int x = building[0], y = building[1];
            
            TreeSet<Integer> cols = rowToCol.get(x);
            TreeSet<Integer> rows = colToRow.get(y);
            
            Integer left = cols.lower(y);
            Integer right = cols.higher(y);
            Integer up = rows.lower(x);
            Integer down = rows.higher(x);
            
            if ((left != null) && (right != null) && (up != null) && (down != null)) {
                cnt++;
            }
        }
        return cnt;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3531_CountCoveredBuildings_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3531_count_covered_buildings/java/Solution3531_CountCoveredBuildings_Approach1Test.java)
- [`Solution3531_CountCoveredBuildings_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3531_count_covered_buildings/java/Solution3531_CountCoveredBuildings_Approach2Test.java)
- [`Solution3531_CountCoveredBuildings_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3531_count_covered_buildings/java/Solution3531_CountCoveredBuildings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
