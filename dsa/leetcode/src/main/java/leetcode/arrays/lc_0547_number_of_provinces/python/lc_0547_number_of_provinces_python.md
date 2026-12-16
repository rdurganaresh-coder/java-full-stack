[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #547 — Number of Provinces (Python)

## 📖 Problem Statement

There are `n` cities. Some of them are connected, while some are not. If city `a` is connected directly with city `b`, and city `b` is connected directly with city `c`, then city `a` is connected indirectly with city `c`.

A **province** is a group of directly or indirectly connected cities and no other cities outside of the group.

You are given an `n x n` matrix `isConnected` where `isConnected[i][j] = 1` if the `i^th` city and the `j^th` city are directly connected, and `isConnected[i][j] = 0` otherwise.

Return _the total number of**provinces**_.

**Example 1:**

![](../java/images/lc_0547_number_of_provinces_img1.jpg)
    
    
    **Input:** isConnected = [[1,1,0],[1,1,0],[0,0,1]]
    **Output:** 2
    

**Example 2:**

![](../java/images/lc_0547_number_of_provinces_img2.jpg)
    
    
    **Input:** isConnected = [[1,0,0],[0,1,0],[0,0,1]]
    **Output:** 3
    

**Constraints:**

  * `1 <= n <= 200`
  * `n == isConnected.length`
  * `n == isConnected[i].length`
  * `isConnected[i][j]` is `1` or `0`.
  * `isConnected[i][i] == 1`
  * `isConnected[i][j] == isConnected[j][i]`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0547_NumberOfProvinces_Approach1_test.py`](../../../../../../test/python/arrays/lc_0547_number_of_provinces/Solution0547_NumberOfProvinces_Approach1_test.py) · [`Solution0547_NumberOfProvinces_Approach2_test.py`](../../../../../../test/python/arrays/lc_0547_number_of_provinces/Solution0547_NumberOfProvinces_Approach2_test.py) · [`Solution0547_NumberOfProvinces_Approach3_test.py`](../../../../../../test/python/arrays/lc_0547_number_of_provinces/Solution0547_NumberOfProvinces_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0547_NumberOfProvinces_Approach1.py`](./Solution0547_NumberOfProvinces_Approach1.py)

```python
class Solution0547_NumberOfProvinces_Approach1:
    def dfs(self, node, isConnected, visit):
        visit[node] = True
        for i in range(len(isConnected)):
            if isConnected[node][i] and not visit[i]:
                self.dfs(i, isConnected, visit)

    def findCircleNum(self, isConnected):
        size = len(isConnected)
        numberOfComponents = 0
        visit = [False] * size

        for i in range(size):
            if not visit[i]:
                numberOfComponents += 1
                self.dfs(i, isConnected, visit)

        return numberOfComponents
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0547_NumberOfProvinces_Approach2.py`](./Solution0547_NumberOfProvinces_Approach2.py)

```python
class Solution0547_NumberOfProvinces_Approach2:
    def bfs(self, node, isConnected, visited):
        from collections import deque

        queue = deque([node])
        visited[node] = True

        while queue:
            node = queue.popleft()

            for i in range(len(isConnected)):
                if isConnected[node][i] == 1 and not visited[i]:
                    queue.append(i)
                    visited[i] = True

    def findCircleNum(self, isConnected):
        n = len(isConnected)
        numberOfComponents = 0
        visited = [False] * n

        for i in range(n):
            if not visited[i]:
                numberOfComponents += 1
                self.bfs(i, isConnected, visited)

        return numberOfComponents
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0547_NumberOfProvinces_Approach3.py`](./Solution0547_NumberOfProvinces_Approach3.py)

```python
class UnionFind:
    def __init__(self, size):
        self.parent = list(range(size))
        self.rank = [0] * size

    def find(self, x):
        if self.parent[x] != x:
            self.parent[x] = self.find(self.parent[x])
        return self.parent[x]

    def union_set(self, x, y):
        xset = self.find(x)
        yset = self.find(y)
        if self.rank[xset] < self.rank[yset]:
            self.parent[xset] = yset
        elif self.rank[xset] > self.rank[yset]:
            self.parent[yset] = xset
        else:
            self.parent[yset] = xset
            self.rank[xset] += 1


class Solution0547_NumberOfProvinces_Approach3:
    def findCircleNum(self, isConnected):
        n = len(isConnected)
        uf = UnionFind(n)
        numberOfComponents = n

        for i in range(n):
            for j in range(i + 1, n):
                if isConnected[i][j] == 1 and uf.find(i) != uf.find(j):
                    numberOfComponents -= 1
                    uf.union_set(i, j)

        return numberOfComponents
```
