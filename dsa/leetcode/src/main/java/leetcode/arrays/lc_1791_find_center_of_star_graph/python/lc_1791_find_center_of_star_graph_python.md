[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1791 — Find Center of Star Graph (Python)

## 📖 Problem Statement

There is an undirected **star** graph consisting of `n` nodes labeled from `1` to `n`. A star graph is a graph where there is one **center** node and **exactly** `n - 1` edges that connect the center node with every other node.

You are given a 2D integer array `edges` where each `edges[i] = [u_i, v_i]` indicates that there is an edge between the nodes `u_i` and `v_i`. Return the center of the given star graph.

**Example 1:**

![](../java/images/lc_1791_find_center_of_star_graph_img1.png)
    
    
    **Input:** edges = [[1,2],[2,3],[4,2]]
    **Output:** 2
    **Explanation:** As shown in the figure above, node 2 is connected to every other node, so 2 is the center.
    

**Example 2:**
    
    
    **Input:** edges = [[1,2],[5,1],[1,3],[1,4]]
    **Output:** 1
    

**Constraints:**

  * `3 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `1 <= u_i, v_i <= n`
  * `u_i != v_i`
  * The given `edges` represent a valid star graph.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1791_FindCenterOfStarGraph_Approach1_test.py`](../../../../../../test/python/arrays/lc_1791_find_center_of_star_graph/Solution1791_FindCenterOfStarGraph_Approach1_test.py) · [`Solution1791_FindCenterOfStarGraph_Approach2_test.py`](../../../../../../test/python/arrays/lc_1791_find_center_of_star_graph/Solution1791_FindCenterOfStarGraph_Approach2_test.py) · [`Solution1791_FindCenterOfStarGraph_Approach3_test.py`](../../../../../../test/python/arrays/lc_1791_find_center_of_star_graph/Solution1791_FindCenterOfStarGraph_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1791_FindCenterOfStarGraph_Approach1.py`](./Solution1791_FindCenterOfStarGraph_Approach1.py)

```python
class Solution1791_FindCenterOfStarGraph_Approach1:
    def findCenter(self, edges: List[List[int]]) -> int:
        degree = {}

        for edge in edges:
            degree[edge[0]] = degree.get(edge[0], 0) + 1
            degree[edge[1]] = degree.get(edge[1], 0) + 1

        for node, count in degree.items():
            if count == len(edges):
                return node

        return -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1791_FindCenterOfStarGraph_Approach2.py`](./Solution1791_FindCenterOfStarGraph_Approach2.py)

```python
class Solution1791_FindCenterOfStarGraph_Approach2:
    def findCenter(self, edges: List[List[int]]) -> int:
        first_edge, second_edge = edges[0], edges[1]

        return first_edge[0] if first_edge[0] in second_edge else first_edge[1]
```

### 🐍 Python 3: Simple & Clean ✨ | Beats 100% 🚀 | Optimized ⚙️ | Easy Explanation 📘 | Beginner-Friendly 👶✅ — [`Solution1791_FindCenterOfStarGraph_Approach3.py`](./Solution1791_FindCenterOfStarGraph_Approach3.py)

#### 📝 Explanation

**Intuition**

This problem asks us to find the center node in a star graph. In a star graph, there's exactly one central node connected to all other nodes. Since the center appears in every edge, we can find it by looking at just the first two edges - the center must be the common node between these edges.

**Approach**

We'll use a simple edge intersection strategy:
1. **Extract first two edges**: Get the nodes from edges[0] and edges[1]
2. **Node comparison**: Compare nodes from the first edge with nodes from the second edge
3. **Common node detection**: The center node must appear in both edges
4. **Direct return**: Return the node that appears in both edges

This approach works because in a star graph, the center node is the only node that appears in multiple edges, and it appears in every single edge.

**Complexity**

- Time complexity: $$O(1)$$
  We only examine the first two edges and perform constant-time comparisons.

- Space complexity: $$O(1)$$
  We only use constant extra space for storing the node values.

**Code (My first approach)**

**Code (Efficient & Optimized)**

_Explanation source: [original post](https://leetcode.com/problems/find-center-of-star-graph/solutions/7216142/)_

```python
class Solution1791_FindCenterOfStarGraph_Approach3(object):
    def findCenter(self, edges):
        degree = {}
        for i in edges:
            for j in i:
                if j not in degree:
                    degree[j] = 1
                else:
                    degree[j] += 1
        return  max(degree, key=degree.get)
```
