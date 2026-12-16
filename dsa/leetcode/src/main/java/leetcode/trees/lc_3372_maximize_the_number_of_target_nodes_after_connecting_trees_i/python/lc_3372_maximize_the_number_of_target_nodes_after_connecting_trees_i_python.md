[← Back to Trees & Tries](../../README.md)

# 🧩 #3372 — Maximize the Number of Target Nodes After Connecting Trees I (Python)

## 📖 Problem Statement

There exist two **undirected** trees with `n` and `m` nodes, with **distinct** labels in ranges `[0, n - 1]` and `[0, m - 1]`, respectively.

You are given two 2D integer arrays `edges1` and `edges2` of lengths `n - 1` and `m - 1`, respectively, where `edges1[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the first tree and `edges2[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i` in the second tree. You are also given an integer `k`.

Node `u` is **target** to node `v` if the number of edges on the path from `u` to `v` is less than or equal to `k`. **Note** that a node is _always_ **target** to itself.

Return an array of `n` integers `answer`, where `answer[i]` is the **maximum** possible number of nodes **target** to node `i` of the first tree if you have to connect one node from the first tree to another node in the second tree.

**Note** that queries are independent from each other. That is, for every query you will remove the added edge before proceeding to the next query.

**Example 1:**

**Input:** edges1 = [[0,1],[0,2],[2,3],[2,4]], edges2 = [[0,1],[0,2],[0,3],[2,7],[1,4],[4,5],[4,6]], k = 2

**Output:** [9,7,9,8,8]

**Explanation:**

  * For `i = 0`, connect node 0 from the first tree to node 0 from the second tree.
  * For `i = 1`, connect node 1 from the first tree to node 0 from the second tree.
  * For `i = 2`, connect node 2 from the first tree to node 4 from the second tree.
  * For `i = 3`, connect node 3 from the first tree to node 4 from the second tree.
  * For `i = 4`, connect node 4 from the first tree to node 4 from the second tree.

![](../java/images/lc_3372_maximize_the_number_of_target_nodes_after_connecting_trees_i_img1.png)

**Example 2:**

**Input:** edges1 = [[0,1],[0,2],[0,3],[0,4]], edges2 = [[0,1],[1,2],[2,3]], k = 1

**Output:** [6,3,3,3,3]

**Explanation:**

For every `i`, connect node `i` of the first tree with any node of the second tree.

![](../java/images/lc_3372_maximize_the_number_of_target_nodes_after_connecting_trees_i_img2.png)

**Constraints:**

  * `2 <= n, m <= 1000`
  * `edges1.length == n - 1`
  * `edges2.length == m - 1`
  * `edges1[i].length == edges2[i].length == 2`
  * `edges1[i] = [a_i, b_i]`
  * `0 <= a_i, b_i < n`
  * `edges2[i] = [u_i, v_i]`
  * `0 <= u_i, v_i < m`
  * The input is generated such that `edges1` and `edges2` represent valid trees.
  * `0 <= k <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1_test.py`](../../../../../../test/python/trees/lc_3372_maximize_the_number_of_target_nodes_after_connecting_trees_i/Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1_test.py) · [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach2_test.py`](../../../../../../test/python/trees/lc_3372_maximize_the_number_of_target_nodes_after_connecting_trees_i/Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach2_test.py) · [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3_test.py`](../../../../../../test/python/trees/lc_3372_maximize_the_number_of_target_nodes_after_connecting_trees_i/Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1.py`](./Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1.py)

```python
class Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach1:
    def maxTargetNodes(
        self, edges1: List[List[int]], edges2: List[List[int]], k: int
    ) -> List[int]:
        def dfs(
            node: int, parent: int, children: List[List[int]], k: int
        ) -> int:
            if k < 0:
                return 0
            res = 1
            for child in children[node]:
                if child == parent:
                    continue
                res += dfs(child, node, children, k - 1)
            return res

        def build(edges: List[List[int]], k: int) -> List[int]:
            n = len(edges) + 1
            children = [[] for _ in range(n)]
            for u, v in edges:
                children[u].append(v)
                children[v].append(u)
            res = [0] * n
            for i in range(n):
                res[i] = dfs(i, -1, children, k)
            return res

        n = len(edges1) + 1
        count1 = build(edges1, k)
        count2 = build(edges2, k - 1)
        maxCount2 = max(count2)
        res = [count1[i] + maxCount2 for i in range(n)]
        return res
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach2.py`](./Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach2.py)

#### 📝 Explanation

-----

---
---

**Intuition**

The problem involves two trees: `tree1` and `tree2`. For each node in `tree1`, we want to compute how many nodes are reachable within distance `k`. Additionally, for any node in `tree2`, we want to compute how many nodes are reachable within distance `k - 1`. The intuition is to take advantage of BFS to determine these reachable nodes because trees have no cycles and BFS will visit all nodes at each level exactly once. Since the two trees are independent, we can precompute their respective reachability values and then combine them efficiently.

**Approach**

1. **Parse the Graphs**: Construct adjacency lists for both trees from the edge lists. Determine the size of each graph based on the largest node index.
2. **BFS on Tree1**: For each node in `tree1`, perform a BFS up to depth `k` and count how many nodes can be reached. Store these counts in `path1[]`.
3. **BFS on Tree2**: For each node in `tree2`, perform a BFS up to depth `k-1` (since you can teleport into tree2 and then move `k-1` steps). Keep track of the maximum count obtained across all nodes.
4. **Combine Results**: Add the maximum number of reachable nodes in `tree2` to each entry in `path1[]`, representing the best case if teleporting is used optimally.
5. **Return `path1`**: Each value represents the maximum reachable nodes if starting from the corresponding node in `tree1`.

**Complexity**

* **Time complexity**:

  * Building adjacency lists: $O(E_1 + E_2)$ where $E_1$ and $E_2$ are the number of edges in `tree1` and `tree2`.
  * BFS from each node in `tree1`: $O(N \cdot (V_1 + E_1))$, where $N$ is the number of nodes in `tree1`, and $V_1$ is the average number of nodes visited within distance $k$.
  * BFS from each node in `tree2`: $O(M \cdot (V_2 + E_2))$, where $M$ is the number of nodes in `tree2`, and $V_2$ is the average number of nodes visited within distance $k - 1$.
  * Overall: The total time complexity is approximately
    $O(N \cdot \text{avgBFS}_k + M \cdot \text{avgBFS}_{k-1})$,
    where avgBFS is the average number of nodes reachable within `k` or `k-1` steps in each tree.

* **Space complexity**:

  * Adjacency lists: $O(N + E_1 + M + E_2)$
  * BFS visited sets and queues: Up to $O(N)$ and $O(M)$ in worst case
  * Result storage: $O(N)$
  * Overall: $O(N + M + E_1 + E_2)$

---

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-i/solutions/6788969/)_

```python
from collections import deque

class Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach2:
    def maxTargetNodes(self, edges1, edges2, k):
        def bfs(start, adj, k):
            if k == 0:
                return 1
            visited = set([start])
            q = deque([start])
            level = 0
            nodes_reached = 1

            while q and level < k:
                for _ in range(len(q)):
                    node = q.popleft()
                    for neighbor in adj[node]:
                        if neighbor not in visited:
                            visited.add(neighbor)
                            q.append(neighbor)
                            nodes_reached += 1
                level += 1
            return nodes_reached

        n = max(max(e) for e in edges1) + 1
        m = max(max(e) for e in edges2) + 1

        adj1 = [[] for _ in range(n)]
        adj2 = [[] for _ in range(m)]

        for u, v in edges1:
            adj1[u].append(v)
            adj1[v].append(u)

        for u, v in edges2:
            adj2[u].append(v)
            adj2[v].append(u)

        path1 = [bfs(i, adj1, k) for i in range(n)]

        max_found = 0
        if k > 0:
            for i in range(m):
                max_found = max(max_found, bfs(i, adj2, k - 1))

        return [p + max_found for p in path1]
```

### 🐍 Python 3: ✅ very easy solution | BFS uwu — [`Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3.py`](./Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3.py)

```python
from collections import deque
from typing import List

class Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach3:
    def maxTargetNodes(self, edges1: List[List[int]], edges2: List[List[int]], k: int) -> List[int]:
        def build_graph(edges):
            n = len(edges) + 1
            graph = [[] for _ in range(n)]
            for u, v in edges:
                graph[u].append(v)
                graph[v].append(u)
            return graph

        def bfs_count_max(graph, max_dist):
            n = len(graph)
            result = [0] * n
            for start in range(n):
                visited = [False] * n
                q = deque()
                q.append((start, 0))
                visited[start] = True
                count = 1
                while q:
                    node, dist = q.popleft()
                    if dist == max_dist:
                        continue
                    for neighbor in graph[node]:
                        if not visited[neighbor]:
                            visited[neighbor] = True
                            q.append((neighbor, dist + 1))
                            count += 1
                result[start] = count
            return result

        g1 = build_graph(edges1)
        g2 = build_graph(edges2)

        if k == 0:
            return [1] * len(g1)

        cnt1 = bfs_count_max(g1, k)
        cnt2 = bfs_count_max(g2, k - 1)
        max_cnt2 = max(cnt2)

        return [cnt + max_cnt2 for cnt in cnt1]
```
