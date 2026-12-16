[← Back to Trees & Tries](../../README.md)

# 🧩 #669 — Trim a Binary Search Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary search tree and the lowest and highest boundaries as `low` and `high`, trim the tree so that all its elements lies in `[low, high]`. Trimming the tree should **not** change the relative structure of the elements that will remain in the tree (i.e., any node's descendant should remain a descendant). It can be proven that there is a **unique answer**.

Return _the root of the trimmed binary search tree_. Note that the root may change depending on the given bounds.

**Example 1:**

![](../java/images/lc_0669_trim_a_binary_search_tree_img1.jpg)
    
    
    **Input:** root = [1,0,2], low = 1, high = 2
    **Output:** [1,null,2]
    

**Example 2:**

![](../java/images/lc_0669_trim_a_binary_search_tree_img2.jpg)
    
    
    **Input:** root = [3,0,4,null,2,null,null,1], low = 1, high = 3
    **Output:** [3,2,null,1]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `0 <= Node.val <= 10^4`
  * The value of each node in the tree is **unique**.
  * `root` is guaranteed to be a valid binary search tree.
  * `0 <= low <= high <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0669_TrimABinarySearchTree_test.py`](../../../../../../test/python/trees/lc_0669_trim_a_binary_search_tree/Solution0669_TrimABinarySearchTree_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0669_TrimABinarySearchTree.py`](./Solution0669_TrimABinarySearchTree.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0669_TrimABinarySearchTree:
    def trimBST(self, root: Optional[TreeNode], low: int, high: int) -> Optional[TreeNode]:
        if not root:
            return None

        if root.val > high:
            return self.trimBST(root.left, low, high)

        if root.val < low:
            return self.trimBST(root.right, low, high)

        else:
            root.left = self.trimBST(root.left, low, high)
            root.right = self.trimBST(root.right, low, high)
            return root
```
