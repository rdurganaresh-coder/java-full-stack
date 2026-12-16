[← Back to Trees & Tries](../../README.md)

# 🧩 #145 — Binary Tree Postorder Traversal (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _the postorder traversal of its nodes' values_.

**Example 1:**

**Input:** root = [1,null,2,3]

**Output:** [3,2,1]

**Explanation:**

![](../java/images/lc_0145_binary_tree_postorder_traversal_img1.png)

**Example 2:**

**Input:** root = [1,2,3,4,5,null,8,null,null,6,7,9]

**Output:** [4,6,7,5,2,9,8,3,1]

**Explanation:**

![](../java/images/lc_0145_binary_tree_postorder_traversal_img2.png)

**Example 3:**

**Input:** root = []

**Output:** []

**Example 4:**

**Input:** root = [1]

**Output:** [1]

**Constraints:**

  * The number of the nodes in the tree is in the range `[0, 100]`.
  * `-100 <= Node.val <= 100`



**Follow up:** Recursive solution is trivial, could you do it iteratively?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0145_BinaryTreePostorderTraversal_Approach1_test.py`](../../../../../../test/python/trees/lc_0145_binary_tree_postorder_traversal/Solution0145_BinaryTreePostorderTraversal_Approach1_test.py) · [`Solution0145_BinaryTreePostorderTraversal_Approach2_test.py`](../../../../../../test/python/trees/lc_0145_binary_tree_postorder_traversal/Solution0145_BinaryTreePostorderTraversal_Approach2_test.py) · [`Solution0145_BinaryTreePostorderTraversal_Approach3_test.py`](../../../../../../test/python/trees/lc_0145_binary_tree_postorder_traversal/Solution0145_BinaryTreePostorderTraversal_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0145_BinaryTreePostorderTraversal_Approach1.py`](./Solution0145_BinaryTreePostorderTraversal_Approach1.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class Solution0145_BinaryTreePostorderTraversal_Approach1:
    def postorderTraversalHelper(self, currentNode, result):
        # Base case: if the node is null, return
        if not currentNode:
            return
        # Traverse left subtree
        self.postorderTraversalHelper(currentNode.left, result)
        # Traverse right subtree
        self.postorderTraversalHelper(currentNode.right, result)
        # Add the current node's value to the result list
        result.append(currentNode.val)

    def postorderTraversal(self, root):
        result = []
        # Start traversal from root
        self.postorderTraversalHelper(root, result)
        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0145_BinaryTreePostorderTraversal_Approach2.py`](./Solution0145_BinaryTreePostorderTraversal_Approach2.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class Solution0145_BinaryTreePostorderTraversal_Approach2:
    def postorderTraversal(self, root):
        # List to store the result of postorder traversal
        result = []
        # Stack to facilitate the traversal of nodes
        traversal_stack = []
        current_node = root

        # Traverse the tree while there are nodes to process
        while current_node or traversal_stack:
            if current_node:
                # Add current node's value to result list before going to its children
                result.append(current_node.val)
                # Push current node onto the stack
                traversal_stack.append(current_node)
                # Move to the right child
                current_node = current_node.right
            else:
                # Pop the node from the stack and move to its left child
                current_node = traversal_stack.pop()
                current_node = current_node.left
        # Reverse the result list to get the correct postorder sequence
        result.reverse()
        return result
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0145_BinaryTreePostorderTraversal_Approach3.py`](./Solution0145_BinaryTreePostorderTraversal_Approach3.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class Solution0145_BinaryTreePostorderTraversal_Approach3:
    def postorderTraversal(self, root):
        result = []

        # If the root is null, return an empty list
        if root is None:
            return result

        # Stack to manage the traversal
        main_stack = []
        # Stack to manage the path
        path_stack = []

        # Start with the root node
        main_stack.append(root)

        # Process nodes until the main stack is empty
        while main_stack:
            root = main_stack[-1]

            # If the node is in the path stack and it's the top, add its value
            if path_stack and path_stack[-1] == root:
                result.append(root.val)
                main_stack.pop()
                path_stack.pop()
            else:
                # Push the current node to the path stack
                path_stack.append(root)
                # Push right child if it exists
                if root.right is not None:
                    main_stack.append(root.right)
                # Push left child if it exists
                if root.left is not None:
                    main_stack.append(root.left)

        return result
```
