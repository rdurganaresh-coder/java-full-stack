<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #847 — Shortest Path Visiting All Nodes

### *Dynamic Programming · Dynamic Programming, Bit Manipulation, Breadth-First Search, Graph Theory, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#847** | 🔴 Hard | Dynamic Programming, Bit Manipulation, Breadth-First Search, Graph Theory, Bitmask | [`Solution0847_ShortestPathVisitingAllNodes.java`](./Solution0847_ShortestPathVisitingAllNodes.java) | [Open Problem](https://leetcode.com/problems/shortest-path-visiting-all-nodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have an undirected, connected graph of `n` nodes labeled from `0` to `n - 1`. You are given an array `graph` where `graph[i]` is a list of all the nodes connected with node `i` by an edge.

Return _the length of the shortest path that visits every node_. You may start and stop at any node, you may revisit nodes multiple times, and you may reuse edges.

**Example 1:**

![](./images/lc_0847_shortest_path_visiting_all_nodes_img1.jpg)
    
    
    **Input:** graph = [[1,2,3],[0],[0],[0]]
    **Output:** 4
    **Explanation:** One possible path is [1,0,2,0,3]
    

**Example 2:**

![](./images/lc_0847_shortest_path_visiting_all_nodes_img2.jpg)
    
    
    **Input:** graph = [[1],[0,2,4],[1,3,4],[2],[1,2]]
    **Output:** 4
    **Explanation:** One possible path is [0,1,4,2,3]
    

**Constraints:**

  * `n == graph.length`
  * `1 <= n <= 12`
  * `0 <= graph[i].length < n`
  * `graph[i]` does not contain `i`.
  * If `graph[a]` contains `b`, then `graph[b]` contains `a`.
  * The input graph is always connected.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0847_ShortestPathVisitingAllNodes.java`](./Solution0847_ShortestPathVisitingAllNodes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Comprehensive Guide to Solving "Shortest Path Visiting All Nodes"**

**Introduction & Problem Statement**

Greetings, coding enthusiasts! Today we embark on a fascinating journey through the realm of graphs. Our mission is to discover the shortest path that visits every node in an undirected, connected graph. Intriguing, isn\'t it? You can start and stop at any node, you may revisit nodes multiple times, and you may reuse edges.

**Key Concepts and Constraints**

**What Makes This Problem Unique?**

1. **Graph Representation**:
    The problem is modeled as an undirected graph where each node has connections to other nodes. The graph is given in adjacency list format.

2. **Bitmasking for State Representation**:
    The key to solving this problem efficiently lies in representing the set of visited nodes using a bitmask. This allows us to maintain a compact and efficient representation of our progress.

3. **Constraints**:
    - $$ 1 \\leq n \\leq 12 $$
    - $$ 0 \\leq \\text{graph}[i].\\text{length} < n $$

**Strategies to Tackle the Problem**

1. **Breadth-First Search (BFS)**:
    BFS is a classic algorithm for exploring a graph and can be adapted to solve this problem.

---

**Live Coding BFS & More**

**In-Depth Explanation of BFS Algorithm in "Shortest Path Visiting All Nodes"**

**What is Breadth-First Search (BFS)?**

Breadth-First Search (BFS) is a graph traversal algorithm that explores nodes level by level, moving through neighbors before going deeper. In this specific problem, we employ BFS not just to explore the graph but also to search through the different "states" that the graph can be in. Each state encapsulates a set of visited nodes, the current node, and the distance covered so far.

**Detailed Breakdown of the Algorithm**

**Initialize Variables**

1. **Number of Nodes (`n`)**:
    - The variable `n` stores the total number of nodes in the graph. It helps us create initial states and determine when all nodes have been visited.

2. **Queue (`queue`)**:
    - We initialize a queue to store the states we need to explore. A deque is used for its efficient `O(1)` append and pop operations.

3. **Visited Set (`visited`)**:
    - A set is used to keep track of states that have already been visited. This avoids redundant work and cycles.

**Initialization Step**

- **Initial States**:
    - Each node is used as a starting point, and for each starting node `i`, an initial state is enqueued. The state is represented as a tuple `(mask, node, dist)`.
        - `mask = 1 << i`: Only the `i`-th bit is set, indicating that only node `i` is visited.
        - `node = i`: The current node is `i`.
        - `dist = 0`: The distance traveled so far is zero.

**Main BFS Loop**

1. **Dequeue State**:
    - A state is dequeued from the front of the queue. This state contains:
        - `mask`: Bitmask representing the visited nodes.
        - `node`: The current node.
        - `dist`: The distance traveled to reach this state.

2. **Check for Goal State**:
    - If the bitmask equals `(1 << n) - 1`, it means all nodes have been visited. In that case, the algorithm returns the distance for that state, effectively solving the problem.

3. **Explore Neighbors**:
    - For the current node, all its neighbors in the graph are explored. For each neighbor, a new state is generated.
        - `new_mask = mask | (1 << neighbor)`: The new mask includes the neighbor as visited.
        - `new_node = neighbor`: The new current node is the neighbor.
        - `new_dist = dist + 1`: The distance is incremented by 1.

4. **Check and Enqueue New States**:
    - Before enqueuing the new state, we check whether it has already been visited. If not, it\'s added to the `visited` set and enqueued for future exploration.

**Termination and Result**

- The BFS loop continues until the queue is empty or the goal state is reached. The shortest distance required to visit all nodes is then returned.

**Time and Space Complexity**

- **Time Complexity**: $$O(2^n \\times n)$$, where $$n$$ is the number of nodes. This is because there are $$2^n$$ possible subsets of nodes and $$n$$ nodes to consider for each subset.
- **Space Complexity**: $$O(2^n \\times n)$$, needed for the visited set and the queue.

**Performance**

| Language   | Fastest Runtime (ms) | Memory (MB) |
|------------|----------------------|-------------|
| Rust       | 18                   | 2.5         |
| Go         | 26                   | 7.1         |
| Java       | 28                   | 45.8        |
| C++        | 43                   | 18          |
| PHP        | 46                   | 23.4        |
| JavaScript | 68                   | 51          |
| C#         | 97                   | 47.7        |
| Python3    | 151                  | 21.2        |

**Live Coding + BFS in Rust**

**Rust Code Highlights and Best Practices**

**Using `VecDeque` for Queue Operations**

In Rust, we use the `VecDeque` data structure from the standard library for our queue. It provides efficient $$O(1)$$ operations for appending to and popping from both ends. This ensures that the queue operations in the BFS algorithm are as fast as possible, which is crucial for performance.

**Using `HashSet` for Visited States**

To keep track of the visited states, Rust\'s `HashSet` is employed. Hash sets offer $$O(1)$$ lookups, which is essential for ensuring that we don\'t revisit states that we have already processed. This helps to make the algorithm more efficient by avoiding redundant work.

**Bit Manipulation for State Representation**

Rust\'s excellent support for bit manipulation comes in handy for representing states efficiently. The `mask` variable serves as a compact representation of visited nodes, and bitwise operations like `|` and `<<` are used for updating it.

**Hash Value Calculation: `mask * 16 + i`**

You might wonder why we use `mask * 16 + i` as the hash value for each state. This specific hash function ensures a unique value for each state, considering both the mask and the current node. Multiplying by 16 (which is $$2^4$$) effectively shifts the bits of `mask` to the left by 4 bits, making space for the `i` value. This enables us to uniquely identify each state with a single integer.

**Is the Hash Value used for preventing cycles?**

Yes, the hash value is used to identify unique states that have been visited. By storing these in a `HashSet`, we can efficiently prevent cycles and avoid revisiting the same state, which is critical for the algorithm\'s performance.

Mastering this Rust implementation will not only deepen your understanding of graph algorithms and bit manipulation but also equip you with practical Rust programming skills. Are you ready to find the shortest path visiting all nodes in Rust? Let\'s get coding! \uD83D\uDE80

_Explanation source: [original post](https://leetcode.com/problems/shortest-path-visiting-all-nodes/solutions/4053514/)_

```java
import java.util.*;

public class Solution0847_ShortestPathVisitingAllNodes {
    public int shortestPathLength(int[][] graph) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0847_ShortestPathVisitingAllNodesTest.java`](../../../../../../test/java/leetcode/dp/lc_0847_shortest_path_visiting_all_nodes/java/Solution0847_ShortestPathVisitingAllNodesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
