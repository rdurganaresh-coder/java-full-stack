<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1971 — Find if Path Exists in Graph

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1971** | 🟢 Easy | Depth-First Search, Breadth-First Search, Union-Find, Graph Theory | [`Solution1971_FindIfPathExistsInGraph.java`](./Solution1971_FindIfPathExistsInGraph.java) | [Open Problem](https://leetcode.com/problems/find-if-path-exists-in-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a **bi-directional** graph with `n` vertices, where each vertex is labeled from `0` to `n - 1` (**inclusive**). The edges in the graph are represented as a 2D integer array `edges`, where each `edges[i] = [u_i, v_i]` denotes a bi-directional edge between vertex `u_i` and vertex `v_i`. Every vertex pair is connected by **at most one** edge, and no vertex has an edge to itself.

You want to determine if there is a **valid path** that exists from vertex `source` to vertex `destination`.

Given `edges` and the integers `n`, `source`, and `destination`, return `true` _if there is a**valid path** from _`source` _to_`destination` _, or_`false` _otherwise_ _._

**Example 1:**

![](./images/lc_1971_find_if_path_exists_in_graph_img1.png)
    
    
    **Input:** n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
    **Output:** true
    **Explanation:** There are two paths from vertex 0 to vertex 2:
    - 0 → 1 → 2
    - 0 → 2
    

**Example 2:**

![](./images/lc_1971_find_if_path_exists_in_graph_img2.png)
    
    
    **Input:** n = 6, edges = [[0,1],[0,2],[3,5],[5,4],[4,3]], source = 0, destination = 5
    **Output:** false
    **Explanation:** There is no path from vertex 0 to vertex 5.
    

**Constraints:**

  * `1 <= n <= 2 * 10^5`
  * `0 <= edges.length <= 2 * 10^5`
  * `edges[i].length == 2`
  * `0 <= u_i, v_i <= n - 1`
  * `u_i != v_i`
  * `0 <= source, destination <= n - 1`
  * There are no duplicate edges.
  * There are no self edges.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1971_FindIfPathExistsInGraph.java`](./Solution1971_FindIfPathExistsInGraph.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share 4 ways to solve this question with detailed explanation of each approach**

**\uD83C\uDFAFProblem Explaination**

The `Find if Path Exists in Graph` problem involves determining whether there is a path between two given nodes (`source` and `destination`) in an undirected graph. The graph is represented by `n` nodes and a list of `edges`, where each edge specifies a connection between two nodes.

**Given:**
- `n`: Number of nodes in the graph.
- `edges`: List of edges where each edge is represented as `[u, v]`, indicating an undirected edge between node `u` and node `v`.
- `source`: The starting node for the path.
- `destination`: The target node to reach.

**Objective:**
You need to implement a solution that can determine if there exists a path from the `source` node to the `destination` node in the given graph.

**Output:**
Return `True` if there exists a path from `source` to `destination`, otherwise return `False`.

**\uD83D\uDD0D Methods To Solve This Problem**

I\'ll be covering four different methods to solve this problem:
1. Depth-First Search (DFS)
2. Breadth-First Search (BFS)
3. Union-Find (Disjoint Set Union)
4. Using Standard Graph Algorithms

**1\uFE0F\u20E3Depth-First Search (DFS)\uD83E\uDD13**

1. **Graph Representation:**
   - Construct an adjacency list representation of the graph using the given `edges`. This representation allows efficient traversal of nodes and their neighbors.

2. **Depth-First Search (DFS) Function:**
   - Implement a recursive DFS function (`dfs`) to traverse the graph starting from the `source` node.
   - Use a `visited` set to keep track of nodes that have been visited during the traversal to avoid revisiting and potential infinite loops (cycles).
   - Base case: If the current node being visited is the `destination`, return `True` as a path has been found.
   - Recursive case: For each neighbor of the current node, if it has not been visited yet, recursively call `dfs` on that neighbor.
   - If any recursive call returns `True`, propagate `True` back up through the call stack indicating that a path to the `destination` has been found.
   - If the DFS traversal completes without finding a path to the `destination`, return `False`.

3. **Execution:**
   - Invoke the `dfs` function starting from the `source` node and return the result.

<!-- # Complexity
* \u23F1\uFE0F Time Complexity: `O(nlogn)` for summing up the array.

* \uD83D\uDE80 Space Complexity: `O(1)`  -->

**Code\uD83D\uDC68\uD83C\uDFFB\u200D\uD83D\uDCBB**

**2\uFE0F\u20E3Breadth-First Search (BFS)\uD83D\uDE0E**

1. **Graph Representation:**
   - Similarly, construct an adjacency list representation of the graph using the given `edges`.

2. **Breadth-First Search (BFS) Function:**
   - Utilize a queue (`deque`) to perform a level-order traversal starting from the `source` node.
   - Use a `visited` set to keep track of nodes that have been visited during the traversal.
   - Begin BFS by enqueueing the `source` node into the queue and marking it as visited.
   - While the queue is not empty, dequeue a node, check if it is the `destination`, and return `True` if so.
   - Otherwise, enqueue all unvisited neighbors of the dequeued node into the queue and mark them as visited.
   - If the BFS traversal completes without finding the `destination`, return `False`.

3. **Execution:**
   - Invoke the BFS function starting from the `source` node and return the result.

<!-- # Complexity
* \u23F1\uFE0F Time Complexity: `O(n)` - for summing up the array.

* \uD83D\uDE80 Space Complexity: `O(1)` -->

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

**3\uFE0F\u20E3Union-Find (Disjoint Set Union)\uD83D\uDE0E**

1. **Initialization:**
   - Initialize a `parent` array where each node initially points to itself (each node is its own parent).
   - Use a `rank` array to keep track of the rank (or depth) of each node\'s subtree for efficient union operations.

2. **Union-Find Operations:**
   - Implement `find` and `union` operations to support efficient checking and merging of disjoint sets (connected components) in the graph.
   - The `find` operation utilizes path compression to find the root (or representative) of the set containing a given node.
   - The `union` operation merges two sets by linking their roots based on the `rank` to keep the tree balanced.

3. **Connect Components:**
   - Iterate through each edge `(u, v)` in the `edges` list and perform the `union` operation to connect nodes `u` and `v`.

4. **Path Existence Check:**
   - After connecting all nodes based on the edges, use the `find` operation to check if the `source` and `destination` nodes belong to the same connected component (set).
   - If they do, a path exists between `source` and `destination`; otherwise, it does not.

<!-- # Complexity
* \u23F1\uFE0F Time Complexity: `O(n)` - for XORing all the numbers

* \uD83D\uDE80 Space Complexity: `O(1)` -->

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

<!--  -->
**4\uFE0F\u20E3Using Standard Graph Algorithms**

1. **Graph Representation:**
   - Construct an adjacency list representation of the graph using the given `edges`.

2. **Dijkstra\'s Algorithm (or Similar):**
   - Implement a shortest path algorithm (e.g., Dijkstra\'s algorithm) to find the shortest paths from the `source` node to all other nodes in the graph.
   - Initialize a `distances` dictionary to keep track of the shortest known distance from the `source` to each node.
   - Use a priority queue (min-heap) to efficiently explore nodes in order of their current shortest distance from the `source`.
   - Begin with the `source` node having a distance of `0` in the priority queue.
   - Continuously dequeue nodes from the priority queue, update distances to neighboring nodes, and enqueue them if a shorter path is found.
   - If the `destination` node is dequeued from the priority queue, a path from `source` to `destination` has been found, and return `True`.

3. **Path Existence Check:**
   - After the algorithm completes, check if the `destination` node was reached during the execution.
   - If so, a path exists from `source` to `destination`; otherwise, it does not.

<!-- # Complexity
* \u23F1\uFE0F Time Complexity: `O(n)` for iterating over the array and the sequence.

* \uD83D\uDE80 Space Complexity: `O(n)` for the hash table. -->

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

**\uD83D\uDCA1 I invite you to check out [my profile](https://leetcode.com/Mohammed_Raziullah_Ansari/) for detailed explanations and code for each method. Happy coding and learning! \uD83D\uDCDA**

_Explanation source: [original post](https://leetcode.com/problems/find-if-path-exists-in-graph/solutions/5052207/)_

```java
import java.util.*;

public class Solution1971_FindIfPathExistsInGraph {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1971_FindIfPathExistsInGraphTest.java`](../../../../../../test/java/leetcode/arrays/lc_1971_find_if_path_exists_in_graph/java/Solution1971_FindIfPathExistsInGraphTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
