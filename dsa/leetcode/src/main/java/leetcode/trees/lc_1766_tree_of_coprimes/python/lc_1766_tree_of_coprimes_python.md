[← Back to Trees & Tries](../../README.md)

# 🧩 #1766 — Tree of Coprimes (Python)

## 📖 Problem Statement

There is a tree (i.e., a connected, undirected graph that has no cycles) consisting of `n` nodes numbered from `0` to `n - 1` and exactly `n - 1` edges. Each node has a value associated with it, and the **root** of the tree is node `0`.

To represent this tree, you are given an integer array `nums` and a 2D array `edges`. Each `nums[i]` represents the `i^th` node's value, and each `edges[j] = [u_j, v_j]` represents an edge between nodes `u_j` and `v_j` in the tree.

Two values `x` and `y` are **coprime** if `gcd(x, y) == 1` where `gcd(x, y)` is the **greatest common divisor** of `x` and `y`.

An ancestor of a node `i` is any other node on the shortest path from node `i` to the **root**. A node is **not** considered an ancestor of itself.

Return _an array_`ans` _of size_`n`, _where_`ans[i]`_is the closest ancestor to node_`i` _such that_`nums[i]` _and_`nums[ans[i]]` are **coprime** , or `-1` _if there is no such ancestor_.

**Example 1:**

**![](../java/images/lc_1766_tree_of_coprimes_img1.png)**
    
    
    **Input:** nums = [2,3,3,2], edges = [[0,1],[1,2],[1,3]]
    **Output:** [-1,0,0,1]
    **Explanation:** In the above figure, each node's value is in parentheses.
    - Node 0 has no coprime ancestors.
    - Node 1 has only one ancestor, node 0. Their values are coprime (gcd(2,3) == 1).
    - Node 2 has two ancestors, nodes 1 and 0. Node 1's value is not coprime (gcd(3,3) == 3), but node 0's
      value is (gcd(2,3) == 1), so node 0 is the closest valid ancestor.
    - Node 3 has two ancestors, nodes 1 and 0. It is coprime with node 1 (gcd(3,2) == 1), so node 1 is its
      closest valid ancestor.
    

**Example 2:**

![](../java/images/lc_1766_tree_of_coprimes_img2.png)
    
    
    **Input:** nums = [5,6,10,2,3,6,15], edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]]
    **Output:** [-1,0,-1,0,0,0,-1]
    

**Constraints:**

  * `nums.length == n`
  * `1 <= nums[i] <= 50`
  * `1 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[j].length == 2`
  * `0 <= u_j, v_j < n`
  * `u_j != v_j`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1766_TreeOfCoprimes_Approach1_test.py`](../../../../../../test/python/trees/lc_1766_tree_of_coprimes/Solution1766_TreeOfCoprimes_Approach1_test.py) · [`Solution1766_TreeOfCoprimes_Approach2_test.py`](../../../../../../test/python/trees/lc_1766_tree_of_coprimes/Solution1766_TreeOfCoprimes_Approach2_test.py) · [`Solution1766_TreeOfCoprimes_Approach3_test.py`](../../../../../../test/python/trees/lc_1766_tree_of_coprimes/Solution1766_TreeOfCoprimes_Approach3_test.py)

### 🐍 Python 1: Tree of Coprimes — DFS & Number Theory (GCD) Optimization for Ancestor Queries. — [`Solution1766_TreeOfCoprimes_Approach1.py`](./Solution1766_TreeOfCoprimes_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/tree-of-coprimes/solutions/8132792/)_

```python
class Solution1766_TreeOfCoprimes_Approach1:
    def getCoprimes(self, nums: List[int], edges: List[List[int]]) -> List[int]:
        n = len(nums)

        adj = [[] for i in range(n)]
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)


        ans = [-1 for i in range(n)] 
        depth = [0 for i in range(n)] 
        ancestorByValue = [-1 for _ in range(51)]

        def dfs(node, prev, dep):
            depth[node] = dep

            t = float("inf")
            for i in range(1, 51):
                if math.gcd(i, nums[node]) == 1:
                    if ancestorByValue[i] != -1:
                        diff = depth[node] - depth[ancestorByValue[i]]
                        if diff < t:
                            ans[node] = ancestorByValue[i]
                            t = diff

            prev_state = ancestorByValue[nums[node]]
            ancestorByValue[nums[node]] = node

            for v in adj[node]:
                if (v != prev):
                    dfs(v, node, dep + 1)

            ancestorByValue[nums[node]] = prev_state

        dfs(0, 0 ,0)
        return ans
```

### 🐍 Python 2: Python (Simple DFS) — [`Solution1766_TreeOfCoprimes_Approach2.py`](./Solution1766_TreeOfCoprimes_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/tree-of-coprimes/solutions/7522899/)_

```python
class Solution1766_TreeOfCoprimes_Approach2:
    def getCoprimes(self, nums, edges):
        n = len(nums)

        graph, parent = defaultdict(list), defaultdict(int)

        for u,v in edges:
            graph[u].append(v)
            graph[v].append(u)


        parent[0] = -1 

        def function(node,par):
            for neighbor in graph[node]:
                if neighbor != par:
                    parent[neighbor] = node 
                    function(neighbor,node)

        function(0,-1)


        dict1 = {}

        def kunction(node,node_value):
            if node == -1:
                return -1 

            if (node,node_value) in dict1:
                return dict1[(node,node_value)]

            p = parent[node]

            if math.gcd(nums[p],node_value) == 1:
                return p 

            dict1[(node,node_value)] = kunction(p,node_value)

            return dict1[(node,node_value)]

        return [kunction(i,nums[i]) for i in range(n)]
```

### 🐍 Python 3: Python Hard — [`Solution1766_TreeOfCoprimes_Approach3.py`](./Solution1766_TreeOfCoprimes_Approach3.py)

```python
class Solution1766_TreeOfCoprimes_Approach3:
    def getCoprimes(self, nums: List[int], edges: List[List[int]]) -> List[int]:
        '''
        1 <= nums[i] <= 50

        probably rerooting

        we can precompute if there are no coprime

        TREE IS ROOTED AT 0

        must be an ancestor

        we can brute force this

        since  1 <= nums[i] <= 50, e can keep track of only closest ancestor for each node

        use bitmask

        '''
        N = len(nums)
        ans = [-1] * N
        lookup = defaultdict(list)
        for u, v in edges:
            lookup[u].append(v)
            lookup[v].append(u)



        vals = {}
        INF = 10 ** 10

        def dfs(u, prev, level):
            u_val = nums[u]

            mx_pos = -1
            res = -1
            for val, (node, pos) in vals.items():
                if gcd(u_val, val) == 1:
                    if mx_pos < pos:
                        mx_pos = pos
                        res = node


            ans[u] = res


            place_holder = None

            if u_val in vals:
                place_holder = vals[u_val]


            vals[u_val] = (u, level)


            for v in lookup[u]:
                if v == prev:
                    continue

                dfs(v, u, level + 1)

            if place_holder != None:
                vals[u_val] = place_holder
            else:
                del vals[u_val]




        dfs(0, -1, 0)
        return ans















        return ans
```
