[← Back to Trees & Tries](../../README.md)

# 🧩 #3544 — Subtree Inversion Sum (Python)

## 📖 Problem Statement

You are given an undirected tree rooted at node `0`, with `n` nodes numbered from 0 to `n - 1`. The tree is represented by a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates an edge between nodes `u_i` and `v_i`.

You are also given an integer array `nums` of length `n`, where `nums[i]` represents the value at node `i`, and an integer `k`.

You may perform **inversion operations** on a subset of nodes subject to the following rules:

  * **Subtree Inversion Operation:**

    * When you invert a node, every value in the subtree rooted at that node is multiplied by -1.

  * **Distance Constraint on Inversions:**

    * You may only invert a node if it is "sufficiently far" from any other inverted node.

    * Specifically, if you invert two nodes `a` and `b` such that one is an ancestor of the other (i.e., if `LCA(a, b) = a` or `LCA(a, b) = b`), then the distance (the number of edges on the unique path between them) must be at least `k`.




Return the **maximum** possible **sum** of the tree's node values after applying **inversion operations**.

**Example 1:**

**Input:** edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]], nums = [4,-8,-6,3,7,-2,5], k = 2

**Output:** 27

**Explanation:**

![](../java/images/lc_3544_subtree_inversion_sum_img1.jpg)

  * Apply inversion operations at nodes 0, 3, 4 and 6.
  * The final `nums` array is `[-4, 8, 6, 3, 7, 2, 5]`, and the total sum is 27.



**Example 2:**

**Input:** edges = [[0,1],[1,2],[2,3],[3,4]], nums = [-1,3,-2,4,-5], k = 2

**Output:** 9

**Explanation:**

![](../java/images/lc_3544_subtree_inversion_sum_img2.jpg)

  * Apply the inversion operation at node 4.
  * The final `nums` array becomes `[-1, 3, -2, 4, 5]`, and the total sum is 9.



**Example 3:**

**Input:** edges = [[0,1],[0,2]], nums = [0,-1,-2], k = 3

**Output:** 3

**Explanation:**

Apply inversion operations at nodes 1 and 2.

**Constraints:**

  * `2 <= n <= 5 * 10^4`
  * `edges.length == n - 1`
  * `edges[i] = [u_i, v_i]`
  * `0 <= u_i, v_i < n`
  * `nums.length == n`
  * `-5 * 10^4 <= nums[i] <= 5 * 10^4`
  * `1 <= k <= 50`
  * The input is generated such that `edges` represents a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3544_SubtreeInversionSum_Approach1_test.py`](../../../../../../test/python/trees/lc_3544_subtree_inversion_sum/Solution3544_SubtreeInversionSum_Approach1_test.py) · [`Solution3544_SubtreeInversionSum_Approach2_test.py`](../../../../../../test/python/trees/lc_3544_subtree_inversion_sum/Solution3544_SubtreeInversionSum_Approach2_test.py) · [`Solution3544_SubtreeInversionSum_Approach3_test.py`](../../../../../../test/python/trees/lc_3544_subtree_inversion_sum/Solution3544_SubtreeInversionSum_Approach3_test.py)

### 🐍 Python 1: Simple python DFS with cache — [`Solution3544_SubtreeInversionSum_Approach1.py`](./Solution3544_SubtreeInversionSum_Approach1.py)

#### 📝 Explanation

**Intuition**

At each node, just keep track of how many flips above being even or odd, and how long since the last flip

**Approach**

DFS with those two things

**Complexity**

- Time complexity:
O(nk)

- Space complexity:
O(nk)

_Explanation source: [original post](https://leetcode.com/problems/subtree-inversion-sum/solutions/6731661/)_

```python
class Solution3544_SubtreeInversionSum_Approach1:
    def subtreeInversionSum(self, edges: List[List[int]], nums: List[int], k: int) -> int:
        n = len(edges)+1
        # for some reason doing this instead of passing variable 
        # sped it up enough to pass.  Fill this as we go.
        parent = [-1 for _ in range(n)]
        G = [ [] for _ in range(n)]
        for [u,v] in edges:
            G[u].append(v)
            G[v].append(u)

        @cache
        def dfs(cur_node: int, since_last: int, odd_flips_above: bool):
            no_flip = -nums[cur_node] if odd_flips_above else nums[cur_node]
            if_flip = -no_flip

            for x in G[cur_node]:
                if x!=parent[cur_node]:
                    # normal is to pass as variable, but this sped things up
                    parent[x]=cur_node
                    # note that since_last is maxed at k
                    no_flip+=dfs(x,min(since_last+1,k),odd_flips_above)
                    if since_last==k: if_flip+=dfs(x,1,not odd_flips_above)

            if since_last==k: return max(no_flip,if_flip)
            return no_flip

        # start since_last=k since we are free to flip at start
        return dfs(0,k,False)
```

### 🐍 Python 2: Backtracking using dfs | Python 3 — [`Solution3544_SubtreeInversionSum_Approach2.py`](./Solution3544_SubtreeInversionSum_Approach2.py)

#### 📝 Explanation

**Intuition**

The intuition is here pretty staightforward -> try every possible inversion on tree to get maximum sum of nodes.

**Approach**

We are going to use dfs to traverse the tree and keep the current multiplayer implied by inversion and distance from last inversion.

As input is generated in random order, we have to normalize the tree by removing edge to parent from child nodes.

Use caching to memorize the traversed values:
1) can be any node - n options
2) multuplayer - 2 options
3) distance - depth-1 options and optimize the distance by replacing negative values by zero

**Complexity**

- Time complexity:
O(nk)

- Space complexity:
O(nk)

_Explanation source: [original post](https://leetcode.com/problems/subtree-inversion-sum/solutions/6748017/)_

```python
class Solution3544_SubtreeInversionSum_Approach2:
    def subtreeInversionSum(self, edges: List[List[int]], nums: List[int], k: int) -> int:
        tree = defaultdict(list)
        for a,b in edges:
            tree[a].append(b)
            tree[b].append(a)

        def normalize(node):
            ans = 0
            for child in tree[node]:
                tree[child].remove(node)
                ans = max(ans, normalize(child))
            return ans+1
        depth = normalize(0)
        @lru_cache(None)
        def dfs(node, multiplayer, distance):
            if distance==0: inv_sum = -multiplayer*nums[node]
            s = multiplayer*nums[node]
            for child in tree[node]:
                if distance==0: inv_sum+=dfs(child, -multiplayer, min(max(0, k-1), depth))
                s+=dfs(child, multiplayer, max(0, distance-1))
            if distance==0:
                return max(s, inv_sum)
            return s
        return dfs(0, 1, 0)
```

### 🐍 Python 3: Memoization + Recursion — [`Solution3544_SubtreeInversionSum_Approach3.py`](./Solution3544_SubtreeInversionSum_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
For each node we:
* either can flip it and its sub-tree (under Distance Constraint assumption).
* or keep it as it is.

But we have to keep in mind that current sub-tree could be already flipped. Thus we keep flag isFlipped to remeber if current sub-tree was already flipped from previous step (above or not)

And we need to keep how many steps we made in order check if we can flip again.
**Approach**

<!-- Describe your approach to solving the problem. -->
* we create graph G as usual
* create a funciton dfs(node, parent, d, isFlipped), which take which node we are now, what was the parent (in order to skip it when we check node's children), d - is how many edges we are from previous flip, and isFlipped stores if we were flipped. Also if we flipped two times - we kinda on the same tree values as original.
    * We have to check two options:
        * we do not flip here and keep going.
        * if we allowed to flip - we flip
        * return maximum of both
    * in oreder to speed up we use memo
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(N*K), where N = len(nums)
Number of edges N - 1 -> to build G takes O(N)
For each node we have two or one options depending how edges above we flipped - upper TC is O(2^N) but we use memo and we save all states -> O(N*K). I know that it is not clear prove - but it is as it is :)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(N*K) we keep all states.

_Explanation source: [original post](https://leetcode.com/problems/subtree-inversion-sum/solutions/6731887/)_

```python
class Solution3544_SubtreeInversionSum_Approach3:
    def subtreeInversionSum(self, edges: List[List[int]], nums: List[int], k: int) -> int:
        n = len(nums)
        G = [[] for _ in range(n)]
        for u, v in edges:
            G[u].append(v)
            G[v].append(u)
        memo = [[[None] * 2 for _ in range(k)] for _ in range(n)]
        def dfs(node, parent, d, isFlipped) -> int:
            d %= k
            if memo[node][d][isFlipped] is not None: return memo[node][d][isFlipped]
            # Option 1: don't flip here
            val1 = -nums[node] if isFlipped else nums[node]
            for child in G[node]:
                if child == parent: continue
                val1 += dfs(child, node, 0 if d == 0 else d + 1, isFlipped)
            # Option 2: flip here
            val2 = float('-inf')
            if d == 0:
                val2 = nums[node] if isFlipped else -nums[node]
                for child in G[node]:
                    if child == parent: continue
                    val2 += dfs(child, node, 1, not isFlipped)
            memo[node][d][isFlipped] = max(val1, val2)
            return memo[node][d][isFlipped]
        return dfs(0, -1, k, False)
```
