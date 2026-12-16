[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1466 — Reorder Routes to Make All Paths Lead to the City Zero (Python)

## 📖 Problem Statement

There are `n` cities numbered from `0` to `n - 1` and `n - 1` roads such that there is only one way to travel between two different cities (this network form a tree). Last year, The ministry of transport decided to orient the roads in one direction because they are too narrow.

Roads are represented by `connections` where `connections[i] = [a_i, b_i]` represents a road from city `a_i` to city `b_i`.

This year, there will be a big event in the capital (city `0`), and many people want to travel to this city.

Your task consists of reorienting some roads such that each city can visit the city `0`. Return the **minimum** number of edges changed.

It's **guaranteed** that each city can reach city `0` after reorder.

**Example 1:**

![](../java/images/lc_1466_reorder_routes_to_make_all_paths_lead_to_the_city_zero_img1.png)
    
    
    **Input:** n = 6, connections = [[0,1],[1,3],[2,3],[4,0],[4,5]]
    **Output:** 3
    **Explanation:** Change the direction of edges show in red such that each node can reach the node 0 (capital).
    

**Example 2:**

![](../java/images/lc_1466_reorder_routes_to_make_all_paths_lead_to_the_city_zero_img2.png)
    
    
    **Input:** n = 5, connections = [[1,0],[1,2],[3,2],[3,4]]
    **Output:** 2
    **Explanation:** Change the direction of edges show in red such that each node can reach the node 0 (capital).
    

**Example 3:**
    
    
    **Input:** n = 3, connections = [[1,0],[2,0]]
    **Output:** 0
    

**Constraints:**

  * `2 <= n <= 5 * 10^4`
  * `connections.length == n - 1`
  * `connections[i].length == 2`
  * `0 <= a_i, b_i <= n - 1`
  * `a_i != b_i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1_test.py`](../../../../../../test/python/arrays/lc_1466_reorder_routes_to_make_all_paths_lead_to_the_city_zero/Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1_test.py) · [`Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2_test.py`](../../../../../../test/python/arrays/lc_1466_reorder_routes_to_make_all_paths_lead_to_the_city_zero/Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2_test.py)

### 🐍 Python 1: O(n) || DFS & Recursion || Python — [`Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1.py`](./Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1.py)

#### 📝 Explanation

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/solutions/7073152/)_

```python
from collections import defaultdict

class Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1:
    def minReorder(self, n: int, connections: List[List[int]]) -> int:
        roads = set()
        graph = defaultdict(list)
        for x, y in connections:
            graph[x].append(y)
            graph[y].append(x)
            roads.add((x,y))

        def dfs(node):
            ans = 0
            for neighbor in graph[node]:
                if neighbor not in seen:
                    if (node, neighbor) in roads: # This is the edge
                        ans += 1
                    seen.add(neighbor)
                    ans += dfs(neighbor)
            return ans

        seen = {0}
        return dfs(0)
```

### 🐍 Python 2: NeetCode Python — [`Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2.py`](./Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2.py)

```python
class Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2:
    def minReorder(self, n: int, connections: List[List[int]]) -> int:
        edges = {(a,b) for a, b in connections}
        neighbors = defaultdict(list)
        visit = set()
        changes = 0

        for a, b in connections:
            neighbors[a].append(b)
            neighbors[b].append(a)
        
        def dfs(city):
            nonlocal changes

            for neighbor in neighbors[city]:
                if neighbor in visit:
                    continue
                # check if this neighbor can reach city 0
                if (neighbor, city) not in edges:
                    changes += 1
                visit.add(neighbor)
                dfs(neighbor)
        visit.add(0)
        dfs(0)
        return changes
```
