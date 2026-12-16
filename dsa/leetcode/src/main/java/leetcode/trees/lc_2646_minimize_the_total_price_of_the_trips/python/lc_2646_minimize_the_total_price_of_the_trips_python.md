[← Back to Trees & Tries](../../README.md)

# 🧩 #2646 — Minimize the Total Price of the Trips (Python)

## 📖 Problem Statement

There exists an undirected and unrooted tree with `n` nodes indexed from `0` to `n - 1`. You are given the integer `n` and a 2D integer array `edges` of length `n - 1`, where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

Each node has an associated price. You are given an integer array `price`, where `price[i]` is the price of the `i^th` node.

The **price sum** of a given path is the sum of the prices of all nodes lying on that path.

Additionally, you are given a 2D integer array `trips`, where `trips[i] = [start_i, end_i]` indicates that you start the `i^th` trip from the node `start_i` and travel to the node `end_i` by any path you like.

Before performing your first trip, you can choose some **non-adjacent** nodes and halve the prices.

Return _the minimum total price sum to perform all the given trips_.

**Example 1:**

![](../java/images/lc_2646_minimize_the_total_price_of_the_trips_img1.png)
    
    
    **Input:** n = 4, edges = [[0,1],[1,2],[1,3]], price = [2,2,10,6], trips = [[0,3],[2,1],[2,3]]
    **Output:** 23
    **Explanation:** The diagram above denotes the tree after rooting it at node 2. The first part shows the initial tree and the second part shows the tree after choosing nodes 0, 2, and 3, and making their price half.
    For the 1^st trip, we choose path [0,1,3]. The price sum of that path is 1 + 2 + 3 = 6.
    For the 2^nd trip, we choose path [2,1]. The price sum of that path is 2 + 5 = 7.
    For the 3^rd trip, we choose path [2,1,3]. The price sum of that path is 5 + 2 + 3 = 10.
    The total price sum of all trips is 6 + 7 + 10 = 23.
    It can be proven, that 23 is the minimum answer that we can achieve.
    

**Example 2:**

![](../java/images/lc_2646_minimize_the_total_price_of_the_trips_img2.png)
    
    
    **Input:** n = 2, edges = [[0,1]], price = [2,2], trips = [[0,0]]
    **Output:** 1
    **Explanation:** The diagram above denotes the tree after rooting it at node 0. The first part shows the initial tree and the second part shows the tree after choosing node 0, and making its price half.
    For the 1^st trip, we choose path [0]. The price sum of that path is 1.
    The total price sum of all trips is 1. It can be proven, that 1 is the minimum answer that we can achieve.
    

**Constraints:**

  * `1 <= n <= 50`
  * `edges.length == n - 1`
  * `0 <= a_i, b_i <= n - 1`
  * `edges` represents a valid tree.
  * `price.length == n`
  * `price[i]` is an even integer.
  * `1 <= price[i] <= 1000`
  * `1 <= trips.length <= 100`
  * `0 <= start_i, end_i <= n - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2646_MinimizeTheTotalPriceOfTheTrips_test.py`](../../../../../../test/python/trees/lc_2646_minimize_the_total_price_of_the_trips/Solution2646_MinimizeTheTotalPriceOfTheTrips_test.py)

### 🐍 Python 1: Python | Parallel Trip Path Resolution via LCA Prefix Divergence & Reverse-BFS Tree DP — [`Solution2646_MinimizeTheTotalPriceOfTheTrips.py`](./Solution2646_MinimizeTheTotalPriceOfTheTrips.py)

#### 📝 Explanation

**Intuition**

We can decouple this problem into two clean, independent stages

1. **Path Demand Aggregation (Lock-Free Parallel BFS)**: Compute how many times each node $i$ is traversed across all `trips`. Because the tree is read-only once built, each trip $(u, v)$ can be resolved independently using root-to-target prefix divergence—finding the ordered paths from root `0` to $u$ and $v$, stripping their shared Lowest Common Ancestor (LCA) prefix, and splicing the remaining ascent and descent segments.
2. **Non-Adjacent Cost Optimization (Bottom-Up Tree DP)**: Once every node $i$ has a total traversal weight $w_i = \text{price}[i] \cdot \text{demand}[i]$, choosing a non-adjacent subset of nodes to halve reduces directly to Maximum Weight Independent Set on a tree (House Robber III), evaluated iteratively from leaves to root via reverse BFS order.

**Mathematical Formulation**

**Phase 1: Trip Path Reconstruction via Prefix Divergence**

Root the tree at node `0`. For each trip $(u, v)$, let $\text{path}_u$ and $\text{path}_v$ be the unique ordered node paths from `0` to $u$ and $v$. Let $k$ be the first index where the two trajectories diverge:

$$
\begin{aligned}
k = \min \{ i \ge 0 \mid \text{path}_u[i] \neq \text{path}_v[i] \}
\end{aligned}
$$

(with $k = \min(\vert{}\text{path}_u\vert{}, \vert{}\text{path}_v\vert{})$ if one node is an ancestor of the other).

The node at index $k - 1$ is $\text{LCA}(u, v)$. The exact simple path between $u$ and $v$ is the concatenation of the reversed ascent from $u$ up to the LCA (exclusive) and the descent from the LCA down to $v$ (inclusive):

$$
\begin{aligned}
\text{nodes}(u, v) = \text{reverse}(\text{path}_u[k:]) + \text{path}_v[k - 1:]
\end{aligned}
$$

Accumulating visits over all trips gives each node's traversal frequency $\text{demand}[i] = \sum_{(u, v) \in \text{trips}} \mathbb{I}[i \in \text{nodes}(u, v)]$.

**Phase 2: Iterative Bottom-Up Tree DP**

Define each node's full and halved weighted costs as $c_{\text{full}}(i) = \text{price}[i] \cdot \text{demand}[i]$ and $c_{\text{half}}(i) = \frac{\text{price}[i]}{2} \cdot \text{demand}[i]$ (exact integer division since every price[i] is even).For any subtree rooted at node $u$, let $\text{dp}_{\text{full}}[u]$ and $\text{dp}_{\text{half}}[u]$ denote the minimum total subtree cost when node $u$ pays full price or half price, respectively. Processing nodes in reverse BFS order (leaves to root) yields the transitions:

**Complexity**

- **Time complexity**: $\mathcal{O}(T \cdot n + n)$, where $n$ is the number of nodes ($n \le 50$) and $T$ is the number of trips ($T \le 100$). Each trip resolves two $\mathcal{O}(n)$ BFS traversals over the immutable adjacency list, and the iterative post-order DP visits each node and edge once in $\mathcal{O}(n)$ time.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- **Space complexity**: $\mathcal{O}(n)$ for the adjacency representation, BFS parent pointers, and DP state arrays.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-total-price-of-the-trips/solutions/8636004/)_

```python
from collections import deque
from concurrent.futures import ThreadPoolExecutor
from typing import List, Dict, Tuple

class Solution2646_MinimizeTheTotalPriceOfTheTrips:
    def minimumTotalPrice(self, n: int, edges: List[List[int]], price: List[int], trips: List[List[int]]) -> int:
        # Build undirected adjacency list
        adj: Dict[int, List[int]] = {}
        for i in range(n):
            adj[i] = []
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)

        def find_root_path(target: int) -> List[int]:
            """Iterative BFS from root 0 returning the ordered node path [0, ..., target]."""
            if target == 0:
                return [0]

            parent: Dict[int, int] = {0: -1}
            queue = deque([0])

            while queue:
                curr = queue.popleft()
                if curr == target:
                    break
                for nxt in adj[curr]:
                    if nxt not in parent:
                        parent[nxt] = curr
                        queue.append(nxt)

            path: List[int] = []
            node = target
            while node != -1:
                path.append(node)
                node = parent[node]
            path.reverse()
            return path

        def resolve_trip_nodes(trip: List[int]) -> List[int]:
            """Combine root-to-u and root-to-v paths via LCA prefix divergence."""
            u, v = trip
            path_u = find_root_path(u)
            path_v = find_root_path(v)

            k = 0
            limit = min(len(path_u), len(path_v))
            while k < limit and path_u[k] == path_v[k]:
                k += 1

            # Ascend from u to LCA (exclusive), include LCA at index k - 1, then descend to v
            ascent = path_u[k:][::-1]
            lca_and_descent = path_v[k - 1 :]
            return ascent + lca_and_descent

        # Phase 1: Parallel trip path resolution over the read-only tree
        demand = [0] * n
        with ThreadPoolExecutor() as executor:
            for trip_nodes in executor.map(resolve_trip_nodes, trips):
                for node in trip_nodes:
                    demand[node] += 1

        # Phase 2: Iterative post-order Tree DP (House Robber on a tree)
        # Build parent pointers and BFS order rooted at 0 so we can process leaves upward
        tree_parent = [-1] * n
        bfs_order: List[int] = []
        queue = deque([0])
        visited = {0}

        while queue:
            curr = queue.popleft()
            bfs_order.append(curr)
            for nxt in adj[curr]:
                if nxt not in visited:
                    visited.add(nxt)
                    tree_parent[nxt] = curr
                    queue.append(nxt)

        # dp_full[u]: min subtree cost if node u pays full price
        # dp_half[u]: min subtree cost if node u pays half price
        dp_full = [price[i] * demand[i] for i in range(n)]
        dp_half = [(price[i] // 2) * demand[i] for i in range(n)]

        for u in reversed(bfs_order):
            p = tree_parent[u]
            if p != -1:
                # If parent p pays full price, child u can choose either full or half
                dp_full[p] += min(dp_full[u], dp_half[u])
                # If parent p pays half price, child u must pay full price
                dp_half[p] += dp_full[u]

        return min(dp_full[0], dp_half[0])
```
