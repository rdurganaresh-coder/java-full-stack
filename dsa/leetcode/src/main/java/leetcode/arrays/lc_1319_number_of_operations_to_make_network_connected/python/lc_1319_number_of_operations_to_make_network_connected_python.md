[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1319 — Number of Operations to Make Network Connected (Python)

## 📖 Problem Statement

There are `n` computers numbered from `0` to `n - 1` connected by ethernet cables `connections` forming a network where `connections[i] = [a_i, b_i]` represents a connection between computers `a_i` and `b_i`. Any computer can reach any other computer directly or indirectly through the network.

You are given an initial computer network `connections`. You can extract certain cables between two directly connected computers, and place them between any pair of disconnected computers to make them directly connected.

Return _the minimum number of times you need to do this in order to make all the computers connected_. If it is not possible, return `-1`.

**Example 1:**

![](../java/images/lc_1319_number_of_operations_to_make_network_connected_img1.png)
    
    
    **Input:** n = 4, connections = [[0,1],[0,2],[1,2]]
    **Output:** 1
    **Explanation:** Remove cable between computer 1 and 2 and place between computers 1 and 3.
    

**Example 2:**

![](../java/images/lc_1319_number_of_operations_to_make_network_connected_img2.png)
    
    
    **Input:** n = 6, connections = [[0,1],[0,2],[0,3],[1,2],[1,3]]
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** n = 6, connections = [[0,1],[0,2],[0,3],[1,2]]
    **Output:** -1
    **Explanation:** There are not enough cables.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= connections.length <= min(n * (n - 1) / 2, 10^5)`
  * `connections[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * There are no repeated connections.
  * No two computers are connected by more than one cable.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1319_NumberOfOperationsToMakeNetworkConnected_test.py`](../../../../../../test/python/arrays/lc_1319_number_of_operations_to_make_network_connected/Solution1319_NumberOfOperationsToMakeNetworkConnected_test.py)

### 🐍 Python 1: DSU (Union-Find) | Union by Size + Path Compression | C++ / Java / Python | O(E·α(N)) — [`Solution1319_NumberOfOperationsToMakeNetworkConnected.py`](./Solution1319_NumberOfOperationsToMakeNetworkConnected.py)

#### 📝 Explanation

**Intuition**

Use Disjoint Set Union (DSU) to group connected computers. Any connection between two computers already belonging to the same component is an extra cable. To connect all components into one network, we need `components - 1` cables. If the number of extra cables is sufficient, return `components - 1`; otherwise return `-1`.

**Approach**

1. Initialize a DSU for all computers.
2. Traverse all connections:
   - If both computers are already in the same component, count the connection as an extra cable.
   - Otherwise, merge their components.
3. Count the number of connected components.
4. To connect all components, we need `components - 1` cables.
5. If `extraCables >= components - 1`, return `components - 1`; otherwise return `-1`.

**Complexity**

- **Time Complexity:** `O(E × α(N))`
- **Space Complexity:** `O(N)`

Where:
- `N` = number of computers
- `E` = number of connections
- `α(N)` = Inverse Ackermann function (nearly constant)

**C++**

**Java**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/number-of-operations-to-make-network-connected/solutions/8343338/)_

```python
class DSU:
    def __init__(self, n):
        self.parent = list(range(n))
        self.size = [1] * n

    def find(self, node):
        if self.parent[node] != node:
            self.parent[node] = self.find(self.parent[node])
        return self.parent[node]

    def union(self, u, v):
        pu = self.find(u)
        pv = self.find(v)

        if pu == pv:
            return

        if self.size[pu] < self.size[pv]:
            self.parent[pu] = pv
            self.size[pv] += self.size[pu]
        else:
            self.parent[pv] = pu
            self.size[pu] += self.size[pv]


class Solution1319_NumberOfOperationsToMakeNetworkConnected:
    def makeConnected(self, n: int, connections: List[List[int]]) -> int:

        if len(connections) < n - 1:
            return -1

        ds = DSU(n)
        extra = 0

        for u, v in connections:
            if ds.find(u) == ds.find(v):
                extra += 1
            else:
                ds.union(u, v)

        components = sum(1 for i in range(n) if ds.find(i) == i)

        return components - 1 if extra >= components - 1 else -1
```
