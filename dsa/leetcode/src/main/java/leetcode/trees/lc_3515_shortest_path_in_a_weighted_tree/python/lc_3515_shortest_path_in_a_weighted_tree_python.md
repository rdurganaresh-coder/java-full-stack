[← Back to Trees & Tries](../../README.md)

# 🧩 #3515 — Shortest Path in a Weighted Tree (Python)

## 📖 Problem Statement

You are given an integer `n` and an undirected, weighted tree rooted at node 1 with `n` nodes numbered from 1 to `n`. This is represented by a 2D array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, w_i]` indicates an undirected edge from node `u_i` to `v_i` with weight `w_i`.

You are also given a 2D integer array `queries` of length `q`, where each `queries[i]` is either:

  * `[1, u, v, w']` – **Update** the weight of the edge between nodes `u` and `v` to `w'`, where `(u, v)` is guaranteed to be an edge present in `edges`.
  * `[2, x]` – **Compute** the **shortest** path distance from the root node 1 to node `x`.



Return an integer array `answer`, where `answer[i]` is the **shortest** path distance from node 1 to `x` for the `i^th` query of `[2, x]`.

**Example 1:**

**Input:** n = 2, edges = [[1,2,7]], queries = [[2,2],[1,1,2,4],[2,2]]

**Output:** [7,4]

**Explanation:**

![](../java/images/lc_3515_shortest_path_in_a_weighted_tree_img1.png)

  * Query `[2, 2]`: The shortest path from root node 1 to node 2 is 7.
  * Query `[1, 1, 2, 4]`: The weight of edge `(1, 2)` changes from 7 to 4.
  * Query `[2, 2]`: The shortest path from root node 1 to node 2 is 4.



**Example 2:**

**Input:** n = 3, edges = [[1,2,2],[1,3,4]], queries = [[2,1],[2,3],[1,1,3,7],[2,2],[2,3]]

**Output:** [0,4,2,7]

**Explanation:**

![](../java/images/lc_3515_shortest_path_in_a_weighted_tree_img2.png)

  * Query `[2, 1]`: The shortest path from root node 1 to node 1 is 0.
  * Query `[2, 3]`: The shortest path from root node 1 to node 3 is 4.
  * Query `[1, 1, 3, 7]`: The weight of edge `(1, 3)` changes from 4 to 7.
  * Query `[2, 2]`: The shortest path from root node 1 to node 2 is 2.
  * Query `[2, 3]`: The shortest path from root node 1 to node 3 is 7.



**Example 3:**

**Input:** n = 4, edges = [[1,2,2],[2,3,1],[3,4,5]], queries = [[2,4],[2,3],[1,2,3,3],[2,2],[2,3]]

**Output:** [8,3,2,5]

**Explanation:**

![](../java/images/lc_3515_shortest_path_in_a_weighted_tree_img3.png)

  * Query `[2, 4]`: The shortest path from root node 1 to node 4 consists of edges `(1, 2)`, `(2, 3)`, and `(3, 4)` with weights `2 + 1 + 5 = 8`.
  * Query `[2, 3]`: The shortest path from root node 1 to node 3 consists of edges `(1, 2)` and `(2, 3)` with weights `2 + 1 = 3`.
  * Query `[1, 2, 3, 3]`: The weight of edge `(2, 3)` changes from 1 to 3.
  * Query `[2, 2]`: The shortest path from root node 1 to node 2 is 2.
  * Query `[2, 3]`: The shortest path from root node 1 to node 3 consists of edges `(1, 2)` and `(2, 3)` with updated weights `2 + 3 = 5`.



**Constraints:**

  * `1 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i] == [u_i, v_i, w_i]`
  * `1 <= u_i, v_i <= n`
  * `1 <= w_i <= 10^4`
  * The input is generated such that `edges` represents a valid tree.
  * `1 <= queries.length == q <= 10^5`
  * `queries[i].length == 2` or `4`
    * `queries[i] == [1, u, v, w']` or,
    * `queries[i] == [2, x]`
    * `1 <= u, v, x <= n`
    * `(u, v)` is always an edge from `edges`.
    * `1 <= w' <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3515_ShortestPathInAWeightedTree_Approach1_test.py`](../../../../../../test/python/trees/lc_3515_shortest_path_in_a_weighted_tree/Solution3515_ShortestPathInAWeightedTree_Approach1_test.py) · [`Solution3515_ShortestPathInAWeightedTree_Approach2_test.py`](../../../../../../test/python/trees/lc_3515_shortest_path_in_a_weighted_tree/Solution3515_ShortestPathInAWeightedTree_Approach2_test.py) · [`Solution3515_ShortestPathInAWeightedTree_Approach3_test.py`](../../../../../../test/python/trees/lc_3515_shortest_path_in_a_weighted_tree/Solution3515_ShortestPathInAWeightedTree_Approach3_test.py)

### 🐍 Python 1: 2 ways to flatten a tree. Euler tour. — [`Solution3515_ShortestPathInAWeightedTree_Approach1.py`](./Solution3515_ShortestPathInAWeightedTree_Approach1.py)

#### 📝 Explanation

**Approach**

Use tree flattening algorithm (i.e. Euler tour)
In general, for update + query operations on an imbalanced tree:
1. convert the tree into an array first (flatten);
2. then convert the array back to a (balanced) tree, i.e. segment tree
Now operations on the segment tree are log(n)

There are 2 ways to flatten a tree. Both works for this problem (algo1 is implemented below).
Algo1:
1. Do dfs on the tree.
2. Every time we enter a node, append the node to the array.
3. Then visit its children.
4. When leaving this node, append the negative value of the node to the array.
In this problem, assume the edge weights are put on the child node of the edge, then for test-case 2:

The flattened array becomes `[0, 2, -2, 4, -4, 0]`, where we assume root node's weight is 0.
5. For each node, record its enter index and leave index in the array. For the above example, enter and leave indices are `in_out = [(0,5), (1,2), (3,4)]`.
Then a path sum from `node1` to `node2` is the range sum on this array from the enter index of `node1`, to the enter index of `node2`.
In test-case 2, path `1->3` would be sum of range `[0..3]`: `0+2-2+4=4`.
Notice all the irrelevant branches on the path are all canceled out when we enter then leave the branch.

So we simply build segment tree on the flattened tree, and do element-wise update and range queries for each operation.

Algo2:
1. Do pre-order dfs on the tree.
2. only keep 1 copy of each node in the flatted array, in dfs order.
3. also record the enter and leave index of a node.
   the leave index now becomes the subtree's last node's index.

Test-case 2: `flat_tree = [0, 2, 4], in_out=[(0,2), (1,1), (2,2)]`
In this flat_tree, all nodes in a subtree are stored next to each other, in the dfs visiting order.
We can store the original root-to-node path sum in the flat array.
For an update on a node, say add a delta to the node's value:
we need to update all the values on the subtree of the node, which becomes a range-update on the segment tree.
Use lazy update to achieve log(n) complexity.
Similar to segtree.query, for a range update, find the segments that form this range (logn).
Add the delta to all these segments, and stop there.
During lazy update as well as query functions, when we go down a segtree node, push down the delta to its children.

**Complexity**

- Time complexity:
`O(nlogn)`
- Space complexity:
`O(n)`

_Explanation source: [original post](https://leetcode.com/problems/shortest-path-in-a-weighted-tree/solutions/6648075/)_

```python
# implementation of algo1.
class SegTree:
    def __init__(self, nums):
        n = len(nums)
        self.arr = [0 for _ in range(4*n+1)] # store sum
        self.ni2ai = {}
        self.build(1, 0, n-1, nums)

    def combine(self, idx):
        self.arr[idx] = self.arr[2*idx] + self.arr[2*idx+1]


    def build(self, idx, l, r, nums):
        if l == r:
            self.arr[idx] = nums[l]
            self.ni2ai[l] = idx
            return
        m = (l + r) // 2
        self.build(2*idx, l, m, nums)
        self.build(2*idx+1, m+1, r, nums)
        self.combine(idx)

    def update(self, i, v):
        idx = self.ni2ai[i]
        self.arr[idx] = v
        while idx // 2 > 0:
            idx //= 2
            self.combine(idx)

    def query(self, idx, l, r, ql, qr):
        if l == ql and r == qr:
            return self.arr[idx]
        # print(f"{idx=}, {l,r,ql,qr=}")
        m = (l + r) // 2
        if m >= qr:
            return self.query(2*idx, l, m, ql, qr)
        elif m+1 <= ql:
            return self.query(2*idx+1, m+1, r, ql, qr)
        left = self.query(2*idx, l, m, ql, m)
        right = self.query(2*idx+1, m+1, r, m+1, qr)
        return left + right


class Solution3515_ShortestPathInAWeightedTree_Approach1:
    def treeQueries(self, n: int, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        graph = defaultdict(lambda: defaultdict(int))
        for a, b, w in edges:
            graph[a][b] = graph[b][a] = w

        flat_tree = []
        tin = [0] * (n+1)
        tout = [0] * (n+1)
        def dfs(root, weight, par):
            flat_tree.append(weight)
            tin[root] = len(flat_tree) - 1
            for ch, w in graph[root].items():
                if ch != par:
                    dfs(ch, w, root)
            flat_tree.append(-weight)
            tout[root] = len(flat_tree) - 1

        dfs(1, 0, -1)

        st = SegTree(flat_tree)

        res = []
        for q in queries:
            if q[0] == 1:
                a, b, w = q[1:]
                i_in = tin[b]
                i_out = tout[b]
                st.update(i_in, w)
                st.update(i_out, -w)
            else:
                node = q[1]
                res.append(st.query(1, 0, len(flat_tree)-1, tin[0], tin[node]))
        return res
```

### 🐍 Python 2: FenTree + DFS - Deatailed Explanation - Python/Java/C++ — [`Solution3515_ShortestPathInAWeightedTree_Approach2.py`](./Solution3515_ShortestPathInAWeightedTree_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1. **Preprocessing with DFS**:
- Run a DFS from the root (node $1$) to compute:
    - The initial distance from node $1$ to each node.
    - An path (`t_in` and `t_out` values) so that the subtree of each node corresponds to a contiguous segment in the path order.

2. **Mapping Each Edge to a Parent–Child Relation**:
- Since the tree is rooted at node 1, for any edge $(u,v)$ one of the two will be the parent and the other the child.
- We can then store the current weight for each edge.

3. **Range Updates using a Fenwick Tree:**
- An update on an edge changes the distance of every node in the subtree of the child by a fixed delta (`d`). We can support such range-addition updates (and point queries to know the extra delta that has been applied) using a FenTree.
- In a Fentree that supports range updates and point queries you update the range $[L,R]$ (where $L=t_in[child]$ and $R=t_out[child]$) with the value $d=new_w−old_w$. Then to answer a query (shortest path from $1$ to node $x$), you just add the tree’s point query at index  $t_in[x]$ to the initial distance computed by DFS.

4. **Processing Queries**:
- For query $[1,u,v,w′]$:
First, decide which is the parent and which is the child. Then compute the $d$ change and update the tree on the child’s subtree. Also update the stored weight.

- For query $[2,x]$:
Answer the query by returning $dist[x]+tree.query(tin[x])$ where $dist[x]$ was computed in the DFS.

**Complexity**

- Time complexity: $O((n+q)logn)$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/shortest-path-in-a-weighted-tree/solutions/6644961/)_

```python
class FenTree:
    def __init__(self, n):
        self.n = n
        self.tree = [0 for _ in range(n + 1)]

    def update(self, i, d):
        while i <= self.n:
            self.tree[i] += d
            i += i & -i

    def query(self, i):
        s = 0
        while i:
            s += self.tree[i]
            i -= i & -i
        return s

    def range_update(self, l, r, d):
        self.update(l, d)
        self.update(r + 1, -d)

class Solution3515_ShortestPathInAWeightedTree_Approach2:
    def treeQueries(self, n: int, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        adj = defaultdict(list)
        for u, v, w in edges:
            adj[u].append((v, w))
            adj[v].append((u, w))

        t_in = [0 for _ in range(n + 1)]
        t_out = [0 for _ in range(n +1)]
        dist = [0 for _ in range(n + 1)]
        timer = 1

        mp = {}

        def dfs(u, parent, d):
            nonlocal timer
            dist[u] = d
            t_in[u] = timer
            timer += 1
            for v, w in adj[u]:
                if v == parent:
                    continue
                mp[(u,v)] = w
                dfs(v, u, d + w)
            t_out[u] = timer - 1

        dfs(1, 0, 0)
        tree = FenTree(n)
        ans = []
        for q in queries:
            if q[0] == 1:
                _, u, v, new_w = q
                if t_in[u] < t_in[v]:
                    parent, child = u, v
                else:
                    parent, child = v, u
                old_w = mp[(parent, child)]
                d = new_w - old_w
                tree.range_update(t_in[child], t_out[child], d)
                mp[(parent, child)] = new_w
            elif q[0] == 2:
                _, x = q
                cur_dist = dist[x] + tree.query(t_in[x])
                ans.append(cur_dist)
            else:
                pass
        return ans
```

### 🐍 Python 3: Python Easy solution using Segment Tree and  traversal  — [`Solution3515_ShortestPathInAWeightedTree_Approach3.py`](./Solution3515_ShortestPathInAWeightedTree_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
First we make a graph from the given edges and then do tour around the tree

we are making array here to do range queries

to do range queries and handle disjoint paths
we need to add negative weight as well while leaving the nodes
during traversal we need to store the parent-child relation and index of node in our array

now it has become a simple segment tree question

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

 $$O(nlogn)$$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/shortest-path-in-a-weighted-tree/solutions/6643523/)_

```python
class SegmentTree:
    def __init__(self, data):
        self.n = len(data)
        self.tree = [0] * (4 * self.n)
        self.data = data[:]
        self.build(0, 0, self.n - 1)

    def build(self, node, start, end):
        if start == end:
            self.tree[node] = self.data[start]
        else:
            mid = (start + end) // 2
            self.build(2 * node + 1, start, mid)
            self.build(2 * node + 2, mid + 1, end)
            self.tree[node] = self.tree[2 * node + 1] + self.tree[2 * node + 2]

    def update(self, idx, value):
        self.data[idx] = value
        self._update(0, 0, self.n - 1, idx, value)

    def _update(self, node, start, end, idx, value):
        if start == end:
            self.tree[node] = value
        else:
            mid = (start + end) // 2
            if start <= idx <= mid:
                self._update(2 * node + 1, start, mid, idx, value)
            else:
                self._update(2 * node + 2, mid + 1, end, idx, value)
            self.tree[node] = self.tree[2 * node + 1] + self.tree[2 * node + 2]

    def query(self, left, right):
        return self._query(0, 0, self.n - 1, left, right)

    def _query(self, node, start, end, left, right):
        if right < start or left > end:
            return 0
        if left <= start and end <= right:
            return self.tree[node]
        mid = (start + end) // 2
        sum_left = self._query(2 * node + 1, start, mid, left, right)
        sum_right = self._query(2 * node + 2, mid + 1, end, left, right)
        return sum_left + sum_right
class Solution3515_ShortestPathInAWeightedTree_Approach3:
    def treeQueries(self, n: int, edges: List[List[int]], queries: List[List[int]]) -> List[int]:




        arr = [ ]


        graph = defaultdict(list)
        weight = defaultdict(int)

        for x,y,w in edges:
            graph[x].append(y)
            graph[y].append(x)
            weight[(x,y)] = w
            weight[(y,x)] = x

        index = defaultdict(int)
        neg = defaultdict(int)
        previous = defaultdict(int)
        def dfs(node,prev):

            arr.append(weight[(prev,node)])
            index[(prev,node)]=len(arr)-1
            previous[node] = prev


            if len(graph[node])==0:
                arr.append(-weight[(prev,node)])
                neg[(prev,node)]=len(arr)-1
            else:

                for x in graph[node]:
                    if x==prev:
                        continue
                    dfs(x,node)
                arr.append(-weight[(prev,node)])
                neg[(prev,node)] = len(arr)-1

        dfs(1,-1)

        ans = []
        obj = SegmentTree(arr)

        for x in queries:

            if len(x)==2:
                ans.append(obj.query(index[(-1,1)],index[(previous[x[1]],x[1])]))
            else:

                if previous[x[2]]==x[1]:
                    obj.update(index[(x[1],x[2])],x[3])
                    obj.update(neg[(x[1],x[2])],-x[3])
                else:
                    obj.update(index[(x[2],x[1])],x[3])
                    obj.update(neg[(x[2],x[1])],-x[3])


        return ans
```
