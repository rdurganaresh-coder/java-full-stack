[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #685 — Redundant Connection II (Python)

## 📖 Problem Statement

In this problem, a rooted tree is a **directed** graph such that, there is exactly one node (the root) for which all other nodes are descendants of this node, plus every node has exactly one parent, except for the root node which has no parents.

The given input is a directed graph that started as a rooted tree with `n` nodes (with distinct values from `1` to `n`), with one additional directed edge added. The added edge has two different vertices chosen from `1` to `n`, and was not an edge that already existed.

The resulting graph is given as a 2D-array of `edges`. Each element of `edges` is a pair `[u_i, v_i]` that represents a **directed** edge connecting nodes `u_i` and `v_i`, where `u_i` is a parent of child `v_i`.

Return _an edge that can be removed so that the resulting graph is a rooted tree of_ `n` _nodes_. If there are multiple answers, return the answer that occurs last in the given 2D-array.

**Example 1:**

![](../java/images/lc_0685_redundant_connection_ii_img1.jpg)
    
    
    **Input:** edges = [[1,2],[1,3],[2,3]]
    **Output:** [2,3]
    

**Example 2:**

![](../java/images/lc_0685_redundant_connection_ii_img2.jpg)
    
    
    **Input:** edges = [[1,2],[2,3],[3,4],[4,1],[1,5]]
    **Output:** [4,1]
    

**Constraints:**

  * `n == edges.length`
  * `3 <= n <= 1000`
  * `edges[i].length == 2`
  * `1 <= u_i, v_i <= n`
  * `u_i != v_i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0685_RedundantConnectionIi_test.py`](../../../../../../test/python/arrays/lc_0685_redundant_connection_ii/Solution0685_RedundantConnectionIi_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0685_RedundantConnectionIi.py`](./Solution0685_RedundantConnectionIi.py)

```python
class Solution0685_RedundantConnectionIi(object):
    def findRedundantDirectedConnection(self, edges):
        N = len(edges)
        parent = {}
        candidates = []
        for u, v in edges:
            if v in parent:
                candidates.append((parent[v], v))
                candidates.append((u, v))
            else:
                parent[v] = u

        def orbit(node):
            seen = set()
            while node in parent and node not in seen:
                seen.add(node)
                node = parent[node]
            return node, seen

        root = orbit(1)[0]

        if not candidates:
            cycle = orbit(root)[1]
            for u, v in edges:
                if u in cycle and v in cycle:
                    ans = u, v
            return ans

        children = collections.defaultdict(list)
        for v in parent:
            children[parent[v]].append(v)

        seen = [True] + [False] * N
        stack = [root]
        while stack:
            node = stack.pop()
            if not seen[node]:
                seen[node] = True
                stack.extend(children[node])

        return candidates[all(seen)]
```
