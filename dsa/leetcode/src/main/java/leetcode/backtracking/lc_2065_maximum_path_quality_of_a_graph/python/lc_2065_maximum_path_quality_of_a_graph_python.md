[← Back to Backtracking](../../README.md)

# 🧩 #2065 — Maximum Path Quality of a Graph (Python)

## 📖 Problem Statement

There is an **undirected** graph with `n` nodes numbered from `0` to `n - 1` (**inclusive**). You are given a **0-indexed** integer array `values` where `values[i]` is the **value** of the `i^th` node. You are also given a **0-indexed** 2D integer array `edges`, where each `edges[j] = [u_j, v_j, time_j]` indicates that there is an undirected edge between the nodes `u_j` and `v_j`,_ and it takes `time_j` seconds to travel between the two nodes. Finally, you are given an integer `maxTime`.

A **valid** **path** in the graph is any path that starts at node `0`, ends at node `0`, and takes **at most** `maxTime` seconds to complete. You may visit the same node multiple times. The **quality** of a valid path is the **sum** of the values of the **unique nodes** visited in the path (each node's value is added **at most once** to the sum).

Return _the**maximum** quality of a valid path_.

**Note:** There are **at most four** edges connected to each node.

**Example 1:**

![](../java/images/lc_2065_maximum_path_quality_of_a_graph_img1.png)
    
    
    **Input:** values = [0,32,10,43], edges = [[0,1,10],[1,2,15],[0,3,10]], maxTime = 49
    **Output:** 75
    **Explanation:**
    One possible path is 0 -> 1 -> 0 -> 3 -> 0. The total time taken is 10 + 10 + 10 + 10 = 40 <= 49.
    The nodes visited are 0, 1, and 3, giving a maximal path quality of 0 + 32 + 43 = 75.
    

**Example 2:**

![](../java/images/lc_2065_maximum_path_quality_of_a_graph_img2.png)
    
    
    **Input:** values = [5,10,15,20], edges = [[0,1,10],[1,2,10],[0,3,10]], maxTime = 30
    **Output:** 25
    **Explanation:**
    One possible path is 0 -> 3 -> 0. The total time taken is 10 + 10 = 20 <= 30.
    The nodes visited are 0 and 3, giving a maximal path quality of 5 + 20 = 25.
    

**Example 3:**

![](../java/images/lc_2065_maximum_path_quality_of_a_graph_img3.png)
    
    
    **Input:** values = [1,2,3,4], edges = [[0,1,10],[1,2,11],[2,3,12],[1,3,13]], maxTime = 50
    **Output:** 7
    **Explanation:**
    One possible path is 0 -> 1 -> 3 -> 1 -> 0. The total time taken is 10 + 13 + 13 + 10 = 46 <= 50.
    The nodes visited are 0, 1, and 3, giving a maximal path quality of 1 + 2 + 4 = 7.
    

**Constraints:**

  * `n == values.length`
  * `1 <= n <= 1000`
  * `0 <= values[i] <= 10^8`
  * `0 <= edges.length <= 2000`
  * `edges[j].length == 3 `
  * `0 <= u_j < v_j <= n - 1`
  * `10 <= time_j, maxTime <= 100`
  * All the pairs `[u_j, v_j]` are **unique**.
  * There are **at most four** edges connected to each node.
  * The graph may not be connected.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2065_MaximumPathQualityOfAGraph_Approach1_test.py`](../../../../../../test/python/backtracking/lc_2065_maximum_path_quality_of_a_graph/Solution2065_MaximumPathQualityOfAGraph_Approach1_test.py) · [`Solution2065_MaximumPathQualityOfAGraph_Approach2_test.py`](../../../../../../test/python/backtracking/lc_2065_maximum_path_quality_of_a_graph/Solution2065_MaximumPathQualityOfAGraph_Approach2_test.py)

### 🐍 Python 1: Python3 || dfs w/ mask  || T/S: 67% / 79% — [`Solution2065_MaximumPathQualityOfAGraph_Approach1.py`](./Solution2065_MaximumPathQualityOfAGraph_Approach1.py)

#### 📝 Explanation

Here's the plan:

1. We construct the graph with weights

2. We recursively dfs-traverse the graph, and we keep track of the time and quality as we move from node to node.
3. We use a mask to determine whether we have visited the present node on this dfs; if not, we can increase the quality.
4. If we traverse back to the zero-node, we update the maximum quality as necessary.

[https://leetcode.com/problems/maximum-path-quality-of-a-graph/submissions/1397820301/](https://leetcode.com/problems/maximum-path-quality-of-a-graph/submissions/1397820301/)

I could be wrong, but I think that time complexity is *O*(~~2~~ 4^*N*) and space complexity is *O*(*N*), in which *N* ~ the number of nodes in reach of the zero node within `maxTime`. (The constraints limit this quantity to no greater than 10--this fact allows the code to be a little generous with time.)

_Explanation source: [original post](https://leetcode.com/problems/maximum-path-quality-of-a-graph/solutions/5817739/)_

```python
class Solution2065_MaximumPathQualityOfAGraph_Approach1:
    def maximalPathQuality(self, values: List[int], edges: List[List[int]], maxTime: int) -> int:

        def dfs(node:int, prev_qual:int, prev_time:int, prev_mask:int)-> None:

            if node == 0: 
                self.maxQuality = max(self.maxQuality, prev_qual)

            for nxt, wgt in graph[node]:
                if wgt > prev_time: continue

                if prev_mask & (1<< nxt): qual = prev_qual
                else: qual = prev_qual + values[nxt]

                mask = prev_mask | (1<< nxt)
                time = prev_time - wgt

                dfs(nxt, qual, time, mask)

            return


        self.maxQuality = 0
        graph = defaultdict(list)

        for u, v, wgt in edges:
            graph[u].append((v, wgt))
            graph[v].append((u, wgt))

        dfs(0, values[0], maxTime, 1)
        return self.maxQuality
```

### 🐍 Python 2: DP Solution — [`Solution2065_MaximumPathQualityOfAGraph_Approach2.py`](./Solution2065_MaximumPathQualityOfAGraph_Approach2.py)

```python
class Solution2065_MaximumPathQualityOfAGraph_Approach2:
    def maximalPathQuality(self, values, edges, maxTime):
        from collections import defaultdict

        # Build graph
        graph = defaultdict(list)
        for u, v, t in edges:
            graph[u].append((v, t))
            graph[v].append((u, t))

        n = len(values)
        visited = [0] * n
        self.best = 0

        def dfs(node, time_used, score):
            # If time exceeded, stop
            if time_used > maxTime:
                return

            # If we return to node 0, update answer
            if node == 0:
                self.best = max(self.best, score)

            # Explore neighbors
            for nxt, travel_time in graph[node]:
                new_time = time_used + travel_time
                if new_time > maxTime:
                    continue

                added = 0
                if visited[nxt] == 0:
                    added = values[nxt]

                visited[nxt] += 1
                dfs(nxt, new_time, score + added)
                visited[nxt] -= 1  # backtrack

        # Start DFS
        visited[0] = 1
        dfs(0, 0, values[0])

        return self.best
```
