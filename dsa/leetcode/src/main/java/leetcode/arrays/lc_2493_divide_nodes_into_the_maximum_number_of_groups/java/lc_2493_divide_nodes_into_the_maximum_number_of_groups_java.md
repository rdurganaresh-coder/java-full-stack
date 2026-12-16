<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2493 — Divide Nodes Into the Maximum Number of Groups

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2493** | 🔴 Hard | Depth-First Search, Breadth-First Search, Union-Find, Graph Theory | [`Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach1.java`](./Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach1.java) · [`Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach2.java`](./Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach2.java) · [`Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach3.java`](./Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach3.java) | [Open Problem](https://leetcode.com/problems/divide-nodes-into-the-maximum-number-of-groups/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `n` representing the number of nodes in an **undirected** graph. The nodes are labeled from `1` to `n`.

You are also given a 2D integer array `edges`, where `edges[i] = [a_i, b_i]` indicates that there is a **bidirectional** edge between nodes `a_i` and `b_i`. **Notice** that the given graph may be disconnected.

Divide the nodes of the graph into `m` groups (**1-indexed**) such that:

  * Each node in the graph belongs to exactly one group.
  * For every pair of nodes in the graph that are connected by an edge `[a_i, b_i]`, if `a_i` belongs to the group with index `x`, and `b_i` belongs to the group with index `y`, then `|y - x| = 1`.



Return _the maximum number of groups (i.e., maximum_`m` _) into which you can divide the nodes_. Return `-1` _if it is impossible to group the nodes with the given conditions_.

**Example 1:**

![](./images/lc_2493_divide_nodes_into_the_maximum_number_of_groups_img1.png)
    
    
    **Input:** n = 6, edges = [[1,2],[1,4],[1,5],[2,6],[2,3],[4,6]]
    **Output:** 4
    **Explanation:** As shown in the image we:
    - Add node 5 to the first group.
    - Add node 1 to the second group.
    - Add nodes 2 and 4 to the third group.
    - Add nodes 3 and 6 to the fourth group.
    We can see that every edge is satisfied.
    It can be shown that that if we create a fifth group and move any node from the third or fourth group to it, at least on of the edges will not be satisfied.
    

**Example 2:**
    
    
    **Input:** n = 3, edges = [[1,2],[2,3],[3,1]]
    **Output:** -1
    **Explanation:** If we add node 1 to the first group, node 2 to the second group, and node 3 to the third group to satisfy the first two edges, we can see that the third edge will not be satisfied.
    It can be shown that no grouping is possible.
    

**Constraints:**

  * `1 <= n <= 500`
  * `1 <= edges.length <= 10^4`
  * `edges[i].length == 2`
  * `1 <= a_i, b_i <= n`
  * `a_i != b_i`
  * There is at most one edge between any pair of vertices.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach1.java`](./Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach1.java)

```java
import java.util.*;

public class Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach1 {

    // Main function to calculate the maximum number of magnificent sets
    public int magnificentSets(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<
            ArrayList<Integer>
        >(n);
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<Integer>());
        }
        for (int[] edge : edges) {
            // Transition to 0-index
            adjList.get(edge[0] - 1).add(edge[1] - 1);
            adjList.get(edge[1] - 1).add(edge[0] - 1);
        }

        int[] colors = new int[n];
        Arrays.fill(colors, -1);
        for (int node = 0; node < n; node++) {
            if (colors[node] != -1) continue;
            // Start coloring from uncolored nodes
            colors[node] = 0;
            // If the graph is not bipartite, return -1
            if (!isBipartite(adjList, node, colors)) return -1;
        }

        // Calculate the longest shortest path for each node
        int[] distances = new int[n];
        for (int node = 0; node < n; node++) {
            distances[node] = getLongestShortestPath(adjList, node, n);
        }

        // Calculate the total maximum number of groups across all components
        int maxNumberOfGroups = 0;
        boolean[] visited = new boolean[n];
        for (int node = 0; node < n; node++) {
            if (visited[node]) continue;
            // Add the number of groups for this component to the total
            maxNumberOfGroups += getNumberOfGroupsForComponent(
                adjList,
                node,
                distances,
                visited
            );
        }

        return maxNumberOfGroups;
    }

    // Checks if the graph is bipartite starting from the given node
    private boolean isBipartite(
        ArrayList<ArrayList<Integer>> adjList,
        int node,
        int[] colors
    ) {
        for (int neighbor : adjList.get(node)) {
            // If a neighbor has the same color as the current node, the graph is not bipartite
            if (colors[neighbor] == colors[node]) return false;

            // If the neighbor is already colored, skip it
            if (colors[neighbor] != -1) continue;

            // Assign the opposite color to the neighbor
            colors[neighbor] = (colors[node] + 1) % 2;

            // Recursively check bipartiteness for the neighbor; return false if it fails
            if (!isBipartite(adjList, neighbor, colors)) return false;
        }
        // If all neighbors are properly colored, return true
        return true;
    }

    // Computes the longest shortest path (height) in the graph starting from the source node
    private int getLongestShortestPath(
        ArrayList<ArrayList<Integer>> adjList,
        int srcNode,
        int n
    ) {
        // Initialize a queue for BFS and a visited array
        Queue<Integer> nodesQueue = new LinkedList<Integer>();
        boolean[] visited = new boolean[n];

        nodesQueue.add(srcNode);
        visited[srcNode] = true;
        int distance = 0;

        // Perform BFS layer by layer
        while (!nodesQueue.isEmpty()) {
            // Process all nodes in the current layer
            int numOfNodesInLayer = nodesQueue.size();
            for (int i = 0; i < numOfNodesInLayer; i++) {
                int currentNode = nodesQueue.poll();

                // Visit all unvisited neighbors of the current node
                for (int neighbor : adjList.get(currentNode)) {
                    if (visited[neighbor]) continue;
                    visited[neighbor] = true;
                    nodesQueue.add(neighbor);
                }
            }
            // Increment the distance for each layer
            distance++;
        }
        // Return the total distance (longest shortest path)
        return distance;
    }

    // Calculates the maximum number of groups for a connected component
    private int getNumberOfGroupsForComponent(
        ArrayList<ArrayList<Integer>> adjList,
        int node,
        int[] distances,
        boolean[] visited
    ) {
        // Start with the distance of the current node as the maximum
        int maxNumberOfGroups = distances[node];
        visited[node] = true;

        // Recursively calculate the maximum for all unvisited neighbors
        for (int neighbor : adjList.get(node)) {
            if (visited[neighbor]) continue;
            maxNumberOfGroups = Math.max(
                maxNumberOfGroups,
                getNumberOfGroupsForComponent(
                    adjList,
                    neighbor,
                    distances,
                    visited
                )
            );
        }
        return maxNumberOfGroups;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach2.java`](./Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach2.java)

```java
import java.util.*;

public class Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach2 {

    // Main function to calculate the maximum number of groups for the entire graph
    public int magnificentSets(int n, int[][] edges) {
        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }
        int[] parent = new int[n];
        int[] depth = new int[n];
        Arrays.fill(parent, -1);

        // Build the adjacency list and apply Union-Find for each edge
        for (int[] edge : edges) {
            adjList.get(edge[0] - 1).add(edge[1] - 1);
            adjList.get(edge[1] - 1).add(edge[0] - 1);
            union(edge[0] - 1, edge[1] - 1, parent, depth);
        }

        Map<Integer, Integer> numOfGroupsForComponent = new HashMap<>();

        // For each node, calculate the maximum number of groups for its component
        for (int node = 0; node < n; node++) {
            int numberOfGroups = getNumberOfGroups(adjList, node, n);
            if (numberOfGroups == -1) return -1; // If invalid split, return -1
            int rootNode = find(node, parent);
            numOfGroupsForComponent.put(
                rootNode,
                Math.max(
                    numOfGroupsForComponent.getOrDefault(rootNode, 0),
                    numberOfGroups
                )
            );
        }

        // Calculate the total number of groups across all components
        int totalNumberOfGroups = 0;
        for (int numberOfGroups : numOfGroupsForComponent.values()) {
            totalNumberOfGroups += numberOfGroups;
        }
        return totalNumberOfGroups;
    }

    // Function to calculate the number of groups for a given component starting from srcNode
    private int getNumberOfGroups(
        List<List<Integer>> adjList,
        int srcNode,
        int n
    ) {
        Queue<Integer> nodesQueue = new LinkedList<>();
        int[] layerSeen = new int[n];
        Arrays.fill(layerSeen, -1);
        nodesQueue.offer(srcNode);
        layerSeen[srcNode] = 0;
        int deepestLayer = 0;

        // Perform BFS to calculate the number of layers (groups)
        while (!nodesQueue.isEmpty()) {
            int numOfNodesInLayer = nodesQueue.size();
            for (int i = 0; i < numOfNodesInLayer; i++) {
                int currentNode = nodesQueue.poll();
                for (int neighbor : adjList.get(currentNode)) {
                    // If neighbor hasn't been visited, assign it to the next layer
                    if (layerSeen[neighbor] == -1) {
                        layerSeen[neighbor] = deepestLayer + 1;
                        nodesQueue.offer(neighbor);
                    } else {
                        // If the neighbor is already in the same layer, return -1 (invalid partition)
                        if (layerSeen[neighbor] == deepestLayer) {
                            return -1;
                        }
                    }
                }
            }
            deepestLayer++;
        }
        return deepestLayer;
    }

    // Find the root of the given node in the Union-Find structure
    private int find(int node, int[] parent) {
        while (parent[node] != -1) node = parent[node];
        return node;
    }

    // Union operation to merge two sets
    private void union(int node1, int node2, int[] parent, int[] depth) {
        node1 = find(node1, parent);
        node2 = find(node2, parent);

        // If both nodes already belong to the same set, no action needed
        if (node1 == node2) return;

        // Union by rank (depth) to keep the tree balanced
        if (depth[node1] < depth[node2]) {
            int temp = node1;
            node1 = node2;
            node2 = temp;
        }
        parent[node2] = node1;

        // If the depths are equal, increment the depth of the new root
        if (depth[node1] == depth[node2]) depth[node1]++;
    }
}
```

### 💡 Approach 3: Thought Process Explained | Why Bipartiteness | C++ | Python | Java — [`Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach3.java`](./Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach3.java)

#### 📝 Explanation

**Key Observations and Thought Process**

1. **Problem Analysis**:
   - **Goal**: Assign nodes to groups such that adjacent nodes are in consecutive groups. Maximize the number of groups.
   - **Key Constraint**: If two nodes are connected, their groups must differ by exactly 1. This implies the graph must allow a **"layered"** grouping.

2. **Bipartiteness Check**:
   - **Why?** If the graph has an odd-length cycle (non-bipartite), it’s impossible to assign groups. For example:
     - A triangle (A-B-C-A) forces conflicting group assignments (A=1 → B=2 → C=3 → A=4, but A and C are adjacent, requiring |4-3|=1 → impossible).
   - **Action**: Check if all graph components are bipartite. If any component is non-bipartite, return `-1`.

3. **Max Groups in a Bipartite Component**:
   - **Intuition**: The maximum groups for a bipartite component is determined by the longest shortest path (diameter) between any two nodes.
     - Example: In a chain `A-B-C-D`, the longest path is from `A` to `D` (3 edges → 4 groups).
   - **BFS Insight**: For each node, BFS computes the shortest path to all others. The maximum depth (distance) during BFS gives the longest path starting from that node.
   - **Action**: For each component, run BFS from every node and track the maximum depth. The component’s contribution is `max_depth + 1`.

4. **Component Independence**:
   - Disconnected components are processed separately. Their group counts are additive.
   - Example: Two disjoint chains `A-B-C` (3 groups) and `D-E` (2 groups) → total groups = 3 + 2 = 5.

---

**Example Walkthrough**

**Graph**:
Nodes: `A-B-C-D-E` (linear chain)
Edges: `[(A,B), (B,C), (C,D), (D,E)]`

1. **Bipartite Check**:
   - Assign layers: `A(1) → B(2) → C(3) → D(4) → E(5)`. Valid bipartition (alternating groups).

2. **Longest Path**:
   - Longest path: `A` to `E` (4 edges). Diameter = 4 → groups = 4 + 1 = 5.

3. **BFS from All Nodes**:
   - BFS from `A`: depths = [0, 1, 2, 3, 4] → max depth = 4.
   - BFS from `C`: depths = [2, 1, 0, 1, 2] → max depth = 2.
   - **Max across all BFS runs** = 4 → groups = 5.

**Final Answer**: 5 groups (`[A], [B], [C], [D], [E]`).

---

**Explanation**

1. **Bipartite Check**:
   - Uses DFS to color nodes. If adjacent nodes share the same color, the graph isn’t bipartite.

2. **Component Processing**:
   - Each bipartite component is processed independently. BFS from every node computes the maximum depth (longest shortest path).

3. **Group Calculation**:
   - The maximum depth in BFS corresponds to the longest path in the component. Adding 1 converts depth (edge count) to group count (node count). Summing across components gives the final answer.

_Explanation source: [original post](https://leetcode.com/problems/divide-nodes-into-the-maximum-number-of-groups/solutions/6346733/)_

```java
import java.util.*;

public class Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach3 {
    private int[] color; // Tracks bipartition colors (0/1)
    private List<List<Integer>> adj; // Adjacency list
    private int n; // Number of nodes

    // DFS to check bipartiteness and collect component nodes
    private boolean isBipartite(int node, int c, List<Integer> component) {
        color[node] = c;
        component.add(node);
        for (int nbr : adj.get(node)) {
            if (color[nbr] == c) return false; // Odd cycle detected
            if (color[nbr] == -1 && !isBipartite(nbr, 1 - c, component)) 
                return false;
        }
        return true;
    }

    // BFS to compute max depth (groups) for a component
    private int maxGroupsInComponent(List<Integer> component) {
        int maxDepth = 0;
        for (int start : component) {
            int[] depth = new int[n];
            Arrays.fill(depth, -1);
            Queue<Integer> q = new LinkedList<>();
            q.add(start);
            depth[start] = 0;
            while (!q.isEmpty()) {
                int node = q.poll();
                for (int nbr : adj.get(node)) {
                    if (depth[nbr] == -1) {
                        depth[nbr] = depth[node] + 1;
                        maxDepth = Math.max(maxDepth, depth[nbr]);
                        q.add(nbr);
                    }
                }
            }
        }
        return maxDepth + 1; // Depth to groups conversion
    }

    public int magnificentSets(int n, int[][] edges) {
        this.n = n;
        color = new int[n];
        Arrays.fill(color, -1);
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build adjacency list
        for (int[] edge : edges) {
            int u = edge[0] - 1, v = edge[1] - 1;
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        List<List<Integer>> components = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (color[i] == -1) {
                List<Integer> component = new ArrayList<>();
                if (!isBipartite(i, 0, component)) 
                    return -1; // Non-bipartite component
                components.add(component);
            }
        }

        int total = 0;
        for (List<Integer> comp : components) {
            total += maxGroupsInComponent(comp);
        }

        return total;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2493_divide_nodes_into_the_maximum_number_of_groups/java/Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach1Test.java)
- [`Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2493_divide_nodes_into_the_maximum_number_of_groups/java/Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach2Test.java)
- [`Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2493_divide_nodes_into_the_maximum_number_of_groups/java/Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
