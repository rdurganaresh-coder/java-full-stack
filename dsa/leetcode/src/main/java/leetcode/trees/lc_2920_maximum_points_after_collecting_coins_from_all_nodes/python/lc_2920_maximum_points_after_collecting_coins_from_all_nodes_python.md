[← Back to Trees & Tries](../../README.md)

# 🧩 #2920 — Maximum Points After Collecting Coins From All Nodes (Python)

## 📖 Problem Statement

There exists an undirected tree rooted at node `0` with `n` nodes labeled from `0` to `n - 1`. You are given a 2D **integer** array `edges` of length `n - 1`, where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree. You are also given a **0-indexed** array `coins` of size `n` where `coins[i]` indicates the number of coins in the vertex `i`, and an integer `k`.

Starting from the root, you have to collect all the coins such that the coins at a node can only be collected if the coins of its ancestors have been already collected.

Coins at `node_i` can be collected in one of the following ways:

  * Collect all the coins, but you will get `coins[i] - k` points. If `coins[i] - k` is negative then you will lose `abs(coins[i] - k)` points.
  * Collect all the coins, but you will get `floor(coins[i] / 2)` points. If this way is used, then for all the `node_j` present in the subtree of `node_i`, `coins[j]` will get reduced to `floor(coins[j] / 2)`.



Return _the**maximum points** you can get after collecting the coins from **all** the tree nodes._

**Example 1:**

![](../java/images/lc_2920_maximum_points_after_collecting_coins_from_all_nodes_img1.png)
    
    
    **Input:** edges = [[0,1],[1,2],[2,3]], coins = [10,10,3,3], k = 5
    **Output:** 11                        
    **Explanation:** 
    Collect all the coins from node 0 using the first way. Total points = 10 - 5 = 5.
    Collect all the coins from node 1 using the first way. Total points = 5 + (10 - 5) = 10.
    Collect all the coins from node 2 using the second way so coins left at node 3 will be floor(3 / 2) = 1. Total points = 10 + floor(3 / 2) = 11.
    Collect all the coins from node 3 using the second way. Total points = 11 + floor(1 / 2) = 11.
    It can be shown that the maximum points we can get after collecting coins from all the nodes is 11. 
    

**Example 2:**

**![](../java/images/lc_2920_maximum_points_after_collecting_coins_from_all_nodes_img2.png)**
    
    
    **Input:** edges = [[0,1],[0,2]], coins = [8,4,4], k = 0
    **Output:** 16
    **Explanation:** 
    Coins will be collected from all the nodes using the first way. Therefore, total points = (8 - 0) + (4 - 0) + (4 - 0) = 16.
    

**Constraints:**

  * `n == coins.length`
  * `2 <= n <= 10^5`
  * `0 <= coins[i] <= 10^4`
  * `edges.length == n - 1`
  * `0 <= edges[i][0], edges[i][1] < n`
  * `0 <= k <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1_test.py`](../../../../../../test/python/trees/lc_2920_maximum_points_after_collecting_coins_from_all_nodes/Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1_test.py) · [`Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2_test.py`](../../../../../../test/python/trees/lc_2920_maximum_points_after_collecting_coins_from_all_nodes/Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2_test.py)

### 🐍 Python 1: Graph + Matrix [EXPLAINED] — [`Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1.py`](./Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1.py)

#### 📝 Explanation

**Intuition**

Maximize the points we can get from traversing the tree, considering that we have some restrictions on the depth we can go. The tree is represented as nodes, and each node has a certain amount of coins. I’ll traverse the tree using depth-first search (DFS), where I’ll calculate the maximum points at each level while managing how many steps I can take. The recursive solution uses dynamic programming to remember results from previously computed states to avoid recalculating them.

**Approach**

Create a recursive function to explore the tree, where I calculate two possible scenarios for each node: one where I visit the child node with a certain depth increase and another where I visit without increasing the depth, keeping track of the best result. I use a dictionary to store the adjacency list of the tree and an array for the visited nodes to prevent re-exploration. A 2D dynamic programming array (dp) stores the results for each node at each depth.

**Complexity**

- Time complexity:
O(N * F), where N is the number of nodes and F is the maximum depth of the recursion (which is 15 in this case). This is because we’re performing DFS with memoization to avoid recalculating previously visited states.

- Space complexity:
O(N * F) for the dp array and the recursion stack, where N is the number of nodes and F is the maximum depth (15).

_Explanation source: [original post](https://leetcode.com/problems/maximum-points-after-collecting-coins-from-all-nodes/solutions/6286222/)_

```python
class Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1:
    def __init__(self):
        self.dp = None

    def ch(self, h, i, k, f, v, c):
        if f >= 15:
            return 0
        if self.dp[i][f] is not None:
            return self.dp[i][f]
        v[i] = 1
        a = c[i] // (1 << f)
        b = c[i] // (1 << (f - 1)) - k
        for j in h.get(i, []):
            if v[j] == 0:
                a += self.ch(h, j, k, f + 1, v, c)
        for j in h.get(i, []):
            if v[j] == 0:
                b += self.ch(h, j, k, f, v, c)
        v[i] = 0
        self.dp[i][f] = max(a, b)
        return self.dp[i][f]

    def maximumPoints(self, edges, coins, k):
        h = {}
        for a in edges:
            if a[0] not in h:
                h[a[0]] = []
            if a[1] not in h:
                h[a[1]] = []
            h[a[0]].append(a[1])
            h[a[1]].append(a[0])

        self.dp = [[None] * 15 for _ in range(len(h))]
        v = [0] * len(h)
        return self.ch(h, 0, k, 1, v, coins)
```

### 🐍 Python 2: Dynamic Programming O(N) — [`Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2.py`](./Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2.py)

#### 📝 Explanation

**Intuition**

Dynamic programing with memo. Compress third state with max cap of 15 as after 15 value will be zero

**Complexity**

- Time complexity:
O(N)

_Explanation source: [original post](https://leetcode.com/problems/maximum-points-after-collecting-coins-from-all-nodes/solutions/7654881/)_

```python
class Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2:
    def maximumPoints(self, edges: List[List[int]], coins: List[int], k: int) -> int:
        graph = defaultdict(list)

        for u, v in edges:
            graph[u].append(v)
            graph[v].append(u)

        memo = {}

        def dfs(root, parent, div):

            if (root, parent, div) in memo:
                return memo[(root, parent, div)]

            value = coins[root]
            t = 0

            while value > 0 and t < div:
                value = value // 2
                t += 1

            f = value // 2 

            s = value - k

            for node in graph[root]:
                if node == parent:
                    continue

                s += dfs(node, root, div)
                f += dfs(node, root, min(div + 1, 15))

            max_s = max(f, s)

            memo[(root, parent, div)] = max_s

            return max_s

        return dfs(0, -1, 0)
```
