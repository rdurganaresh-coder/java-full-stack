[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3378 — Count Connected Components in LCM Graph (Python)

## 📖 Problem Statement

You are given an array of integers `nums` of size `n` and a **positive** integer `threshold`.

There is a graph consisting of `n` nodes with the `i^th` node having a value of `nums[i]`. Two nodes `i` and `j` in the graph are connected via an **undirected** edge if `lcm(nums[i], nums[j]) <= threshold`.

Return the number of **connected components** in this graph.

A **connected component** is a subgraph of a graph in which there exists a path between any two vertices, and no vertex of the subgraph shares an edge with a vertex outside of the subgraph.

The term `lcm(a, b)` denotes the **least common multiple** of `a` and `b`.

**Example 1:**

**Input:** nums = [2,4,8,3,9], threshold = 5

**Output:** 4

**Explanation:**

![](../java/images/lc_3378_count_connected_components_in_lcm_graph_img1.png)

The four connected components are `(2, 4)`, `(3)`, `(8)`, `(9)`.

**Example 2:**

**Input:** nums = [2,4,8,3,9,12], threshold = 10

**Output:** 2

**Explanation:**

![](../java/images/lc_3378_count_connected_components_in_lcm_graph_img2.png)

The two connected components are `(2, 3, 4, 8, 9)`, and `(12)`.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * All elements of `nums` are unique.
  * `1 <= threshold <= 2 * 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3378_CountConnectedComponentsInLcmGraph_test.py`](../../../../../../test/python/math_bits/lc_3378_count_connected_components_in_lcm_graph/Solution3378_CountConnectedComponentsInLcmGraph_test.py)

### 🐍 Python 1:  Clean, Easy & Efficient DSU Solution 🚀🔥  — [`Solution3378_CountConnectedComponentsInLcmGraph.py`](./Solution3378_CountConnectedComponentsInLcmGraph.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->The problem is solved using a Disjoint Set Union (DSU) to group numbers that can be connected based on their multiples. We iterate through the sorted array, merging numbers with their multiples if they exceed the threshold. Finally, we count unique representatives to determine the number of connected components. 🚀
---
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Sort nums and initialize a Disjoint Set Union (DSU) for efficient merging.
2. Iterate through nums, linking each number to all its multiples ≤ threshold to form connected components.
3. Apply path compression to ensure all elements point to their representative parent.
4. Count unique parents in DSU to determine the number of connected components. 🚀
---
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
1. Sorting `nums`: *$$O(nlogn)$$*
1. DSU operations (`find` and `union_by_size`): Nearly constant time
*$$O(α(n))$$* per operation due to path compression and union by size.
1. Iterating through `nums` and merging multiples:
Each number num processes all its multiples up to threshold, which is roughly *$$O(nlogM)$$*, where M is the maximum value in nums.
Thus, the overall time complexity is approximately **O(nlogn+nlogM)**.

- Space complexity:
O(n) for disjoint set.
---

_Explanation source: [original post](https://leetcode.com/problems/count-connected-components-in-lcm-graph/solutions/6378793/)_

```python
class DisjointSet:
    def __init__(self):
        self.par = {}  # Stores the parent (or representative) of each set
        self.size = defaultdict(lambda: 1)  # Tracks the size of each set for union by size

    def find(self, node):
        """Finds the ultimate parent (representative) of the set containing 'node'.
        Implements path compression to optimize future queries."""
        if node not in self.par:  # If node is not present, initialize it as its own parent
            self.par[node] = node
        if node != self.par[node]:  # If node is not its own parent, recursively find its leader
            self.par[node] = self.find(self.par[node])  # Path compression
        return self.par[node]

    def union_by_size(self, u, v):
        """Merges the sets containing 'u' and 'v' using union by size.
        The smaller set is merged into the larger set to optimize tree depth."""
        ulp_u = self.find(u)  # Find the ultimate parent of 'u'
        ulp_v = self.find(v)  # Find the ultimate parent of 'v'
        if ulp_u == ulp_v:  # If both belong to the same set, do nothing
            return 
        if self.size[ulp_u] > self.size[ulp_v]:  # Merge the smaller set into the larger one
            self.size[ulp_u] += self.size[ulp_v]
            self.par[ulp_v] = ulp_u
        else:
            self.size[ulp_v] += self.size[ulp_u]
            self.par[ulp_u] = ulp_v  # Attach 'ulp_u' to 'ulp_v'

class Solution3378_CountConnectedComponentsInLcmGraph:
    def countComponents(self, nums: List[int], threshold: int) -> int:        
        dsu = DisjointSet()
        n = len(nums)
        nums.sort()  # Sort the numbers to handle them in increasing order

        # Edge case: If the smallest number is 1, all numbers >= threshold + 1 are in a single component
        if nums[0] == 1:
            idx = bisect.bisect_left(nums, threshold + 1)  # Find index where numbers >= threshold + 1 start
            return n - idx + 1  # Count of elements forming a single component

        # Initialize DSU by adding each number as its own set
        for i, num in enumerate(nums):
            dsu.find(num)  # Ensures every number has an entry in the parent dictionary

            # Try to merge multiples of 'num' with 'num' if they are greater than threshold
            for multiple in range(num + num, threshold + 1, num):
                dsu.union_by_size(num, multiple)

        # Apply path compression to ensure all nodes point to their final representative
        for node in dsu.par:
            dsu.find(node)  

        # Count the number of unique connected components
        return len(set(dsu.par.values()))
```
