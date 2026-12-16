[← Back to Trees & Tries](../../README.md)

# 🧩 #1617 — Count Subtrees With Max Distance Between Cities (Python)

## 📖 Problem Statement

There are `n` cities numbered from `1` to `n`. You are given an array `edges` of size `n-1`, where `edges[i] = [u_i, v_i]` represents a bidirectional edge between cities `u_i` and `v_i`. There exists a unique path between each pair of cities. In other words, the cities form a **tree**.

A **subtree** is a subset of cities where every city is reachable from every other city in the subset, where the path between each pair passes through only the cities from the subset. Two subtrees are different if there is a city in one subtree that is not present in the other.

For each `d` from `1` to `n-1`, find the number of subtrees in which the **maximum distance** between any two cities in the subtree is equal to `d`.

Return _an array of size_ `n-1` _where the_`d^th` ___element**(1-indexed)** is the number of subtrees in which the **maximum distance** between any two cities is equal to _`d`.

**Notice** that the **distance** between the two cities is the number of edges in the path between them.

**Example 1:**

**![](../java/images/lc_1617_count_subtrees_with_max_distance_between_cities_img1.png)**
    
    

    **Input:** n = 4, edges = [[1,2],[2,3],[2,4]]

    **Output:** [3,4,0]

    **Explanation:** The subtrees with subsets {1,2}, {2,3} and {2,4} have a max distance of 1.

    The subtrees with subsets {1,2,3}, {1,2,4}, {2,3,4} and {1,2,3,4} have a max distance of 2.

    No subtree has two nodes where the max distance between them is 3.

    

**Example 2:**
    
    

    **Input:** n = 2, edges = [[1,2]]

    **Output:** [1]

    

**Example 3:**
    
    

    **Input:** n = 3, edges = [[1,2],[2,3]]

    **Output:** [2,1]

    

**Constraints:**

  * `2 <= n <= 15`
  * `edges.length == n-1`
  * `edges[i].length == 2`
  * `1 <= u_i, v_i <= n`
  * All pairs `(u_i, v_i)` are distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1_test.py`](../../../../../../test/python/trees/lc_1617_count_subtrees_with_max_distance_between_cities/Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1_test.py) · [`Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2_test.py`](../../../../../../test/python/trees/lc_1617_count_subtrees_with_max_distance_between_cities/Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2_test.py)

### 🐍 Python 1: Count Subtrees With Max Distance Between Cities. — [`Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1.py`](./Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-subtrees-with-max-distance-between-cities/solutions/8098330/)_

```python
from collections import deque

class Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1:
    def countSubgraphsForEachDiameter(self, n: int, edges: list[list[int]]) -> list[int]:
        def bfs(start):
            d = [-1]*n
            d[start] = 0
            q = deque([start])
            last = start
            while q:
                u = q.popleft()
                last = u
                for v in graph[u]:
                    if ((mask>>v)&1) and d[v] == -1:
                        d[v] = d[u] + 1
                        q.append(v)
            return last, d[last]

        graph = [[] for _ in range(n)]
        for u, v in edges:
            u -= 1
            v -= 1
            graph[u].append(v)
            graph[v].append(u)
        answer = [0]*(n-1)
        for mask in range(1, 1<<n):
            if mask & (mask - 1) == 0:
                continue
            b = mask & -mask
            s = (b.bit_length() - 1)
            vis = 0
            q = deque([s])
            seen = [False]*n
            seen[s] = True
            cnt = 1
            while q:
                u = q.popleft()
                for v in graph[u]:
                    if ((mask>>v)&1) and not seen[v]:
                        seen[v] = True
                        cnt += 1
                        q.append(v)
            if cnt != mask.bit_count():
                continue
            a, _ = bfs(s)
            _, diam = bfs(a)
            if diam >= 1:
                answer[diam-1] += 1

        return answer
```

### 🐍 Python 2: Python concise solution (12 lines) — [`Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2.py`](./Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2.py)

#### 📝 Explanation

**Approach**

1. Build graph
2. Iterate over all combinations of nodes using bitmask, for every cobmination check if it forms a tree. For this we run DFS from a node, create the bitmask of all connected nodes and compare it with the initial mask.
3. If a set of nodes forms a tree, find its diameter. For this:
    1. find the most distant node and its distant from an arbitrary node
    2. find the most distant node and its distance from the node from the previous step

**Complexity**

- Time complexity: $$O(2^n*n)$$
- Space complexity: $$O(n^2)$$

_Explanation source: [original post](https://leetcode.com/problems/count-subtrees-with-max-distance-between-cities/solutions/6707627/)_

```python
class Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2:
    def countSubgraphsForEachDiameter(self, n: int, edges: List[List[int]]) -> List[int]:
        graph = defaultdict(list)
        for a, b in edges:
            graph[a - 1].append(b - 1)
            graph[b - 1].append(a - 1)

        # Helper to call a function for all children of a node considering a bitmask
        def process_nxt(fn, mask, cur, par):
            return (fn(mask, nxt, cur) for nxt in graph[cur] if nxt != par and (1 << nxt) & mask)

        # Creates the bitmask of connected nodes in a node set
        def tree(mask, cur, par=-1):
            return reduce(or_, process_nxt(tree, mask, cur, par), 1 << cur)

        # Returns the (distance, node) pair of the most distant node from the cur node
        def mdn(mask, cur, par=-1):
            return (d := max(process_nxt(mdn, mask, cur, par), default=(-1, cur)))[0] + 1, d[1]

        # Gather the distances for valid sets of nodes
        cnt = Counter(
            mdn(m, mdn(m, cur)[1])[0]
            for m in range(1, 1 << n)
            if m == tree(m, cur := m.bit_length() - 1))
        return [cnt[i] for i in range(1, n)]
```
