[← Back to Trees & Tries](../../README.md)

# 🧩 #3165 — Maximum Sum of Subsequence With Non-adjacent Elements (Python)

## 📖 Problem Statement

You are given an array `nums` consisting of integers. You are also given a 2D array `queries`, where `queries[i] = [pos_i, x_i]`.

For query `i`, we first set `nums[pos_i]` equal to `x_i`, then we calculate the answer to query `i` which is the **maximum** sum of a subsequence of `nums` where **no two adjacent elements are selected**.

Return the _sum_ of the answers to all queries.

Since the final answer may be very large, return it **modulo** `10^9 + 7`.

A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**

**Input:** nums = [3,5,9], queries = [[1,-2],[0,-3]]

**Output:** 21

**Explanation:**  
After the 1^st query, `nums = [3,-2,9]` and the maximum sum of a subsequence with non-adjacent elements is `3 + 9 = 12`.  
After the 2^nd query, `nums = [-3,-2,9]` and the maximum sum of a subsequence with non-adjacent elements is 9.

**Example 2:**

**Input:** nums = [0,-1], queries = [[0,-5]]

**Output:** 0

**Explanation:**  
After the 1^st query, `nums = [-5,-1]` and the maximum sum of a subsequence with non-adjacent elements is 0 (choosing an empty subsequence).

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `-10^5 <= nums[i] <= 10^5`
  * `1 <= queries.length <= 5 * 10^4`
  * `queries[i] == [pos_i, x_i]`
  * `0 <= pos_i <= nums.length - 1`
  * `-10^5 <= x_i <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach1_test.py`](../../../../../../test/python/trees/lc_3165_maximum_sum_of_subsequence_with_non_adjacent_elements/Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach1_test.py) · [`Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach2_test.py`](../../../../../../test/python/trees/lc_3165_maximum_sum_of_subsequence_with_non_adjacent_elements/Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach2_test.py)

### 🐍 Python 1: Good Question || Beats 98% || Segment Tree — [`Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach1.py`](./Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach1.py)

#### 📝 Explanation

**Intuition**

The problem asks for the maximum sum of a subsequence with no two adjacent elements (the classic “house robber” / maximum-weight independent set on a path) after each point update, and then sum those answers.
For a single array the recurrence is dp[i] = max(dp[i-1], dp[i-2] + nums[i]). To support many point updates efficiently we need a data structure that can recompute the overall dp quickly after a single element change.
A segment tree can do that if each segment stores enough information to represent how that segment transforms local DP states. A small fixed-size DP representation (a 2×2 matrix in the max-plus semiring) captures how the best sums inside a segment depend on whether the neighbor immediately to the left or right of the segment is taken. Two such matrices can be merged with a max-plus “matrix multiplication” to get the matrix for the larger segment. This lets us update a single element in O(log n) and read the global answer from the root.

**Approach**

Represent each segment by a 2×2 matrix M where M[a][b] (a,b ∈ {0,1}) is the maximum sum achievable inside the segment assuming:
a = 1 means the element immediately to the left of the segment (outside the segment) is taken,
a = 0 means that left neighbor is not taken,
b = 1 means the element immediately to the right of the segment (outside the segment) is taken,
b = 0 means that right neighbor is not taken. This encoding allows handling the adjacency constraint at segment boundaries.
For a single element value x the corresponding leaf matrix is:
M[0][0] = 0 (if left neighbor not taken and right neighbor not taken, we may choose to skip this element → 0),
M[0][1] = 0 (right neighbor taken means this element cannot be taken; best is 0),
M[1][0] = x (left neighbor taken forbids taking the previous element but allows taking this one if not adjacent conflict exists in the representation — the chosen encoding produces x here),
M[1][1] = -inf (both neighbors taken makes it impossible to take this element because of adjacency, encoded as -inf to forbid that state). In the code the leaf is stored as the tuple (M[0][0], M[0][1], M[1][0], M[1][1]) = (0,0,x,-INF).
To merge two adjacent segments with matrices A (right segment) and B (left segment) we compute C = A ⊗ B where multiplication is defined in the max-plus semiring:
C[i][j] = max_k (A[i][k] + B[k][j]) for k = 0,1. The code implements this explicitly for all 4 entries. This corresponds to picking whether the middle boundary element (between the two segments) is considered taken or not (k=0 or 1) and combining the best values from both sides.
Build a segment tree of these 2×2 matrices. The initial build sets leaf matrices from the initial nums and merges upward.
For each query (pos, x):
Update the leaf at pos with leaf_matrix(x).
Recompute matrices up the tree (O(log n) merges).
The overall best subsequence sum for the whole array is derived from the root matrix: the code takes the maximum between root[0] (root[0][0]) and root[2] (root[1][0] in tuple ordering). These correspond to the best achievable sums when the imaginary external right neighbor is considered not taken (column index 0), taking the best over left-neighbor being 0 or 1. That yields the maximum valid sum for the whole array.
Accumulate that result modulo 1e9+7 into the running total.
Return the accumulated total mod 1e9+7.
The 2×2 matrix per segment encodes exactly the local DP possibilities that matter for merging segments (how choosing/not choosing endpoints affects the interior). Combining segments by max-plus matrix multiplication correctly accounts for the constraint that adjacent elements cannot both be selected, because when merging you consider whether the boundary element between the two segments is taken (k) and only combine compatible states.
The root matrix therefore captures the optimum sums for the entire array under the required adjacency constraints; reading the correct entries gives the final optimal subsequence sum after any updates.
Each point update only affects O(log n) nodes in the tree and each merge is a constant-time operation on 2×2 matrices, so updates are efficient.

**Complexity**

- Time complexity:
Building the tree: O(n).
Each query: O(log n) merges, each merge constant work → O(log n) per query.
For q queries total time O(n + q log n).

- Space complexity:
O(size) for the segment tree arrays, where size is the next power of two ≥ n, so O(n) overall. Each node stores a constant-size tuple (4 numbers), so extra memory is linear in n.

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-subsequence-with-non-adjacent-elements/solutions/7181914/)_

```python
from typing import List
class Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach1:
    def maximumSumSubsequence(self, nums: List[int], queries: List[List[int]]) -> int:
        n = len(nums)
        NEG = -10**18
        size = 1
        while size < n:
            size <<= 1
        seg = [(0,0,NEG,NEG)] * (2*size)
        def leaf_matrix(x):
            return (0,0,x,NEG)
        for i in range(n):
            seg[size + i] = leaf_matrix(nums[i])
        for i in range(size - 1, 0, -1):
            L = seg[2*i]
            R = seg[2*i+1]
            a00,a01,a10,a11 = R
            b00,b01,b10,b11 = L
            c00 = a00 + b00 if a00 + b00 >= a01 + b10 else a01 + b10
            c01 = a00 + b01 if a00 + b01 >= a01 + b11 else a01 + b11
            c10 = a10 + b00 if a10 + b00 >= a11 + b10 else a11 + b10
            c11 = a10 + b01 if a10 + b01 >= a11 + b11 else a11 + b11
            seg[i] = (c00,c01,c10,c11)
        mod = 10**9 + 7
        total = 0
        for pos, x in queries:
            idx = size + pos
            seg[idx] = leaf_matrix(x)
            idx //= 2
            while idx >= 1:
                L = seg[2*idx]
                R = seg[2*idx+1]
                a00,a01,a10,a11 = R
                b00,b01,b10,b11 = L
                c00 = a00 + b00 if a00 + b00 >= a01 + b10 else a01 + b10
                c01 = a00 + b01 if a00 + b01 >= a01 + b11 else a01 + b11
                c10 = a10 + b00 if a10 + b00 >= a11 + b10 else a11 + b10
                c11 = a10 + b01 if a10 + b01 >= a11 + b11 else a11 + b11
                seg[idx] = (c00,c01,c10,c11)
                idx //= 2
            root = seg[1]
            res = root[0] if root[0] >= root[2] else root[2]
            total = (total + res) % mod
            nums[pos] = x
        return total
```

### 🐍 Python 2: Python3. Using Segment Tree. Kind of Clean solution. Build + Update in a single function.  — [`Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach2.py`](./Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-subsequence-with-non-adjacent-elements/solutions/7165910/)_

```python
class Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements_Approach2:
    def maximumSumSubsequence(self, x: List[int], q: List[List[int]]) -> int:

        class tree_node:

            def __init__(self):
                self.l = None
                self.r = None

                self.res = [[0 for i in range(2)] for j in range(2)]

        n = len(x)
        def update(ii,jj, node, ind = -1, val = -1, mode = 1):

            if mode==0:
                if ind<ii or ind>jj:
                    return

            if ii==jj:
                if mode==0:
                    node.res[1][1] = val 
                else:
                    node.res[1][1] = x[ii] 

            else:

                m = (ii+jj)//2

                if node.l == None:
                    node.l = tree_node()
                if node.r == None:
                    node.r = tree_node()


                update(ii,m,node.l, ind,val, mode)
                update(m+1,jj,node.r, ind,val, mode)

                for i in range(2):
                    for j in range(2):
                        node.res[i][j] = max(0, 
                        node.l.res[i][0] + node.r.res[1][j], 
                        node.l.res[i][1] + node.r.res[0][j])


        root = tree_node()

        update(0,n-1,root)

        mo = (10**9) + 7
        res = 0

        for i,j in q:
            update(0,n-1,root,i,j, 0)
            res = (res + 
            max(max(l) for l in root.res) 
            )%mo

        return res
```
