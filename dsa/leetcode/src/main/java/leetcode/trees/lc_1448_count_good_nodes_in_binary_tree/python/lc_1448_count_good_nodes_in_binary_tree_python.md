[← Back to Trees & Tries](../../README.md)

# 🧩 #1448 — Count Good Nodes in Binary Tree (Python)

## 📖 Problem Statement

Given a binary tree `root`, a node _X_ in the tree is named **good** if in the path from root to _X_ there are no nodes with a value _greater than_ X.

Return the number of **good** nodes in the binary tree.

**Example 1:**

**![](../java/images/lc_1448_count_good_nodes_in_binary_tree_img1.png)**
    
    

    **Input:** root = [3,1,4,3,null,1,5]

    **Output:** 4

    **Explanation:** Nodes in blue are **good**.

    Root Node (3) is always a good node.

    Node 4 -> (3,4) is the maximum value in the path starting from the root.

    Node 5 -> (3,4,5) is the maximum value in the path

    Node 3 -> (3,1,3) is the maximum value in the path.

**Example 2:**

**![](../java/images/lc_1448_count_good_nodes_in_binary_tree_img2.png)**
    
    

    **Input:** root = [3,3,null,4,2]

    **Output:** 3

    **Explanation:** Node 2 -> (3, 3, 2) is not good, because "3" is higher than it.

**Example 3:**
    
    

    **Input:** root = [1]

    **Output:** 1

    **Explanation:** Root is considered as **good**.

**Constraints:**

  * The number of nodes in the binary tree is in the range `[1, 10^5]`.
  * Each node's value is between `[-10^4, 10^4]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1448_CountGoodNodesInBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_1448_count_good_nodes_in_binary_tree/Solution1448_CountGoodNodesInBinaryTree_Approach1_test.py) · [`Solution1448_CountGoodNodesInBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_1448_count_good_nodes_in_binary_tree/Solution1448_CountGoodNodesInBinaryTree_Approach2_test.py)

### 🐍 Python 1: Simple DFS + Recursion Full Guide | O(n) + O(h) | C++ ✔️ — [`Solution1448_CountGoodNodesInBinaryTree_Approach1.py`](./Solution1448_CountGoodNodesInBinaryTree_Approach1.py)

#### 📝 Explanation

<!-- # Good Nodes in Binary Tree 🌳 -->

**Intuition**

Picture yourself walking down a mountain trail from the peak to various points. A "good" spot is one where you haven't encountered any higher elevation than your current position during your journey from the peak.

In our binary tree problem, we're doing something similar - for each node, we check if it's "good" by ensuring no node in the path from root to this node has a value greater than the current node's value.

The key insight? As we traverse down the tree, we need to keep track of the maximum value we've seen so far on the current path. If the current node's value is more than or equal to (`>=`) this maximum, then it's a "good" node!

**Approach**

We're essentially doing a tree traversal while keeping track of one piece of information (the max value seen so far). Each node gets to be judged only against its ancestors, not its cousins or nodes from other branches!

Let's break this down step by step with some visual magic:

**The Big Picture**

**Algorithm Flow**

**Step-by-Step Walkthrough**

Let's trace through our example tree:

**Test Cases**

**Test Case 1: Basic Example**

**Test Case 2: All Nodes Good (Increasing Path)**

**Test Case 3: Only Root Good**

**Test Case 4: Single Node**

**Complexity Analysis**

**Time Complexity: $$O(n)$$**

- We visit each node in the tree exactly once
- At each node, we do constant time operations (comparison, max calculation)
- Since there are $$n$$ nodes, total time is $$O(n)$$

**Space Complexity: $$O(h)$$ where h is the height of the tree**

- The space is used by the recursion stack
- In the worst case (skewed tree), $$h = n$$, so $$O(n)$$
- In the best case (balanced tree), $$h = log(n)$$, so $$O(log n)$$
- Average case for a random binary tree is $$O(log n)$$

<!-- ## The Code

 -->

**Key Insights**

1. **Root is always good**: Since there's no path before the root, it's automatically a good node
2. **Path-dependent**: We need to track the maximum value seen on the current path, not globally
3. **DFS traversal**: We use depth-first search to explore each path from root to leaves
4. **Greedy approach**: At each node, we only need to know the maximum value seen so far on this specific path

_Explanation source: [original post](https://leetcode.com/problems/count-good-nodes-in-binary-tree/solutions/7181534/)_

```python
# Definition for a binary tree node.
class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution1448_CountGoodNodesInBinaryTree_Approach1:
    def goodNodes(self, root: TreeNode) -> int:
        # helper dfs returns count of good nodes from this node down
        def dfs(node, max_so_far):
            if not node:
                return 0  # base case: null node, 0 good nodes

            # is this node good?
            count = 1 if node.val >= max_so_far else 0

            # update max for children
            new_max = max(max_so_far, node.val)

            # count good nodes in left and right subtrees
            count += dfs(node.left, new_max)
            count += dfs(node.right, new_max)

            return count

        return dfs(root, root.val)
```

### 🐍 Python 2: NeetCode Python — [`Solution1448_CountGoodNodesInBinaryTree_Approach2.py`](./Solution1448_CountGoodNodesInBinaryTree_Approach2.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution1448_CountGoodNodesInBinaryTree_Approach2:
    def goodNodes(self, root: TreeNode) -> int:
        def dfs(node, maxVal):
            if not node:
                return 0

            res = 1 if node.val >= maxVal else 0
            maxVal = max(maxVal, node.val)
            res += dfs(node.left, maxVal)
            res += dfs(node.right, maxVal)
            return res

        return dfs(root, root.val)
```
