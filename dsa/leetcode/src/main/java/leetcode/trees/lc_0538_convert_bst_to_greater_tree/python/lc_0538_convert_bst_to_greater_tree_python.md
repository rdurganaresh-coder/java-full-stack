[← Back to Trees & Tries](../../README.md)

# 🧩 #538 — Convert BST to Greater Tree (Python)

## 📖 Problem Statement

Given the `root` of a Binary Search Tree (BST), convert it to a Greater Tree such that every key of the original BST is changed to the original key plus the sum of all keys greater than the original key in BST.

As a reminder, a _binary search tree_ is a tree that satisfies these constraints:

  * The left subtree of a node contains only nodes with keys **less than** the node's key.
  * The right subtree of a node contains only nodes with keys **greater than** the node's key.
  * Both the left and right subtrees must also be binary search trees.



**Example 1:**

![](../java/images/lc_0538_convert_bst_to_greater_tree_img1.png)
    
    
    **Input:** root = [4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]
    **Output:** [30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]
    

**Example 2:**
    
    
    **Input:** root = [0,null,1]
    **Output:** [1,null,1]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `-10^4 <= Node.val <= 10^4`
  * All the values in the tree are **unique**.
  * `root` is guaranteed to be a valid binary search tree.



**Note:** This question is the same as 1038: <https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/>

---

## 🐍 Python Solutions

**Python tests:** [`Solution0538_ConvertBstToGreaterTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0538_convert_bst_to_greater_tree/Solution0538_ConvertBstToGreaterTree_Approach1_test.py) · [`Solution0538_ConvertBstToGreaterTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0538_convert_bst_to_greater_tree/Solution0538_ConvertBstToGreaterTree_Approach2_test.py)

### 🐍 Python 1: Best Solution for Trees 🚀 in C++, Python and Java || 100% working — [`Solution0538_ConvertBstToGreaterTree_Approach1.py`](./Solution0538_ConvertBstToGreaterTree_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

Since it's a BST, reverse inorder traversal (right ➡️ root ➡️ left) gives elements in descending order 🔽. We can maintain a cumulative sum and update each node with it 💥.

**🚀 Approach**

Do reverse inorder traversal. Keep adding node values to a running sum and update each node’s value with it 🌟.

**⏱️ Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(h)$$ (h = height of tree)

**💻 Code**

**Connect with me on LinkedIn for more insights! 🌟 Link in bio**

_Explanation source: [original post](https://leetcode.com/problems/convert-bst-to-greater-tree/solutions/6652694/)_

```python
class Solution0538_ConvertBstToGreaterTree_Approach1:
    def __init__(self):
        self.curr = 0
    def convertBST(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        if not root:
            return None
        root.right = self.convertBST(root.right)
        self.curr += root.val
        root.val = self.curr
        root.left = self.convertBST(root.left)
        return root
```

### 🐍 Python 2: DFS Solution — [`Solution0538_ConvertBstToGreaterTree_Approach2.py`](./Solution0538_ConvertBstToGreaterTree_Approach2.py)

#### 📝 Explanation

**Intuition**

In a **Binary Search Tree (BST)**:
- Left subtree → smaller values
- Right subtree → greater values

To convert the BST into a **Greater Tree**, each node should contain:
- Its original value
- Plus the sum of all greater values

A **reverse inorder traversal** (right → root → left) visits nodes from largest to smallest, allowing us to maintain a running sum efficiently.

**Approach**

1. Use a variable `self.t` to maintain the running total.
2. Perform **reverse inorder traversal**:
   - Visit right subtree first.
   - Add current node value to running total.
   - Update node value with the running total.
   - Visit left subtree.
3. Return the modified root.

**Complexity**

- **Time complexity:** $$O(n)$$
  Each node is visited once.

- **Space complexity:** $$O(h)$$
  Due to recursion stack (`h` = height of tree).

**⭐ If this explanation helped you, please consider upvoting it!**

_Explanation source: [original post](https://leetcode.com/problems/convert-bst-to-greater-tree/solutions/8197148/)_

```python
from typing import Optional

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution0538_ConvertBstToGreaterTree_Approach2:
    def convertBST(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        self.t = 0
        self.dfs(root)
        return root

    def dfs(self, root):
        if not root:
            return

        self.dfs(root.right)

        self.t += root.val
        root.val = self.t

        self.dfs(root.left)
```
