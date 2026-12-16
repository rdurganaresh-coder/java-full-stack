<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2646 — Minimize the Total Price of the Trips

### *Trees & Tries · Array, Dynamic Programming, Tree, Depth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2646** | 🔴 Hard | Array, Dynamic Programming, Tree, Depth-First Search, Graph Theory | [`Solution2646_MinimizeTheTotalPriceOfTheTrips.java`](./Solution2646_MinimizeTheTotalPriceOfTheTrips.java) | [Open Problem](https://leetcode.com/problems/minimize-the-total-price-of-the-trips/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There exists an undirected and unrooted tree with `n` nodes indexed from `0` to `n - 1`. You are given the integer `n` and a 2D integer array `edges` of length `n - 1`, where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

Each node has an associated price. You are given an integer array `price`, where `price[i]` is the price of the `i^th` node.

The **price sum** of a given path is the sum of the prices of all nodes lying on that path.

Additionally, you are given a 2D integer array `trips`, where `trips[i] = [start_i, end_i]` indicates that you start the `i^th` trip from the node `start_i` and travel to the node `end_i` by any path you like.

Before performing your first trip, you can choose some **non-adjacent** nodes and halve the prices.

Return _the minimum total price sum to perform all the given trips_.

**Example 1:**

![](./images/lc_2646_minimize_the_total_price_of_the_trips_img1.png)
    
    
    **Input:** n = 4, edges = [[0,1],[1,2],[1,3]], price = [2,2,10,6], trips = [[0,3],[2,1],[2,3]]
    **Output:** 23
    **Explanation:** The diagram above denotes the tree after rooting it at node 2. The first part shows the initial tree and the second part shows the tree after choosing nodes 0, 2, and 3, and making their price half.
    For the 1^st trip, we choose path [0,1,3]. The price sum of that path is 1 + 2 + 3 = 6.
    For the 2^nd trip, we choose path [2,1]. The price sum of that path is 2 + 5 = 7.
    For the 3^rd trip, we choose path [2,1,3]. The price sum of that path is 5 + 2 + 3 = 10.
    The total price sum of all trips is 6 + 7 + 10 = 23.
    It can be proven, that 23 is the minimum answer that we can achieve.
    

**Example 2:**

![](./images/lc_2646_minimize_the_total_price_of_the_trips_img2.png)
    
    
    **Input:** n = 2, edges = [[0,1]], price = [2,2], trips = [[0,0]]
    **Output:** 1
    **Explanation:** The diagram above denotes the tree after rooting it at node 0. The first part shows the initial tree and the second part shows the tree after choosing node 0, and making its price half.
    For the 1^st trip, we choose path [0]. The price sum of that path is 1.
    The total price sum of all trips is 1. It can be proven, that 1 is the minimum answer that we can achieve.
    

**Constraints:**

  * `1 <= n <= 50`
  * `edges.length == n - 1`
  * `0 <= a_i, b_i <= n - 1`
  * `edges` represents a valid tree.
  * `price.length == n`
  * `price[i]` is an even integer.
  * `1 <= price[i] <= 1000`
  * `1 <= trips.length <= 100`
  * `0 <= start_i, end_i <= n - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2646_MinimizeTheTotalPriceOfTheTrips.java`](./Solution2646_MinimizeTheTotalPriceOfTheTrips.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This problem has several steps.
1. Find shortest path in each trip using breadth-first search.
2. Count how many times each node appears in the trips.
2. Similar to [LC.337. House Robber III](https://leetcode.com/problems/house-robber-iii/). But this time, it is not rob or not rob, it is havle or whole (not havle), this step uses depth-first search.

**Approach**

<!-- Describe your approach to solving the problem. -->
Step 1 is straightforward, and use a parent array to record the parent of current node, then rebuild the path.

Step 2 use a hash map or a counter array to record how many times a node appears in all trips, it is computed in step 1.

Step 3 is a little tricky. Use (post-order) depth-first search and return two values: One value is current node is computed without halving, and the other value is computed with havling. When current node is halving, because its adjacent nodes must be whole (not havle), so that whole (not havle) contains neighbors whose values are whole. When current node is whole (not havle), its adjacent nodes can be either whole or halved, so that we take the minimum between whole (not havle) and havle.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n * numOfTrips).

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n).

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-total-price-of-the-trips/solutions/3422043/)_

```java
import java.util.*;

public class Solution2646_MinimizeTheTotalPriceOfTheTrips {
    public int minimumTotalPrice(int n, int[][] edges, int[] price, int[][] trips) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2646_MinimizeTheTotalPriceOfTheTripsTest.java`](../../../../../../test/java/leetcode/trees/lc_2646_minimize_the_total_price_of_the_trips/java/Solution2646_MinimizeTheTotalPriceOfTheTripsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
