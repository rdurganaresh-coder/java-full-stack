[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1697 — Checking Existence of Edge Length Limited Paths (Python)

## 📖 Problem Statement

An undirected graph of `n` nodes is defined by `edgeList`, where `edgeList[i] = [u_i, v_i, dis_i]` denotes an edge between nodes `u_i` and `v_i` with distance `dis_i`. Note that there may be **multiple** edges between two nodes.

Given an array `queries`, where `queries[j] = [p_j, q_j, limit_j]`, your task is to determine for each `queries[j]` whether there is a path between `p_j` and `q_j`_ such that each edge on the path has a distance **strictly less than** `limit_j` .

Return _a**boolean array** _`answer` _, where_`answer.length == queries.length` _and the_`j^th` _value of_`answer` _is_`true` _if there is a path for_`queries[j]`_is_`true` _, and_`false` _otherwise_.

**Example 1:**

![](../java/images/lc_1697_checking_existence_of_edge_length_limited_paths_img1.png)
    
    
    **Input:** n = 3, edgeList = [[0,1,2],[1,2,4],[2,0,8],[1,0,16]], queries = [[0,1,2],[0,2,5]]
    **Output:** [false,true]
    **Explanation:** The above figure shows the given graph. Note that there are two overlapping edges between 0 and 1 with distances 2 and 16.
    For the first query, between 0 and 1 there is no path where each distance is less than 2, thus we return false for this query.
    For the second query, there is a path (0 -> 1 -> 2) of two edges with distances less than 5, thus we return true for this query.
    

**Example 2:**

![](../java/images/lc_1697_checking_existence_of_edge_length_limited_paths_img2.png)
    
    
    **Input:** n = 5, edgeList = [[0,1,10],[1,2,5],[2,3,9],[3,4,13]], queries = [[0,4,14],[1,4,13]]
    **Output:** [true,false]
    **Explanation:** The above figure shows the given graph.
    

**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= edgeList.length, queries.length <= 10^5`
  * `edgeList[i].length == 3`
  * `queries[j].length == 3`
  * `0 <= u_i, v_i, p_j, q_j <= n - 1`
  * `u_i != v_i`
  * `p_j != q_j`
  * `1 <= dis_i, limit_j <= 10^9`
  * There may be **multiple** edges between two nodes.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths_test.py`](../../../../../../test/python/two_pointers/lc_1697_checking_existence_of_edge_length_limited_paths/Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths_test.py)

### 🐍 Python 1: Edge Length Limited Paths - DSU & Sorting Solution 🔍 — [`Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths.py`](./Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When I first saw this problem, I realized it's asking us to check if two nodes are connected using only edges with weights less than a given limit. This naturally led me to think about using a Disjoint Set Union (DSU) data structure, which is perfect for keeping track of connected components in a graph.
Think of it like forming groups of friends - if A is friends with B, and B is friends with C, then A, B, and C are all in the same friend group. Here, we're doing the same with nodes, but only connecting them if the edge weight is less than our limit.

---

**Approach**

<!-- Describe your approach to solving the problem. -->
Let's break this down into simple steps:

1. Preparation:

    - Create a DSU to track connected components
    - Add index to queries to remember original order
    - Sort both queries and edges by weight/limit (ascending)

2. Main Logic:

    - For each query in sorted order:
    - Add all edges with weight < query limit to DSU
    - Check if query nodes are in same component

The clever part is sorting queries by limit - this means we only need to process each edge once, and we can reuse the same DSU state for multiple queries.

---

**Complexity**

- Time complexity: $$O((E + Q) \log(E + Q))$$ where E is number of edges and Q is number of queries

    - Sorting takes O(E logE) and O(Q logQ)
    - DSU operations are nearly constant time

- Space complexity: $$O(N + Q)$$

    - N for DSU parent array
    - Q for storing query indices

_Explanation source: [original post](https://leetcode.com/problems/checking-existence-of-edge-length-limited-paths/solutions/6252361/)_

```python
class DSU:
    def __init__(self, n):
        self.parent = list(range(n))
        self.size = [1] * n

    def find(self, x):
        if self.parent[x] != x:
            self.parent[x] = self.find(self.parent[x])
        return self.parent[x]

    def union(self, a, b):
        pa, pb = self.find(a), self.find(b)
        if pa == pb: return

        if self.size[pa] >= self.size[pb]:
            self.parent[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.parent[pa] = pb
            self.size[pb] += self.size[pa]

class Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths:
    def distanceLimitedPathsExist(self, n: int, edgeList: List[List[int]], queries: List[List[int]]) -> List[bool]:
        # Add index to queries to remember original order
        for i in range(len(queries)):
            queries[i].append(i)

        # Sort edges and queries by weight/limit
        edgeList.sort(key=lambda x: x[2])
        queries.sort(key=lambda x: x[2])

        dsu = DSU(n)
        ans = [False] * len(queries)
        j = 0  # pointer for edgeList

        # Process each query
        for p, q, limit, original_index in queries:
            # Add all edges with weight < limit
            while j < len(edgeList) and edgeList[j][2] < limit:
                dsu.union(edgeList[j][0], edgeList[j][1])
                j += 1

            # Check if nodes are connected
            ans[original_index] = dsu.find(p) == dsu.find(q)

        return ans
```
