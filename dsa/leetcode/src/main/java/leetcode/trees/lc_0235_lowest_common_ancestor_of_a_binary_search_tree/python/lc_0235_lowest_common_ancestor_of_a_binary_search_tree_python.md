[← Back to Trees & Tries](../../README.md)

# 🧩 #235 — Lowest Common Ancestor of a Binary Search Tree (Python)

## 📖 Problem Statement

Given a binary search tree (BST), find the lowest common ancestor (LCA) node of two given nodes in the BST.

According to the [definition of LCA on Wikipedia](https://en.wikipedia.org/wiki/Lowest_common_ancestor): “The lowest common ancestor is defined between two nodes `p` and `q` as the lowest node in `T` that has both `p` and `q` as descendants (where we allow **a node to be a descendant of itself**).”

**Example 1:**

![](../java/images/lc_0235_lowest_common_ancestor_of_a_binary_search_tree_img1.png)
    
    
    **Input:** root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8
    **Output:** 6
    **Explanation:** The LCA of nodes 2 and 8 is 6.
    

**Example 2:**

![](../java/images/lc_0235_lowest_common_ancestor_of_a_binary_search_tree_img2.png)
    
    
    **Input:** root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 4
    **Output:** 2
    **Explanation:** The LCA of nodes 2 and 4 is 2, since a node can be a descendant of itself according to the LCA definition.
    

**Example 3:**
    
    
    **Input:** root = [2,1], p = 2, q = 1
    **Output:** 2
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 10^5]`.
  * `-10^9 <= Node.val <= 10^9`
  * All `Node.val` are **unique**.
  * `p != q`
  * `p` and `q` will exist in the BST.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0235_lowest_common_ancestor_of_a_binary_search_tree/Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach1_test.py) · [`Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0235_lowest_common_ancestor_of_a_binary_search_tree/Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach2_test.py)

### 🐍 Python 1: 【Video】All you have to do is just to understand Binary Search Tree — [`Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach1.py`](./Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach1.py)

#### 📝 Explanation

**Intuition**

Understaing Binary Search Tree

---

**Solution Video**

**I explain the topic while drawing, so I believe the video is very easy to follow.**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

This question is not difficult if you understand the binary search tree data structure. In a binary search tree, nodes with values smaller than the parent node are gathered on the left, while nodes with larger values are gathered on the right.

In other words, if both p and q are smaller than the parent, you move to the left. If both p and q are larger than the parent, you move to the right. At some point, if only one of the nodes is larger, that will be the lowest common ancestor.

The conditions can be summarized as follows:

---

**Complexity**

- Time complexity: $$O(h)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Bonus**

If you want to simplify the codes above.

---

Thank you for reading my post.

⭐️ Binarh Search Tree question

_Explanation source: [original post](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/solutions/6750689/)_

```python
class Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach1:
    def lowestCommonAncestor(self, root: 'TreeNode', p: 'TreeNode', q: 'TreeNode') -> 'TreeNode':

        while root:
            if p.val > root.val and q.val > root.val:
                root = root.right
            elif p.val < root.val and q.val < root.val:
                root = root.left
            else:
                return root
```

### 🐍 Python 2: NeetCode Python — [`Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach2.py`](./Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach2.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None


class Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach2:
    def lowestCommonAncestor(
        self, root: "TreeNode", p: "TreeNode", q: "TreeNode"
    ) -> "TreeNode":
        while True:
            if root.val < p.val and root.val < q.val:
                root = root.right
            elif root.val > p.val and root.val > q.val:
                root = root.left
            else:
                return root
```
