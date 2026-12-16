[← Back to Trees & Tries](../../README.md)

# 🧩 #1367 — Linked List in Binary Tree (Python)

## 📖 Problem Statement

Given a binary tree `root` and a linked list with `head` as the first node. 

Return True if all the elements in the linked list starting from the `head` correspond to some _downward path_ connected in the binary tree otherwise return False.

In this context downward path means a path that starts at some node and goes downwards.

**Example 1:**

**![](../java/images/lc_1367_linked_list_in_binary_tree_img1.png)**
    
    
    **Input:** head = [4,2,8], root = [1,4,4,null,2,2,null,1,null,6,8,null,null,null,null,1,3]
    **Output:** true
    **Explanation:** Nodes in blue form a subpath in the binary Tree.  
    

**Example 2:**

**![](../java/images/lc_1367_linked_list_in_binary_tree_img2.png)**
    
    
    **Input:** head = [1,4,2,6], root = [1,4,4,null,2,2,null,1,null,6,8,null,null,null,null,1,3]
    **Output:** true
    

**Example 3:**
    
    
    **Input:** head = [1,4,2,6,8], root = [1,4,4,null,2,2,null,1,null,6,8,null,null,null,null,1,3]
    **Output:** false
    **Explanation:** There is no path in the binary tree that contains all the elements of the linked list from head.
    

**Constraints:**

  * The number of nodes in the tree will be in the range `[1, 2500]`.
  * The number of nodes in the list will be in the range `[1, 100]`.
  * `1 <= Node.val <= 100` for each node in the linked list and binary tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1367_LinkedListInBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_1367_linked_list_in_binary_tree/Solution1367_LinkedListInBinaryTree_Approach1_test.py) · [`Solution1367_LinkedListInBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_1367_linked_list_in_binary_tree/Solution1367_LinkedListInBinaryTree_Approach2_test.py) · [`Solution1367_LinkedListInBinaryTree_Approach3_test.py`](../../../../../../test/python/trees/lc_1367_linked_list_in_binary_tree/Solution1367_LinkedListInBinaryTree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1367_LinkedListInBinaryTree_Approach1.py`](./Solution1367_LinkedListInBinaryTree_Approach1.py)

```python
class Solution1367_LinkedListInBinaryTree_Approach1:
    def isSubPath(
        self, head: Optional[ListNode], root: Optional[TreeNode]
    ) -> bool:
        if root is None:
            return False
        return self._check_path(root, head)

    def _check_path(
        self, node: Optional[TreeNode], head: Optional[ListNode]
    ) -> bool:
        if node is None:
            return False
        if self._dfs(node, head):
            return True  # If a matching path is found

        # Recursively check left and right subtrees
        return self._check_path(node.left, head) or self._check_path(
            node.right, head
        )

    def _dfs(self, node: Optional[TreeNode], head: Optional[ListNode]) -> bool:
        if head is None:
            return True  # All nodes in the list matched
        if node is None:
            return False  # Reached end of tree without matching all nodes
        if node.val != head.val:
            return False  # Value mismatch
        return self._dfs(node.left, head.next) or self._dfs(
            node.right, head.next
        )
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1367_LinkedListInBinaryTree_Approach2.py`](./Solution1367_LinkedListInBinaryTree_Approach2.py)

```python
class Solution1367_LinkedListInBinaryTree_Approach2:
    def isSubPath(
        self, head: Optional[ListNode], root: Optional[TreeNode]
    ) -> bool:
        if not root:
            return False
        stack = [root]

        while stack:
            node = stack.pop()

            if self._is_match(node, head):
                return True
            # Push left and right children onto the stack
            if node.left:
                stack.append(node.left)
            if node.right:
                stack.append(node.right)
        return False

    def _is_match(
        self, node: Optional[TreeNode], lst: Optional[ListNode]
    ) -> bool:
        # Stack to keep track of (current_tree_node, current_list_node)
        stack = [(node, lst)]

        while stack:
            current_node, current_list = stack.pop()

            while current_node and current_list:
                if current_node.val != current_list.val:
                    break
                current_list = current_list.next

                # Continue to the next node in the tree, left or right
                if current_list:
                    if current_node.left:
                        stack.append((current_node.left, current_list))
                    if current_node.right:
                        stack.append((current_node.right, current_list))
                    break
            if not current_list:
                return True
        return False
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1367_LinkedListInBinaryTree_Approach3.py`](./Solution1367_LinkedListInBinaryTree_Approach3.py)

```python
class Solution1367_LinkedListInBinaryTree_Approach3:
    def isSubPath(
        self, head: Optional[ListNode], root: Optional[TreeNode]
    ) -> bool:

        # Build the pattern and prefix table from the linked list
        pattern = [head.val]
        prefix_table = [0]
        pattern_index = 0
        head = head.next

        while head:
            while pattern_index > 0 and head.val != pattern[pattern_index]:
                pattern_index = prefix_table[pattern_index - 1]
            pattern_index += 1 if head.val == pattern[pattern_index] else 0
            pattern.append(head.val)
            prefix_table.append(pattern_index)
            head = head.next

        # Perform DFS to search for the pattern in the tree
        return self._search_in_tree(root, 0, pattern, prefix_table)

    def _search_in_tree(
        self,
        node: Optional[TreeNode],
        pattern_index: int,
        pattern: List[int],
        prefix_table: List[int],
    ) -> bool:
        if not node:
            return False

        while pattern_index > 0 and node.val != pattern[pattern_index]:
            pattern_index = prefix_table[pattern_index - 1]
        pattern_index += 1 if node.val == pattern[pattern_index] else 0

        # Check if the pattern is fully matched
        if pattern_index == len(pattern):
            return True

        # Recursively search left and right subtrees
        return self._search_in_tree(
            node.left, pattern_index, pattern, prefix_table
        ) or self._search_in_tree(
            node.right, pattern_index, pattern, prefix_table
        )
```
