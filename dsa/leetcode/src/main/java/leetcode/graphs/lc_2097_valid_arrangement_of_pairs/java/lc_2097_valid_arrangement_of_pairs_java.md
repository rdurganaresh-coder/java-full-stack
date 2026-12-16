<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2097 — Valid Arrangement of Pairs

### *Graphs & Shortest Path · Array, Depth-First Search, Graph Theory, Eulerian Circuit, Eulerian Path, Semi-Eulerian Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2097** | 🔴 Hard | Array, Depth-First Search, Graph Theory, Eulerian Circuit, Eulerian Path, Semi-Eulerian Graph | [`Solution2097_ValidArrangementOfPairs_Approach1.java`](./Solution2097_ValidArrangementOfPairs_Approach1.java) · [`Solution2097_ValidArrangementOfPairs_Approach2.java`](./Solution2097_ValidArrangementOfPairs_Approach2.java) · [`Solution2097_ValidArrangementOfPairs_Approach3.java`](./Solution2097_ValidArrangementOfPairs_Approach3.java) | [Open Problem](https://leetcode.com/problems/valid-arrangement-of-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `pairs` where `pairs[i] = [start_i, end_i]`. An arrangement of `pairs` is **valid** if for every index `i` where `1 <= i < pairs.length`, we have `end_i-1 == start_i`.

Return _**any** valid arrangement of _`pairs`.

**Note:** The inputs will be generated such that there exists a valid arrangement of `pairs`.

**Example 1:**
    
    
    **Input:** pairs = [[5,1],[4,5],[11,9],[9,4]]
    **Output:** [[11,9],[9,4],[4,5],[5,1]]
    **Explanation:** This is a valid arrangement since end_i-1 always equals start_i.
    end_0 = 9 == 9 = start_1 
    end_1 = 4 == 4 = start_2
    end_2 = 5 == 5 = start_3
    

**Example 2:**
    
    
    **Input:** pairs = [[1,3],[3,2],[2,1]]
    **Output:** [[1,3],[3,2],[2,1]]
    **Explanation:**
    This is a valid arrangement since end_i-1 always equals start_i.
    end_0 = 3 == 3 = start_1
    end_1 = 2 == 2 = start_2
    The arrangements [[2,1],[1,3],[3,2]] and [[3,2],[2,1],[1,3]] are also valid.
    

**Example 3:**
    
    
    **Input:** pairs = [[1,2],[1,3],[2,1]]
    **Output:** [[1,2],[2,1],[1,3]]
    **Explanation:**
    This is a valid arrangement since end_i-1 always equals start_i.
    end_0 = 2 == 2 = start_1
    end_1 = 1 == 1 = start_2
    

**Constraints:**

  * `1 <= pairs.length <= 10^5`
  * `pairs[i].length == 2`
  * `0 <= start_i, end_i <= 10^9`
  * `start_i != end_i`
  * No two pairs are exactly the same.
  * There **exists** a valid arrangement of `pairs`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2097_ValidArrangementOfPairs_Approach1.java`](./Solution2097_ValidArrangementOfPairs_Approach1.java)

```java
import java.util.*;

public class Solution2097_ValidArrangementOfPairs_Approach1 {

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adjacencyMatrix = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        // Build the adjacency list and track in-degrees and out-degrees
        for (int[] pair : pairs) {
            int start = pair[0], end = pair[1];
            adjacencyMatrix
                .computeIfAbsent(start, k -> new ArrayDeque<>())
                .add(end);
            outDegree.put(start, outDegree.getOrDefault(start, 0) + 1);
            inDegree.put(end, inDegree.getOrDefault(end, 0) + 1);
        }

        List<Integer> result = new ArrayList<>();

        // Find the start node (outDegree == inDegree + 1)
        int startNode = -1;
        for (int node : outDegree.keySet()) {
            if (outDegree.get(node) == inDegree.getOrDefault(node, 0) + 1) {
                startNode = node;
                break;
            }
        }

        // If no such node exists, start from the first pair's first element
        if (startNode == -1) {
            startNode = pairs[0][0];
        }

        // Start DFS traversal
        visit(startNode, adjacencyMatrix, result);

        // Reverse the result since DFS gives us the path in reverse
        Collections.reverse(result);

        // Construct the result pairs
        int[][] pairedResult = new int[result.size() - 1][2];
        for (int i = 1; i < result.size(); i++) {
            pairedResult[i - 1] = new int[] {
                result.get(i - 1),
                result.get(i),
            };
        }

        return pairedResult;
    }

    private void visit(
        int node,
        Map<Integer, Deque<Integer>> adjMatrix,
        List<Integer> res
    ) {
        Deque<Integer> neighbors = adjMatrix.get(node);
        while (neighbors != null && !neighbors.isEmpty()) {
            int nextNode = neighbors.pollFirst();
            visit(nextNode, adjMatrix, res);
        }
        res.add(node);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2097_ValidArrangementOfPairs_Approach2.java`](./Solution2097_ValidArrangementOfPairs_Approach2.java)

```java
import java.util.*;

public class Solution2097_ValidArrangementOfPairs_Approach2 {

    public int[][] validArrangement(int[][] pairs) {
        HashMap<Integer, LinkedList<Integer>> adjacencyMatrix = new HashMap<>();
        HashMap<Integer, Integer> inDegree = new HashMap<>(), outDegree =
            new HashMap<>();

        // Build the adjacency list and track in-degrees and out-degrees
        for (int[] pair : pairs) {
            int start = pair[0], end = pair[1];
            adjacencyMatrix.putIfAbsent(start, new LinkedList<>());
            adjacencyMatrix.get(start).add(end);
            outDegree.put(start, outDegree.getOrDefault(start, 0) + 1);
            inDegree.put(end, inDegree.getOrDefault(end, 0) + 1);
        }

        ArrayList<Integer> result = new ArrayList<>();

        // Find the start node (outDegree == inDegree + 1)
        int startNode = -1;
        for (int node : outDegree.keySet()) {
            if (outDegree.get(node) == inDegree.getOrDefault(node, 0) + 1) {
                startNode = node;
                break;
            }
        }

        // If no such node exists, start from the first pair's first element
        if (startNode == -1) {
            startNode = pairs[0][0];
        }

        Stack<Integer> nodeStack = new Stack<>();
        nodeStack.push(startNode);

        // Iterative DFS using stack
        while (!nodeStack.empty()) {
            int node = nodeStack.peek();
            if (
                adjacencyMatrix.getOrDefault(node, new LinkedList<>()).size() >
                0
            ) {
                // Visit the next node
                int nextNode = adjacencyMatrix.get(node).removeFirst();
                nodeStack.push(nextNode);
            } else {
                // No more neighbors to visit, add node to result
                result.add(node);
                nodeStack.pop();
            }
        }

        // Reverse the result since we collected nodes in reverse order
        Collections.reverse(result);

        // Construct the result pairs
        int[][] pairedResult = new int[result.size() - 1][2];
        for (int i = 1; i < result.size(); ++i) {
            pairedResult[i - 1][0] = result.get(i - 1);
            pairedResult[i - 1][1] = result.get(i);
        }

        return pairedResult;
    }
}
```

### 💡 Approach 3: Stitch Directed Edges via Hierholzer’s Trail 🧵 — [`Solution2097_ValidArrangementOfPairs_Approach3.java`](./Solution2097_ValidArrangementOfPairs_Approach3.java)

#### 📝 Explanation

**💡 Intuition**

> **Euler trail starting point**
>
> Treat each pair as a directed edge. A node with one extra outgoing edge must start the trail; in an Eulerian circuit, any node suffices.

When every directed edge must form a continuous trail, track vertex degree balances (`out - in`) to identify the Euler trail start.

> A net outgoing degree of +1 singles out the Euler trail beginning.

---

**🛠️ Approach: Forward Traversal, Reverse Recording**

Count degree balances `out - in` to find the start node where balance is `+1`. Push nodes onto a stack while consuming edges. When a node has no remaining outgoing edges, pop it and write `{curr, prev_node}` backward into the result.

**Eulerian trail invariant** — Hierholzer’s traversal consumes every edge in a valid graph, emitting vertices in reverse trail order so consecutive `(curr, prev_node)` pairs reconstruct each edge.

---

**🔍 Stack Trace with Two Edges**

| Input | Output |
|---|---|
| `pairs = [[1,2],[2,3]]` | `[[1,2],[2,3]]` |

Start at `1`. Push `1`, then `2`, then `3`. Node `3` has no exits: pop `3`. Pop `2` and write `[2,3]` at index 1. Pop `1` and write `[1,2]` at index 0.

*Nodes pop at dead ends and write pairs from right to left.*

---

**⏱️ Complexity**

> **Cost at a glance:** time `O(n)`; space `O(n)`.

Visiting each pair and popping each edge once takes linear time, where n is the number of pairs. The adjacency map, balances, stack, and result array store up to n edges.

---

**💻 Reference implementation**

_Explanation source: [original post](https://leetcode.com/problems/valid-arrangement-of-pairs/solutions/8635969/)_

```java
import java.util.*;

public class Solution2097_ValidArrangementOfPairs_Approach3 {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>();

        for (int[] edge : pairs) {
            adj.computeIfAbsent(edge[0], k -> new ArrayDeque<>()).push(edge[1]);
            balance.put(edge[0], balance.getOrDefault(edge[0], 0) + 1);
            balance.put(edge[1], balance.getOrDefault(edge[1], 0) - 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : balance.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        int[][] result = new int[pairs.length][2];
        int write_idx = pairs.length - 1;
        Deque<Integer> st = new ArrayDeque<>();
        st.push(start);

        int prev_node = -1;
        boolean has_prev = false;

        while (!st.isEmpty()) {
            int curr = st.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.pop();
                st.push(next);
            } else {
                st.pop();
                if (has_prev) {
                    result[write_idx--] = new int[]{curr, prev_node};
                }
                prev_node = curr;
                has_prev = true;
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2097_ValidArrangementOfPairs_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2097_valid_arrangement_of_pairs/java/Solution2097_ValidArrangementOfPairs_Approach1Test.java)
- [`Solution2097_ValidArrangementOfPairs_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2097_valid_arrangement_of_pairs/java/Solution2097_ValidArrangementOfPairs_Approach2Test.java)
- [`Solution2097_ValidArrangementOfPairs_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_2097_valid_arrangement_of_pairs/java/Solution2097_ValidArrangementOfPairs_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
