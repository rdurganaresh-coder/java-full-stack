[← Back to Trees & Tries](../../README.md)

# 🧩 #951 — Flip Equivalent Binary Trees (Python)

## 📖 Problem Statement

For a binary tree **T** , we can define a **flip operation** as follows: choose any node, and swap the left and right child subtrees.

A binary tree **X** is _flip equivalent_ to a binary tree **Y** if and only if we can make **X** equal to **Y** after some number of flip operations.

Given the roots of two binary trees `root1` and `root2`, return `true` if the two trees are flip equivalent or `false` otherwise.

**Example 1:**

![Flipped Trees Diagram](../java/images/lc_0951_flip_equivalent_binary_trees_img1.png)
    
    
    **Input:** root1 = [1,2,3,4,5,6,null,null,null,7,8], root2 = [1,3,2,null,6,4,5,null,null,null,null,8,7]
    **Output:** true
    **Explanation:** We flipped at nodes with values 1, 3, and 5.
    

**Example 2:**
    
    
    **Input:** root1 = [], root2 = []
    **Output:** true
    

**Example 3:**
    
    
    **Input:** root1 = [], root2 = [1]
    **Output:** false
    

**Constraints:**

  * The number of nodes in each tree is in the range `[0, 100]`.
  * Each tree will have **unique node values** in the range `[0, 99]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0951_FlipEquivalentBinaryTrees_Approach1_test.py`](../../../../../../test/python/trees/lc_0951_flip_equivalent_binary_trees/Solution0951_FlipEquivalentBinaryTrees_Approach1_test.py) · [`Solution0951_FlipEquivalentBinaryTrees_Approach2_test.py`](../../../../../../test/python/trees/lc_0951_flip_equivalent_binary_trees/Solution0951_FlipEquivalentBinaryTrees_Approach2_test.py) · [`Solution0951_FlipEquivalentBinaryTrees_Approach3_test.py`](../../../../../../test/python/trees/lc_0951_flip_equivalent_binary_trees/Solution0951_FlipEquivalentBinaryTrees_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0951_FlipEquivalentBinaryTrees_Approach1.py`](./Solution0951_FlipEquivalentBinaryTrees_Approach1.py)

```python
class Solution0951_FlipEquivalentBinaryTrees_Approach1:
    def flipEquiv(
        self, root1: Optional[TreeNode], root2: Optional[TreeNode]
    ) -> bool:
        # Both trees are empty
        if not root1 and not root2:
            return True
        # Just one of the trees is empty
        if not root1 or not root2:
            return False
        # Corresponding values differ
        if root1.val != root2.val:
            return False

        # Check if corresponding subtrees are flip equivalent
        no_swap = self.flipEquiv(root1.left, root2.left) and self.flipEquiv(
            root1.right, root2.right
        )

        # Check if opposite subtrees are flip equivalent
        swap = self.flipEquiv(root1.left, root2.right) and self.flipEquiv(
            root1.right, root2.left
        )

        return no_swap or swap
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0951_FlipEquivalentBinaryTrees_Approach2.py`](./Solution0951_FlipEquivalentBinaryTrees_Approach2.py)

```python
class Solution0951_FlipEquivalentBinaryTrees_Approach2:

    # Checks whether the given pair of nodes should be examined -
    # be pushed into the stack
    def check_node_values(self, node_1: TreeNode, node_2: TreeNode) -> bool:
        if not node_1 and not node_2:
            return True
        if node_1 and node_2 and node_1.val == node_2.val:
            return True
        return False

    def flipEquiv(self, root1: TreeNode, root2: TreeNode) -> bool:
        # Initialize stack to store pairs of nodes
        node_pair_stack = []
        node_pair_stack.append((root1, root2))

        # While the stack is not empty:
        while node_pair_stack:
            node_1, node_2 = node_pair_stack.pop()

            if not node_1 and not node_2:
                continue
            if not node_1 or not node_2:
                return False
            if node_1.val != node_2.val:
                return False

            # Check both configurations: no swap and swap
            if self.check_node_values(
                node_1.left, node_2.left
            ) and self.check_node_values(node_1.right, node_2.right):
                node_pair_stack.append((node_1.left, node_2.left))
                node_pair_stack.append((node_1.right, node_2.right))
            elif self.check_node_values(
                node_1.left, node_2.right
            ) and self.check_node_values(node_1.right, node_2.left):
                node_pair_stack.append((node_1.left, node_2.right))
                node_pair_stack.append((node_1.right, node_2.left))
            else:
                return False
        return True
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0951_FlipEquivalentBinaryTrees_Approach3.py`](./Solution0951_FlipEquivalentBinaryTrees_Approach3.py)

```python
class Solution0951_FlipEquivalentBinaryTrees_Approach3:
    def find_canonical_form(self, root: TreeNode) -> None:
        if not root:
            return

        # Post-order traversal: first bring subtrees into their canonical form
        self.find_canonical_form(root.left)
        self.find_canonical_form(root.right)

        if not root.right:
            return

        # Swap subtrees, so that left is non-empty
        if not root.left:
            root.left = root.right
            root.right = None
            return
        left = root.left
        right = root.right

        # Swap subtrees
        if left.val > right.val:
            root.left, root.right = root.right, root.left

    def are_equivalent(self, root1: TreeNode, root2: TreeNode) -> bool:
        if not root1 and not root2:
            return True
        if not root1 or not root2:
            return False
        if root1.val != root2.val:
            return False
        return self.are_equivalent(
            root1.left, root2.left
        ) and self.are_equivalent(root1.right, root2.right)

    def flipEquiv(self, root1: TreeNode, root2: TreeNode) -> bool:
        self.find_canonical_form(root1)
        self.find_canonical_form(root2)
        return self.are_equivalent(root1, root2)
```
