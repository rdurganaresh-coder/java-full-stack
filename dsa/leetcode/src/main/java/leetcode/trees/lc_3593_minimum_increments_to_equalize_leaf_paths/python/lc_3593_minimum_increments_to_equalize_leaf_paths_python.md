[← Back to Trees & Tries](../../README.md)

# 🧩 #3593 — Minimum Increments to Equalize Leaf Paths (Python)

## 📖 Problem Statement

You are given an integer `n` and an undirected tree rooted at node 0 with `n` nodes numbered from 0 to `n - 1`. This is represented by a 2D array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates an edge from node `u_i` to `v_i` .

Each node `i` has an associated cost given by `cost[i]`, representing the cost to traverse that node.

The **score** of a path is defined as the sum of the costs of all nodes along the path.

Your goal is to make the scores of all **root-to-leaf** paths **equal** by **increasing** the cost of any number of nodes by **any non-negative** amount.

Return the **minimum** number of nodes whose cost must be increased to make all root-to-leaf path scores equal.

**Example 1:**

**Input:** n = 3, edges = [[0,1],[0,2]], cost = [2,1,3]

**Output:** 1

**Explanation:**

![](../java/images/lc_3593_minimum_increments_to_equalize_leaf_paths_img1.png)

There are two root-to-leaf paths:

  * Path `0 → 1` has a score of `2 + 1 = 3`.
  * Path `0 → 2` has a score of `2 + 3 = 5`.



To make all root-to-leaf path scores equal to 5, increase the cost of node 1 by 2.  
Only one node is increased, so the output is 1.

**Example 2:**

**Input:** n = 3, edges = [[0,1],[1,2]], cost = [5,1,4]

**Output:** 0

**Explanation:**

![](../java/images/lc_3593_minimum_increments_to_equalize_leaf_paths_img2.png)

There is only**** one root-to-leaf path:

  * Path `0 → 1 → 2` has a score of `5 + 1 + 4 = 10`.




Since only one root-to-leaf path exists, all path costs are trivially equal, and the output is 0.

**Example 3:**

**Input:** n = 5, edges = [[0,4],[0,1],[1,2],[1,3]], cost = [3,4,1,1,7]

**Output:** 1

**Explanation:**

![](../java/images/lc_3593_minimum_increments_to_equalize_leaf_paths_img3.png)

There are three root-to-leaf paths:

  * Path `0 → 4` has a score of `3 + 7 = 10`.
  * Path `0 → 1 → 2` has a score of `3 + 4 + 1 = 8`.
  * Path `0 → 1 → 3` has a score of `3 + 4 + 1 = 8`.



To make all root-to-leaf path scores equal to 10, increase the cost of node 1 by 2. Thus, the output is 1.

**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i] == [u_i, v_i]`
  * `0 <= u_i, v_i < n`
  * `cost.length == n`
  * `1 <= cost[i] <= 10^9`
  * The input is generated such that `edges` represents a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1_test.py`](../../../../../../test/python/trees/lc_3593_minimum_increments_to_equalize_leaf_paths/Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1_test.py) · [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2_test.py`](../../../../../../test/python/trees/lc_3593_minimum_increments_to_equalize_leaf_paths/Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2_test.py) · [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach3_test.py`](../../../../../../test/python/trees/lc_3593_minimum_increments_to_equalize_leaf_paths/Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach3_test.py)

### 🐍 Python 1: Post-order DFS — [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1.py`](./Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1.py)

```python
class Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1:
    def minIncrease(self, n: int, edges: List[List[int]], cost: List[int]) -> int:
        def dfs(node, parent = None):
            nonlocal need_changes
            max_cost = cost[node]
            max_count = 0
            children = 0
            for nei in adj_list[node]:
                if nei != parent:
                    children += 1
                    cur_cost = cost[node] + dfs(nei, node)
                    if cur_cost > max_cost:
                        max_cost = cur_cost
                        max_count = 1
                    elif cur_cost == max_cost:
                        max_count += 1
                    max_cost = max(max_cost, cur_cost)
            need_changes += children - max_count
            return max_cost

        adj_list = defaultdict(list)
        for u,v in edges:
            adj_list[u].append(v)
            adj_list[v].append(u)
        need_changes = 0
        dfs(0)
        return need_changes
```

### 🐍 Python 2: [Java/C++/Python] Bottom Up DFS || Sorting ( You will be shocked to see the approch ) 🤯😲 — [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2.py`](./Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2.py)

#### 📝 Explanation

**Intuition**

We are given a tree where each node has a cost, and we must make all **root-to-leaf path scores equal** by **only increasing** the cost of nodes.
The **score** of a path is the sum of the costs of the nodes along that path.

Our goal is to find the **minimum number of nodes** whose cost must be increased to achieve equal scores on all root-to-leaf paths.

**Approach**

1. Build the **adjacency list** from the given edges, treating them as **undirected** (bidirectional).
2. Perform a **DFS traversal** from the root (node `0`), and pass down the parent node to avoid revisiting it.
3. At each node:
   - Recurse into child nodes (excluding the parent).
   - Compute the total score of all root-to-leaf paths passing through this node.
   - Find the **maximum** among these scores.
   - Count how many child paths are **not equal** to the maximum. For each such path, we assume some node along the path must be increased to balance it.
4. Accumulate the number of such increases in a global variable `ans`.

**Example**

Input:
n = 3
edges = [[1, 0], [0, 2]]
cost = [2, 1, 3]

Tree:
    0
   / \\
  1   2

Path scores:
- Path 0→1 = 2 + 1 = 3
- Path 0→2 = 2 + 3 = 5

We must increase the cost of node 1 from 1 → 3 to balance both paths.
**Minimum nodes increased = 1**

**Complexity**

- Time complexity:
  $$O(n \log n)$$ — DFS visits every node, and at each node we sort child costs.

- Space complexity:
  $$O(n)$$ — For adjacency list and recursion stack.

_Explanation source: [original post](https://leetcode.com/problems/minimum-increments-to-equalize-leaf-paths/solutions/6881655/)_

```python
class Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2:
    def minIncrease(self, n: int, edges: List[List[int]], cost: List[int]) -> int:

        adj = defaultdict(list)
        for u , v in edges:
            adj[u].append(v)
            adj[v].append(u)


        ans = 0

        def helper(node , parent):
            if len(adj[node]) == 1 and node != 0:
                return cost[node]

            cur = cost[node]
            nonlocal ans
            temp =[]

            for nei in adj[node]:
                if nei != parent:
                    temp.append(helper(nei, node) + cur)

            temp.sort()
            not_max = 0
            for x in temp:
                if x != temp[-1]:
                    not_max += 1
                else:
                    break

            ans += not_max

            return temp[-1]

        helper(0 , -1)   
        return ans
```

### 🐍 Python 3: DFS. One pass. Simple solution — [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach3.py`](./Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach3.py)

```python
class Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach3:
    def minIncrease(self, n: int, edges: List[List[int]], cost: List[int]) -> int:

        graph = [[] for _ in range(n)]
        for u, v in edges:
            graph[u].append(v)
            graph[v].append(u)


        def dfs(node, parent):
            nonlocal ans
            cnt_max_cost, max_cost = 0, 0
            for neighbor in graph[node]:
                if neighbor != parent:
                    cost_neighbor = dfs(neighbor, node)
                    if cost_neighbor > max_cost:
                        max_cost = cost_neighbor
                        cnt_max_cost = 1
                    elif cost_neighbor == max_cost:
                        cnt_max_cost += 1
            ans += len(graph[node]) - cnt_max_cost - 1
            return max_cost + cost[node]

        ans = 1
        dfs(0, -1)
        return ans
```
