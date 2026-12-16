<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1595 — Minimum Cost to Connect Two Groups of Points

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation, Matrix, Bitmask, Bipartite Graph, Successive Shortest Path Algorithm, Matching (Graph), Minimum-Cost Flow, Flow Network*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1595** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Matrix, Bitmask, Bipartite Graph, Successive Shortest Path Algorithm, Matching (Graph), Minimum-Cost Flow, Flow Network | [`Solution1595_MinimumCostToConnectTwoGroupsOfPoints.java`](./Solution1595_MinimumCostToConnectTwoGroupsOfPoints.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-connect-two-groups-of-points/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two groups of points where the first group has `size_1` points, the second group has `size_2` points, and `size_1 >= size_2`.

The `cost` of the connection between any two points are given in an `size_1 x size_2` matrix where `cost[i][j]` is the cost of connecting point `i` of the first group and point `j` of the second group. The groups are connected if **each point in both groups is connected to one or more points in the opposite group**. In other words, each point in the first group must be connected to at least one point in the second group, and each point in the second group must be connected to at least one point in the first group.

Return _the minimum cost it takes to connect the two groups_.

**Example 1:**

![](./images/lc_1595_minimum_cost_to_connect_two_groups_of_points_img1.jpg)
    
    
    **Input:** cost = [[15, 96], [36, 2]]
    **Output:** 17
    **Explanation** : The optimal way of connecting the groups is:
    1--A
    2--B
    This results in a total cost of 17.
    

**Example 2:**

![](./images/lc_1595_minimum_cost_to_connect_two_groups_of_points_img2.jpg)
    
    
    **Input:** cost = [[1, 3, 5], [4, 1, 1], [1, 5, 3]]
    **Output:** 4
    **Explanation** : The optimal way of connecting the groups is:
    1--A
    2--B
    2--C
    3--A
    This results in a total cost of 4.
    Note that there are multiple points connected to point 2 in the first group and point A in the second group. This does not matter as there is no limit to the number of points that can be connected. We only care about the minimum total cost.
    

**Example 3:**
    
    
    **Input:** cost = [[2, 5, 1], [3, 4, 7], [8, 1, 2], [6, 2, 4], [3, 8, 8]]
    **Output:** 10
    

**Constraints:**

  * `size_1 == cost.length`
  * `size_2 == cost[i].length`
  * `1 <= size_1, size_2 <= 12`
  * `size_1 >= size_2`
  * `0 <= cost[i][j] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 1595. Minimum Cost to Connect Two Groups of Points solution, beats 98% — [`Solution1595_MinimumCostToConnectTwoGroupsOfPoints.java`](./Solution1595_MinimumCostToConnectTwoGroupsOfPoints.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

We know 1 <= size1, size2 <= 12, so it is possible to brute force it,
Each time hanlde one point, util complete process all points.
Include two part:
If current point is in group1, just try dfs connect to every group2 situation.
If current point is in group2, just find the min cost connect to group1.

Time spend is about 397ms, since it is brute force probably not very fast.
To improve is using the bit mask just as other discuss mentioned, then it will be able to cache the minCost for all the connected status.

After cache, time cost is reduce to 75ms

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-connect-two-groups-of-points/solutions/855222/)_

```java
import java.util.*;

public class Solution1595_MinimumCostToConnectTwoGroupsOfPoints {
    int[][] dp;
    int[] minCost;
    int[][] c;
    int m, n;
    public int connectTwoGroups(List<List<Integer>> cost) {
        m = cost.size();
        n = cost.get(0).size();
        c = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) 
                c[i][j] = cost.get(i).get(j);
        }
        minCost = new int[n];
        Arrays.fill(minCost, Integer.MAX_VALUE);
        for (int j = 0; j < n; j++) {
            for (int i = 0; i < m; i++) 
                minCost[j] = Math.min(minCost[j], c[i][j]);
        }
        dp = new int[m + 1][1 << n];
        for (int[] row : dp)
            Arrays.fill(row, -1);
        return solve(0, 0);
    }

    int solve(int i, int mask) {
        if (dp[i][mask] != -1)
            return dp[i][mask];
        if (i == m) {
            int ans = 0;
            for (int j = 0; j < n; j++) {
                if ((mask & (1 << j)) == 0)
                    ans += minCost[j];
            }
            return dp[i][mask] = ans;
        }
        int ans = Integer.MAX_VALUE;
        for (int j = 0; j < n; j++) {
            ans = Math.min(ans,
                    c[i][j] + solve(i + 1, mask | (1 << j)));
        }
        return dp[i][mask] = ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1595_MinimumCostToConnectTwoGroupsOfPointsTest.java`](../../../../../../test/java/leetcode/dp/lc_1595_minimum_cost_to_connect_two_groups_of_points/java/Solution1595_MinimumCostToConnectTwoGroupsOfPointsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
