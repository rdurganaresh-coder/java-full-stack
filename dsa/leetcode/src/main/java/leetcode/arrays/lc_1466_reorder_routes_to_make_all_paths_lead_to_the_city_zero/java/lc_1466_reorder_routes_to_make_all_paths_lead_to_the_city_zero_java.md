<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1466 — Reorder Routes to Make All Paths Lead to the City Zero

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1466** | 🟡 Medium | Depth-First Search, Breadth-First Search, Graph Theory | [`Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1.java`](./Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1.java) · [`Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2.java`](./Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2.java) · [`Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach3.java`](./Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach3.java) | [Open Problem](https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` cities numbered from `0` to `n - 1` and `n - 1` roads such that there is only one way to travel between two different cities (this network form a tree). Last year, The ministry of transport decided to orient the roads in one direction because they are too narrow.

Roads are represented by `connections` where `connections[i] = [a_i, b_i]` represents a road from city `a_i` to city `b_i`.

This year, there will be a big event in the capital (city `0`), and many people want to travel to this city.

Your task consists of reorienting some roads such that each city can visit the city `0`. Return the **minimum** number of edges changed.

It's **guaranteed** that each city can reach city `0` after reorder.

**Example 1:**

![](./images/lc_1466_reorder_routes_to_make_all_paths_lead_to_the_city_zero_img1.png)
    
    
    **Input:** n = 6, connections = [[0,1],[1,3],[2,3],[4,0],[4,5]]
    **Output:** 3
    **Explanation:** Change the direction of edges show in red such that each node can reach the node 0 (capital).
    

**Example 2:**

![](./images/lc_1466_reorder_routes_to_make_all_paths_lead_to_the_city_zero_img2.png)
    
    
    **Input:** n = 5, connections = [[1,0],[1,2],[3,2],[3,4]]
    **Output:** 2
    **Explanation:** Change the direction of edges show in red such that each node can reach the node 0 (capital).
    

**Example 3:**
    
    
    **Input:** n = 3, connections = [[1,0],[2,0]]
    **Output:** 0
    

**Constraints:**

  * `2 <= n <= 5 * 10^4`
  * `connections.length == n - 1`
  * `connections[i].length == 2`
  * `0 <= a_i, b_i <= n - 1`
  * `a_i != b_i`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1.java`](./Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

We can use DFS to traverse the tree and change the direction of edges if needed.

**Approach**

First, we create an adjacency list to represent the tree. Each node in the list contains a list of its neighbors.

To change the direction of edges, we assign a direction to each edge. If an edge goes from node i to node j, we represent it as i -> j. If an edge goes from node j to node i, we represent it as j -> -i.

Then, we start DFS from node 0. We mark visited nodes to avoid revisiting them. If we reach a node i that has not been visited before, it means we need to change the direction of the edge that leads to node i. We do this by adding 1 to the result if the edge is directed from node j to node i (i.e., j -> i), and 0 otherwise (i.e., j -> -i).

We repeat this process until all nodes have been visited.

Finally, we return the total number of edges that we have changed.

**Complexity**

- Time complexity: O(n), where n is the number of nodes in the tree. We traverse the tree once using DFS.

- Space complexity: O(n), where n is the number of nodes in the tree. We use a boolean array to keep track of visited nodes. Also, we use an adjacency list to represent the tree, which requires O(n) space.

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Please Upvote\uD83D\uDC4D\uD83D\uDC4D**

**Please Comment\uD83D\uDC4D\uD83D\uDC4D**

_Explanation source: [original post](https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/solutions/3334051/)_

```java
import java.util.*;

public class Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1 {
    int count = 0;

    public void dfs(int node, int parent, Map<Integer, List<List<Integer>>> adj) {
        if (!adj.containsKey(node)) {
            return;
        }
        for (List<Integer> nei : adj.get(node)) {
            int neighbor = nei.get(0);
            int sign = nei.get(1);
            if (neighbor != parent) {
                count += sign;
                dfs(neighbor, node, adj);
            }
        }
    }

    public int minReorder(int n, int[][] connections) {
        Map<Integer, List<List<Integer>>> adj = new HashMap<>();
        for (int[] connection : connections) {
            adj.computeIfAbsent(connection[0], k -> new ArrayList<List<Integer>>()).add(
                    Arrays.asList(connection[1], 1));
            adj.computeIfAbsent(connection[1], k -> new ArrayList<List<Integer>>()).add(
                    Arrays.asList(connection[0], 0));
        }
        dfs(0, -1, adj);
        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2.java`](./Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2.java)

```java
import java.util.*;

public class Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2 {
    int count = 0;

    public void bfs(int node, int n, Map<Integer, List<List<Integer>>> adj) {
        Queue<Integer> q = new LinkedList<>();
        boolean[] visit = new boolean[n];
        q.offer(node);
        visit[node] = true;

        while (!q.isEmpty()) {
            node = q.poll();
            if (!adj.containsKey(node)) {
                continue;
            }
            for (List<Integer> nei : adj.get(node)) {
                int neighbor = nei.get(0);
                int sign = nei.get(1);
                if (!visit[neighbor]) {
                    count += sign;
                    visit[neighbor] = true;
                    q.offer(neighbor);
                }
            }
        }
    }

    public int minReorder(int n, int[][] connections) {
        Map<Integer, List<List<Integer>>> adj = new HashMap<>();
        for (int[] connection : connections) {
            adj.computeIfAbsent(connection[0], k -> new ArrayList<List<Integer>>()).add(
                    Arrays.asList(connection[1], 1));
            adj.computeIfAbsent(connection[1], k -> new ArrayList<List<Integer>>()).add(
                    Arrays.asList(connection[0], 0));
        }
        bfs(0, n, adj);
        return count;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach3.java`](./Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach3.java)

```java
import java.util.*;

public class Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach3 {
    int res = 0;
    HashMap<Integer, List<Integer>> graph = new HashMap<>();
    HashSet<String> oldEdges = new HashSet<>();

    public int minReorder(int n, int[][] connections) {
        HashSet<Integer> visited = new HashSet<>();
        for (int[] edges : connections){
            int a = edges[0], b = edges[1];
            String s = a + "->" + b;
            oldEdges.add(s);
            graph.computeIfAbsent(a, val -> new ArrayList<>()).add(b);
            graph.computeIfAbsent(b, val -> new ArrayList<>()).add(a);
        }
        dfs(0, -1, visited);
        return res-1;
    }

    private void dfs(int curr, int parent, HashSet<Integer> visited) {
        if (visited.contains(curr))
            return;
        visited.add(curr);
        String s = curr + "->" + parent;
        if (!oldEdges.contains(s))
            res++;
        for (int child : graph.get(curr)){
            dfs(child, curr, visited);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1466_reorder_routes_to_make_all_paths_lead_to_the_city_zero/java/Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1Test.java)
- [`Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1466_reorder_routes_to_make_all_paths_lead_to_the_city_zero/java/Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2Test.java)
- [`Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1466_reorder_routes_to_make_all_paths_lead_to_the_city_zero/java/Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
