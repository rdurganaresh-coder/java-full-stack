[← Back to Trees & Tries](../../README.md)

# 🧩 #3367 — Maximize Sum of Weights after Edge Removals (Python)

## 📖 Problem Statement

There exists an **undirected** tree with `n` nodes numbered `0` to `n - 1`. You are given a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, w_i]` indicates that there is an edge between nodes `u_i` and `v_i` with weight `w_i` in the tree.

Your task is to remove _zero or more_ edges such that:

  * Each node has an edge with **at most** `k` other nodes, where `k` is given.
  * The sum of the weights of the remaining edges is **maximized**.



Return the **maximum** possible sum of weights for the remaining edges after making the necessary removals.

**Example 1:**

**Input:** edges = [[0,1,4],[0,2,2],[2,3,12],[2,4,6]], k = 2

**Output:** 22

**Explanation:**

![](../java/images/lc_3367_maximize_sum_of_weights_after_edge_removals_img1.png)

  * Node 2 has edges with 3 other nodes. We remove the edge `[0, 2, 2]`, ensuring that no node has edges with more than `k = 2` nodes.
  * The sum of weights is 22, and we can't achieve a greater sum. Thus, the answer is 22.



**Example 2:**

**Input:** edges = [[0,1,5],[1,2,10],[0,3,15],[3,4,20],[3,5,5],[0,6,10]], k = 3

**Output:** 65

**Explanation:**

  * Since no node has edges connecting it to more than `k = 3` nodes, we don't remove any edges.
  * The sum of weights is 65. Thus, the answer is 65.



**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= k <= n - 1`
  * `edges.length == n - 1`
  * `edges[i].length == 3`
  * `0 <= edges[i][0] <= n - 1`
  * `0 <= edges[i][1] <= n - 1`
  * `1 <= edges[i][2] <= 10^6`
  * The input is generated such that `edges` form a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach1_test.py`](../../../../../../test/python/trees/lc_3367_maximize_sum_of_weights_after_edge_removals/Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach1_test.py) · [`Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2_test.py`](../../../../../../test/python/trees/lc_3367_maximize_sum_of_weights_after_edge_removals/Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2_test.py) · [`Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach3_test.py`](../../../../../../test/python/trees/lc_3367_maximize_sum_of_weights_after_edge_removals/Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach3_test.py)

### 🐍 Python 1: Python3 / Cpp - Bottom-up Iterative "Greedy" Solution - O(n) - Beats 100% — [`Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach1.py`](./Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem can be modeled as a Tree DP. For any node $u$, we need to select a set of edges connecting to its children such that the number of selected edges is at most $k$ (or $k-1$ if $u$ connects to its parent).

However, traditional DFS recursion in Python can hit recursion depth limits and carries stack overhead. My approach is to implement a **bottom-up iterative topological sort** using a space-efficient XOR graph representation.

The core decision logic relies on **marginal gain**: we greedily secure the best valid sum from the subtrees, and then calculate the "net benefit" of connecting to the parent, passing this **option** up the tree.

**Approach**

**1\. XOR-Based Graph & Iterative Traversal**

Instead of a heavy adjacency list, I use two arrays, `pa` (parent/partner) and `ew` (edge weight), alongside `deg` (degree).

  * `pa[u]` stores the XOR sum of indices of all neighbors of $u$.
  * When `deg[u] == 1` (leaf node), `pa[u]` effectively reveals the unique parent `p` (since `p ^ 0 = p`).
  * We iterate through nodes. When we process a leaf $u$, we update `p` by XORing out $u$ (`pa[p] ^= u`), effectively "removing" the edge. If `p` becomes a leaf, we continue processing `p` immediately.

**2\. The Sentinel: `deg[0] = 2`**

A critical trick is initializing the root's degree (`deg[0]`) to **2** (or `real_degree + 1`). This acts as a virtual link to a non-existent "super-root." It prevents the root from being treated as a leaf until all its children are fully processed, ensuring the topological sort converges correctly at node 0.

**3\. The Greedy Choice & "Passing the Option"**

For each node, we maintain a min-heap `hs` of the gains provided by its children. We accumulate the sum of the top $k$ children.
When transitioning from child $u$ to parent $p$ with edge weight $w$:

  * If we haven't used our full capacity ($count < k$), the gain of connecting to $p$ is simply $w$.
  * If we are full ($count == k$), connecting to $p$ requires dropping the **weakest** child (the top of our min-heap). The gain becomes $w - \min(children)$.
  * **Metaphor:** We lock in the best local sum at node $u$. Then, we package the *potential* extra value of the parent edge (minus the cost of making space for it) and hand this **option** to the parent. The parent then decides if this option is good enough to make it into *its* top $k$.

**Complexity**

  - **Time complexity:** $$O(N \log k)$$
    We visit every edge once. At each node, we perform heap operations bounded by size $k$.
    *Note: Theoretically, since we only need the top $k$ elements, we could achieve $$O(N)$$ using a selection algorithm (like `std::nth_element` in C++) instead of a heap.*

  - **Space complexity:** $$O(N)$$
    We use flat arrays for the graph and heaps for storing active child weights.

_Explanation source: [original post](https://leetcode.com/problems/maximize-sum-of-weights-after-edge-removals/solutions/7414851/)_

```python
class Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach1:
    def maximizeSumOfWeights(self, es: List[List[int]], k: int) -> int:
        n = len(es) + 1
        pa = [0] * n  # XOR sum of neighbor indices
        ew = [0] * n  # XOR sum of edge weights
        deg = [0] * n
        deg[0] = 2    # Sentinel: prevents root from being processed until it's the last node

        for a, b, w in es:
            pa[a] ^= b; pa[b] ^= a
            ew[a] ^= w; ew[b] ^= w
            deg[a] += 1; deg[b] += 1

        ans = 0
        hs = [[] for _ in range(n)]  # Min-heap to store top k gains from children

        for i in range(n):
            # Iterative topological sort (peeling leaves)
            while deg[i] == 1:
                deg[i] = 0
                p = pa[i]; v = ew[i]

                # Remove i from p's neighbors (update XOR sums)
                pa[p] ^= i; ew[p] ^= v
                deg[p] -= 1

                hi = hs[i]; hp = hs[p]
                ans += sum(hi) # Secure the sum of the best children found so far

                # If full, to take parent edge 'v', we must drop the smallest child
                if len(hi) == k: v -= hi[0] 

                # Pass the marginal gain (option) to parent only if positive
                if v > 0: (heappush if len(hp) < k else heappushpop)(hp, v)

                i = p # Continue processing up the tree without recursion

        return ans + sum(hs[0])
```

### 🐍 Python 2: Dynamic Programming — [`Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2.py`](./Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2.py)

```python
class Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2:
    def maximizeSumOfWeights(self, edges: List[List[int]], k: int) -> int:
        graph = defaultdict(list)

        for a,b,w in edges:
            graph[a].append([b, w])
            graph[b].append([a, w])

        @cache
        def dfs(root, parent, picked):
            allowed = (k-1) if picked else k
            gains = []
            total = 0

            for child, weight in graph[root]:
                if child == parent:
                    continue
                t1 = weight + dfs(child, root, True)
                t2 = dfs(child, root, False)

                total += t2

                if t1 > t2:
                    gains.append(t1-t2)

            gains.sort(reverse=True)

            return total + sum(gains[:allowed])

        return dfs(0, -1, False)
```

### 🐍 Python 3: lol tree dp + dfs — [`Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach3.py`](./Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach3.py)

#### 📝 Explanation

**Intuition**

Super annoying lol. Here's the simple intuition.

The problem can be phrased as "how many edges should be picked from the current node to give the optimal value."

Basically, at a particular vertex $u$ you have two choices: either keep the current node as part of the overall answer/tree or not. This leaves either $K$ or $K-1$ slots open, aka you always have $K$ or $K-1$ edges to choose from. This is kinda subset/knapsack dp.

The actual recurrence is like this Let $u$ be a node then $dp(u) = (S_v~connected, S_v~disconnected) = (b+\sum_{i=1}^{k-1} gains[i], b+\sum_{i=1}^{k} gains[i])$ where $gains[i] = w_{uv} + S_v ~connected - S_v ~disconnected$ and $b = \sum_{v \in child(u)} S_v ~disconnected$.

_Explanation source: [original post](https://leetcode.com/problems/maximize-sum-of-weights-after-edge-removals/solutions/7215131/)_

```python
class Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach3:
    def maximizeSumOfWeights(self, edges: List[List[int]], k: int) -> int:
        graph = defaultdict(list)
        N = len(edges)
        for u,v,w in edges:
            graph[u].append((w,v))
            graph[v].append((w,u))

        @functools.cache
        def dfsHelper(node, parent) -> Tuple[int, int]:
            base_sum = 0
            offers = []
            for (w, nbr) in graph[node]:
                if nbr == parent: continue
                conn_sum, disconn_sum = dfsHelper(nbr, node)
                base_sum += disconn_sum
                gain = (w + conn_sum) - disconn_sum
                if gain > 0: offers.append(gain)
            offers.sort(reverse=True)
            sum_with_parent = base_sum + sum(offers[:k-1])
            sum_without_parent = base_sum + sum(offers[:k])
            return sum_with_parent, sum_without_parent

        _, result = dfsHelper(0, -1)
        return result
```
