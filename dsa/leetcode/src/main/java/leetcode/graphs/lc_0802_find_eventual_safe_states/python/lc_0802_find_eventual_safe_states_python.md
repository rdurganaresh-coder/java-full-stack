[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #802 — Find Eventual Safe States (Python)

## 📖 Problem Statement

There is a directed graph of `n` nodes with each node labeled from `0` to `n - 1`. The graph is represented by a **0-indexed** 2D integer array `graph` where `graph[i]` is an integer array of nodes adjacent to node `i`, meaning there is an edge from node `i` to each node in `graph[i]`.

A node is a **terminal node** if there are no outgoing edges. A node is a **safe node** if every possible path starting from that node leads to a **terminal node** (or another safe node).

Return _an array containing all the**safe nodes** of the graph_. The answer should be sorted in **ascending** order.

**Example 1:**

![Illustration of graph](../java/images/lc_0802_find_eventual_safe_states_img1.png)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution0802_FindEventualSafeStates_Approach1_test.py`](../../../../../../test/python/graphs/lc_0802_find_eventual_safe_states/Solution0802_FindEventualSafeStates_Approach1_test.py) · [`Solution0802_FindEventualSafeStates_Approach2_test.py`](../../../../../../test/python/graphs/lc_0802_find_eventual_safe_states/Solution0802_FindEventualSafeStates_Approach2_test.py) · [`Solution0802_FindEventualSafeStates_Approach3_test.py`](../../../../../../test/python/graphs/lc_0802_find_eventual_safe_states/Solution0802_FindEventualSafeStates_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0802_FindEventualSafeStates_Approach1.py`](./Solution0802_FindEventualSafeStates_Approach1.py)

```python
class Solution0802_FindEventualSafeStates_Approach1:
    def eventualSafeNodes(self, graph: List[List[int]]) -> List[int]:
        n = len(graph)
        indegree = [0] * n
        adj = [[] for _ in range(n)]

        for i in range(n):
            for node in graph[i]:
                adj[node].append(i)
                indegree[i] += 1

        q = deque()
        # Push all the nodes with indegree zero in the queue.
        for i in range(n):
            if indegree[i] == 0:
                q.append(i)

        safe = [False] * n
        while q:
            node = q.popleft()
            safe[node] = True

            for neighbor in adj[node]:
                # Delete the edge "node -> neighbor".
                indegree[neighbor] -= 1
                if indegree[neighbor] == 0:
                    q.append(neighbor)

        safeNodes = []
        for i in range(n):
            if safe[i]:
                safeNodes.append(i)

        return safeNodes
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0802_FindEventualSafeStates_Approach2.py`](./Solution0802_FindEventualSafeStates_Approach2.py)

```python
class Solution0802_FindEventualSafeStates_Approach2:
    def dfs(self, node, adj, visit, inStack):
        # If the node is already in the stack, we have a cycle.
        if inStack[node]:
            return True
        if visit[node]:
            return False
        # Mark the current node as visited and part of current recursion stack.
        visit[node] = True
        inStack[node] = True
        for neighbor in adj[node]:
            if self.dfs(neighbor, adj, visit, inStack):
                return True
        # Remove the node from the stack.
        inStack[node] = False
        return False

    def eventualSafeNodes(self, graph: List[List[int]]) -> List[int]:
        n = len(graph)

        visit = [False] * n
        inStack = [False] * n

        for i in range(n):
            self.dfs(i, graph, visit, inStack)

        safeNodes = []
        for i in range(n):
            if not inStack[i]:
                safeNodes.append(i)

        return safeNodes
```

### 🐍 Python 3: Easy Python DFS Solution — [`Solution0802_FindEventualSafeStates_Approach3.py`](./Solution0802_FindEventualSafeStates_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-eventual-safe-states/solutions/6321917/)_

```python
class Solution0802_FindEventualSafeStates_Approach3:
    def eventualSafeNodes(self, graph: List[List[int]]) -> List[int]:
        n = len(graph)
        res = []
        visited = set()
        memo = [0] * n

        def dfs(i):
            if memo[i] == 1 or len(graph[i]) == 0:
                return True
            elif memo[i] == -1 or i in visited:
                return False

            visited.add(i)

            for neighbour in graph[i]:
                if not dfs(neighbour):
                    memo[i] = -1
                    return False

            memo[i] = 1
            return True

        for i in range(n):
            if dfs(i):
                res.append(i)

        return res
```
