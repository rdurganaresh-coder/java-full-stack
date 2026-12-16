[← Back to Trees & Tries](../../README.md)

# 🧩 #783 — Minimum Distance Between BST Nodes (Python)

## 📖 Problem Statement

Given the `root` of a Binary Search Tree (BST), return _the minimum difference between the values of any two different nodes in the tree_.

**Example 1:**

![](../java/images/lc_0783_minimum_distance_between_bst_nodes_img1.jpg)
    
    
    **Input:** root = [4,2,6,1,3]
    **Output:** 1
    

**Example 2:**

![](../java/images/lc_0783_minimum_distance_between_bst_nodes_img2.jpg)
    
    
    **Input:** root = [1,0,48,null,null,12,49]
    **Output:** 1
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 100]`.
  * `0 <= Node.val <= 10^5`



**Note:** This question is the same as 530: <https://leetcode.com/problems/minimum-absolute-difference-in-bst/>

---

## 🐍 Python Solutions

**Python tests:** [`Solution0783_MinimumDistanceBetweenBstNodes_test.py`](../../../../../../test/python/trees/lc_0783_minimum_distance_between_bst_nodes/Solution0783_MinimumDistanceBetweenBstNodes_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0783_MinimumDistanceBetweenBstNodes.py`](./Solution0783_MinimumDistanceBetweenBstNodes.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0783_MinimumDistanceBetweenBstNodes:
    def minDiffInBST(self, root: Optional[TreeNode]) -> int:
        curr_smallest, prev = float("inf"), None
        
        def inorder(node):
            nonlocal curr_smallest, prev
            if node is None:
                return
            
            inorder(node.left)
            if prev is not None:
                curr_smallest = min(curr_smallest, node.val-prev.val)
            prev = node
            inorder(node.right)

        inorder(root)
        return curr_smallest
```
