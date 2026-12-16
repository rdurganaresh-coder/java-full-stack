[← Back to Trees & Tries](../../README.md)

# 🧩 #3373 — Maximize the Number of Target Nodes After Connecting Trees II (Python)

## 📖 Problem Statement

There exist two **undirected** trees with `n` and `m` nodes, labeled from `[0, n - 1]` and `[0, m - 1]`, respectively.

You are given two 2D integer arrays `edges1` and `edges2` of lengths `n - 1` and `m - 1`, respectively, where `edges1[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the first tree and `edges2[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i` in the second tree.

Node `u` is **target** to node `v` if the number of edges on the path from `u` to `v` is even. **Note** that a node is _always_ **target** to itself.

Return an array of `n` integers `answer`, where `answer[i]` is the **maximum** possible number of nodes that are **target** to node `i` of the first tree if you had to connect one node from the first tree to another node in the second tree.

**Note** that queries are independent from each other. That is, for every query you will remove the added edge before proceeding to the next query.

**Example 1:**

**Input:** edges1 = [[0,1],[0,2],[2,3],[2,4]], edges2 = [[0,1],[0,2],[0,3],[2,7],[1,4],[4,5],[4,6]]

**Output:** [8,7,7,8,8]

**Explanation:**

  * For `i = 0`, connect node 0 from the first tree to node 0 from the second tree.
  * For `i = 1`, connect node 1 from the first tree to node 4 from the second tree.
  * For `i = 2`, connect node 2 from the first tree to node 7 from the second tree.
  * For `i = 3`, connect node 3 from the first tree to node 0 from the second tree.
  * For `i = 4`, connect node 4 from the first tree to node 4 from the second tree.

![](../java/images/lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii_img1.png)

**Example 2:**

**Input:** edges1 = [[0,1],[0,2],[0,3],[0,4]], edges2 = [[0,1],[1,2],[2,3]]

**Output:** [3,6,6,6,6]

**Explanation:**

For every `i`, connect node `i` of the first tree with any node of the second tree.

![](../java/images/lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii_img2.png)

**Constraints:**

  * `2 <= n, m <= 10^5`
  * `edges1.length == n - 1`
  * `edges2.length == m - 1`
  * `edges1[i].length == edges2[i].length == 2`
  * `edges1[i] = [a_i, b_i]`
  * `0 <= a_i, b_i < n`
  * `edges2[i] = [u_i, v_i]`
  * `0 <= u_i, v_i < m`
  * The input is generated such that `edges1` and `edges2` represent valid trees.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1_test.py`](../../../../../../test/python/trees/lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii/Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1_test.py) · [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach2_test.py`](../../../../../../test/python/trees/lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii/Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach2_test.py) · [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach3_test.py`](../../../../../../test/python/trees/lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii/Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1.py`](./Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1.py)

```python
class Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1:
    def maxTargetNodes(
        self, edges1: List[List[int]], edges2: List[List[int]]
    ) -> List[int]:
        def dfs(node, parent, depth, children, color):
            res = 1 - depth % 2
            color[node] = depth % 2
            for child in children[node]:
                if child == parent:
                    continue
                res += dfs(child, node, depth + 1, children, color)
            return res

        def build(edges, color):
            n = len(edges) + 1
            children = [[] for _ in range(n)]
            for u, v in edges:
                children[u].append(v)
                children[v].append(u)
            res = dfs(0, -1, 0, children, color)
            return [res, n - res]

        n = len(edges1) + 1
        m = len(edges2) + 1
        color1 = [0] * n
        color2 = [0] * m
        count1 = build(edges1, color1)
        count2 = build(edges2, color2)
        res = [0] * n
        for i in range(n):
            res[i] = count1[color1[i]] + max(count2[0], count2[1])
        return res
```

### 🐍 Python 2: Python3 || queue  || T/S: 99% / 99% — [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach2.py`](./Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach2.py)

#### 📝 Explanation

[https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-ii/submissions/1468748195/](https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-ii/submissions/1468748195/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `n1 + n2`.

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-ii/solutions/6106420/)_

```python
class Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach2:
    def maxTargetNodes(self, edges1: List[List[int]], edges2: List[List[int]]) -> List[int]:

        def find_even(edges: list, n: int) -> list:

            graph = [[] for _ in range(n)]  # store node parity: even (True)/ odd (False)
            queue = deque([(0, -1, True)])  # (node, parent, is_even)
            evens = [False] * n

            for u, v in edges:
                graph[u].append(v)
                graph[v].append(u)

            while queue:
                node, parent, is_even = queue.popleft()
                evens[node] = is_even

                for child in graph[node]:
                    if child == parent: continue
                    queue.append((child, node, not is_even))

            return evens

        n1, n2 = len(edges1) + 1, len(edges2) + 1
        evens1, evens2 = find_even(edges1, n1), find_even(edges2, n2)
        sm1, sm2 = sum(evens1), sum(evens2)

        mx = max(sm2, n2 - sm2)

        # Calculate the result
        ans = [mx + (sm1 if even else n1 - sm1) for even in evens1]

        return ans
```

### 🐍 Python 3: DFS/BFS with parity bitset|beats 100% — [`Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach3.py`](./Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Tree is a partite graph which means the vertices can be colored with 2 colors such that every vertex  & its any adjacent vertex do not share the same color.

The provided solutions( both BFS & DFS) using parent-argument, if changing into visited-arguement can solve more general case when the graph is partite with cycles.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn the English subtitles if necessary]
1. If C-version queue is in use, global variables is given for implementation

2. Define `build_adj(const vector<vector<int>>& edges,  vector<vector<int>>& adj)` to build up adjacnency list for the corresponding tree
3. Define `int bfs(bitset<100001>& mod2, const vector<vector<int>>& adj)`  as follows

4. Or define dfs in the recursive way.
4. In the  `vector<int> maxTargetNodes(vector<vector<int>>& edges1, vector<vector<int>>& edges2)`  set up `n=edges1.size()+1, m=edges2.size()+1`
5. Declare 2D vectors `vector<vector<int>> adj1(n), adj2(m)`
6. For tree1 declare `bitset<100001> mod2=0`
7.  Apply `build_adj` to `edges1, edges2` to obtain the output for `adj1, adj2`
8. Apply `bfs` for `y=bfs( mod2, adj2), x=bfs( mod2, adj1)`
9. Declare `ans(n)` as int vector
10. let `cnt2=max(y, m-y)`
11. There are only 2 choices  for any `ans[i]`; set 2-elemented array `int cnt[2]={(n-x)+cnt2, x+cnt2}`
12.  `ans[i]=cnt[mod2[i]]` for i=1,...,n-1
13.  return `ans`
**DFS |271ms beats 97.96%|Python 431ms**

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n+m)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n+m)$
**Code|BFS 123ms beats 100%**

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-ii/solutions/6791084/)_

```python
class Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach3:
    def maxTargetNodes(self, edges1: List[List[int]], edges2: List[List[int]]) -> List[int]:
        n, m=len(edges1)+1, len(edges2)+1
        adj1=[[] for _ in range(n)]
        adj2=[[] for _ in range(m)]
        mod2=[False]*n

        def build_adj(edges, adj):
            for u, v in edges:
                adj[u].append(v)
                adj[v].append(u)
        def dfs(i, parent, isEven, adj):
            cnt=isEven
            mod2[i]=isEven
            for j in adj[i]:
                if j==parent: continue
                cnt+=dfs(j, i, not isEven, adj)
            return cnt
        def dfs0(i, parent, isEven, adj):
            cnt=isEven
            for j in adj[i]:
                if j==parent: continue
                cnt+=dfs0(j, i, not isEven, adj)
            return cnt
        build_adj(edges1, adj1)
        build_adj(edges2, adj2)
        y=dfs0(0, -1, True, adj2)
        x=dfs(0, -1, True, adj1)

        cnt2=max(y, m-y)
        cnt=((n-x)+cnt2, x+cnt2)
        return [cnt[b] for b in mod2]
```
