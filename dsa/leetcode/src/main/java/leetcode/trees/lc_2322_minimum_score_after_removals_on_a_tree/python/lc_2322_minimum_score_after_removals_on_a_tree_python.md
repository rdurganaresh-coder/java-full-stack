[← Back to Trees & Tries](../../README.md)

# 🧩 #2322 — Minimum Score After Removals on a Tree (Python)

## 📖 Problem Statement

There is an undirected connected tree with `n` nodes labeled from `0` to `n - 1` and `n - 1` edges.

You are given a **0-indexed** integer array `nums` of length `n` where `nums[i]` represents the value of the `i^th` node. You are also given a 2D integer array `edges` of length `n - 1` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

Remove two **distinct** edges of the tree to form three connected components. For a pair of removed edges, the following steps are defined:

  1. Get the XOR of all the values of the nodes for **each** of the three components respectively.
  2. The **difference** between the **largest** XOR value and the **smallest** XOR value is the **score** of the pair.


  * For example, say the three components have the node values: `[4,5,7]`, `[1,9]`, and `[3,3,3]`. The three XOR values are `4 ^ 5 ^ 7 = _**6**_`, `1 ^ 9 = _**8**_`, and `3 ^ 3 ^ 3 = _**3**_`. The largest XOR value is `8` and the smallest XOR value is `3`. The score is then `8 - 3 = 5`.



Return _the**minimum** score of any possible pair of edge removals on the given tree_.

**Example 1:**

![](../java/images/lc_2322_minimum_score_after_removals_on_a_tree_img1.png)
    
    
    **Input:** nums = [1,5,5,4,11], edges = [[0,1],[1,2],[1,3],[3,4]]
    **Output:** 9
    **Explanation:** The diagram above shows a way to make a pair of removals.
    - The 1^st component has nodes [1,3,4] with values [5,4,11]. Its XOR value is 5 ^ 4 ^ 11 = 10.
    - The 2^nd component has node [0] with value [1]. Its XOR value is 1 = 1.
    - The 3^rd component has node [2] with value [5]. Its XOR value is 5 = 5.
    The score is the difference between the largest and smallest XOR value which is 10 - 1 = 9.
    It can be shown that no other pair of removals will obtain a smaller score than 9.
    

**Example 2:**

![](../java/images/lc_2322_minimum_score_after_removals_on_a_tree_img2.png)
    
    
    **Input:** nums = [5,5,2,4,4,2], edges = [[0,1],[1,2],[5,2],[4,3],[1,3]]
    **Output:** 0
    **Explanation:** The diagram above shows a way to make a pair of removals.
    - The 1^st component has nodes [3,4] with values [4,4]. Its XOR value is 4 ^ 4 = 0.
    - The 2^nd component has nodes [1,0] with values [5,5]. Its XOR value is 5 ^ 5 = 0.
    - The 3^rd component has nodes [2,5] with values [2,2]. Its XOR value is 2 ^ 2 = 0.
    The score is the difference between the largest and smallest XOR value which is 0 - 0 = 0.
    We cannot obtain a smaller score than 0.
    

**Constraints:**

  * `n == nums.length`
  * `3 <= n <= 1000`
  * `1 <= nums[i] <= 10^8`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * `edges` represents a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1_test.py`](../../../../../../test/python/trees/lc_2322_minimum_score_after_removals_on_a_tree/Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1_test.py) · [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2_test.py`](../../../../../../test/python/trees/lc_2322_minimum_score_after_removals_on_a_tree/Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2_test.py) · [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach3_test.py`](../../../../../../test/python/trees/lc_2322_minimum_score_after_removals_on_a_tree/Solution2322_MinimumScoreAfterRemovalsOnATree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1.py`](./Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1.py)

```python
class Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1:
    def calc(self, part1: int, part2: int, part3: int) -> int:
        return max(part1, part2, part3) - min(part1, part2, part3)

    def minimumScore(self, nums: List[int], edges: List[List[int]]) -> int:
        n = len(nums)
        e = [[] for _ in range(n)]
        for u, v in edges:
            e[u].append(v)
            e[v].append(u)

        total = 0
        for x in nums:
            total ^= x

        res = float("inf")

        def dfs2(x: int, f: int, oth: int, anc: int) -> int:
            son = nums[x]
            for y in e[x]:
                if y == f:
                    continue
                son ^= dfs2(y, x, oth, anc)
            if f == anc:
                return son
            nonlocal res
            res = min(res, self.calc(oth, son, total ^ oth ^ son))
            return son

        def dfs(x: int, f: int) -> int:
            son = nums[x]
            for y in e[x]:
                if y == f:
                    continue
                son ^= dfs(y, x)
            for y in e[x]:
                if y == f:
                    dfs2(y, x, son, x)
            return son

        dfs(0, -1)
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2.py`](./Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2.py)

```python
class Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2:
    def calc(self, a: int, b: int, c: int) -> int:
        return max(a, b, c) - min(a, b, c)

    def minimumScore(self, nums: List[int], edges: List[List[int]]) -> int:
        n = len(nums)
        cnt = 0
        sum_xor = [0] * n
        tin = [0] * n
        tout = [0] * n
        adj = [[] for _ in range(n)]

        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)

        def dfs(x: int, fa: int):
            nonlocal cnt
            tin[x] = cnt
            cnt += 1
            sum_xor[x] = nums[x]
            for y in adj[x]:
                if y == fa:
                    continue
                dfs(y, x)
                sum_xor[x] ^= sum_xor[y]
            tout[x] = cnt

        dfs(0, -1)

        res = float("inf")
        for u in range(1, n):
            for v in range(u + 1, n):
                if tin[v] > tin[u] and tin[v] < tout[u]:
                    res = min(
                        res,
                        self.calc(
                            sum_xor[0] ^ sum_xor[u],
                            sum_xor[u] ^ sum_xor[v],
                            sum_xor[v],
                        ),
                    )
                elif tin[u] > tin[v] and tin[u] < tout[v]:
                    res = min(
                        res,
                        self.calc(
                            sum_xor[0] ^ sum_xor[v],
                            sum_xor[v] ^ sum_xor[u],
                            sum_xor[u],
                        ),
                    )
                else:
                    res = min(
                        res,
                        self.calc(
                            sum_xor[0] ^ sum_xor[u] ^ sum_xor[v],
                            sum_xor[u],
                            sum_xor[v],
                        ),
                    )
        return res
```

### 🐍 Python 3: Cut the Tree - Simple DFS Pre-computation [Python/C++/Java] — [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach3.py`](./Solution2322_MinimumScoreAfterRemovalsOnATree_Approach3.py)

#### 📝 Explanation

**Cut the Tree - Simple DFS Pre-computation [Python/C++/Java]**

*Ever feel like some tree problems are just trying to stump you? This is one of them! The idea of trying every pair of cuts seems like a nightmare. But what if we could do some prep work to make the actual cutting part a piece of cake? That's exactly what we'll do. Let's dive in!*

---

**Intuition**

The brute-force approach of removing two edges, finding the three components using BFS/DFS each time, and calculating their XORs would be way too slow (`O(N^3)` or worse). The number of nodes is up to 1000, so `N^2` is our target.

The key insight is that the structure of the components is always the same relative to the cuts. When we cut an edge, we sever a subtree from the rest of the tree. If we could instantly know the XOR sum of *any* subtree, we could solve this much faster.

This leads to a two-phase strategy:
1.  **Pre-computation Phase:** Go through the tree once and calculate the XOR sum for every possible subtree. We'll use a single Depth First Search (DFS) for this. While we're at it, we'll also figure out which nodes belong to which subtree (the descendants).
2.  **Calculation Phase:** Iterate through all valid pairs of edges to cut. Using our pre-computed data, we can find the XOR sums of the three resulting components in constant `O(1)` time.

Think of it like cooking: instead of running to the store for each ingredient while making a dish, we get everything ready on the counter first. Our DFS is the prep work!

---

**Approach**

Our game plan is straightforward:

1.  **Build the Graph:** Convert the `edges` list into an adjacency list, which is perfect for tree traversals.

2.  **DFS Pre-computation:** We'll run a single DFS from a root (let's pick node `0`). This DFS will have a "post-order" nature, meaning we process a node's children *before* finalizing the calculations for the node itself. For each `node`, our DFS will compute:
    * `subtree_xor[node]`: The XOR sum of all node values in the subtree rooted at `node`.
    * `descendants[node]`: A set containing all nodes that are descendants of `node` (including the node itself).

3.  **Iterate Through All Cuts:** After the DFS, we have all the info we need. We can simulate cutting any two edges by picking two nodes, `i` and `j`, and considering the edges that connect them to their parents. For every pair of nodes `(i, j)` (where `i != j` and neither is the root), there are three geometric scenarios for how their subtrees are related.

**Scenarios for a Pair of Cuts**

For any two nodes `i` and `j` (which represent the tops of the subtrees being cut off), the relationship between their subtrees falls into one of three categories:

1.  **Nested (j is a descendant of i):** One cut is inside the other's subtree. The three components formed are:
    * The inner subtree rooted at `j`.
    * The "donut-shaped" part: `subtree(i)` excluding `subtree(j)`.
    * The rest of the tree: `total_tree` excluding `subtree(i)`.

2.  **Nested (i is a descendant of j):** This is the same as the first case, just with the roles of `i` and `j` swapped.

3.  **Independent:** The two subtrees are in completely separate branches of the main tree. The three components formed are:
    * The subtree rooted at `i`.
    * The subtree rooted at `j`.
    * The rest of the tree.

**The key is that for each of these scenarios, the XOR values of the three components can be found in constant time using the pre-calculated `subtree_xor` and `total_xor` values.**

---
**Walkthrough with an Example**

Let's use `nums = [1,5,5,4,11]` and `edges = [[0,1],[1,2],[1,3],[3,4]]`.
The tree looks like this:

Our DFS starts at `0`. It goes down to `1`, then `2`.
- **Node 2:** It's a leaf. `subtree_xor[2] = nums[2] = 5`. `descendants[2] = {2}`.
- **Node 1:** It looks at child `2`. Now it goes to child `3`.
- **Node 3:** It looks at child `4`.
- **Node 4:** It's a leaf. `subtree_xor[4] = nums[4] = 11`. `descendants[4] = {4}`.
- **Node 3 (return):** It has processed child `4`. It calculates its values:
    - `subtree_xor[3] = nums[3] ^ subtree_xor[4] = 4 ^ 11 = 15`.
    - `descendants[3] = {3} U descendants[4] = {3, 4}`.
- **Node 1 (return):** It has processed children `2` and `3`. It calculates its values:
    - `subtree_xor[1] = nums[1] ^ subtree_xor[2] ^ subtree_xor[3] = 5 ^ 5 ^ 15 = 15`.
    - `descendants[1] = {1} U descendants[2] U descendants[3] = {1, 2, 3, 4}`.
- **Node 0 (return):** It has processed child `1`.
    - `subtree_xor[0] = nums[0] ^ subtree_xor[1] = 1 ^ 15 = 14`. This is our `total_xor`.

Now, let's analyze cutting the edges `(1,3)` and `(0,1)`. This is equivalent to picking nodes `i=3` and `j=1`.

1.  **Cut 1 (Node `i=3`):** We sever the subtree at node 3. Its XOR sum is `subtree_xor[3] = 15`.
2.  **Cut 2 (Node `j=1`):** We sever the subtree at node 1. Its XOR sum is `subtree_xor[1] = 15`.

Wait, `i=3` is a descendant of `j=1`! This is a **nested cut**.

* **Component 1 (Innermost):** The subtree of `3`. XOR = `subtree_xor[3]` = **15**.
* **Component 2 (Middle "donut"):** The subtree of `1` minus the subtree of `3`. XOR = `subtree_xor[1] ^ subtree_xor[3]` = `15 ^ 15` = **0**.
* **Component 3 (Outermost):** The rest of the tree. XOR = `total_xor ^ subtree_xor[1]` = `14 ^ 15` = **1**.

The score is `max(15, 0, 1) - min(15, 0, 1) = 15 - 0 = 15`. The algorithm does this for all pairs to find the minimum. For the pair that gives the answer `9`, the components are `10, 1, 5`.

The three scenarios for any two nodes `i` and `j` are:
1.  **`j` is a descendant of `i` (Nested):** Components are `subtree(j)`, `subtree(i) - subtree(j)`, and `total - subtree(i)`.
2.  **`i` is a descendant of `j` (Nested):** Components are `subtree(i)`, `subtree(j) - subtree(i)`, and `total - subtree(j)`.
3.  **Independent:** Components are `subtree(i)`, `subtree(j)`, and `total - subtree(i) - subtree(j)`.

We can check these relationships in `O(1)` using our pre-computed `descendants` sets.

---

**Complexity**

-   **Time complexity:** $$O(N^2)$$
    -   Building the graph takes `O(N)`.
    -   The single DFS traversal takes `O(N)` because we visit each node and edge once.
    -   The main part is the nested loop that iterates through all pairs of nodes `(i, j)` to simulate the cuts. This is `O(N^2)`. Inside the loop, all calculations are `O(1)`.
    -   Total: `O(N) + O(N) + O(N^2) = O(N^2)`.

-   **Space complexity:** $$O(N^2)$$
    -   The `graph` takes `O(N)` space.
    -   The `subtree_xor` array takes `O(N)` space.
    -   The `descendants` list of sets is the main consumer. In the worst case (a star graph where one node is connected to all others), the set for the root node will contain `N-1` elements. Since there are `N` such sets, the space can be up to `O(N^2)` in the worst case. For a balanced tree, it would be closer to `O(N log N)`.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-score-after-removals-on-a-tree/solutions/6996867/)_

```python
import collections

class Solution2322_MinimumScoreAfterRemovalsOnATree_Approach3:
    def minimumScore(self, nums: list[int], edges: list[list[int]]) -> int:
        n = len(nums)
        graph = collections.defaultdict(list)
        for u, v in edges:
            graph[u].append(v)
            graph[v].append(u)

        # subtree_xor[i] = XOR sum of the subtree rooted at i
        # descendants[i] = set of all nodes in the subtree of i
        subtree_xor = [0] * n
        descendants = [set() for _ in range(n)]

        # Perform a post-order DFS from root 0 to populate our data structures
        def dfs(node, parent):
            # Initialize with the node's own value and self
            subtree_xor[node] = nums[node]
            descendants[node].add(node)

            for neighbor in graph[node]:
                if neighbor != parent:
                    dfs(neighbor, node)
                    # After child returns, roll up its values
                    subtree_xor[node] ^= subtree_xor[neighbor]
                    descendants[node].update(descendants[neighbor])

        # Start the traversal from node 0, with -1 as a placeholder parent
        dfs(0, -1)

        total_xor = subtree_xor[0]
        min_score = float('inf')

        # Iterate through all pairs of nodes (i, j) to represent the two cuts.
        # The cuts are the edges between i/j and their parents.
        # We start from 1 because node 0 is the root and has no parent edge to cut above it.
        for i in range(1, n):
            for j in range(i + 1, n):
                xor_i = subtree_xor[i]
                xor_j = subtree_xor[j]

                # Case 1: j's subtree is inside i's subtree (nested cuts)
                if j in descendants[i]:
                    val1 = xor_j
                    val2 = xor_i ^ xor_j
                    val3 = total_xor ^ xor_i

                # Case 2: i's subtree is inside j's subtree (nested cuts)
                elif i in descendants[j]:
                    val1 = xor_i
                    val2 = xor_j ^ xor_i
                    val3 = total_xor ^ xor_j

                # Case 3: i and j are in independent branches
                else:
                    val1 = xor_i
                    val2 = xor_j
                    val3 = total_xor ^ xor_i ^ xor_j

                # Calculate score for this pair of cuts and update the minimum
                score = max(val1, val2, val3) - min(val1, val2, val3)
                min_score = min(min_score, score)

        return min_score
```
