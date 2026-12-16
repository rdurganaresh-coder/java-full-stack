[← Back to Trees & Tries](../../README.md)

# 🧩 #2476 — Closest Nodes Queries in a Binary Search Tree (Python)

## 📖 Problem Statement

You are given the `root` of a **binary search tree** and an array `queries` of size `n` consisting of positive integers.

Find a **2D** array `answer` of size `n` where `answer[i] = [min_i, max_i]`:

  * `min_i` is the **largest** value in the tree that is smaller than or equal to `queries[i]`. If a such value does not exist, add `-1` instead.
  * `max_i` is the **smallest** value in the tree that is greater than or equal to `queries[i]`. If a such value does not exist, add `-1` instead.



Return _the array_ `answer`.

**Example 1:**

![](../java/images/lc_2476_closest_nodes_queries_in_a_binary_search_tree_img1.png)
    
    
    **Input:** root = [6,2,13,1,4,9,15,null,null,null,null,null,null,14], queries = [2,5,16]
    **Output:** [[2,2],[4,6],[15,-1]]
    **Explanation:** We answer the queries in the following way:
    - The largest number that is smaller or equal than 2 in the tree is 2, and the smallest number that is greater or equal than 2 is still 2. So the answer for the first query is [2,2].
    - The largest number that is smaller or equal than 5 in the tree is 4, and the smallest number that is greater or equal than 5 is 6. So the answer for the second query is [4,6].
    - The largest number that is smaller or equal than 16 in the tree is 15, and the smallest number that is greater or equal than 16 does not exist. So the answer for the third query is [15,-1].
    

**Example 2:**

![](../java/images/lc_2476_closest_nodes_queries_in_a_binary_search_tree_img2.png)
    
    
    **Input:** root = [4,null,9], queries = [3]
    **Output:** [[-1,4]]
    **Explanation:** The largest number that is smaller or equal to 3 in the tree does not exist, and the smallest number that is greater or equal to 3 is 4. So the answer for the query is [-1,4].
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 10^5]`.
  * `1 <= Node.val <= 10^6`
  * `n == queries.length`
  * `1 <= n <= 10^5`
  * `1 <= queries[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2476_ClosestNodesQueriesInABinarySearchTree_test.py`](../../../../../../test/python/trees/lc_2476_closest_nodes_queries_in_a_binary_search_tree/Solution2476_ClosestNodesQueriesInABinarySearchTree_test.py)

### 🐍 Python 1: Closest Nodes Queries in a Binary Search Tree — [`Solution2476_ClosestNodesQueriesInABinarySearchTree.py`](./Solution2476_ClosestNodesQueriesInABinarySearchTree.py)

#### 📝 Explanation

**Intuition**

The problem requires us to find the closest values in a Binary Search Tree (BST) for each query. The BST property ensures that an **in-order traversal** yields the elements in sorted order. Using this sorted order, we can efficiently use **binary search** to find the closest values (`mini` and `maxi`) for each query.

**Approach**

1. **In-order Traversal**:
   - Perform an in-order traversal of the BST to collect all the node values in a sorted list. This ensures that we can perform binary search on the list.
   - Time complexity: \(O(n)\), where \(n\) is the number of nodes in the tree.

2. **Binary Search**:
   - For each query, use `bisect_left` from Python's `bisect` module to find the position where the query fits in the sorted list.
   - Determine:
     - `mini`: The largest value smaller than or equal to the query.
     - `maxi`: The smallest value greater than or equal to the query.
   - Time complexity for each query: \(O(\log n)\).

3. **Edge Cases**:
   - If the query is smaller than all values, return `mini = -1`.
   - If the query is larger than all values, return `maxi = -1`.

4. **Combine Results**:
   - For each query, append the `[mini, maxi]` pair to the results list and return the results for all queries.

**Complexity**

- **Time Complexity**:
  - In-order traversal: \(O(n)\)
  - Binary search for \(m\) queries: \(O(m \log n)\)
  - Total: \(O(n + m \log n)\)

- **Space Complexity**:
  - Storing sorted tree values: \(O(n)\)
  - Result list: \(O(m)\)
  - Total: \(O(n + m)\)

_Explanation source: [original post](https://leetcode.com/problems/closest-nodes-queries-in-a-binary-search-tree/solutions/6692558/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution2476_ClosestNodesQueriesInABinarySearchTree:

    def inOrder(self, root, sortedTree):
        if root:
            self.inOrder(root.left, sortedTree)
            sortedTree.append(root.val)
            self.inOrder(root.right, sortedTree)

    def closestNodes(self, root: Optional[TreeNode], queries: List[int]) -> List[List[int]]:
        sortedTree = []
        result = []
        self.inOrder(root, sortedTree)

        for i in queries:
            # Use binary search to find the closest indices
            idx = bisect_left(sortedTree, i)

            # Find the largest value smaller than or equal to the query
            if idx > 0 and (idx == len(sortedTree) or sortedTree[idx] > i):
                mini = sortedTree[idx - 1]
            elif idx < len(sortedTree) and sortedTree[idx] == i:
                mini = i
            else:
                mini = -1

            # Find the smallest value greater than or equal to the query
            if idx < len(sortedTree):
                maxi = sortedTree[idx]
            else:
                maxi = -1

            # Append the result for the current query
            result.append([mini, maxi])

        return result
```
