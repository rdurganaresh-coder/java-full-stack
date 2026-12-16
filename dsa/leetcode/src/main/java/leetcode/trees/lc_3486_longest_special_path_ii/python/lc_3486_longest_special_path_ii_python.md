[← Back to Trees & Tries](../../README.md)

# 🧩 #3486 — Longest Special Path II (Python)

## 📖 Problem Statement

You are given an undirected tree rooted at node `0`, with `n` nodes numbered from `0` to `n - 1`. This is represented by a 2D array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, length_i]` indicates an edge between nodes `u_i` and `v_i` with length `length_i`. You are also given an integer array `nums`, where `nums[i]` represents the value at node `i`.

A **special path** is defined as a **downward** path from an ancestor node to a descendant node in which all node values are **distinct** , except for **at most** one value that may appear twice.

Return an array `result` of size 2, where `result[0]` is the **length** of the **longest** special path, and `result[1]` is the **minimum** number of nodes in all _possible_ **longest** special paths.

**Example 1:**

**Input:** edges = [[0,1,1],[1,2,3],[1,3,1],[2,4,6],[4,7,2],[3,5,2],[3,6,5],[6,8,3]], nums = [1,1,0,3,1,2,1,1,0]

**Output:** [9,3]

**Explanation:**

In the image below, nodes are colored by their corresponding values in `nums`.

![](../java/images/lc_3486_longest_special_path_ii_img1.png)

The longest special paths are `1 -> 2 -> 4` and `1 -> 3 -> 6 -> 8`, both having a length of 9. The minimum number of nodes across all longest special paths is 3.

**Example 2:**

**Input:** edges = [[1,0,3],[0,2,4],[0,3,5]], nums = [1,1,0,2]

**Output:** [5,2]

**Explanation:**

![](../java/images/lc_3486_longest_special_path_ii_img2.png)

The longest path is `0 -> 3` consisting of 2 nodes with a length of 5.

**Constraints:**

  * `2 <= n <= 5 * 10^4`
  * `edges.length == n - 1`
  * `edges[i].length == 3`
  * `0 <= u_i, v_i < n`
  * `1 <= length_i <= 10^3`
  * `nums.length == n`
  * `0 <= nums[i] <= 5 * 10^4`
  * The input is generated such that `edges` represents a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3486_LongestSpecialPathIi_Approach1_test.py`](../../../../../../test/python/trees/lc_3486_longest_special_path_ii/Solution3486_LongestSpecialPathIi_Approach1_test.py) · [`Solution3486_LongestSpecialPathIi_Approach2_test.py`](../../../../../../test/python/trees/lc_3486_longest_special_path_ii/Solution3486_LongestSpecialPathIi_Approach2_test.py) · [`Solution3486_LongestSpecialPathIi_Approach3_test.py`](../../../../../../test/python/trees/lc_3486_longest_special_path_ii/Solution3486_LongestSpecialPathIi_Approach3_test.py)

### 🐍 Python 1: Sliding window in dfs, Second max limit. Python3 — [`Solution3486_LongestSpecialPathIi_Approach1.py`](./Solution3486_LongestSpecialPathIi_Approach1.py)

#### 📝 Explanation

**Approach**

Consider second max limit for last occurance of nums[node].

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/longest-special-path-ii/solutions/6539949/)_

```python
class Solution3486_LongestSpecialPathIi_Approach1:
    def longestSpecialPath(self, edges: List[List[int]], nums: List[int]) -> List[int]:
        ans = [0, 1]
        graph = defaultdict(list)
        for a,b,c in edges:
            graph[a].append((b, c))
            graph[b].append((a, c))

        costs = []
        last = defaultdict(lambda: -1)

        def dfs(node, curr_cost, prev, left):
            nonlocal ans
            node_color_index_prev = last.get(nums[node], -1)
            last[nums[node]] = len(costs)
            costs.append(curr_cost)

            ans2=[curr_cost - costs[left[0]], len(costs) - left[0]]
            ans=max(ans,ans2,key=lambda x:[x[0],-x[1]])

            for next_node, next_cost in graph[node]:
                if next_node == prev:
                    continue

                next_left = left
                if last[nums[next_node]] != -1:
                    next_left = left + [last[nums[next_node]] + 1]
                dfs(next_node, curr_cost + next_cost, node, sorted(next_left)[-2:])

            last[nums[node]] = node_color_index_prev
            costs.pop()

        dfs(0, 0, -1, [0,0])
        return ans
```

### 🐍 Python 2: Python Sliding window with DFS — [`Solution3486_LongestSpecialPathIi_Approach2.py`](./Solution3486_LongestSpecialPathIi_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Sliding window with DFS**

**Approach**

<!-- Describe your approach to solving the problem. -->
**Solution very similar to Longest Special Path first one.**

**Now we just need to keep not last allowed index (start), but two (seen). We sort them before every extension and start on the smallest allowed index.**

**When we encounter another duplicate node value, we add it to the seen array and sort it to get 2 biggest allowed start indices (as we are only allowed to have 2 conflicts at most)**

**Complexity**

- Time complexity:
- $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
- $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-special-path-ii/solutions/6552540/)_

```python
class Solution3486_LongestSpecialPathIi_Approach2:
    def longestSpecialPath(self, edges: List[List[int]], nums: List[int]) -> List[int]:
        res = [0, 1]
        graph = defaultdict(list)
        for u,v,cost in edges:
            graph[u].append((v, cost))
            graph[v].append((u, cost))

        curpath = []
        last = defaultdict(lambda: -1)

        def dfs(node, curr_cost, prev,seen):



            lastcolor = last.get(nums[node], -1) 
            last[nums[node]] = len(curpath) 
            curpath.append(curr_cost)



            start = seen[0] #first allowed index

            if curr_cost - curpath[start] > res[0]:
                res[0] = curr_cost - curpath[start]
                res[1] = len(curpath) - start
            elif curr_cost - curpath[start] == res[0]:
                res[1] = min(res[1], len(curpath) - start)


            for next_node, next_cost in graph[node]:
                if next_node == prev:
                    continue

                nextstart = seen 
                if last[nums[next_node]] != -1 and start <= last[nums[next_node]]:
                    nextstart = seen + [last[nums[next_node]] + 1]


                dfs(next_node, curr_cost + next_cost, node, sorted(nextstart)[-2:])

            last[nums[node]] = lastcolor
            curpath.pop()

        dfs(0, 0, -1,[0,0])
        return res
```

### 🐍 Python 3: Python Solution for Longest Special Path in a Tree with Duplicate Handling using DFS & Backtracking — [`Solution3486_LongestSpecialPathIi_Approach3.py`](./Solution3486_LongestSpecialPathIi_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem requires finding the longest special path in a tree where:

- A special path allows at most one duplicate color.
- The goal is to maximize the path length and minimize the number of nodes in case of ties.
**Approach**

1) **Graph Construction**:

- Convert the edges into an adjacency list (path) for efficient traversal.

2) **First DFS (dfs function):**

- Track Depth & Distance:
   - Use depth[] to track node depth and dis[] for cumulative edge weight.
- Handle Duplicate Colors:
    - Use the vis dictionary to track the last occurrence of a color. If a color repeats, store its index in p1[] (parent with the same color).
3) **Second DFS (dfs1 function):**

- Temporary Path Tracking:
Use tmp to keep track of the current path.

- Handling Duplicates:
Use a SortedList (v1) to maintain the deepest node where a  duplicate color was found.

- Choosing Optimal Paths:
For each node, determine the best ancestor to consider in the final path.

- Backtracking:
Properly backtrack by removing nodes from tmp and v1 after processing.

4) **Result Calculation**:

- Iterate over the results (ans) to find the longest path and minimum nodes for tie-breaking.

**Complexity**

- Time complexity:$$O(n log n)$$

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-special-path-ii/solutions/6539770/)_

```python
class Solution3486_LongestSpecialPathIi_Approach3:
    def longestSpecialPath(self, edges: List[List[int]], col: List[int]) -> List[int]:
        n = len(col)
        path = [[] for _ in range(n)]
        for u, v, w in edges:
            path[u].append((v, w))
            path[v].append((u, w))

        inf = 10 ** 5

        depth = [0] * n
        dis = [0] * n

        p1 = [-1] * n

        vis = defaultdict(lambda: -1)

        def dfs(u, p=-1):
            if col[u] in vis:
                p1[u] = vis[col[u]]

            saved = vis[col[u]]
            vis[col[u]] = u

            for v, w in path[u]:
                if v != p:
                    depth[v] = depth[u] + 1
                    dis[v] = dis[u] + w

                    dfs(v, u)

            vis[col[u]] = saved

        depth.append(-1)

        dfs(0)
        tmp = []
        v1 = SortedList()
        ans = []
        def dfs1(u, p=-1):
            tmp.append(u)
            if p1[u] != -1:
                v1.add(depth[p1[u]] * n + p1[u])

            chosen = v1[-2] % n if len(v1) >= 2 else -1
            chosen = tmp[depth[chosen] + 1]
            ans.append((u, chosen))

            for v, w in path[u]:
                if v != p:
                    dfs1(v, u)

            if p1[u] != -1:
                v1.remove(depth[p1[u]] * n + p1[u])
            tmp.pop()

        dfs1(0)

        res = -1
        v = 0
        for x, y in ans:
            if dis[x] - dis[y] > res:
                res = dis[x] - dis[y]
                v = depth[x] - depth[y]
            elif dis[x] - dis[y] == res and depth[x] - depth[y] < v:
                res = dis[x] - dis[y]
                v = depth[x] - depth[y]
        return [res, v + 1]
```
