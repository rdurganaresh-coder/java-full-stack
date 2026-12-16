<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #802 — Find Eventual Safe States

### *Graphs & Shortest Path · Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Kosaraju's Algorithm, Tarjan's SCC Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#802** | 🟡 Medium | Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Kosaraju's Algorithm, Tarjan's SCC Algorithm | [`Solution0802_FindEventualSafeStates_Approach1.java`](./Solution0802_FindEventualSafeStates_Approach1.java) · [`Solution0802_FindEventualSafeStates_Approach2.java`](./Solution0802_FindEventualSafeStates_Approach2.java) · [`Solution0802_FindEventualSafeStates_Approach3.java`](./Solution0802_FindEventualSafeStates_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-eventual-safe-states/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a directed graph of `n` nodes with each node labeled from `0` to `n - 1`. The graph is represented by a **0-indexed** 2D integer array `graph` where `graph[i]` is an integer array of nodes adjacent to node `i`, meaning there is an edge from node `i` to each node in `graph[i]`.

A node is a **terminal node** if there are no outgoing edges. A node is a **safe node** if every possible path starting from that node leads to a **terminal node** (or another safe node).

Return _an array containing all the**safe nodes** of the graph_. The answer should be sorted in **ascending** order.

**Example 1:**

![Illustration of graph](./images/lc_0802_find_eventual_safe_states_img1.png)
    
    
    **Input:** graph = [[1,2],[2,3],[5],[0],[5],[],[]]
    **Output:** [2,4,5,6]
    **Explanation:** The given graph is shown above.
    Nodes 5 and 6 are terminal nodes as there are no outgoing edges from either of them.
    Every path starting at nodes 2, 4, 5, and 6 all lead to either node 5 or 6.

**Example 2:**
    
    
    **Input:** graph = [[1,2,3,4],[1,2],[3,4],[0,4],[]]
    **Output:** [4]
    **Explanation:**
    Only node 4 is a terminal node, and every path starting at node 4 leads to node 4.
    

**Constraints:**

  * `n == graph.length`
  * `1 <= n <= 10^4`
  * `0 <= graph[i].length <= n`
  * `0 <= graph[i][j] <= n - 1`
  * `graph[i]` is sorted in a strictly increasing order.
  * The graph may contain self-loops.
  * The number of edges in the graph will be in the range `[1, 4 * 10^4]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0802_FindEventualSafeStates_Approach1.java`](./Solution0802_FindEventualSafeStates_Approach1.java)

```java
import java.util.*;

public class Solution0802_FindEventualSafeStates_Approach1 {

    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] indegree = new int[n];
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int node : graph[i]) {
                adj.get(node).add(i);
                indegree[i]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        // Push all the nodes with indegree zero in the queue.
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        boolean[] safe = new boolean[n];
        while (!q.isEmpty()) {
            int node = q.poll();
            safe[node] = true;

            for (int neighbor : adj.get(node)) {
                // Delete the edge "node -> neighbor".
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    q.add(neighbor);
                }
            }
        }

        List<Integer> safeNodes = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (safe[i]) {
                safeNodes.add(i);
            }
        }
        return safeNodes;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0802_FindEventualSafeStates_Approach2.java`](./Solution0802_FindEventualSafeStates_Approach2.java)

```java
import java.util.*;

public class Solution0802_FindEventualSafeStates_Approach2 {

    public boolean dfs(
        int node,
        int[][] adj,
        boolean[] visit,
        boolean[] inStack
    ) {
        // If the node is already in the stack, we have a cycle.
        if (inStack[node]) {
            return true;
        }
        if (visit[node]) {
            return false;
        }
        // Mark the current node as visited and part of current recursion stack.
        visit[node] = true;
        inStack[node] = true;
        for (int neighbor : adj[node]) {
            if (dfs(neighbor, adj, visit, inStack)) {
                return true;
            }
        }
        // Remove the node from the stack.
        inStack[node] = false;
        return false;
    }

    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        boolean[] visit = new boolean[n];
        boolean[] inStack = new boolean[n];

        for (int i = 0; i < n; i++) {
            dfs(i, graph, visit, inStack);
        }

        List<Integer> safeNodes = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!inStack[i]) {
                safeNodes.add(i);
            }
        }

        return safeNodes;
    }
}
```

### 💡 Approach 3: DFS-Based Cycle Detection to Find Safe Nodes in a Directed Graph | Intuitive Solution — [`Solution0802_FindEventualSafeStates_Approach3.java`](./Solution0802_FindEventualSafeStates_Approach3.java)

#### 📝 Explanation

**Intuition**

- Nodes in a **cycle** cannot reach a terminal node, so they are not safe.
- A **safe node** always leads to a terminal node or other safe nodes.
- Detecting cycles helps us exclude unsafe nodes and find all safe ones.

**Why Cycles?**

- **Cycles cause infinite loops**: Nodes in a cycle never reach a terminal node, making them unsafe.

- If a node leads to a cycle, it also becomes unsafe because paths starting from it will never terminate.
- By detecting cycles, we ensure that only nodes leading to **terminal nodes** or **safe nodes** are marked as safe.
**Approach**

1. Use **DFS** to mark nodes as:
   - **0 (unvisited)**
   - **1 (visiting)**: Currently being explored.
   - **2 (safe)**: Leads only to terminal or safe nodes.
2. **Cycle Detection**:
   - If a node is revisited while in the **1 (visiting)** state, it’s part of a cycle and not safe.
3. Collect all nodes marked **safe (2)** and return them in ascending order.

---

**Complexity**

- **Time**: \(O(V + E)\) — Each node and edge is processed once.
- **Space**: \(O(V)\) — For state tracking and recursion stack.

---

**Key Points**

- **DFS** explores nodes to detect cycles.
- Nodes revisited in the **visiting** state are part of a cycle.
- Only nodes leading to **safe or terminal** nodes are added to the result.

_Explanation source: [original post](https://leetcode.com/problems/find-eventual-safe-states/solutions/6322210/)_

```java
import java.util.*;

public class Solution0802_FindEventualSafeStates_Approach3 {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] state = new int[n]; // 0: unvisited, 1: visiting, 2: safe
        List<Integer> safe = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (dfs(graph, i, state)) {
                safe.add(i);
            }
        }
        
        return safe;
    }

    private boolean dfs(int[][] graph, int node, int[] state) {
        if (state[node] > 0) return state[node] == 2; // Already safe
        
        state[node] = 1; // Mark as visiting
        
        for (int next : graph[node]) {
            if (state[next] == 1 || !dfs(graph, next, state)) {
                return false; // Cycle detected
            }
        }
        
        state[node] = 2; // Mark as safe
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0802_FindEventualSafeStates_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_0802_find_eventual_safe_states/java/Solution0802_FindEventualSafeStates_Approach1Test.java)
- [`Solution0802_FindEventualSafeStates_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_0802_find_eventual_safe_states/java/Solution0802_FindEventualSafeStates_Approach2Test.java)
- [`Solution0802_FindEventualSafeStates_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_0802_find_eventual_safe_states/java/Solution0802_FindEventualSafeStates_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
