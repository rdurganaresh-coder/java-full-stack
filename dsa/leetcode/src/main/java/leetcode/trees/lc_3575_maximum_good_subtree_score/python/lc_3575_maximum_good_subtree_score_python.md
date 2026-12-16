[← Back to Trees & Tries](../../README.md)

# 🧩 #3575 — Maximum Good Subtree Score (Python)

## 📖 Problem Statement

You are given an undirected tree rooted at node 0 with `n` nodes numbered from 0 to `n - 1`. Each node `i` has an integer value `vals[i]`, and its parent is given by `par[i]`.

A **subset** of nodes within the **subtree** of a node is called **good** if every digit from 0 to 9 appears **at most** once in the decimal representation of the values of the selected nodes.

The **score** of a good subset is the sum of the values of its nodes.

Define an array `maxScore` of length `n`, where `maxScore[u]` represents the **maximum** possible sum of values of a good subset of nodes that belong to the subtree rooted at node `u`, including `u` itself and all its descendants.

Return the sum of all values in `maxScore`.

Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** vals = [2,3], par = [-1,0]

**Output:** 8

**Explanation:**

![](../java/images/lc_3575_maximum_good_subtree_score_img1.png)

  * The subtree rooted at node 0 includes nodes `{0, 1}`. The subset `{2, 3}` is __ good as the digits 2 and 3 appear only once. The score of this subset is `2 + 3 = 5`.
  * The subtree rooted at node 1 includes only node `{1}`. The subset `{3}` is __ good. The score of this subset is 3.
  * The `maxScore` array is `[5, 3]`, and the sum of all values in `maxScore` is `5 + 3 = 8`. Thus, the answer is 8.



**Example 2:**

**Input:** vals = [1,5,2], par = [-1,0,0]

**Output:** 15

**Explanation:**

**![](../java/images/lc_3575_maximum_good_subtree_score_img2.png)**

  * The subtree rooted at node 0 includes nodes `{0, 1, 2}`. The subset `{1, 5, 2}` is __ good as the digits 1, 5 and 2 appear only once. The score of this subset is `1 + 5 + 2 = 8`.
  * The subtree rooted at node 1 includes only node `{1}`. The subset `{5}` is __ good. The score of this subset is 5.
  * The subtree rooted at node 2 includes only node `{2}`. The subset `{2}` is __ good. The score of this subset is 2.
  * The `maxScore` array is `[8, 5, 2]`, and the sum of all values in `maxScore` is `8 + 5 + 2 = 15`. Thus, the answer is 15.



**Example 3:**

**Input:** vals = [34,1,2], par = [-1,0,1]

**Output:** 42

**Explanation:**

![](../java/images/lc_3575_maximum_good_subtree_score_img3.png)

  * The subtree rooted at node 0 includes nodes `{0, 1, 2}`. The subset `{34, 1, 2}` is __ good as the digits 3, 4, 1 and 2 appear only once. The score of this subset is `34 + 1 + 2 = 37`.
  * The subtree rooted at node 1 includes node `{1, 2}`. The subset `{1, 2}` is __ good as the digits 1 and 2 appear only once. The score of this subset is `1 + 2 = 3`.
  * The subtree rooted at node 2 includes only node `{2}`. The subset `{2}` is __ good. The score of this subset is 2.
  * The `maxScore` array is `[37, 3, 2]`, and the sum of all values in `maxScore` is `37 + 3 + 2 = 42`. Thus, the answer is 42.



**Example 4:**

**Input:** vals = [3,22,5], par = [-1,0,1]

**Output:** 18

**Explanation:**

  * The subtree rooted at node 0 includes nodes `{0, 1, 2}`. The subset `{3, 22, 5}` is __ not good, as digit 2 appears twice. Therefore, the subset `{3, 5}` is valid. The score of this subset is `3 + 5 = 8`.
  * The subtree rooted at node 1 includes nodes `{1, 2}`. The subset `{22, 5}` is __ not good, as digit 2 appears twice. Therefore, the subset `{5}` is valid. The score of this subset is 5.
  * The subtree rooted at node 2 includes `{2}`. The subset `{5}` is __ good. The score of this subset is 5.
  * The `maxScore` array is `[8, 5, 5]`, and the sum of all values in `maxScore` is `8 + 5 + 5 = 18`. Thus, the answer is 18.




**Constraints:**

  * `1 <= n == vals.length <= 500`
  * `1 <= vals[i] <= 10^9`
  * `par.length == n`
  * `par[0] == -1`
  * `0 <= par[i] < n` for `i` in `[1, n - 1]`
  * The input is generated such that the parent array `par` represents a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3575_MaximumGoodSubtreeScore_Approach1_test.py`](../../../../../../test/python/trees/lc_3575_maximum_good_subtree_score/Solution3575_MaximumGoodSubtreeScore_Approach1_test.py) · [`Solution3575_MaximumGoodSubtreeScore_Approach2_test.py`](../../../../../../test/python/trees/lc_3575_maximum_good_subtree_score/Solution3575_MaximumGoodSubtreeScore_Approach2_test.py) · [`Solution3575_MaximumGoodSubtreeScore_Approach3_test.py`](../../../../../../test/python/trees/lc_3575_maximum_good_subtree_score/Solution3575_MaximumGoodSubtreeScore_Approach3_test.py)

### 🐍 Python 1: [Python] DP on Tree — [`Solution3575_MaximumGoodSubtreeScore_Approach1.py`](./Solution3575_MaximumGoodSubtreeScore_Approach1.py)

#### 📝 Explanation

Let `dp[u][mask]` be the answer for using `mask` digits among nodes in the subtree of `u`.

_Explanation source: [original post](https://leetcode.com/problems/maximum-good-subtree-score/solutions/6820607/)_

```python
class Solution3575_MaximumGoodSubtreeScore_Approach1:
    def goodSubtreeSum(self, vals: List[int], par: List[int]) -> int:
        N = len(vals)
        adj = [[] for _ in range(N)]
        for u in range(1, N):
            adj[par[u]].append(u)

        def dfs(u):
            du = {0: 0}
            s = str(abs(vals[u]))
            if len(s) == len(set(s)):
                m = sum(1 << int(c) for c in s)
                du[m] = vals[u]

            for v in adj[u]:
                dv = dfs(v)
                for mv, sv in dv.items():
                    for mu, su in list(du.items()):
                        if mu & mv == 0:
                            du[mu | mv] = max(du.get(mu | mv, 0), su + sv)

            self.ans += max(du.values())
            return du

        self.ans = 0
        dfs(0)
        return self.ans % (10**9 + 7)
```

### 🐍 Python 2: DFS + Bitmask DP (with pick , not pick) | concise — [`Solution3575_MaximumGoodSubtreeScore_Approach2.py`](./Solution3575_MaximumGoodSubtreeScore_Approach2.py)

```python
class Solution3575_MaximumGoodSubtreeScore_Approach2:
    def goodSubtreeSum(self, vals: List[int], parents: List[int]) -> int:
        n = len(vals)
        graph = defaultdict(list)
        for v,u in enumerate(parents):graph[u].append(v)

        def solve(l, i, msk):
            if i == len(l):return 0
            ans = solve(l, i + 1, msk) # not pick
            cur = l[i]
            while cur:
                d = cur % 10
                if (msk >> d) & 1:break
                msk |= (1 << d)
                cur //= 10
            else:ans = max(ans, l[i] + solve(l, i + 1, msk)) # pick
            return ans

        dp = {}
        def dfs(node, par):
            dp[node] = {vals[node]}
            for child in graph[node]:
                if child == par:continue
                dp[node] |= dfs(child, node)
            return dp[node]
        dfs(0, -1)

        ans = sum(solve(list(dp[node]), 0, 0) for node in range(n))
        return ans % (10 ** 9 + 7)
```

### 🐍 Python 3: Simple Python Solution - Beats 100% — [`Solution3575_MaximumGoodSubtreeScore_Approach3.py`](./Solution3575_MaximumGoodSubtreeScore_Approach3.py)

```python
class Solution3575_MaximumGoodSubtreeScore_Approach3:
    def goodSubtreeSum(self, vals: list[int], par: list[int]) -> int:
        n = len(par)
        children = [[] for _ in range(n)]
        for i in range(1, n):
            children[par[i]].append(i)
        masks = []
        val_mask = []
        for v in vals:
            m = 0
            ok = True
            for d in str(v):
                b = 1 << int(d)
                if m & b:
                    ok = False
                    break
                m |= b
            masks.append(m)
            val_mask.append((v, m) if ok else (0, 0))

        resSum = 0

        def dfs(u: int) -> dict:
            dp = {0: 0}
            for c in children[u]:
                child_dp = dfs(c)
                new_dp = dp.copy()
                for m1, s1 in dp.items():
                    for m2, s2 in child_dp.items():
                        if m1 & m2 == 0:
                            nm = m1 | m2
                            new_dp[nm] = max(new_dp.get(nm, 0), s1 + s2)
                dp = new_dp
            v, vm = val_mask[u]
            if vm:
                for m, s in list(dp.items()):
                    if m & vm == 0:
                        nm = m | vm
                        dp[nm] = max(dp.get(nm, 0), s + v)
            nonlocal resSum
            best = max(dp.values())
            resSum = (resSum + best) % (10**9 + 7)
            return dp

        dfs(0)
        return resSum
```
