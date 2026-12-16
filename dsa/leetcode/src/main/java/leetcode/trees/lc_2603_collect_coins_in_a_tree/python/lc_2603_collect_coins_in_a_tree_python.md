[← Back to Trees & Tries](../../README.md)

# 🧩 #2603 — Collect Coins in a Tree (Python)

## 📖 Problem Statement

There exists an undirected and unrooted tree with `n` nodes indexed from `0` to `n - 1`. You are given an integer `n` and a 2D integer array edges of length `n - 1`, where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree. You are also given an array `coins` of size `n` where `coins[i]` can be either `0` or `1`, where `1` indicates the presence of a coin in the vertex `i`.

Initially, you choose to start at any vertex in the tree. Then, you can perform the following operations any number of times: 

  * Collect all the coins that are at a distance of at most `2` from the current vertex, or
  * Move to any adjacent vertex in the tree.



Find _the minimum number of edges you need to go through to collect all the coins and go back to the initial vertex_.

Note that if you pass an edge several times, you need to count it into the answer several times.

**Example 1:**

![](../java/images/lc_2603_collect_coins_in_a_tree_img1.png)
    
    
    **Input:** coins = [1,0,0,0,0,1], edges = [[0,1],[1,2],[2,3],[3,4],[4,5]]
    **Output:** 2
    **Explanation:** Start at vertex 2, collect the coin at vertex 0, move to vertex 3, collect the coin at vertex 5 then move back to vertex 2.
    

**Example 2:**

![](../java/images/lc_2603_collect_coins_in_a_tree_img2.png)
    
    
    **Input:** coins = [0,0,0,1,1,0,0,1], edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[5,6],[5,7]]
    **Output:** 2
    **Explanation:** Start at vertex 0, collect the coins at vertices 4 and 3, move to vertex 2,  collect the coin at vertex 7, then move back to vertex 0.
    

**Constraints:**

  * `n == coins.length`
  * `1 <= n <= 3 * 10^4`
  * `0 <= coins[i] <= 1`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * `edges` represents a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2603_CollectCoinsInATree_Approach1_test.py`](../../../../../../test/python/trees/lc_2603_collect_coins_in_a_tree/Solution2603_CollectCoinsInATree_Approach1_test.py) · [`Solution2603_CollectCoinsInATree_Approach2_test.py`](../../../../../../test/python/trees/lc_2603_collect_coins_in_a_tree/Solution2603_CollectCoinsInATree_Approach2_test.py) · [`Solution2603_CollectCoinsInATree_Approach3_test.py`](../../../../../../test/python/trees/lc_2603_collect_coins_in_a_tree/Solution2603_CollectCoinsInATree_Approach3_test.py)

### 🐍 Python 1: Easy O(n) Solution using Topological Pruning — [`Solution2603_CollectCoinsInATree_Approach1.py`](./Solution2603_CollectCoinsInATree_Approach1.py)

#### 📝 Explanation

**Intuition**

1. The leaf nodes with no coins can be removed since we don't want to traverse them because they're useless.
2. **Phase 1:** We prune all the leaf nodes with `coins[i] == 0`.
3. **Phase 2:** We delete all the leaf nodes i.e. nodes with `degree == 1`. We do this 2 times
4. What we're left with is the edges we'd be traversing.
5. We return `2 * edges.`

---

**Approach $$(Topological$$ $$Pruning)$$**

**Phase 1 - Prune all coinless leaves**
    •   A leaf with 0 coin can never help collect anything beyond itself (it has nothing), so you’d never pay to enter that edge.
    •   Repeatedly delete such leaves; this can turn their neighbors into new coinless leaves—keep peeling.
    •   $$Result:$$ the core subtree that connects all coin nodes (if no coins → answer is 0).  ￼

**Phase 2 - Trim two layers for distance-2 collection**
    •   After Phase 1, every remaining leaf has a coin.
    •   Because you can collect coins at $$distance ≤ 2$$, you don’t need to traverse edges that only serve those leaves and their immediate parents.
    •   $$Operationally:$$ remove all leaves (1st layer); then from the new leaves, remove again (2nd layer).
    •   These two trims simulate “we’ll stand somewhere inside and collect those coins from up to 2 hops away”, so those outer edges never need walking.  ￼

**Phase 3 - Count the edges that survive**
    •   What’s left are edges you truly must traverse (go and return) to access interior nodes from which you perform the distance-2 collects.
    •   `Minimum traversals = 2 × (remaining edges)`.
    •   If nothing remains, the answer is 0.  ￼

---

**Complexity**

- Time complexity: $O(n)$

- Space complexity: $O(n)$

---

_Explanation source: [original post](https://leetcode.com/problems/collect-coins-in-a-tree/solutions/7305908/)_

```python
from collections import deque
class Solution2603_CollectCoinsInATree_Approach1:
    def collectTheCoins(self, coins: List[int], edges: List[List[int]]) -> int:
        n = len(coins)
        adj = [set() for _ in range(n)]
        deg = [0] * n

        for u, v in edges:
            adj[u].add(v)
            adj[v].add(u)
            deg[u] += 1
            deg[v] += 1

        # Phase 1: prune all the leaves with no coins
        q = deque(i for i in range(n) if coins[i] == 0 and deg[i] == 1)

        while q:
            u = q.popleft()
            if deg[u] == 0:
                continue
            for vertex in adj[u]:
                adj[vertex].remove(u)
                deg[vertex] -= 1
                if deg[vertex] == 1 and coins[vertex] == 0:
                    q.append(vertex)
            adj[u].clear()
            deg[u] = 0

        # Phase 2: remove all the leaves will depth of 2
        for _ in range(2):
            leaves = [i for i in range(n) if deg[i] == 1]
            for u in leaves:
                for v in list(adj[u]):
                    adj[v].remove(u)
                    deg[v] -= 1
                adj[u].clear()
                deg[u] = 0


        # Phase 3: count the edges that have deg > 0
        remaining = 0
        for u, v in edges:
            if deg[u] > 0 and deg[v] > 0:
                remaining += 1

        return 2 * remaining
```

### 🐍 Python 2: Best solution with simple logic  — [`Solution2603_CollectCoinsInATree_Approach2.py`](./Solution2603_CollectCoinsInATree_Approach2.py)

#### 📝 Explanation

---

**🧠 **Intuition (READ THE FIRST PART TO UNDERSTAND)**

Imagine you have a **tree made of roads** and **villages**.
Some villages have **coins**, and others are **empty**.

You want to **collect all the coins** and come back home,
but you don’t want to walk on useless roads that lead to **empty dead ends**.

So what do you do?

1. First, you look at all the **end villages** (the ones that connect to only one road — the leaves).
   If that village has **no coins**, you cut that road off. 🚫
2. You keep doing this again and again — every time you remove one empty leaf, a new leaf might appear — keep peeling until only villages that help reach a coin remain. 🍂
3. Now, to collect coins, you’ll walk down and come back — so you remove **two more layers** of villages at the ends, because you don’t need to actually stop at the last few ends; you just go near enough to grab the coin. 🚶‍♂️💰🚶‍♀️
4. Whatever roads are **left**, those are the **minimum roads** you’ll actually have to travel to get all coins and return home.

---

It’s just like **peeling an onion** 🧅 — you peel away useless outer layers until only the part with coins (the important middle) is left!

---

**🧩 **Intuition**

The problem is about finding the *minimum time* to collect all the coins in a tree and return to the starting point.
A tree has no cycles, so the only way to reduce travel is by **removing useless branches** — parts of the tree that don’t contain coins or are too far away from coins.
Think of it as **peeling off the tree layer by layer** until only the meaningful structure that leads to coins remains.

---

**⚙️ **Approach**

1. **Build the graph** using adjacency lists and count each node’s degree (number of connected edges).
2. **Remove leaf nodes with no coins**:

   * Any leaf node (degree = 1) that doesn’t contain a coin can never help in collecting coins, so we remove it.
   * Keep removing such leaves until none remain (some inner nodes might become leaves as we remove others).
3. **Peel two more layers**:

   * Even after removing useless leaves, the collector must travel up to 2 edges away from the coins (one to reach the coin and one to return).
   * So we remove two more layers of leaf nodes to simulate this “out and back” travel distance.
4. **Count remaining edges**:

   * The remaining edges represent the minimum part of the tree that must be traversed twice (go and return).
   * Thus, the answer is simply twice the count of remaining edges.

---

**⏰ **Complexity**

* **Time Complexity:**
  ( O(n) ) — Each node and edge is processed a constant number of times during the BFS peeling steps.

* **Space Complexity:**
  ( O(n) ) — For storing the graph, degree list, and BFS queue.

---

**✅ **Code**

---

_Explanation source: [original post](https://leetcode.com/problems/collect-coins-in-a-tree/solutions/7275730/)_

```python
from collections import defaultdict, deque

class Solution2603_CollectCoinsInATree_Approach2:
    def collectTheCoins(self, coins: List[int], edges: List[List[int]]) -> int:

        n = len(coins)                    
        graph = defaultdict(list)
        degree = [0] * n

        # Step 1: build adjacency list
        for u, v in edges:
            graph[u].append(v)
            graph[v].append(u)

        # Step 2: count degree of each node
        for i in range(n):
            degree[i] = len(graph[i])

        # Step 3: remove all leaf nodes with no coins
        q = deque()
        for i in range(n):
            if degree[i] == 1 and coins[i] == 0:
                q.append(i)

        while q:
            leaf = q.popleft()
            degree[leaf] = 0                     
            for nei in graph[leaf]:
                degree[nei] -= 1
                if degree[nei] == 1 and coins[nei] == 0:   
                    q.append(nei)

        # Step 4: peel two more layers (simulate collecting coins)
        q = deque()
        for i in range(n):
            if degree[i] == 1:
                q.append(i)

        round = 0
        while q and round < 2:
            leafcount = len(q)
            for _ in range(leafcount):
                leaf = q.popleft()
                degree[leaf] = 0
                for nei in graph[leaf]:
                    if degree[nei] > 0:
                        degree[nei] -= 1
                        if degree[nei] == 1:
                            q.append(nei)
            round += 1

        # Step 5: count remaining edges (each edge counted twice)
        res = 0
        for u in range(n):
            if degree[u] > 0:
                for v in graph[u]:
                    if degree[v] > 0:
                        res += 1

        return res
```

### 🐍 Python 3: O(n) reroot DP NO AI — [`Solution2603_CollectCoinsInATree_Approach3.py`](./Solution2603_CollectCoinsInATree_Approach3.py)

```python
# TEMPLATE BY ISHAAN AGRAWAL, github: ishaanbuildsthings
# edgeList = [[a, b], [c, d], ...]
# roots the tree at `root` (any node id) and returns `children`, sized to fit the largest label
# 0-indexed input -> children goes up to children[n-1]; 1-indexed -> up to children[n], children[0] empty and unused
def edgeListToTree(edgeList, root):
    size = max(max(a, b) for a, b in edgeList) + 1
    edgeMap = [[] for _ in range(size)]
    for a, b in edgeList:
        edgeMap[a].append(b)
        edgeMap[b].append(a)
    children = [[] for _ in range(size)]
    parent = [-1] * size
    stack = [root]
    while stack:
        node = stack.pop()
        for adj in edgeMap[node]:
            if adj == parent[node]:
                continue
            parent[adj] = node
            children[node].append(adj)
            stack.append(adj)
    return children

class Solution2603_CollectCoinsInATree_Approach3:
    def collectTheCoins(self, coins: List[int], edges: List[List[int]]) -> int:
        if not edges:
            return 0
        children = edgeListToTree(edges, 0)
        n = len(coins)

        # farthest coin inside node's subtree, measured from node (top two, by child)
        far1 = [-inf] * n
        child1 = [None] * n
        far2 = [-inf] * n

        def dfs1(node):
            if coins[node]:
                far1[node] = 0
            for child in children[node]:
                dfs1(child)
                candidate = far1[child] + 1
                # new farthest
                if candidate > far1[node]:
                    far2[node] = far1[node]
                    far1[node] = candidate
                    child1[node] = child
                # improves second farthest
                elif candidate > far2[node]:
                    far2[node] = candidate

        dfs1(0)

        # farthest coin outside node's subtree, measured from node
        up = [-inf] * n
        res = 0

        def dfs2(node):
            nonlocal res
            for child in children[node]:
                # farthest coin on the parent's side of this edge, measured from the parent
                if child1[node] != child:
                    parentSide = max(up[node], far1[node])
                else:
                    parentSide = max(up[node], far2[node])

                # farthest coin on each side, measured from the node across the edge
                childSideFromParent = far1[child] + 1
                parentSideFromChild = parentSide + 1

                # skip if either side can be collected without crossing
                canSkip = childSideFromParent <= 2 or parentSideFromChild <= 2
                if not canSkip:
                    res += 1

                up[child] = 1 + parentSide
                dfs2(child)

        dfs2(0)

        return 2 * res
```
