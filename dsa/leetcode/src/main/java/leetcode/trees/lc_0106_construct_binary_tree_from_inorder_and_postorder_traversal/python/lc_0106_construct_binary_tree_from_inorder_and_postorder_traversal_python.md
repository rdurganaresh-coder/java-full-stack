[← Back to Trees & Tries](../../README.md)

# 🧩 #106 — Construct Binary Tree from Inorder and Postorder Traversal (Python)

## 📖 Problem Statement

Given two integer arrays `inorder` and `postorder` where `inorder` is the inorder traversal of a binary tree and `postorder` is the postorder traversal of the same tree, construct and return _the binary tree_.

**Example 1:**

![](../java/images/lc_0106_construct_binary_tree_from_inorder_and_postorder_traversal_img1.jpg)
    
    
    **Input:** inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]
    **Output:** [3,9,20,null,null,15,7]
    

**Example 2:**
    
    
    **Input:** inorder = [-1], postorder = [-1]
    **Output:** [-1]
    

**Constraints:**

  * `1 <= inorder.length <= 3000`
  * `postorder.length == inorder.length`
  * `-3000 <= inorder[i], postorder[i] <= 3000`
  * `inorder` and `postorder` consist of **unique** values.
  * Each value of `postorder` also appears in `inorder`.
  * `inorder` is **guaranteed** to be the inorder traversal of the tree.
  * `postorder` is **guaranteed** to be the postorder traversal of the tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0106_ConstructBinaryTreeFromInorderAndPostorderTraversal_test.py`](../../../../../../test/python/trees/lc_0106_construct_binary_tree_from_inorder_and_postorder_traversal/Solution0106_ConstructBinaryTreeFromInorderAndPostorderTraversal_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0106_ConstructBinaryTreeFromInorderAndPostorderTraversal.py`](./Solution0106_ConstructBinaryTreeFromInorderAndPostorderTraversal.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0106_ConstructBinaryTreeFromInorderAndPostorderTraversal:
    def buildTree(self, inorder: List[int], postorder: List[int]) -> Optional[TreeNode]:
        def buildTreeHelper(left, right):
            if left > right:
                return None

            rootVal = postorder.pop()
            rootNode = TreeNode(rootVal)

            idx = inorderIndexMap[rootVal]
            rootNode.right = buildTreeHelper(idx + 1, right)
            rootNode.left = buildTreeHelper(left, idx - 1)
            return rootNode

        inorderIndexMap = {}
        for (i, val) in enumerate(inorder):
            inorderIndexMap[val] = i

        return buildTreeHelper(0, len(postorder) - 1)
```
