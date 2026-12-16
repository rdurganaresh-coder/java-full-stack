[← Back to Trees & Tries](../../README.md)

# 🧩 #1382 — Balance a Binary Search Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary search tree, return _a**balanced** binary search tree with the same node values_. If there is more than one answer, return **any of them**.

A binary search tree is **balanced** if the depth of the two subtrees of every node never differs by more than `1`.

**Example 1:**

![](../java/images/lc_1382_balance_a_binary_search_tree_img1.jpg)
    
    
    **Input:** root = [1,null,2,null,3,null,4,null,null]
    **Output:** [2,1,3,null,null,null,4]
    **Explanation:** This is not the only correct answer, [3,1,4,null,2] is also correct.
    

**Example 2:**

![](../java/images/lc_1382_balance_a_binary_search_tree_img2.jpg)
    
    
    **Input:** root = [2,1,3]
    **Output:** [2,1,3]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `1 <= Node.val <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1382_BalanceABinarySearchTree_Approach1_test.py`](../../../../../../test/python/trees/lc_1382_balance_a_binary_search_tree/Solution1382_BalanceABinarySearchTree_Approach1_test.py) · [`Solution1382_BalanceABinarySearchTree_Approach2_test.py`](../../../../../../test/python/trees/lc_1382_balance_a_binary_search_tree/Solution1382_BalanceABinarySearchTree_Approach2_test.py) · [`Solution1382_BalanceABinarySearchTree_Approach3_test.py`](../../../../../../test/python/trees/lc_1382_balance_a_binary_search_tree/Solution1382_BalanceABinarySearchTree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1382_BalanceABinarySearchTree_Approach1.py`](./Solution1382_BalanceABinarySearchTree_Approach1.py)

```python
class Solution1382_BalanceABinarySearchTree_Approach1:
    def balanceBST(self, root: TreeNode) -> TreeNode:
        # Create a list to store the inorder traversal of the BST
        inorder = []
        self.inorder_traversal(root, inorder)

        # Construct and return the balanced BST
        return self.create_balanced_bst(inorder, 0, len(inorder) - 1)

    def inorder_traversal(self, root: TreeNode, inorder: list):
        # Perform an inorder traversal to store the elements in sorted order
        if not root:
            return
        self.inorder_traversal(root.left, inorder)
        inorder.append(root.val)
        self.inorder_traversal(root.right, inorder)

    def create_balanced_bst(
        self, inorder: list, start: int, end: int
    ) -> TreeNode:
        # Base case: if the start index is greater than the end index, return None
        if start > end:
            return None

        # Find the middle element of the current range
        mid = start + (end - start) // 2

        # Recursively construct the left and right subtrees
        left_subtree = self.create_balanced_bst(inorder, start, mid - 1)
        right_subtree = self.create_balanced_bst(inorder, mid + 1, end)

        # Create a new node with the middle element and attach the subtrees
        node = TreeNode(inorder[mid], left_subtree, right_subtree)
        return node
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1382_BalanceABinarySearchTree_Approach2.py`](./Solution1382_BalanceABinarySearchTree_Approach2.py)

```python
class Solution1382_BalanceABinarySearchTree_Approach2:
    def balanceBST(self, root: TreeNode) -> TreeNode:
        if not root:
            return None

        # Step 1: Create the backbone (vine)
        # Temporary dummy node
        vine_head = TreeNode(0)
        vine_head.right = root
        current = vine_head
        while current.right:
            if current.right.left:
                self.right_rotate(current, current.right)
            else:
                current = current.right

        # Step 2: Count the nodes
        node_count = 0
        current = vine_head.right
        while current:
            node_count += 1
            current = current.right

        # Step 3: Create a balanced BST
        m = 2 ** math.floor(math.log2(node_count + 1)) - 1
        self.make_rotations(vine_head, node_count - m)
        while m > 1:
            m //= 2
            self.make_rotations(vine_head, m)

        balanced_root = vine_head.right
        # Delete the temporary dummy node
        vine_head = None
        return balanced_root

    # Function to perform a right rotation
    def right_rotate(self, parent: TreeNode, node: TreeNode):
        tmp = node.left
        node.left = tmp.right
        tmp.right = node
        parent.right = tmp

    # Function to perform a left rotation
    def left_rotate(self, parent: TreeNode, node: TreeNode):
        tmp = node.right
        node.right = tmp.left
        tmp.left = node
        parent.right = tmp

    # Function to perform a series of left rotations to balance the vine
    def make_rotations(self, vine_head: TreeNode, count: int):
        current = vine_head
        for _ in range(count):
            tmp = current.right
            self.left_rotate(current, tmp)
            current = current.right
```

### 🐍 Python 3: Simple & Easy 🦉 — [`Solution1382_BalanceABinarySearchTree_Approach3.py`](./Solution1382_BalanceABinarySearchTree_Approach3.py)

#### 📝 Explanation

First, we traverse the given BST in-order and store all node values in a list. This gives us the elements exactly as they would appear in a sorted array.

Next, we rebuild the tree from this sorted list in a way that guarantees balance. We always pick the middle element of the current range as the root. Everything to the left of the middle becomes the left subtree, and everything to the right becomes the right subtree. We repeat this process recursively.

Choosing the middle element at each step ensures that the left and right subtrees are as equal in size as possible, which makes the resulting BST height-balanced.

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/balance-a-binary-search-tree/solutions/7564441/)_

```python
class Solution1382_BalanceABinarySearchTree_Approach3:
    def inorder(self, node, vals):
        if not node:
            return
        self.inorder(node.left, vals)
        vals.append(node.val)
        self.inorder(node.right, vals)

    def build(self, vals, l, r):
        if l > r:
            return None
        mid  = (l + r) // 2
        node = TreeNode(vals[mid])
        node.left  = self.build(vals, l, mid - 1)
        node.right = self.build(vals, mid + 1, r)
        return node

    def balanceBST(self, root):
        vals = []
        self.inorder(root, vals)
        return self.build(vals, 0, len(vals) - 1)
```
