<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2473 — Minimum Cost to Buy Apples

### *Graphs & Shortest Path · Array, Graph Theory, Heap (Priority Queue), Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2473** | 🟡 Medium | Array, Graph Theory, Heap (Priority Queue), Shortest Path | [`Solution2473_MinimumCostToBuyApples_Approach1.java`](./Solution2473_MinimumCostToBuyApples_Approach1.java) · [`Solution2473_MinimumCostToBuyApples_Approach2.java`](./Solution2473_MinimumCostToBuyApples_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-buy-apples/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/minimum-cost-to-buy-apples/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2473_MinimumCostToBuyApples_Approach1.java`](./Solution2473_MinimumCostToBuyApples_Approach1.java)

```java
import java.util.*;

public class Solution2473_MinimumCostToBuyApples_Approach1 {
    public long[] minCost(int n, int[][] roads, int[] appleCost, int k) {
        // Store the graph as a list of lists
        // The rows represent the cities (vertices)
        // The columns store an adjacency list of road, cost pairs (edge, weight)
        List<List<Pair<Integer, Integer>>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // Add each road to the graph using adjacency lists
        // Store each city at graph[city - 1]
        for (int[] road : roads) {
            int cityA = road[0] - 1, cityB = road[1] - 1, cost = road[2];
            graph.get(cityA).add(new Pair<Integer, Integer>(cityB, cost));
            graph.get(cityB).add(new Pair<Integer, Integer>(cityA, cost));
        }

        // Find the minimum cost to buy an apple starting in each city
        long[] result = new long[n];
        for (int startCity = 0; startCity < n; startCity++) {
            result[startCity] = shortestPath(startCity, graph, appleCost, k, n);
        }

        return result;
    }

    // Finds the minimum cost to buy an apple from the start city
    private long shortestPath(int startCity, List<List<Pair<Integer, Integer>>> graph,
                              int[] appleCost, int k, int n) {
        // Stores the travel cost reach each city from the start city
        int[] travelCosts = new int[n];
        Arrays.fill(travelCosts, Integer.MAX_VALUE);
        travelCosts[startCity] = 0;

        // Initialize the heap (priority queue) with the starting city
        Queue<int[]> heap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        heap.offer(new int[] { 0, startCity });
        long minCost = Integer.MAX_VALUE;

        while (!heap.isEmpty()) {
            // Remove the city with the minimum cost from the top of the heap
            int[] current = heap.poll();
            int travelCost = current[0];
            int currCity = current[1];

            // Update the min cost if the curr city has a smaller total cost
            minCost = Math.min(minCost, 
                               (long) appleCost[currCity] + (k + 1) * travelCost);

            // Add each neighboring city to the heap if an apple is cheaper
            for (Pair<Integer, Integer> next : graph.get(currCity)) {
                int neighbor = next.getKey();
                int nextCost = travelCost + next.getValue();
                if (nextCost < travelCosts[neighbor]) {
                    travelCosts[neighbor] = nextCost;
                    heap.offer(new int[] { nextCost, neighbor });
                }
            }
        }
        return minCost;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2473_MinimumCostToBuyApples_Approach2.java`](./Solution2473_MinimumCostToBuyApples_Approach2.java)

```java
import java.util.*;

public class Solution2473_MinimumCostToBuyApples_Approach2 {
    public long[] minCost(int n, int[][] roads, int[] appleCost, int k) {
        // Store the graph as a list of lists
        // Each element of the outer list represents a city,
        // and each inner list contains pairs of neighboring city and its cost
        List<List<Pair<Integer, Integer>>> graph = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            graph.add(new ArrayList<>());
        }
        
        // Add each road to the graph using adjacency lists
        // Store each city at `graph[city - 1]`
        for (int[] road : roads) {
            int cityA = road[0] - 1, cityB = road[1] - 1, cost = road[2];
            graph.get(cityA).add(new Pair<Integer, Integer>(cityB, cost));
            graph.get(cityB).add(new Pair<Integer, Integer>(cityA, cost));
        }

        // Store the cost to buy an apple in each city 
        // without traveling in the result
        long[] result = new long[n];
        for (int startCity = 0; startCity < n; startCity++) {
            result[startCity] = appleCost[startCity];
        }
        
        // Initialize the min heap (priority queue) with each starting city
        // Each element of the heap is a pair with the cost and city
        Queue<Pair<Long, Integer>> heap = new PriorityQueue<>((a, b) -> 
                Long.compare(a.getKey(), b.getKey()));
        for (int startCity = 0; startCity < n; startCity++) {
            heap.add(new Pair<>((long)appleCost[startCity], startCity));
        }
        
        // Find the minimum cost to buy an apple starting in each city
        while (!heap.isEmpty()) {
            Pair<Long, Integer> current = heap.poll();
            long totalCost = current.getKey();
            int currCity = current.getValue();
            
            // If we have already found a path to buy an apple
            // for cheaper than the local apple cost, skip this city
            if (result[currCity] < totalCost)
                continue;
            
            // Add each neighboring city to the heap if it is cheaper to
            // start there, travel to the current city and buy an apple 
            // than buy in the neighboring city
            for (Pair<Integer, Integer> next : graph.get(currCity)) {
                int neighbor = next.getKey(), cost = next.getValue();
                if (result[neighbor] > result[currCity] + (k + 1) * cost) {
                    result[neighbor] = result[currCity] + (k + 1) * cost;
                    heap.add(new Pair<Long, Integer>(result[neighbor], neighbor));
                }
            }
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2473_MinimumCostToBuyApples_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2473_minimum_cost_to_buy_apples/java/Solution2473_MinimumCostToBuyApples_Approach1Test.java)
- [`Solution2473_MinimumCostToBuyApples_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2473_minimum_cost_to_buy_apples/java/Solution2473_MinimumCostToBuyApples_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
