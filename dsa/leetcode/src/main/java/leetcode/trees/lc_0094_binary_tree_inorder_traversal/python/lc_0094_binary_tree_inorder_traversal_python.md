[← Back to Trees & Tries](../../README.md)

# 🧩 #94 — Binary Tree Inorder Traversal (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _the inorder traversal of its nodes' values_.

**Example 1:**

**Input:** root = [1,null,2,3]

**Output:** [1,3,2]

**Explanation:**

![](../java/images/lc_0094_binary_tree_inorder_traversal_img1.png)

**Example 2:**

**Input:** root = [1,2,3,4,5,null,8,null,null,6,7,9]

**Output:** [4,2,6,5,7,1,3,9,8]

**Explanation:**

![](../java/images/lc_0094_binary_tree_inorder_traversal_img2.png)

**Example 3:**

**Input:** root = []

**Output:** []

**Example 4:**

**Input:** root = [1]

**Output:** [1]

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 100]`.
  * `-100 <= Node.val <= 100`



**Follow up:** Recursive solution is trivial, could you do it iteratively?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0094_BinaryTreeInorderTraversal_Approach1_test.py`](../../../../../../test/python/trees/lc_0094_binary_tree_inorder_traversal/Solution0094_BinaryTreeInorderTraversal_Approach1_test.py) · [`Solution0094_BinaryTreeInorderTraversal_Approach2_test.py`](../../../../../../test/python/trees/lc_0094_binary_tree_inorder_traversal/Solution0094_BinaryTreeInorderTraversal_Approach2_test.py) · [`Solution0094_BinaryTreeInorderTraversal_Approach3_test.py`](../../../../../../test/python/trees/lc_0094_binary_tree_inorder_traversal/Solution0094_BinaryTreeInorderTraversal_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0094_BinaryTreeInorderTraversal_Approach1.py`](./Solution0094_BinaryTreeInorderTraversal_Approach1.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution0094_BinaryTreeInorderTraversal_Approach1:
    def inorderTraversal(self, root):
        res = []
        self.helper(root, res)
        return res

    def helper(self, root, res):
        if root is not None:
            self.helper(root.left, res)
            res.append(root.val)
            self.helper(root.right, res)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0094_BinaryTreeInorderTraversal_Approach2.py`](./Solution0094_BinaryTreeInorderTraversal_Approach2.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution0094_BinaryTreeInorderTraversal_Approach2:
    def inorderTraversal(self, root):
        res = []
        stack = []
        curr = root
        while curr or stack:
            while curr:
                stack.append(curr)
                curr = curr.left
            curr = stack.pop()
            res.append(curr.val)
            curr = curr.right
        return res
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0094_BinaryTreeInorderTraversal_Approach3.py`](./Solution0094_BinaryTreeInorderTraversal_Approach3.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution0094_BinaryTreeInorderTraversal_Approach3:
    def inorderTraversal(self, root: TreeNode) -> List[int]:
        res = []
        curr = root

        while curr is not None:
            if curr.left is None:
                res.append(curr.val)
                curr = curr.right  # move to next right node
            else:
                pre = curr.left
                while pre.right is not None and pre.right != curr:  # find rightmost
                    pre = pre.right

                if pre.right is None:
                    # establish a link back to the current node
                    pre.right = curr
                    curr = curr.left
                else:
                    # restore the tree structure
                    pre.right = None
                    res.append(curr.val)
                    curr = curr.right

        return res
```
