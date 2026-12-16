[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #310 — Minimum Height Trees (Python)

## 📖 Problem Statement

A tree is an undirected graph in which any two vertices are connected by  _exactly_ one path. In other words, any connected graph without simple cycles is a tree.

Given a tree of `n` nodes labelled from `0` to `n - 1`, and an array of `n - 1` `edges` where `edges[i] = [a_i, b_i]` indicates that there is an undirected edge between the two nodes `a_i` and `b_i` in the tree, you can choose any node of the tree as the root. When you select a node `x` as the root, the result tree has height `h`. Among all possible rooted trees, those with minimum height (i.e. `min(h)`) are called **minimum height trees** (MHTs).

Return _a list of all**MHTs'** root labels_. You can return the answer in **any order**.

The **height** of a rooted tree is the number of edges on the longest downward path between the root and a leaf.

**Example 1:**

![](../java/images/lc_0310_minimum_height_trees_img1.jpg)
    
    
    **Input:** n = 4, edges = [[1,0],[1,2],[1,3]]
    **Output:** [1]
    **Explanation:** As shown, the height of the tree is 1 when the root is the node with label 1 which is the only MHT.
    

**Example 2:**

![](../java/images/lc_0310_minimum_height_trees_img2.jpg)
    
    
    **Input:** n = 6, edges = [[3,0],[3,1],[3,2],[3,4],[5,4]]
    **Output:** [3,4]
    

**Constraints:**

  * `1 <= n <= 2 * 10^4`
  * `edges.length == n - 1`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * All the pairs `(a_i, b_i)` are distinct.
  * The given input is **guaranteed** to be a tree and there will be **no repeated** edges.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0310_MinimumHeightTrees_Approach1_test.py`](../../../../../../test/python/graphs/lc_0310_minimum_height_trees/Solution0310_MinimumHeightTrees_Approach1_test.py) · [`Solution0310_MinimumHeightTrees_Approach2_test.py`](../../../../../../test/python/graphs/lc_0310_minimum_height_trees/Solution0310_MinimumHeightTrees_Approach2_test.py)

### 🐍 Python 1: 💡[ Full Explanation ] BFS - Remove Leaf Nodes — [`Solution0310_MinimumHeightTrees_Approach1.py`](./Solution0310_MinimumHeightTrees_Approach1.py)

#### 📝 Explanation

**Approach**

**Code Explanation**

**Optimised Code ( by Chat GPT )**

_Explanation source: [original post](https://leetcode.com/problems/minimum-height-trees/solutions/5060930/)_

```python
class Solution0310_MinimumHeightTrees_Approach1:
    def findMinHeightTrees(self, n: int, edges: List[List[int]]) -> List[int]:
        if n == 1:
            return [0]

        # Initialize the adjacency list and degree of each node
        adjacency_list = defaultdict(list)
        degree = [0] * n
        for u, v in edges:
            adjacency_list[u].append(v)
            adjacency_list[v].append(u)
            degree[u] += 1
            degree[v] += 1

        # Initialize leaves queue
        leaves = deque([i for i in range(n) if degree[i] == 1])

        # Trim leaves until 2 or fewer nodes remain
        remaining_nodes = n
        while remaining_nodes > 2:
            leaves_count = len(leaves)
            remaining_nodes -= leaves_count
            for _ in range(leaves_count):
                leaf = leaves.popleft()
                for neighbor in adjacency_list[leaf]:
                    degree[neighbor] -= 1
                    if degree[neighbor] == 1:
                        leaves.append(neighbor)

        return list(leaves)
```

### 🐍 Python 2: ✅Detailed intuitive solution | Best Explanation | Dry Run | Hinglish solution | BFS | Topo Sort — [`Solution0310_MinimumHeightTrees_Approach2.py`](./Solution0310_MinimumHeightTrees_Approach2.py)

#### 📝 Explanation

**Intuition**

**Observation 1:** Number of root nodes maximum 2 hi ho sakti hai usse zyada possible nahi hai

BUT WHY?
Think it like a mid point, Minimum Height Tree (MHT) ka matalb ek tarike se graph/tree ke mid points find karna hai, because mid point se hi graph/ tree ki height minimum milegi

Eg 1:

Eg 2:

**Observation 2:** Find root nodes by removing leaf nodes iteratively

BUT WHY?
Kyuki hume mid points find karne hai graph/tree ke isliye hum end points/leaf nodes se start karenge and iteratively unko remove karte rahenge to reach the root nodes/mid points.

**Observation 3:** Topological Sort

BUT WHY?
Indegree: number of incoming edges in a node of graph/tree

Iss problem me hum indegree ka concept use karenge, leaf nodes ki indegree hamesha 1 hogi, isko use karke hum harr iteration par leaf nodes ko identify kar skte hai and leaf nodes ke corresponding nodes ki indegree ko update kar denge kyuki leaf nodes remove ho jayegi

**Approach**

Step 1: Create adjacency list and initialize the indegree of each node

Step 2: Push all the leaf nodes in the queue

Step 3: Iteratively update the nodes by removing the leaf nodes until atmost 2 nodes are left

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-height-trees/solutions/7484571/)_

```python
from collections import defaultdict, deque
from typing import List

class Solution0310_MinimumHeightTrees_Approach2:
    def findMinHeightTrees(self, n: int, edges: List[List[int]]) -> List[int]:

        # Edge case: single node
        if n == 1:
            return [0]

        # Adjacency list
        adj = defaultdict(list)
        degree = [0] * n

        # Build graph
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)
            degree[u] += 1
            degree[v] += 1

        # Queue of leaf nodes
        q = deque()

        # Push initial leaf nodes
        for i in range(n):
            if degree[i] == 1:
                q.append(i)

        nodes = n

        # Trim leaves layer by layer
        while nodes > 2:
            size = len(q)
            nodes -= size

            for _ in range(size):
                curr = q.popleft()

                for nei in adj[curr]:
                    degree[nei] -= 1

                    # If it becomes a leaf
                    if degree[nei] == 1:
                        q.append(nei)

        # Remaining nodes are MHT roots
        return list(q)
```
