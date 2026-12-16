<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2192 — All Ancestors of a Node in a Directed Acyclic Graph

### *Graphs & Shortest Path · Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Directed Acyclic Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2192** | 🟡 Medium | Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Directed Acyclic Graph | [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach1.java`](./Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach1.java) · [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2.java`](./Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2.java) · [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3.java`](./Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3.java) | [Open Problem](https://leetcode.com/problems/all-ancestors-of-a-node-in-a-directed-acyclic-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `n` representing the number of nodes of a **Directed Acyclic Graph** (DAG). The nodes are numbered from `0` to `n - 1` (**inclusive**).

You are also given a 2D integer array `edges`, where `edges[i] = [from_i, to_i]` denotes that there is a **unidirectional** edge from `from_i` to `to_i` in the graph.

Return _a list_ `answer` _, where_`answer[i]`_is the**list of ancestors** of the_ `i^th` _node, sorted in**ascending order**_.

A node `u` is an **ancestor** of another node `v` if `u` can reach `v` via a set of edges.

**Example 1:**

![](./images/lc_2192_all_ancestors_of_a_node_in_a_directed_acyclic_graph_img1.png)
    
    
    **Input:** n = 8, edgeList = [[0,3],[0,4],[1,3],[2,4],[2,7],[3,5],[3,6],[3,7],[4,6]]
    **Output:** [[],[],[],[0,1],[0,2],[0,1,3],[0,1,2,3,4],[0,1,2,3]]
    **Explanation:**
    The above diagram represents the input graph.
    - Nodes 0, 1, and 2 do not have any ancestors.
    - Node 3 has two ancestors 0 and 1.
    - Node 4 has two ancestors 0 and 2.
    - Node 5 has three ancestors 0, 1, and 3.
    - Node 6 has five ancestors 0, 1, 2, 3, and 4.
    - Node 7 has four ancestors 0, 1, 2, and 3.
    

**Example 2:**

![](./images/lc_2192_all_ancestors_of_a_node_in_a_directed_acyclic_graph_img2.png)
    
    
    **Input:** n = 5, edgeList = [[0,1],[0,2],[0,3],[0,4],[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
    **Output:** [[],[0],[0,1],[0,1,2],[0,1,2,3]]
    **Explanation:**
    The above diagram represents the input graph.
    - Node 0 does not have any ancestor.
    - Node 1 has one ancestor 0.
    - Node 2 has two ancestors 0 and 1.
    - Node 3 has three ancestors 0, 1, and 2.
    - Node 4 has four ancestors 0, 1, 2, and 3.
    

**Constraints:**

  * `1 <= n <= 1000`
  * `0 <= edges.length <= min(2000, n * (n - 1) / 2)`
  * `edges[i].length == 2`
  * `0 <= from_i, to_i <= n - 1`
  * `from_i != to_i`
  * There are no duplicate edges.
  * The graph is **directed** and **acyclic**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach1.java`](./Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**:
* DFS on each node `x`
* For every node `ch` that is found after node `x` in dfs, add `x` as parent of `ch`

**Steps**:
* Record the direct children of each node in a graph. Can be implemented using nested vectors or hashmap of lists.
* Run DFS for each node in graph
* For every subsequent node that is found after dfs starting from x, add x as parent of subsequent node in ans

*If dfs from x is like:*

*x is added as parent for 3, 5, 1, 8, 0*

_Explanation source: [original post](https://leetcode.com/problems/all-ancestors-of-a-node-in-a-directed-acyclic-graph/solutions/1821935/)_

```java
import java.util.*;

public class Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach1 {

    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        // Initialize adjacency list for the graph
        List<Integer>[] adjacencyList = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adjacencyList[i] = new ArrayList<>();
        }

        // Populate the adjacency list with reversed edges
        for (int[] edge : edges) {
            int from = edge[0];
            int to = edge[1];
            adjacencyList[to].add(from);
        }

        List<List<Integer>> ancestorsList = new ArrayList<>();

        // For each node, find all its ancestors (children in reversed graph)
        for (int i = 0; i < n; i++) {
            List<Integer> ancestors = new ArrayList<>();
            Set<Integer> visited = new HashSet<>();
            findChildren(i, adjacencyList, visited);
            // Add visited nodes to the current nodes' ancestor list
            for (int node = 0; node < n; node++) {
                if (node == i) continue;
                if (visited.contains(node)) ancestors.add(node);
            }
            ancestorsList.add(ancestors);
        }

        return ancestorsList;
    }

    // Helper method to perform DFS and find all children of a given node
    private void findChildren(
        int currentNode,
        List<Integer>[] adjacencyList,
        Set<Integer> visitedNodes
    ) {
        // Mark current node as visited
        visitedNodes.add(currentNode);

        // Recursively traverse all neighbors
        for (int neighbour : adjacencyList[currentNode]) {
            if (!visitedNodes.contains(neighbour)) {
                findChildren(neighbour, adjacencyList, visitedNodes);
            }
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2.java`](./Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2.java)

```java
import java.util.*;

public class Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2 {

    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        // Initialize adjacency list for each node and ancestors list
        List<Integer>[] adjacencyList = new ArrayList[n];
        List<List<Integer>> ancestors = new ArrayList<>();

        // Initialize adjacency list and ancestors list for each node
        for (int i = 0; i < n; i++) {
            adjacencyList[i] = new ArrayList<>();
            ancestors.add(new ArrayList<>());
        }

        // Populate the adjacency list with edges
        for (int[] edge : edges) {
            int from = edge[0];
            int to = edge[1];
            adjacencyList[from].add(to);
        }

        // Perform DFS for each node to find all its ancestors
        for (int i = 0; i < n; i++) {
            findAncestorsDFS(i, adjacencyList, i, ancestors);
        }

        return ancestors;
    }

    // Helper method to perform DFS and find ancestors
    private void findAncestorsDFS(
        int ancestor,
        List<Integer>[] adjacencyList,
        int currentNode,
        List<List<Integer>> ancestors
    ) {
        for (int childNode : adjacencyList[currentNode]) {
            // Check if the ancestor is already added to avoid duplicates
            if (
                ancestors.get(childNode).isEmpty() ||
                ancestors
                        .get(childNode)
                        .get(ancestors.get(childNode).size() - 1) !=
                    ancestor
            ) {
                ancestors.get(childNode).add(ancestor);
                findAncestorsDFS(ancestor, adjacencyList, childNode, ancestors);
            }
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3.java`](./Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3.java)

```java
import java.util.*;

public class Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3 {

    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        // Create adjacency list
        List<Integer>[] adjacencyList = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adjacencyList[i] = new ArrayList<>();
        }

        // Fill the adjacency list and indegree array based on the edges
        int[] indegree = new int[n];
        for (int[] edge : edges) {
            int from = edge[0];
            int to = edge[1];
            adjacencyList[from].add(to);
            indegree[to]++;
        }

        // Queue for nodes with no incoming edges (starting points for topological sort)
        Queue<Integer> nodesWithZeroIndegree = new LinkedList<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                nodesWithZeroIndegree.add(i);
            }
        }

        // List to store the topological order of nodes
        List<Integer> topologicalOrder = new ArrayList<>();
        while (!nodesWithZeroIndegree.isEmpty()) {
            int currentNode = nodesWithZeroIndegree.poll();
            topologicalOrder.add(currentNode);

            // Reduce indegree of neighboring nodes and add them to the queue
            // if they have no more incoming edges
            for (int neighbor : adjacencyList[currentNode]) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    nodesWithZeroIndegree.add(neighbor);
                }
            }
        }

        // Initialize the result list and set list for storing ancestors
        List<List<Integer>> ancestorsList = new ArrayList<>();
        List<Set<Integer>> ancestorsSetList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ancestorsList.add(new ArrayList<>());
            ancestorsSetList.add(new HashSet<>());
        }

        // Fill the set list with ancestors using the topological order
        for (int node : topologicalOrder) {
            for (int neighbor : adjacencyList[node]) {
                // Add immediate parent, and other ancestors.
                ancestorsSetList.get(neighbor).add(node);
                ancestorsSetList
                    .get(neighbor)
                    .addAll(ancestorsSetList.get(node));
            }
        }

        // Convert sets to lists
        for (int i = 0; i < n; i++) {
            for (int node = 0; node < n; node++) {
                if (node == i) continue;
                if (ancestorsSetList.get(i).contains(node)) {
                    ancestorsList.get(i).add(node);
                }
            }
        }

        return ancestorsList;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2192_all_ancestors_of_a_node_in_a_directed_acyclic_graph/java/Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach1Test.java)
- [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2192_all_ancestors_of_a_node_in_a_directed_acyclic_graph/java/Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2Test.java)
- [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_2192_all_ancestors_of_a_node_in_a_directed_acyclic_graph/java/Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
