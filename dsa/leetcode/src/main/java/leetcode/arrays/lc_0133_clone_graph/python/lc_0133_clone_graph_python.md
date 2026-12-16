[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #133 — Clone Graph (Python)

## 📖 Problem Statement

Given a reference of a node in a **[connected](https://en.wikipedia.org/wiki/Connectivity_\(graph_theory\)#Connected_graph)** undirected graph.

Return a [**deep copy**](https://en.wikipedia.org/wiki/Object_copying#Deep_copy) (clone) of the graph.

Each node in the graph contains a value (`int`) and a list (`List[Node]`) of its neighbors.
    
    
    class Node {
        public int val;
        public List<Node> neighbors;
    }
    

**Test case format:**

For simplicity, each node's value is the same as the node's index (1-indexed). For example, the first node with `val == 1`, the second node with `val == 2`, and so on. The graph is represented in the test case using an adjacency list.

**An adjacency list** is a collection of unordered **lists** used to represent a finite graph. Each list describes the set of neighbors of a node in the graph.

The given node will always be the first node with `val = 1`. You must return the **copy of the given node** as a reference to the cloned graph.

**Example 1:**

![](../java/images/lc_0133_clone_graph_img1.png)
    
    
    **Input:** adjList = [[2,4],[1,3],[2,4],[1,3]]
    **Output:** [[2,4],[1,3],[2,4],[1,3]]
    **Explanation:** There are 4 nodes in the graph.
    1st node (val = 1)'s neighbors are 2nd node (val = 2) and 4th node (val = 4).
    2nd node (val = 2)'s neighbors are 1st node (val = 1) and 3rd node (val = 3).
    3rd node (val = 3)'s neighbors are 2nd node (val = 2) and 4th node (val = 4).
    4th node (val = 4)'s neighbors are 1st node (val = 1) and 3rd node (val = 3).
    

**Example 2:**

![](../java/images/lc_0133_clone_graph_img2.png)
    
    
    **Input:** adjList = [[]]
    **Output:** [[]]
    **Explanation:** Note that the input contains one empty list. The graph consists of only one node with val = 1 and it does not have any neighbors.
    

**Example 3:**
    
    
    **Input:** adjList = []
    **Output:** []
    **Explanation:** This an empty graph, it does not have any nodes.
    

**Constraints:**

  * The number of nodes in the graph is in the range `[0, 100]`.
  * `1 <= Node.val <= 100`
  * `Node.val` is unique for each node.
  * There are no repeated edges and no self-loops in the graph.
  * The Graph is connected and all nodes can be visited starting from the given node.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0133_CloneGraph_Approach1_test.py`](../../../../../../test/python/arrays/lc_0133_clone_graph/Solution0133_CloneGraph_Approach1_test.py) · [`Solution0133_CloneGraph_Approach2_test.py`](../../../../../../test/python/arrays/lc_0133_clone_graph/Solution0133_CloneGraph_Approach2_test.py)

### 🐍 Python 1: Python3 | Recursive DFS🔥 — [`Solution0133_CloneGraph_Approach1.py`](./Solution0133_CloneGraph_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I choosed to use recursive DFS to solve this problem. We create a dictionary called `copied` so we don't have infinite loops in the future when neighbors points to each other.

In our recursive function, we first check if `curr` is in the dictionary already, if so, we immediately return to avoid infinite loops.

Then we make a clone if `curr`, and in the dictionary we point `curr` to the clone. Then we recursively do the same for it's neighbors. Then we return `clone` within the function. In the end, we return the result of the function.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n+m)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/clone-graph/solutions/7262099/)_

```python
"""
# Definition for a Node.
class Node:
    def __init__(self, val = 0, neighbors = None):
        self.val = val
        self.neighbors = neighbors if neighbors is not None else []
"""

from typing import Optional
class Solution0133_CloneGraph_Approach1:
    def cloneGraph(self, node: Optional['Node']) -> Optional['Node']:
        if not node:
            return
        copied = {}

        def dfs(curr):
            if curr in copied:
                return copied[curr]
            clone = Node(curr.val, [])
            copied[curr] = clone

            for neighbor in curr.neighbors:
                clone_neighbors = dfs(neighbor)
                clone.neighbors.append(clone_neighbors)
            return clone

        return dfs(node)
```

### 🐍 Python 2: NeetCode Python — [`Solution0133_CloneGraph_Approach2.py`](./Solution0133_CloneGraph_Approach2.py)

```python
class Solution0133_CloneGraph_Approach2:
    def cloneGraph(self, node: "Node") -> "Node":
        oldToNew = {}

        def dfs(node):
            if node in oldToNew:
                return oldToNew[node]

            copy = Node(node.val)
            oldToNew[node] = copy
            for nei in node.neighbors:
                copy.neighbors.append(dfs(nei))
            return copy

        return dfs(node) if node else None
```
