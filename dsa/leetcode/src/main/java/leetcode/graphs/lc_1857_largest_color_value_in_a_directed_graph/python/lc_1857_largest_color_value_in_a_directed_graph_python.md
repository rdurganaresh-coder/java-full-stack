[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #1857 — Largest Color Value in a Directed Graph (Python)

## 📖 Problem Statement

There is a **directed graph** of `n` colored nodes and `m` edges. The nodes are numbered from `0` to `n - 1`.

You are given a string `colors` where `colors[i]` is a lowercase English letter representing the **color** of the `i^th` node in this graph (**0-indexed**). You are also given a 2D array `edges` where `edges[j] = [a_j, b_j]` indicates that there is a **directed edge** from node `a_j` to node `b_j`.

A valid **path** in the graph is a sequence of nodes `x_1 -> x_2 -> x_3 -> ... -> x_k` such that there is a directed edge from `x_i` to `x_i+1` for every `1 <= i < k`. The **color value** of the path is the number of nodes that are colored the **most frequently** occurring color along that path.

Return _the**largest color value** of any valid path in the given graph, or _`-1` _if the graph contains a cycle_.

**Example 1:**

![](../java/images/lc_1857_largest_color_value_in_a_directed_graph_img1.png)
    
    
    **Input:** colors = "abaca", edges = [[0,1],[0,2],[2,3],[3,4]]
    **Output:** 3
    **Explanation:** The path 0 -> 2 -> 3 -> 4 contains 3 nodes that are colored "a" (red in the above image).
    

**Example 2:**

![](../java/images/lc_1857_largest_color_value_in_a_directed_graph_img2.png)
    
    
    **Input:** colors = "a", edges = [[0,0]]
    **Output:** -1
    **Explanation:** There is a cycle from 0 to 0.
    

**Constraints:**

  * `n == colors.length`
  * `m == edges.length`
  * `1 <= n <= 10^5`
  * `0 <= m <= 10^5`
  * `colors` consists of lowercase English letters.
  * `0 <= a_j, b_j < n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1857_LargestColorValueInADirectedGraph_Approach1_test.py`](../../../../../../test/python/graphs/lc_1857_largest_color_value_in_a_directed_graph/Solution1857_LargestColorValueInADirectedGraph_Approach1_test.py) · [`Solution1857_LargestColorValueInADirectedGraph_Approach2_test.py`](../../../../../../test/python/graphs/lc_1857_largest_color_value_in_a_directed_graph/Solution1857_LargestColorValueInADirectedGraph_Approach2_test.py)

### 🐍 Python 1: 🔥SIMPLE💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution1857_LargestColorValueInADirectedGraph_Approach1.py`](./Solution1857_LargestColorValueInADirectedGraph_Approach1.py)

#### 📝 Explanation

---

**🧠 Intuition**

We are given a **directed graph** where each node is assigned a color. We need to find the maximum number of occurrences of a single color along **any valid path** in the graph. If the graph has a **cycle**, return `-1`.

This problem can be modeled as a **topological sort** + **dynamic programming on DAGs**.

---

**⚙️ Approach**

1. **Graph Construction**:

   * Build an adjacency list `adj` to represent the graph.
   * Track the in-degrees of each node using an array `indegree`.

2. **Color Count DP Table**:

   * Define a DP table `dp[node][color]` where `color` ranges from `0` to `25` (a–z).
     `dp[node][c]` stores the **maximum count of color `c`** along any path ending at `node`.

3. **Topological Sort using Kahn’s Algorithm**:

   * Initialize a queue with nodes of in-degree `0`.
   * Traverse the graph:

     * For each neighbor, update its color counts based on the current node.
     * When a neighbor's in-degree becomes 0, push it into the queue.

4. **Cycle Detection**:

   * Count visited nodes. If it’s less than `n`, the graph contains a cycle, and we return `-1`.

---

**⏱ Complexity**

* **Time complexity:** $O(n + e + 26 \cdot e) = O(n + 26e) = O(n + e)$

  * `n` for node initialization
  * `e` for edges
  * `26e` for color updates (26 is constant)

* **Space complexity:** $O(n + e + 26n) = O(n + e)$

  * `O(n + e)` for the graph
  * `O(26n)` for the DP table

---

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/largest-color-value-in-a-directed-graph/solutions/6781977/)_

```python
from collections import deque, defaultdict

class Solution1857_LargestColorValueInADirectedGraph_Approach1:
    def largestPathValue(self, colors: str, edges: List[List[int]]) -> int:
        n = len(colors)
        adj = [[] for _ in range(n)]
        indegree = [0] * n

        for u, v in edges:
            adj[u].append(v)
            indegree[v] += 1

        dp = [[0] * 26 for _ in range(n)]
        queue = deque()

        for i in range(n):
            if indegree[i] == 0:
                queue.append(i)
            dp[i][ord(colors[i]) - ord('a')] = 1

        visited = 0
        maxColor = 0

        while queue:
            node = queue.popleft()
            visited += 1

            for neighbor in adj[node]:
                for c in range(26):
                    inc = 1 if ord(colors[neighbor]) - ord('a') == c else 0
                    dp[neighbor][c] = max(dp[neighbor][c], dp[node][c] + inc)

                indegree[neighbor] -= 1
                if indegree[neighbor] == 0:
                    queue.append(neighbor)

            maxColor = max(maxColor, max(dp[node]))

        return maxColor if visited == n else -1
```

### 🐍 Python 2: ✅ A Few Simple Lines of Code — [`Solution1857_LargestColorValueInADirectedGraph_Approach2.py`](./Solution1857_LargestColorValueInADirectedGraph_Approach2.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

_Explanation source: [original post](https://leetcode.com/problems/largest-color-value-in-a-directed-graph/solutions/6782684/)_

```python
class Solution1857_LargestColorValueInADirectedGraph_Approach2:
    def largestPathValue(self, colors: str, edges: List[List[int]]) -> int:
        g = defaultdict(list)
        for v,u in edges: g[v].append(u)

        @cache
        def f(node, pending=set()):
            if node in pending: raise
            pending.add(node)
            z = Counter(colors[node])+reduce(or_,map(f,g[node]),Counter())
            pending.remove(node)
            return z

        try: return max(reduce(or_,map(f,range(len(colors)))).values())
        except: return -1
```
