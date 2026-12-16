[← Back to Dynamic Programming](../../README.md)

# 🧩 #3543 — Maximum Weighted K-Edge Path (Python)

## 📖 Problem Statement

You are given an integer `n` and a **Directed Acyclic Graph (DAG)** with `n` nodes labeled from 0 to `n - 1`. This is represented by a 2D array `edges`, where `edges[i] = [u_i, v_i, w_i]` indicates a directed edge from node `u_i` to `v_i` with weight `w_i`.

You are also given two integers, `k` and `t`.

Your task is to determine the **maximum** possible sum of edge weights for any path in the graph such that:

  * The path contains **exactly** `k` edges.
  * The total sum of edge weights in the path is **strictly** less than `t`.



Return the **maximum** possible sum of weights for such a path. If no such path exists, return `-1`.

**Example 1:**

**Input:** n = 3, edges = [[0,1,1],[1,2,2]], k = 2, t = 4

**Output:** 3

**Explanation:**

![](../java/images/lc_3543_maximum_weighted_k_edge_path_img1.png)

  * The only path with `k = 2` edges is `0 -> 1 -> 2` with weight `1 + 2 = 3 < t`.
  * Thus, the maximum possible sum of weights less than `t` is 3.



**Example 2:**

**Input:** n = 3, edges = [[0,1,2],[0,2,3]], k = 1, t = 3

**Output:** 2

**Explanation:**

![](../java/images/lc_3543_maximum_weighted_k_edge_path_img2.png)

  * There are two paths with `k = 1` edge: 
    * `0 -> 1` with weight `2 < t`.
    * `0 -> 2` with weight `3 = t`, which is not strictly less than `t`.
  * Thus, the maximum possible sum of weights less than `t` is 2.



**Example 3:**

**Input:** n = 3, edges = [[0,1,6],[1,2,8]], k = 1, t = 6

**Output:** -1

**Explanation:**

![](../java/images/lc_3543_maximum_weighted_k_edge_path_img3.png)

  * There are two paths with k = 1 edge: 
    * `0 -> 1` with weight `6 = t`, which is not strictly less than `t`.
    * `1 -> 2` with weight `8 > t`, which is not strictly less than `t`.
  * Since there is no path with sum of weights strictly less than `t`, the answer is -1.



**Constraints:**

  * `1 <= n <= 300`
  * `0 <= edges.length <= 300`
  * `edges[i] = [u_i, v_i, w_i]`
  * `0 <= u_i, v_i < n`
  * `u_i != v_i`
  * `1 <= w_i <= 10`
  * `0 <= k <= 300`
  * `1 <= t <= 600`
  * The input graph is **guaranteed** to be a **DAG**.
  * There are no duplicate edges.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3543_MaximumWeightedKEdgePath_Approach1_test.py`](../../../../../../test/python/dp/lc_3543_maximum_weighted_k_edge_path/Solution3543_MaximumWeightedKEdgePath_Approach1_test.py) · [`Solution3543_MaximumWeightedKEdgePath_Approach2_test.py`](../../../../../../test/python/dp/lc_3543_maximum_weighted_k_edge_path/Solution3543_MaximumWeightedKEdgePath_Approach2_test.py) · [`Solution3543_MaximumWeightedKEdgePath_Approach3_test.py`](../../../../../../test/python/dp/lc_3543_maximum_weighted_k_edge_path/Solution3543_MaximumWeightedKEdgePath_Approach3_test.py)

### 🐍 Python 1: DP || Tabulation — [`Solution3543_MaximumWeightedKEdgePath_Approach1.py`](./Solution3543_MaximumWeightedKEdgePath_Approach1.py)

#### 📝 Explanation

**Intuition**

- Brute force:
    - from every node, perform a BFS up to depth k, exploring all of its neighbors.
    - Then loop again to check the maximum sum for every node with depth k.
- Complexity of this would be exponential, so optimise via dynamic progamming.

**Approach**

- DP State:
    - dp[u][e] =  **set** of all possible total weights (< t) to reach node `u` using exactly `e` edges

- Base Case:
    - `dp[u][0] = {0} `
    - The weight to reach `u` using 0 edges is 0.

- Transitions:
    - For each number of edges used so far from `[0, k - 1]`:
        -  For each node `u`:
            - For each outgoing edge `u → v` with weight `wt`:
                -  For each weight `w` in `dp[u][e]` (i.e., reaching u with e edges and weight w):
                    - Compute `new_w = w + wt`
                    - If `new_w < t`, insert `new_w` into `dp[v][e + 1]`

                    - Thus, to reach `v` with `e + 1` edges, we must come from `u` with `e` edges and add the weight of the new edge.

- Result:
    - Iterate over all nodes u and take the maximum weight in `dp[u][k]` (i.e., total weights of paths that end at any node using exactly k edges).

**Complexity**

- Time complexity: $$O(n * k * w * m)$$

- Space complexity: $$O(n * k * w)$$

`m -> no.of edges,     w -> unique weights`
`k -> depth, n -> nodes`

_Explanation source: [original post](https://leetcode.com/problems/maximum-weighted-k-edge-path/solutions/6731226/)_

```python
class Solution3543_MaximumWeightedKEdgePath_Approach1:
    def maxWeight(self, n: int, edges: List[List[int]], k: int, t: int) -> int:
        adj = [[] for _ in range(n)]
        for u, v, wt in edges:
            adj[u].append((v, wt))

        dp = [[set() for _ in range(k + 1)] for _ in range(n)]
        for u in range(n):
            dp[u][0].add(0)

        for e in range(k):
            for u in range(n):
                for v, wt in adj[u]:
                    for w in dp[u][e]:
                        new_w = w + wt
                        if new_w < t:
                            dp[v][e + 1].add(new_w)

        ans = -1
        for u in range(n):
            if dp[u][k]:
                ans = max(ans, max(dp[u][k]))
        return ans
```

### 🐍 Python 2: Python 3 || 5-line Short DP, Bit Manipulation — [`Solution3543_MaximumWeightedKEdgePath_Approach2.py`](./Solution3543_MaximumWeightedKEdgePath_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use bitsets in Python to store the possible values.

**Complexity**

- Time complexity: $$O(E \cdot k \cdot t)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n \cdot k \cdot t)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-weighted-k-edge-path/solutions/6731315/)_

```python
class Solution3543_MaximumWeightedKEdgePath_Approach2:
    def maxWeight(self, n: int, edges: List[List[int]], k: int, t: int) -> int:
        dp, mask = [[0]*n for _ in range(k)] + [[1]*n], (1<<t) - 1
        for i in range(k):
            for u,v,w in edges:
                dp[i][v] |= dp[i-1][u] << w & mask

        return max(map(int.bit_length, dp[k-1])) - 1
```

### 🐍 Python 3: Simple Multi Source BFS | Beats 90% | Easiest Approach | No DP — [`Solution3543_MaximumWeightedKEdgePath_Approach3.py`](./Solution3543_MaximumWeightedKEdgePath_Approach3.py)

#### 📝 Explanation

We do Multi Source BFS from all nodes and we track the number of edges and sum of weights. We store tuples of form (current node, no. of edges till now, sum of edge weights till now).

_Explanation source: [original post](https://leetcode.com/problems/maximum-weighted-k-edge-path/solutions/6731723/)_

```python
class Solution3543_MaximumWeightedKEdgePath_Approach3:
    def maxWeight(self, n: int, edges: List[List[int]], k: int, t: int) -> int:
        d = defaultdict(list)
        for u, v, w in edges:
            d[u].append((v, w))
        q = deque([(i, 0, 0) for i in range(n)])
        ans = -1
        vis = set(q)
        while q:
            cur, l, x = q.popleft()
            if l == k:
                ans = max(ans, x)
                continue
            for v, w in d[cur]:
                new = (v, l + 1, w + x)
                if w + x < t and new not in vis:
                    q.append(new)
                    vis.add(new)
        return ans
```
