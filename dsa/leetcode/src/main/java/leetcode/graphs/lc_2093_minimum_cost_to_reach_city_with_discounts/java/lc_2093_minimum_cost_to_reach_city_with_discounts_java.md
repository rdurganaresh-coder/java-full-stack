<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2093 — Minimum Cost to Reach City With Discounts

### *Graphs & Shortest Path · Graph Theory, Heap (Priority Queue), Shortest Path, Dijkstra's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2093** | 🟡 Medium | Graph Theory, Heap (Priority Queue), Shortest Path, Dijkstra's Algorithm | [`Solution2093_MinimumCostToReachCityWithDiscounts_Approach1.java`](./Solution2093_MinimumCostToReachCityWithDiscounts_Approach1.java) · [`Solution2093_MinimumCostToReachCityWithDiscounts_Approach2.java`](./Solution2093_MinimumCostToReachCityWithDiscounts_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-reach-city-with-discounts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/minimum-cost-to-reach-city-with-discounts/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2093_MinimumCostToReachCityWithDiscounts_Approach1.java`](./Solution2093_MinimumCostToReachCityWithDiscounts_Approach1.java)

```java
import java.util.*;

public class Solution2093_MinimumCostToReachCityWithDiscounts_Approach1 {

    public int minimumCost(int n, int[][] highways, int discounts) {
        // Construct the graph from the given highways array
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            graph.add(new ArrayList<>());
        }
        for (int[] highway : highways) {
            int u = highway[0], v = highway[1], toll = highway[2];
            graph.get(u).add(new int[] { v, toll });
            graph.get(v).add(new int[] { u, toll });
        }

        // Min-heap priority queue to store tuples of (cost, city, discounts used)
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            Comparator.comparingInt(a -> a[0])
        );
        pq.offer(new int[] { 0, 0, 0 }); // Start from city 0 with cost 0 and 0 discounts used

        // 2D array to track minimum distance to each city with a given number of discounts used
        int[][] dist = new int[n][discounts + 1];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[0][0] = 0;

        boolean[][] visited = new boolean[n][discounts + 1];

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int currentCost = current[0], city = current[1], discountsUsed =
                current[2];

            // Skip processing if already visited with the same number of discounts used
            if (visited[city][discountsUsed]) {
                continue;
            }
            visited[city][discountsUsed] = true;

            // Explore all neighbors of the current city
            for (int[] neighbor : graph.get(city)) {
                int nextCity = neighbor[0], toll = neighbor[1];

                // Case 1: Move to the neighbor without using a discount
                if (currentCost + toll < dist[nextCity][discountsUsed]) {
                    dist[nextCity][discountsUsed] = currentCost + toll;
                    pq.offer(
                        new int[] {
                            dist[nextCity][discountsUsed],
                            nextCity,
                            discountsUsed,
                        }
                    );
                }

                // Case 2: Move to the neighbor using a discount if available
                if (discountsUsed < discounts) {
                    int newCostWithDiscount = currentCost + toll / 2;
                    if (
                        newCostWithDiscount < dist[nextCity][discountsUsed + 1]
                    ) {
                        dist[nextCity][discountsUsed + 1] = newCostWithDiscount;
                        pq.offer(
                            new int[] {
                                newCostWithDiscount,
                                nextCity,
                                discountsUsed + 1,
                            }
                        );
                    }
                }
            }
        }

        // Find the minimum cost to reach city n-1 with any number of discounts used
        int minCost = Integer.MAX_VALUE;
        for (int d = 0; d <= discounts; ++d) {
            minCost = Math.min(minCost, dist[n - 1][d]);
        }
        return minCost == Integer.MAX_VALUE ? -1 : minCost;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2093_MinimumCostToReachCityWithDiscounts_Approach2.java`](./Solution2093_MinimumCostToReachCityWithDiscounts_Approach2.java)

```java
import java.util.*;

public class Solution2093_MinimumCostToReachCityWithDiscounts_Approach2 {

    public int minimumCost(int n, int[][] highways, int discounts) {
        // Construct the graph from the given highways array
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            graph.add(new ArrayList<>());
        }
        for (int[] highway : highways) {
            int u = highway[0], v = highway[1], toll = highway[2];
            graph.get(u).add(new int[] { v, toll });
            graph.get(v).add(new int[] { u, toll });
        }

        // Min-heap priority queue to store tuples of (cost, city, discounts used)
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            Comparator.comparingInt(a -> a[0])
        );
        pq.offer(new int[] { 0, 0, 0 }); // Start from city 0 with cost 0 and 0 discounts used

        // 2D array to track minimum distance to each city with a given number of discounts used
        int[][] dist = new int[n][discounts + 1];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[0][0] = 0;

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int currentCost = current[0], city = current[1], discountsUsed =
                current[2];

            // If this cost is already higher than the known minimum, skip it
            if (currentCost > dist[city][discountsUsed]) {
                continue;
            }

            // Explore all neighbors of the current city
            for (int[] neighbor : graph.get(city)) {
                int nextCity = neighbor[0], toll = neighbor[1];

                // Case 1: Move to the neighbor without using a discount
                if (currentCost + toll < dist[nextCity][discountsUsed]) {
                    dist[nextCity][discountsUsed] = currentCost + toll;
                    pq.offer(
                        new int[] {
                            dist[nextCity][discountsUsed],
                            nextCity,
                            discountsUsed,
                        }
                    );
                }

                // Case 2: Move to the neighbor using a discount if available
                if (discountsUsed < discounts) {
                    int newCostWithDiscount = currentCost + toll / 2;
                    if (
                        newCostWithDiscount < dist[nextCity][discountsUsed + 1]
                    ) {
                        dist[nextCity][discountsUsed + 1] = newCostWithDiscount;
                        pq.offer(
                            new int[] {
                                newCostWithDiscount,
                                nextCity,
                                discountsUsed + 1,
                            }
                        );
                    }
                }
            }
        }

        // Find the minimum cost to reach city n-1 with any number of discounts used
        int minCost = Integer.MAX_VALUE;
        for (int d = 0; d <= discounts; ++d) {
            minCost = Math.min(minCost, dist[n - 1][d]);
        }
        return minCost == Integer.MAX_VALUE ? -1 : minCost;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2093_MinimumCostToReachCityWithDiscounts_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2093_minimum_cost_to_reach_city_with_discounts/java/Solution2093_MinimumCostToReachCityWithDiscounts_Approach1Test.java)
- [`Solution2093_MinimumCostToReachCityWithDiscounts_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2093_minimum_cost_to_reach_city_with_discounts/java/Solution2093_MinimumCostToReachCityWithDiscounts_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
