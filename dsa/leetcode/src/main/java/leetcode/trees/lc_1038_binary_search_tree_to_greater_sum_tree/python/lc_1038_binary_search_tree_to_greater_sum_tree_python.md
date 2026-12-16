[← Back to Trees & Tries](../../README.md)

# 🧩 #1038 — Binary Search Tree to Greater Sum Tree (Python)

## 📖 Problem Statement

Given the `root` of a Binary Search Tree (BST), convert it to a Greater Tree such that every key of the original BST is changed to the original key plus the sum of all keys greater than the original key in BST.

As a reminder, a _binary search tree_ is a tree that satisfies these constraints:

  * The left subtree of a node contains only nodes with keys **less than** the node's key.
  * The right subtree of a node contains only nodes with keys **greater than** the node's key.
  * Both the left and right subtrees must also be binary search trees.



**Example 1:**

![](../java/images/lc_1038_binary_search_tree_to_greater_sum_tree_img1.png)
    
    
    **Input:** root = [4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]
    **Output:** [30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]
    

**Example 2:**
    
    
    **Input:** root = [0,null,1]
    **Output:** [1,null,1]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 100]`.
  * `0 <= Node.val <= 100`
  * All the values in the tree are **unique**.



**Note:** This question is the same as 538: <https://leetcode.com/problems/convert-bst-to-greater-tree/>

---

## 🐍 Python Solutions

**Python tests:** [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach1_test.py`](../../../../../../test/python/trees/lc_1038_binary_search_tree_to_greater_sum_tree/Solution1038_BinarySearchTreeToGreaterSumTree_Approach1_test.py) · [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach2_test.py`](../../../../../../test/python/trees/lc_1038_binary_search_tree_to_greater_sum_tree/Solution1038_BinarySearchTreeToGreaterSumTree_Approach2_test.py) · [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach3_test.py`](../../../../../../test/python/trees/lc_1038_binary_search_tree_to_greater_sum_tree/Solution1038_BinarySearchTreeToGreaterSumTree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach1.py`](./Solution1038_BinarySearchTreeToGreaterSumTree_Approach1.py)

```python
class Solution1038_BinarySearchTreeToGreaterSumTree_Approach1:
    def bstToGst(self, root):
        # Store the inorder traversal in an array.
        self.inorder_traversal = []
        self.inorder(root)

        # Reverse the array to get descending order.
        self.inorder_traversal.reverse()

        # Modify the values in the tree.
        self.replace_values(root)

        return root

    def inorder(self, root):
        if root is None:
            return
        self.inorder(root.left)
        self.inorder_traversal.append(root.val)
        self.inorder(root.right)

    # Function to modify the values in the tree.
    def replace_values(self, root):
        if root is None:
            return
        self.replace_values(root.left)
        self.replace_values(root.right)

        # Replace node with values greater than the current value.
        node_sum = 0
        for i in self.inorder_traversal:
            if i > root.val:
                node_sum += i
            else:
                break

        root.val += node_sum
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach2.py`](./Solution1038_BinarySearchTreeToGreaterSumTree_Approach2.py)

```python
class Solution1038_BinarySearchTreeToGreaterSumTree_Approach2:
    def bstToGst(self, root):
        node_sum = [0]  # Using a list to emulate a mutable integer reference
        self.bst_to_gst_helper(root, node_sum)
        return root

    def bst_to_gst_helper(self, root, node_sum):
        # If root is null, make no changes.
        if root is None:
            return

        self.bst_to_gst_helper(root.right, node_sum)
        node_sum[0] += root.val
        # Update the value of root.
        root.val = node_sum[0]
        self.bst_to_gst_helper(root.left, node_sum)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach3.py`](./Solution1038_BinarySearchTreeToGreaterSumTree_Approach3.py)

```python
class Solution1038_BinarySearchTreeToGreaterSumTree_Approach3:
    def bstToGst(self, root: TreeNode) -> TreeNode:
        node_sum = 0
        st = []
        node = root

        while st or node is not None:

            while node is not None:
                st.append(node)
                node = node.right
            # Store the top value of stack in node and pop it.
            node = st.pop()

            # Update value of node.
            node_sum += node.val
            node.val = node_sum

            # Move to the left child of node.
            node = node.left
        return root
```
