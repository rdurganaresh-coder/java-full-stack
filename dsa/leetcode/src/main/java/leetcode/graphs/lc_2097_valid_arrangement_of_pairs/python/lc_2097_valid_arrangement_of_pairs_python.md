[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #2097 — Valid Arrangement of Pairs (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2097_ValidArrangementOfPairs_Approach1_test.py`](../../../../../../test/python/graphs/lc_2097_valid_arrangement_of_pairs/Solution2097_ValidArrangementOfPairs_Approach1_test.py) · [`Solution2097_ValidArrangementOfPairs_Approach2_test.py`](../../../../../../test/python/graphs/lc_2097_valid_arrangement_of_pairs/Solution2097_ValidArrangementOfPairs_Approach2_test.py) · [`Solution2097_ValidArrangementOfPairs_Approach3_test.py`](../../../../../../test/python/graphs/lc_2097_valid_arrangement_of_pairs/Solution2097_ValidArrangementOfPairs_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2097_ValidArrangementOfPairs_Approach1.py`](./Solution2097_ValidArrangementOfPairs_Approach1.py)

```python
class Solution2097_ValidArrangementOfPairs_Approach1:
    def validArrangement(self, pairs):
        from collections import defaultdict, deque

        adjacencyMatrix = defaultdict(deque)
        inDegree, outDegree = defaultdict(int), defaultdict(int)

        # Build the adjacency list and track in-degrees and out-degrees
        for pair in pairs:
            start, end = pair
            adjacencyMatrix[start].append(end)
            outDegree[start] += 1
            inDegree[end] += 1

        result = []

        def visit(node):
            while adjacencyMatrix[node]:
                nextNode = adjacencyMatrix[node].popleft()
                visit(nextNode)
            result.append(node)

        # Find the start node (outDegree == 1 + inDegree )
        startNode = -1
        for node in outDegree:
            if outDegree[node] == inDegree[node] + 1:
                startNode = node
                break

        # If no such node exists, start from the first pair's first element
        if startNode == -1:
            startNode = pairs[0][0]

        # Start DFS traversal
        visit(startNode)

        # Reverse the result since DFS gives us the path in reverse
        result.reverse()

        # Construct the result pairs
        pairedResult = [
            [result[i - 1], result[i]] for i in range(1, len(result))
        ]

        return pairedResult
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2097_ValidArrangementOfPairs_Approach2.py`](./Solution2097_ValidArrangementOfPairs_Approach2.py)

```python
class Solution2097_ValidArrangementOfPairs_Approach2:
    def validArrangement(self, pairs):
        adjacencyMatrix = collections.defaultdict(list)
        inDegree, outDegree = collections.defaultdict(
            int
        ), collections.defaultdict(int)

        # Build the adjacency list and track in-degrees and out-degrees
        for pair in pairs:
            start, end = pair[0], pair[1]
            adjacencyMatrix[start].append(end)
            outDegree[start] += 1
            inDegree[end] += 1

        result = []

        # Find the start node (outDegree == inDegree + 1)
        startNode = -1
        for node in outDegree:
            if outDegree[node] == inDegree[node] + 1:
                startNode = node
                break

        # If no such node exists, start from the first pair's first element
        if startNode == -1:
            startNode = pairs[0][0]

        nodeStack = [startNode]

        # Iterative DFS using stack
        while nodeStack:
            node = nodeStack[-1]
            if adjacencyMatrix[node]:
                # Visit the next node
                nextNode = adjacencyMatrix[node].pop(0)
                nodeStack.append(nextNode)
            else:
                # No more neighbors to visit, add node to result
                result.append(node)
                nodeStack.pop()

        # Reverse the result since we collected nodes in reverse order
        result.reverse()

        # Construct the result pairs
        pairedResult = []
        for i in range(1, len(result)):
            pairedResult.append([result[i - 1], result[i]])

        return pairedResult
```

### 🐍 Python 3: Stitch Directed Edges via Hierholzer’s Trail 🧵 — [`Solution2097_ValidArrangementOfPairs_Approach3.py`](./Solution2097_ValidArrangementOfPairs_Approach3.py)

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

```python
class Solution2097_ValidArrangementOfPairs_Approach3:
    def validArrangement(self, pairs: list[list[int]]) -> list[list[int]]:
        adj = {}
        balance = {}

        for u, v in pairs:
            if u not in adj:
                adj[u] = []
            adj[u].append(v)
            balance[u] = balance.get(u, 0) + 1
            balance[v] = balance.get(v, 0) - 1

        start = pairs[0][0]
        for node, deg in balance.items():
            if deg == 1:
                start = node
                break

        result = [None] * len(pairs)
        write_idx = len(pairs) - 1
        st = [start]

        prev_node = -1
        has_prev = False

        while st:
            curr = st[-1]
            neighbors = adj.get(curr, None)
            if neighbors:
                next_node = neighbors.pop()
                st.append(next_node)
            else:
                st.pop()
                if has_prev:
                    result[write_idx] = [curr, prev_node]
                    write_idx -= 1
                prev_node = curr
                has_prev = True

        return result
```
