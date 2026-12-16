[← Back to Trees & Tries](../../README.md)

# 🧩 #1028 — Recover a Tree From Preorder Traversal (Python)

## 📖 Problem Statement

We run a preorder depth-first search (DFS) on the `root` of a binary tree.

At each node in this traversal, we output `D` dashes (where `D` is the depth of this node), then we output the value of this node. If the depth of a node is `D`, the depth of its immediate child is `D + 1`. The depth of the `root` node is `0`.

If a node has only one child, that child is guaranteed to be **the left child**.

Given the output `traversal` of this traversal, recover the tree and return _its_ `root`.

**Example 1:**

![](../java/images/lc_1028_recover_a_tree_from_preorder_traversal_img1.png)
    
    
    **Input:** traversal = "1-2--3--4-5--6--7"
    **Output:** [1,2,5,3,4,6,7]
    

**Example 2:**

![](../java/images/lc_1028_recover_a_tree_from_preorder_traversal_img2.png)
    
    
    **Input:** traversal = "1-2--3---4-5--6---7"
    **Output:** [1,2,5,3,null,6,null,4,null,7]
    

**Example 3:**

![](../java/images/lc_1028_recover_a_tree_from_preorder_traversal_img3.png)
    
    
    **Input:** traversal = "1-401--349---90--88"
    **Output:** [1,401,null,349,88,90]
    

**Constraints:**

  * The number of nodes in the original tree is in the range `[1, 1000]`.
  * `1 <= Node.val <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1028_RecoverATreeFromPreorderTraversal_Approach1_test.py`](../../../../../../test/python/trees/lc_1028_recover_a_tree_from_preorder_traversal/Solution1028_RecoverATreeFromPreorderTraversal_Approach1_test.py) · [`Solution1028_RecoverATreeFromPreorderTraversal_Approach2_test.py`](../../../../../../test/python/trees/lc_1028_recover_a_tree_from_preorder_traversal/Solution1028_RecoverATreeFromPreorderTraversal_Approach2_test.py) · [`Solution1028_RecoverATreeFromPreorderTraversal_Approach3_test.py`](../../../../../../test/python/trees/lc_1028_recover_a_tree_from_preorder_traversal/Solution1028_RecoverATreeFromPreorderTraversal_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1028_RecoverATreeFromPreorderTraversal_Approach1.py`](./Solution1028_RecoverATreeFromPreorderTraversal_Approach1.py)

```python
class Solution1028_RecoverATreeFromPreorderTraversal_Approach1:
    def __init__(self):
        self.index = 0

    def recoverFromPreorder(self, traversal: str) -> TreeNode:
        return self.helper(traversal, 0)

    def helper(self, traversal, depth):
        if self.index >= len(traversal):
            return None

        dash_count = 0
        while (
            self.index + dash_count < len(traversal)
            and traversal[self.index + dash_count] == "-"
        ):
            dash_count += 1

        # If the number of dashes doesn't match the current depth, return null
        if dash_count != depth:
            return None

        self.index += dash_count

        # Extract the node value
        value = 0
        while self.index < len(traversal) and traversal[self.index].isdigit():
            value = value * 10 + int(traversal[self.index])
            self.index += 1

        # Create the current node
        node = TreeNode(value)

        # Recursively build the left and right subtrees
        node.left = self.helper(traversal, depth + 1)
        node.right = self.helper(traversal, depth + 1)

        return node
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1028_RecoverATreeFromPreorderTraversal_Approach2.py`](./Solution1028_RecoverATreeFromPreorderTraversal_Approach2.py)

```python
class Solution1028_RecoverATreeFromPreorderTraversal_Approach2:
    def recoverFromPreorder(self, traversal: str) -> Optional[TreeNode]:
        stack = []
        index = 0

        while index < len(traversal):
            # Count the number of dashes
            depth = 0
            while index < len(traversal) and traversal[index] == "-":
                depth += 1
                index += 1

            # Extract the node value
            value = 0
            while index < len(traversal) and traversal[index].isdigit():
                value = value * 10 + int(traversal[index])
                index += 1

            # Create the current node
            node = TreeNode(value)

            # Adjust the stack to the correct depth
            while len(stack) > depth:
                stack.pop()

            # Attach the node to the parent
            if stack:
                if stack[-1].left is None:
                    stack[-1].left = node
                else:
                    stack[-1].right = node

            # Push the current node onto the stack
            stack.append(node)

        return stack[0]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1028_RecoverATreeFromPreorderTraversal_Approach3.py`](./Solution1028_RecoverATreeFromPreorderTraversal_Approach3.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class Solution1028_RecoverATreeFromPreorderTraversal_Approach3:
    def recoverFromPreorder(self, traversal: str) -> Optional[TreeNode]:
        levels = []  # List to track the last node at each depth
        index, n = 0, len(traversal)

        while index < n:
            # Count depth (number of dashes)
            depth = 0
            while index < n and traversal[index] == "-":
                depth += 1
                index += 1

            # Extract node value
            value = 0
            while index < n and traversal[index].isdigit():
                value = value * 10 + int(traversal[index])
                index += 1

            # Create the new node
            node = TreeNode(value)

            # Adjust levels list to match the current depth
            if depth < len(levels):
                levels[depth] = node
            else:
                levels.append(node)

            # Attach the node to its parent
            if depth > 0:
                parent = levels[depth - 1]
                if parent.left is None:
                    parent.left = node
                else:
                    parent.right = node

        # The root node is always at index 0
        return levels[0]
```
