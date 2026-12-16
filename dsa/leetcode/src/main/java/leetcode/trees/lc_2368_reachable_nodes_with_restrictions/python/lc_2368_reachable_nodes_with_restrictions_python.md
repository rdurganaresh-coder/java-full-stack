[← Back to Trees & Tries](../../README.md)

# 🧩 #2368 — Reachable Nodes With Restrictions (Python)

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from `0` to `n - 1` and `n - 1` edges.

You are given a 2D integer array `edges` of length `n - 1` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree. You are also given an integer array `restricted` which represents **restricted** nodes.

Return _the**maximum** number of nodes you can reach from node _`0` _without visiting a restricted node._

Note that node `0` will **not** be a restricted node.

**Example 1:**

![](../java/images/lc_2368_reachable_nodes_with_restrictions_img1.png)
    
    
    **Input:** n = 7, edges = [[0,1],[1,2],[3,1],[4,0],[0,5],[5,6]], restricted = [4,5]
    **Output:** 4
    **Explanation:** The diagram above shows the tree.
    We have that [0,1,2,3] are the only nodes that can be reached from node 0 without visiting a restricted node.
    

**Example 2:**

![](../java/images/lc_2368_reachable_nodes_with_restrictions_img2.png)
    
    
    **Input:** n = 7, edges = [[0,1],[0,2],[0,5],[0,4],[3,2],[6,5]], restricted = [4,2,1]
    **Output:** 3
    **Explanation:** The diagram above shows the tree.
    We have that [0,5,6] are the only nodes that can be reached from node 0 without visiting a restricted node.
    

**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * `edges` represents a valid tree.
  * `1 <= restricted.length < n`
  * `1 <= restricted[i] < n`
  * All the values of `restricted` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2368_ReachableNodesWithRestrictions_test.py`](../../../../../../test/python/trees/lc_2368_reachable_nodes_with_restrictions/Solution2368_ReachableNodesWithRestrictions_test.py)

### 🐍 Python 1: Python3 | Clean Union Find Solution🔥🔥🔥 — [`Solution2368_ReachableNodesWithRestrictions.py`](./Solution2368_ReachableNodesWithRestrictions.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
We can solve this problem with UnionFind quit easily.

We start by implementing a standard `UnionFind` class like mine. Then we turn `restricted` from a list into a set. We do this because sets searches way faster than list. Now if we are going to connect nodes, we will need ths `union()` function in Union Find. So for the two nodes `u, v` in `edges`, if both aren't restricted, we will use `union()` to group them together.

Then we iterate from 0 to `n-1` with pointer `i`, and if the root of `i` is the same as the root of `0`, meaning from 0 we can reach to `i`, we will then increment `res`.

In the end we just simply return `res`.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(nlogn)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/reachable-nodes-with-restrictions/solutions/8303228/)_

```python
class UnionFind:
    def __init__(self, n):
        self.parents = list(range(n))

    def find(self, x):
        if x != self.parents[x]:
            self.parents[x] = self.find(self.parents[x])
        return self.parents[x]

    def union(self, x, y):
        x, y = self.find(x), self.find(y)
        if x != y:
            self.parents[min(x, y)] = max(x, y)
            return True
        return False


class Solution2368_ReachableNodesWithRestrictions:
    def reachableNodes(self, n: int, edges: list[list[int]], restricted: list[int]) -> int:
        restricted = set(restricted)
        uf = UnionFind(n)
        for u, v in edges:
            if u not in restricted and v not in restricted:
                uf.union(u, v)
        res = 0
        for i in range(n):
            if uf.find(i) == uf.find(0):
                res += 1
        return res
```
