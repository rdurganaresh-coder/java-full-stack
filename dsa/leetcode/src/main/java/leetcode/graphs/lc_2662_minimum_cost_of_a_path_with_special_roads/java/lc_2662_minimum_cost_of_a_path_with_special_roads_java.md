<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2662 — Minimum Cost of a Path With Special Roads

### *Graphs & Shortest Path · Array, Graph Theory, Heap (Priority Queue), Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2662** | 🟡 Medium | Array, Graph Theory, Heap (Priority Queue), Shortest Path | [`Solution2662_MinimumCostOfAPathWithSpecialRoads.java`](./Solution2662_MinimumCostOfAPathWithSpecialRoads.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-of-a-path-with-special-roads/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `start` where `start = [startX, startY]` represents your initial position `(startX, startY)` in a 2D space. You are also given the array `target` where `target = [targetX, targetY]` represents your target position `(targetX, targetY)`.

The **cost** of going from a position `(x1, y1)` to any other position in the space `(x2, y2)` is `|x2 - x1| + |y2 - y1|`.

There are also some **special roads**. You are given a 2D array `specialRoads` where `specialRoads[i] = [x1_i, y1_i, x2_i, y2_i, cost_i]` indicates that the `i^th` special road goes in **one direction** from `(x1_i, y1_i)` to `(x2_i, y2_i)` with a cost equal to `cost_i`. You can use each special road any number of times.

Return the **minimum** cost required to go from `(startX, startY)` to `(targetX, targetY)`.

**Example 1:**

**Input:** start = [1,1], target = [4,5], specialRoads = [[1,2,3,3,2],[3,4,4,5,1]]

**Output:** 5

**Explanation:**

  1. (1,1) to (1,2) with a cost of |1 - 1| + |2 - 1| = 1.
  2. (1,2) to (3,3). Use `specialRoads[0]` with the cost 2.
  3. (3,3) to (3,4) with a cost of |3 - 3| + |4 - 3| = 1.
  4. (3,4) to (4,5). Use `specialRoads[1]` with the cost 1.



So the total cost is 1 + 2 + 1 + 1 = 5.

**Example 2:**

**Input:** start = [3,2], target = [5,7], specialRoads = [[5,7,3,2,1],[3,2,3,4,4],[3,3,5,5,5],[3,4,5,6,6]]

**Output:** 7

**Explanation:**

It is optimal not to use any special edges and go directly from the starting to the ending position with a cost |5 - 3| + |7 - 2| = 7.

Note that the `specialRoads[0]` is directed from (5,7) to (3,2).

**Example 3:**

**Input:** start = [1,1], target = [10,4], specialRoads = [[4,2,1,1,3],[1,2,7,4,4],[10,3,6,1,2],[6,1,1,2,3]]

**Output:** 8

**Explanation:**

  1. (1,1) to (1,2) with a cost of |1 - 1| + |2 - 1| = 1.
  2. (1,2) to (7,4). Use `specialRoads[1]` with the cost 4.
  3. (7,4) to (10,4) with a cost of |10 - 7| + |4 - 4| = 3.



**Constraints:**

  * `start.length == target.length == 2`
  * `1 <= startX <= targetX <= 10^5`
  * `1 <= startY <= targetY <= 10^5`
  * `1 <= specialRoads.length <= 200`
  * `specialRoads[i].length == 5`
  * `startX <= x1_i, x2_i <= targetX`
  * `startY <= y1_i, y2_i <= targetY`
  * `1 <= cost_i <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2662_MinimumCostOfAPathWithSpecialRoads.java`](./Solution2662_MinimumCostOfAPathWithSpecialRoads.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please Upvote as it really motivates me \uD83C\uDD99\uD83C\uDD99\uD83C\uDD99**

**Intuition & Approach**

The problem is to find the minimum cost to travel from the start point to the target point, given a set of special roads that can be used to reduce the cost of travel.

The approach is to first filter out the special roads that are not useful, i.e., the roads that have a cost greater than the distance between their endpoints. This is because such roads cannot be used to reduce the cost of travel.
Then uses Dijkstra\'s algorithm to find the shortest path from the start point to all other points in the graph, taking into account the special roads that were filtered in the previous step. The algorithm maintains a priority queue (heap) of nodes to visit, sorted by their distance from the start point. At each step, the algorithm visits the node with the smallest distance and updates the distances of its neighbors if a shorter path is found.
The distances are stored in a map, where the keys are pairs of coordinates (as lists) and the values are the distances. The map is initialized with the start point having a distance of 0.
After the distances are computed, the code computes the minimum cost to travel from the start point to the target point, taking into account the special roads. It does this by iterating over the filtered special roads and computing the cost of traveling from the start point to one endpoint of the road, then from the other endpoint of the road to the target point, and adding the cost of the road itself. The minimum of these costs is returned as the answer.
The intuition behind the approach is that by filtering out the useless special roads, the algorithm can focus on finding the shortest path using the useful special roads and the regular roads. By using Dijkstra\'s algorithm, the algorithm can efficiently find the shortest path from the start point to all other points in the graph. Finally, by computing the cost of traveling through the special roads separately, the algorithm can find the minimum cost to travel from the start point to the target point.

**Complexity**

TC: O(N log N), where N is the total number of vertices in the graph. This is because the code uses Dijkstra\'s algorithm, which has a time complexity of O(N log N) when implemented using a priority queue. The filtering of useless special roads takes O(M) time, where M is the number of special roads, but since M is at most N^2, this can be considered negligible compared to the time complexity of Dijkstra\'s algorithm.
SC: O(N), where N is the total number of vertices in the graph. This is because the code uses a map to store the distances of each vertex from the start vertex, and the map can have at most N entries. The priority queue used in Dijkstra\'s algorithm can also have at most N entries. The space used by the filtered special roads and other variables is negligible compared to the space used by the map and priority queue.
Overall, the time and space complexity of the given code are reasonable and efficient for the problem size.

**Please Upvote as it really motivates me \uD83C\uDD99\uD83C\uDD99\uD83C\uDD99**

**Please Upvote\uD83D\uDC4D\uD83D\uDC4D**

Thanks for visiting my solution.\uD83D\uDE0A Keep Learning
It\'s a simple way to show your appreciation and
keep me motivated. Thank you! \uD83D\uDE0A

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-of-a-path-with-special-roads/solutions/3470870/)_

```java
import java.util.*;

public class Solution2662_MinimumCostOfAPathWithSpecialRoads {
    public int minimumCost(int[] start, int[] target, int[][] specialRoads) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2662_MinimumCostOfAPathWithSpecialRoadsTest.java`](../../../../../../test/java/leetcode/graphs/lc_2662_minimum_cost_of_a_path_with_special_roads/java/Solution2662_MinimumCostOfAPathWithSpecialRoadsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
