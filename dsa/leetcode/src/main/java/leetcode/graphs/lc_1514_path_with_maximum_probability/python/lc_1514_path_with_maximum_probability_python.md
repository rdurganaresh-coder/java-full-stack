[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #1514 — Path with Maximum Probability (Python)

## 📖 Problem Statement

You are given an undirected weighted graph of `n` nodes (0-indexed), represented by an edge list where `edges[i] = [a, b]` is an undirected edge connecting the nodes `a` and `b` with a probability of success of traversing that edge `succProb[i]`.

Given two nodes `start` and `end`, find the path with the maximum probability of success to go from `start` to `end` and return its success probability.

If there is no path from `start` to `end`, **return 0**. Your answer will be accepted if it differs from the correct answer by at most **1e-5**.

**Example 1:**

**![](../java/images/lc_1514_path_with_maximum_probability_img1.png)**
    
    
    **Input:** n = 3, edges = [[0,1],[1,2],[0,2]], succProb = [0.5,0.5,0.2], start = 0, end = 2
    **Output:** 0.25000
    **Explanation:** There are two paths from start to end, one having a probability of success = 0.2 and the other has 0.5 * 0.5 = 0.25.
    

**Example 2:**

**![](../java/images/lc_1514_path_with_maximum_probability_img2.png)**
    
    
    **Input:** n = 3, edges = [[0,1],[1,2],[0,2]], succProb = [0.5,0.5,0.3], start = 0, end = 2
    **Output:** 0.30000
    

**Example 3:**

**![](../java/images/lc_1514_path_with_maximum_probability_img3.png)**
    
    
    **Input:** n = 3, edges = [[0,1]], succProb = [0.5], start = 0, end = 2
    **Output:** 0.00000
    **Explanation:** There is no path between 0 and 2.
    

**Constraints:**

  * `2 <= n <= 10^4`
  * `0 <= start, end < n`
  * `start != end`
  * `0 <= a, b < n`
  * `a != b`
  * `0 <= succProb.length == edges.length <= 2*10^4`
  * `0 <= succProb[i] <= 1`
  * There is at most one edge between every two nodes.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1514_PathWithMaximumProbability_Approach1_test.py`](../../../../../../test/python/graphs/lc_1514_path_with_maximum_probability/Solution1514_PathWithMaximumProbability_Approach1_test.py) · [`Solution1514_PathWithMaximumProbability_Approach2_test.py`](../../../../../../test/python/graphs/lc_1514_path_with_maximum_probability/Solution1514_PathWithMaximumProbability_Approach2_test.py) · [`Solution1514_PathWithMaximumProbability_Approach3_test.py`](../../../../../../test/python/graphs/lc_1514_path_with_maximum_probability/Solution1514_PathWithMaximumProbability_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1514_PathWithMaximumProbability_Approach1.py`](./Solution1514_PathWithMaximumProbability_Approach1.py)

```python
class Solution1514_PathWithMaximumProbability_Approach1:
    def maxProbability(
        self,
        n: int,
        edges: List[List[int]],
        succProb: List[float],
        start: int,
        end: int,
    ) -> float:
        max_prob = [0] * n
        max_prob[start] = 1

        for i in range(n - 1):
            # If there is no larger probability found during an entire round of updates,
            # stop the update process.
            has_update = 0
            for j in range(len(edges)):
                u, v = edges[j]
                path_prob = succProb[j]
                if max_prob[u] * path_prob > max_prob[v]:
                    max_prob[v] = max_prob[u] * path_prob
                    has_update = 1
                if max_prob[v] * path_prob > max_prob[u]:
                    max_prob[u] = max_prob[v] * path_prob
                    has_update = 1
            if not has_update:
                break

        return max_prob[end]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1514_PathWithMaximumProbability_Approach2.py`](./Solution1514_PathWithMaximumProbability_Approach2.py)

```python
class Solution1514_PathWithMaximumProbability_Approach2:
    def maxProbability(
        self,
        n: int,
        edges: List[List[int]],
        succProb: List[float],
        start: int,
        end: int,
    ) -> float:
        graph = defaultdict(list)
        for i, (a, b) in enumerate(edges):
            graph[a].append([b, succProb[i]])
            graph[b].append([a, succProb[i]])

        max_prob = [0.0] * n
        max_prob[start] = 1.0

        queue = deque([start])
        while queue:
            cur_node = queue.popleft()
            for nxt_node, path_prob in graph[cur_node]:

                # Only update max_prob[nxt_node] if the current path increases
                # the probability of reach nxt_node.
                if max_prob[cur_node] * path_prob > max_prob[nxt_node]:
                    max_prob[nxt_node] = max_prob[cur_node] * path_prob
                    queue.append(nxt_node)

        return max_prob[end]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1514_PathWithMaximumProbability_Approach3.py`](./Solution1514_PathWithMaximumProbability_Approach3.py)

```python
class Solution1514_PathWithMaximumProbability_Approach3:
    def maxProbability(
        self,
        n: int,
        edges: List[List[int]],
        succProb: List[float],
        start: int,
        end: int,
    ) -> float:
        graph = defaultdict(list)
        for i, (u, v) in enumerate(edges):
            graph[u].append((v, succProb[i]))
            graph[v].append((u, succProb[i]))

        max_prob = [0.0] * n
        max_prob[start] = 1.0

        pq = [(-1.0, start)]
        while pq:
            cur_prob, cur_node = heapq.heappop(pq)
            if cur_node == end:
                return -cur_prob

            # Mark the node as processed by clearing its adjacency list
            if graph[cur_node]:  # Only clear if the list is not already empty
                for nxt_node, path_prob in graph[cur_node]:
                    if -cur_prob * path_prob > max_prob[nxt_node]:
                        max_prob[nxt_node] = -cur_prob * path_prob
                        heapq.heappush(pq, (-max_prob[nxt_node], nxt_node))
                graph[
                    cur_node
                ].clear()  # Clear the adjacency list after processing

        return 0.0
```
