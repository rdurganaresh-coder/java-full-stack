[← Back to Trees & Tries](../../README.md)

# 🧩 #98 — Validate Binary Search Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, _determine if it is a valid binary search tree (BST)_.

A **valid BST** is defined as follows:

  * The left subtree of a node contains only nodes with keys **strictly less than** the node's key.
  * The right subtree of a node contains only nodes with keys **strictly greater than** the node's key.
  * Both the left and right subtrees must also be binary search trees.



**Example 1:**

![](../java/images/lc_0098_validate_binary_search_tree_img1.jpg)
    
    
    **Input:** root = [2,1,3]
    **Output:** true
    

**Example 2:**

![](../java/images/lc_0098_validate_binary_search_tree_img2.jpg)
    
    
    **Input:** root = [5,1,4,null,null,3,6]
    **Output:** false
    **Explanation:** The root node's value is 5 but its right child's value is 4.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-2^31 <= Node.val <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0098_ValidateBinarySearchTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0098_validate_binary_search_tree/Solution0098_ValidateBinarySearchTree_Approach1_test.py) · [`Solution0098_ValidateBinarySearchTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0098_validate_binary_search_tree/Solution0098_ValidateBinarySearchTree_Approach2_test.py)

### 🐍 Python 1: 🔥Easiest Way | Dry Run With Diagrams | Beginner Friendly | Beats 100% — [`Solution0098_ValidateBinarySearchTree_Approach1.py`](./Solution0098_ValidateBinarySearchTree_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To validate a Binary Search Tree (BST), we need to check two main properties for every node:

1. All nodes in the left subtree must have a value less than the node's value.

2. All nodes in the right subtree must have a value greater than the node's value.

A simple recursive approach would be to check a node's children, but that's insufficient. For example, a node's value might be less than its parent but greater than a node higher up in the tree. To handle this, we need to pass down a valid range of values for each node. As we traverse down the tree, we narrow this range. A node is valid if its value falls within the current range.

**Approach**

<!-- Describe your approach to solving the problem. -->
We'll use a recursive helper function isBSTUtil(node, min, max) that takes the current node and the valid range [min, max] as arguments.

1. Initially, we call this function with the root of the tree and a range of [LLONG_MIN, LLONG_MAX] to cover all possible integer values.

2. In the recursive step, we check if the current node is valid.

- If node is nullptr (empty), it's a valid BST subtree, so we return true.

- If node->val is not within the (min, max) range, it violates the BST property, so we return false.

3. If the current node is valid, we recursively check its children:

- For the left child, we update the range to (min, node->val). This ensures all nodes in the left subtree are less than the current node's value.

- For the right child, we update the range to (node->val, max). This ensures all nodes in the right subtree are greater than the current node's value.

4. The function returns true only if both recursive calls for the left and right subtrees also return true.

This approach ensures that every node is validated against the appropriate constraints, which are defined by its ancestors. Using long long for the range boundaries is crucial to handle cases where the node values can be at the maximum or minimum integer limits (INT_MAX or INT_MIN).

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
We visit each node in the tree exactly once. The work done at each node (a few comparisons and two recursive calls) is constant. Therefore, the total time complexity is linear with respect to the number of nodes, n.

- Space complexity: $$O(h)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
The space complexity is determined by the maximum depth of the recursion call stack, which is equal to the height h of the tree. In the worst-case scenario (a skewed tree), h can be n. In the best case (a balanced tree), h is log(n).

**Dry Run**

Let's analyze this approach through an example walkthrough.

**Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/validate-binary-search-tree/solutions/7207912/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0098_ValidateBinarySearchTree_Approach1:
    def isValidBST(self, root: Optional[TreeNode]) -> bool:
        def validate(node, min_val, max_val):
            if not node:
                return True
            if not (min_val < node.val < max_val):
                return False

            return (validate(node.left, min_val, node.val) and
                    validate(node.right, node.val, max_val))

        return validate(root, float('-inf'), float('inf'))
```

### 🐍 Python 2: NeetCode Python — [`Solution0098_ValidateBinarySearchTree_Approach2.py`](./Solution0098_ValidateBinarySearchTree_Approach2.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0098_ValidateBinarySearchTree_Approach2:
    def isValidBST(self, root: TreeNode) -> bool:
        def valid(node, left, right):
            if not node:
                return True
            if not (left < node.val < right):
                return False

            return valid(node.left, left, node.val) and valid(
                node.right, node.val, right
            )

        return valid(root, float("-inf"), float("inf"))
```
