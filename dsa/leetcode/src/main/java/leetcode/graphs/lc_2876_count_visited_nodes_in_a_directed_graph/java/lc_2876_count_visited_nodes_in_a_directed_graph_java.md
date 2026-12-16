<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2876 — Count Visited Nodes in a Directed Graph

### *Graphs & Shortest Path · Dynamic Programming, Depth-First Search, Graph Theory, Topological Sort, Memoization, Kosaraju's Algorithm, Tarjan's SCC Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2876** | 🔴 Hard | Dynamic Programming, Depth-First Search, Graph Theory, Topological Sort, Memoization, Kosaraju's Algorithm, Tarjan's SCC Algorithm | [`Solution2876_CountVisitedNodesInADirectedGraph.java`](./Solution2876_CountVisitedNodesInADirectedGraph.java) | [Open Problem](https://leetcode.com/problems/count-visited-nodes-in-a-directed-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a **directed** graph consisting of `n` nodes numbered from `0` to `n - 1` and `n` directed edges.

You are given a **0-indexed** array `edges` where `edges[i]` indicates that there is an edge from node `i` to node `edges[i]`.

Consider the following process on the graph:

  * You start from a node `x` and keep visiting other nodes through edges until you reach a node that you have already visited before on this **same** process.



Return _an array_`answer` _where_`answer[i]`_is the number of**different** nodes that you will visit if you perform the process starting from node _`i`.

**Example 1:**

![](./images/lc_2876_count_visited_nodes_in_a_directed_graph_img1.png)
    
    
    **Input:** edges = [1,2,0,0]
    **Output:** [3,3,3,4]
    **Explanation:** We perform the process starting from each node in the following way:
    - Starting from node 0, we visit the nodes 0 -> 1 -> 2 -> 0. The number of different nodes we visit is 3.
    - Starting from node 1, we visit the nodes 1 -> 2 -> 0 -> 1. The number of different nodes we visit is 3.
    - Starting from node 2, we visit the nodes 2 -> 0 -> 1 -> 2. The number of different nodes we visit is 3.
    - Starting from node 3, we visit the nodes 3 -> 0 -> 1 -> 2 -> 0. The number of different nodes we visit is 4.
    

**Example 2:**

![](./images/lc_2876_count_visited_nodes_in_a_directed_graph_img2.png)
    
    
    **Input:** edges = [1,2,3,4,0]
    **Output:** [5,5,5,5,5]
    **Explanation:** Starting from any node we can visit every node in the graph in the process.
    

**Constraints:**

  * `n == edges.length`
  * `2 <= n <= 10^5`
  * `0 <= edges[i] <= n - 1`
  * `edges[i] != i`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2876_CountVisitedNodesInADirectedGraph.java`](./Solution2876_CountVisitedNodesInADirectedGraph.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Every node has one and only one outgoing edge. We have total of $n$ edges.

Every node belonging to a cycle will visit $cycleSize$ number of nodes. In above example, nodes $[1, 2, 3]$ will visit $cycleSize = 3$ number of nodes.

So, it\'s easier to first calculate for nodes that are present in some cycle because there answer is known. And later we can calculate for the remaining nodes that are not a part of any cycle.

One thing to note here is that each node will be either a part of a cycle or will be going in a cycle eventually after traversing. Why? Let\'s try to make a counter example, where a component will not have any cycle.

Here, the component $[3, 4]$ has two edges, one outgoing edge for each node, and has a cycle. The component $[0, 1, 2]$ has no cycle. But it contradicts the constraints because $2$ has no outgoing edge and we want every node to have one and only one outgoing edge.
Now, if we try to create an outgoing edge from $2$ to any of the node $[0, 1, 2]$, it will create a cycle. Or if we try to create an edge from $2$ to any of $[3, 4]$, then every node $[0, 1, 2]$ will be going in the cycle of $[3, 4]$ eventually after traversing. This proves the above statement.

Why was this statement important?

Because, now we know that we can first safely calculate the answers for nodes that are a part of a cycle.
> $[2, 3, 4]$ in above example.
$answer[2] = answer[3] = answer[4] = cycleSize = 3$

Then we can calculate the answer for the node(s) that were not a part of the cycle but they were **directly** connected to a cycle.
> Node $1$ in above example.
$answer[1] = answer[2] + 1 = 4$

Then we can calculate the answer for the node(s) that were not a part of the cycle but they were connected to a node which was directly connected to a cycle.
> Node $0$ in above example.
$answer[0] = answer[1] + 1 = 5$

And so on...

**Approach**

- Use topological sorting to find cycles in the directed graph.
  - First calculate indegree of each node.
  - Maintain a queue and insert the nodes that have indegree $0$.
  - Then process the nodes one by one removing from queue, marking them visited.
    - Decrease the neighbour\'s indegree by $1$.
    - If it becomes $0$, push it into the queue too.
  - At last, we would have visited all the nodes that were not a part of any cycle. We will be left to visit the nodes that are a part of a cycle.
- For each node which is not visited, calculate it\'s cycle length and fill the answer for each node that is a part of that cycle. Mark them visited, so we don\'t traverse on the same cycle again.
- Now we are left to calculate answers for the nodes that were not a part of cycle. How to do that? We need these nodes in reverse order of which they were visited. Because we would have stopped inserting new nodes in the topological sorting\'s queue right when we would have encountered the first node that was a part of cycle (non-zero indegree). And we first want to calculate the answer for the node that was directly connected to it. So, we can insert them in a stack so that we will have the top of stack as the last node that was visited just before finding a cycle. And the second last node as the next element of stack and so on.

**Complexity**

- Time complexity: $O(n)$
- Space complexity: $O(n)$

Find the solution helpful? Try the previous problem of same contest, [2875. Minimum Size Subarray in Infinite Array](https://leetcode.com/problems/minimum-size-subarray-in-infinite-array/description/). Refer to my solution post [[C++, Java Python] Sliding Window | Example Image Explanation](https://leetcode.com/problems/minimum-size-subarray-in-infinite-array/solutions/4124360/c-java-python-sliding-window-example-image-explanation/).

_Explanation source: [original post](https://leetcode.com/problems/count-visited-nodes-in-a-directed-graph/solutions/4112173/)_

```java
import java.util.*;

public class Solution2876_CountVisitedNodesInADirectedGraph {
    public int[] countVisitedNodes(List<Integer> edges) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2876_CountVisitedNodesInADirectedGraphTest.java`](../../../../../../test/java/leetcode/graphs/lc_2876_count_visited_nodes_in_a_directed_graph/java/Solution2876_CountVisitedNodesInADirectedGraphTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
