[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #1489 — Find Critical and Pseudo-Critical Edges in Minimum Spanning Tree (Python)

## 📖 Problem Statement

Given a weighted undirected connected graph with `n` vertices numbered from `0` to `n - 1`, and an array `edges` where `edges[i] = [a_i, b_i, weight_i]` represents a bidirectional and weighted edge between nodes `a_i` and `b_i`. A minimum spanning tree (MST) is a subset of the graph's edges that connects all vertices without cycles and with the minimum possible total edge weight.

Find _all the critical and pseudo-critical edges in the given graph's minimum spanning tree (MST)_. An MST edge whose deletion from the graph would cause the MST weight to increase is called a  _critical edge_. On the other hand, a pseudo-critical edge is that which can appear in some MSTs but not all.

Note that you can return the indices of the edges in any order.

**Example 1:**

![](../java/images/lc_1489_find_critical_and_pseudo_critical_edges_in_minimum_spanning_tr_img1.png)
    
    
    **Input:** n = 5, edges = [[0,1,1],[1,2,1],[2,3,2],[0,3,2],[0,4,3],[3,4,3],[1,4,6]]
    **Output:** [[0,1],[2,3,4,5]]
    **Explanation:** The figure above describes the graph.
    The following figure shows all the possible MSTs:
    ![](../java/images/lc_1489_find_critical_and_pseudo_critical_edges_in_minimum_spanning_tr_img2.png)
    Notice that the two edges 0 and 1 appear in all MSTs, therefore they are critical edges, so we return them in the first list of the output.
    The edges 2, 3, 4, and 5 are only part of some MSTs, therefore they are considered pseudo-critical edges. We add them to the second list of the output.
    

**Example 2:**

![](../java/images/lc_1489_find_critical_and_pseudo_critical_edges_in_minimum_spanning_tr_img3.png)
    
    
    **Input:** n = 4, edges = [[0,1,1],[1,2,1],[2,3,1],[0,3,1]]
    **Output:** [[],[0,1,2,3]]
    **Explanation:** We can observe that since all 4 edges have equal weight, choosing any 3 edges from the given 4 will yield an MST. Therefore all 4 edges are pseudo-critical.
    

**Constraints:**

  * `2 <= n <= 100`
  * `1 <= edges.length <= min(200, n * (n - 1) / 2)`
  * `edges[i].length == 3`
  * `0 <= a_i < b_i < n`
  * `1 <= weight_i <= 1000`
  * All pairs `(a_i, b_i)` are **distinct**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree_test.py`](../../../../../../test/python/graphs/lc_1489_find_critical_and_pseudo_critical_edges_in_minimum_spanning_tr/Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree.py`](./Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree.py)

```python
class UnionFind:
    def __init__(self, n):
        self.par = [i for i in range(n)]
        self.rank = [1] * n

    def find(self, v1):
        while v1 != self.par[v1]:
            self.par[v1] = self.par[self.par[v1]]
            v1 = self.par[v1]
        return v1

    def union(self, v1, v2):
        p1, p2 = self.find(v1), self.find(v2)
        if p1 == p2:
            return False
        if self.rank[p1] > self.rank[p2]:
            self.par[p2] = p1
            self.rank[p1] += self.rank[p2]
        else:
            self.par[p1] = p2
            self.rank[p2] += self.rank[p1]
        return True

class Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree:
    def findCriticalAndPseudoCriticalEdges(self, n: int, edges: List[List[int]]) -> List[List[int]]:
        # Time: O(E^2) - UF operations are assumed to be approx O(1)
        for i, e in enumerate(edges):
            e.append(i) # [v1, v2, weight, original_index]

        edges.sort(key=lambda e: e[2])

        mst_weight = 0
        uf = UnionFind(n)
        for v1, v2, w, i in edges:
            if uf.union(v1, v2):
                mst_weight += w

        critical, pseudo = [], []
        for n1, n2, e_weight, i in edges:
            # Try without curr edge
            weight = 0
            uf = UnionFind(n)
            for v1, v2, w, j in edges:
                if i != j and uf.union(v1, v2):
                    weight += w
            if max(uf.rank) != n or weight > mst_weight:
                critical.append(i)
                continue
            
            # Try with curr edge
            uf = UnionFind(n)
            uf.union(n1, n2)
            weight = e_weight
            for v1, v2, w, j in edges:
                if uf.union(v1, v2):
                    weight += w
            if weight == mst_weight:
                pseudo.append(i)
        return [critical, pseudo]
```
