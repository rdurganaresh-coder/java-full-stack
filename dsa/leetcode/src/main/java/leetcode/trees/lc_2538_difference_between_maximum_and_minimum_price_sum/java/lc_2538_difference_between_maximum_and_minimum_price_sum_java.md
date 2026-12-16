<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2538 — Difference Between Maximum and Minimum Price Sum

### *Trees & Tries · Array, Dynamic Programming, Tree, Depth-First Search, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2538** | 🔴 Hard | Array, Dynamic Programming, Tree, Depth-First Search, DP on Trees | [`Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum.java`](./Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum.java) | [Open Problem](https://leetcode.com/problems/difference-between-maximum-and-minimum-price-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There exists an undirected and initially unrooted tree with `n` nodes indexed from `0` to `n - 1`. You are given the integer `n` and a 2D integer array `edges` of length `n - 1`, where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

Each node has an associated price. You are given an integer array `price`, where `price[i]` is the price of the `i^th` node.

The **price sum** of a given path is the sum of the prices of all nodes lying on that path.

The tree can be rooted at any node `root` of your choice. The incurred **cost** after choosing `root` is the difference between the maximum and minimum **price sum** amongst all paths starting at `root`.

Return _the**maximum** possible **cost**_ _amongst all possible root choices_.

**Example 1:**

![](./images/lc_2538_difference_between_maximum_and_minimum_price_sum_img1.png)
    
    
    **Input:** n = 6, edges = [[0,1],[1,2],[1,3],[3,4],[3,5]], price = [9,8,7,6,10,5]
    **Output:** 24
    **Explanation:** The diagram above denotes the tree after rooting it at node 2. The first part (colored in red) shows the path with the maximum price sum. The second part (colored in blue) shows the path with the minimum price sum.
    - The first path contains nodes [2,1,3,4]: the prices are [7,8,6,10], and the sum of the prices is 31.
    - The second path contains the node [2] with the price [7].
    The difference between the maximum and minimum price sum is 24. It can be proved that 24 is the maximum cost.
    

**Example 2:**

![](./images/lc_2538_difference_between_maximum_and_minimum_price_sum_img2.png)
    
    
    **Input:** n = 3, edges = [[0,1],[1,2]], price = [1,1,1]
    **Output:** 2
    **Explanation:** The diagram above denotes the tree after rooting it at node 0. The first part (colored in red) shows the path with the maximum price sum. The second part (colored in blue) shows the path with the minimum price sum.
    - The first path contains nodes [0,1,2]: the prices are [1,1,1], and the sum of the prices is 3.
    - The second path contains node [0] with a price [1].
    The difference between the maximum and minimum price sum is 2. It can be proved that 2 is the maximum cost.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `edges.length == n - 1`
  * `0 <= a_i, b_i <= n - 1`
  * `edges` represents a valid tree.
  * `price.length == n`
  * `1 <= price[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Pure Recursion: Tree Diameter — [`Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum.java`](./Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

_Explanation source: [original post](https://leetcode.com/problems/difference-between-maximum-and-minimum-price-sum/solutions/8219112/)_

```java
import java.util.*;

public class Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum {
    public long maxOutput(int n, int[][] edges, int[] price) {
        List<List<Integer>> graph = buildGraph(edges);
        long[] result = new long[]{0};
        recursion(0, -1, graph, price, result);
        return result[0];
    }

    private MaxDownInfo recursion(
        int node, int prev, List<List<Integer>> graph, int[] price,
        long[] result
    ) {
        // initialize
        long withLeaf = price[node];
        long withoutLeaf = 0;

        // subproblems & recursion rule
        for (int nei: graph.get(node)) {
            if (nei == prev) continue;

            MaxDownInfo info = recursion(nei, node, graph, price, result);
            long childWithLeaf = info.withLeaf;
            long childWithoutLeaf = info.withoutLeaf;

            // update result
            result[0] = Math.max(result[0], withLeaf + childWithoutLeaf);
            result[0] = Math.max(result[0], withoutLeaf + childWithLeaf);

            // update curr node's info
            withLeaf = Math.max(withLeaf, price[node] + childWithLeaf);
            withoutLeaf = Math.max(withoutLeaf, price[node] + childWithoutLeaf);
        }

        return new MaxDownInfo(withLeaf, withoutLeaf);
    }

    private List<List<Integer>> buildGraph(int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < edges.length + 1; i++)
            graph.add(new ArrayList<>());

        for (int[] edge: edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        return graph;
    }
}

class MaxDownInfo {
    long withLeaf;
    long withoutLeaf;

    public MaxDownInfo(long l1, long l2) {
        this.withLeaf = l1;
        this.withoutLeaf = l2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2538_DifferenceBetweenMaximumAndMinimumPriceSumTest.java`](../../../../../../test/java/leetcode/trees/lc_2538_difference_between_maximum_and_minimum_price_sum/java/Solution2538_DifferenceBetweenMaximumAndMinimumPriceSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
