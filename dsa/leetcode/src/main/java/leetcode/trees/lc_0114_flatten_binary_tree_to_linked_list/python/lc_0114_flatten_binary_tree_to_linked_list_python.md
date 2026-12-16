[← Back to Trees & Tries](../../README.md)

# 🧩 #114 — Flatten Binary Tree to Linked List (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, flatten the tree into a "linked list":

  * The "linked list" should use the same `TreeNode` class where the `right` child pointer points to the next node in the list and the `left` child pointer is always `null`.
  * The "linked list" should be in the same order as a [**pre-order****traversal**](https://en.wikipedia.org/wiki/Tree_traversal#Pre-order,_NLR) of the binary tree.



**Example 1:**

![](../java/images/lc_0114_flatten_binary_tree_to_linked_list_img1.jpg)
    
    
    **Input:** root = [1,2,5,3,4,null,6]
    **Output:** [1,null,2,null,3,null,4,null,5,null,6]
    

**Example 2:**
    
    
    **Input:** root = []
    **Output:** []
    

**Example 3:**
    
    
    **Input:** root = [0]
    **Output:** [0]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 2000]`.
  * `-100 <= Node.val <= 100`



**Follow up:** Can you flatten the tree in-place (with `O(1)` extra space)?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0114_FlattenBinaryTreeToLinkedList_Approach1_test.py`](../../../../../../test/python/trees/lc_0114_flatten_binary_tree_to_linked_list/Solution0114_FlattenBinaryTreeToLinkedList_Approach1_test.py) · [`Solution0114_FlattenBinaryTreeToLinkedList_Approach2_test.py`](../../../../../../test/python/trees/lc_0114_flatten_binary_tree_to_linked_list/Solution0114_FlattenBinaryTreeToLinkedList_Approach2_test.py)

### 🐍 Python 1: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0114_FlattenBinaryTreeToLinkedList_Approach1.py`](./Solution0114_FlattenBinaryTreeToLinkedList_Approach1.py)

#### 📝 Explanation

**Approach: Reverse Post-order Traversal**

This approach processes the tree in **reverse post-order** (right → left → root). It ensures that we directly link the nodes in the desired "linked list" order.

**Algorithm**

1. Use a pointer `prev` to track the last processed node in the flattened list.
2. Traverse the tree in reverse post-order:
   - Process the right subtree.
   - Process the left subtree.
   - Set the current node’s right child to `prev` and its left child to `null`.
   - Update `prev` to the current node.
3. Repeat until the entire tree is processed.

This method avoids extra space since it modifies the tree in place.

---

**Algorithm Complexity**

- **Time Complexity**: O(n), where n is the number of nodes (each node is visited once).
- **Space Complexity**: O(h), where h is the height of the tree (call stack for recursion).

---

**C++ Implementation**

---

**Python Implementation**

---

**Java Implementation**

---

**Iterative Approach (Alternative)**

If recursion needs to be avoided, an iterative approach using a stack can also achieve the same result.

**Steps**

1. Use a stack to simulate pre-order traversal.
2. Push the root onto the stack.
3. Iteratively:
   - Pop the current node.
   - Push its right and then left child onto the stack (to maintain pre-order).
   - Modify the current node’s right to point to the next node in the stack and set the left to `null`.

**Complexity**

- **Time**: O(n).
- **Space**: O(n) (for the stack).

---

**Why Reverse Post-order Traversal Is Optimal** : know this guys**

- It eliminates the need for a stack or additional traversal.
- It directly modifies the tree during traversal, ensuring \(O(h)\) auxiliary space.
- Traversing right → left → root ensures nodes are linked in the correct order for pre-order.

_Explanation source: [original post](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/solutions/6102240/)_

```python
class Solution0114_FlattenBinaryTreeToLinkedList_Approach1:
    def __init__(self):
        self.prev = None

    def flatten(self, root: TreeNode) -> None:
        if not root:
            return

        # Process right subtree first
        self.flatten(root.right)

        # Process left subtree
        self.flatten(root.left)

        # Set the current node's right to prev and left to null
        root.right = self.prev
        root.left = None

        # Update prev to current node
        self.prev = root
```

### 🐍 Python 2: [Beats 100% 🔥] | Beginner Friendly Explanation🚀| Java, Python, C++, JavaScript — [`Solution0114_FlattenBinaryTreeToLinkedList_Approach2.py`](./Solution0114_FlattenBinaryTreeToLinkedList_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

We want to **flatten a binary tree into a linked list** following **preorder traversal (root → left → right)**.
Using a queue to store preorder nodes, we can relink them one-by-one to form a right-skewed linked list.

---

**🛠️ Approach**

- Perform a **preorder traversal** and store all nodes in a queue.
- Pop nodes from the queue and:
  - Set the current node’s `right` pointer to the next node.
  - Set `left` to `null`.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$ — each node is visited once
- **Space Complexity:** $$O(n)$$ — queue stores all nodes

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/solutions/6907687/)_

```python
class Solution0114_FlattenBinaryTreeToLinkedList_Approach2:
    def flatten(self, root: Optional[TreeNode]) -> None:
        self.q = []

        def preorder(node):
            if not node:
                return
            self.q.append(node)
            preorder(node.left)
            preorder(node.right)

        preorder(root)
        if self.q:
            self.q.pop(0)  # root will be reused
        while self.q:
            root.right = self.q.pop(0)
            root.left = None
            root = root.right
```
