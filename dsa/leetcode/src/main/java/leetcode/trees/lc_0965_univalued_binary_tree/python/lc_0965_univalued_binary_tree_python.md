[← Back to Trees & Tries](../../README.md)

# 🧩 #965 — Univalued Binary Tree (Python)

## 📖 Problem Statement

A binary tree is **uni-valued** if every node in the tree has the same value.

Given the `root` of a binary tree, return `true` _if the given tree is**uni-valued** , or _`false` _otherwise._

**Example 1:**

![](../java/images/lc_0965_univalued_binary_tree_img1.png)
    
    
    **Input:** root = [1,1,1,1,1,null,1]
    **Output:** true
    

**Example 2:**

![](../java/images/lc_0965_univalued_binary_tree_img2.png)
    
    
    **Input:** root = [2,2,2,5,2]
    **Output:** false
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 100]`.
  * `0 <= Node.val < 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0965_UnivaluedBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0965_univalued_binary_tree/Solution0965_UnivaluedBinaryTree_Approach1_test.py) · [`Solution0965_UnivaluedBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0965_univalued_binary_tree/Solution0965_UnivaluedBinaryTree_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0965_UnivaluedBinaryTree_Approach1.py`](./Solution0965_UnivaluedBinaryTree_Approach1.py)

```python
class Solution0965_UnivaluedBinaryTree_Approach1(object):
    def isUnivalTree(self, root):
        vals = []

        def dfs(node):
            if node:
                vals.append(node.val)
                dfs(node.left)
                dfs(node.right)

        dfs(root)
        return len(set(vals)) == 1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0965_UnivaluedBinaryTree_Approach2.py`](./Solution0965_UnivaluedBinaryTree_Approach2.py)

```python
class Solution0965_UnivaluedBinaryTree_Approach2(object):
    def isUnivalTree(self, root):
        left_correct = (not root.left or root.val == root.left.val
                and self.isUnivalTree(root.left))
        right_correct = (not root.right or root.val == root.right.val
                and self.isUnivalTree(root.right))
        return left_correct and right_correct
```
