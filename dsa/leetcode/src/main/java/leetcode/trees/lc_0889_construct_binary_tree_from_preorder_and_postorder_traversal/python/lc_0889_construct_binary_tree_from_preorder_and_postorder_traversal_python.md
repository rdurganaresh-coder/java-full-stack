[← Back to Trees & Tries](../../README.md)

# 🧩 #889 — Construct Binary Tree from Preorder and Postorder Traversal (Python)

## 📖 Problem Statement

Given two integer arrays, `preorder` and `postorder` where `preorder` is the preorder traversal of a binary tree of **distinct** values and `postorder` is the postorder traversal of the same tree, reconstruct and return _the binary tree_.

If there exist multiple answers, you can **return any** of them.

**Example 1:**

![](../java/images/lc_0889_construct_binary_tree_from_preorder_and_postorder_traversal_img1.jpg)
    
    
    **Input:** preorder = [1,2,4,5,3,6,7], postorder = [4,5,2,6,7,3,1]
    **Output:** [1,2,3,4,5,6,7]
    

**Example 2:**
    
    
    **Input:** preorder = [1], postorder = [1]
    **Output:** [1]
    

**Constraints:**

  * `1 <= preorder.length <= 30`
  * `1 <= preorder[i] <= preorder.length`
  * All the values of `preorder` are **unique**.
  * `postorder.length == preorder.length`
  * `1 <= postorder[i] <= postorder.length`
  * All the values of `postorder` are **unique**.
  * It is guaranteed that `preorder` and `postorder` are the preorder traversal and postorder traversal of the same binary tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach1_test.py`](../../../../../../test/python/trees/lc_0889_construct_binary_tree_from_preorder_and_postorder_traversal/Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach1_test.py) · [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach2_test.py`](../../../../../../test/python/trees/lc_0889_construct_binary_tree_from_preorder_and_postorder_traversal/Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach2_test.py) · [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach3_test.py`](../../../../../../test/python/trees/lc_0889_construct_binary_tree_from_preorder_and_postorder_traversal/Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach1.py`](./Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach1.py)

```python
class Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach1:
    def constructFromPrePost(
        self, preorder: List[int], postorder: List[int]
    ) -> Optional[TreeNode]:
        num_of_nodes = len(preorder)
        return self._construct_tree(0, num_of_nodes - 1, 0, preorder, postorder)

    # Helper function to construct the tree recursively
    def _construct_tree(
        self,
        pre_start: int,
        pre_end: int,
        post_start: int,
        preorder: List[int],
        postorder: List[int],
    ) -> Optional[TreeNode]:
        # Base case: If there are no nodes to process, return None
        if pre_start > pre_end:
            return None

        # Base case: If only one node is left, return that node
        if pre_start == pre_end:
            return TreeNode(preorder[pre_start])

        # The left child root in preorder traversal (next element after root)
        left_root = preorder[pre_start + 1]

        # Calculate the number of nodes in the left subtree by searching in postorder
        num_of_nodes_in_left = 1
        while postorder[post_start + num_of_nodes_in_left - 1] != left_root:
            num_of_nodes_in_left += 1

        root = TreeNode(preorder[pre_start])

        # Recursively construct the left subtree
        root.left = self._construct_tree(
            pre_start + 1,
            pre_start + num_of_nodes_in_left,
            post_start,
            preorder,
            postorder,
        )

        # Recursively construct the right subtree
        root.right = self._construct_tree(
            pre_start + num_of_nodes_in_left + 1,
            pre_end,
            post_start + num_of_nodes_in_left,
            preorder,
            postorder,
        )

        return root
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach2.py`](./Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach2.py)

```python
class Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach2:
    def constructFromPrePost(
        self, preorder: List[int], postorder: List[int]
    ) -> Optional[TreeNode]:
        num_of_nodes = len(preorder)

        # Create the index list for `postorder`
        index_in_post_order = [0] * (num_of_nodes + 1)
        for index in range(num_of_nodes):
            # Store the index of the current element
            index_in_post_order[postorder[index]] = index

        return self._construct_tree(
            0, num_of_nodes - 1, 0, preorder, index_in_post_order
        )

    # Helper function to construct the tree recursively
    def _construct_tree(
        self,
        pre_start: int,
        pre_end: int,
        post_start: int,
        preorder: List[int],
        index_in_post_order: List[int],
    ) -> Optional[TreeNode]:
        # Base case: If there are no nodes to process, return None
        if pre_start > pre_end:
            return None

        # Base case: If only one node is left, return that node
        if pre_start == pre_end:
            return TreeNode(preorder[pre_start])

        # The left child root in preorder traversal (next element after root)
        left_root = preorder[pre_start + 1]

        # Calculate the number of nodes in the left subtree by searching in postorder
        num_of_nodes_in_left = index_in_post_order[left_root] - post_start + 1

        root = TreeNode(preorder[pre_start])

        # Recursively construct the left subtree
        root.left = self._construct_tree(
            pre_start + 1,
            pre_start + num_of_nodes_in_left,
            post_start,
            preorder,
            index_in_post_order,
        )

        # Recursively construct the right subtree
        root.right = self._construct_tree(
            pre_start + num_of_nodes_in_left + 1,
            pre_end,
            post_start + num_of_nodes_in_left,
            preorder,
            index_in_post_order,
        )

        return root
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach3.py`](./Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach3.py)

```python
class Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach3:
    def __init__(self):
        self.pre_index = 0
        self.post_index = 0

    # Helper function to recursively build the tree
    def constructFromPrePost(
        self, preorder: List[int], postorder: List[int]
    ) -> Optional[TreeNode]:
        return self._construct_tree(preorder, postorder)

    def _construct_tree(
        self, preorder: List[int], postorder: List[int]
    ) -> Optional[TreeNode]:
        root = TreeNode(preorder[self.pre_index])
        self.pre_index += 1

        # Recursively construct the left subtree if the root is not the last of
        # its subtree
        if root.val != postorder[self.post_index]:
            root.left = self._construct_tree(preorder, postorder)

        # Recursively construct the right subtree if the root is not the last of
        # its subtree
        if root.val != postorder[self.post_index]:
            root.right = self._construct_tree(preorder, postorder)

        # Mark this node and its subtree as fully processed
        self.post_index += 1
        return root
```
