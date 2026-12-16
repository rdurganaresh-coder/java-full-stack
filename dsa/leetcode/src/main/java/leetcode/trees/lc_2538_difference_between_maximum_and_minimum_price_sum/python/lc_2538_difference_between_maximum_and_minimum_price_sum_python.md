[← Back to Trees & Tries](../../README.md)

# 🧩 #2538 — Difference Between Maximum and Minimum Price Sum (Python)

## 📖 Problem Statement

There exists an undirected and initially unrooted tree with `n` nodes indexed from `0` to `n - 1`. You are given the integer `n` and a 2D integer array `edges` of length `n - 1`, where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

Each node has an associated price. You are given an integer array `price`, where `price[i]` is the price of the `i^th` node.

The **price sum** of a given path is the sum of the prices of all nodes lying on that path.

The tree can be rooted at any node `root` of your choice. The incurred **cost** after choosing `root` is the difference between the maximum and minimum **price sum** amongst all paths starting at `root`.

Return _the**maximum** possible **cost**_ _amongst all possible root choices_.

**Example 1:**

![](../java/images/lc_2538_difference_between_maximum_and_minimum_price_sum_img1.png)
    
    
    **Input:** n = 6, edges = [[0,1],[1,2],[1,3],[3,4],[3,5]], price = [9,8,7,6,10,5]
    **Output:** 24
    **Explanation:** The diagram above denotes the tree after rooting it at node 2. The first part (colored in red) shows the path with the maximum price sum. The second part (colored in blue) shows the path with the minimum price sum.
    - The first path contains nodes [2,1,3,4]: the prices are [7,8,6,10], and the sum of the prices is 31.
    - The second path contains the node [2] with the price [7].
    The difference between the maximum and minimum price sum is 24. It can be proved that 24 is the maximum cost.
    

**Example 2:**

![](../java/images/lc_2538_difference_between_maximum_and_minimum_price_sum_img2.png)
    
    
    **Input:** n = 3, edges = [[0,1],[1,2]], price = [1,1,1]
    **Output:** 2
    **Explanation:** The diagram above denotes the tree after rooting it at node 0. The first part (colored in red) shows the path with the maximum price sum. The second part (colored in blue) shows the path with the minimum price sum.
    - The first path contains nodes [0,1,2]: the prices are [1,1,1], and the sum of the prices is 3.
    - The second path contains node [0] with a price [1].
    The difference between the maximum and minimum price sum is 2. It can be proved that 2 is the maximum cost.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `edges.length == n - 1`
  * `0 <= a_i, b_i <= n - 1`
  * `edges` represents a valid tree.
  * `price.length == n`
  * `1 <= price[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum_test.py`](../../../../../../test/python/trees/lc_2538_difference_between_maximum_and_minimum_price_sum/Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum_test.py)

### 🐍 Python 1: Python 3   ||  16 lines , dfs    ||   T/S: 81 % / 55% — [`Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum.py`](./Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum.py)

#### 📝 Explanation

Here's the intuition:

- We assign a three-uple`state`to each node. the root and each leaf gets `(0,price,0)`, and each other link's`state` is determined by the recurence relation in`dfs`. The figure below is for Example 1 in the problem's description.

- Best way to figure it out is to trace it from the recurence relation.  The correct answer is`24`, which is `state[0]` for `node 1`. BTW, if you start from a root other than`0`, the `state` for some nodes may change, but the answer doesn't.

______

Here's the code

[https://leetcode.com/problems/difference-between-maximum-and-minimum-price-sum/submissions/1297179636/](https://leetcode.com/problems/difference-between-maximum-and-minimum-price-sum/submissions/1297179636/)

I think that time complexity is *O*(*N*) and space complexity is *O*(*N*),

_Explanation source: [original post](https://leetcode.com/problems/difference-between-maximum-and-minimum-price-sum/solutions/3062470/)_

```python
class Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum:
    def maxOutput(self, n: int, edges: List[List[int]], 
                                price: List[int]) -> int:

        g = defaultdict(list)
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)

        def dfs(node1, node2 =-1):
            p = price[node1]
            state = (0, p, 0)

            for n in g[node1]:
                if n == node2: continue

                (a1, a2, a3), (b1, b2, b3) = state, dfs(n, node1)

                state = (max(a1, b1, a2 + b3, a3 + b2),
                         max(a2, b2 + p),
                         max(a3, b3 + p))

            return state


        if n <= 2: return sum(price) - min(price)

        for node in range(n):
            if len(g[node]) > 1:
                return dfs(node)[0]
```
