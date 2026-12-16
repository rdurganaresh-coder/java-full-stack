[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #947 — Most Stones Removed with Same Row or Column (Python)

## 📖 Problem Statement

On a 2D plane, we place `n` stones at some integer coordinate points. Each coordinate point may have at most one stone.

A stone can be removed if it shares either **the same row or the same column** as another stone that has not been removed.

Given an array `stones` of length `n` where `stones[i] = [x_i, y_i]` represents the location of the `i^th` stone, return _the largest possible number of stones that can be removed_.

**Example 1:**
    
    
    **Input:** stones = [[0,0],[0,1],[1,0],[1,2],[2,1],[2,2]]
    **Output:** 5
    **Explanation:** One way to remove 5 stones is as follows:
    1. Remove stone [2,2] because it shares the same row as [2,1].
    2. Remove stone [2,1] because it shares the same column as [0,1].
    3. Remove stone [1,2] because it shares the same row as [1,0].
    4. Remove stone [1,0] because it shares the same column as [0,0].
    5. Remove stone [0,1] because it shares the same row as [0,0].
    Stone [0,0] cannot be removed since it does not share a row/column with another stone still on the plane.
    

**Example 2:**
    
    
    **Input:** stones = [[0,0],[0,2],[1,1],[2,0],[2,2]]
    **Output:** 3
    **Explanation:** One way to make 3 moves is as follows:
    1. Remove stone [2,2] because it shares the same row as [2,0].
    2. Remove stone [2,0] because it shares the same column as [0,0].
    3. Remove stone [0,2] because it shares the same row as [0,0].
    Stones [0,0] and [1,1] cannot be removed since they do not share a row/column with another stone still on the plane.
    

**Example 3:**
    
    
    **Input:** stones = [[0,0]]
    **Output:** 0
    **Explanation:** [0,0] is the only stone on the plane, so you cannot remove it.
    

**Constraints:**

  * `1 <= stones.length <= 1000`
  * `0 <= x_i, y_i <= 10^4`
  * No two stones are at the same coordinate point.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1_test.py`](../../../../../../test/python/arrays/lc_0947_most_stones_removed_with_same_row_or_column/Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1_test.py) · [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2_test.py`](../../../../../../test/python/arrays/lc_0947_most_stones_removed_with_same_row_or_column/Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2_test.py) · [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach3_test.py`](../../../../../../test/python/arrays/lc_0947_most_stones_removed_with_same_row_or_column/Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1.py`](./Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1.py)

```python
class Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach1:
    def removeStones(self, stones: List[List[int]]) -> int:
        n = len(stones)

        # Adjacency list to store graph connections
        adjacency_list = [[] for _ in range(n)]

        # Build the graph: Connect stones that share the same row or column
        for i in range(n):
            for j in range(i + 1, n):
                if stones[i][0] == stones[j][0] or stones[i][1] == stones[j][1]:
                    adjacency_list[i].append(j)
                    adjacency_list[j].append(i)

        num_of_connected_components = 0
        visited = [False] * n

        # DFS to visit all stones in a connected component
        def _depth_first_search(stone):
            visited[stone] = True
            for neighbor in adjacency_list[stone]:
                if not visited[neighbor]:
                    _depth_first_search(neighbor)

        # Traverse all stones using DFS to count connected components
        for i in range(n):
            if not visited[i]:
                _depth_first_search(i)
                num_of_connected_components += 1

        # Maximum stones that can be removed is total stones minus number of connected components
        return n - num_of_connected_components
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2.py`](./Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2.py)

```python
class Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2:
    def removeStones(self, stones):
        n = len(stones)
        uf = self.UnionFind(n)

        # Populate uf by connecting stones that share the same row or column
        for i in range(n):
            for j in range(i + 1, n):
                if stones[i][0] == stones[j][0] or stones[i][1] == stones[j][1]:
                    uf._union(i, j)

        return n - uf.count

    # Union-Find data structure for tracking connected components
    class UnionFind:
        def __init__(self, n):
            self.parent = [-1] * n  # Initialize all nodes as their own parent
            self.count = (
                n  # Initially, each stone is its own connected component
            )

        # Find the root of a node with path compression
        def _find(self, node):
            if self.parent[node] == -1:
                return node
            self.parent[node] = self._find(self.parent[node])
            return self.parent[node]

        # Union two nodes, reducing the number of connected components
        def _union(self, n1, n2):
            root1 = self._find(n1)
            root2 = self._find(n2)

            if root1 == root2:
                return  # If they are already in the same component, do nothing

            # Merge the components and reduce the count of connected components
            self.count -= 1
            self.parent[root1] = root2
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach3.py`](./Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach3.py)

```python
class Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach3:
    def removeStones(self, stones):
        uf = self.UnionFind(
            20002
        )  # Initialize UnionFind with a large enough range to handle coordinates

        # Union stones that share the same row or column
        for x, y in stones:
            uf._union_nodes(
                x, y + 10001
            )  # Offset y-coordinates to avoid conflict with x-coordinates

        return len(stones) - uf.component_count

    # Union-Find data structure for tracking connected components
    class UnionFind:
        def __init__(self, n):
            self.parent = [-1] * n  # Initialize all nodes as their own parent
            self.component_count = (
                0  # Initialize the count of connected components
            )
            self.unique_nodes = (
                set()
            )  # Initialize the set to track unique nodes

        # Find the root of a node with path compression
        def _find(self, node):
            # If node is not marked, increase the component count
            if node not in self.unique_nodes:
                self.component_count += 1
                self.unique_nodes.add(node)

            if self.parent[node] == -1:
                return node
            self.parent[node] = self._find(self.parent[node])
            return self.parent[node]

        # Union two nodes, reducing the number of connected components
        def _union_nodes(self, node1, node2):
            root1 = self._find(node1)
            root2 = self._find(node2)

            if root1 == root2:
                return  # If they are already in the same component, do nothing

            # Merge the components and reduce the component count
            self.parent[root1] = root2
            self.component_count -= 1
```
