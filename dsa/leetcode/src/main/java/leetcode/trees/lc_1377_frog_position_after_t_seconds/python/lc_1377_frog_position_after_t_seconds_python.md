[← Back to Trees & Tries](../../README.md)

# 🧩 #1377 — Frog Position After T Seconds (Python)

## 📖 Problem Statement

Given an undirected tree consisting of `n` vertices numbered from `1` to `n`. A frog starts jumping from **vertex 1**. In one second, the frog jumps from its current vertex to another **unvisited** vertex if they are directly connected. The frog can not jump back to a visited vertex. In case the frog can jump to several vertices, it jumps randomly to one of them with the same probability. Otherwise, when the frog can not jump to any unvisited vertex, it jumps forever on the same vertex.

The edges of the undirected tree are given in the array `edges`, where `edges[i] = [a_i, b_i]` means that exists an edge connecting the vertices `a_i` and `b_i`.

_Return the probability that after`t` seconds the frog is on the vertex `target`. _Answers within `10^-5` of the actual answer will be accepted.

**Example 1:**

![](../java/images/lc_1377_frog_position_after_t_seconds_img1.jpg)
    
    
    **Input:** n = 7, edges = [[1,2],[1,3],[1,7],[2,4],[2,6],[3,5]], t = 2, target = 4
    **Output:** 0.16666666666666666 
    **Explanation:** The figure above shows the given graph. The frog starts at vertex 1, jumping with 1/3 probability to the vertex 2 after **second 1** and then jumping with 1/2 probability to vertex 4 after **second 2**. Thus the probability for the frog is on the vertex 4 after 2 seconds is 1/3 * 1/2 = 1/6 = 0.16666666666666666. 
    

**Example 2:**

**![](../java/images/lc_1377_frog_position_after_t_seconds_img2.jpg)**
    
    
    **Input:** n = 7, edges = [[1,2],[1,3],[1,7],[2,4],[2,6],[3,5]], t = 1, target = 7
    **Output:** 0.3333333333333333
    **Explanation:** The figure above shows the given graph. The frog starts at vertex 1, jumping with 1/3 = 0.3333333333333333 probability to the vertex 7 after **second 1**. 
    

**Constraints:**

  * `1 <= n <= 100`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `1 <= a_i, b_i <= n`
  * `1 <= t <= 50`
  * `1 <= target <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1377_FrogPositionAfterTSeconds_Approach1_test.py`](../../../../../../test/python/trees/lc_1377_frog_position_after_t_seconds/Solution1377_FrogPositionAfterTSeconds_Approach1_test.py) · [`Solution1377_FrogPositionAfterTSeconds_Approach2_test.py`](../../../../../../test/python/trees/lc_1377_frog_position_after_t_seconds/Solution1377_FrogPositionAfterTSeconds_Approach2_test.py)

### 🐍 Python 1: python3 — [`Solution1377_FrogPositionAfterTSeconds_Approach1.py`](./Solution1377_FrogPositionAfterTSeconds_Approach1.py)

```python
class Solution1377_FrogPositionAfterTSeconds_Approach1:
    def frogPosition(self, n: int, edges: List[List[int]], t: int, target: int) -> float:
        nei = collections.defaultdict(set)
        for a, b in edges:
            nei[a].add(b)
            nei[b].add(a)

        dp = collections.deque([(1, 1, 0)]) # state: leaf_id, possibility, timestamp
        visited = set()

        while dp:
            leaf, p, curr = dp.popleft()
            visited.add(leaf)

            if curr >= t:
                if leaf == target: return p
                continue

            neighbors = nei[leaf] - visited
            for n in neighbors or [leaf]:
                dp += (n, p / (len(neighbors) or 1), curr + 1),
        return 0.
```

### 🐍 Python 2: Frog Position After T Seconds — BFS/DFS & Probability Distribution Simulation. — [`Solution1377_FrogPositionAfterTSeconds_Approach2.py`](./Solution1377_FrogPositionAfterTSeconds_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/frog-position-after-t-seconds/solutions/7917671/)_

```python
class Solution1377_FrogPositionAfterTSeconds_Approach2:
    def frogPosition(self, n: int, edges: List[List[int]], t: int, target: int) -> float:
        nei = collections.defaultdict(set)
        for a, b in edges:
            nei[a].add(b)
            nei[b].add(a)

        visited, res = set(), 0.
        def dfs(leaf_id, p, time):
            nonlocal res
            if time >= t:
                if leaf_id == target: res = p
                return
            visited.add(leaf_id)
            neighbors = nei[leaf_id] - visited
            for n in neighbors or [leaf_id]:
                dfs(n, p / (len(neighbors) or 1), time + 1)
        dfs(1, 1, 0)
        return res
```
