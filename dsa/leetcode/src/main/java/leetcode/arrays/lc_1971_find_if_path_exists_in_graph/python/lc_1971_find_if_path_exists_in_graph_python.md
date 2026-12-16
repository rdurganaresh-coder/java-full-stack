[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1971 — Find if Path Exists in Graph (Python)

## 📖 Problem Statement

There is a **bi-directional** graph with `n` vertices, where each vertex is labeled from `0` to `n - 1` (**inclusive**). The edges in the graph are represented as a 2D integer array `edges`, where each `edges[i] = [u_i, v_i]` denotes a bi-directional edge between vertex `u_i` and vertex `v_i`. Every vertex pair is connected by **at most one** edge, and no vertex has an edge to itself.

You want to determine if there is a **valid path** that exists from vertex `source` to vertex `destination`.

Given `edges` and the integers `n`, `source`, and `destination`, return `true` _if there is a**valid path** from _`source` _to_`destination` _, or_`false` _otherwise_ _._

**Example 1:**

![](../java/images/lc_1971_find_if_path_exists_in_graph_img1.png)
    
    
    **Input:** n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
    **Output:** true
    **Explanation:** There are two paths from vertex 0 to vertex 2:
    - 0 → 1 → 2
    - 0 → 2
    

**Example 2:**

![](../java/images/lc_1971_find_if_path_exists_in_graph_img2.png)
    
    
    **Input:** n = 6, edges = [[0,1],[0,2],[3,5],[5,4],[4,3]], source = 0, destination = 5
    **Output:** false
    **Explanation:** There is no path from vertex 0 to vertex 5.
    

**Constraints:**

  * `1 <= n <= 2 * 10^5`
  * `0 <= edges.length <= 2 * 10^5`
  * `edges[i].length == 2`
  * `0 <= u_i, v_i <= n - 1`
  * `u_i != v_i`
  * `0 <= source, destination <= n - 1`
  * There are no duplicate edges.
  * There are no self edges.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1971_FindIfPathExistsInGraph_test.py`](../../../../../../test/python/arrays/lc_1971_find_if_path_exists_in_graph/Solution1971_FindIfPathExistsInGraph_test.py)

### 🐍 Python 1: ✅ Four Simple Lines of Code — [`Solution1971_FindIfPathExistsInGraph.py`](./Solution1971_FindIfPathExistsInGraph.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training)

_Explanation source: [original post](https://leetcode.com/problems/find-if-path-exists-in-graph/solutions/5055154/)_

```python
class Solution1971_FindIfPathExistsInGraph:
    def validPath(self, n: int, e: List[List[int]], s: int, d: int) -> bool:
        p = [*range(n)]                          # initialize node-parent mapping
        f = lambda v:v if p[v] == v else f(p[v]) # find parent
        for u,v in e: p[f(u)] = f(v)             # make union
        return f(d) == f(s)                      # check for a common parent
```
