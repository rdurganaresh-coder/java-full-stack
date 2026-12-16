[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3547 — Maximum Sum of Edge Values in a Graph (Python)

## 📖 Problem Statement

You are given an **undirected connected** graph of `n` nodes, numbered from `0` to `n - 1`. Each node is connected to **at most** 2 other nodes.

The graph consists of `m` edges, represented by a 2D array `edges`, where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i`.

You have to assign a **unique** value from `1` to `n` to each node. The value of an edge will be the **product** of the values assigned to the two nodes it connects.

Your score is the sum of the values of all edges in the graph.

Return the **maximum** score you can achieve.

**Example 1:**

![](../java/images/lc_3547_maximum_sum_of_edge_values_in_a_graph_img1.png)

**Input:** n = 4, edges = [[0,1],[1,2],[2,3]]

**Output:** 23

**Explanation:**

The diagram above illustrates an optimal assignment of values to nodes. The sum of the values of the edges is: `(1 * 3) + (3 * 4) + (4 * 2) = 23`.

**Example 2:**

![](../java/images/lc_3547_maximum_sum_of_edge_values_in_a_graph_img2.png)

**Input:** n = 6, edges = [[0,3],[4,5],[2,0],[1,3],[2,4],[1,5]]

**Output:** 82

**Explanation:**

The diagram above illustrates an optimal assignment of values to nodes. The sum of the values of the edges is: `(1 * 2) + (2 * 4) + (4 * 6) + (6 * 5) + (5 * 3) + (3 * 1) = 82`.

**Constraints:**

  * `1 <= n <= 5 * 10^4`
  * `m == edges.length`
  * `1 <= m <= n`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * There are no repeated edges.
  * The graph is connected.
  * Each node is connected to at most 2 other nodes.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3547_maximum_sum_of_edge_values_in_a_graph/Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach1_test.py) · [`Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3547_maximum_sum_of_edge_values_in_a_graph/Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2_test.py)

### 🐍 Python 1: Python3 || 1 line, curve-fitting || T/S: 99% / 99% — [`Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach1.py`](./Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach1.py)

#### 📝 Explanation

This is a mathematics problem masquerading as a code problem.

First, note that the graph is a cycle if and only if `len(edges)` is equal to *n* . Also, the difference in answers for the chain and the cycle is exactly 2 for any given *n*.

This problem could be completed with recursion. If we know the solution for *f*(*n*), the solution for *n*, we can use that to determine *f*(*n* + 1). The strategy is to insert the *n* + 1 node between the *n* node and the *n* - 1 node, which implies:

Now, because this recursive function is a quadratic polynomial, we can easily get to the cubic polynomial closed-form function by using four example answers and curve-fitting. Here it is for the chain of length *n* (Add two for the cycle answer.)

___

Here's the code. (I've linearized the cubic function for efficiency.)

[https://leetcode.com/problems/maximum-sum-of-edge-values-in-a-graph/submissions/1635775841/](https://leetcode.com/problems/maximum-sum-of-edge-values-in-a-graph/submissions/1635775841/)

I could be wrong, but I think that time complexity is *O*(1) and space complexity is *O*(1), in which *N* ~ `n`.

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-edge-values-in-a-graph/solutions/6751022/)_

```python
class Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach1:
    def maxScore(self, n: int, edges: List[List[int]]) -> int:

        return (((2*n + 3)*n - 11)*n + 6) // 6 + 2*(n == len(edges))
```

### 🐍 Python 2: Python + Detailed Explanation — [`Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2.py`](./Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2.py)

#### 📝 Explanation

**Intuition**

Because each node has degree at most 2, every connected component of the graph is either:
- A **path** (two endpoints of degree 1, all others degree 2), or
- A **simple cycle** (all nodes degree 2),
- Or an **isolated node** (degree 0).

In a cycle of length _k_, you can “wrap around” and form _k_ edges, so you want to place the largest labels on that cycle to maximize all _k_ products.
In a path of length _k_ (i.e. _k_ nodes, _k–1_ edges), you only get _k–1_ products, so it’s slightly less lucrative than a cycle of the same size.

Thus the optimal strategy is:
1. **Process the largest cycles first**, assigning the highest labels in a “zig-zag” around the cycle so that each adjacent pair (including the wrap-around) multiplies two large numbers.
2. **Then process the remaining components** (paths or smaller cycles) in descending order of size, assigning the next-largest labels in a zig-zag along the path, pairing highest with next-highest along each edge.

**Approach**

1. **Union-Find + Adjacency**
   - Build a Union-Find over the _n_ nodes to group them into components.
   - Also maintain an adjacency list so you can quickly check each node’s degree.

2. **Collect components**
   - For each root in Union-Find, collect the list of its member nodes.
   - Filter out those components that are **cycles of length ≥ 3** (all nodes in the group have degree 2).

3. **Sort cycles by size descending**
   - For each cycle of size _k_:
     - Pull off the current largest available labels in pairs:

     - Sum up `q[i] * q[(i+1) % k]` for _i_ from 0 to _k–1_.
     - Remove that component from the pool.

4. **Process remaining components (paths & isolated nodes)**
   - Sort the leftover groups by their size (number of nodes) descending.
   - For each group of size _k_:
     - Build a similar `deque q` of length _k_ with the largest remaining labels in zig-zag order.
     - Sum products `q[i] * q[i+1]` for _i_ from 0 to _k–2_ (no wrap-around, since it’s a path).

5. **Return the total sum**

**Complexity**

- **Time:**
  - Building Union-Find & adjacency: O(n + m)
  - Scanning components and sorting by size: O(n log n)
  - Assigning labels & summing edges: O(n)
  - Overall: O(n log n + m).

- **Space:**
  - O(n + m) for Union-Find, adjacency, and component lists.

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-edge-values-in-a-graph/solutions/6732468/)_

```python
class UnionFind:
    def __init__(self, n):
        self.par = list(range(n))
        self.rank = [0] * n
        self.size = [1] * n

    def find(self, x):
        if self.par[x] != x:
            self.par[x] = self.find(self.par[x])
        return self.par[x]

    def union(self, a, b):
        ra, rb = self.find(a), self.find(b)
        if ra == rb:
            return False
        if self.rank[ra] > self.rank[rb]:
            self.par[rb] = ra
            self.size[ra] += self.size[rb]
        elif self.rank[ra] < self.rank[rb]:
            self.par[ra] = rb
            self.size[rb] += self.size[ra]
        else:
            self.par[ra] = rb
            self.rank[rb] += 1
            self.size[rb] += self.size[ra]
        return True

    def component_size(self, x):
        return self.size[self.find(x)]

class Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2:
    def maxScore(self, n: int, edges: List[List[int]]) -> int:

        uf = UnionFind(n)
        adj = defaultdict(list)
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)
            uf.union(u, v)

        D = defaultdict(list)
        for i in range(n):
            D[uf.find(i)].append(i)

        cur = n
        res = 0

        cycles = [
            (root, group)
            for root, group in D.items()
            if len(group) >= 3 and all(len(adj[node]) == 2 for node in group)
        ]
        cycles.sort(key=lambda x: len(x[1]), reverse=True)

        for root, group in cycles:
            k = len(group)
            q = deque()
            for _ in range(k // 2):
                q.append(cur)
                cur -= 1
                q.appendleft(cur)
                cur -= 1
            if k % 2:
                q.append(cur)
                cur -= 1
            for i in range(k):
                res += q[i] * q[(i + 1) % k]
            del D[root]

        for group in sorted(D.values(), key=lambda x: len(x), reverse=True):
            k = len(group)
            q = deque()
            for _ in range(k // 2):
                q.append(cur)
                cur -= 1
                q.appendleft(cur)
                cur -= 1
            if k % 2:
                q.append(cur)
                cur -= 1
            for i in range(k - 1):
                res += q[i] * q[i + 1]

        return res
```
