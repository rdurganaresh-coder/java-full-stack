[← Back to Trees & Tries](../../README.md)

# 🧩 #1719 — Number Of Ways To Reconstruct A Tree (Python)

## 📖 Problem Statement

You are given an array `pairs`, where `pairs[i] = [x_i, y_i]`, and:

  * There are no duplicates.
  * `x_i < y_i`



Let `ways` be the number of rooted trees that satisfy the following conditions:

  * The tree consists of nodes whose values appeared in `pairs`.
  * A pair `[x_i, y_i]` exists in `pairs` **if and only if** `x_i` is an ancestor of `y_i` or `y_i` is an ancestor of `x_i`.
  * **Note:** the tree does not have to be a binary tree.



Two ways are considered to be different if there is at least one node that has different parents in both ways.

Return:

  * `0` if `ways == 0`
  * `1` if `ways == 1`
  * `2` if `ways > 1`



A **rooted tree** is a tree that has a single root node, and all edges are oriented to be outgoing from the root.

An **ancestor** of a node is any node on the path from the root to that node (excluding the node itself). The root has no ancestors.

**Example 1:**

![](../java/images/lc_1719_number_of_ways_to_reconstruct_a_tree_img1.png)
    
    
    **Input:** pairs = [[1,2],[2,3]]
    **Output:** 1
    **Explanation:** There is exactly one valid rooted tree, which is shown in the above figure.
    

**Example 2:**

![](../java/images/lc_1719_number_of_ways_to_reconstruct_a_tree_img2.png)
    
    
    **Input:** pairs = [[1,2],[2,3],[1,3]]
    **Output:** 2
    **Explanation:** There are multiple valid rooted trees. Three of them are shown in the above figures.
    

**Example 3:**
    
    
    **Input:** pairs = [[1,2],[2,3],[2,4],[1,5]]
    **Output:** 0
    **Explanation:** There are no valid rooted trees.

**Constraints:**

  * `1 <= pairs.length <= 10^5`
  * `1 <= x_i < y_i <= 500`
  * The elements in `pairs` are unique.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1719_NumberOfWaysToReconstructATree_Approach1_test.py`](../../../../../../test/python/trees/lc_1719_number_of_ways_to_reconstruct_a_tree/Solution1719_NumberOfWaysToReconstructATree_Approach1_test.py) · [`Solution1719_NumberOfWaysToReconstructATree_Approach2_test.py`](../../../../../../test/python/trees/lc_1719_number_of_ways_to_reconstruct_a_tree/Solution1719_NumberOfWaysToReconstructATree_Approach2_test.py)

### 🐍 Python 1: Number Of Ways To Reconstruct A Tree — Graph Validation & Tree Reconstruction Optimization. — [`Solution1719_NumberOfWaysToReconstructATree_Approach1.py`](./Solution1719_NumberOfWaysToReconstructATree_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-reconstruct-a-tree/solutions/8128063/)_

```python
class Solution1719_NumberOfWaysToReconstructATree_Approach1:
    def checkWays(self, pairs: List[List[int]]) -> int:
        graph = {}
        for x, y in pairs: 
            graph.setdefault(x, set()).add(y)
            graph.setdefault(y, set()).add(x)

        ans = 1 
        ancestors = set()
        for n in sorted(graph, key=lambda x: len(graph[x]), reverse=True): 
            p = min(ancestors & graph[n], key=lambda x: len(graph[x]), default=None) # immediate ancestor 
            ancestors.add(n)
            if p: 
                if graph[n] - (graph[p] | {p}): return 0 # impossible to have more than ancestor
                if len(graph[n]) == len(graph[p]): ans = 2
            elif len(graph[n]) != len(graph)-1: return 0
        return ans
```

### 🐍 Python 2: 1719. Number Of Ways To Reconstruct A Tree — [`Solution1719_NumberOfWaysToReconstructATree_Approach2.py`](./Solution1719_NumberOfWaysToReconstructATree_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-reconstruct-a-tree/solutions/6281584/)_

```python
from collections import defaultdict

class Solution1719_NumberOfWaysToReconstructATree_Approach2:
    def checkWays(self, P):
        adj = defaultdict(set)
        for u, v in P:
            adj[u].add(v)
            adj[v].add(u)

        def explore_component(node, component, visited):
            component.add(node)
            visited.add(node)
            for neighbor in adj[node]:
                if neighbor not in visited:
                    explore_component(neighbor, component, visited)

        def analyze(nodes):
            degree_groups = defaultdict(list)
            max_degree = len(nodes) - 1
            for node in nodes:
                degree_groups[len(adj[node])].append(node)

            if len(degree_groups[max_degree]) == 0:
                return 0
            root = degree_groups[max_degree][0]

            for neighbor in adj[root]:
                adj[neighbor].remove(root)

            connected_components = defaultdict(set)
            visited_nodes = set()
            group_counter = 0
            for node in nodes:
                if node != root and node not in visited_nodes:
                    explore_component(node, connected_components[group_counter], visited_nodes)
                    group_counter += 1

            results = [analyze(connected_components[i]) for i in connected_components]
            if 0 in results:
                return 0
            if 2 in results:
                return 2
            if len(degree_groups[max_degree]) > 1:
                return 2
            return 1

        return analyze(set(adj.keys()))
```
