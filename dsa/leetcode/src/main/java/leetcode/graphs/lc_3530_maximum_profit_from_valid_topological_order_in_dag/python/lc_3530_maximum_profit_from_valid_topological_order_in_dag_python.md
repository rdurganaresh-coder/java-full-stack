[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #3530 — Maximum Profit from Valid Topological Order in DAG (Python)

## 📖 Problem Statement

You are given a **Directed Acyclic Graph (DAG)** with `n` nodes labeled from `0` to `n - 1`, represented by a 2D array `edges`, where `edges[i] = [u_i, v_i]` indicates a directed edge from node `u_i` to `v_i`. Each node has an associated **score** given in an array `score`, where `score[i]` represents the score of node `i`.

You must process the nodes in a **valid topological order**. Each node is assigned a **1-based position** in the processing order.

The **profit** is calculated by summing up the product of each node's score and its position in the ordering.

Return the **maximum** possible profit achievable with an optimal topological order.

A **topological order** of a DAG is a linear ordering of its nodes such that for every directed edge `u → v`, node `u` comes before `v` in the ordering.

**Example 1:**

**Input:** n = 2, edges = [[0,1]], score = [2,3]

**Output:** 8

**Explanation:**

![](../java/images/lc_3530_maximum_profit_from_valid_topological_order_in_dag_img1.png)

Node 1 depends on node 0, so a valid order is `[0, 1]`.

Node | Processing Order | Score | Multiplier | Profit Calculation  
---|---|---|---|---  
0 | 1st | 2 | 1 | 2 × 1 = 2  
1 | 2nd | 3 | 2 | 3 × 2 = 6  
  
The maximum total profit achievable over all valid topological orders is `2 + 6 = 8`.

**Example 2:**

**Input:** n = 3, edges = [[0,1],[0,2]], score = [1,6,3]

**Output:** 25

**Explanation:**

![](../java/images/lc_3530_maximum_profit_from_valid_topological_order_in_dag_img2.png)

Nodes 1 and 2 depend on node 0, so the most optimal valid order is `[0, 2, 1]`.

Node | Processing Order | Score | Multiplier | Profit Calculation  
---|---|---|---|---  
0 | 1st | 1 | 1 | 1 × 1 = 1  
2 | 2nd | 3 | 2 | 3 × 2 = 6  
1 | 3rd | 6 | 3 | 6 × 3 = 18  
  
The maximum total profit achievable over all valid topological orders is `1 + 6 + 18 = 25`.

**Constraints:**

  * `1 <= n == score.length <= 22`
  * `1 <= score[i] <= 10^5`
  * `0 <= edges.length <= n * (n - 1) / 2`
  * `edges[i] == [u_i, v_i]` denotes a directed edge from `u_i` to `v_i`.
  * `0 <= u_i, v_i < n`
  * `u_i != v_i`
  * The input graph is **guaranteed** to be a **DAG**.
  * There are no duplicate edges.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1_test.py`](../../../../../../test/python/graphs/lc_3530_maximum_profit_from_valid_topological_order_in_dag/Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1_test.py) · [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2_test.py`](../../../../../../test/python/graphs/lc_3530_maximum_profit_from_valid_topological_order_in_dag/Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2_test.py) · [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3_test.py`](../../../../../../test/python/graphs/lc_3530_maximum_profit_from_valid_topological_order_in_dag/Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3_test.py)

### 🐍 Python 1: 🔥🔥🔥 Easy O(n*2^n) Python Solution with Video 🔥🔥🔥 — [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1.py`](./Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1.py)

```python
class Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1:
    def maxProfit(self, n: int, edges: List[List[int]], score: List[int]) -> int:
        # - Greedy doesn't work because you might want to use a high scorer to unlock some low scorers
        # - Brute forcing all the topological sorts out there don't work because if there are no edges, the number of
        #   all different valid topological sorts is n! and 22! is already too much (10^21).

        # n = 4; bitmask = 1010 => node 0 is not in the subset, node 1 is, node 2 isn't, and node 3 is.
        # dp[bitmask] => maximum profit we can get once we've placed all the nodes in the bitmask in a topological order.
        # edges = [[0, 1]] then the bitmask 10 is invalid / will never be considered

        necessary_precursors: list[int] = [0] * n
        for u, v in edges:
            necessary_precursors[v] |= (1 << u)

        dp: list[int] = [-1] * (1 << n)

        # Initialization
        dp[0] = 0

        # Transitions
        curr_valid_subsets: list[int] = [0]
        for k in range(n):
            # k will represent the number of nodes we have put so far in our topological order.
            next_curr_valid_subsets: list[int] = []
            for mask in curr_valid_subsets:
                # mask will represent the valid topological ordering of size k
                # we want to create valid topological ordering of size k+1 and compute the max profit we can make
                # with them
                for j in range(n):
                    j_bit_mask: int = (1 << j)
                    if (not mask & j_bit_mask) and (mask & necessary_precursors[j] == necessary_precursors[j]):
                        new_mask = mask | j_bit_mask
                        if dp[new_mask] == -1:
                            next_curr_valid_subsets.append(new_mask)
                        dp[new_mask] = max(
                            dp[new_mask],
                            dp[mask] + (k+1) * score[j]
                        )
            curr_valid_subsets = next_curr_valid_subsets

        return dp[-1]
```

### 🐍 Python 2: Bitmask DP Explained - Python — [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2.py`](./Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
n is very small (n <= 22) so a bitmask DP solutions is possible (2^22 = ~4 * 10^6). Some states aren't valid though since it must be a topological ordering. The bitmask stores which nodes have been visited (if bit *x* = 1, then node *x* has been visited) which we can use to make sure we don't a visit a node again in that ordering, and to make sure we've visited all nodes that must be visited before a given node (to ensure topological order)

You end up with a N * 2^N solution since you run a for loop for each mask to try each next possible node, but a lot of states aren't possible to reach with a topological order which helps with the runtime.

**Approach**

<!-- Describe your approach to solving the problem. -->
See comments in code.
**Complexity**

- Time complexity: O(N * 2^N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(2^N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/solutions/6689473/)_

```python
class Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach2:
    def maxProfit(self, n, edges, score):
        prereq = [0] * n

        for u, v in edges:
            prereq[v] |= (1 << u)

        dp = [-float("inf")] * (1<<n)
        dp[0] = 0

        for mask in range(1 << n):

            #Pruning - ish. Necessary to avoid TLE:
            #impossible to reach
            if dp[mask] == -float("inf"):
                continue

            seen = bin(mask).count("1")

            for nbr in range(n):

                #not seen yet, and have met prereqs
                if not (mask & (1 << nbr)) and (prereq[nbr] & mask) == prereq[nbr]:

                    newMask = mask | (1 << nbr)
                    val = dp[mask] + (seen+1)*score[nbr]

                    #if this permutation of this combination is better, update
                    if val > dp[newMask]:
                        dp[newMask] = val

        return dp[-1]
```

### 🐍 Python 3: Two bit masks — [`Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3.py`](./Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3.py)

```python
class Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3:
    def maxProfit(self, n: int, edges: List[List[int]], score: List[int]) -> int:
        graph = {i:set() for i in range(n)}
        prevs = [0 for i in range(n)]
        for u,v in edges:
            graph[v].add(u)
            prevs[v] |= (1<<u)
        @cache
        def dp(mask):
            T = bin(mask).count('1')
            res = 0
            for i in range(n):
                if (1<<i) & mask == 0:
                    if mask & prevs[i] ==  prevs[i]:
                        res = max(res,(T+1)*score[i]+dp(mask | ((1<<i))))
            return res
        return dp(0)
```
