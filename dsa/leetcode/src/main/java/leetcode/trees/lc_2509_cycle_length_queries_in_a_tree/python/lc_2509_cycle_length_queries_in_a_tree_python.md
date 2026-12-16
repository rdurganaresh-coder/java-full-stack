[← Back to Trees & Tries](../../README.md)

# 🧩 #2509 — Cycle Length Queries in a Tree (Python)

## 📖 Problem Statement

You are given an integer `n`. There is a **complete binary tree** with `2^n - 1` nodes. The root of that tree is the node with the value `1`, and every node with a value `val` in the range `[1, 2^n - 1 - 1]` has two children where:

  * The left node has the value `2 * val`, and
  * The right node has the value `2 * val + 1`.



You are also given a 2D integer array `queries` of length `m`, where `queries[i] = [a_i, b_i]`. For each query, solve the following problem:

  1. Add an edge between the nodes with values `a_i` and `b_i`.
  2. Find the length of the cycle in the graph.
  3. Remove the added edge between nodes with values `a_i` and `b_i`.



**Note** that:

  * A **cycle** is a path that starts and ends at the same node, and each edge in the path is visited only once.
  * The length of a cycle is the number of edges visited in the cycle.
  * There could be multiple edges between two nodes in the tree after adding the edge of the query.



Return _an array_`answer` _of length_`m` _where_ `answer[i]` _is the answer to the_ `i^th` _query._

**Example 1:**

![](../java/images/lc_2509_cycle_length_queries_in_a_tree_img1.png)
    
    
    **Input:** n = 3, queries = [[5,3],[4,7],[2,3]]
    **Output:** [4,5,3]
    **Explanation:** The diagrams above show the tree of 2^3 - 1 nodes. Nodes colored in red describe the nodes in the cycle after adding the edge.
    - After adding the edge between nodes 3 and 5, the graph contains a cycle of nodes [5,2,1,3]. Thus answer to the first query is 4. We delete the added edge and process the next query.
    - After adding the edge between nodes 4 and 7, the graph contains a cycle of nodes [4,2,1,3,7]. Thus answer to the second query is 5. We delete the added edge and process the next query.
    - After adding the edge between nodes 2 and 3, the graph contains a cycle of nodes [2,1,3]. Thus answer to the third query is 3. We delete the added edge.
    

**Example 2:**

![](../java/images/lc_2509_cycle_length_queries_in_a_tree_img2.png)
    
    
    **Input:** n = 2, queries = [[1,2]]
    **Output:** [2]
    **Explanation:** The diagram above shows the tree of 2^2 - 1 nodes. Nodes colored in red describe the nodes in the cycle after adding the edge.
    - After adding the edge between nodes 1 and 2, the graph contains a cycle of nodes [2,1]. Thus answer for the first query is 2. We delete the added edge.
    

**Constraints:**

  * `2 <= n <= 30`
  * `m == queries.length`
  * `1 <= m <= 10^5`
  * `queries[i].length == 2`
  * `1 <= a_i, b_i <= 2^n - 1`
  * `a_i != b_i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2509_CycleLengthQueriesInATree_Approach1_test.py`](../../../../../../test/python/trees/lc_2509_cycle_length_queries_in_a_tree/Solution2509_CycleLengthQueriesInATree_Approach1_test.py) · [`Solution2509_CycleLengthQueriesInATree_Approach2_test.py`](../../../../../../test/python/trees/lc_2509_cycle_length_queries_in_a_tree/Solution2509_CycleLengthQueriesInATree_Approach2_test.py) · [`Solution2509_CycleLengthQueriesInATree_Approach3_test.py`](../../../../../../test/python/trees/lc_2509_cycle_length_queries_in_a_tree/Solution2509_CycleLengthQueriesInATree_Approach3_test.py)

### 🐍 Python 1: Cycle Length Queries in a Tree | Depth Alignment + Recursive LCA — [`Solution2509_CycleLengthQueriesInATree_Approach1.py`](./Solution2509_CycleLengthQueriesInATree_Approach1.py)

#### 📝 Explanation

**2509. Cycle Length Queries in a Tree**

**Intuition**

In a complete binary tree, every node has a unique path to the root.

When an edge is added between two nodes `a` and `b`, exactly one cycle is formed. This cycle consists of:

* The newly added edge `(a, b)`.
* The original path between `a` and `b` in the tree.

Therefore, the cycle length is simply:

To compute the distance efficiently, we find the Lowest Common Ancestor (LCA) of the two nodes.

If `x` is the LCA of `a` and `b`, then:

So,

Since the tree is a complete binary tree with heap-like numbering, the depth of a node can be calculated as:

---

**Approach**

For every query `[a, b]`:

1. Find the Lowest Common Ancestor (LCA) of `a` and `b`.

2. Compute the depth of `a`, `b`, and the LCA using `floor(log2(node))`.

3. Apply the distance formula:

4. Add `1` for the newly inserted edge to obtain the cycle length.

5. Store the answer.

The LCA function first aligns both nodes at the same depth and then recursively moves them upward until their common ancestor is found.

---

**Complexity**

* **Time Complexity:** `O(m log N)`

  Where:

  * `m` is the number of queries.
  * `N = 2^n - 1` is the number of nodes.

  Each LCA computation takes `O(log N)` time.

* **Space Complexity:** `O(1)`

  Ignoring the output array, only a constant amount of extra space is used.

---

_Explanation source: [original post](https://leetcode.com/problems/cycle-length-queries-in-a-tree/solutions/8332372/)_

```python
class Solution2509_CycleLengthQueriesInATree_Approach1:
    def cycleLengthQueries(self, n: int, queries: List[List[int]]) -> List[int]:
        def lca(n1,n2):
            depth_n1=math.floor(log(n1,2))
            depth_n2=math.floor(log(n2,2))
            diff=depth_n2-depth_n1
            if diff<0:
                diff=-diff
                n1,n2=n2,n1
            n2>>=diff
            if n1==n2:
                return n1
            i=0
            while i<n and n1//(2**(i+1))!=n2//(2**(i+1)):
                i+=1
            return lca(n1//2**(i+1),n2//2**(i+1))
        ans=[]
        for i in queries:
            x=lca(i[0],i[1])
            ans.append(math.floor(log(i[0],2))+math.floor(log(i[1],2))-2*math.floor(log(x,2))+1)
        return ans
```

### 🐍 Python 2: Cycle Length Queries in a Tree (2509Q) — [`Solution2509_CycleLengthQueriesInATree_Approach2.py`](./Solution2509_CycleLengthQueriesInATree_Approach2.py)

#### 📝 Explanation

**Intuition**

- A complete binary tree can be seen as a heap-like structure where each node `v` has its parent at `v // 2`.

- When we add an extra edge between two nodes `a` and `b`, the only possible cycle formed is the path from `a → LCA(a, b) → b` plus the direct edge `(a, b)`.

- Therefore, the cycle length is simply the distance from `a` to `b` in the tree plus one.

---

**Approach**

1. For each query `(a, b)`:

   * Initialize cycle length `t = 1` (counting the added edge).
   * While `a != b`:

     * Move the larger of `a` or `b` up to its parent (`a //= 2` or `b //= 2`).
     * Increment `t`.
   * Append `t` to the result.
2. Return the result array.

**Why this works:**
The loop finds the lowest common ancestor (LCA) by moving up both nodes until they meet. Each step contributes one edge to the cycle length.

---

**Complexity**

* **Time Complexity:** `O(m * log n)`
  Each query takes at most `O(log n)` steps (tree height).
* **Space Complexity:** `O(1)` apart from the output.

---

**Programming Languages**

---

**Result**

This solution efficiently finds the cycle length for each query using parent traversal in a complete binary tree accordingly.

---

_Explanation source: [original post](https://leetcode.com/problems/cycle-length-queries-in-a-tree/solutions/7118068/)_

```python
from typing import List

class Solution2509_CycleLengthQueriesInATree_Approach2:
    def cycleLengthQueries(self, n: int, queries: List[List[int]]) -> List[int]:
        ans = []
        for a, b in queries:
            t = 1  # start with the extra edge
            while a != b:
                if a > b:
                    a //= 2
                else:
                    b //= 2
                t += 1
            ans.append(t)
        return ans
```

### 🐍 Python 3: Python Solution — [`Solution2509_CycleLengthQueriesInATree_Approach3.py`](./Solution2509_CycleLengthQueriesInATree_Approach3.py)

#### 📝 Explanation

**Please Upvote!**

Find LCA.
Number of moves = distance.
Cycle length = moves + 1

_Explanation source: [original post](https://leetcode.com/problems/cycle-length-queries-in-a-tree/solutions/8417822/)_

```python
class Solution2509_CycleLengthQueriesInATree_Approach3:
    def cycleLengthQueries(self, n: int, queries: List[List[int]]) -> List[int]:
        ans = []

        for a, b in queries:
            length = 1

            while a != b:
                if a > b:
                    a //= 2
                else:
                    b //= 2
                length += 1

            ans.append(length)

        return ans
```
