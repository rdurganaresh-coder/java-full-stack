[← Back to Trees & Tries](../../README.md)

# 🧩 #590 — N-ary Tree Postorder Traversal (Python)

## 📖 Problem Statement

Given the `root` of an n-ary tree, return _the postorder traversal of its nodes' values_.

Nary-Tree input serialization is represented in their level order traversal. Each group of children is separated by the null value (See examples)

**Example 1:**

![](../java/images/lc_0590_n_ary_tree_postorder_traversal_img1.png)
    
    
    **Input:** root = [1,null,3,2,4,null,5,6]
    **Output:** [5,6,3,2,4,1]
    

**Example 2:**

![](../java/images/lc_0590_n_ary_tree_postorder_traversal_img2.png)
    
    
    **Input:** root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
    **Output:** [2,6,14,11,7,3,12,8,4,13,9,10,5,1]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `0 <= Node.val <= 10^4`
  * The height of the n-ary tree is less than or equal to `1000`.



**Follow up:** Recursive solution is trivial, could you do it iteratively?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0590_NAryTreePostorderTraversal_Approach1_test.py`](../../../../../../test/python/trees/lc_0590_n_ary_tree_postorder_traversal/Solution0590_NAryTreePostorderTraversal_Approach1_test.py) · [`Solution0590_NAryTreePostorderTraversal_Approach2_test.py`](../../../../../../test/python/trees/lc_0590_n_ary_tree_postorder_traversal/Solution0590_NAryTreePostorderTraversal_Approach2_test.py) · [`Solution0590_NAryTreePostorderTraversal_Approach3_test.py`](../../../../../../test/python/trees/lc_0590_n_ary_tree_postorder_traversal/Solution0590_NAryTreePostorderTraversal_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0590_NAryTreePostorderTraversal_Approach1.py`](./Solution0590_NAryTreePostorderTraversal_Approach1.py)

```python
class Solution0590_NAryTreePostorderTraversal_Approach1:
    def postorder(self, root: "Node") -> List[int]:
        result = []
        if not root:
            return result
        self._traverse_postorder(root, result)
        return result

    def _traverse_postorder(
        self, current_node: "Node", postorder_list: List[int]
    ) -> None:
        if not current_node:
            return

        # First, visit all children
        for child_node in current_node.children:
            self._traverse_postorder(child_node, postorder_list)

        # Then, add the current node's value
        postorder_list.append(current_node.val)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0590_NAryTreePostorderTraversal_Approach2.py`](./Solution0590_NAryTreePostorderTraversal_Approach2.py)

```python
class Solution0590_NAryTreePostorderTraversal_Approach2:
    def postorder(self, root: "Node") -> List[int]:
        result = []

        # If the root is None, return the empty list
        if root is None:
            return result

        node_stack = [root]

        # Traverse the tree using the stack
        while node_stack:
            current_node = node_stack.pop()
            result.append(current_node.val)
            # Push all the children of the current node to the stack
            for child in current_node.children:
                node_stack.append(child)

        # Reverse the result list to get the correct postorder traversal
        result.reverse()
        return result
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0590_NAryTreePostorderTraversal_Approach3.py`](./Solution0590_NAryTreePostorderTraversal_Approach3.py)

```python
class Solution0590_NAryTreePostorderTraversal_Approach3:
    def postorder(self, root: "Node") -> List[int]:
        result = []

        # If the root is None, return the empty list
        if root is None:
            return result

        node_stack = [root]  # Stack for traversal
        reverse_stack = []  # Stack to reverse the order

        # Traverse the tree using the node_stack
        while node_stack:
            current_node = node_stack.pop()
            reverse_stack.append(current_node)

            # Push all the children of the current node to node_stack
            for child in current_node.children:
                node_stack.append(child)

        # Pop nodes from reverse_stack and add their values to the result list
        while reverse_stack:
            current_node = reverse_stack.pop()
            result.append(current_node.val)

        return result
```
