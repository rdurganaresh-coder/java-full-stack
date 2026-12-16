[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #323 — Number of Connected Components in an Undirected Graph (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution0323_NumberOfConnectedComponentsInAnUndirectedGraph_test.py`](../../../../../../test/python/arrays/lc_0323_number_of_connected_components_in_an_undirected_graph/Solution0323_NumberOfConnectedComponentsInAnUndirectedGraph_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0323_NumberOfConnectedComponentsInAnUndirectedGraph.py`](./Solution0323_NumberOfConnectedComponentsInAnUndirectedGraph.py)

```python
class UnionFind:
    def __init__(self):
        self.f = {}

    def findParent(self, x):
        y = self.f.get(x, x)
        if x != y:
            y = self.f[x] = self.findParent(y)
        return y

    def union(self, x, y):
        self.f[self.findParent(x)] = self.findParent(y)


class Solution0323_NumberOfConnectedComponentsInAnUndirectedGraph:
    def countComponents(self, n: int, edges: List[List[int]]) -> int:
        dsu = UnionFind()
        for a, b in edges:
            dsu.union(a, b)
        return len(set(dsu.findParent(x) for x in range(n)))
```
